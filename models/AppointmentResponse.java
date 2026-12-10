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
 * An appointment visible to the current user, with history populated on detail requests.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AppointmentResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Assigned to name.
     */
    private String assignedToName;
    /**
     * Identifier of the assigned to user.
     */
    private String assignedToUserId;
    /**
     * When the appointment was created.
     */
    private OffsetDateTime createdAt;
    /**
     * Timestamp for dismissed on the appointment.
     */
    private OffsetDateTime dismissedAt;
    /**
     * Timestamp for end on the appointment.
     */
    private OffsetDateTime endAt;
    /**
     * History.
     */
    private java.util.List<AppointmentActivity> history;
    /**
     * Identifier for the appointment.
     */
    private String id;
    /**
     * Whether the appointment belongs to demo data.
     */
    private Boolean isDemo;
    /**
     * Lead avatar URL.
     */
    private String leadAvatarUrl;
    /**
     * Lead email.
     */
    private String leadEmail;
    /**
     * Lead first name.
     */
    private String leadFirstName;
    /**
     * Identifier of the lead.
     */
    private String leadId;
    /**
     * Lead last name.
     */
    private String leadLastName;
    /**
     * Lead name.
     */
    private String leadName;
    /**
     * When the appointment was modified.
     */
    private OffsetDateTime modifiedAt;
    /**
     * Notes.
     */
    private String notes;
    /**
     * Identifier of the organization.
     */
    private String organizationId;
    /**
     * Organization name.
     */
    private String organizationName;
    /**
     * Timestamp for reminder on the appointment.
     */
    private OffsetDateTime reminderAt;
    /**
     * Revision.
     */
    private Long revision;
    /**
     * Timestamp for start on the appointment.
     */
    private OffsetDateTime startAt;
    /**
     * Status for the appointment.
     */
    private String status;
    /**
     * Time zone identifier used to interpret local times.
     */
    private String timeZoneId;
    /**
     * Title for the appointment.
     */
    private String title;
    /**
     * Instantiates a new {@link AppointmentResponse} and sets the default values.
     */
    public AppointmentResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AppointmentResponse}
     */
    @jakarta.annotation.Nonnull
    public static AppointmentResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AppointmentResponse();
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
     * Gets the assignedToName property value. Assigned to name.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAssignedToName() {
        return this.assignedToName;
    }
    /**
     * Gets the assignedToUserId property value. Identifier of the assigned to user.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAssignedToUserId() {
        return this.assignedToUserId;
    }
    /**
     * Gets the createdAt property value. When the appointment was created.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the dismissedAt property value. Timestamp for dismissed on the appointment.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDismissedAt() {
        return this.dismissedAt;
    }
    /**
     * Gets the endAt property value. Timestamp for end on the appointment.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getEndAt() {
        return this.endAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(24);
        deserializerMap.put("assignedToName", (n) -> { this.setAssignedToName(n.getStringValue()); });
        deserializerMap.put("assignedToUserId", (n) -> { this.setAssignedToUserId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("dismissedAt", (n) -> { this.setDismissedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("endAt", (n) -> { this.setEndAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("history", (n) -> { this.setHistory(n.getCollectionOfObjectValues(AppointmentActivity::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isDemo", (n) -> { this.setIsDemo(n.getBooleanValue()); });
        deserializerMap.put("leadAvatarUrl", (n) -> { this.setLeadAvatarUrl(n.getStringValue()); });
        deserializerMap.put("leadEmail", (n) -> { this.setLeadEmail(n.getStringValue()); });
        deserializerMap.put("leadFirstName", (n) -> { this.setLeadFirstName(n.getStringValue()); });
        deserializerMap.put("leadId", (n) -> { this.setLeadId(n.getStringValue()); });
        deserializerMap.put("leadLastName", (n) -> { this.setLeadLastName(n.getStringValue()); });
        deserializerMap.put("leadName", (n) -> { this.setLeadName(n.getStringValue()); });
        deserializerMap.put("modifiedAt", (n) -> { this.setModifiedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("notes", (n) -> { this.setNotes(n.getStringValue()); });
        deserializerMap.put("organizationId", (n) -> { this.setOrganizationId(n.getStringValue()); });
        deserializerMap.put("organizationName", (n) -> { this.setOrganizationName(n.getStringValue()); });
        deserializerMap.put("reminderAt", (n) -> { this.setReminderAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("revision", (n) -> { this.setRevision(n.getLongValue()); });
        deserializerMap.put("startAt", (n) -> { this.setStartAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getStringValue()); });
        deserializerMap.put("timeZoneId", (n) -> { this.setTimeZoneId(n.getStringValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the history property value. History.
     * @return a {@link java.util.List<AppointmentActivity>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AppointmentActivity> getHistory() {
        return this.history;
    }
    /**
     * Gets the id property value. Identifier for the appointment.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the isDemo property value. Whether the appointment belongs to demo data.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsDemo() {
        return this.isDemo;
    }
    /**
     * Gets the leadAvatarUrl property value. Lead avatar URL.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadAvatarUrl() {
        return this.leadAvatarUrl;
    }
    /**
     * Gets the leadEmail property value. Lead email.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadEmail() {
        return this.leadEmail;
    }
    /**
     * Gets the leadFirstName property value. Lead first name.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadFirstName() {
        return this.leadFirstName;
    }
    /**
     * Gets the leadId property value. Identifier of the lead.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadId() {
        return this.leadId;
    }
    /**
     * Gets the leadLastName property value. Lead last name.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadLastName() {
        return this.leadLastName;
    }
    /**
     * Gets the leadName property value. Lead name.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadName() {
        return this.leadName;
    }
    /**
     * Gets the modifiedAt property value. When the appointment was modified.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getModifiedAt() {
        return this.modifiedAt;
    }
    /**
     * Gets the notes property value. Notes.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNotes() {
        return this.notes;
    }
    /**
     * Gets the organizationId property value. Identifier of the organization.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationId() {
        return this.organizationId;
    }
    /**
     * Gets the organizationName property value. Organization name.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationName() {
        return this.organizationName;
    }
    /**
     * Gets the reminderAt property value. Timestamp for reminder on the appointment.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReminderAt() {
        return this.reminderAt;
    }
    /**
     * Gets the revision property value. Revision.
     * @return a {@link Long}
     */
    @jakarta.annotation.Nullable
    public Long getRevision() {
        return this.revision;
    }
    /**
     * Gets the startAt property value. Timestamp for start on the appointment.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStartAt() {
        return this.startAt;
    }
    /**
     * Gets the status property value. Status for the appointment.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStatus() {
        return this.status;
    }
    /**
     * Gets the timeZoneId property value. Time zone identifier used to interpret local times.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimeZoneId() {
        return this.timeZoneId;
    }
    /**
     * Gets the title property value. Title for the appointment.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("assignedToName", this.getAssignedToName());
        writer.writeStringValue("assignedToUserId", this.getAssignedToUserId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeOffsetDateTimeValue("dismissedAt", this.getDismissedAt());
        writer.writeOffsetDateTimeValue("endAt", this.getEndAt());
        writer.writeCollectionOfObjectValues("history", this.getHistory());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isDemo", this.getIsDemo());
        writer.writeStringValue("leadAvatarUrl", this.getLeadAvatarUrl());
        writer.writeStringValue("leadEmail", this.getLeadEmail());
        writer.writeStringValue("leadFirstName", this.getLeadFirstName());
        writer.writeStringValue("leadId", this.getLeadId());
        writer.writeStringValue("leadLastName", this.getLeadLastName());
        writer.writeStringValue("leadName", this.getLeadName());
        writer.writeOffsetDateTimeValue("modifiedAt", this.getModifiedAt());
        writer.writeStringValue("notes", this.getNotes());
        writer.writeStringValue("organizationId", this.getOrganizationId());
        writer.writeStringValue("organizationName", this.getOrganizationName());
        writer.writeOffsetDateTimeValue("reminderAt", this.getReminderAt());
        writer.writeLongValue("revision", this.getRevision());
        writer.writeOffsetDateTimeValue("startAt", this.getStartAt());
        writer.writeStringValue("status", this.getStatus());
        writer.writeStringValue("timeZoneId", this.getTimeZoneId());
        writer.writeStringValue("title", this.getTitle());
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
     * Sets the assignedToName property value. Assigned to name.
     * @param value Value to set for the assignedToName property.
     */
    public void setAssignedToName(@jakarta.annotation.Nullable final String value) {
        this.assignedToName = value;
    }
    /**
     * Sets the assignedToUserId property value. Identifier of the assigned to user.
     * @param value Value to set for the assignedToUserId property.
     */
    public void setAssignedToUserId(@jakarta.annotation.Nullable final String value) {
        this.assignedToUserId = value;
    }
    /**
     * Sets the createdAt property value. When the appointment was created.
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the dismissedAt property value. Timestamp for dismissed on the appointment.
     * @param value Value to set for the dismissedAt property.
     */
    public void setDismissedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.dismissedAt = value;
    }
    /**
     * Sets the endAt property value. Timestamp for end on the appointment.
     * @param value Value to set for the endAt property.
     */
    public void setEndAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.endAt = value;
    }
    /**
     * Sets the history property value. History.
     * @param value Value to set for the history property.
     */
    public void setHistory(@jakarta.annotation.Nullable final java.util.List<AppointmentActivity> value) {
        this.history = value;
    }
    /**
     * Sets the id property value. Identifier for the appointment.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the isDemo property value. Whether the appointment belongs to demo data.
     * @param value Value to set for the isDemo property.
     */
    public void setIsDemo(@jakarta.annotation.Nullable final Boolean value) {
        this.isDemo = value;
    }
    /**
     * Sets the leadAvatarUrl property value. Lead avatar URL.
     * @param value Value to set for the leadAvatarUrl property.
     */
    public void setLeadAvatarUrl(@jakarta.annotation.Nullable final String value) {
        this.leadAvatarUrl = value;
    }
    /**
     * Sets the leadEmail property value. Lead email.
     * @param value Value to set for the leadEmail property.
     */
    public void setLeadEmail(@jakarta.annotation.Nullable final String value) {
        this.leadEmail = value;
    }
    /**
     * Sets the leadFirstName property value. Lead first name.
     * @param value Value to set for the leadFirstName property.
     */
    public void setLeadFirstName(@jakarta.annotation.Nullable final String value) {
        this.leadFirstName = value;
    }
    /**
     * Sets the leadId property value. Identifier of the lead.
     * @param value Value to set for the leadId property.
     */
    public void setLeadId(@jakarta.annotation.Nullable final String value) {
        this.leadId = value;
    }
    /**
     * Sets the leadLastName property value. Lead last name.
     * @param value Value to set for the leadLastName property.
     */
    public void setLeadLastName(@jakarta.annotation.Nullable final String value) {
        this.leadLastName = value;
    }
    /**
     * Sets the leadName property value. Lead name.
     * @param value Value to set for the leadName property.
     */
    public void setLeadName(@jakarta.annotation.Nullable final String value) {
        this.leadName = value;
    }
    /**
     * Sets the modifiedAt property value. When the appointment was modified.
     * @param value Value to set for the modifiedAt property.
     */
    public void setModifiedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.modifiedAt = value;
    }
    /**
     * Sets the notes property value. Notes.
     * @param value Value to set for the notes property.
     */
    public void setNotes(@jakarta.annotation.Nullable final String value) {
        this.notes = value;
    }
    /**
     * Sets the organizationId property value. Identifier of the organization.
     * @param value Value to set for the organizationId property.
     */
    public void setOrganizationId(@jakarta.annotation.Nullable final String value) {
        this.organizationId = value;
    }
    /**
     * Sets the organizationName property value. Organization name.
     * @param value Value to set for the organizationName property.
     */
    public void setOrganizationName(@jakarta.annotation.Nullable final String value) {
        this.organizationName = value;
    }
    /**
     * Sets the reminderAt property value. Timestamp for reminder on the appointment.
     * @param value Value to set for the reminderAt property.
     */
    public void setReminderAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.reminderAt = value;
    }
    /**
     * Sets the revision property value. Revision.
     * @param value Value to set for the revision property.
     */
    public void setRevision(@jakarta.annotation.Nullable final Long value) {
        this.revision = value;
    }
    /**
     * Sets the startAt property value. Timestamp for start on the appointment.
     * @param value Value to set for the startAt property.
     */
    public void setStartAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.startAt = value;
    }
    /**
     * Sets the status property value. Status for the appointment.
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final String value) {
        this.status = value;
    }
    /**
     * Sets the timeZoneId property value. Time zone identifier used to interpret local times.
     * @param value Value to set for the timeZoneId property.
     */
    public void setTimeZoneId(@jakarta.annotation.Nullable final String value) {
        this.timeZoneId = value;
    }
    /**
     * Sets the title property value. Title for the appointment.
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
}
