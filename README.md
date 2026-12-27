# prawnwire-java

The official Java client for the [Prawnwire](https://prawnwire.com) email send and agent mailbox API. Java 11 and
newer, built on `java.net.http`. The only runtime dependency is Jackson (`jackson-databind`).

```xml
<dependency>
  <groupId>com.prawnwire</groupId>
  <artifactId>prawnwire-java</artifactId>
  <version>0.2.0</version>
</dependency>
```

```kotlin
// Gradle
implementation("com.prawnwire:prawnwire-java:0.2.0")
```

## Send an email

Create an API key in the Prawnwire console with the `email:send` scope. Send from an address on one of your verified
domains.

```java
import com.prawnwire.*;

Prawnwire client = new Prawnwire(); // reads PRAWNWIRE_API_KEY, or pass the key: new Prawnwire("pw_live_...")

SendResult sent = client.emails().send(SendEmailRequest.builder()
    .from("Ada <ada@example.com>")
    .to("grace@example.org")            // or .to("grace@example.org", "linus@example.org")
    .subject("Welcome")
    .text("Hi Grace, welcome aboard.")
    .html("<p>Hi Grace, welcome aboard.</p>")
    .tag("welcome")
    .metadata(Map.of("plan", "pro"))
    .attachment(Attachment.builder()
        .filename("guide.pdf")
        .content(pdfBytes)              // or .contentBase64("JVBERi0...")
        .contentType("application/pdf")
        .build())
    .build());

System.out.println(sent.getMessageId() + " " + sent.getSubmittedAt());
```

A message needs `from`, at least one `to`, and `text`, `html` or both. The other settings are `cc`, `bcc`, `replyTo`,
`header(name, value)` or `headers(map)`, `tag`, `metadata`, `attachment`, `trackOpens` and `messageStream`
(`outbound` or `broadcast`). Several addresses go to the API as one comma separated text, so put a display name that
contains a comma in quotes: `"\"Doe, Jane\" <jane@example.org>"`. A setting you do not call is left out of the request.

Limits: 50 recipients across `to`, `cc` and `bcc`, 10 MB per message including attachments.

## Send a batch

`emails().sendBatch` sends up to 500 messages in one request and returns one result per message, in order. A message
the API refuses does not throw; check `isOk()`.

```java
List<SendEmailRequest> messages = users.stream()
    .map(user -> SendEmailRequest.builder()
        .from("Ada <ada@example.com>")
        .to(user.email())
        .subject("Your weekly summary")
        .text(summaryFor(user))
        .build())
    .collect(Collectors.toList());

List<BatchResult> results = client.emails().sendBatch(messages);
for (int i = 0; i < results.size(); i++) {
  BatchResult result = results.get(i);
  if (result.isOk()) {
    System.out.println(users.get(i).email() + " " + result.getMessageId());
  } else {
    System.err.println(users.get(i).email() + " " + result.getErrorCode() + " " + result.getMessage());
  }
}
```

## Send with a template

Write a template once, then send it with the values for each message.

```java
ObjectNode template = JsonNodeFactory.instance.objectNode()
    .put("Name", "Receipt")
    .put("Alias", "receipt")
    .put("Subject", "Receipt {{receipt_id}}")
    .put("HtmlBody", "<p>Hi {{name}}, thanks for your order.</p>");
prawnwire.templates().create(template);

SendResult sent = prawnwire.emails().sendWithTemplate(SendWithTemplateRequest.builder()
    .from("Northwind <billing@example.com>")
    .to("ada@example.com")
    .templateAlias("receipt") // or .templateId(7)
    .templateModel(Map.of("name", "Ada", "receipt_id", "R-7"))
    .build());
System.out.println(sent.getMessageId());
```

A `SendWithTemplateRequest` has the builder methods of `SendEmailRequest` except `subject`, `html` and `text`, plus `templateId` or `templateAlias` and
`templateModel`. The keys of the model are yours and are never renamed. A value the template writes outside any section is required:
leave it out and the call throws a `PrawnwireException` with code `1120`. `sendBatchWithTemplates(messages)` sends up to 500 and returns one
result per message, like `sendBatch`.

The template routes are Postmark style, so `templates().list`, `get`, `edit`, `delete`, `stats` and `validate` take and return Jackson `ObjectNode`s
and `JsonNode`s with PascalCase names (`TemplateId`, `HtmlBody`). They need the `templates` scope.

## All the calls

Every call is a method on the client. Requests with several optional settings take a builder; the others take plain
arguments. Results are typed classes with getters. Timestamps are ISO 8601 strings; request settings that take a time
accept an `Instant` or a string. Enum-like values (`status`, `role`, `folder`...) are plain strings, so a value added
later never breaks an old release.

| Call | Does |
|---|---|
| `me()` | The organization and the API key you are authenticated as |
| `emails().send(request)`, `emails().sendBatch(requests)` | Send one email, or up to 500 |
| `emails().list(filter)`, `emails().get(id)` | Sent and queued messages, one message with bodies and delivery events |
| `suppressions().list(filter)`, `.create(addresses...)`, `.delete(addresses...)` | The addresses the organization will not send to |
| `domains().list()`, `members().list()`, `plans().list()` | Domains, members, and the public price list |
| `contacts().upsert(request)`, `.list(filter)`, `.recent(event)`, `.get(id)`, `.addTag(email, tag)`, `.removeTag(email, tag)` | Newsletter contacts |
| `lists().list()`, `fields().list()`, `tags().list()` | Lists, custom fields and tags |
| `hooks().create(event, targetUrl)`, `hooks().delete(id)` | Contact event hooks |
| `agentMailboxes()...` | Agent mailboxes, see below |
| `agentWebhooks()...` | Agent webhook endpoints, see below |

`contacts().upsert` can tell "leave the name alone" from "clear it": not calling `name(...)` sends nothing, and
`name(null)` sends an explicit `null`. A custom field set to `null` with `field("nickname", null)` is sent as `null`
too.

## Events, audiences and campaigns

The rest of the Newsletters API has one accessor each on the client. A call takes its body as an `ObjectNode` (and its query as a
`Map<String, ?>`) and returns a `JsonNode` under the names the API uses, such as `user_id` and `created_at`, with a lone `data` unwrapped. Documents
you write (`blocks`, `steps`, `criteria`, `fields`, `properties`) are never touched. A contact is also found by `userId`.

| Accessor | Methods |
|---|---|
| `events()` | `send`, `batch`, `names`, `declare` |
| `contacts()` | `batch`, `delete`, `suppression`, `suppressionRemove`, `addTagByUserId`, `removeTagByUserId` |
| `lists()`, `fields()` | `get`, `create`, `update`, `delete`, `setFooter`; `fields().create`, `fields().delete` |
| `segments()`, `forms()`, `goals()` | `list`, `create`, `update`, `delete`; `segments().count` |
| `folders()` | `list`, `create`, `rename`, `delete`, `move` |
| `campaigns()` | `list`, `create`, `get`, `update`, `duplicate`, `submit`, `schedule`, `pause`, `resume`, `cancel`, `report`, `attachGoal` |
| `flows()` | `list`, `create`, `get`, `update`, `duplicate`, `turnOn`, `turnOff`, `pause`, `resume`, `stop`, `backfill`, `report` |
| `newsletters()` | `render`, `check`, `test` |
| `themes()`, `footers()`, `components()`, `assets()` | `list`, `create`, `update`, `delete`, plus `setDefault`, `get` and `upload` where they apply |
| `sendingAddresses()` | `list` |
| `suppressions()` | `settings`, `updateSettings` |

```java
ObjectNode event = JsonNodeFactory.instance.objectNode().put("name", "plan_upgraded").put("user_id", "usr_42").put("idempotency_key", "evt-1");
event.putObject("properties").put("plan", "pro");
prawnwire.events().send(event);
JsonNode campaign = prawnwire.campaigns().get(campaignId);
```

## Agent mailboxes

Give an AI agent or a test runner a mailbox of its own on your verified domain. Create a key with the
`agent_mailboxes` scope in the Prawnwire console. See the
[agent mailbox docs](https://docs.prawnwire.com/agents/overview/) for kept and throwaway mailboxes, limits and rules.

```java
// A throwaway mailbox for a sign-up test: it only receives, and deletes itself after an hour.
Instant startedAt = Instant.now();
CreatedAgentMailbox mailbox = client.agentMailboxes().create(CreateAgentMailboxRequest.builder()
    .localPart("walk-3")
    .domain("example.com")
    .name("Sign-up walk 3")
    .kind("throwaway")
    .expiresIn(3600)
    .build());

// ...trigger the email to mailbox.getAddress(), then read what arrived:
AgentMessagePage page = client.agentMailboxes().messages().list(
    mailbox.getAddress(), ListAgentMessagesRequest.builder().since(startedAt).build());
AgentMessage mail = client.agentMailboxes().messages().get(mailbox.getAddress(), page.getMessages().get(0).getId());
mail.getLinks().forEach(link -> System.out.println(link.getUrl()));

// A kept mailbox can send and answer in a thread:
client.agentMailboxes().messages().send("support-agent@example.com", SendAgentMessageRequest.builder()
    .to("ada@example.com")
    .text("Thanks, we are looking into it.")
    .replyToMessageId(mail.getId())     // the API's reply_to; it is not a Reply-To header
    .build());
```

| Call | Does |
|---|---|
| `agentMailboxes().create(request)` | Create a kept or throwaway mailbox, with a mailbox key if asked. `hasMailboxKey()` tells an answer with no key from one that said `null` |
| `.list(page)`, `.get(address)`, `.update(address, changes)`, `.delete(address)` | List, read, rename, and queue the deletion of mailboxes |
| `.createKey(address, key)` | A `pwmk_` key for hosted MCP and the `prawnwire` command |
| `.getPolicy(address)`, `.updatePolicy(address, changes)`, `.replaceRules(address, rules)` | Caps, pause switch, allow and block lists |
| `.messages().list(address, filter)`, `.get(address, id)` | Inbox and Junk, newest arrival first; one message with text, html, links and attachments |
| `.messages().send(address, message)` | Send, or reply with `replyToMessageId` |
| `.messages().downloadAttachment(address, id, attachmentId)` | The bytes, content type and file name |
| `.messages().move(address, id, folder)`, `.messages().setLabels(address, id, changes)` | Move (the answer has the new id) and label |
| `.threads().list(address, page)`, `.threads().get(address, threadId)` | Conversations |
| `agentWebhooks().create(request)` | Add an endpoint; the `secret` is in this answer only |
| `.list()`, `.get(id)`, `.delete(id)` | Read and remove endpoints |
| `.deliveries(id, page)`, `.test(id)`, `.resend(id, deliveryId)` | The delivery log, a test event, and a re-delivery |

Refusals are `PrawnwireException`s whose code is the API's string code: `daily_cap`, `thread_cap`, `allowance`,
`paused`, `receive_only`, `loop_guard`, `recipient_blocked`, `recipient_not_allowed`, `quota_throwaways`,
`mailbox_not_ready`, `not_found` and the rest listed in the docs.

## Verify a webhook

Prawnwire signs every delivery. Pass the body exactly as received, before any JSON parsing, the
`Prawnwire-Signature` header and the endpoint secret (`whsec_...`, from the answer to `agentWebhooks().create`):

```java
boolean genuine = Webhooks.verifySignature(requestBody, request.getHeader("Prawnwire-Signature"), secret);
if (!genuine) {
  response.setStatus(400);
  return;
}
```

It checks the HMAC SHA-256 in constant time and refuses a signature more than 300 seconds from now, either way. Pass
a tolerance as a fourth argument (`Webhooks.verifySignature(body, header, secret, 600)`). It takes the body as `String`
(read as UTF-8) or `byte[]`, never throws on bad input, and does no network access.

## Errors

Every failure is a `PrawnwireException`. It is unchecked.

```java
try {
  client.emails().send(message);
} catch (PrawnwireException e) {
  System.err.println(e.getStatus() + " " + e.getCode() + " " + e.getMessage());
  if (e.getStatus() == 429) {
    Thread.sleep((e.getRetryAfter() == null ? 60 : e.getRetryAfter()) * 1000L);
  }
}
```

| Method | Meaning |
|---|---|
| `getStatus()` | HTTP status. `0` when there was no response. |
| `getCode()` | The API's code as text: `"unauthorized"`, `"insufficient_scope"`, `"daily_cap"`, the email style number as digits (`"10"` invalid key, `"300"` invalid message, `"400"` From domain not verified, `"405"` daily limit, `"406"` all recipients suppressed, `"701"` message not found), or a client code. |
| `getNumericCode()` | The same number as an `Integer`, when the API sent a number. `null` for a string code. |
| `getRetryAfter()` | Seconds to wait, from `Retry-After` on a 429. `null` otherwise. |
| `getCause()` | The underlying exception for network failures and timeouts. |

The API answers errors in two JSON shapes (`{"ErrorCode": 400, "Message": "..."}` on the email routes and
`{"error": {"code": "not_found", "message": "..."}}` on the agent routes), and sometimes with neither. The client reads
the shape of the body, not the route, so a body it does not know is `http_error` with the status.

Client codes: `missing_api_key` (no key passed and `PRAWNWIRE_API_KEY` unset), `network_error`, `timeout` (default 30
seconds), `invalid_response` (a 2xx whose body is not the JSON expected) and `http_error` (an error answer that is not
the API's JSON).

The client does not retry on its own: a retry after a timeout can send the mail twice, because sends have no
idempotency key. Decide in your code, with `getRetryAfter()` and the status in hand.

## Test keys

A key that starts with `pw_test_` runs every check a live key does and answers like a real send, with a message id, but
queues nothing and counts toward no limit. Use it in CI and local development:

```java
Prawnwire client = new Prawnwire(System.getenv("PRAWNWIRE_TEST_KEY"));
```

Test-key message ids do not exist in activity, so `emails().get` on one fails with code `701`.

## Options

```java
Prawnwire client = Prawnwire.builder()
    .apiKey("pw_live_...")                          // default: the PRAWNWIRE_API_KEY environment variable
    .baseUrl("https://api.prawnwire.com/v1")        // default; trailing slashes are removed
    .timeout(Duration.ofSeconds(30))                // default; the whole exchange, body included; ZERO turns it off
    .httpClient(myHttpClient)                       // default: one java.net.http.HttpClient with default settings
    .build();
```

The client is safe to share between threads and holds no per-request state. Its `toString()` and the text of every
exception leave out the API key, and so do the `toString()` of results that hold a secret (`Hook`, `MailboxKey`,
`CreatedAgentWebhook`).

## Notes on the JDK HTTP client

* `java.net.http` sends a GET a second time by itself when the connection is dropped before any answer. Only reads
  are sent with GET and a repeated read changes nothing, but it is a retry the SDK does not control. To forbid it for
  the whole JVM, start Java with `-Djdk.httpclient.redirects.retrylimit=1` (which also limits redirects, that the
  client does not follow anyway). This SDK's own test suite runs that way, because it counts the requests the mock
  server sees. Sends (`POST`) are never repeated by the JDK.
* A Java program cannot change its own environment, so a test that needs `PRAWNWIRE_API_KEY` set or unset uses
  `Prawnwire.builder().environment(map)`, which replaces the map the client reads it from.

## Development

Java is only needed in a container. From this directory (the volume keeps the Maven cache between runs):

```sh
# Tests (every case of cases.json and every webhook vector), the jar, the sources jar and the javadoc jar
docker run --rm --cpus=3 -v "$PWD":/src -v prawnwire-m2:/root/.m2 -w /src maven:3.9-eclipse-temurin-21 mvn -B install

# A separate project compiles against the installed jar
docker run --rm --cpus=3 -v "$PWD":/src -v prawnwire-m2:/root/.m2 -w /src maven:3.9-eclipse-temurin-21 mvn -B -f consumer/pom.xml compile
```

`src/test/resources/cases.json` is the language neutral conformance suite shared by every Prawnwire SDK. The test run
starts a real HTTP server on a free port, runs every case against it, checks the method, path, query, headers and body
of each request and the result or error, and fails unless the number of cases run equals the number in the file.

## Releasing

For maintainers. A release is a tag: bump `<version>` in `pom.xml` and `CHANGELOG.md`, merge, then push the tag
`v<version>` (for example `v0.1.0`). The `Release` workflow runs the tests on Java 11, 17 and 21, checks that the tag
equals the project version, signs the artifacts and publishes them to Maven Central. Set this up once:

1. On [central.sonatype.com](https://central.sonatype.com), verify the `com.prawnwire` namespace (a DNS TXT record on
   `prawnwire.com`) and generate a user token.
2. In the GitHub repository settings, create an environment named `maven-central` (add required reviewers if a
   release should wait for approval) and add these secrets to the repository or the environment:
   * `CENTRAL_USERNAME` and `CENTRAL_PASSWORD`: the username and password of the Central user token.
   * `GPG_PRIVATE_KEY`: an ASCII armored private key (`gpg --armor --export-secret-keys <key id>`). Publish its public
     key to a key server such as `keyserver.ubuntu.com`; Central checks signatures against it.
   * `GPG_PASSPHRASE`: the key's passphrase.

Central looks the public key up on the key servers when it validates a release, and a key it has not seen yet fails
every signature with "Could not find a public key". After uploading a new key, wait about 15 minutes before tagging.

## License

MIT
