package com.prawnwire;

import java.net.URI;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.Map;

/**
 * The Prawnwire client. Create one and share it: it holds no per-request state and is safe to use from many
 * threads at once.
 *
 * <pre>{@code
 * Prawnwire client = new Prawnwire("pw_live_..."); // or new Prawnwire(), which reads PRAWNWIRE_API_KEY
 *
 * SendResult sent = client.emails().send(SendEmailRequest.builder()
 *     .from("Ada <ada@example.com>")
 *     .to("grace@example.org")
 *     .subject("Welcome")
 *     .text("Hi Grace, welcome aboard.")
 *     .build());
 * }</pre>
 *
 * <p>Every failure is a {@link PrawnwireException}. The client never retries a request and never logs or prints
 * the API key.
 */
public final class Prawnwire {
  /** The default base URL of the API. */
  public static final String DEFAULT_BASE_URL = "https://api.prawnwire.com/v1";

  /** The default timeout for a whole request: 30 seconds. */
  public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);

  private static final String API_KEY_VARIABLE = "PRAWNWIRE_API_KEY";

  private final Transport transport;
  private final Emails emails;
  private final Suppressions suppressions;
  private final Domains domains;
  private final Members members;
  private final Plans plans;
  private final Contacts contacts;
  private final Lists lists;
  private final Fields fields;
  private final Tags tags;
  private final Hooks hooks;
  private final AgentMailboxes agentMailboxes;
  private final AgentWebhooks agentWebhooks;
  private final Templates templates;
  private final Events events;
  private final Segments segments;
  private final Forms forms;
  private final Goals goals;
  private final Folders folders;
  private final Campaigns campaigns;
  private final Flows flows;
  private final Newsletters newsletters;
  private final Themes themes;
  private final Components components;
  private final Footers footers;
  private final Assets assets;
  private final SendingAddresses sendingAddresses;

  /**
   * Creates a client with the API key in the {@code PRAWNWIRE_API_KEY} environment variable.
   *
   * @throws PrawnwireException with code {@code missing_api_key} when the variable is unset or blank
   */
  public Prawnwire() {
    this(builder());
  }

  /**
   * Creates a client with an API key and the default options.
   *
   * @param apiKey the API key; {@code null} reads {@code PRAWNWIRE_API_KEY} instead
   * @throws PrawnwireException with code {@code missing_api_key} when there is no key
   */
  public Prawnwire(String apiKey) {
    this(builder().apiKey(apiKey));
  }

  private Prawnwire(Builder builder) {
    String key = (builder.apiKey != null ? builder.apiKey : builder.environment.get(API_KEY_VARIABLE));
    key = key == null ? "" : key.trim();
    if (key.isEmpty()) {
      throw new PrawnwireException(
          0,
          "missing_api_key",
          "No API key. Pass one to new Prawnwire(apiKey) or Prawnwire.builder().apiKey(apiKey), "
              + "or set the " + API_KEY_VARIABLE + " environment variable.");
    }
    String baseUrl = builder.baseUrl;
    while (baseUrl.endsWith("/")) {
      baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
    }
    URI.create(baseUrl);
    HttpClient http = builder.httpClient != null ? builder.httpClient : defaultHttpClient(builder.timeout);
    this.transport = new Transport(key, baseUrl, builder.timeout, http);
    this.emails = new Emails(transport);
    this.suppressions = new Suppressions(transport);
    this.domains = new Domains(transport);
    this.members = new Members(transport);
    this.plans = new Plans(transport);
    this.contacts = new Contacts(transport);
    this.lists = new Lists(transport);
    this.fields = new Fields(transport);
    this.tags = new Tags(transport);
    this.hooks = new Hooks(transport);
    this.agentMailboxes = new AgentMailboxes(transport);
    this.agentWebhooks = new AgentWebhooks(transport);
    this.templates = new Templates(transport);
    this.events = new Events(transport);
    this.segments = new Segments(transport);
    this.forms = new Forms(transport);
    this.goals = new Goals(transport);
    this.folders = new Folders(transport);
    this.campaigns = new Campaigns(transport);
    this.flows = new Flows(transport);
    this.newsletters = new Newsletters(transport);
    this.themes = new Themes(transport);
    this.components = new Components(transport);
    this.footers = new Footers(transport);
    this.assets = new Assets(transport);
    this.sendingAddresses = new SendingAddresses(transport);
  }

  private static HttpClient defaultHttpClient(Duration timeout) {
    HttpClient.Builder http = HttpClient.newBuilder();
    if (!timeout.isZero()) {
      http.connectTimeout(timeout);
    }
    return http.build();
  }

  /**
   * Starts a builder, for a base URL, a timeout or your own {@link HttpClient}.
   *
   * @return a new builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Who you are authenticated as.
   *
   * @return the organization and the API key of this client
   * @throws PrawnwireException when the call fails
   */
  public Me me() {
    return transport.call("GET", "/me", null, null, Readers.object(Me.class));
  }

  /**
   * Sending and reading email.
   *
   * @return the email operations
   */
  public Emails emails() {
    return emails;
  }

  /**
   * The addresses the organization will not send to.
   *
   * @return the suppression operations
   */
  public Suppressions suppressions() {
    return suppressions;
  }

  /**
   * The organization's sending domains.
   *
   * @return the domain operations
   */
  public Domains domains() {
    return domains;
  }

  /**
   * The organization's members.
   *
   * @return the member operations
   */
  public Members members() {
    return members;
  }

  /**
   * The public price list.
   *
   * @return the plan operations
   */
  public Plans plans() {
    return plans;
  }

  /**
   * Newsletter contacts.
   *
   * @return the contact operations
   */
  public Contacts contacts() {
    return contacts;
  }

  /**
   * Newsletter lists.
   *
   * @return the list operations
   */
  public Lists lists() {
    return lists;
  }

  /**
   * Custom contact fields.
   *
   * @return the field operations
   */
  public Fields fields() {
    return fields;
  }

  /**
   * Contact tags.
   *
   * @return the tag operations
   */
  public Tags tags() {
    return tags;
  }

  /**
   * Contact event hooks.
   *
   * @return the hook operations
   */
  public Hooks hooks() {
    return hooks;
  }

  /**
   * Agent mailboxes, with their messages and conversations.
   *
   * @return the agent mailbox operations
   */
  public AgentMailboxes agentMailboxes() {
    return agentMailboxes;
  }

  /**
   * Agent webhook endpoints.
   *
   * @return the agent webhook operations
   */
  public AgentWebhooks agentWebhooks() {
    return agentWebhooks;
  }

  /**
   * The templates operations.
   *
   * @return the templates operations
   */
  public Templates templates() {
    return templates;
  }

  /**
   * The events operations.
   *
   * @return the events operations
   */
  public Events events() {
    return events;
  }

  /**
   * The segments operations.
   *
   * @return the segments operations
   */
  public Segments segments() {
    return segments;
  }

  /**
   * The forms operations.
   *
   * @return the forms operations
   */
  public Forms forms() {
    return forms;
  }

  /**
   * The goals operations.
   *
   * @return the goals operations
   */
  public Goals goals() {
    return goals;
  }

  /**
   * The folders operations.
   *
   * @return the folders operations
   */
  public Folders folders() {
    return folders;
  }

  /**
   * The campaigns operations.
   *
   * @return the campaigns operations
   */
  public Campaigns campaigns() {
    return campaigns;
  }

  /**
   * The flows operations.
   *
   * @return the flows operations
   */
  public Flows flows() {
    return flows;
  }

  /**
   * The newsletters operations.
   *
   * @return the newsletters operations
   */
  public Newsletters newsletters() {
    return newsletters;
  }

  /**
   * The themes operations.
   *
   * @return the themes operations
   */
  public Themes themes() {
    return themes;
  }

  /**
   * The components operations.
   *
   * @return the components operations
   */
  public Components components() {
    return components;
  }

  /**
   * The footers operations.
   *
   * @return the footers operations
   */
  public Footers footers() {
    return footers;
  }

  /**
   * The assets operations.
   *
   * @return the assets operations
   */
  public Assets assets() {
    return assets;
  }

  /**
   * The sending addresses operations.
   *
   * @return the sending addresses operations
   */
  public SendingAddresses sendingAddresses() {
    return sendingAddresses;
  }

  /** Prints the base URL and timeout. The API key is never part of it. */
  @Override
  public String toString() {
    return "Prawnwire{baseUrl=" + transport.baseUrl() + ", timeout=" + transport.timeout() + "}";
  }

  /** Builds a {@link Prawnwire} client. */
  public static final class Builder {
    private String apiKey;
    private String baseUrl = DEFAULT_BASE_URL;
    private Duration timeout = DEFAULT_TIMEOUT;
    private HttpClient httpClient;
    private Map<String, String> environment = System.getenv();

    private Builder() {}

    /**
     * Sets the API key. Without one the client reads {@code PRAWNWIRE_API_KEY}; this wins when both are set.
     *
     * @param apiKey the API key
     * @return this builder
     */
    public Builder apiKey(String apiKey) {
      this.apiKey = apiKey;
      return this;
    }

    /**
     * Sets the base URL, for example {@code https://api.prawnwire.dev/v1}. Trailing slashes are removed.
     *
     * @param baseUrl the base URL, including {@code /v1}
     * @return this builder
     */
    public Builder baseUrl(String baseUrl) {
      this.baseUrl = baseUrl;
      return this;
    }

    /**
     * Sets how long a whole request may take, response body included. The default is 30 seconds.
     *
     * @param timeout the timeout; {@link Duration#ZERO} turns it off
     * @return this builder
     */
    public Builder timeout(Duration timeout) {
      if (timeout.isNegative()) {
        throw new IllegalArgumentException("The timeout must not be negative.");
      }
      this.timeout = timeout;
      return this;
    }

    /**
     * Uses your own {@link HttpClient}, for a proxy, an executor or a trust store. Without it the client makes
     * one with default settings, which does not follow redirects. The client sets the timeout on each request.
     *
     * @param httpClient the HTTP client
     * @return this builder
     */
    public Builder httpClient(HttpClient httpClient) {
      this.httpClient = httpClient;
      return this;
    }

    /**
     * Replaces the environment the client reads {@code PRAWNWIRE_API_KEY} from, which is
     * {@link System#getenv()} by default. A Java program cannot change its own environment, so this is how a
     * test supplies one.
     *
     * @param environment the variables to read
     * @return this builder
     */
    public Builder environment(Map<String, String> environment) {
      this.environment = environment;
      return this;
    }

    /**
     * Builds the client.
     *
     * @return the client
     * @throws PrawnwireException with code {@code missing_api_key} when there is no key
     */
    public Prawnwire build() {
      return new Prawnwire(this);
    }
  }
}
