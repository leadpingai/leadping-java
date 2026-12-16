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
 * Defines a lead status transition or correction, including its target status, effective time, source, and explanatory context.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LeadStatusChangeRequest implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * UTC timestamp for appointment end at on this lead status change.
     */
    private OffsetDateTime appointmentEndAt;
    /**
     * Additional scheduling or preparation notes for the related appointment.
     */
    private String appointmentNotes;
    /**
     * UTC timestamp for appointment start at on this lead status change.
     */
    private OffsetDateTime appointmentStartAt;
    /**
     * UTC timestamp for callback at on this lead status change.
     */
    private OffsetDateTime callbackAt;
    /**
     * Controlled lead status change categories used for reporting, automation, and analytics.
     */
    private LeadStatusChangeRequestCategory category;
    /**
     * Whether the scheduled follow-up is explicitly complete.
     */
    private Boolean completeFollowUp;
    /**
     * Optional optimistic concurrency guard for the status currently displayed by the client.
     */
    private String expectedCurrentStatusId;
    /**
     * Optional revision guard, including when the lead has no persisted status history yet.
     */
    private Long expectedRevision;
    /**
     * The current follow up status for this lead status change.
     */
    private String followUpStatus;
    /**
     * Optional first-year commission in USD for the sale.
     */
    private Double fyc;
    /**
     * Configured organization status ID, independent of its display name and history entry ID.
     */
    private String leadStatusId;
    /**
     * The operator or customer notes recorded for this lead status change.
     */
    private String notes;
    /**
     * Result of the interaction or workflow step that caused the status change.
     */
    private String outcome;
    /**
     * USD premium required when marking the lead Sold.
     */
    private Double premium;
    /**
     * The reason this lead status change was changed.
     */
    private String reason;
    /**
     * UTC timestamp for task due at on this lead status change.
     */
    private OffsetDateTime taskDueAt;
    /**
     * Category of status change being recorded for the lead.
     */
    private String type;
    /**
     * Instantiates a new {@link LeadStatusChangeRequest} and sets the default values.
     */
    public LeadStatusChangeRequest() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LeadStatusChangeRequest}
     */
    @jakarta.annotation.Nonnull
    public static LeadStatusChangeRequest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LeadStatusChangeRequest();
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
     * Gets the appointmentEndAt property value. UTC timestamp for appointment end at on this lead status change.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getAppointmentEndAt() {
        return this.appointmentEndAt;
    }
    /**
     * Gets the appointmentNotes property value. Additional scheduling or preparation notes for the related appointment.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAppointmentNotes() {
        return this.appointmentNotes;
    }
    /**
     * Gets the appointmentStartAt property value. UTC timestamp for appointment start at on this lead status change.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getAppointmentStartAt() {
        return this.appointmentStartAt;
    }
    /**
     * Gets the callbackAt property value. UTC timestamp for callback at on this lead status change.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCallbackAt() {
        return this.callbackAt;
    }
    /**
     * Gets the category property value. Controlled lead status change categories used for reporting, automation, and analytics.
     * @return a {@link LeadStatusChangeRequestCategory}
     */
    @jakarta.annotation.Nullable
    public LeadStatusChangeRequestCategory getCategory() {
        return this.category;
    }
    /**
     * Gets the completeFollowUp property value. Whether the scheduled follow-up is explicitly complete.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCompleteFollowUp() {
        return this.completeFollowUp;
    }
    /**
     * Gets the expectedCurrentStatusId property value. Optional optimistic concurrency guard for the status currently displayed by the client.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExpectedCurrentStatusId() {
        return this.expectedCurrentStatusId;
    }
    /**
     * Gets the expectedRevision property value. Optional revision guard, including when the lead has no persisted status history yet.
     * @return a {@link Long}
     */
    @jakarta.annotation.Nullable
    public Long getExpectedRevision() {
        return this.expectedRevision;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(17);
        deserializerMap.put("appointmentEndAt", (n) -> { this.setAppointmentEndAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("appointmentNotes", (n) -> { this.setAppointmentNotes(n.getStringValue()); });
        deserializerMap.put("appointmentStartAt", (n) -> { this.setAppointmentStartAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("callbackAt", (n) -> { this.setCallbackAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("category", (n) -> { this.setCategory(n.getEnumValue(LeadStatusChangeRequestCategory::forValue)); });
        deserializerMap.put("completeFollowUp", (n) -> { this.setCompleteFollowUp(n.getBooleanValue()); });
        deserializerMap.put("expectedCurrentStatusId", (n) -> { this.setExpectedCurrentStatusId(n.getStringValue()); });
        deserializerMap.put("expectedRevision", (n) -> { this.setExpectedRevision(n.getLongValue()); });
        deserializerMap.put("followUpStatus", (n) -> { this.setFollowUpStatus(n.getStringValue()); });
        deserializerMap.put("fyc", (n) -> { this.setFyc(n.getDoubleValue()); });
        deserializerMap.put("leadStatusId", (n) -> { this.setLeadStatusId(n.getStringValue()); });
        deserializerMap.put("notes", (n) -> { this.setNotes(n.getStringValue()); });
        deserializerMap.put("outcome", (n) -> { this.setOutcome(n.getStringValue()); });
        deserializerMap.put("premium", (n) -> { this.setPremium(n.getDoubleValue()); });
        deserializerMap.put("reason", (n) -> { this.setReason(n.getStringValue()); });
        deserializerMap.put("taskDueAt", (n) -> { this.setTaskDueAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the followUpStatus property value. The current follow up status for this lead status change.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFollowUpStatus() {
        return this.followUpStatus;
    }
    /**
     * Gets the fyc property value. Optional first-year commission in USD for the sale.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFyc() {
        return this.fyc;
    }
    /**
     * Gets the leadStatusId property value. Configured organization status ID, independent of its display name and history entry ID.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadStatusId() {
        return this.leadStatusId;
    }
    /**
     * Gets the notes property value. The operator or customer notes recorded for this lead status change.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNotes() {
        return this.notes;
    }
    /**
     * Gets the outcome property value. Result of the interaction or workflow step that caused the status change.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOutcome() {
        return this.outcome;
    }
    /**
     * Gets the premium property value. USD premium required when marking the lead Sold.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPremium() {
        return this.premium;
    }
    /**
     * Gets the reason property value. The reason this lead status change was changed.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReason() {
        return this.reason;
    }
    /**
     * Gets the taskDueAt property value. UTC timestamp for task due at on this lead status change.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getTaskDueAt() {
        return this.taskDueAt;
    }
    /**
     * Gets the type property value. Category of status change being recorded for the lead.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("appointmentEndAt", this.getAppointmentEndAt());
        writer.writeStringValue("appointmentNotes", this.getAppointmentNotes());
        writer.writeOffsetDateTimeValue("appointmentStartAt", this.getAppointmentStartAt());
        writer.writeOffsetDateTimeValue("callbackAt", this.getCallbackAt());
        writer.writeEnumValue("category", this.getCategory());
        writer.writeBooleanValue("completeFollowUp", this.getCompleteFollowUp());
        writer.writeStringValue("expectedCurrentStatusId", this.getExpectedCurrentStatusId());
        writer.writeLongValue("expectedRevision", this.getExpectedRevision());
        writer.writeStringValue("followUpStatus", this.getFollowUpStatus());
        writer.writeDoubleValue("fyc", this.getFyc());
        writer.writeStringValue("leadStatusId", this.getLeadStatusId());
        writer.writeStringValue("notes", this.getNotes());
        writer.writeStringValue("outcome", this.getOutcome());
        writer.writeDoubleValue("premium", this.getPremium());
        writer.writeStringValue("reason", this.getReason());
        writer.writeOffsetDateTimeValue("taskDueAt", this.getTaskDueAt());
        writer.writeStringValue("type", this.getType());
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
     * Sets the appointmentEndAt property value. UTC timestamp for appointment end at on this lead status change.
     * @param value Value to set for the appointmentEndAt property.
     */
    public void setAppointmentEndAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.appointmentEndAt = value;
    }
    /**
     * Sets the appointmentNotes property value. Additional scheduling or preparation notes for the related appointment.
     * @param value Value to set for the appointmentNotes property.
     */
    public void setAppointmentNotes(@jakarta.annotation.Nullable final String value) {
        this.appointmentNotes = value;
    }
    /**
     * Sets the appointmentStartAt property value. UTC timestamp for appointment start at on this lead status change.
     * @param value Value to set for the appointmentStartAt property.
     */
    public void setAppointmentStartAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.appointmentStartAt = value;
    }
    /**
     * Sets the callbackAt property value. UTC timestamp for callback at on this lead status change.
     * @param value Value to set for the callbackAt property.
     */
    public void setCallbackAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.callbackAt = value;
    }
    /**
     * Sets the category property value. Controlled lead status change categories used for reporting, automation, and analytics.
     * @param value Value to set for the category property.
     */
    public void setCategory(@jakarta.annotation.Nullable final LeadStatusChangeRequestCategory value) {
        this.category = value;
    }
    /**
     * Sets the completeFollowUp property value. Whether the scheduled follow-up is explicitly complete.
     * @param value Value to set for the completeFollowUp property.
     */
    public void setCompleteFollowUp(@jakarta.annotation.Nullable final Boolean value) {
        this.completeFollowUp = value;
    }
    /**
     * Sets the expectedCurrentStatusId property value. Optional optimistic concurrency guard for the status currently displayed by the client.
     * @param value Value to set for the expectedCurrentStatusId property.
     */
    public void setExpectedCurrentStatusId(@jakarta.annotation.Nullable final String value) {
        this.expectedCurrentStatusId = value;
    }
    /**
     * Sets the expectedRevision property value. Optional revision guard, including when the lead has no persisted status history yet.
     * @param value Value to set for the expectedRevision property.
     */
    public void setExpectedRevision(@jakarta.annotation.Nullable final Long value) {
        this.expectedRevision = value;
    }
    /**
     * Sets the followUpStatus property value. The current follow up status for this lead status change.
     * @param value Value to set for the followUpStatus property.
     */
    public void setFollowUpStatus(@jakarta.annotation.Nullable final String value) {
        this.followUpStatus = value;
    }
    /**
     * Sets the fyc property value. Optional first-year commission in USD for the sale.
     * @param value Value to set for the fyc property.
     */
    public void setFyc(@jakarta.annotation.Nullable final Double value) {
        this.fyc = value;
    }
    /**
     * Sets the leadStatusId property value. Configured organization status ID, independent of its display name and history entry ID.
     * @param value Value to set for the leadStatusId property.
     */
    public void setLeadStatusId(@jakarta.annotation.Nullable final String value) {
        this.leadStatusId = value;
    }
    /**
     * Sets the notes property value. The operator or customer notes recorded for this lead status change.
     * @param value Value to set for the notes property.
     */
    public void setNotes(@jakarta.annotation.Nullable final String value) {
        this.notes = value;
    }
    /**
     * Sets the outcome property value. Result of the interaction or workflow step that caused the status change.
     * @param value Value to set for the outcome property.
     */
    public void setOutcome(@jakarta.annotation.Nullable final String value) {
        this.outcome = value;
    }
    /**
     * Sets the premium property value. USD premium required when marking the lead Sold.
     * @param value Value to set for the premium property.
     */
    public void setPremium(@jakarta.annotation.Nullable final Double value) {
        this.premium = value;
    }
    /**
     * Sets the reason property value. The reason this lead status change was changed.
     * @param value Value to set for the reason property.
     */
    public void setReason(@jakarta.annotation.Nullable final String value) {
        this.reason = value;
    }
    /**
     * Sets the taskDueAt property value. UTC timestamp for task due at on this lead status change.
     * @param value Value to set for the taskDueAt property.
     */
    public void setTaskDueAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.taskDueAt = value;
    }
    /**
     * Sets the type property value. Category of status change being recorded for the lead.
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
