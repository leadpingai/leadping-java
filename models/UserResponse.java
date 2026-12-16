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
 * User profile and account preferences returned by Leadping.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UserResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Controls display preferences for an individual platform admin.
     */
    private UserResponseAdminDemoPreferences adminDemoPreferences;
    /**
     * Identifies the Leadping subscription plan that determines organization features, allowances, and billing behavior.
     */
    private UserResponseBillingPlan billingPlan;
    /**
     * Customer-safe billing state for a Leadping organization.
     */
    private UserResponseBillingState billingState;
    /**
     * Describes user compliance data used in Leadping API requests and responses.
     */
    private UserResponseCompliance compliance;
    /**
     * UTC timestamp when the resource was created.
     */
    private OffsetDateTime createdAt;
    /**
     * Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     */
    private UserResponseCurrentOrganization currentOrganization;
    /**
     * The email address associated with this user.
     */
    private String email;
    /**
     * First name for this user.
     */
    private String firstName;
    /**
     * Stable unique identifier of the resource.
     */
    private String id;
    /**
     * Whether this record belongs to demo data.
     */
    private Boolean isDemo;
    /**
     * UTC timestamp of the user&apos;s most recently recorded activity, when available.
     */
    private OffsetDateTime lastActiveAt;
    /**
     * The date and time when this user last completed the Leadping sign-in flow.
     */
    private OffsetDateTime lastLoggedInAt;
    /**
     * Last name of the Leadping user.
     */
    private String lastName;
    /**
     * The Leadping mobile device preferences for this user.
     */
    private java.util.List<MobileDevicePreferences> mobileDevicePreferences;
    /**
     * UTC timestamp when the resource was last modified, or null when it has not been updated.
     */
    private OffsetDateTime modifiedAt;
    /**
     * Human-readable display name of the resource.
     */
    private String name;
    /**
     * Describes user notification preferences data used in Leadping API requests and responses.
     */
    private UserResponseNotificationPreferences notificationPreferences;
    /**
     * UTC timestamp for personal data deleted at on this user.
     */
    private OffsetDateTime personalDataDeletedAt;
    /**
     * The human-readable personal data deletion reason explaining this user.
     */
    private String personalDataDeletionReason;
    /**
     * UTC timestamp for personal data deletion requested at on this user.
     */
    private OffsetDateTime personalDataDeletionRequestedAt;
    /**
     * The current personal data deletion status for this user.
     */
    private String personalDataDeletionStatus;
    /**
     * The phone number associated with this user.
     */
    private String phone;
    /**
     * The roles included with this user.
     */
    private java.util.List<String> roles;
    /**
     * Describes an organization&apos;s billing subscription lifecycle, including trial, active, delinquent, canceled, and expired states.
     */
    private UserResponseSubscriptionStatus subscriptionStatus;
    /**
     * IANA time zone identifier used when displaying dates and times for this user.
     */
    private String timeZoneId;
    /**
     * Instantiates a new {@link UserResponse} and sets the default values.
     */
    public UserResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UserResponse}
     */
    @jakarta.annotation.Nonnull
    public static UserResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UserResponse();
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
     * Gets the adminDemoPreferences property value. Controls display preferences for an individual platform admin.
     * @return a {@link UserResponseAdminDemoPreferences}
     */
    @jakarta.annotation.Nullable
    public UserResponseAdminDemoPreferences getAdminDemoPreferences() {
        return this.adminDemoPreferences;
    }
    /**
     * Gets the billingPlan property value. Identifies the Leadping subscription plan that determines organization features, allowances, and billing behavior.
     * @return a {@link UserResponseBillingPlan}
     */
    @jakarta.annotation.Nullable
    public UserResponseBillingPlan getBillingPlan() {
        return this.billingPlan;
    }
    /**
     * Gets the billingState property value. Customer-safe billing state for a Leadping organization.
     * @return a {@link UserResponseBillingState}
     */
    @jakarta.annotation.Nullable
    public UserResponseBillingState getBillingState() {
        return this.billingState;
    }
    /**
     * Gets the compliance property value. Describes user compliance data used in Leadping API requests and responses.
     * @return a {@link UserResponseCompliance}
     */
    @jakarta.annotation.Nullable
    public UserResponseCompliance getCompliance() {
        return this.compliance;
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
     * Gets the currentOrganization property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @return a {@link UserResponseCurrentOrganization}
     */
    @jakarta.annotation.Nullable
    public UserResponseCurrentOrganization getCurrentOrganization() {
        return this.currentOrganization;
    }
    /**
     * Gets the email property value. The email address associated with this user.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(25);
        deserializerMap.put("adminDemoPreferences", (n) -> { this.setAdminDemoPreferences(n.getObjectValue(UserResponseAdminDemoPreferences::createFromDiscriminatorValue)); });
        deserializerMap.put("billingPlan", (n) -> { this.setBillingPlan(n.getEnumValue(UserResponseBillingPlan::forValue)); });
        deserializerMap.put("billingState", (n) -> { this.setBillingState(n.getObjectValue(UserResponseBillingState::createFromDiscriminatorValue)); });
        deserializerMap.put("compliance", (n) -> { this.setCompliance(n.getObjectValue(UserResponseCompliance::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currentOrganization", (n) -> { this.setCurrentOrganization(n.getObjectValue(UserResponseCurrentOrganization::createFromDiscriminatorValue)); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isDemo", (n) -> { this.setIsDemo(n.getBooleanValue()); });
        deserializerMap.put("lastActiveAt", (n) -> { this.setLastActiveAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastLoggedInAt", (n) -> { this.setLastLoggedInAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getStringValue()); });
        deserializerMap.put("mobileDevicePreferences", (n) -> { this.setMobileDevicePreferences(n.getCollectionOfObjectValues(MobileDevicePreferences::createFromDiscriminatorValue)); });
        deserializerMap.put("modifiedAt", (n) -> { this.setModifiedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("notificationPreferences", (n) -> { this.setNotificationPreferences(n.getObjectValue(UserResponseNotificationPreferences::createFromDiscriminatorValue)); });
        deserializerMap.put("personalDataDeletedAt", (n) -> { this.setPersonalDataDeletedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("personalDataDeletionReason", (n) -> { this.setPersonalDataDeletionReason(n.getStringValue()); });
        deserializerMap.put("personalDataDeletionRequestedAt", (n) -> { this.setPersonalDataDeletionRequestedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("personalDataDeletionStatus", (n) -> { this.setPersonalDataDeletionStatus(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("roles", (n) -> { this.setRoles(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("subscriptionStatus", (n) -> { this.setSubscriptionStatus(n.getEnumValue(UserResponseSubscriptionStatus::forValue)); });
        deserializerMap.put("timeZoneId", (n) -> { this.setTimeZoneId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the firstName property value. First name for this user.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFirstName() {
        return this.firstName;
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
     * Gets the lastActiveAt property value. UTC timestamp of the user&apos;s most recently recorded activity, when available.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastActiveAt() {
        return this.lastActiveAt;
    }
    /**
     * Gets the lastLoggedInAt property value. The date and time when this user last completed the Leadping sign-in flow.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastLoggedInAt() {
        return this.lastLoggedInAt;
    }
    /**
     * Gets the lastName property value. Last name of the Leadping user.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastName() {
        return this.lastName;
    }
    /**
     * Gets the mobileDevicePreferences property value. The Leadping mobile device preferences for this user.
     * @return a {@link java.util.List<MobileDevicePreferences>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MobileDevicePreferences> getMobileDevicePreferences() {
        return this.mobileDevicePreferences;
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
     * Gets the notificationPreferences property value. Describes user notification preferences data used in Leadping API requests and responses.
     * @return a {@link UserResponseNotificationPreferences}
     */
    @jakarta.annotation.Nullable
    public UserResponseNotificationPreferences getNotificationPreferences() {
        return this.notificationPreferences;
    }
    /**
     * Gets the personalDataDeletedAt property value. UTC timestamp for personal data deleted at on this user.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPersonalDataDeletedAt() {
        return this.personalDataDeletedAt;
    }
    /**
     * Gets the personalDataDeletionReason property value. The human-readable personal data deletion reason explaining this user.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPersonalDataDeletionReason() {
        return this.personalDataDeletionReason;
    }
    /**
     * Gets the personalDataDeletionRequestedAt property value. UTC timestamp for personal data deletion requested at on this user.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPersonalDataDeletionRequestedAt() {
        return this.personalDataDeletionRequestedAt;
    }
    /**
     * Gets the personalDataDeletionStatus property value. The current personal data deletion status for this user.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPersonalDataDeletionStatus() {
        return this.personalDataDeletionStatus;
    }
    /**
     * Gets the phone property value. The phone number associated with this user.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhone() {
        return this.phone;
    }
    /**
     * Gets the roles property value. The roles included with this user.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getRoles() {
        return this.roles;
    }
    /**
     * Gets the subscriptionStatus property value. Describes an organization&apos;s billing subscription lifecycle, including trial, active, delinquent, canceled, and expired states.
     * @return a {@link UserResponseSubscriptionStatus}
     */
    @jakarta.annotation.Nullable
    public UserResponseSubscriptionStatus getSubscriptionStatus() {
        return this.subscriptionStatus;
    }
    /**
     * Gets the timeZoneId property value. IANA time zone identifier used when displaying dates and times for this user.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimeZoneId() {
        return this.timeZoneId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("adminDemoPreferences", this.getAdminDemoPreferences());
        writer.writeEnumValue("billingPlan", this.getBillingPlan());
        writer.writeObjectValue("billingState", this.getBillingState());
        writer.writeObjectValue("compliance", this.getCompliance());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("currentOrganization", this.getCurrentOrganization());
        writer.writeStringValue("email", this.getEmail());
        writer.writeStringValue("firstName", this.getFirstName());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isDemo", this.getIsDemo());
        writer.writeOffsetDateTimeValue("lastActiveAt", this.getLastActiveAt());
        writer.writeOffsetDateTimeValue("lastLoggedInAt", this.getLastLoggedInAt());
        writer.writeStringValue("lastName", this.getLastName());
        writer.writeCollectionOfObjectValues("mobileDevicePreferences", this.getMobileDevicePreferences());
        writer.writeOffsetDateTimeValue("modifiedAt", this.getModifiedAt());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("notificationPreferences", this.getNotificationPreferences());
        writer.writeOffsetDateTimeValue("personalDataDeletedAt", this.getPersonalDataDeletedAt());
        writer.writeStringValue("personalDataDeletionReason", this.getPersonalDataDeletionReason());
        writer.writeOffsetDateTimeValue("personalDataDeletionRequestedAt", this.getPersonalDataDeletionRequestedAt());
        writer.writeStringValue("personalDataDeletionStatus", this.getPersonalDataDeletionStatus());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeCollectionOfPrimitiveValues("roles", this.getRoles());
        writer.writeEnumValue("subscriptionStatus", this.getSubscriptionStatus());
        writer.writeStringValue("timeZoneId", this.getTimeZoneId());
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
     * Sets the adminDemoPreferences property value. Controls display preferences for an individual platform admin.
     * @param value Value to set for the adminDemoPreferences property.
     */
    public void setAdminDemoPreferences(@jakarta.annotation.Nullable final UserResponseAdminDemoPreferences value) {
        this.adminDemoPreferences = value;
    }
    /**
     * Sets the billingPlan property value. Identifies the Leadping subscription plan that determines organization features, allowances, and billing behavior.
     * @param value Value to set for the billingPlan property.
     */
    public void setBillingPlan(@jakarta.annotation.Nullable final UserResponseBillingPlan value) {
        this.billingPlan = value;
    }
    /**
     * Sets the billingState property value. Customer-safe billing state for a Leadping organization.
     * @param value Value to set for the billingState property.
     */
    public void setBillingState(@jakarta.annotation.Nullable final UserResponseBillingState value) {
        this.billingState = value;
    }
    /**
     * Sets the compliance property value. Describes user compliance data used in Leadping API requests and responses.
     * @param value Value to set for the compliance property.
     */
    public void setCompliance(@jakarta.annotation.Nullable final UserResponseCompliance value) {
        this.compliance = value;
    }
    /**
     * Sets the createdAt property value. UTC timestamp when the resource was created.
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the currentOrganization property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @param value Value to set for the currentOrganization property.
     */
    public void setCurrentOrganization(@jakarta.annotation.Nullable final UserResponseCurrentOrganization value) {
        this.currentOrganization = value;
    }
    /**
     * Sets the email property value. The email address associated with this user.
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
        this.email = value;
    }
    /**
     * Sets the firstName property value. First name for this user.
     * @param value Value to set for the firstName property.
     */
    public void setFirstName(@jakarta.annotation.Nullable final String value) {
        this.firstName = value;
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
     * Sets the lastActiveAt property value. UTC timestamp of the user&apos;s most recently recorded activity, when available.
     * @param value Value to set for the lastActiveAt property.
     */
    public void setLastActiveAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastActiveAt = value;
    }
    /**
     * Sets the lastLoggedInAt property value. The date and time when this user last completed the Leadping sign-in flow.
     * @param value Value to set for the lastLoggedInAt property.
     */
    public void setLastLoggedInAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastLoggedInAt = value;
    }
    /**
     * Sets the lastName property value. Last name of the Leadping user.
     * @param value Value to set for the lastName property.
     */
    public void setLastName(@jakarta.annotation.Nullable final String value) {
        this.lastName = value;
    }
    /**
     * Sets the mobileDevicePreferences property value. The Leadping mobile device preferences for this user.
     * @param value Value to set for the mobileDevicePreferences property.
     */
    public void setMobileDevicePreferences(@jakarta.annotation.Nullable final java.util.List<MobileDevicePreferences> value) {
        this.mobileDevicePreferences = value;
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
     * Sets the notificationPreferences property value. Describes user notification preferences data used in Leadping API requests and responses.
     * @param value Value to set for the notificationPreferences property.
     */
    public void setNotificationPreferences(@jakarta.annotation.Nullable final UserResponseNotificationPreferences value) {
        this.notificationPreferences = value;
    }
    /**
     * Sets the personalDataDeletedAt property value. UTC timestamp for personal data deleted at on this user.
     * @param value Value to set for the personalDataDeletedAt property.
     */
    public void setPersonalDataDeletedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.personalDataDeletedAt = value;
    }
    /**
     * Sets the personalDataDeletionReason property value. The human-readable personal data deletion reason explaining this user.
     * @param value Value to set for the personalDataDeletionReason property.
     */
    public void setPersonalDataDeletionReason(@jakarta.annotation.Nullable final String value) {
        this.personalDataDeletionReason = value;
    }
    /**
     * Sets the personalDataDeletionRequestedAt property value. UTC timestamp for personal data deletion requested at on this user.
     * @param value Value to set for the personalDataDeletionRequestedAt property.
     */
    public void setPersonalDataDeletionRequestedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.personalDataDeletionRequestedAt = value;
    }
    /**
     * Sets the personalDataDeletionStatus property value. The current personal data deletion status for this user.
     * @param value Value to set for the personalDataDeletionStatus property.
     */
    public void setPersonalDataDeletionStatus(@jakarta.annotation.Nullable final String value) {
        this.personalDataDeletionStatus = value;
    }
    /**
     * Sets the phone property value. The phone number associated with this user.
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final String value) {
        this.phone = value;
    }
    /**
     * Sets the roles property value. The roles included with this user.
     * @param value Value to set for the roles property.
     */
    public void setRoles(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.roles = value;
    }
    /**
     * Sets the subscriptionStatus property value. Describes an organization&apos;s billing subscription lifecycle, including trial, active, delinquent, canceled, and expired states.
     * @param value Value to set for the subscriptionStatus property.
     */
    public void setSubscriptionStatus(@jakarta.annotation.Nullable final UserResponseSubscriptionStatus value) {
        this.subscriptionStatus = value;
    }
    /**
     * Sets the timeZoneId property value. IANA time zone identifier used when displaying dates and times for this user.
     * @param value Value to set for the timeZoneId property.
     */
    public void setTimeZoneId(@jakarta.annotation.Nullable final String value) {
        this.timeZoneId = value;
    }
}
