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
 * Describes conversation data returned by Leadping.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConversationResponse implements AdditionalDataHolder, Parsable {
    /**
     * Phone number ID currently active for outbound delivery.
     */
    private String activeOutboundPhoneNumberId;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * UTC timestamp when this record was archived.
     */
    private OffsetDateTime archivedAt;
    /**
     * Defines why a lead was removed from the active working pipeline.
     */
    private Integer archiveReason;
    /**
     * The reason a conversation appears in the priority inbox.
     */
    private Integer assignedInboxAction;
    /**
     * The lead assignee used for inbox audience selection.
     */
    private String assignedToUserId;
    /**
     * Names of the distinct automations in which this lead is currently enrolled.
     */
    private java.util.List<String> automationNames;
    /**
     * Optional profile image URL explicitly associated with the lead.
     */
    private String avatarUrl;
    /**
     * Rep-selected time for the next call attempt.
     */
    private OffsetDateTime callRetryAt;
    /**
     * Current manual voice eligibility, including contact hours. Populated on individual conversation reads. Sender readiness and billing are checked when calling; null means eligibility has not been evaluated.
     */
    private Boolean canCallNow;
    /**
     * Current manual SMS eligibility, including contact hours. Populated on individual conversation reads. Sender readiness and billing are checked when sending; null means eligibility has not been evaluated.
     */
    private Boolean canTextNow;
    /**
     * Consent verification status of the associated lead; not a live call-readiness guarantee.
     */
    private String complianceStatus;
    /**
     * Summary schema for Leadping API current lead status change summary data used in dashboards and reports.
     */
    private ConversationResponseCurrentLeadStatus currentLeadStatus;
    /**
     * Next scheduled change requiring fresh server eligibility for this live row.
     */
    private OffsetDateTime eligibilityChangesAt;
    /**
     * Call filters satisfied by this live row regardless of its winning priority action.
     */
    private java.util.List<Integer> eligibleCallActions;
    /**
     * Email address used to resolve the lead&apos;s avatar when available.
     */
    private String email;
    /**
     * Monotonic event boundary. Mark-read requests must send the version the reader observed.
     */
    private Long eventVersion;
    /**
     * First name of the lead, user, or contact represented by this conversation response.
     */
    private String firstName;
    /**
     * Unique Leadping identifier for this conversation response.
     */
    private String id;
    /**
     * The reason a conversation appears in the priority inbox.
     */
    private Integer inboxAction;
    /**
     * Timestamp for inbox action assigned on the conversation.
     */
    private OffsetDateTime inboxActionAssignedAt;
    /**
     * Customer reply time, due time, or request time explaining the action.
     */
    private OffsetDateTime inboxActionAt;
    /**
     * Indicates whether the Leadping conversation has been archived.
     */
    private Boolean isArchived;
    /**
     * Whether this record belongs to demo data.
     */
    private Boolean isDemo;
    /**
     * Indicates whether the current user has unread activity in the conversation.
     */
    private Boolean isUnread;
    /**
     * Timestamp for last agent reply on the conversation.
     */
    private OffsetDateTime lastAgentReplyAt;
    /**
     * UTC timestamp when the most recent conversation event occurred.
     */
    private OffsetDateTime lastEventAt;
    /**
     * Indicates that the most recent conversation activity is an internal note.
     */
    private Boolean lastEventIsInternalNote;
    /**
     * UTC timestamp of the latest inbound customer activity.
     */
    private OffsetDateTime lastInboundAt;
    /**
     * Identifier of the latest inbound activity when the source supplies one.
     */
    private String lastInboundEventId;
    /**
     * Preview of the latest inbound customer activity, preserved across outbound updates.
     */
    private String lastInboundSnippet;
    /**
     * Last name of the lead, user, or contact represented by this conversation response.
     */
    private String lastName;
    /**
     * Most recent message preview shown for the conversation.
     */
    private String lastSnippet;
    /**
     * Timestamp of the conversation activity shown in LastSnippet.
     */
    private OffsetDateTime lastSnippetAt;
    /**
     * When the associated lead was created.
     */
    private OffsetDateTime leadCreatedAt;
    /**
     * Whether the associated lead is enabled for selection.
     */
    private Boolean leadEnabled;
    /**
     * Lead ID associated with this inbox conversation.
     */
    private String leadId;
    /**
     * Lead&apos;s phone number used for conversation matching and outreach.
     */
    private String leadPhoneNumber;
    /**
     * Whether a customer reply is awaiting a manual response or acknowledgement.
     */
    private Boolean needsReply;
    /**
     * Recommended next step to move this conversation response forward.
     */
    private String nextStep;
    /**
     * Phone number ID manually chosen to override automatic outbound selection.
     */
    private String outboundPhoneNumberOverrideId;
    /**
     * Extends an identifier-and-name resource reference with an optional string value used for display or selection metadata.
     */
    private ConversationResponsePhoneNumber phoneNumber;
    /**
     * The reason a conversation appears in the priority inbox.
     */
    private Integer priorityCallAction;
    /**
     * Timestamp for priority call on the conversation.
     */
    private OffsetDateTime priorityCallAt;
    /**
     * Priority label.
     */
    private String priorityLabel;
    /**
     * Priority preview.
     */
    private String priorityPreview;
    /**
     * Monotonic inbound reply boundary used when marking a conversation handled.
     */
    private Long replyVersion;
    /**
     * Defines the customer-facing operational status for an inbox conversation.
     */
    private ConversationResponseStatus status;
    /**
     * Human-readable reason explaining the current status of this conversation response.
     */
    private String statusReason;
    /**
     * Instantiates a new {@link ConversationResponse} and sets the default values.
     */
    public ConversationResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConversationResponse}
     */
    @jakarta.annotation.Nonnull
    public static ConversationResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConversationResponse();
    }
    /**
     * Gets the activeOutboundPhoneNumberId property value. Phone number ID currently active for outbound delivery.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActiveOutboundPhoneNumberId() {
        return this.activeOutboundPhoneNumberId;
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
     * Gets the archivedAt property value. UTC timestamp when this record was archived.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getArchivedAt() {
        return this.archivedAt;
    }
    /**
     * Gets the archiveReason property value. Defines why a lead was removed from the active working pipeline.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getArchiveReason() {
        return this.archiveReason;
    }
    /**
     * Gets the assignedInboxAction property value. The reason a conversation appears in the priority inbox.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAssignedInboxAction() {
        return this.assignedInboxAction;
    }
    /**
     * Gets the assignedToUserId property value. The lead assignee used for inbox audience selection.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAssignedToUserId() {
        return this.assignedToUserId;
    }
    /**
     * Gets the automationNames property value. Names of the distinct automations in which this lead is currently enrolled.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAutomationNames() {
        return this.automationNames;
    }
    /**
     * Gets the avatarUrl property value. Optional profile image URL explicitly associated with the lead.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAvatarUrl() {
        return this.avatarUrl;
    }
    /**
     * Gets the callRetryAt property value. Rep-selected time for the next call attempt.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCallRetryAt() {
        return this.callRetryAt;
    }
    /**
     * Gets the canCallNow property value. Current manual voice eligibility, including contact hours. Populated on individual conversation reads. Sender readiness and billing are checked when calling; null means eligibility has not been evaluated.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCanCallNow() {
        return this.canCallNow;
    }
    /**
     * Gets the canTextNow property value. Current manual SMS eligibility, including contact hours. Populated on individual conversation reads. Sender readiness and billing are checked when sending; null means eligibility has not been evaluated.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCanTextNow() {
        return this.canTextNow;
    }
    /**
     * Gets the complianceStatus property value. Consent verification status of the associated lead; not a live call-readiness guarantee.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getComplianceStatus() {
        return this.complianceStatus;
    }
    /**
     * Gets the currentLeadStatus property value. Summary schema for Leadping API current lead status change summary data used in dashboards and reports.
     * @return a {@link ConversationResponseCurrentLeadStatus}
     */
    @jakarta.annotation.Nullable
    public ConversationResponseCurrentLeadStatus getCurrentLeadStatus() {
        return this.currentLeadStatus;
    }
    /**
     * Gets the eligibilityChangesAt property value. Next scheduled change requiring fresh server eligibility for this live row.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getEligibilityChangesAt() {
        return this.eligibilityChangesAt;
    }
    /**
     * Gets the eligibleCallActions property value. Call filters satisfied by this live row regardless of its winning priority action.
     * @return a {@link java.util.List<Integer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Integer> getEligibleCallActions() {
        return this.eligibleCallActions;
    }
    /**
     * Gets the email property value. Email address used to resolve the lead&apos;s avatar when available.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmail() {
        return this.email;
    }
    /**
     * Gets the eventVersion property value. Monotonic event boundary. Mark-read requests must send the version the reader observed.
     * @return a {@link Long}
     */
    @jakarta.annotation.Nullable
    public Long getEventVersion() {
        return this.eventVersion;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(48);
        deserializerMap.put("activeOutboundPhoneNumberId", (n) -> { this.setActiveOutboundPhoneNumberId(n.getStringValue()); });
        deserializerMap.put("archivedAt", (n) -> { this.setArchivedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("archiveReason", (n) -> { this.setArchiveReason(n.getIntegerValue()); });
        deserializerMap.put("assignedInboxAction", (n) -> { this.setAssignedInboxAction(n.getIntegerValue()); });
        deserializerMap.put("assignedToUserId", (n) -> { this.setAssignedToUserId(n.getStringValue()); });
        deserializerMap.put("automationNames", (n) -> { this.setAutomationNames(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("avatarUrl", (n) -> { this.setAvatarUrl(n.getStringValue()); });
        deserializerMap.put("callRetryAt", (n) -> { this.setCallRetryAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("canCallNow", (n) -> { this.setCanCallNow(n.getBooleanValue()); });
        deserializerMap.put("canTextNow", (n) -> { this.setCanTextNow(n.getBooleanValue()); });
        deserializerMap.put("complianceStatus", (n) -> { this.setComplianceStatus(n.getStringValue()); });
        deserializerMap.put("currentLeadStatus", (n) -> { this.setCurrentLeadStatus(n.getObjectValue(ConversationResponseCurrentLeadStatus::createFromDiscriminatorValue)); });
        deserializerMap.put("eligibilityChangesAt", (n) -> { this.setEligibilityChangesAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("eligibleCallActions", (n) -> { this.setEligibleCallActions(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("eventVersion", (n) -> { this.setEventVersion(n.getLongValue()); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("inboxAction", (n) -> { this.setInboxAction(n.getIntegerValue()); });
        deserializerMap.put("inboxActionAssignedAt", (n) -> { this.setInboxActionAssignedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("inboxActionAt", (n) -> { this.setInboxActionAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("isArchived", (n) -> { this.setIsArchived(n.getBooleanValue()); });
        deserializerMap.put("isDemo", (n) -> { this.setIsDemo(n.getBooleanValue()); });
        deserializerMap.put("isUnread", (n) -> { this.setIsUnread(n.getBooleanValue()); });
        deserializerMap.put("lastAgentReplyAt", (n) -> { this.setLastAgentReplyAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastEventAt", (n) -> { this.setLastEventAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastEventIsInternalNote", (n) -> { this.setLastEventIsInternalNote(n.getBooleanValue()); });
        deserializerMap.put("lastInboundAt", (n) -> { this.setLastInboundAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastInboundEventId", (n) -> { this.setLastInboundEventId(n.getStringValue()); });
        deserializerMap.put("lastInboundSnippet", (n) -> { this.setLastInboundSnippet(n.getStringValue()); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getStringValue()); });
        deserializerMap.put("lastSnippet", (n) -> { this.setLastSnippet(n.getStringValue()); });
        deserializerMap.put("lastSnippetAt", (n) -> { this.setLastSnippetAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("leadCreatedAt", (n) -> { this.setLeadCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("leadEnabled", (n) -> { this.setLeadEnabled(n.getBooleanValue()); });
        deserializerMap.put("leadId", (n) -> { this.setLeadId(n.getStringValue()); });
        deserializerMap.put("leadPhoneNumber", (n) -> { this.setLeadPhoneNumber(n.getStringValue()); });
        deserializerMap.put("needsReply", (n) -> { this.setNeedsReply(n.getBooleanValue()); });
        deserializerMap.put("nextStep", (n) -> { this.setNextStep(n.getStringValue()); });
        deserializerMap.put("outboundPhoneNumberOverrideId", (n) -> { this.setOutboundPhoneNumberOverrideId(n.getStringValue()); });
        deserializerMap.put("phoneNumber", (n) -> { this.setPhoneNumber(n.getObjectValue(ConversationResponsePhoneNumber::createFromDiscriminatorValue)); });
        deserializerMap.put("priorityCallAction", (n) -> { this.setPriorityCallAction(n.getIntegerValue()); });
        deserializerMap.put("priorityCallAt", (n) -> { this.setPriorityCallAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("priorityLabel", (n) -> { this.setPriorityLabel(n.getStringValue()); });
        deserializerMap.put("priorityPreview", (n) -> { this.setPriorityPreview(n.getStringValue()); });
        deserializerMap.put("replyVersion", (n) -> { this.setReplyVersion(n.getLongValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(ConversationResponseStatus::forValue)); });
        deserializerMap.put("statusReason", (n) -> { this.setStatusReason(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the firstName property value. First name of the lead, user, or contact represented by this conversation response.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFirstName() {
        return this.firstName;
    }
    /**
     * Gets the id property value. Unique Leadping identifier for this conversation response.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the inboxAction property value. The reason a conversation appears in the priority inbox.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getInboxAction() {
        return this.inboxAction;
    }
    /**
     * Gets the inboxActionAssignedAt property value. Timestamp for inbox action assigned on the conversation.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getInboxActionAssignedAt() {
        return this.inboxActionAssignedAt;
    }
    /**
     * Gets the inboxActionAt property value. Customer reply time, due time, or request time explaining the action.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getInboxActionAt() {
        return this.inboxActionAt;
    }
    /**
     * Gets the isArchived property value. Indicates whether the Leadping conversation has been archived.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsArchived() {
        return this.isArchived;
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
     * Gets the isUnread property value. Indicates whether the current user has unread activity in the conversation.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsUnread() {
        return this.isUnread;
    }
    /**
     * Gets the lastAgentReplyAt property value. Timestamp for last agent reply on the conversation.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastAgentReplyAt() {
        return this.lastAgentReplyAt;
    }
    /**
     * Gets the lastEventAt property value. UTC timestamp when the most recent conversation event occurred.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastEventAt() {
        return this.lastEventAt;
    }
    /**
     * Gets the lastEventIsInternalNote property value. Indicates that the most recent conversation activity is an internal note.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLastEventIsInternalNote() {
        return this.lastEventIsInternalNote;
    }
    /**
     * Gets the lastInboundAt property value. UTC timestamp of the latest inbound customer activity.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastInboundAt() {
        return this.lastInboundAt;
    }
    /**
     * Gets the lastInboundEventId property value. Identifier of the latest inbound activity when the source supplies one.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastInboundEventId() {
        return this.lastInboundEventId;
    }
    /**
     * Gets the lastInboundSnippet property value. Preview of the latest inbound customer activity, preserved across outbound updates.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastInboundSnippet() {
        return this.lastInboundSnippet;
    }
    /**
     * Gets the lastName property value. Last name of the lead, user, or contact represented by this conversation response.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastName() {
        return this.lastName;
    }
    /**
     * Gets the lastSnippet property value. Most recent message preview shown for the conversation.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastSnippet() {
        return this.lastSnippet;
    }
    /**
     * Gets the lastSnippetAt property value. Timestamp of the conversation activity shown in LastSnippet.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastSnippetAt() {
        return this.lastSnippetAt;
    }
    /**
     * Gets the leadCreatedAt property value. When the associated lead was created.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLeadCreatedAt() {
        return this.leadCreatedAt;
    }
    /**
     * Gets the leadEnabled property value. Whether the associated lead is enabled for selection.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLeadEnabled() {
        return this.leadEnabled;
    }
    /**
     * Gets the leadId property value. Lead ID associated with this inbox conversation.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadId() {
        return this.leadId;
    }
    /**
     * Gets the leadPhoneNumber property value. Lead&apos;s phone number used for conversation matching and outreach.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadPhoneNumber() {
        return this.leadPhoneNumber;
    }
    /**
     * Gets the needsReply property value. Whether a customer reply is awaiting a manual response or acknowledgement.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNeedsReply() {
        return this.needsReply;
    }
    /**
     * Gets the nextStep property value. Recommended next step to move this conversation response forward.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNextStep() {
        return this.nextStep;
    }
    /**
     * Gets the outboundPhoneNumberOverrideId property value. Phone number ID manually chosen to override automatic outbound selection.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOutboundPhoneNumberOverrideId() {
        return this.outboundPhoneNumberOverrideId;
    }
    /**
     * Gets the phoneNumber property value. Extends an identifier-and-name resource reference with an optional string value used for display or selection metadata.
     * @return a {@link ConversationResponsePhoneNumber}
     */
    @jakarta.annotation.Nullable
    public ConversationResponsePhoneNumber getPhoneNumber() {
        return this.phoneNumber;
    }
    /**
     * Gets the priorityCallAction property value. The reason a conversation appears in the priority inbox.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPriorityCallAction() {
        return this.priorityCallAction;
    }
    /**
     * Gets the priorityCallAt property value. Timestamp for priority call on the conversation.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPriorityCallAt() {
        return this.priorityCallAt;
    }
    /**
     * Gets the priorityLabel property value. Priority label.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPriorityLabel() {
        return this.priorityLabel;
    }
    /**
     * Gets the priorityPreview property value. Priority preview.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPriorityPreview() {
        return this.priorityPreview;
    }
    /**
     * Gets the replyVersion property value. Monotonic inbound reply boundary used when marking a conversation handled.
     * @return a {@link Long}
     */
    @jakarta.annotation.Nullable
    public Long getReplyVersion() {
        return this.replyVersion;
    }
    /**
     * Gets the status property value. Defines the customer-facing operational status for an inbox conversation.
     * @return a {@link ConversationResponseStatus}
     */
    @jakarta.annotation.Nullable
    public ConversationResponseStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the statusReason property value. Human-readable reason explaining the current status of this conversation response.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStatusReason() {
        return this.statusReason;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("activeOutboundPhoneNumberId", this.getActiveOutboundPhoneNumberId());
        writer.writeOffsetDateTimeValue("archivedAt", this.getArchivedAt());
        writer.writeIntegerValue("archiveReason", this.getArchiveReason());
        writer.writeIntegerValue("assignedInboxAction", this.getAssignedInboxAction());
        writer.writeStringValue("assignedToUserId", this.getAssignedToUserId());
        writer.writeCollectionOfPrimitiveValues("automationNames", this.getAutomationNames());
        writer.writeStringValue("avatarUrl", this.getAvatarUrl());
        writer.writeOffsetDateTimeValue("callRetryAt", this.getCallRetryAt());
        writer.writeBooleanValue("canCallNow", this.getCanCallNow());
        writer.writeBooleanValue("canTextNow", this.getCanTextNow());
        writer.writeStringValue("complianceStatus", this.getComplianceStatus());
        writer.writeObjectValue("currentLeadStatus", this.getCurrentLeadStatus());
        writer.writeOffsetDateTimeValue("eligibilityChangesAt", this.getEligibilityChangesAt());
        writer.writeCollectionOfPrimitiveValues("eligibleCallActions", this.getEligibleCallActions());
        writer.writeStringValue("email", this.getEmail());
        writer.writeLongValue("eventVersion", this.getEventVersion());
        writer.writeStringValue("firstName", this.getFirstName());
        writer.writeStringValue("id", this.getId());
        writer.writeIntegerValue("inboxAction", this.getInboxAction());
        writer.writeOffsetDateTimeValue("inboxActionAssignedAt", this.getInboxActionAssignedAt());
        writer.writeOffsetDateTimeValue("inboxActionAt", this.getInboxActionAt());
        writer.writeBooleanValue("isArchived", this.getIsArchived());
        writer.writeBooleanValue("isDemo", this.getIsDemo());
        writer.writeBooleanValue("isUnread", this.getIsUnread());
        writer.writeOffsetDateTimeValue("lastAgentReplyAt", this.getLastAgentReplyAt());
        writer.writeOffsetDateTimeValue("lastEventAt", this.getLastEventAt());
        writer.writeBooleanValue("lastEventIsInternalNote", this.getLastEventIsInternalNote());
        writer.writeOffsetDateTimeValue("lastInboundAt", this.getLastInboundAt());
        writer.writeStringValue("lastInboundEventId", this.getLastInboundEventId());
        writer.writeStringValue("lastInboundSnippet", this.getLastInboundSnippet());
        writer.writeStringValue("lastName", this.getLastName());
        writer.writeStringValue("lastSnippet", this.getLastSnippet());
        writer.writeOffsetDateTimeValue("lastSnippetAt", this.getLastSnippetAt());
        writer.writeOffsetDateTimeValue("leadCreatedAt", this.getLeadCreatedAt());
        writer.writeBooleanValue("leadEnabled", this.getLeadEnabled());
        writer.writeStringValue("leadId", this.getLeadId());
        writer.writeStringValue("leadPhoneNumber", this.getLeadPhoneNumber());
        writer.writeBooleanValue("needsReply", this.getNeedsReply());
        writer.writeStringValue("nextStep", this.getNextStep());
        writer.writeStringValue("outboundPhoneNumberOverrideId", this.getOutboundPhoneNumberOverrideId());
        writer.writeObjectValue("phoneNumber", this.getPhoneNumber());
        writer.writeIntegerValue("priorityCallAction", this.getPriorityCallAction());
        writer.writeOffsetDateTimeValue("priorityCallAt", this.getPriorityCallAt());
        writer.writeStringValue("priorityLabel", this.getPriorityLabel());
        writer.writeStringValue("priorityPreview", this.getPriorityPreview());
        writer.writeLongValue("replyVersion", this.getReplyVersion());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("statusReason", this.getStatusReason());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the activeOutboundPhoneNumberId property value. Phone number ID currently active for outbound delivery.
     * @param value Value to set for the activeOutboundPhoneNumberId property.
     */
    public void setActiveOutboundPhoneNumberId(@jakarta.annotation.Nullable final String value) {
        this.activeOutboundPhoneNumberId = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the archivedAt property value. UTC timestamp when this record was archived.
     * @param value Value to set for the archivedAt property.
     */
    public void setArchivedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.archivedAt = value;
    }
    /**
     * Sets the archiveReason property value. Defines why a lead was removed from the active working pipeline.
     * @param value Value to set for the archiveReason property.
     */
    public void setArchiveReason(@jakarta.annotation.Nullable final Integer value) {
        this.archiveReason = value;
    }
    /**
     * Sets the assignedInboxAction property value. The reason a conversation appears in the priority inbox.
     * @param value Value to set for the assignedInboxAction property.
     */
    public void setAssignedInboxAction(@jakarta.annotation.Nullable final Integer value) {
        this.assignedInboxAction = value;
    }
    /**
     * Sets the assignedToUserId property value. The lead assignee used for inbox audience selection.
     * @param value Value to set for the assignedToUserId property.
     */
    public void setAssignedToUserId(@jakarta.annotation.Nullable final String value) {
        this.assignedToUserId = value;
    }
    /**
     * Sets the automationNames property value. Names of the distinct automations in which this lead is currently enrolled.
     * @param value Value to set for the automationNames property.
     */
    public void setAutomationNames(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.automationNames = value;
    }
    /**
     * Sets the avatarUrl property value. Optional profile image URL explicitly associated with the lead.
     * @param value Value to set for the avatarUrl property.
     */
    public void setAvatarUrl(@jakarta.annotation.Nullable final String value) {
        this.avatarUrl = value;
    }
    /**
     * Sets the callRetryAt property value. Rep-selected time for the next call attempt.
     * @param value Value to set for the callRetryAt property.
     */
    public void setCallRetryAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.callRetryAt = value;
    }
    /**
     * Sets the canCallNow property value. Current manual voice eligibility, including contact hours. Populated on individual conversation reads. Sender readiness and billing are checked when calling; null means eligibility has not been evaluated.
     * @param value Value to set for the canCallNow property.
     */
    public void setCanCallNow(@jakarta.annotation.Nullable final Boolean value) {
        this.canCallNow = value;
    }
    /**
     * Sets the canTextNow property value. Current manual SMS eligibility, including contact hours. Populated on individual conversation reads. Sender readiness and billing are checked when sending; null means eligibility has not been evaluated.
     * @param value Value to set for the canTextNow property.
     */
    public void setCanTextNow(@jakarta.annotation.Nullable final Boolean value) {
        this.canTextNow = value;
    }
    /**
     * Sets the complianceStatus property value. Consent verification status of the associated lead; not a live call-readiness guarantee.
     * @param value Value to set for the complianceStatus property.
     */
    public void setComplianceStatus(@jakarta.annotation.Nullable final String value) {
        this.complianceStatus = value;
    }
    /**
     * Sets the currentLeadStatus property value. Summary schema for Leadping API current lead status change summary data used in dashboards and reports.
     * @param value Value to set for the currentLeadStatus property.
     */
    public void setCurrentLeadStatus(@jakarta.annotation.Nullable final ConversationResponseCurrentLeadStatus value) {
        this.currentLeadStatus = value;
    }
    /**
     * Sets the eligibilityChangesAt property value. Next scheduled change requiring fresh server eligibility for this live row.
     * @param value Value to set for the eligibilityChangesAt property.
     */
    public void setEligibilityChangesAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.eligibilityChangesAt = value;
    }
    /**
     * Sets the eligibleCallActions property value. Call filters satisfied by this live row regardless of its winning priority action.
     * @param value Value to set for the eligibleCallActions property.
     */
    public void setEligibleCallActions(@jakarta.annotation.Nullable final java.util.List<Integer> value) {
        this.eligibleCallActions = value;
    }
    /**
     * Sets the email property value. Email address used to resolve the lead&apos;s avatar when available.
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
        this.email = value;
    }
    /**
     * Sets the eventVersion property value. Monotonic event boundary. Mark-read requests must send the version the reader observed.
     * @param value Value to set for the eventVersion property.
     */
    public void setEventVersion(@jakarta.annotation.Nullable final Long value) {
        this.eventVersion = value;
    }
    /**
     * Sets the firstName property value. First name of the lead, user, or contact represented by this conversation response.
     * @param value Value to set for the firstName property.
     */
    public void setFirstName(@jakarta.annotation.Nullable final String value) {
        this.firstName = value;
    }
    /**
     * Sets the id property value. Unique Leadping identifier for this conversation response.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the inboxAction property value. The reason a conversation appears in the priority inbox.
     * @param value Value to set for the inboxAction property.
     */
    public void setInboxAction(@jakarta.annotation.Nullable final Integer value) {
        this.inboxAction = value;
    }
    /**
     * Sets the inboxActionAssignedAt property value. Timestamp for inbox action assigned on the conversation.
     * @param value Value to set for the inboxActionAssignedAt property.
     */
    public void setInboxActionAssignedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.inboxActionAssignedAt = value;
    }
    /**
     * Sets the inboxActionAt property value. Customer reply time, due time, or request time explaining the action.
     * @param value Value to set for the inboxActionAt property.
     */
    public void setInboxActionAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.inboxActionAt = value;
    }
    /**
     * Sets the isArchived property value. Indicates whether the Leadping conversation has been archived.
     * @param value Value to set for the isArchived property.
     */
    public void setIsArchived(@jakarta.annotation.Nullable final Boolean value) {
        this.isArchived = value;
    }
    /**
     * Sets the isDemo property value. Whether this record belongs to demo data.
     * @param value Value to set for the isDemo property.
     */
    public void setIsDemo(@jakarta.annotation.Nullable final Boolean value) {
        this.isDemo = value;
    }
    /**
     * Sets the isUnread property value. Indicates whether the current user has unread activity in the conversation.
     * @param value Value to set for the isUnread property.
     */
    public void setIsUnread(@jakarta.annotation.Nullable final Boolean value) {
        this.isUnread = value;
    }
    /**
     * Sets the lastAgentReplyAt property value. Timestamp for last agent reply on the conversation.
     * @param value Value to set for the lastAgentReplyAt property.
     */
    public void setLastAgentReplyAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastAgentReplyAt = value;
    }
    /**
     * Sets the lastEventAt property value. UTC timestamp when the most recent conversation event occurred.
     * @param value Value to set for the lastEventAt property.
     */
    public void setLastEventAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastEventAt = value;
    }
    /**
     * Sets the lastEventIsInternalNote property value. Indicates that the most recent conversation activity is an internal note.
     * @param value Value to set for the lastEventIsInternalNote property.
     */
    public void setLastEventIsInternalNote(@jakarta.annotation.Nullable final Boolean value) {
        this.lastEventIsInternalNote = value;
    }
    /**
     * Sets the lastInboundAt property value. UTC timestamp of the latest inbound customer activity.
     * @param value Value to set for the lastInboundAt property.
     */
    public void setLastInboundAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastInboundAt = value;
    }
    /**
     * Sets the lastInboundEventId property value. Identifier of the latest inbound activity when the source supplies one.
     * @param value Value to set for the lastInboundEventId property.
     */
    public void setLastInboundEventId(@jakarta.annotation.Nullable final String value) {
        this.lastInboundEventId = value;
    }
    /**
     * Sets the lastInboundSnippet property value. Preview of the latest inbound customer activity, preserved across outbound updates.
     * @param value Value to set for the lastInboundSnippet property.
     */
    public void setLastInboundSnippet(@jakarta.annotation.Nullable final String value) {
        this.lastInboundSnippet = value;
    }
    /**
     * Sets the lastName property value. Last name of the lead, user, or contact represented by this conversation response.
     * @param value Value to set for the lastName property.
     */
    public void setLastName(@jakarta.annotation.Nullable final String value) {
        this.lastName = value;
    }
    /**
     * Sets the lastSnippet property value. Most recent message preview shown for the conversation.
     * @param value Value to set for the lastSnippet property.
     */
    public void setLastSnippet(@jakarta.annotation.Nullable final String value) {
        this.lastSnippet = value;
    }
    /**
     * Sets the lastSnippetAt property value. Timestamp of the conversation activity shown in LastSnippet.
     * @param value Value to set for the lastSnippetAt property.
     */
    public void setLastSnippetAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastSnippetAt = value;
    }
    /**
     * Sets the leadCreatedAt property value. When the associated lead was created.
     * @param value Value to set for the leadCreatedAt property.
     */
    public void setLeadCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.leadCreatedAt = value;
    }
    /**
     * Sets the leadEnabled property value. Whether the associated lead is enabled for selection.
     * @param value Value to set for the leadEnabled property.
     */
    public void setLeadEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.leadEnabled = value;
    }
    /**
     * Sets the leadId property value. Lead ID associated with this inbox conversation.
     * @param value Value to set for the leadId property.
     */
    public void setLeadId(@jakarta.annotation.Nullable final String value) {
        this.leadId = value;
    }
    /**
     * Sets the leadPhoneNumber property value. Lead&apos;s phone number used for conversation matching and outreach.
     * @param value Value to set for the leadPhoneNumber property.
     */
    public void setLeadPhoneNumber(@jakarta.annotation.Nullable final String value) {
        this.leadPhoneNumber = value;
    }
    /**
     * Sets the needsReply property value. Whether a customer reply is awaiting a manual response or acknowledgement.
     * @param value Value to set for the needsReply property.
     */
    public void setNeedsReply(@jakarta.annotation.Nullable final Boolean value) {
        this.needsReply = value;
    }
    /**
     * Sets the nextStep property value. Recommended next step to move this conversation response forward.
     * @param value Value to set for the nextStep property.
     */
    public void setNextStep(@jakarta.annotation.Nullable final String value) {
        this.nextStep = value;
    }
    /**
     * Sets the outboundPhoneNumberOverrideId property value. Phone number ID manually chosen to override automatic outbound selection.
     * @param value Value to set for the outboundPhoneNumberOverrideId property.
     */
    public void setOutboundPhoneNumberOverrideId(@jakarta.annotation.Nullable final String value) {
        this.outboundPhoneNumberOverrideId = value;
    }
    /**
     * Sets the phoneNumber property value. Extends an identifier-and-name resource reference with an optional string value used for display or selection metadata.
     * @param value Value to set for the phoneNumber property.
     */
    public void setPhoneNumber(@jakarta.annotation.Nullable final ConversationResponsePhoneNumber value) {
        this.phoneNumber = value;
    }
    /**
     * Sets the priorityCallAction property value. The reason a conversation appears in the priority inbox.
     * @param value Value to set for the priorityCallAction property.
     */
    public void setPriorityCallAction(@jakarta.annotation.Nullable final Integer value) {
        this.priorityCallAction = value;
    }
    /**
     * Sets the priorityCallAt property value. Timestamp for priority call on the conversation.
     * @param value Value to set for the priorityCallAt property.
     */
    public void setPriorityCallAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.priorityCallAt = value;
    }
    /**
     * Sets the priorityLabel property value. Priority label.
     * @param value Value to set for the priorityLabel property.
     */
    public void setPriorityLabel(@jakarta.annotation.Nullable final String value) {
        this.priorityLabel = value;
    }
    /**
     * Sets the priorityPreview property value. Priority preview.
     * @param value Value to set for the priorityPreview property.
     */
    public void setPriorityPreview(@jakarta.annotation.Nullable final String value) {
        this.priorityPreview = value;
    }
    /**
     * Sets the replyVersion property value. Monotonic inbound reply boundary used when marking a conversation handled.
     * @param value Value to set for the replyVersion property.
     */
    public void setReplyVersion(@jakarta.annotation.Nullable final Long value) {
        this.replyVersion = value;
    }
    /**
     * Sets the status property value. Defines the customer-facing operational status for an inbox conversation.
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final ConversationResponseStatus value) {
        this.status = value;
    }
    /**
     * Sets the statusReason property value. Human-readable reason explaining the current status of this conversation response.
     * @param value Value to set for the statusReason property.
     */
    public void setStatusReason(@jakarta.annotation.Nullable final String value) {
        this.statusReason = value;
    }
}
