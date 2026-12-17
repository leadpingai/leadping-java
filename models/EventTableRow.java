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
 * Summarizes event timeline data in paginated and searchable results.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventTableRow implements AdditionalDataHolder, Parsable {
    /**
     * Display name for the person or system that created this event timeline table row.
     */
    private String actorDisplayName;
    /**
     * Email address for the person who created this event timeline table row.
     */
    private String actorEmail;
    /**
     * The lead who performed this action.
     */
    private String actorLeadId;
    /**
     * User ID for the person or system that created this event timeline table row.
     */
    private String actorUserId;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Name of the automation associated with this event.
     */
    private String automationName;
    /**
     * Customer-visible outcome of the associated automation run.
     */
    private String automationOutcome;
    /**
     * Automation run ID opened from this automation event.
     */
    private String automationRunId;
    /**
     * Customer-visible reason a text step failed or was skipped in the associated automation run.
     */
    private String automationTextFailure;
    /**
     * Whether the automated text was skipped before sending.
     */
    private Boolean automationTextSkipped;
    /**
     * Monetary amount billed for this Leadping communication or transaction.
     */
    private Double billableAmount;
    /**
     * Billing state for this communication, charge, or transaction.
     */
    private String billingStatus;
    /**
     * UTC timestamp when Leadping blocked this communication.
     */
    private OffsetDateTime blockedAt;
    /**
     * Archived conversation audio available through the protected files endpoint.
     */
    private String callRecordingFileId;
    /**
     * Messaging campaign identifier associated with this event timeline table row.
     */
    private String campaignId;
    /**
     * UTC timestamp when this delivery or workflow was canceled.
     */
    private OffsetDateTime canceledAt;
    /**
     * Reason this delivery, run, or request was canceled.
     */
    private String cancelReason;
    /**
     * Whether the current user authored this editable note.
     */
    private Boolean canEditNote;
    /**
     * Compliance action applied to this message, lead, or sender.
     */
    private String complianceAction;
    /**
     * Conversation ID that links this event timeline table row to the Leadping inbox thread.
     */
    private String conversationId;
    /**
     * UTC timestamp when this event timeline table row was created.
     */
    private OffsetDateTime createdAt;
    /**
     * Display name or identifier for the person or system that created this event timeline table row.
     */
    private String createdBy;
    /**
     * UTC timestamp when the provider confirmed delivery.
     */
    private OffsetDateTime deliveredAt;
    /**
     * Human-readable description that explains this event timeline table row to API users.
     */
    private String description;
    /**
     * Communication direction for this event timeline table row, such as inbound or outbound.
     */
    private String direction;
    /**
     * Confirmed call talk time in seconds, when available.
     */
    private Integer durationSeconds;
    /**
     * Machine-readable error code returned while processing this event timeline table row.
     */
    private String errorCode;
    /**
     * High-level category used to group this Leadping event.
     */
    private String eventCategory;
    /**
     * Event type used to classify this timeline, SMS, call, or automation event.
     */
    private String eventType;
    /**
     * UTC timestamp when processing failed for this event timeline table row.
     */
    private OffsetDateTime failedAt;
    /**
     * Sender phone number used for this communication.
     */
    private String fromPhoneNumber;
    /**
     * Sender phone number ID used for this outbound SMS or call.
     */
    private String fromPhoneNumberId;
    /**
     * Unique Leadping identifier for this event timeline table row.
     */
    private String id;
    /**
     * Whether automation initiated this event.
     */
    private Boolean isAutomated;
    /**
     * Whether the scheduled send is waiting for spending capacity to reset.
     */
    private Boolean isBudgetDelayed;
    /**
     * Whether this record belongs to demo data.
     */
    private Boolean isDemo;
    /**
     * Whether another submission matched this existing lead.
     */
    private Boolean isDuplicateSubmission;
    /**
     * Lead ID associated with this timeline event.
     */
    private String leadId;
    /**
     * Media attached to an MMS timeline event.
     */
    private java.util.List<MessageMediaAttachment> media;
    /**
     * UTC timestamp when Leadping will retry this event timeline table row.
     */
    private OffsetDateTime nextRetryAt;
    /**
     * Whether the note has been edited.
     */
    private Boolean noteEdited;
    /**
     * Phone number ID selected for outbound delivery.
     */
    private String outboundPhoneNumberId;
    /**
     * UTC timestamp when Leadping queued this event timeline table row for processing.
     */
    private OffsetDateTime queuedAt;
    /**
     * UTC timestamp when Leadping received this inbound event or message.
     */
    private OffsetDateTime receivedAt;
    /**
     * Related entity ID connected to this event or notification.
     */
    private String relatedEntityId;
    /**
     * Related entity type connected to this event or notification.
     */
    private String relatedEntityType;
    /**
     * Number of retry attempts already made for this event timeline table row.
     */
    private Integer retryCount;
    /**
     * UTC timestamp when the related delivery or workflow action is scheduled to run.
     */
    private OffsetDateTime scheduledFor;
    /**
     * Reason Leadping scheduled this delivery for a later time.
     */
    private String scheduledReason;
    /**
     * Explains why Leadping selected, rejected, or substituted an outgoing caller or messaging number.
     */
    private EventTableRowSelectionReason selectionReason;
    /**
     * UTC timestamp when Leadping began sending this message.
     */
    private OffsetDateTime sendingStartedAt;
    /**
     * UTC timestamp when Leadping sent this message to the provider.
     */
    private OffsetDateTime sentAt;
    /**
     * Lead source ID used for event attribution.
     */
    private String sourceId;
    /**
     * Provides the customer-facing outcome shown for an item in a lead or conversation timeline.
     */
    private EventTableRowStatus status;
    /**
     * Human-readable reason explaining the current status of this event timeline table row.
     */
    private String statusReason;
    /**
     * Short human-readable summary of this event timeline table row for lists, timelines, and notifications.
     */
    private String summary;
    /**
     * Tags affected by this event, including their display colors.
     */
    private java.util.List<TagSummary> tags;
    /**
     * Timeline category used to group events for display and filtering.
     */
    private String timelineCategory;
    /**
     * Classifies the kind of activity displayed in a lead or conversation event timeline.
     */
    private EventTimelineType timelineType;
    /**
     * Recipient phone number used for this communication.
     */
    private String toPhoneNumber;
    /**
     * Classifies messaging traffic by conversational, informational, marketing, or other compliance-relevant purpose.
     */
    private EventTableRowTrafficType trafficType;
    /**
     * UTC timestamp when the provider marked the message undeliverable.
     */
    private OffsetDateTime undeliverableAt;
    /**
     * Playable recording URL for voicemail events.
     */
    private String voicemailUrl;
    /**
     * Indicates whether a user manually overrode Leadping&apos;s automatic number selection for this event timeline table row.
     */
    private Boolean wasManuallyOverridden;
    /**
     * Instantiates a new {@link EventTableRow} and sets the default values.
     */
    public EventTableRow() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventTableRow}
     */
    @jakarta.annotation.Nonnull
    public static EventTableRow createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventTableRow();
    }
    /**
     * Gets the actorDisplayName property value. Display name for the person or system that created this event timeline table row.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorDisplayName() {
        return this.actorDisplayName;
    }
    /**
     * Gets the actorEmail property value. Email address for the person who created this event timeline table row.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorEmail() {
        return this.actorEmail;
    }
    /**
     * Gets the actorLeadId property value. The lead who performed this action.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorLeadId() {
        return this.actorLeadId;
    }
    /**
     * Gets the actorUserId property value. User ID for the person or system that created this event timeline table row.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorUserId() {
        return this.actorUserId;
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
     * Gets the automationName property value. Name of the automation associated with this event.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAutomationName() {
        return this.automationName;
    }
    /**
     * Gets the automationOutcome property value. Customer-visible outcome of the associated automation run.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAutomationOutcome() {
        return this.automationOutcome;
    }
    /**
     * Gets the automationRunId property value. Automation run ID opened from this automation event.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAutomationRunId() {
        return this.automationRunId;
    }
    /**
     * Gets the automationTextFailure property value. Customer-visible reason a text step failed or was skipped in the associated automation run.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAutomationTextFailure() {
        return this.automationTextFailure;
    }
    /**
     * Gets the automationTextSkipped property value. Whether the automated text was skipped before sending.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomationTextSkipped() {
        return this.automationTextSkipped;
    }
    /**
     * Gets the billableAmount property value. Monetary amount billed for this Leadping communication or transaction.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBillableAmount() {
        return this.billableAmount;
    }
    /**
     * Gets the billingStatus property value. Billing state for this communication, charge, or transaction.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBillingStatus() {
        return this.billingStatus;
    }
    /**
     * Gets the blockedAt property value. UTC timestamp when Leadping blocked this communication.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getBlockedAt() {
        return this.blockedAt;
    }
    /**
     * Gets the callRecordingFileId property value. Archived conversation audio available through the protected files endpoint.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCallRecordingFileId() {
        return this.callRecordingFileId;
    }
    /**
     * Gets the campaignId property value. Messaging campaign identifier associated with this event timeline table row.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCampaignId() {
        return this.campaignId;
    }
    /**
     * Gets the canceledAt property value. UTC timestamp when this delivery or workflow was canceled.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCanceledAt() {
        return this.canceledAt;
    }
    /**
     * Gets the cancelReason property value. Reason this delivery, run, or request was canceled.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCancelReason() {
        return this.cancelReason;
    }
    /**
     * Gets the canEditNote property value. Whether the current user authored this editable note.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCanEditNote() {
        return this.canEditNote;
    }
    /**
     * Gets the complianceAction property value. Compliance action applied to this message, lead, or sender.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getComplianceAction() {
        return this.complianceAction;
    }
    /**
     * Gets the conversationId property value. Conversation ID that links this event timeline table row to the Leadping inbox thread.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConversationId() {
        return this.conversationId;
    }
    /**
     * Gets the createdAt property value. UTC timestamp when this event timeline table row was created.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the createdBy property value. Display name or identifier for the person or system that created this event timeline table row.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedBy() {
        return this.createdBy;
    }
    /**
     * Gets the deliveredAt property value. UTC timestamp when the provider confirmed delivery.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDeliveredAt() {
        return this.deliveredAt;
    }
    /**
     * Gets the description property value. Human-readable description that explains this event timeline table row to API users.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the direction property value. Communication direction for this event timeline table row, such as inbound or outbound.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDirection() {
        return this.direction;
    }
    /**
     * Gets the durationSeconds property value. Confirmed call talk time in seconds, when available.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getDurationSeconds() {
        return this.durationSeconds;
    }
    /**
     * Gets the errorCode property value. Machine-readable error code returned while processing this event timeline table row.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getErrorCode() {
        return this.errorCode;
    }
    /**
     * Gets the eventCategory property value. High-level category used to group this Leadping event.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEventCategory() {
        return this.eventCategory;
    }
    /**
     * Gets the eventType property value. Event type used to classify this timeline, SMS, call, or automation event.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEventType() {
        return this.eventType;
    }
    /**
     * Gets the failedAt property value. UTC timestamp when processing failed for this event timeline table row.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFailedAt() {
        return this.failedAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(63);
        deserializerMap.put("actorDisplayName", (n) -> { this.setActorDisplayName(n.getStringValue()); });
        deserializerMap.put("actorEmail", (n) -> { this.setActorEmail(n.getStringValue()); });
        deserializerMap.put("actorLeadId", (n) -> { this.setActorLeadId(n.getStringValue()); });
        deserializerMap.put("actorUserId", (n) -> { this.setActorUserId(n.getStringValue()); });
        deserializerMap.put("automationName", (n) -> { this.setAutomationName(n.getStringValue()); });
        deserializerMap.put("automationOutcome", (n) -> { this.setAutomationOutcome(n.getStringValue()); });
        deserializerMap.put("automationRunId", (n) -> { this.setAutomationRunId(n.getStringValue()); });
        deserializerMap.put("automationTextFailure", (n) -> { this.setAutomationTextFailure(n.getStringValue()); });
        deserializerMap.put("automationTextSkipped", (n) -> { this.setAutomationTextSkipped(n.getBooleanValue()); });
        deserializerMap.put("billableAmount", (n) -> { this.setBillableAmount(n.getDoubleValue()); });
        deserializerMap.put("billingStatus", (n) -> { this.setBillingStatus(n.getStringValue()); });
        deserializerMap.put("blockedAt", (n) -> { this.setBlockedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("callRecordingFileId", (n) -> { this.setCallRecordingFileId(n.getStringValue()); });
        deserializerMap.put("campaignId", (n) -> { this.setCampaignId(n.getStringValue()); });
        deserializerMap.put("canceledAt", (n) -> { this.setCanceledAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("cancelReason", (n) -> { this.setCancelReason(n.getStringValue()); });
        deserializerMap.put("canEditNote", (n) -> { this.setCanEditNote(n.getBooleanValue()); });
        deserializerMap.put("complianceAction", (n) -> { this.setComplianceAction(n.getStringValue()); });
        deserializerMap.put("conversationId", (n) -> { this.setConversationId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdBy", (n) -> { this.setCreatedBy(n.getStringValue()); });
        deserializerMap.put("deliveredAt", (n) -> { this.setDeliveredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("direction", (n) -> { this.setDirection(n.getStringValue()); });
        deserializerMap.put("durationSeconds", (n) -> { this.setDurationSeconds(n.getIntegerValue()); });
        deserializerMap.put("errorCode", (n) -> { this.setErrorCode(n.getStringValue()); });
        deserializerMap.put("eventCategory", (n) -> { this.setEventCategory(n.getStringValue()); });
        deserializerMap.put("eventType", (n) -> { this.setEventType(n.getStringValue()); });
        deserializerMap.put("failedAt", (n) -> { this.setFailedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("fromPhoneNumber", (n) -> { this.setFromPhoneNumber(n.getStringValue()); });
        deserializerMap.put("fromPhoneNumberId", (n) -> { this.setFromPhoneNumberId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isAutomated", (n) -> { this.setIsAutomated(n.getBooleanValue()); });
        deserializerMap.put("isBudgetDelayed", (n) -> { this.setIsBudgetDelayed(n.getBooleanValue()); });
        deserializerMap.put("isDemo", (n) -> { this.setIsDemo(n.getBooleanValue()); });
        deserializerMap.put("isDuplicateSubmission", (n) -> { this.setIsDuplicateSubmission(n.getBooleanValue()); });
        deserializerMap.put("leadId", (n) -> { this.setLeadId(n.getStringValue()); });
        deserializerMap.put("media", (n) -> { this.setMedia(n.getCollectionOfObjectValues(MessageMediaAttachment::createFromDiscriminatorValue)); });
        deserializerMap.put("nextRetryAt", (n) -> { this.setNextRetryAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("noteEdited", (n) -> { this.setNoteEdited(n.getBooleanValue()); });
        deserializerMap.put("outboundPhoneNumberId", (n) -> { this.setOutboundPhoneNumberId(n.getStringValue()); });
        deserializerMap.put("queuedAt", (n) -> { this.setQueuedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("receivedAt", (n) -> { this.setReceivedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("relatedEntityId", (n) -> { this.setRelatedEntityId(n.getStringValue()); });
        deserializerMap.put("relatedEntityType", (n) -> { this.setRelatedEntityType(n.getStringValue()); });
        deserializerMap.put("retryCount", (n) -> { this.setRetryCount(n.getIntegerValue()); });
        deserializerMap.put("scheduledFor", (n) -> { this.setScheduledFor(n.getOffsetDateTimeValue()); });
        deserializerMap.put("scheduledReason", (n) -> { this.setScheduledReason(n.getStringValue()); });
        deserializerMap.put("selectionReason", (n) -> { this.setSelectionReason(n.getEnumValue(EventTableRowSelectionReason::forValue)); });
        deserializerMap.put("sendingStartedAt", (n) -> { this.setSendingStartedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("sourceId", (n) -> { this.setSourceId(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(EventTableRowStatus::forValue)); });
        deserializerMap.put("statusReason", (n) -> { this.setStatusReason(n.getStringValue()); });
        deserializerMap.put("summary", (n) -> { this.setSummary(n.getStringValue()); });
        deserializerMap.put("tags", (n) -> { this.setTags(n.getCollectionOfObjectValues(TagSummary::createFromDiscriminatorValue)); });
        deserializerMap.put("timelineCategory", (n) -> { this.setTimelineCategory(n.getStringValue()); });
        deserializerMap.put("timelineType", (n) -> { this.setTimelineType(n.getEnumValue(EventTimelineType::forValue)); });
        deserializerMap.put("toPhoneNumber", (n) -> { this.setToPhoneNumber(n.getStringValue()); });
        deserializerMap.put("trafficType", (n) -> { this.setTrafficType(n.getEnumValue(EventTableRowTrafficType::forValue)); });
        deserializerMap.put("undeliverableAt", (n) -> { this.setUndeliverableAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("voicemailUrl", (n) -> { this.setVoicemailUrl(n.getStringValue()); });
        deserializerMap.put("wasManuallyOverridden", (n) -> { this.setWasManuallyOverridden(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fromPhoneNumber property value. Sender phone number used for this communication.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFromPhoneNumber() {
        return this.fromPhoneNumber;
    }
    /**
     * Gets the fromPhoneNumberId property value. Sender phone number ID used for this outbound SMS or call.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFromPhoneNumberId() {
        return this.fromPhoneNumberId;
    }
    /**
     * Gets the id property value. Unique Leadping identifier for this event timeline table row.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the isAutomated property value. Whether automation initiated this event.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsAutomated() {
        return this.isAutomated;
    }
    /**
     * Gets the isBudgetDelayed property value. Whether the scheduled send is waiting for spending capacity to reset.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsBudgetDelayed() {
        return this.isBudgetDelayed;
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
     * Gets the isDuplicateSubmission property value. Whether another submission matched this existing lead.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsDuplicateSubmission() {
        return this.isDuplicateSubmission;
    }
    /**
     * Gets the leadId property value. Lead ID associated with this timeline event.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadId() {
        return this.leadId;
    }
    /**
     * Gets the media property value. Media attached to an MMS timeline event.
     * @return a {@link java.util.List<MessageMediaAttachment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MessageMediaAttachment> getMedia() {
        return this.media;
    }
    /**
     * Gets the nextRetryAt property value. UTC timestamp when Leadping will retry this event timeline table row.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getNextRetryAt() {
        return this.nextRetryAt;
    }
    /**
     * Gets the noteEdited property value. Whether the note has been edited.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNoteEdited() {
        return this.noteEdited;
    }
    /**
     * Gets the outboundPhoneNumberId property value. Phone number ID selected for outbound delivery.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOutboundPhoneNumberId() {
        return this.outboundPhoneNumberId;
    }
    /**
     * Gets the queuedAt property value. UTC timestamp when Leadping queued this event timeline table row for processing.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getQueuedAt() {
        return this.queuedAt;
    }
    /**
     * Gets the receivedAt property value. UTC timestamp when Leadping received this inbound event or message.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReceivedAt() {
        return this.receivedAt;
    }
    /**
     * Gets the relatedEntityId property value. Related entity ID connected to this event or notification.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRelatedEntityId() {
        return this.relatedEntityId;
    }
    /**
     * Gets the relatedEntityType property value. Related entity type connected to this event or notification.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRelatedEntityType() {
        return this.relatedEntityType;
    }
    /**
     * Gets the retryCount property value. Number of retry attempts already made for this event timeline table row.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getRetryCount() {
        return this.retryCount;
    }
    /**
     * Gets the scheduledFor property value. UTC timestamp when the related delivery or workflow action is scheduled to run.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getScheduledFor() {
        return this.scheduledFor;
    }
    /**
     * Gets the scheduledReason property value. Reason Leadping scheduled this delivery for a later time.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getScheduledReason() {
        return this.scheduledReason;
    }
    /**
     * Gets the selectionReason property value. Explains why Leadping selected, rejected, or substituted an outgoing caller or messaging number.
     * @return a {@link EventTableRowSelectionReason}
     */
    @jakarta.annotation.Nullable
    public EventTableRowSelectionReason getSelectionReason() {
        return this.selectionReason;
    }
    /**
     * Gets the sendingStartedAt property value. UTC timestamp when Leadping began sending this message.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSendingStartedAt() {
        return this.sendingStartedAt;
    }
    /**
     * Gets the sentAt property value. UTC timestamp when Leadping sent this message to the provider.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSentAt() {
        return this.sentAt;
    }
    /**
     * Gets the sourceId property value. Lead source ID used for event attribution.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSourceId() {
        return this.sourceId;
    }
    /**
     * Gets the status property value. Provides the customer-facing outcome shown for an item in a lead or conversation timeline.
     * @return a {@link EventTableRowStatus}
     */
    @jakarta.annotation.Nullable
    public EventTableRowStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the statusReason property value. Human-readable reason explaining the current status of this event timeline table row.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStatusReason() {
        return this.statusReason;
    }
    /**
     * Gets the summary property value. Short human-readable summary of this event timeline table row for lists, timelines, and notifications.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSummary() {
        return this.summary;
    }
    /**
     * Gets the tags property value. Tags affected by this event, including their display colors.
     * @return a {@link java.util.List<TagSummary>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TagSummary> getTags() {
        return this.tags;
    }
    /**
     * Gets the timelineCategory property value. Timeline category used to group events for display and filtering.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimelineCategory() {
        return this.timelineCategory;
    }
    /**
     * Gets the timelineType property value. Classifies the kind of activity displayed in a lead or conversation event timeline.
     * @return a {@link EventTimelineType}
     */
    @jakarta.annotation.Nullable
    public EventTimelineType getTimelineType() {
        return this.timelineType;
    }
    /**
     * Gets the toPhoneNumber property value. Recipient phone number used for this communication.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getToPhoneNumber() {
        return this.toPhoneNumber;
    }
    /**
     * Gets the trafficType property value. Classifies messaging traffic by conversational, informational, marketing, or other compliance-relevant purpose.
     * @return a {@link EventTableRowTrafficType}
     */
    @jakarta.annotation.Nullable
    public EventTableRowTrafficType getTrafficType() {
        return this.trafficType;
    }
    /**
     * Gets the undeliverableAt property value. UTC timestamp when the provider marked the message undeliverable.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUndeliverableAt() {
        return this.undeliverableAt;
    }
    /**
     * Gets the voicemailUrl property value. Playable recording URL for voicemail events.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVoicemailUrl() {
        return this.voicemailUrl;
    }
    /**
     * Gets the wasManuallyOverridden property value. Indicates whether a user manually overrode Leadping&apos;s automatic number selection for this event timeline table row.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getWasManuallyOverridden() {
        return this.wasManuallyOverridden;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("actorDisplayName", this.getActorDisplayName());
        writer.writeStringValue("actorEmail", this.getActorEmail());
        writer.writeStringValue("actorLeadId", this.getActorLeadId());
        writer.writeStringValue("actorUserId", this.getActorUserId());
        writer.writeStringValue("automationName", this.getAutomationName());
        writer.writeStringValue("automationOutcome", this.getAutomationOutcome());
        writer.writeStringValue("automationRunId", this.getAutomationRunId());
        writer.writeStringValue("automationTextFailure", this.getAutomationTextFailure());
        writer.writeBooleanValue("automationTextSkipped", this.getAutomationTextSkipped());
        writer.writeDoubleValue("billableAmount", this.getBillableAmount());
        writer.writeStringValue("billingStatus", this.getBillingStatus());
        writer.writeOffsetDateTimeValue("blockedAt", this.getBlockedAt());
        writer.writeStringValue("callRecordingFileId", this.getCallRecordingFileId());
        writer.writeStringValue("campaignId", this.getCampaignId());
        writer.writeOffsetDateTimeValue("canceledAt", this.getCanceledAt());
        writer.writeStringValue("cancelReason", this.getCancelReason());
        writer.writeBooleanValue("canEditNote", this.getCanEditNote());
        writer.writeStringValue("complianceAction", this.getComplianceAction());
        writer.writeStringValue("conversationId", this.getConversationId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("createdBy", this.getCreatedBy());
        writer.writeOffsetDateTimeValue("deliveredAt", this.getDeliveredAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("direction", this.getDirection());
        writer.writeIntegerValue("durationSeconds", this.getDurationSeconds());
        writer.writeStringValue("errorCode", this.getErrorCode());
        writer.writeStringValue("eventCategory", this.getEventCategory());
        writer.writeStringValue("eventType", this.getEventType());
        writer.writeOffsetDateTimeValue("failedAt", this.getFailedAt());
        writer.writeStringValue("fromPhoneNumber", this.getFromPhoneNumber());
        writer.writeStringValue("fromPhoneNumberId", this.getFromPhoneNumberId());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isAutomated", this.getIsAutomated());
        writer.writeBooleanValue("isBudgetDelayed", this.getIsBudgetDelayed());
        writer.writeBooleanValue("isDemo", this.getIsDemo());
        writer.writeBooleanValue("isDuplicateSubmission", this.getIsDuplicateSubmission());
        writer.writeStringValue("leadId", this.getLeadId());
        writer.writeCollectionOfObjectValues("media", this.getMedia());
        writer.writeOffsetDateTimeValue("nextRetryAt", this.getNextRetryAt());
        writer.writeBooleanValue("noteEdited", this.getNoteEdited());
        writer.writeStringValue("outboundPhoneNumberId", this.getOutboundPhoneNumberId());
        writer.writeOffsetDateTimeValue("queuedAt", this.getQueuedAt());
        writer.writeOffsetDateTimeValue("receivedAt", this.getReceivedAt());
        writer.writeStringValue("relatedEntityId", this.getRelatedEntityId());
        writer.writeStringValue("relatedEntityType", this.getRelatedEntityType());
        writer.writeIntegerValue("retryCount", this.getRetryCount());
        writer.writeOffsetDateTimeValue("scheduledFor", this.getScheduledFor());
        writer.writeStringValue("scheduledReason", this.getScheduledReason());
        writer.writeEnumValue("selectionReason", this.getSelectionReason());
        writer.writeOffsetDateTimeValue("sendingStartedAt", this.getSendingStartedAt());
        writer.writeOffsetDateTimeValue("sentAt", this.getSentAt());
        writer.writeStringValue("sourceId", this.getSourceId());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("statusReason", this.getStatusReason());
        writer.writeStringValue("summary", this.getSummary());
        writer.writeCollectionOfObjectValues("tags", this.getTags());
        writer.writeStringValue("timelineCategory", this.getTimelineCategory());
        writer.writeEnumValue("timelineType", this.getTimelineType());
        writer.writeStringValue("toPhoneNumber", this.getToPhoneNumber());
        writer.writeEnumValue("trafficType", this.getTrafficType());
        writer.writeOffsetDateTimeValue("undeliverableAt", this.getUndeliverableAt());
        writer.writeStringValue("voicemailUrl", this.getVoicemailUrl());
        writer.writeBooleanValue("wasManuallyOverridden", this.getWasManuallyOverridden());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the actorDisplayName property value. Display name for the person or system that created this event timeline table row.
     * @param value Value to set for the actorDisplayName property.
     */
    public void setActorDisplayName(@jakarta.annotation.Nullable final String value) {
        this.actorDisplayName = value;
    }
    /**
     * Sets the actorEmail property value. Email address for the person who created this event timeline table row.
     * @param value Value to set for the actorEmail property.
     */
    public void setActorEmail(@jakarta.annotation.Nullable final String value) {
        this.actorEmail = value;
    }
    /**
     * Sets the actorLeadId property value. The lead who performed this action.
     * @param value Value to set for the actorLeadId property.
     */
    public void setActorLeadId(@jakarta.annotation.Nullable final String value) {
        this.actorLeadId = value;
    }
    /**
     * Sets the actorUserId property value. User ID for the person or system that created this event timeline table row.
     * @param value Value to set for the actorUserId property.
     */
    public void setActorUserId(@jakarta.annotation.Nullable final String value) {
        this.actorUserId = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the automationName property value. Name of the automation associated with this event.
     * @param value Value to set for the automationName property.
     */
    public void setAutomationName(@jakarta.annotation.Nullable final String value) {
        this.automationName = value;
    }
    /**
     * Sets the automationOutcome property value. Customer-visible outcome of the associated automation run.
     * @param value Value to set for the automationOutcome property.
     */
    public void setAutomationOutcome(@jakarta.annotation.Nullable final String value) {
        this.automationOutcome = value;
    }
    /**
     * Sets the automationRunId property value. Automation run ID opened from this automation event.
     * @param value Value to set for the automationRunId property.
     */
    public void setAutomationRunId(@jakarta.annotation.Nullable final String value) {
        this.automationRunId = value;
    }
    /**
     * Sets the automationTextFailure property value. Customer-visible reason a text step failed or was skipped in the associated automation run.
     * @param value Value to set for the automationTextFailure property.
     */
    public void setAutomationTextFailure(@jakarta.annotation.Nullable final String value) {
        this.automationTextFailure = value;
    }
    /**
     * Sets the automationTextSkipped property value. Whether the automated text was skipped before sending.
     * @param value Value to set for the automationTextSkipped property.
     */
    public void setAutomationTextSkipped(@jakarta.annotation.Nullable final Boolean value) {
        this.automationTextSkipped = value;
    }
    /**
     * Sets the billableAmount property value. Monetary amount billed for this Leadping communication or transaction.
     * @param value Value to set for the billableAmount property.
     */
    public void setBillableAmount(@jakarta.annotation.Nullable final Double value) {
        this.billableAmount = value;
    }
    /**
     * Sets the billingStatus property value. Billing state for this communication, charge, or transaction.
     * @param value Value to set for the billingStatus property.
     */
    public void setBillingStatus(@jakarta.annotation.Nullable final String value) {
        this.billingStatus = value;
    }
    /**
     * Sets the blockedAt property value. UTC timestamp when Leadping blocked this communication.
     * @param value Value to set for the blockedAt property.
     */
    public void setBlockedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.blockedAt = value;
    }
    /**
     * Sets the callRecordingFileId property value. Archived conversation audio available through the protected files endpoint.
     * @param value Value to set for the callRecordingFileId property.
     */
    public void setCallRecordingFileId(@jakarta.annotation.Nullable final String value) {
        this.callRecordingFileId = value;
    }
    /**
     * Sets the campaignId property value. Messaging campaign identifier associated with this event timeline table row.
     * @param value Value to set for the campaignId property.
     */
    public void setCampaignId(@jakarta.annotation.Nullable final String value) {
        this.campaignId = value;
    }
    /**
     * Sets the canceledAt property value. UTC timestamp when this delivery or workflow was canceled.
     * @param value Value to set for the canceledAt property.
     */
    public void setCanceledAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.canceledAt = value;
    }
    /**
     * Sets the cancelReason property value. Reason this delivery, run, or request was canceled.
     * @param value Value to set for the cancelReason property.
     */
    public void setCancelReason(@jakarta.annotation.Nullable final String value) {
        this.cancelReason = value;
    }
    /**
     * Sets the canEditNote property value. Whether the current user authored this editable note.
     * @param value Value to set for the canEditNote property.
     */
    public void setCanEditNote(@jakarta.annotation.Nullable final Boolean value) {
        this.canEditNote = value;
    }
    /**
     * Sets the complianceAction property value. Compliance action applied to this message, lead, or sender.
     * @param value Value to set for the complianceAction property.
     */
    public void setComplianceAction(@jakarta.annotation.Nullable final String value) {
        this.complianceAction = value;
    }
    /**
     * Sets the conversationId property value. Conversation ID that links this event timeline table row to the Leadping inbox thread.
     * @param value Value to set for the conversationId property.
     */
    public void setConversationId(@jakarta.annotation.Nullable final String value) {
        this.conversationId = value;
    }
    /**
     * Sets the createdAt property value. UTC timestamp when this event timeline table row was created.
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdBy property value. Display name or identifier for the person or system that created this event timeline table row.
     * @param value Value to set for the createdBy property.
     */
    public void setCreatedBy(@jakarta.annotation.Nullable final String value) {
        this.createdBy = value;
    }
    /**
     * Sets the deliveredAt property value. UTC timestamp when the provider confirmed delivery.
     * @param value Value to set for the deliveredAt property.
     */
    public void setDeliveredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.deliveredAt = value;
    }
    /**
     * Sets the description property value. Human-readable description that explains this event timeline table row to API users.
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the direction property value. Communication direction for this event timeline table row, such as inbound or outbound.
     * @param value Value to set for the direction property.
     */
    public void setDirection(@jakarta.annotation.Nullable final String value) {
        this.direction = value;
    }
    /**
     * Sets the durationSeconds property value. Confirmed call talk time in seconds, when available.
     * @param value Value to set for the durationSeconds property.
     */
    public void setDurationSeconds(@jakarta.annotation.Nullable final Integer value) {
        this.durationSeconds = value;
    }
    /**
     * Sets the errorCode property value. Machine-readable error code returned while processing this event timeline table row.
     * @param value Value to set for the errorCode property.
     */
    public void setErrorCode(@jakarta.annotation.Nullable final String value) {
        this.errorCode = value;
    }
    /**
     * Sets the eventCategory property value. High-level category used to group this Leadping event.
     * @param value Value to set for the eventCategory property.
     */
    public void setEventCategory(@jakarta.annotation.Nullable final String value) {
        this.eventCategory = value;
    }
    /**
     * Sets the eventType property value. Event type used to classify this timeline, SMS, call, or automation event.
     * @param value Value to set for the eventType property.
     */
    public void setEventType(@jakarta.annotation.Nullable final String value) {
        this.eventType = value;
    }
    /**
     * Sets the failedAt property value. UTC timestamp when processing failed for this event timeline table row.
     * @param value Value to set for the failedAt property.
     */
    public void setFailedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.failedAt = value;
    }
    /**
     * Sets the fromPhoneNumber property value. Sender phone number used for this communication.
     * @param value Value to set for the fromPhoneNumber property.
     */
    public void setFromPhoneNumber(@jakarta.annotation.Nullable final String value) {
        this.fromPhoneNumber = value;
    }
    /**
     * Sets the fromPhoneNumberId property value. Sender phone number ID used for this outbound SMS or call.
     * @param value Value to set for the fromPhoneNumberId property.
     */
    public void setFromPhoneNumberId(@jakarta.annotation.Nullable final String value) {
        this.fromPhoneNumberId = value;
    }
    /**
     * Sets the id property value. Unique Leadping identifier for this event timeline table row.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the isAutomated property value. Whether automation initiated this event.
     * @param value Value to set for the isAutomated property.
     */
    public void setIsAutomated(@jakarta.annotation.Nullable final Boolean value) {
        this.isAutomated = value;
    }
    /**
     * Sets the isBudgetDelayed property value. Whether the scheduled send is waiting for spending capacity to reset.
     * @param value Value to set for the isBudgetDelayed property.
     */
    public void setIsBudgetDelayed(@jakarta.annotation.Nullable final Boolean value) {
        this.isBudgetDelayed = value;
    }
    /**
     * Sets the isDemo property value. Whether this record belongs to demo data.
     * @param value Value to set for the isDemo property.
     */
    public void setIsDemo(@jakarta.annotation.Nullable final Boolean value) {
        this.isDemo = value;
    }
    /**
     * Sets the isDuplicateSubmission property value. Whether another submission matched this existing lead.
     * @param value Value to set for the isDuplicateSubmission property.
     */
    public void setIsDuplicateSubmission(@jakarta.annotation.Nullable final Boolean value) {
        this.isDuplicateSubmission = value;
    }
    /**
     * Sets the leadId property value. Lead ID associated with this timeline event.
     * @param value Value to set for the leadId property.
     */
    public void setLeadId(@jakarta.annotation.Nullable final String value) {
        this.leadId = value;
    }
    /**
     * Sets the media property value. Media attached to an MMS timeline event.
     * @param value Value to set for the media property.
     */
    public void setMedia(@jakarta.annotation.Nullable final java.util.List<MessageMediaAttachment> value) {
        this.media = value;
    }
    /**
     * Sets the nextRetryAt property value. UTC timestamp when Leadping will retry this event timeline table row.
     * @param value Value to set for the nextRetryAt property.
     */
    public void setNextRetryAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.nextRetryAt = value;
    }
    /**
     * Sets the noteEdited property value. Whether the note has been edited.
     * @param value Value to set for the noteEdited property.
     */
    public void setNoteEdited(@jakarta.annotation.Nullable final Boolean value) {
        this.noteEdited = value;
    }
    /**
     * Sets the outboundPhoneNumberId property value. Phone number ID selected for outbound delivery.
     * @param value Value to set for the outboundPhoneNumberId property.
     */
    public void setOutboundPhoneNumberId(@jakarta.annotation.Nullable final String value) {
        this.outboundPhoneNumberId = value;
    }
    /**
     * Sets the queuedAt property value. UTC timestamp when Leadping queued this event timeline table row for processing.
     * @param value Value to set for the queuedAt property.
     */
    public void setQueuedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.queuedAt = value;
    }
    /**
     * Sets the receivedAt property value. UTC timestamp when Leadping received this inbound event or message.
     * @param value Value to set for the receivedAt property.
     */
    public void setReceivedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.receivedAt = value;
    }
    /**
     * Sets the relatedEntityId property value. Related entity ID connected to this event or notification.
     * @param value Value to set for the relatedEntityId property.
     */
    public void setRelatedEntityId(@jakarta.annotation.Nullable final String value) {
        this.relatedEntityId = value;
    }
    /**
     * Sets the relatedEntityType property value. Related entity type connected to this event or notification.
     * @param value Value to set for the relatedEntityType property.
     */
    public void setRelatedEntityType(@jakarta.annotation.Nullable final String value) {
        this.relatedEntityType = value;
    }
    /**
     * Sets the retryCount property value. Number of retry attempts already made for this event timeline table row.
     * @param value Value to set for the retryCount property.
     */
    public void setRetryCount(@jakarta.annotation.Nullable final Integer value) {
        this.retryCount = value;
    }
    /**
     * Sets the scheduledFor property value. UTC timestamp when the related delivery or workflow action is scheduled to run.
     * @param value Value to set for the scheduledFor property.
     */
    public void setScheduledFor(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.scheduledFor = value;
    }
    /**
     * Sets the scheduledReason property value. Reason Leadping scheduled this delivery for a later time.
     * @param value Value to set for the scheduledReason property.
     */
    public void setScheduledReason(@jakarta.annotation.Nullable final String value) {
        this.scheduledReason = value;
    }
    /**
     * Sets the selectionReason property value. Explains why Leadping selected, rejected, or substituted an outgoing caller or messaging number.
     * @param value Value to set for the selectionReason property.
     */
    public void setSelectionReason(@jakarta.annotation.Nullable final EventTableRowSelectionReason value) {
        this.selectionReason = value;
    }
    /**
     * Sets the sendingStartedAt property value. UTC timestamp when Leadping began sending this message.
     * @param value Value to set for the sendingStartedAt property.
     */
    public void setSendingStartedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.sendingStartedAt = value;
    }
    /**
     * Sets the sentAt property value. UTC timestamp when Leadping sent this message to the provider.
     * @param value Value to set for the sentAt property.
     */
    public void setSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.sentAt = value;
    }
    /**
     * Sets the sourceId property value. Lead source ID used for event attribution.
     * @param value Value to set for the sourceId property.
     */
    public void setSourceId(@jakarta.annotation.Nullable final String value) {
        this.sourceId = value;
    }
    /**
     * Sets the status property value. Provides the customer-facing outcome shown for an item in a lead or conversation timeline.
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final EventTableRowStatus value) {
        this.status = value;
    }
    /**
     * Sets the statusReason property value. Human-readable reason explaining the current status of this event timeline table row.
     * @param value Value to set for the statusReason property.
     */
    public void setStatusReason(@jakarta.annotation.Nullable final String value) {
        this.statusReason = value;
    }
    /**
     * Sets the summary property value. Short human-readable summary of this event timeline table row for lists, timelines, and notifications.
     * @param value Value to set for the summary property.
     */
    public void setSummary(@jakarta.annotation.Nullable final String value) {
        this.summary = value;
    }
    /**
     * Sets the tags property value. Tags affected by this event, including their display colors.
     * @param value Value to set for the tags property.
     */
    public void setTags(@jakarta.annotation.Nullable final java.util.List<TagSummary> value) {
        this.tags = value;
    }
    /**
     * Sets the timelineCategory property value. Timeline category used to group events for display and filtering.
     * @param value Value to set for the timelineCategory property.
     */
    public void setTimelineCategory(@jakarta.annotation.Nullable final String value) {
        this.timelineCategory = value;
    }
    /**
     * Sets the timelineType property value. Classifies the kind of activity displayed in a lead or conversation event timeline.
     * @param value Value to set for the timelineType property.
     */
    public void setTimelineType(@jakarta.annotation.Nullable final EventTimelineType value) {
        this.timelineType = value;
    }
    /**
     * Sets the toPhoneNumber property value. Recipient phone number used for this communication.
     * @param value Value to set for the toPhoneNumber property.
     */
    public void setToPhoneNumber(@jakarta.annotation.Nullable final String value) {
        this.toPhoneNumber = value;
    }
    /**
     * Sets the trafficType property value. Classifies messaging traffic by conversational, informational, marketing, or other compliance-relevant purpose.
     * @param value Value to set for the trafficType property.
     */
    public void setTrafficType(@jakarta.annotation.Nullable final EventTableRowTrafficType value) {
        this.trafficType = value;
    }
    /**
     * Sets the undeliverableAt property value. UTC timestamp when the provider marked the message undeliverable.
     * @param value Value to set for the undeliverableAt property.
     */
    public void setUndeliverableAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.undeliverableAt = value;
    }
    /**
     * Sets the voicemailUrl property value. Playable recording URL for voicemail events.
     * @param value Value to set for the voicemailUrl property.
     */
    public void setVoicemailUrl(@jakarta.annotation.Nullable final String value) {
        this.voicemailUrl = value;
    }
    /**
     * Sets the wasManuallyOverridden property value. Indicates whether a user manually overrode Leadping&apos;s automatic number selection for this event timeline table row.
     * @param value Value to set for the wasManuallyOverridden property.
     */
    public void setWasManuallyOverridden(@jakarta.annotation.Nullable final Boolean value) {
        this.wasManuallyOverridden = value;
    }
}
