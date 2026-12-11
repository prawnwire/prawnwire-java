package example;

import com.prawnwire.AgentRecipient;
import com.prawnwire.Attachment;
import com.prawnwire.BatchResult;
import com.prawnwire.CreateAgentMailboxRequest;
import com.prawnwire.CreatedAgentMailbox;
import com.prawnwire.Prawnwire;
import com.prawnwire.PrawnwireException;
import com.prawnwire.SendAgentMessageRequest;
import com.prawnwire.SendEmailRequest;
import com.prawnwire.SendResult;
import com.prawnwire.UpsertContactRequest;
import com.prawnwire.Webhooks;
import java.time.Duration;
import java.util.List;

/** Compiles against the installed jar. It is never run: it would call the API. */
public final class Consumer {
  private Consumer() {}

  static void send(Prawnwire client) {
    SendResult sent =
        client
            .emails()
            .send(
                SendEmailRequest.builder()
                    .from("Ada <ada@example.com>")
                    .to("grace@example.org")
                    .subject("Welcome")
                    .text("Hi Grace, welcome aboard.")
                    .attachment(Attachment.of("hello.txt", "hello".getBytes()))
                    .build());
    System.out.println(sent.getMessageId());

    List<BatchResult> results =
        client.emails().sendBatch(List.of(SendEmailRequest.builder().from("ada@example.com").to("a@example.org").text("x").build()));
    results.forEach(r -> System.out.println(r.isOk()));
  }

  static void agent(Prawnwire client) {
    CreatedAgentMailbox mailbox =
        client
            .agentMailboxes()
            .create(CreateAgentMailboxRequest.builder().localPart("walk-3").domain("example.com").name("Walk 3").kind("throwaway").expiresIn(3600).build());
    client
        .agentMailboxes()
        .messages()
        .send(mailbox.getAddress(), SendAgentMessageRequest.builder().to(AgentRecipient.named("Ada", "ada@example.com")).text("Hi").build());
    client.contacts().upsert(UpsertContactRequest.builder().email("grace@example.org").name(null).build());
  }

  static boolean webhook(String body, String header, String secret) {
    return Webhooks.verifySignature(body, header, secret);
  }

  static void errors(Prawnwire client) {
    try {
      client.me();
    } catch (PrawnwireException e) {
      System.out.println(e.getStatus() + " " + e.getCode() + " " + e.getNumericCode() + " " + e.getRetryAfter());
    }
  }

  public static void main(String[] args) {
    Prawnwire client = Prawnwire.builder().apiKey(args[0]).timeout(Duration.ofSeconds(10)).build();
    send(client);
    agent(client);
    errors(client);
  }
}
