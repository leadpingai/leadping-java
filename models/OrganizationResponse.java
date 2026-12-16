package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Describes organization profile data returned by Leadping.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationResponse implements AdditionalDataHolder, Parsable {
    /**
     * Current wallet balance available to the organization.
     */
    private Double accountBalance;
    /**
     * Describes organization activation state data used in Leadping API requests and responses.
     */
    private OrganizationResponseActivation activation;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     */
    private OrganizationResponseAddress address;
    /**
     * Restores the previous status after the last upcoming appointment completes or becomes overdue.
     */
    private Boolean automaticallyClearAppointmentSet;
    /**
     * Sets the lead to Appointment set when an appointment is created.
     */
    private Boolean automaticallyMarkAppointmentSet;
    /**
     * Automatically advances new leads after a confirmed outbound call attempt. Enabled by default.
     */
    private Boolean automaticallyMarkLeadsCalled;
    /**
     * Automatically advances new leads when an outbound message is delivered.
     */
    private Boolean automaticallyMarkLeadsMessaged;
    /**
     * Wallet refill amount charged when automatic refill is triggered.
     */
    private Double autoRefillAmount;
    /**
     * Indicates whether automatic wallet refill is enabled for the organization.
     */
    private Boolean autoRefillEnabled;
    /**
     * Wallet balance threshold that triggers automatic refill.
     */
    private Double autoRefillTrigger;
    /**
     * Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     */
    private OrganizationResponseBillingAddress billingAddress;
    /**
     * Stored billing contact email for the organization.
     */
    private String billingContactEmail;
    /**
     * Name used for invoices, receipts, and payment processor billing records.
     */
    private String billingName;
    /**
     * Identifies the Leadping subscription plan that determines organization features, allowances, and billing behavior.
     */
    private OrganizationResponseBillingPlan billingPlan;
    /**
     * Customer-safe billing state for a Leadping organization.
     */
    private OrganizationResponseBillingState billingState;
    /**
     * Tax identifier printed on billing documents. This may differ from the organization verification EIN.
     */
    private String billingTaxId;
    /**
     * Destination status for outbound call attempts. Null uses the built-in Called status.
     */
    private String calledLeadStatusId;
    /**
     * Organization preferences for call recording, transcription and AI summaries.
     */
    private OrganizationCallingSettings callingSettings;
    /**
     * Describes organization compliance policy data used in Leadping API requests and responses.
     */
    private OrganizationResponseCompliancePolicy compliancePolicy;
    /**
     * UTC timestamp when the resource was created.
     */
    private OffsetDateTime createdAt;
    /**
     * Human-readable description that explains this organization profile response to API users.
     */
    private String description;
    /**
     * Domain name connected to the organization website or activation workflow.
     */
    private String domain;
    /**
     * Days to look back when rejecting duplicate submissions across the organization. Zero allows duplicates.
     */
    private Integer duplicateLeadLookbackDays;
    /**
     * Employer Identification Number used for organization and 10DLC verification.
     */
    private String ein;
    /**
     * Extends an identifier-and-name resource reference with an optional string value used for display or selection metadata.
     */
    private OrganizationResponseEinDocument einDocument;
    /**
     * Indicates whether this organization profile response is active and available in the Leadping API.
     */
    private Boolean enabled;
    /**
     * Contact-address states excluded from new lead intake across this organization.
     */
    private java.util.List<String> excludedStates;
    /**
     * Stable unique identifier of the resource.
     */
    private String id;
    /**
     * Whether this record belongs to demo data.
     */
    private Boolean isDemo;
    /**
     * Wallet balance in USD at or below which the organization receives a low-balance warning.
     */
    private Double lowBalanceWarningThreshold;
    /**
     * Destination status for delivered outbound messages.
     */
    private String messagedLeadStatusId;
    /**
     * UTC timestamp when the resource was last modified, or null when it has not been updated.
     */
    private OffsetDateTime modifiedAt;
    /**
     * Human-readable display name of the resource.
     */
    private String name;
    /**
     * Statuses excluded from Next call.
     */
    private java.util.List<String> nextCallExcludedStatusIds;
    /**
     * Tags that exclude a lead from Next call.
     */
    private java.util.List<String> nextCallExcludedTagIds;
    /**
     * Additional statuses eligible for Next call.
     */
    private java.util.List<String> nextCallIncludedStatusIds;
    /**
     * Phone details for the lead, user, or organization represented by this organization profile response.
     */
    private String phone;
    /**
     * Phone numbers assigned to this organization.
     */
    private java.util.List<IdNameValue> phones;
    /**
     * Alternate organization name or DBA shown in Leadping.
     */
    private String secondaryName;
    /**
     * Describes a user&apos;s progress through required Leadping profile and account setup tasks.
     */
    private OrganizationResponseSetupStatus setupStatus;
    /**
     * Identifies a discrete billing, telephony, compliance, or configuration stage in organization provisioning.
     */
    private OrganizationResponseSetupStep setupStep;
    /**
     * Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     */
    private OrganizationResponseSite site;
    /**
     * Describes an organization&apos;s account lifecycle and whether it can actively use Leadping services.
     */
    private OrganizationResponseStatus status;
    /**
     * Describes an organization&apos;s billing subscription lifecycle, including trial, active, delinquent, canceled, and expired states.
     */
    private OrganizationResponseSubscriptionStatus subscriptionStatus;
    /**
     * Default timezone for organization reporting and display when a user has no personal preference.
     */
    private String timeZoneId;
    /**
     * Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     */
    private OrganizationResponseUser user;
    /**
     * Industry vertical used for lead routing, compliance review, and reporting.
     */
    private String vertical;
    /**
     * Organization website URL used for compliance, brand review, and lead attribution.
     */
    private String website;
    /**
     * Instantiates a new {@link OrganizationResponse} and sets the default values.
     */
    public OrganizationResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationResponse}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationResponse();
    }
    /**
     * Gets the accountBalance property value. Current wallet balance available to the organization.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAccountBalance() {
        return this.accountBalance;
    }
    /**
     * Gets the activation property value. Describes organization activation state data used in Leadping API requests and responses.
     * @return a {@link OrganizationResponseActivation}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseActivation getActivation() {
        return this.activation;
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
     * Gets the address property value. Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     * @return a {@link OrganizationResponseAddress}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseAddress getAddress() {
        return this.address;
    }
    /**
     * Gets the automaticallyClearAppointmentSet property value. Restores the previous status after the last upcoming appointment completes or becomes overdue.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomaticallyClearAppointmentSet() {
        return this.automaticallyClearAppointmentSet;
    }
    /**
     * Gets the automaticallyMarkAppointmentSet property value. Sets the lead to Appointment set when an appointment is created.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomaticallyMarkAppointmentSet() {
        return this.automaticallyMarkAppointmentSet;
    }
    /**
     * Gets the automaticallyMarkLeadsCalled property value. Automatically advances new leads after a confirmed outbound call attempt. Enabled by default.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomaticallyMarkLeadsCalled() {
        return this.automaticallyMarkLeadsCalled;
    }
    /**
     * Gets the automaticallyMarkLeadsMessaged property value. Automatically advances new leads when an outbound message is delivered.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomaticallyMarkLeadsMessaged() {
        return this.automaticallyMarkLeadsMessaged;
    }
    /**
     * Gets the autoRefillAmount property value. Wallet refill amount charged when automatic refill is triggered.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAutoRefillAmount() {
        return this.autoRefillAmount;
    }
    /**
     * Gets the autoRefillEnabled property value. Indicates whether automatic wallet refill is enabled for the organization.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoRefillEnabled() {
        return this.autoRefillEnabled;
    }
    /**
     * Gets the autoRefillTrigger property value. Wallet balance threshold that triggers automatic refill.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAutoRefillTrigger() {
        return this.autoRefillTrigger;
    }
    /**
     * Gets the billingAddress property value. Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     * @return a {@link OrganizationResponseBillingAddress}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseBillingAddress getBillingAddress() {
        return this.billingAddress;
    }
    /**
     * Gets the billingContactEmail property value. Stored billing contact email for the organization.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBillingContactEmail() {
        return this.billingContactEmail;
    }
    /**
     * Gets the billingName property value. Name used for invoices, receipts, and payment processor billing records.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBillingName() {
        return this.billingName;
    }
    /**
     * Gets the billingPlan property value. Identifies the Leadping subscription plan that determines organization features, allowances, and billing behavior.
     * @return a {@link OrganizationResponseBillingPlan}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseBillingPlan getBillingPlan() {
        return this.billingPlan;
    }
    /**
     * Gets the billingState property value. Customer-safe billing state for a Leadping organization.
     * @return a {@link OrganizationResponseBillingState}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseBillingState getBillingState() {
        return this.billingState;
    }
    /**
     * Gets the billingTaxId property value. Tax identifier printed on billing documents. This may differ from the organization verification EIN.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBillingTaxId() {
        return this.billingTaxId;
    }
    /**
     * Gets the calledLeadStatusId property value. Destination status for outbound call attempts. Null uses the built-in Called status.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCalledLeadStatusId() {
        return this.calledLeadStatusId;
    }
    /**
     * Gets the callingSettings property value. Organization preferences for call recording, transcription and AI summaries.
     * @return a {@link OrganizationCallingSettings}
     */
    @jakarta.annotation.Nullable
    public OrganizationCallingSettings getCallingSettings() {
        return this.callingSettings;
    }
    /**
     * Gets the compliancePolicy property value. Describes organization compliance policy data used in Leadping API requests and responses.
     * @return a {@link OrganizationResponseCompliancePolicy}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseCompliancePolicy getCompliancePolicy() {
        return this.compliancePolicy;
    }
    /**
     * Gets the createdAt property value. UTC timestamp when the resource was created.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the description property value. Human-readable description that explains this organization profile response to API users.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the domain property value. Domain name connected to the organization website or activation workflow.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDomain() {
        return this.domain;
    }
    /**
     * Gets the duplicateLeadLookbackDays property value. Days to look back when rejecting duplicate submissions across the organization. Zero allows duplicates.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getDuplicateLeadLookbackDays() {
        return this.duplicateLeadLookbackDays;
    }
    /**
     * Gets the ein property value. Employer Identification Number used for organization and 10DLC verification.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEin() {
        return this.ein;
    }
    /**
     * Gets the einDocument property value. Extends an identifier-and-name resource reference with an optional string value used for display or selection metadata.
     * @return a {@link OrganizationResponseEinDocument}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseEinDocument getEinDocument() {
        return this.einDocument;
    }
    /**
     * Gets the enabled property value. Indicates whether this organization profile response is active and available in the Leadping API.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * Gets the excludedStates property value. Contact-address states excluded from new lead intake across this organization.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getExcludedStates() {
        return this.excludedStates;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(48);
        deserializerMap.put("accountBalance", (n) -> { this.setAccountBalance(n.getDoubleValue()); });
        deserializerMap.put("activation", (n) -> { this.setActivation(n.getObjectValue(OrganizationResponseActivation::createFromDiscriminatorValue)); });
        deserializerMap.put("address", (n) -> { this.setAddress(n.getObjectValue(OrganizationResponseAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("automaticallyClearAppointmentSet", (n) -> { this.setAutomaticallyClearAppointmentSet(n.getBooleanValue()); });
        deserializerMap.put("automaticallyMarkAppointmentSet", (n) -> { this.setAutomaticallyMarkAppointmentSet(n.getBooleanValue()); });
        deserializerMap.put("automaticallyMarkLeadsCalled", (n) -> { this.setAutomaticallyMarkLeadsCalled(n.getBooleanValue()); });
        deserializerMap.put("automaticallyMarkLeadsMessaged", (n) -> { this.setAutomaticallyMarkLeadsMessaged(n.getBooleanValue()); });
        deserializerMap.put("autoRefillAmount", (n) -> { this.setAutoRefillAmount(n.getDoubleValue()); });
        deserializerMap.put("autoRefillEnabled", (n) -> { this.setAutoRefillEnabled(n.getBooleanValue()); });
        deserializerMap.put("autoRefillTrigger", (n) -> { this.setAutoRefillTrigger(n.getDoubleValue()); });
        deserializerMap.put("billingAddress", (n) -> { this.setBillingAddress(n.getObjectValue(OrganizationResponseBillingAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("billingContactEmail", (n) -> { this.setBillingContactEmail(n.getStringValue()); });
        deserializerMap.put("billingName", (n) -> { this.setBillingName(n.getStringValue()); });
        deserializerMap.put("billingPlan", (n) -> { this.setBillingPlan(n.getEnumValue(OrganizationResponseBillingPlan::forValue)); });
        deserializerMap.put("billingState", (n) -> { this.setBillingState(n.getObjectValue(OrganizationResponseBillingState::createFromDiscriminatorValue)); });
        deserializerMap.put("billingTaxId", (n) -> { this.setBillingTaxId(n.getStringValue()); });
        deserializerMap.put("calledLeadStatusId", (n) -> { this.setCalledLeadStatusId(n.getStringValue()); });
        deserializerMap.put("callingSettings", (n) -> { this.setCallingSettings(n.getObjectValue(OrganizationCallingSettings::createFromDiscriminatorValue)); });
        deserializerMap.put("compliancePolicy", (n) -> { this.setCompliancePolicy(n.getObjectValue(OrganizationResponseCompliancePolicy::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("domain", (n) -> { this.setDomain(n.getStringValue()); });
        deserializerMap.put("duplicateLeadLookbackDays", (n) -> { this.setDuplicateLeadLookbackDays(n.getIntegerValue()); });
        deserializerMap.put("ein", (n) -> { this.setEin(n.getStringValue()); });
        deserializerMap.put("einDocument", (n) -> { this.setEinDocument(n.getObjectValue(OrganizationResponseEinDocument::createFromDiscriminatorValue)); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("excludedStates", (n) -> { this.setExcludedStates(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isDemo", (n) -> { this.setIsDemo(n.getBooleanValue()); });
        deserializerMap.put("lowBalanceWarningThreshold", (n) -> { this.setLowBalanceWarningThreshold(n.getDoubleValue()); });
        deserializerMap.put("messagedLeadStatusId", (n) -> { this.setMessagedLeadStatusId(n.getStringValue()); });
        deserializerMap.put("modifiedAt", (n) -> { this.setModifiedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("nextCallExcludedStatusIds", (n) -> { this.setNextCallExcludedStatusIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("nextCallExcludedTagIds", (n) -> { this.setNextCallExcludedTagIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("nextCallIncludedStatusIds", (n) -> { this.setNextCallIncludedStatusIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("phones", (n) -> { this.setPhones(n.getCollectionOfObjectValues(IdNameValue::createFromDiscriminatorValue)); });
        deserializerMap.put("secondaryName", (n) -> { this.setSecondaryName(n.getStringValue()); });
        deserializerMap.put("setupStatus", (n) -> { this.setSetupStatus(n.getEnumValue(OrganizationResponseSetupStatus::forValue)); });
        deserializerMap.put("setupStep", (n) -> { this.setSetupStep(n.getEnumValue(OrganizationResponseSetupStep::forValue)); });
        deserializerMap.put("site", (n) -> { this.setSite(n.getObjectValue(OrganizationResponseSite::createFromDiscriminatorValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(OrganizationResponseStatus::forValue)); });
        deserializerMap.put("subscriptionStatus", (n) -> { this.setSubscriptionStatus(n.getEnumValue(OrganizationResponseSubscriptionStatus::forValue)); });
        deserializerMap.put("timeZoneId", (n) -> { this.setTimeZoneId(n.getStringValue()); });
        deserializerMap.put("user", (n) -> { this.setUser(n.getObjectValue(OrganizationResponseUser::createFromDiscriminatorValue)); });
        deserializerMap.put("vertical", (n) -> { this.setVertical(n.getStringValue()); });
        deserializerMap.put("website", (n) -> { this.setWebsite(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. Stable unique identifier of the resource.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the isDemo property value. Whether this record belongs to demo data.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsDemo() {
        return this.isDemo;
    }
    /**
     * Gets the lowBalanceWarningThreshold property value. Wallet balance in USD at or below which the organization receives a low-balance warning.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLowBalanceWarningThreshold() {
        return this.lowBalanceWarningThreshold;
    }
    /**
     * Gets the messagedLeadStatusId property value. Destination status for delivered outbound messages.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMessagedLeadStatusId() {
        return this.messagedLeadStatusId;
    }
    /**
     * Gets the modifiedAt property value. UTC timestamp when the resource was last modified, or null when it has not been updated.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getModifiedAt() {
        return this.modifiedAt;
    }
    /**
     * Gets the name property value. Human-readable display name of the resource.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the nextCallExcludedStatusIds property value. Statuses excluded from Next call.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getNextCallExcludedStatusIds() {
        return this.nextCallExcludedStatusIds;
    }
    /**
     * Gets the nextCallExcludedTagIds property value. Tags that exclude a lead from Next call.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getNextCallExcludedTagIds() {
        return this.nextCallExcludedTagIds;
    }
    /**
     * Gets the nextCallIncludedStatusIds property value. Additional statuses eligible for Next call.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getNextCallIncludedStatusIds() {
        return this.nextCallIncludedStatusIds;
    }
    /**
     * Gets the phone property value. Phone details for the lead, user, or organization represented by this organization profile response.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhone() {
        return this.phone;
    }
    /**
     * Gets the phones property value. Phone numbers assigned to this organization.
     * @return a {@link java.util.List<IdNameValue>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<IdNameValue> getPhones() {
        return this.phones;
    }
    /**
     * Gets the secondaryName property value. Alternate organization name or DBA shown in Leadping.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSecondaryName() {
        return this.secondaryName;
    }
    /**
     * Gets the setupStatus property value. Describes a user&apos;s progress through required Leadping profile and account setup tasks.
     * @return a {@link OrganizationResponseSetupStatus}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseSetupStatus getSetupStatus() {
        return this.setupStatus;
    }
    /**
     * Gets the setupStep property value. Identifies a discrete billing, telephony, compliance, or configuration stage in organization provisioning.
     * @return a {@link OrganizationResponseSetupStep}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseSetupStep getSetupStep() {
        return this.setupStep;
    }
    /**
     * Gets the site property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @return a {@link OrganizationResponseSite}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseSite getSite() {
        return this.site;
    }
    /**
     * Gets the status property value. Describes an organization&apos;s account lifecycle and whether it can actively use Leadping services.
     * @return a {@link OrganizationResponseStatus}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the subscriptionStatus property value. Describes an organization&apos;s billing subscription lifecycle, including trial, active, delinquent, canceled, and expired states.
     * @return a {@link OrganizationResponseSubscriptionStatus}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseSubscriptionStatus getSubscriptionStatus() {
        return this.subscriptionStatus;
    }
    /**
     * Gets the timeZoneId property value. Default timezone for organization reporting and display when a user has no personal preference.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimeZoneId() {
        return this.timeZoneId;
    }
    /**
     * Gets the user property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @return a {@link OrganizationResponseUser}
     */
    @jakarta.annotation.Nullable
    public OrganizationResponseUser getUser() {
        return this.user;
    }
    /**
     * Gets the vertical property value. Industry vertical used for lead routing, compliance review, and reporting.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVertical() {
        return this.vertical;
    }
    /**
     * Gets the website property value. Organization website URL used for compliance, brand review, and lead attribution.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWebsite() {
        return this.website;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("accountBalance", this.getAccountBalance());
        writer.writeObjectValue("activation", this.getActivation());
        writer.writeObjectValue("address", this.getAddress());
        writer.writeBooleanValue("automaticallyClearAppointmentSet", this.getAutomaticallyClearAppointmentSet());
        writer.writeBooleanValue("automaticallyMarkAppointmentSet", this.getAutomaticallyMarkAppointmentSet());
        writer.writeBooleanValue("automaticallyMarkLeadsCalled", this.getAutomaticallyMarkLeadsCalled());
        writer.writeBooleanValue("automaticallyMarkLeadsMessaged", this.getAutomaticallyMarkLeadsMessaged());
        writer.writeDoubleValue("autoRefillAmount", this.getAutoRefillAmount());
        writer.writeBooleanValue("autoRefillEnabled", this.getAutoRefillEnabled());
        writer.writeDoubleValue("autoRefillTrigger", this.getAutoRefillTrigger());
        writer.writeObjectValue("billingAddress", this.getBillingAddress());
        writer.writeStringValue("billingContactEmail", this.getBillingContactEmail());
        writer.writeStringValue("billingName", this.getBillingName());
        writer.writeEnumValue("billingPlan", this.getBillingPlan());
        writer.writeObjectValue("billingState", this.getBillingState());
        writer.writeStringValue("billingTaxId", this.getBillingTaxId());
        writer.writeStringValue("calledLeadStatusId", this.getCalledLeadStatusId());
        writer.writeObjectValue("callingSettings", this.getCallingSettings());
        writer.writeObjectValue("compliancePolicy", this.getCompliancePolicy());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("domain", this.getDomain());
        writer.writeIntegerValue("duplicateLeadLookbackDays", this.getDuplicateLeadLookbackDays());
        writer.writeStringValue("ein", this.getEin());
        writer.writeObjectValue("einDocument", this.getEinDocument());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeCollectionOfPrimitiveValues("excludedStates", this.getExcludedStates());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isDemo", this.getIsDemo());
        writer.writeDoubleValue("lowBalanceWarningThreshold", this.getLowBalanceWarningThreshold());
        writer.writeStringValue("messagedLeadStatusId", this.getMessagedLeadStatusId());
        writer.writeOffsetDateTimeValue("modifiedAt", this.getModifiedAt());
        writer.writeStringValue("name", this.getName());
        writer.writeCollectionOfPrimitiveValues("nextCallExcludedStatusIds", this.getNextCallExcludedStatusIds());
        writer.writeCollectionOfPrimitiveValues("nextCallExcludedTagIds", this.getNextCallExcludedTagIds());
        writer.writeCollectionOfPrimitiveValues("nextCallIncludedStatusIds", this.getNextCallIncludedStatusIds());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeCollectionOfObjectValues("phones", this.getPhones());
        writer.writeStringValue("secondaryName", this.getSecondaryName());
        writer.writeEnumValue("setupStatus", this.getSetupStatus());
        writer.writeEnumValue("setupStep", this.getSetupStep());
        writer.writeObjectValue("site", this.getSite());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeEnumValue("subscriptionStatus", this.getSubscriptionStatus());
        writer.writeStringValue("timeZoneId", this.getTimeZoneId());
        writer.writeObjectValue("user", this.getUser());
        writer.writeStringValue("vertical", this.getVertical());
        writer.writeStringValue("website", this.getWebsite());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the accountBalance property value. Current wallet balance available to the organization.
     * @param value Value to set for the accountBalance property.
     */
    public void setAccountBalance(@jakarta.annotation.Nullable final Double value) {
        this.accountBalance = value;
    }
    /**
     * Sets the activation property value. Describes organization activation state data used in Leadping API requests and responses.
     * @param value Value to set for the activation property.
     */
    public void setActivation(@jakarta.annotation.Nullable final OrganizationResponseActivation value) {
        this.activation = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the address property value. Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     * @param value Value to set for the address property.
     */
    public void setAddress(@jakarta.annotation.Nullable final OrganizationResponseAddress value) {
        this.address = value;
    }
    /**
     * Sets the automaticallyClearAppointmentSet property value. Restores the previous status after the last upcoming appointment completes or becomes overdue.
     * @param value Value to set for the automaticallyClearAppointmentSet property.
     */
    public void setAutomaticallyClearAppointmentSet(@jakarta.annotation.Nullable final Boolean value) {
        this.automaticallyClearAppointmentSet = value;
    }
    /**
     * Sets the automaticallyMarkAppointmentSet property value. Sets the lead to Appointment set when an appointment is created.
     * @param value Value to set for the automaticallyMarkAppointmentSet property.
     */
    public void setAutomaticallyMarkAppointmentSet(@jakarta.annotation.Nullable final Boolean value) {
        this.automaticallyMarkAppointmentSet = value;
    }
    /**
     * Sets the automaticallyMarkLeadsCalled property value. Automatically advances new leads after a confirmed outbound call attempt. Enabled by default.
     * @param value Value to set for the automaticallyMarkLeadsCalled property.
     */
    public void setAutomaticallyMarkLeadsCalled(@jakarta.annotation.Nullable final Boolean value) {
        this.automaticallyMarkLeadsCalled = value;
    }
    /**
     * Sets the automaticallyMarkLeadsMessaged property value. Automatically advances new leads when an outbound message is delivered.
     * @param value Value to set for the automaticallyMarkLeadsMessaged property.
     */
    public void setAutomaticallyMarkLeadsMessaged(@jakarta.annotation.Nullable final Boolean value) {
        this.automaticallyMarkLeadsMessaged = value;
    }
    /**
     * Sets the autoRefillAmount property value. Wallet refill amount charged when automatic refill is triggered.
     * @param value Value to set for the autoRefillAmount property.
     */
    public void setAutoRefillAmount(@jakarta.annotation.Nullable final Double value) {
        this.autoRefillAmount = value;
    }
    /**
     * Sets the autoRefillEnabled property value. Indicates whether automatic wallet refill is enabled for the organization.
     * @param value Value to set for the autoRefillEnabled property.
     */
    public void setAutoRefillEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.autoRefillEnabled = value;
    }
    /**
     * Sets the autoRefillTrigger property value. Wallet balance threshold that triggers automatic refill.
     * @param value Value to set for the autoRefillTrigger property.
     */
    public void setAutoRefillTrigger(@jakarta.annotation.Nullable final Double value) {
        this.autoRefillTrigger = value;
    }
    /**
     * Sets the billingAddress property value. Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     * @param value Value to set for the billingAddress property.
     */
    public void setBillingAddress(@jakarta.annotation.Nullable final OrganizationResponseBillingAddress value) {
        this.billingAddress = value;
    }
    /**
     * Sets the billingContactEmail property value. Stored billing contact email for the organization.
     * @param value Value to set for the billingContactEmail property.
     */
    public void setBillingContactEmail(@jakarta.annotation.Nullable final String value) {
        this.billingContactEmail = value;
    }
    /**
     * Sets the billingName property value. Name used for invoices, receipts, and payment processor billing records.
     * @param value Value to set for the billingName property.
     */
    public void setBillingName(@jakarta.annotation.Nullable final String value) {
        this.billingName = value;
    }
    /**
     * Sets the billingPlan property value. Identifies the Leadping subscription plan that determines organization features, allowances, and billing behavior.
     * @param value Value to set for the billingPlan property.
     */
    public void setBillingPlan(@jakarta.annotation.Nullable final OrganizationResponseBillingPlan value) {
        this.billingPlan = value;
    }
    /**
     * Sets the billingState property value. Customer-safe billing state for a Leadping organization.
     * @param value Value to set for the billingState property.
     */
    public void setBillingState(@jakarta.annotation.Nullable final OrganizationResponseBillingState value) {
        this.billingState = value;
    }
    /**
     * Sets the billingTaxId property value. Tax identifier printed on billing documents. This may differ from the organization verification EIN.
     * @param value Value to set for the billingTaxId property.
     */
    public void setBillingTaxId(@jakarta.annotation.Nullable final String value) {
        this.billingTaxId = value;
    }
    /**
     * Sets the calledLeadStatusId property value. Destination status for outbound call attempts. Null uses the built-in Called status.
     * @param value Value to set for the calledLeadStatusId property.
     */
    public void setCalledLeadStatusId(@jakarta.annotation.Nullable final String value) {
        this.calledLeadStatusId = value;
    }
    /**
     * Sets the callingSettings property value. Organization preferences for call recording, transcription and AI summaries.
     * @param value Value to set for the callingSettings property.
     */
    public void setCallingSettings(@jakarta.annotation.Nullable final OrganizationCallingSettings value) {
        this.callingSettings = value;
    }
    /**
     * Sets the compliancePolicy property value. Describes organization compliance policy data used in Leadping API requests and responses.
     * @param value Value to set for the compliancePolicy property.
     */
    public void setCompliancePolicy(@jakarta.annotation.Nullable final OrganizationResponseCompliancePolicy value) {
        this.compliancePolicy = value;
    }
    /**
     * Sets the createdAt property value. UTC timestamp when the resource was created.
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the description property value. Human-readable description that explains this organization profile response to API users.
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the domain property value. Domain name connected to the organization website or activation workflow.
     * @param value Value to set for the domain property.
     */
    public void setDomain(@jakarta.annotation.Nullable final String value) {
        this.domain = value;
    }
    /**
     * Sets the duplicateLeadLookbackDays property value. Days to look back when rejecting duplicate submissions across the organization. Zero allows duplicates.
     * @param value Value to set for the duplicateLeadLookbackDays property.
     */
    public void setDuplicateLeadLookbackDays(@jakarta.annotation.Nullable final Integer value) {
        this.duplicateLeadLookbackDays = value;
    }
    /**
     * Sets the ein property value. Employer Identification Number used for organization and 10DLC verification.
     * @param value Value to set for the ein property.
     */
    public void setEin(@jakarta.annotation.Nullable final String value) {
        this.ein = value;
    }
    /**
     * Sets the einDocument property value. Extends an identifier-and-name resource reference with an optional string value used for display or selection metadata.
     * @param value Value to set for the einDocument property.
     */
    public void setEinDocument(@jakarta.annotation.Nullable final OrganizationResponseEinDocument value) {
        this.einDocument = value;
    }
    /**
     * Sets the enabled property value. Indicates whether this organization profile response is active and available in the Leadping API.
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the excludedStates property value. Contact-address states excluded from new lead intake across this organization.
     * @param value Value to set for the excludedStates property.
     */
    public void setExcludedStates(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.excludedStates = value;
    }
    /**
     * Sets the id property value. Stable unique identifier of the resource.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the isDemo property value. Whether this record belongs to demo data.
     * @param value Value to set for the isDemo property.
     */
    public void setIsDemo(@jakarta.annotation.Nullable final Boolean value) {
        this.isDemo = value;
    }
    /**
     * Sets the lowBalanceWarningThreshold property value. Wallet balance in USD at or below which the organization receives a low-balance warning.
     * @param value Value to set for the lowBalanceWarningThreshold property.
     */
    public void setLowBalanceWarningThreshold(@jakarta.annotation.Nullable final Double value) {
        this.lowBalanceWarningThreshold = value;
    }
    /**
     * Sets the messagedLeadStatusId property value. Destination status for delivered outbound messages.
     * @param value Value to set for the messagedLeadStatusId property.
     */
    public void setMessagedLeadStatusId(@jakarta.annotation.Nullable final String value) {
        this.messagedLeadStatusId = value;
    }
    /**
     * Sets the modifiedAt property value. UTC timestamp when the resource was last modified, or null when it has not been updated.
     * @param value Value to set for the modifiedAt property.
     */
    public void setModifiedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.modifiedAt = value;
    }
    /**
     * Sets the name property value. Human-readable display name of the resource.
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the nextCallExcludedStatusIds property value. Statuses excluded from Next call.
     * @param value Value to set for the nextCallExcludedStatusIds property.
     */
    public void setNextCallExcludedStatusIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.nextCallExcludedStatusIds = value;
    }
    /**
     * Sets the nextCallExcludedTagIds property value. Tags that exclude a lead from Next call.
     * @param value Value to set for the nextCallExcludedTagIds property.
     */
    public void setNextCallExcludedTagIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.nextCallExcludedTagIds = value;
    }
    /**
     * Sets the nextCallIncludedStatusIds property value. Additional statuses eligible for Next call.
     * @param value Value to set for the nextCallIncludedStatusIds property.
     */
    public void setNextCallIncludedStatusIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.nextCallIncludedStatusIds = value;
    }
    /**
     * Sets the phone property value. Phone details for the lead, user, or organization represented by this organization profile response.
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final String value) {
        this.phone = value;
    }
    /**
     * Sets the phones property value. Phone numbers assigned to this organization.
     * @param value Value to set for the phones property.
     */
    public void setPhones(@jakarta.annotation.Nullable final java.util.List<IdNameValue> value) {
        this.phones = value;
    }
    /**
     * Sets the secondaryName property value. Alternate organization name or DBA shown in Leadping.
     * @param value Value to set for the secondaryName property.
     */
    public void setSecondaryName(@jakarta.annotation.Nullable final String value) {
        this.secondaryName = value;
    }
    /**
     * Sets the setupStatus property value. Describes a user&apos;s progress through required Leadping profile and account setup tasks.
     * @param value Value to set for the setupStatus property.
     */
    public void setSetupStatus(@jakarta.annotation.Nullable final OrganizationResponseSetupStatus value) {
        this.setupStatus = value;
    }
    /**
     * Sets the setupStep property value. Identifies a discrete billing, telephony, compliance, or configuration stage in organization provisioning.
     * @param value Value to set for the setupStep property.
     */
    public void setSetupStep(@jakarta.annotation.Nullable final OrganizationResponseSetupStep value) {
        this.setupStep = value;
    }
    /**
     * Sets the site property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @param value Value to set for the site property.
     */
    public void setSite(@jakarta.annotation.Nullable final OrganizationResponseSite value) {
        this.site = value;
    }
    /**
     * Sets the status property value. Describes an organization&apos;s account lifecycle and whether it can actively use Leadping services.
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final OrganizationResponseStatus value) {
        this.status = value;
    }
    /**
     * Sets the subscriptionStatus property value. Describes an organization&apos;s billing subscription lifecycle, including trial, active, delinquent, canceled, and expired states.
     * @param value Value to set for the subscriptionStatus property.
     */
    public void setSubscriptionStatus(@jakarta.annotation.Nullable final OrganizationResponseSubscriptionStatus value) {
        this.subscriptionStatus = value;
    }
    /**
     * Sets the timeZoneId property value. Default timezone for organization reporting and display when a user has no personal preference.
     * @param value Value to set for the timeZoneId property.
     */
    public void setTimeZoneId(@jakarta.annotation.Nullable final String value) {
        this.timeZoneId = value;
    }
    /**
     * Sets the user property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @param value Value to set for the user property.
     */
    public void setUser(@jakarta.annotation.Nullable final OrganizationResponseUser value) {
        this.user = value;
    }
    /**
     * Sets the vertical property value. Industry vertical used for lead routing, compliance review, and reporting.
     * @param value Value to set for the vertical property.
     */
    public void setVertical(@jakarta.annotation.Nullable final String value) {
        this.vertical = value;
    }
    /**
     * Sets the website property value. Organization website URL used for compliance, brand review, and lead attribution.
     * @param value Value to set for the website property.
     */
    public void setWebsite(@jakarta.annotation.Nullable final String value) {
        this.website = value;
    }
}
