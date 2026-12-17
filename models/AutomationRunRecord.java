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
 * History record schema for Leadping API automation run record data exposed in automation and audit views.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationRunRecord implements AdditionalDataHolder, Parsable {
    /**
     * Automation actions configured or returned for this workflow.
     */
    private java.util.List<AutomationActionRunRecord> actions;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Booking that triggered this run.
     */
    private String appointmentId;
    /**
     * Original start time used to detect a rescheduled booking.
     */
    private OffsetDateTime appointmentStartAt;
    /**
     * Automation ID connected to this workflow, run, or event.
     */
    private String automationId;
    /**
     * Persisted origin of an automation run and the events produced by its actions.
     */
    private AutomationRunRecordAutomationLineage automationLineage;
    /**
     * Indicates awaiting SMS reply for the automation run record.
     */
    private Boolean awaitingSmsReply;
    /**
     * UTC timestamp when processing completed for this automation run record.
     */
    private OffsetDateTime completedAt;
    /**
     * Results of condition nodes already visited by this run, preserved across waits and retries.
     */
    private AutomationRunRecordConditionResults conditionResults;
    /**
     * Execution mode used for automation preview or live workflow processing.
     */
    private String executionMode;
    /**
     * Machine-readable failure code for troubleshooting this automation run record.
     */
    private String failureCode;
    /**
     * Unique Leadping identifier for this automation run record.
     */
    private String id;
    /**
     * UTC timestamp when Leadping last attempted to process this automation run.
     */
    private OffsetDateTime lastAttemptAt;
    /**
     * Lead ID that triggered this automation run, when the run is lead-based.
     */
    private String leadId;
    /**
     * Organization ID that owns this automation run.
     */
    private String organizationId;
    /**
     * Number of processing attempts made for this workflow or delivery request.
     */
    private Integer processingAttempts;
    /**
     * Identifier of the reply conversation.
     */
    private String replyConversationId;
    /**
     * Identifier of the reply event.
     */
    private String replyEventId;
    /**
     * Human-readable reason explaining why Leadping skipped this automation run.
     */
    private String skippedReason;
    /**
     * UTC timestamp when processing started for this automation run record.
     */
    private OffsetDateTime startedAt;
    /**
     * Current lifecycle status for this automation run record in the Leadping API.
     */
    private String status;
    /**
     * Indicates stop on reply for the automation run record.
     */
    private Boolean stopOnReply;
    /**
     * Identifier of the trigger node selected when this run was queued.
     */
    private String triggerId;
    /**
     * Automation trigger type that starts the workflow.
     */
    private String triggerType;
    /**
     * Instantiates a new {@link AutomationRunRecord} and sets the default values.
     */
    public AutomationRunRecord() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomationRunRecord}
     */
    @jakarta.annotation.Nonnull
    public static AutomationRunRecord createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomationRunRecord();
    }
    /**
     * Gets the actions property value. Automation actions configured or returned for this workflow.
     * @return a {@link java.util.List<AutomationActionRunRecord>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationActionRunRecord> getActions() {
        return this.actions;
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
     * Gets the appointmentId property value. Booking that triggered this run.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAppointmentId() {
        return this.appointmentId;
    }
    /**
     * Gets the appointmentStartAt property value. Original start time used to detect a rescheduled booking.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getAppointmentStartAt() {
        return this.appointmentStartAt;
    }
    /**
     * Gets the automationId property value. Automation ID connected to this workflow, run, or event.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAutomationId() {
        return this.automationId;
    }
    /**
     * Gets the automationLineage property value. Persisted origin of an automation run and the events produced by its actions.
     * @return a {@link AutomationRunRecordAutomationLineage}
     */
    @jakarta.annotation.Nullable
    public AutomationRunRecordAutomationLineage getAutomationLineage() {
        return this.automationLineage;
    }
    /**
     * Gets the awaitingSmsReply property value. Indicates awaiting SMS reply for the automation run record.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAwaitingSmsReply() {
        return this.awaitingSmsReply;
    }
    /**
     * Gets the completedAt property value. UTC timestamp when processing completed for this automation run record.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCompletedAt() {
        return this.completedAt;
    }
    /**
     * Gets the conditionResults property value. Results of condition nodes already visited by this run, preserved across waits and retries.
     * @return a {@link AutomationRunRecordConditionResults}
     */
    @jakarta.annotation.Nullable
    public AutomationRunRecordConditionResults getConditionResults() {
        return this.conditionResults;
    }
    /**
     * Gets the executionMode property value. Execution mode used for automation preview or live workflow processing.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExecutionMode() {
        return this.executionMode;
    }
    /**
     * Gets the failureCode property value. Machine-readable failure code for troubleshooting this automation run record.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFailureCode() {
        return this.failureCode;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(23);
        deserializerMap.put("actions", (n) -> { this.setActions(n.getCollectionOfObjectValues(AutomationActionRunRecord::createFromDiscriminatorValue)); });
        deserializerMap.put("appointmentId", (n) -> { this.setAppointmentId(n.getStringValue()); });
        deserializerMap.put("appointmentStartAt", (n) -> { this.setAppointmentStartAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getStringValue()); });
        deserializerMap.put("automationLineage", (n) -> { this.setAutomationLineage(n.getObjectValue(AutomationRunRecordAutomationLineage::createFromDiscriminatorValue)); });
        deserializerMap.put("awaitingSmsReply", (n) -> { this.setAwaitingSmsReply(n.getBooleanValue()); });
        deserializerMap.put("completedAt", (n) -> { this.setCompletedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("conditionResults", (n) -> { this.setConditionResults(n.getObjectValue(AutomationRunRecordConditionResults::createFromDiscriminatorValue)); });
        deserializerMap.put("executionMode", (n) -> { this.setExecutionMode(n.getStringValue()); });
        deserializerMap.put("failureCode", (n) -> { this.setFailureCode(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastAttemptAt", (n) -> { this.setLastAttemptAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("leadId", (n) -> { this.setLeadId(n.getStringValue()); });
        deserializerMap.put("organizationId", (n) -> { this.setOrganizationId(n.getStringValue()); });
        deserializerMap.put("processingAttempts", (n) -> { this.setProcessingAttempts(n.getIntegerValue()); });
        deserializerMap.put("replyConversationId", (n) -> { this.setReplyConversationId(n.getStringValue()); });
        deserializerMap.put("replyEventId", (n) -> { this.setReplyEventId(n.getStringValue()); });
        deserializerMap.put("skippedReason", (n) -> { this.setSkippedReason(n.getStringValue()); });
        deserializerMap.put("startedAt", (n) -> { this.setStartedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getStringValue()); });
        deserializerMap.put("stopOnReply", (n) -> { this.setStopOnReply(n.getBooleanValue()); });
        deserializerMap.put("triggerId", (n) -> { this.setTriggerId(n.getStringValue()); });
        deserializerMap.put("triggerType", (n) -> { this.setTriggerType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. Unique Leadping identifier for this automation run record.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the lastAttemptAt property value. UTC timestamp when Leadping last attempted to process this automation run.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastAttemptAt() {
        return this.lastAttemptAt;
    }
    /**
     * Gets the leadId property value. Lead ID that triggered this automation run, when the run is lead-based.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadId() {
        return this.leadId;
    }
    /**
     * Gets the organizationId property value. Organization ID that owns this automation run.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationId() {
        return this.organizationId;
    }
    /**
     * Gets the processingAttempts property value. Number of processing attempts made for this workflow or delivery request.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getProcessingAttempts() {
        return this.processingAttempts;
    }
    /**
     * Gets the replyConversationId property value. Identifier of the reply conversation.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReplyConversationId() {
        return this.replyConversationId;
    }
    /**
     * Gets the replyEventId property value. Identifier of the reply event.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReplyEventId() {
        return this.replyEventId;
    }
    /**
     * Gets the skippedReason property value. Human-readable reason explaining why Leadping skipped this automation run.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSkippedReason() {
        return this.skippedReason;
    }
    /**
     * Gets the startedAt property value. UTC timestamp when processing started for this automation run record.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStartedAt() {
        return this.startedAt;
    }
    /**
     * Gets the status property value. Current lifecycle status for this automation run record in the Leadping API.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStatus() {
        return this.status;
    }
    /**
     * Gets the stopOnReply property value. Indicates stop on reply for the automation run record.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getStopOnReply() {
        return this.stopOnReply;
    }
    /**
     * Gets the triggerId property value. Identifier of the trigger node selected when this run was queued.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTriggerId() {
        return this.triggerId;
    }
    /**
     * Gets the triggerType property value. Automation trigger type that starts the workflow.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTriggerType() {
        return this.triggerType;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("actions", this.getActions());
        writer.writeStringValue("appointmentId", this.getAppointmentId());
        writer.writeOffsetDateTimeValue("appointmentStartAt", this.getAppointmentStartAt());
        writer.writeStringValue("automationId", this.getAutomationId());
        writer.writeObjectValue("automationLineage", this.getAutomationLineage());
        writer.writeBooleanValue("awaitingSmsReply", this.getAwaitingSmsReply());
        writer.writeOffsetDateTimeValue("completedAt", this.getCompletedAt());
        writer.writeObjectValue("conditionResults", this.getConditionResults());
        writer.writeStringValue("executionMode", this.getExecutionMode());
        writer.writeStringValue("failureCode", this.getFailureCode());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("lastAttemptAt", this.getLastAttemptAt());
        writer.writeStringValue("leadId", this.getLeadId());
        writer.writeStringValue("organizationId", this.getOrganizationId());
        writer.writeIntegerValue("processingAttempts", this.getProcessingAttempts());
        writer.writeStringValue("replyConversationId", this.getReplyConversationId());
        writer.writeStringValue("replyEventId", this.getReplyEventId());
        writer.writeStringValue("skippedReason", this.getSkippedReason());
        writer.writeOffsetDateTimeValue("startedAt", this.getStartedAt());
        writer.writeStringValue("status", this.getStatus());
        writer.writeBooleanValue("stopOnReply", this.getStopOnReply());
        writer.writeStringValue("triggerId", this.getTriggerId());
        writer.writeStringValue("triggerType", this.getTriggerType());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the actions property value. Automation actions configured or returned for this workflow.
     * @param value Value to set for the actions property.
     */
    public void setActions(@jakarta.annotation.Nullable final java.util.List<AutomationActionRunRecord> value) {
        this.actions = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the appointmentId property value. Booking that triggered this run.
     * @param value Value to set for the appointmentId property.
     */
    public void setAppointmentId(@jakarta.annotation.Nullable final String value) {
        this.appointmentId = value;
    }
    /**
     * Sets the appointmentStartAt property value. Original start time used to detect a rescheduled booking.
     * @param value Value to set for the appointmentStartAt property.
     */
    public void setAppointmentStartAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.appointmentStartAt = value;
    }
    /**
     * Sets the automationId property value. Automation ID connected to this workflow, run, or event.
     * @param value Value to set for the automationId property.
     */
    public void setAutomationId(@jakarta.annotation.Nullable final String value) {
        this.automationId = value;
    }
    /**
     * Sets the automationLineage property value. Persisted origin of an automation run and the events produced by its actions.
     * @param value Value to set for the automationLineage property.
     */
    public void setAutomationLineage(@jakarta.annotation.Nullable final AutomationRunRecordAutomationLineage value) {
        this.automationLineage = value;
    }
    /**
     * Sets the awaitingSmsReply property value. Indicates awaiting SMS reply for the automation run record.
     * @param value Value to set for the awaitingSmsReply property.
     */
    public void setAwaitingSmsReply(@jakarta.annotation.Nullable final Boolean value) {
        this.awaitingSmsReply = value;
    }
    /**
     * Sets the completedAt property value. UTC timestamp when processing completed for this automation run record.
     * @param value Value to set for the completedAt property.
     */
    public void setCompletedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.completedAt = value;
    }
    /**
     * Sets the conditionResults property value. Results of condition nodes already visited by this run, preserved across waits and retries.
     * @param value Value to set for the conditionResults property.
     */
    public void setConditionResults(@jakarta.annotation.Nullable final AutomationRunRecordConditionResults value) {
        this.conditionResults = value;
    }
    /**
     * Sets the executionMode property value. Execution mode used for automation preview or live workflow processing.
     * @param value Value to set for the executionMode property.
     */
    public void setExecutionMode(@jakarta.annotation.Nullable final String value) {
        this.executionMode = value;
    }
    /**
     * Sets the failureCode property value. Machine-readable failure code for troubleshooting this automation run record.
     * @param value Value to set for the failureCode property.
     */
    public void setFailureCode(@jakarta.annotation.Nullable final String value) {
        this.failureCode = value;
    }
    /**
     * Sets the id property value. Unique Leadping identifier for this automation run record.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastAttemptAt property value. UTC timestamp when Leadping last attempted to process this automation run.
     * @param value Value to set for the lastAttemptAt property.
     */
    public void setLastAttemptAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastAttemptAt = value;
    }
    /**
     * Sets the leadId property value. Lead ID that triggered this automation run, when the run is lead-based.
     * @param value Value to set for the leadId property.
     */
    public void setLeadId(@jakarta.annotation.Nullable final String value) {
        this.leadId = value;
    }
    /**
     * Sets the organizationId property value. Organization ID that owns this automation run.
     * @param value Value to set for the organizationId property.
     */
    public void setOrganizationId(@jakarta.annotation.Nullable final String value) {
        this.organizationId = value;
    }
    /**
     * Sets the processingAttempts property value. Number of processing attempts made for this workflow or delivery request.
     * @param value Value to set for the processingAttempts property.
     */
    public void setProcessingAttempts(@jakarta.annotation.Nullable final Integer value) {
        this.processingAttempts = value;
    }
    /**
     * Sets the replyConversationId property value. Identifier of the reply conversation.
     * @param value Value to set for the replyConversationId property.
     */
    public void setReplyConversationId(@jakarta.annotation.Nullable final String value) {
        this.replyConversationId = value;
    }
    /**
     * Sets the replyEventId property value. Identifier of the reply event.
     * @param value Value to set for the replyEventId property.
     */
    public void setReplyEventId(@jakarta.annotation.Nullable final String value) {
        this.replyEventId = value;
    }
    /**
     * Sets the skippedReason property value. Human-readable reason explaining why Leadping skipped this automation run.
     * @param value Value to set for the skippedReason property.
     */
    public void setSkippedReason(@jakarta.annotation.Nullable final String value) {
        this.skippedReason = value;
    }
    /**
     * Sets the startedAt property value. UTC timestamp when processing started for this automation run record.
     * @param value Value to set for the startedAt property.
     */
    public void setStartedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.startedAt = value;
    }
    /**
     * Sets the status property value. Current lifecycle status for this automation run record in the Leadping API.
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final String value) {
        this.status = value;
    }
    /**
     * Sets the stopOnReply property value. Indicates stop on reply for the automation run record.
     * @param value Value to set for the stopOnReply property.
     */
    public void setStopOnReply(@jakarta.annotation.Nullable final Boolean value) {
        this.stopOnReply = value;
    }
    /**
     * Sets the triggerId property value. Identifier of the trigger node selected when this run was queued.
     * @param value Value to set for the triggerId property.
     */
    public void setTriggerId(@jakarta.annotation.Nullable final String value) {
        this.triggerId = value;
    }
    /**
     * Sets the triggerType property value. Automation trigger type that starts the workflow.
     * @param value Value to set for the triggerType property.
     */
    public void setTriggerType(@jakarta.annotation.Nullable final String value) {
        this.triggerType = value;
    }
}
