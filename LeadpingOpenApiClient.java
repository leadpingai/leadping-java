package ai.leadping.openapi;

import ai.leadping.openapi.a2a.A2aRequestBuilder;
import ai.leadping.openapi.analytics.AnalyticsRequestBuilder;
import ai.leadping.openapi.appointments.AppointmentsRequestBuilder;
import ai.leadping.openapi.automations.AutomationsRequestBuilder;
import ai.leadping.openapi.blog.BlogRequestBuilder;
import ai.leadping.openapi.conversations.ConversationsRequestBuilder;
import ai.leadping.openapi.events.EventsRequestBuilder;
import ai.leadping.openapi.feedback.FeedbackRequestBuilder;
import ai.leadping.openapi.googlecalendar.GoogleCalendarRequestBuilder;
import ai.leadping.openapi.invitations.InvitationsRequestBuilder;
import ai.leadping.openapi.leads.LeadsRequestBuilder;
import ai.leadping.openapi.leadstatuschanges.LeadStatusChangesRequestBuilder;
import ai.leadping.openapi.leadstatuses.LeadStatusesRequestBuilder;
import ai.leadping.openapi.messagetemplates.MessageTemplatesRequestBuilder;
import ai.leadping.openapi.notifications.NotificationsRequestBuilder;
import ai.leadping.openapi.organizations.OrganizationsRequestBuilder;
import ai.leadping.openapi.outbound.OutboundRequestBuilder;
import ai.leadping.openapi.paymentmethods.PaymentMethodsRequestBuilder;
import ai.leadping.openapi.phonecall.PhoneCallRequestBuilder;
import ai.leadping.openapi.phonenumbers.PhoneNumbersRequestBuilder;
import ai.leadping.openapi.reports.ReportsRequestBuilder;
import ai.leadping.openapi.sms.SmsRequestBuilder;
import ai.leadping.openapi.sources.SourcesRequestBuilder;
import ai.leadping.openapi.suppressions.SuppressionsRequestBuilder;
import ai.leadping.openapi.tags.TagsRequestBuilder;
import ai.leadping.openapi.telephony.TelephonyRequestBuilder;
import ai.leadping.openapi.transactions.TransactionsRequestBuilder;
import ai.leadping.openapi.usage.UsageRequestBuilder;
import ai.leadping.openapi.users.UsersRequestBuilder;
import ai.leadping.openapi.wallets.WalletsRequestBuilder;
import ai.leadping.openapi.wellknown.WellKnownRequestBuilder;
import com.microsoft.kiota.ApiClientBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.serialization.FormParseNodeFactory;
import com.microsoft.kiota.serialization.FormSerializationWriterFactory;
import com.microsoft.kiota.serialization.JsonParseNodeFactory;
import com.microsoft.kiota.serialization.JsonSerializationWriterFactory;
import com.microsoft.kiota.serialization.MultipartSerializationWriterFactory;
import com.microsoft.kiota.serialization.ParseNodeFactoryRegistry;
import com.microsoft.kiota.serialization.SerializationWriterFactoryRegistry;
import com.microsoft.kiota.serialization.TextParseNodeFactory;
import com.microsoft.kiota.serialization.TextSerializationWriterFactory;
import java.util.HashMap;
import java.util.Objects;
/**
 * The main entry point of the SDK, exposes the configuration and the fluent API.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LeadpingOpenApiClient extends BaseRequestBuilder {
    /**
     * The a2a property
     * @return a {@link A2aRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public A2aRequestBuilder a2a() {
        return new A2aRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The analytics property
     * @return a {@link AnalyticsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AnalyticsRequestBuilder analytics() {
        return new AnalyticsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The appointments property
     * @return a {@link AppointmentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AppointmentsRequestBuilder appointments() {
        return new AppointmentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The automations property
     * @return a {@link AutomationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AutomationsRequestBuilder automations() {
        return new AutomationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The blog property
     * @return a {@link BlogRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BlogRequestBuilder blog() {
        return new BlogRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The conversations property
     * @return a {@link ConversationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConversationsRequestBuilder conversations() {
        return new ConversationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The events property
     * @return a {@link EventsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EventsRequestBuilder events() {
        return new EventsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The feedback property
     * @return a {@link FeedbackRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public FeedbackRequestBuilder feedback() {
        return new FeedbackRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The googleCalendar property
     * @return a {@link GoogleCalendarRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GoogleCalendarRequestBuilder googleCalendar() {
        return new GoogleCalendarRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The invitations property
     * @return a {@link InvitationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvitationsRequestBuilder invitations() {
        return new InvitationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The leads property
     * @return a {@link LeadsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LeadsRequestBuilder leads() {
        return new LeadsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The leadStatusChanges property
     * @return a {@link LeadStatusChangesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LeadStatusChangesRequestBuilder leadStatusChanges() {
        return new LeadStatusChangesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The leadStatuses property
     * @return a {@link LeadStatusesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LeadStatusesRequestBuilder leadStatuses() {
        return new LeadStatusesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The messageTemplates property
     * @return a {@link MessageTemplatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MessageTemplatesRequestBuilder messageTemplates() {
        return new MessageTemplatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The notifications property
     * @return a {@link NotificationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NotificationsRequestBuilder notifications() {
        return new NotificationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The organizations property
     * @return a {@link OrganizationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OrganizationsRequestBuilder organizations() {
        return new OrganizationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The outbound property
     * @return a {@link OutboundRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OutboundRequestBuilder outbound() {
        return new OutboundRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The paymentMethods property
     * @return a {@link PaymentMethodsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentMethodsRequestBuilder paymentMethods() {
        return new PaymentMethodsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The phoneCall property
     * @return a {@link PhoneCallRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PhoneCallRequestBuilder phoneCall() {
        return new PhoneCallRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The phoneNumbers property
     * @return a {@link PhoneNumbersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PhoneNumbersRequestBuilder phoneNumbers() {
        return new PhoneNumbersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The reports property
     * @return a {@link ReportsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReportsRequestBuilder reports() {
        return new ReportsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sms property
     * @return a {@link SmsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SmsRequestBuilder sms() {
        return new SmsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sources property
     * @return a {@link SourcesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SourcesRequestBuilder sources() {
        return new SourcesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The suppressions property
     * @return a {@link SuppressionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SuppressionsRequestBuilder suppressions() {
        return new SuppressionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tags property
     * @return a {@link TagsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TagsRequestBuilder tags() {
        return new TagsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The telephony property
     * @return a {@link TelephonyRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TelephonyRequestBuilder telephony() {
        return new TelephonyRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The transactions property
     * @return a {@link TransactionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TransactionsRequestBuilder transactions() {
        return new TransactionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The usage property
     * @return a {@link UsageRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UsageRequestBuilder usage() {
        return new UsageRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The users property
     * @return a {@link UsersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UsersRequestBuilder users() {
        return new UsersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The wallets property
     * @return a {@link WalletsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WalletsRequestBuilder wallets() {
        return new WalletsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The wellKnown property
     * @return a {@link WellKnownRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WellKnownRequestBuilder wellKnown() {
        return new WellKnownRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link LeadpingOpenApiClient} and sets the default values.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public LeadpingOpenApiClient(@jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}");
        this.pathParameters = new HashMap<>();
        ApiClientBuilder.registerDefaultSerializer(() -> new JsonSerializationWriterFactory());
        ApiClientBuilder.registerDefaultSerializer(() -> new TextSerializationWriterFactory());
        ApiClientBuilder.registerDefaultSerializer(() -> new FormSerializationWriterFactory());
        ApiClientBuilder.registerDefaultSerializer(() -> new MultipartSerializationWriterFactory());
        ApiClientBuilder.registerDefaultDeserializer(() -> new JsonParseNodeFactory());
        ApiClientBuilder.registerDefaultDeserializer(() -> new FormParseNodeFactory());
        ApiClientBuilder.registerDefaultDeserializer(() -> new TextParseNodeFactory());
        if (requestAdapter.getBaseUrl() == null || requestAdapter.getBaseUrl().isEmpty()) {
            requestAdapter.setBaseUrl("https://api.leadping.ai");
        }
        pathParameters.put("baseurl", requestAdapter.getBaseUrl());
    }
}
