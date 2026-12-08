package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Defines the fields clients can send when working with organization profile.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationRequest implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     */
    private OrganizationRequestAddress address;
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
     * Destination status for outbound call attempts. Null uses the built-in Called status.
     */
    private String calledLeadStatusId;
    /**
     * Human-readable description that explains this organization profile request to API users.
     */
    private String description;
    /**
     * Days to look back when rejecting duplicate submissions across the organization. Zero allows duplicates.
     */
    private Integer duplicateLeadLookbackDays;
    /**
     * Employer Identification Number used for organization and 10DLC verification.
     */
    private String ein;
    /**
     * Contact-address states excluded from new lead intake across this organization.
     */
    private java.util.List<String> excludedStates;
    /**
     * Whether the organization was formed less than 90 days ago.
     */
    private Boolean isYoungerThan90;
    /**
     * Wallet balance in USD at or below which the organization receives a low-balance warning.
     */
    private Double lowBalanceWarningThreshold;
    /**
     * Destination status for delivered outbound messages.
     */
    private String messagedLeadStatusId;
    /**
     * Primary organization name.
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
     * Main service or offer described during organization setup.
     */
    private String offer;
    /**
     * Phone details for the lead, user, or organization represented by this organization profile request.
     */
    private String phone;
    /**
     * Alternate organization name or DBA shown in Leadping.
     */
    private String secondaryName;
    /**
     * Intended audience described during organization setup.
     */
    private String targetAudience;
    /**
     * Default timezone for organization reporting and display when a user has no personal preference.
     */
    private String timeZoneId;
    /**
     * Industry vertical used for lead routing, compliance review, and reporting.
     */
    private String vertical;
    /**
     * Organization website URL used for compliance, brand review, and lead attribution.
     */
    private String website;
    /**
     * Instantiates a new {@link OrganizationRequest} and sets the default values.
     */
    public OrganizationRequest() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationRequest}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationRequest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationRequest();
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
     * @return a {@link OrganizationRequestAddress}
     */
    @jakarta.annotation.Nullable
    public OrganizationRequestAddress getAddress() {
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
     * Gets the calledLeadStatusId property value. Destination status for outbound call attempts. Null uses the built-in Called status.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCalledLeadStatusId() {
        return this.calledLeadStatusId;
    }
    /**
     * Gets the description property value. Human-readable description that explains this organization profile request to API users.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(24);
        deserializerMap.put("address", (n) -> { this.setAddress(n.getObjectValue(OrganizationRequestAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("automaticallyClearAppointmentSet", (n) -> { this.setAutomaticallyClearAppointmentSet(n.getBooleanValue()); });
        deserializerMap.put("automaticallyMarkAppointmentSet", (n) -> { this.setAutomaticallyMarkAppointmentSet(n.getBooleanValue()); });
        deserializerMap.put("automaticallyMarkLeadsCalled", (n) -> { this.setAutomaticallyMarkLeadsCalled(n.getBooleanValue()); });
        deserializerMap.put("automaticallyMarkLeadsMessaged", (n) -> { this.setAutomaticallyMarkLeadsMessaged(n.getBooleanValue()); });
        deserializerMap.put("calledLeadStatusId", (n) -> { this.setCalledLeadStatusId(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("duplicateLeadLookbackDays", (n) -> { this.setDuplicateLeadLookbackDays(n.getIntegerValue()); });
        deserializerMap.put("ein", (n) -> { this.setEin(n.getStringValue()); });
        deserializerMap.put("excludedStates", (n) -> { this.setExcludedStates(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("isYoungerThan90", (n) -> { this.setIsYoungerThan90(n.getBooleanValue()); });
        deserializerMap.put("lowBalanceWarningThreshold", (n) -> { this.setLowBalanceWarningThreshold(n.getDoubleValue()); });
        deserializerMap.put("messagedLeadStatusId", (n) -> { this.setMessagedLeadStatusId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("nextCallExcludedStatusIds", (n) -> { this.setNextCallExcludedStatusIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("nextCallExcludedTagIds", (n) -> { this.setNextCallExcludedTagIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("nextCallIncludedStatusIds", (n) -> { this.setNextCallIncludedStatusIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("offer", (n) -> { this.setOffer(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("secondaryName", (n) -> { this.setSecondaryName(n.getStringValue()); });
        deserializerMap.put("targetAudience", (n) -> { this.setTargetAudience(n.getStringValue()); });
        deserializerMap.put("timeZoneId", (n) -> { this.setTimeZoneId(n.getStringValue()); });
        deserializerMap.put("vertical", (n) -> { this.setVertical(n.getStringValue()); });
        deserializerMap.put("website", (n) -> { this.setWebsite(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the isYoungerThan90 property value. Whether the organization was formed less than 90 days ago.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsYoungerThan90() {
        return this.isYoungerThan90;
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
     * Gets the name property value. Primary organization name.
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
     * Gets the offer property value. Main service or offer described during organization setup.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOffer() {
        return this.offer;
    }
    /**
     * Gets the phone property value. Phone details for the lead, user, or organization represented by this organization profile request.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhone() {
        return this.phone;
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
     * Gets the targetAudience property value. Intended audience described during organization setup.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTargetAudience() {
        return this.targetAudience;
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
        writer.writeObjectValue("address", this.getAddress());
        writer.writeBooleanValue("automaticallyClearAppointmentSet", this.getAutomaticallyClearAppointmentSet());
        writer.writeBooleanValue("automaticallyMarkAppointmentSet", this.getAutomaticallyMarkAppointmentSet());
        writer.writeBooleanValue("automaticallyMarkLeadsCalled", this.getAutomaticallyMarkLeadsCalled());
        writer.writeBooleanValue("automaticallyMarkLeadsMessaged", this.getAutomaticallyMarkLeadsMessaged());
        writer.writeStringValue("calledLeadStatusId", this.getCalledLeadStatusId());
        writer.writeStringValue("description", this.getDescription());
        writer.writeIntegerValue("duplicateLeadLookbackDays", this.getDuplicateLeadLookbackDays());
        writer.writeStringValue("ein", this.getEin());
        writer.writeCollectionOfPrimitiveValues("excludedStates", this.getExcludedStates());
        writer.writeBooleanValue("isYoungerThan90", this.getIsYoungerThan90());
        writer.writeDoubleValue("lowBalanceWarningThreshold", this.getLowBalanceWarningThreshold());
        writer.writeStringValue("messagedLeadStatusId", this.getMessagedLeadStatusId());
        writer.writeStringValue("name", this.getName());
        writer.writeCollectionOfPrimitiveValues("nextCallExcludedStatusIds", this.getNextCallExcludedStatusIds());
        writer.writeCollectionOfPrimitiveValues("nextCallExcludedTagIds", this.getNextCallExcludedTagIds());
        writer.writeCollectionOfPrimitiveValues("nextCallIncludedStatusIds", this.getNextCallIncludedStatusIds());
        writer.writeStringValue("offer", this.getOffer());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeStringValue("secondaryName", this.getSecondaryName());
        writer.writeStringValue("targetAudience", this.getTargetAudience());
        writer.writeStringValue("timeZoneId", this.getTimeZoneId());
        writer.writeStringValue("vertical", this.getVertical());
        writer.writeStringValue("website", this.getWebsite());
        writer.writeAdditionalData(this.getAdditionalData());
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
    public void setAddress(@jakarta.annotation.Nullable final OrganizationRequestAddress value) {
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
     * Sets the calledLeadStatusId property value. Destination status for outbound call attempts. Null uses the built-in Called status.
     * @param value Value to set for the calledLeadStatusId property.
     */
    public void setCalledLeadStatusId(@jakarta.annotation.Nullable final String value) {
        this.calledLeadStatusId = value;
    }
    /**
     * Sets the description property value. Human-readable description that explains this organization profile request to API users.
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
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
     * Sets the excludedStates property value. Contact-address states excluded from new lead intake across this organization.
     * @param value Value to set for the excludedStates property.
     */
    public void setExcludedStates(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.excludedStates = value;
    }
    /**
     * Sets the isYoungerThan90 property value. Whether the organization was formed less than 90 days ago.
     * @param value Value to set for the isYoungerThan90 property.
     */
    public void setIsYoungerThan90(@jakarta.annotation.Nullable final Boolean value) {
        this.isYoungerThan90 = value;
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
     * Sets the name property value. Primary organization name.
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
     * Sets the offer property value. Main service or offer described during organization setup.
     * @param value Value to set for the offer property.
     */
    public void setOffer(@jakarta.annotation.Nullable final String value) {
        this.offer = value;
    }
    /**
     * Sets the phone property value. Phone details for the lead, user, or organization represented by this organization profile request.
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final String value) {
        this.phone = value;
    }
    /**
     * Sets the secondaryName property value. Alternate organization name or DBA shown in Leadping.
     * @param value Value to set for the secondaryName property.
     */
    public void setSecondaryName(@jakarta.annotation.Nullable final String value) {
        this.secondaryName = value;
    }
    /**
     * Sets the targetAudience property value. Intended audience described during organization setup.
     * @param value Value to set for the targetAudience property.
     */
    public void setTargetAudience(@jakarta.annotation.Nullable final String value) {
        this.targetAudience = value;
    }
    /**
     * Sets the timeZoneId property value. Default timezone for organization reporting and display when a user has no personal preference.
     * @param value Value to set for the timeZoneId property.
     */
    public void setTimeZoneId(@jakarta.annotation.Nullable final String value) {
        this.timeZoneId = value;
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
