# Changelog

All notable changes to this package are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/) and the package follows
[Semantic Versioning](https://semver.org/).

## [Unreleased]

## [0.2.0] - 2026-12-27

Every change is additive, except that a `Contact` now has `getUserId()` and `getLanguage()`. The conformance suite is now 267 cases.

### Added

- Sending with templates: `emails().sendWithTemplate` and `sendBatchWithTemplates`, with `SendWithTemplateRequest`.
- `templates()`: `list`, `create`, `get`, `edit`, `delete`, `stats` and `validate`.
- `events()`, `segments()`, `forms()`, `goals()`, `folders()`, `campaigns()`, `flows()`, `newsletters()`, `themes()`, `footers()`, `components()`, `assets()` and
  `sendingAddresses()`, `lists().get`, `create`, `update`, `delete` and `setFooter`, `fields().create` and `delete`, `contacts().batch`, `delete`,
  `suppression` and `suppressionRemove`, and `suppressions().settings` and `updateSettings`.
- Contacts are found by user id: `UpsertContactRequest.Builder.userId`, `language` and `subscribed`, `ListContactsRequest.Builder.userId`,
  `contacts().addTagByUserId` and `removeTagByUserId`.

## [0.1.0] - 2026-12-11

### Added

- `Prawnwire` client for Java 11 and newer. It uses `java.net.http`; the only runtime dependency is Jackson
  (`jackson-databind`).
- All 46 operations of the API: `me`, `emails`, `suppressions`, `domains`, `members`, `plans`, `contacts`,
  `lists`, `fields`, `tags`, `hooks`, `agentMailboxes` (with `messages()` and `threads()`) and `agentWebhooks`.
- Typed request builders and typed results. Unknown response fields and unknown enum values are accepted. A request
  setting that was not set is left out; `contacts().upsert` can send an explicit `null` for `name` and for a
  custom field.
- `PrawnwireException` (unchecked) with `getStatus()`, `getCode()`, `getNumericCode()`, `getMessage()` and
  `getRetryAfter()`, for both error shapes of the API, a body of neither shape, network failures
  (`network_error`) and timeouts (`timeout`).
- `Webhooks.verifySignature` for the `Prawnwire-Signature` header.
- A `User-Agent` of `prawnwire-java/<version>` on every request. The client never retries and never logs or
  prints the API key.
