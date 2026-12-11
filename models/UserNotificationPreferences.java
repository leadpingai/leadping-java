package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Describes user notification preferences data used in Leadping API requests and responses.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UserNotificationPreferences implements AdditionalDataHolder, Parsable {
    /**
     * Indicates account SMS alerts enabled for the user notification preferences.
     */
    private Boolean accountSmsAlertsEnabled;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Email the assigned agent when a callback is due.
     */
    private Boolean appointmentReminderEmailEnabled;
    /**
     * Send push notifications for due callback appointments.
     */
    private Boolean appointmentReminderEnabled;
    /**
     * Show callback reminder dialogs in the Portal.
     */
    private Boolean appointmentReminderInAppEnabled;
    /**
     * Text the assigned agent when a callback is due, subject to SMS consent.
     */
    private Boolean appointmentReminderSmsEnabled;
    /**
     * Indicates whether automation failed email functionality is enabled for this Leadping user notification preferences.
     */
    private Boolean automationFailedEmailEnabled;
    /**
     * Whether automation failed notifications are enabled for this user notification preferences.
     */
    private Boolean automationFailedEnabled;
    /**
     * Indicates whether automation failed SMS functionality is enabled for this Leadping user notification preferences.
     */
    private Boolean automationFailedSmsEnabled;
    /**
     * Whether billing email is enabled for this user notification preferences.
     */
    private Boolean billingEmailEnabled;
    /**
     * Whether billing SMS is enabled for this user notification preferences.
     */
    private Boolean billingSmsEnabled;
    /**
     * Play a sound in the Portal when an incoming text message arrives.
     */
    private Boolean incomingMessageSoundEnabled;
    /**
     * Indicates whether low wallet balance email functionality is enabled for this Leadping user notification preferences.
     */
    private Boolean lowWalletBalanceEmailEnabled;
    /**
     * Whether low wallet balance notifications are enabled for this user notification preferences.
     */
    private Boolean lowWalletBalanceEnabled;
    /**
     * Indicates whether low wallet balance SMS functionality is enabled for this Leadping user notification preferences.
     */
    private Boolean lowWalletBalanceSmsEnabled;
    /**
     * Indicates whether missed call email functionality is enabled for this Leadping user notification preferences.
     */
    private Boolean missedCallEmailEnabled;
    /**
     * Whether missed call notifications are enabled for this user notification preferences.
     */
    private Boolean missedCallEnabled;
    /**
     * Indicates whether missed call SMS functionality is enabled for this Leadping user notification preferences.
     */
    private Boolean missedCallSmsEnabled;
    /**
     * Whether new lead email is enabled for this user notification preferences.
     */
    private Boolean newLeadEmailEnabled;
    /**
     * Whether new lead notifications are enabled for this user notification preferences.
     */
    private Boolean newLeadEnabled;
    /**
     * Whether new lead SMS is enabled for this user notification preferences.
     */
    private Boolean newLeadSmsEnabled;
    /**
     * Whether payment failed notifications are enabled for this user notification preferences.
     */
    private Boolean paymentFailedEnabled;
    /**
     * Indicates whether payment failed SMS functionality is enabled for this Leadping user notification preferences.
     */
    private Boolean paymentFailedSmsEnabled;
    /**
     * Email alerts when a lead&apos;s first text reply has positive sentiment.
     */
    private Boolean positiveSentimentEmailEnabled;
    /**
     * Send push alerts when a lead&apos;s first text reply has positive sentiment.
     */
    private Boolean positiveSentimentEnabled;
    /**
     * Text alerts for positive first replies, subject to notification SMS consent.
     */
    private Boolean positiveSentimentSmsEnabled;
    /**
     * Whether notification delivery respects the user&apos;s daily quiet hours.
     */
    private Boolean quietHoursEnabled;
    /**
     * The exclusive local end of daily quiet hours.
     */
    private LocalTime quietHoursEnd;
    /**
     * Queue notifications until quiet hours end; when false, skip their external delivery.
     */
    private Boolean quietHoursQueueEnabled;
    /**
     * The inclusive local start of daily quiet hours.
     */
    private LocalTime quietHoursStart;
    /**
     * The time zone used for quiet hours, including daylight saving changes.
     */
    private String quietHoursTimeZoneId;
    /**
     * Show live captions by default when this user views a transcribed call.
     */
    private Boolean showLiveCaptions;
    /**
     * Describes Leadping Consent certificate data used in Leadping API requests and responses.
     */
    private UserNotificationPreferencesSmsConsentCertificate smsConsentCertificate;
    /**
     * Whether the user has consented to receive Leadping account notification SMS messages.
     */
    private Boolean smsConsentOptedIn;
    /**
     * When the user&apos;s Leadping notification SMS consent was last changed.
     */
    private OffsetDateTime smsConsentUpdatedAt;
    /**
     * Indicates whether subscription renewing email functionality is enabled for this Leadping user notification preferences.
     */
    private Boolean subscriptionRenewingEmailEnabled;
    /**
     * Whether subscription renewing notifications are enabled for this user notification preferences.
     */
    private Boolean subscriptionRenewingEnabled;
    /**
     * Indicates whether subscription renewing SMS functionality is enabled for this Leadping user notification preferences.
     */
    private Boolean subscriptionRenewingSmsEnabled;
    /**
     * Whether 10DLC status notifications are enabled for this user notification preferences.
     */
    private Boolean tenDlcStatusEnabled;
    /**
     * Indicates whether unread SMS email functionality is enabled for this Leadping user notification preferences.
     */
    private Boolean unreadSmsEmailEnabled;
    /**
     * Whether unread SMS notifications are enabled for this user notification preferences.
     */
    private Boolean unreadSmsEnabled;
    /**
     * Indicates whether unread SMS SMS functionality is enabled for this Leadping user notification preferences.
     */
    private Boolean unreadSmsSmsEnabled;
    /**
     * Whether usage limit hit notifications are enabled for this user notification preferences.
     */
    private Boolean usageLimitHitEnabled;
    /**
     * Text organization admins when their prepaid wallet runs out of funds.
     */
    private Boolean walletDepletedSmsEnabled;
    /**
     * Instantiates a new {@link UserNotificationPreferences} and sets the default values.
     */
    public UserNotificationPreferences() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UserNotificationPreferences}
     */
    @jakarta.annotation.Nonnull
    public static UserNotificationPreferences createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UserNotificationPreferences();
    }
    /**
     * Gets the accountSmsAlertsEnabled property value. Indicates account SMS alerts enabled for the user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAccountSmsAlertsEnabled() {
        return this.accountSmsAlertsEnabled;
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return this.additionalData;
    }
    /**
     * Gets the appointmentReminderEmailEnabled property value. Email the assigned agent when a callback is due.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAppointmentReminderEmailEnabled() {
        return this.appointmentReminderEmailEnabled;
    }
    /**
     * Gets the appointmentReminderEnabled property value. Send push notifications for due callback appointments.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAppointmentReminderEnabled() {
        return this.appointmentReminderEnabled;
    }
    /**
     * Gets the appointmentReminderInAppEnabled property value. Show callback reminder dialogs in the Portal.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAppointmentReminderInAppEnabled() {
        return this.appointmentReminderInAppEnabled;
    }
    /**
     * Gets the appointmentReminderSmsEnabled property value. Text the assigned agent when a callback is due, subject to SMS consent.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAppointmentReminderSmsEnabled() {
        return this.appointmentReminderSmsEnabled;
    }
    /**
     * Gets the automationFailedEmailEnabled property value. Indicates whether automation failed email functionality is enabled for this Leadping user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomationFailedEmailEnabled() {
        return this.automationFailedEmailEnabled;
    }
    /**
     * Gets the automationFailedEnabled property value. Whether automation failed notifications are enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomationFailedEnabled() {
        return this.automationFailedEnabled;
    }
    /**
     * Gets the automationFailedSmsEnabled property value. Indicates whether automation failed SMS functionality is enabled for this Leadping user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomationFailedSmsEnabled() {
        return this.automationFailedSmsEnabled;
    }
    /**
     * Gets the billingEmailEnabled property value. Whether billing email is enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBillingEmailEnabled() {
        return this.billingEmailEnabled;
    }
    /**
     * Gets the billingSmsEnabled property value. Whether billing SMS is enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBillingSmsEnabled() {
        return this.billingSmsEnabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(43);
        deserializerMap.put("accountSmsAlertsEnabled", (n) -> { this.setAccountSmsAlertsEnabled(n.getBooleanValue()); });
        deserializerMap.put("appointmentReminderEmailEnabled", (n) -> { this.setAppointmentReminderEmailEnabled(n.getBooleanValue()); });
        deserializerMap.put("appointmentReminderEnabled", (n) -> { this.setAppointmentReminderEnabled(n.getBooleanValue()); });
        deserializerMap.put("appointmentReminderInAppEnabled", (n) -> { this.setAppointmentReminderInAppEnabled(n.getBooleanValue()); });
        deserializerMap.put("appointmentReminderSmsEnabled", (n) -> { this.setAppointmentReminderSmsEnabled(n.getBooleanValue()); });
        deserializerMap.put("automationFailedEmailEnabled", (n) -> { this.setAutomationFailedEmailEnabled(n.getBooleanValue()); });
        deserializerMap.put("automationFailedEnabled", (n) -> { this.setAutomationFailedEnabled(n.getBooleanValue()); });
        deserializerMap.put("automationFailedSmsEnabled", (n) -> { this.setAutomationFailedSmsEnabled(n.getBooleanValue()); });
        deserializerMap.put("billingEmailEnabled", (n) -> { this.setBillingEmailEnabled(n.getBooleanValue()); });
        deserializerMap.put("billingSmsEnabled", (n) -> { this.setBillingSmsEnabled(n.getBooleanValue()); });
        deserializerMap.put("incomingMessageSoundEnabled", (n) -> { this.setIncomingMessageSoundEnabled(n.getBooleanValue()); });
        deserializerMap.put("lowWalletBalanceEmailEnabled", (n) -> { this.setLowWalletBalanceEmailEnabled(n.getBooleanValue()); });
        deserializerMap.put("lowWalletBalanceEnabled", (n) -> { this.setLowWalletBalanceEnabled(n.getBooleanValue()); });
        deserializerMap.put("lowWalletBalanceSmsEnabled", (n) -> { this.setLowWalletBalanceSmsEnabled(n.getBooleanValue()); });
        deserializerMap.put("missedCallEmailEnabled", (n) -> { this.setMissedCallEmailEnabled(n.getBooleanValue()); });
        deserializerMap.put("missedCallEnabled", (n) -> { this.setMissedCallEnabled(n.getBooleanValue()); });
        deserializerMap.put("missedCallSmsEnabled", (n) -> { this.setMissedCallSmsEnabled(n.getBooleanValue()); });
        deserializerMap.put("newLeadEmailEnabled", (n) -> { this.setNewLeadEmailEnabled(n.getBooleanValue()); });
        deserializerMap.put("newLeadEnabled", (n) -> { this.setNewLeadEnabled(n.getBooleanValue()); });
        deserializerMap.put("newLeadSmsEnabled", (n) -> { this.setNewLeadSmsEnabled(n.getBooleanValue()); });
        deserializerMap.put("paymentFailedEnabled", (n) -> { this.setPaymentFailedEnabled(n.getBooleanValue()); });
        deserializerMap.put("paymentFailedSmsEnabled", (n) -> { this.setPaymentFailedSmsEnabled(n.getBooleanValue()); });
        deserializerMap.put("positiveSentimentEmailEnabled", (n) -> { this.setPositiveSentimentEmailEnabled(n.getBooleanValue()); });
        deserializerMap.put("positiveSentimentEnabled", (n) -> { this.setPositiveSentimentEnabled(n.getBooleanValue()); });
        deserializerMap.put("positiveSentimentSmsEnabled", (n) -> { this.setPositiveSentimentSmsEnabled(n.getBooleanValue()); });
        deserializerMap.put("quietHoursEnabled", (n) -> { this.setQuietHoursEnabled(n.getBooleanValue()); });
        deserializerMap.put("quietHoursEnd", (n) -> { this.setQuietHoursEnd(n.getLocalTimeValue()); });
        deserializerMap.put("quietHoursQueueEnabled", (n) -> { this.setQuietHoursQueueEnabled(n.getBooleanValue()); });
        deserializerMap.put("quietHoursStart", (n) -> { this.setQuietHoursStart(n.getLocalTimeValue()); });
        deserializerMap.put("quietHoursTimeZoneId", (n) -> { this.setQuietHoursTimeZoneId(n.getStringValue()); });
        deserializerMap.put("showLiveCaptions", (n) -> { this.setShowLiveCaptions(n.getBooleanValue()); });
        deserializerMap.put("smsConsentCertificate", (n) -> { this.setSmsConsentCertificate(n.getObjectValue(UserNotificationPreferencesSmsConsentCertificate::createFromDiscriminatorValue)); });
        deserializerMap.put("smsConsentOptedIn", (n) -> { this.setSmsConsentOptedIn(n.getBooleanValue()); });
        deserializerMap.put("smsConsentUpdatedAt", (n) -> { this.setSmsConsentUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("subscriptionRenewingEmailEnabled", (n) -> { this.setSubscriptionRenewingEmailEnabled(n.getBooleanValue()); });
        deserializerMap.put("subscriptionRenewingEnabled", (n) -> { this.setSubscriptionRenewingEnabled(n.getBooleanValue()); });
        deserializerMap.put("subscriptionRenewingSmsEnabled", (n) -> { this.setSubscriptionRenewingSmsEnabled(n.getBooleanValue()); });
        deserializerMap.put("tenDlcStatusEnabled", (n) -> { this.setTenDlcStatusEnabled(n.getBooleanValue()); });
        deserializerMap.put("unreadSmsEmailEnabled", (n) -> { this.setUnreadSmsEmailEnabled(n.getBooleanValue()); });
        deserializerMap.put("unreadSmsEnabled", (n) -> { this.setUnreadSmsEnabled(n.getBooleanValue()); });
        deserializerMap.put("unreadSmsSmsEnabled", (n) -> { this.setUnreadSmsSmsEnabled(n.getBooleanValue()); });
        deserializerMap.put("usageLimitHitEnabled", (n) -> { this.setUsageLimitHitEnabled(n.getBooleanValue()); });
        deserializerMap.put("walletDepletedSmsEnabled", (n) -> { this.setWalletDepletedSmsEnabled(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the incomingMessageSoundEnabled property value. Play a sound in the Portal when an incoming text message arrives.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIncomingMessageSoundEnabled() {
        return this.incomingMessageSoundEnabled;
    }
    /**
     * Gets the lowWalletBalanceEmailEnabled property value. Indicates whether low wallet balance email functionality is enabled for this Leadping user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLowWalletBalanceEmailEnabled() {
        return this.lowWalletBalanceEmailEnabled;
    }
    /**
     * Gets the lowWalletBalanceEnabled property value. Whether low wallet balance notifications are enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLowWalletBalanceEnabled() {
        return this.lowWalletBalanceEnabled;
    }
    /**
     * Gets the lowWalletBalanceSmsEnabled property value. Indicates whether low wallet balance SMS functionality is enabled for this Leadping user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLowWalletBalanceSmsEnabled() {
        return this.lowWalletBalanceSmsEnabled;
    }
    /**
     * Gets the missedCallEmailEnabled property value. Indicates whether missed call email functionality is enabled for this Leadping user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMissedCallEmailEnabled() {
        return this.missedCallEmailEnabled;
    }
    /**
     * Gets the missedCallEnabled property value. Whether missed call notifications are enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMissedCallEnabled() {
        return this.missedCallEnabled;
    }
    /**
     * Gets the missedCallSmsEnabled property value. Indicates whether missed call SMS functionality is enabled for this Leadping user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMissedCallSmsEnabled() {
        return this.missedCallSmsEnabled;
    }
    /**
     * Gets the newLeadEmailEnabled property value. Whether new lead email is enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNewLeadEmailEnabled() {
        return this.newLeadEmailEnabled;
    }
    /**
     * Gets the newLeadEnabled property value. Whether new lead notifications are enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNewLeadEnabled() {
        return this.newLeadEnabled;
    }
    /**
     * Gets the newLeadSmsEnabled property value. Whether new lead SMS is enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNewLeadSmsEnabled() {
        return this.newLeadSmsEnabled;
    }
    /**
     * Gets the paymentFailedEnabled property value. Whether payment failed notifications are enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPaymentFailedEnabled() {
        return this.paymentFailedEnabled;
    }
    /**
     * Gets the paymentFailedSmsEnabled property value. Indicates whether payment failed SMS functionality is enabled for this Leadping user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPaymentFailedSmsEnabled() {
        return this.paymentFailedSmsEnabled;
    }
    /**
     * Gets the positiveSentimentEmailEnabled property value. Email alerts when a lead&apos;s first text reply has positive sentiment.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPositiveSentimentEmailEnabled() {
        return this.positiveSentimentEmailEnabled;
    }
    /**
     * Gets the positiveSentimentEnabled property value. Send push alerts when a lead&apos;s first text reply has positive sentiment.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPositiveSentimentEnabled() {
        return this.positiveSentimentEnabled;
    }
    /**
     * Gets the positiveSentimentSmsEnabled property value. Text alerts for positive first replies, subject to notification SMS consent.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPositiveSentimentSmsEnabled() {
        return this.positiveSentimentSmsEnabled;
    }
    /**
     * Gets the quietHoursEnabled property value. Whether notification delivery respects the user&apos;s daily quiet hours.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getQuietHoursEnabled() {
        return this.quietHoursEnabled;
    }
    /**
     * Gets the quietHoursEnd property value. The exclusive local end of daily quiet hours.
     * @return a {@link LocalTime}
     */
    @jakarta.annotation.Nullable
    public LocalTime getQuietHoursEnd() {
        return this.quietHoursEnd;
    }
    /**
     * Gets the quietHoursQueueEnabled property value. Queue notifications until quiet hours end; when false, skip their external delivery.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getQuietHoursQueueEnabled() {
        return this.quietHoursQueueEnabled;
    }
    /**
     * Gets the quietHoursStart property value. The inclusive local start of daily quiet hours.
     * @return a {@link LocalTime}
     */
    @jakarta.annotation.Nullable
    public LocalTime getQuietHoursStart() {
        return this.quietHoursStart;
    }
    /**
     * Gets the quietHoursTimeZoneId property value. The time zone used for quiet hours, including daylight saving changes.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getQuietHoursTimeZoneId() {
        return this.quietHoursTimeZoneId;
    }
    /**
     * Gets the showLiveCaptions property value. Show live captions by default when this user views a transcribed call.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getShowLiveCaptions() {
        return this.showLiveCaptions;
    }
    /**
     * Gets the smsConsentCertificate property value. Describes Leadping Consent certificate data used in Leadping API requests and responses.
     * @return a {@link UserNotificationPreferencesSmsConsentCertificate}
     */
    @jakarta.annotation.Nullable
    public UserNotificationPreferencesSmsConsentCertificate getSmsConsentCertificate() {
        return this.smsConsentCertificate;
    }
    /**
     * Gets the smsConsentOptedIn property value. Whether the user has consented to receive Leadping account notification SMS messages.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSmsConsentOptedIn() {
        return this.smsConsentOptedIn;
    }
    /**
     * Gets the smsConsentUpdatedAt property value. When the user&apos;s Leadping notification SMS consent was last changed.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSmsConsentUpdatedAt() {
        return this.smsConsentUpdatedAt;
    }
    /**
     * Gets the subscriptionRenewingEmailEnabled property value. Indicates whether subscription renewing email functionality is enabled for this Leadping user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSubscriptionRenewingEmailEnabled() {
        return this.subscriptionRenewingEmailEnabled;
    }
    /**
     * Gets the subscriptionRenewingEnabled property value. Whether subscription renewing notifications are enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSubscriptionRenewingEnabled() {
        return this.subscriptionRenewingEnabled;
    }
    /**
     * Gets the subscriptionRenewingSmsEnabled property value. Indicates whether subscription renewing SMS functionality is enabled for this Leadping user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSubscriptionRenewingSmsEnabled() {
        return this.subscriptionRenewingSmsEnabled;
    }
    /**
     * Gets the tenDlcStatusEnabled property value. Whether 10DLC status notifications are enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getTenDlcStatusEnabled() {
        return this.tenDlcStatusEnabled;
    }
    /**
     * Gets the unreadSmsEmailEnabled property value. Indicates whether unread SMS email functionality is enabled for this Leadping user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getUnreadSmsEmailEnabled() {
        return this.unreadSmsEmailEnabled;
    }
    /**
     * Gets the unreadSmsEnabled property value. Whether unread SMS notifications are enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getUnreadSmsEnabled() {
        return this.unreadSmsEnabled;
    }
    /**
     * Gets the unreadSmsSmsEnabled property value. Indicates whether unread SMS SMS functionality is enabled for this Leadping user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getUnreadSmsSmsEnabled() {
        return this.unreadSmsSmsEnabled;
    }
    /**
     * Gets the usageLimitHitEnabled property value. Whether usage limit hit notifications are enabled for this user notification preferences.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getUsageLimitHitEnabled() {
        return this.usageLimitHitEnabled;
    }
    /**
     * Gets the walletDepletedSmsEnabled property value. Text organization admins when their prepaid wallet runs out of funds.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getWalletDepletedSmsEnabled() {
        return this.walletDepletedSmsEnabled;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("accountSmsAlertsEnabled", this.getAccountSmsAlertsEnabled());
        writer.writeBooleanValue("appointmentReminderEmailEnabled", this.getAppointmentReminderEmailEnabled());
        writer.writeBooleanValue("appointmentReminderEnabled", this.getAppointmentReminderEnabled());
        writer.writeBooleanValue("appointmentReminderInAppEnabled", this.getAppointmentReminderInAppEnabled());
        writer.writeBooleanValue("appointmentReminderSmsEnabled", this.getAppointmentReminderSmsEnabled());
        writer.writeBooleanValue("automationFailedEmailEnabled", this.getAutomationFailedEmailEnabled());
        writer.writeBooleanValue("automationFailedEnabled", this.getAutomationFailedEnabled());
        writer.writeBooleanValue("automationFailedSmsEnabled", this.getAutomationFailedSmsEnabled());
        writer.writeBooleanValue("billingEmailEnabled", this.getBillingEmailEnabled());
        writer.writeBooleanValue("billingSmsEnabled", this.getBillingSmsEnabled());
        writer.writeBooleanValue("incomingMessageSoundEnabled", this.getIncomingMessageSoundEnabled());
        writer.writeBooleanValue("lowWalletBalanceEmailEnabled", this.getLowWalletBalanceEmailEnabled());
        writer.writeBooleanValue("lowWalletBalanceEnabled", this.getLowWalletBalanceEnabled());
        writer.writeBooleanValue("lowWalletBalanceSmsEnabled", this.getLowWalletBalanceSmsEnabled());
        writer.writeBooleanValue("missedCallEmailEnabled", this.getMissedCallEmailEnabled());
        writer.writeBooleanValue("missedCallEnabled", this.getMissedCallEnabled());
        writer.writeBooleanValue("missedCallSmsEnabled", this.getMissedCallSmsEnabled());
        writer.writeBooleanValue("newLeadEmailEnabled", this.getNewLeadEmailEnabled());
        writer.writeBooleanValue("newLeadEnabled", this.getNewLeadEnabled());
        writer.writeBooleanValue("newLeadSmsEnabled", this.getNewLeadSmsEnabled());
        writer.writeBooleanValue("paymentFailedEnabled", this.getPaymentFailedEnabled());
        writer.writeBooleanValue("paymentFailedSmsEnabled", this.getPaymentFailedSmsEnabled());
        writer.writeBooleanValue("positiveSentimentEmailEnabled", this.getPositiveSentimentEmailEnabled());
        writer.writeBooleanValue("positiveSentimentEnabled", this.getPositiveSentimentEnabled());
        writer.writeBooleanValue("positiveSentimentSmsEnabled", this.getPositiveSentimentSmsEnabled());
        writer.writeBooleanValue("quietHoursEnabled", this.getQuietHoursEnabled());
        writer.writeLocalTimeValue("quietHoursEnd", this.getQuietHoursEnd());
        writer.writeBooleanValue("quietHoursQueueEnabled", this.getQuietHoursQueueEnabled());
        writer.writeLocalTimeValue("quietHoursStart", this.getQuietHoursStart());
        writer.writeStringValue("quietHoursTimeZoneId", this.getQuietHoursTimeZoneId());
        writer.writeBooleanValue("showLiveCaptions", this.getShowLiveCaptions());
        writer.writeObjectValue("smsConsentCertificate", this.getSmsConsentCertificate());
        writer.writeBooleanValue("smsConsentOptedIn", this.getSmsConsentOptedIn());
        writer.writeOffsetDateTimeValue("smsConsentUpdatedAt", this.getSmsConsentUpdatedAt());
        writer.writeBooleanValue("subscriptionRenewingEmailEnabled", this.getSubscriptionRenewingEmailEnabled());
        writer.writeBooleanValue("subscriptionRenewingEnabled", this.getSubscriptionRenewingEnabled());
        writer.writeBooleanValue("subscriptionRenewingSmsEnabled", this.getSubscriptionRenewingSmsEnabled());
        writer.writeBooleanValue("tenDlcStatusEnabled", this.getTenDlcStatusEnabled());
        writer.writeBooleanValue("unreadSmsEmailEnabled", this.getUnreadSmsEmailEnabled());
        writer.writeBooleanValue("unreadSmsEnabled", this.getUnreadSmsEnabled());
        writer.writeBooleanValue("unreadSmsSmsEnabled", this.getUnreadSmsSmsEnabled());
        writer.writeBooleanValue("usageLimitHitEnabled", this.getUsageLimitHitEnabled());
        writer.writeBooleanValue("walletDepletedSmsEnabled", this.getWalletDepletedSmsEnabled());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the accountSmsAlertsEnabled property value. Indicates account SMS alerts enabled for the user notification preferences.
     * @param value Value to set for the accountSmsAlertsEnabled property.
     */
    public void setAccountSmsAlertsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.accountSmsAlertsEnabled = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the appointmentReminderEmailEnabled property value. Email the assigned agent when a callback is due.
     * @param value Value to set for the appointmentReminderEmailEnabled property.
     */
    public void setAppointmentReminderEmailEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.appointmentReminderEmailEnabled = value;
    }
    /**
     * Sets the appointmentReminderEnabled property value. Send push notifications for due callback appointments.
     * @param value Value to set for the appointmentReminderEnabled property.
     */
    public void setAppointmentReminderEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.appointmentReminderEnabled = value;
    }
    /**
     * Sets the appointmentReminderInAppEnabled property value. Show callback reminder dialogs in the Portal.
     * @param value Value to set for the appointmentReminderInAppEnabled property.
     */
    public void setAppointmentReminderInAppEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.appointmentReminderInAppEnabled = value;
    }
    /**
     * Sets the appointmentReminderSmsEnabled property value. Text the assigned agent when a callback is due, subject to SMS consent.
     * @param value Value to set for the appointmentReminderSmsEnabled property.
     */
    public void setAppointmentReminderSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.appointmentReminderSmsEnabled = value;
    }
    /**
     * Sets the automationFailedEmailEnabled property value. Indicates whether automation failed email functionality is enabled for this Leadping user notification preferences.
     * @param value Value to set for the automationFailedEmailEnabled property.
     */
    public void setAutomationFailedEmailEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.automationFailedEmailEnabled = value;
    }
    /**
     * Sets the automationFailedEnabled property value. Whether automation failed notifications are enabled for this user notification preferences.
     * @param value Value to set for the automationFailedEnabled property.
     */
    public void setAutomationFailedEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.automationFailedEnabled = value;
    }
    /**
     * Sets the automationFailedSmsEnabled property value. Indicates whether automation failed SMS functionality is enabled for this Leadping user notification preferences.
     * @param value Value to set for the automationFailedSmsEnabled property.
     */
    public void setAutomationFailedSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.automationFailedSmsEnabled = value;
    }
    /**
     * Sets the billingEmailEnabled property value. Whether billing email is enabled for this user notification preferences.
     * @param value Value to set for the billingEmailEnabled property.
     */
    public void setBillingEmailEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.billingEmailEnabled = value;
    }
    /**
     * Sets the billingSmsEnabled property value. Whether billing SMS is enabled for this user notification preferences.
     * @param value Value to set for the billingSmsEnabled property.
     */
    public void setBillingSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.billingSmsEnabled = value;
    }
    /**
     * Sets the incomingMessageSoundEnabled property value. Play a sound in the Portal when an incoming text message arrives.
     * @param value Value to set for the incomingMessageSoundEnabled property.
     */
    public void setIncomingMessageSoundEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.incomingMessageSoundEnabled = value;
    }
    /**
     * Sets the lowWalletBalanceEmailEnabled property value. Indicates whether low wallet balance email functionality is enabled for this Leadping user notification preferences.
     * @param value Value to set for the lowWalletBalanceEmailEnabled property.
     */
    public void setLowWalletBalanceEmailEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.lowWalletBalanceEmailEnabled = value;
    }
    /**
     * Sets the lowWalletBalanceEnabled property value. Whether low wallet balance notifications are enabled for this user notification preferences.
     * @param value Value to set for the lowWalletBalanceEnabled property.
     */
    public void setLowWalletBalanceEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.lowWalletBalanceEnabled = value;
    }
    /**
     * Sets the lowWalletBalanceSmsEnabled property value. Indicates whether low wallet balance SMS functionality is enabled for this Leadping user notification preferences.
     * @param value Value to set for the lowWalletBalanceSmsEnabled property.
     */
    public void setLowWalletBalanceSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.lowWalletBalanceSmsEnabled = value;
    }
    /**
     * Sets the missedCallEmailEnabled property value. Indicates whether missed call email functionality is enabled for this Leadping user notification preferences.
     * @param value Value to set for the missedCallEmailEnabled property.
     */
    public void setMissedCallEmailEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.missedCallEmailEnabled = value;
    }
    /**
     * Sets the missedCallEnabled property value. Whether missed call notifications are enabled for this user notification preferences.
     * @param value Value to set for the missedCallEnabled property.
     */
    public void setMissedCallEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.missedCallEnabled = value;
    }
    /**
     * Sets the missedCallSmsEnabled property value. Indicates whether missed call SMS functionality is enabled for this Leadping user notification preferences.
     * @param value Value to set for the missedCallSmsEnabled property.
     */
    public void setMissedCallSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.missedCallSmsEnabled = value;
    }
    /**
     * Sets the newLeadEmailEnabled property value. Whether new lead email is enabled for this user notification preferences.
     * @param value Value to set for the newLeadEmailEnabled property.
     */
    public void setNewLeadEmailEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.newLeadEmailEnabled = value;
    }
    /**
     * Sets the newLeadEnabled property value. Whether new lead notifications are enabled for this user notification preferences.
     * @param value Value to set for the newLeadEnabled property.
     */
    public void setNewLeadEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.newLeadEnabled = value;
    }
    /**
     * Sets the newLeadSmsEnabled property value. Whether new lead SMS is enabled for this user notification preferences.
     * @param value Value to set for the newLeadSmsEnabled property.
     */
    public void setNewLeadSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.newLeadSmsEnabled = value;
    }
    /**
     * Sets the paymentFailedEnabled property value. Whether payment failed notifications are enabled for this user notification preferences.
     * @param value Value to set for the paymentFailedEnabled property.
     */
    public void setPaymentFailedEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.paymentFailedEnabled = value;
    }
    /**
     * Sets the paymentFailedSmsEnabled property value. Indicates whether payment failed SMS functionality is enabled for this Leadping user notification preferences.
     * @param value Value to set for the paymentFailedSmsEnabled property.
     */
    public void setPaymentFailedSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.paymentFailedSmsEnabled = value;
    }
    /**
     * Sets the positiveSentimentEmailEnabled property value. Email alerts when a lead&apos;s first text reply has positive sentiment.
     * @param value Value to set for the positiveSentimentEmailEnabled property.
     */
    public void setPositiveSentimentEmailEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.positiveSentimentEmailEnabled = value;
    }
    /**
     * Sets the positiveSentimentEnabled property value. Send push alerts when a lead&apos;s first text reply has positive sentiment.
     * @param value Value to set for the positiveSentimentEnabled property.
     */
    public void setPositiveSentimentEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.positiveSentimentEnabled = value;
    }
    /**
     * Sets the positiveSentimentSmsEnabled property value. Text alerts for positive first replies, subject to notification SMS consent.
     * @param value Value to set for the positiveSentimentSmsEnabled property.
     */
    public void setPositiveSentimentSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.positiveSentimentSmsEnabled = value;
    }
    /**
     * Sets the quietHoursEnabled property value. Whether notification delivery respects the user&apos;s daily quiet hours.
     * @param value Value to set for the quietHoursEnabled property.
     */
    public void setQuietHoursEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.quietHoursEnabled = value;
    }
    /**
     * Sets the quietHoursEnd property value. The exclusive local end of daily quiet hours.
     * @param value Value to set for the quietHoursEnd property.
     */
    public void setQuietHoursEnd(@jakarta.annotation.Nullable final LocalTime value) {
        this.quietHoursEnd = value;
    }
    /**
     * Sets the quietHoursQueueEnabled property value. Queue notifications until quiet hours end; when false, skip their external delivery.
     * @param value Value to set for the quietHoursQueueEnabled property.
     */
    public void setQuietHoursQueueEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.quietHoursQueueEnabled = value;
    }
    /**
     * Sets the quietHoursStart property value. The inclusive local start of daily quiet hours.
     * @param value Value to set for the quietHoursStart property.
     */
    public void setQuietHoursStart(@jakarta.annotation.Nullable final LocalTime value) {
        this.quietHoursStart = value;
    }
    /**
     * Sets the quietHoursTimeZoneId property value. The time zone used for quiet hours, including daylight saving changes.
     * @param value Value to set for the quietHoursTimeZoneId property.
     */
    public void setQuietHoursTimeZoneId(@jakarta.annotation.Nullable final String value) {
        this.quietHoursTimeZoneId = value;
    }
    /**
     * Sets the showLiveCaptions property value. Show live captions by default when this user views a transcribed call.
     * @param value Value to set for the showLiveCaptions property.
     */
    public void setShowLiveCaptions(@jakarta.annotation.Nullable final Boolean value) {
        this.showLiveCaptions = value;
    }
    /**
     * Sets the smsConsentCertificate property value. Describes Leadping Consent certificate data used in Leadping API requests and responses.
     * @param value Value to set for the smsConsentCertificate property.
     */
    public void setSmsConsentCertificate(@jakarta.annotation.Nullable final UserNotificationPreferencesSmsConsentCertificate value) {
        this.smsConsentCertificate = value;
    }
    /**
     * Sets the smsConsentOptedIn property value. Whether the user has consented to receive Leadping account notification SMS messages.
     * @param value Value to set for the smsConsentOptedIn property.
     */
    public void setSmsConsentOptedIn(@jakarta.annotation.Nullable final Boolean value) {
        this.smsConsentOptedIn = value;
    }
    /**
     * Sets the smsConsentUpdatedAt property value. When the user&apos;s Leadping notification SMS consent was last changed.
     * @param value Value to set for the smsConsentUpdatedAt property.
     */
    public void setSmsConsentUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.smsConsentUpdatedAt = value;
    }
    /**
     * Sets the subscriptionRenewingEmailEnabled property value. Indicates whether subscription renewing email functionality is enabled for this Leadping user notification preferences.
     * @param value Value to set for the subscriptionRenewingEmailEnabled property.
     */
    public void setSubscriptionRenewingEmailEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.subscriptionRenewingEmailEnabled = value;
    }
    /**
     * Sets the subscriptionRenewingEnabled property value. Whether subscription renewing notifications are enabled for this user notification preferences.
     * @param value Value to set for the subscriptionRenewingEnabled property.
     */
    public void setSubscriptionRenewingEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.subscriptionRenewingEnabled = value;
    }
    /**
     * Sets the subscriptionRenewingSmsEnabled property value. Indicates whether subscription renewing SMS functionality is enabled for this Leadping user notification preferences.
     * @param value Value to set for the subscriptionRenewingSmsEnabled property.
     */
    public void setSubscriptionRenewingSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.subscriptionRenewingSmsEnabled = value;
    }
    /**
     * Sets the tenDlcStatusEnabled property value. Whether 10DLC status notifications are enabled for this user notification preferences.
     * @param value Value to set for the tenDlcStatusEnabled property.
     */
    public void setTenDlcStatusEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.tenDlcStatusEnabled = value;
    }
    /**
     * Sets the unreadSmsEmailEnabled property value. Indicates whether unread SMS email functionality is enabled for this Leadping user notification preferences.
     * @param value Value to set for the unreadSmsEmailEnabled property.
     */
    public void setUnreadSmsEmailEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.unreadSmsEmailEnabled = value;
    }
    /**
     * Sets the unreadSmsEnabled property value. Whether unread SMS notifications are enabled for this user notification preferences.
     * @param value Value to set for the unreadSmsEnabled property.
     */
    public void setUnreadSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.unreadSmsEnabled = value;
    }
    /**
     * Sets the unreadSmsSmsEnabled property value. Indicates whether unread SMS SMS functionality is enabled for this Leadping user notification preferences.
     * @param value Value to set for the unreadSmsSmsEnabled property.
     */
    public void setUnreadSmsSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.unreadSmsSmsEnabled = value;
    }
    /**
     * Sets the usageLimitHitEnabled property value. Whether usage limit hit notifications are enabled for this user notification preferences.
     * @param value Value to set for the usageLimitHitEnabled property.
     */
    public void setUsageLimitHitEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.usageLimitHitEnabled = value;
    }
    /**
     * Sets the walletDepletedSmsEnabled property value. Text organization admins when their prepaid wallet runs out of funds.
     * @param value Value to set for the walletDepletedSmsEnabled property.
     */
    public void setWalletDepletedSmsEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.walletDepletedSmsEnabled = value;
    }
}
