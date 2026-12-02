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
 * Describes automation configuration data returned by Leadping.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationResponse implements AdditionalDataHolder, Parsable {
    /**
     * Automation actions configured or returned for this workflow.
     */
    private java.util.List<AutomationAction> actions;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Grouped automation conditions used to decide whether this workflow should run.
     */
    private java.util.List<AutomationConditionGroup> conditionGroups;
    /**
     * Directed connections between nodes in this automation graph.
     */
    private java.util.List<AutomationConnection> connections;
    /**
     * UTC timestamp when the resource was created.
     */
    private OffsetDateTime createdAt;
    /**
     * User ID of the person who created this automation configuration response.
     */
    private String createdByUserId;
    /**
     * Human-readable description that explains this automation configuration response to API users.
     */
    private String description;
    /**
     * Indicates whether this automation configuration response is active and available in the Leadping API.
     */
    private Boolean enabled;
    /**
     * Stable unique identifier of the resource.
     */
    private String id;
    /**
     * Whether this record belongs to demo data.
     */
    private Boolean isDemo;
    /**
     * Indicates whether Leadping manages this automation configuration response automatically instead of a user.
     */
    private Boolean isSystemManaged;
    /**
     * UTC timestamp when this automation last ran.
     */
    private OffsetDateTime lastRunAt;
    /**
     * Status from the most recent automation run.
     */
    private String lastRunStatus;
    /**
     * Management level that controls whether Leadping or the organization owns this automation setting.
     */
    private String managementLevel;
    /**
     * UTC timestamp when the resource was last modified, or null when it has not been updated.
     */
    private OffsetDateTime modifiedAt;
    /**
     * Human-readable display name of the resource.
     */
    private String name;
    /**
     * Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     */
    private AutomationResponseOrganization organization;
    /**
     * Organization ID that owns this automation.
     */
    private String organizationId;
    /**
     * When the current automation version was saved and its schedule started.
     */
    private OffsetDateTime scheduleStartedAt;
    /**
     * Scope that limits where this automation configuration response applies in Leadping.
     */
    private String scope;
    /**
     * Ends an enrolled leads run when an inbound SMS or MMS arrives.
     */
    private Boolean stopOnReply;
    /**
     * Time zone used by workflow time and day conditions in preview and runtime. Defaults to UTC.
     */
    private String timeZoneId;
    /**
     * Automation triggers that can start this workflow.
     */
    private java.util.List<AutomationTrigger> triggers;
    /**
     * Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     */
    private AutomationResponseUser user;
    /**
     * Version number for this automation configuration response schema or saved configuration.
     */
    private Integer version;
    /**
     * Visibility level that controls who can see this automation configuration response.
     */
    private String visibility;
    /**
     * Instantiates a new {@link AutomationResponse} and sets the default values.
     */
    public AutomationResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomationResponse}
     */
    @jakarta.annotation.Nonnull
    public static AutomationResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomationResponse();
    }
    /**
     * Gets the actions property value. Automation actions configured or returned for this workflow.
     * @return a {@link java.util.List<AutomationAction>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationAction> getActions() {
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
     * Gets the conditionGroups property value. Grouped automation conditions used to decide whether this workflow should run.
     * @return a {@link java.util.List<AutomationConditionGroup>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationConditionGroup> getConditionGroups() {
        return this.conditionGroups;
    }
    /**
     * Gets the connections property value. Directed connections between nodes in this automation graph.
     * @return a {@link java.util.List<AutomationConnection>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationConnection> getConnections() {
        return this.connections;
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
     * Gets the createdByUserId property value. User ID of the person who created this automation configuration response.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedByUserId() {
        return this.createdByUserId;
    }
    /**
     * Gets the description property value. Human-readable description that explains this automation configuration response to API users.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the enabled property value. Indicates whether this automation configuration response is active and available in the Leadping API.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(25);
        deserializerMap.put("actions", (n) -> { this.setActions(n.getCollectionOfObjectValues(AutomationAction::createFromDiscriminatorValue)); });
        deserializerMap.put("conditionGroups", (n) -> { this.setConditionGroups(n.getCollectionOfObjectValues(AutomationConditionGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("connections", (n) -> { this.setConnections(n.getCollectionOfObjectValues(AutomationConnection::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdByUserId", (n) -> { this.setCreatedByUserId(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isDemo", (n) -> { this.setIsDemo(n.getBooleanValue()); });
        deserializerMap.put("isSystemManaged", (n) -> { this.setIsSystemManaged(n.getBooleanValue()); });
        deserializerMap.put("lastRunAt", (n) -> { this.setLastRunAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastRunStatus", (n) -> { this.setLastRunStatus(n.getStringValue()); });
        deserializerMap.put("managementLevel", (n) -> { this.setManagementLevel(n.getStringValue()); });
        deserializerMap.put("modifiedAt", (n) -> { this.setModifiedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("organization", (n) -> { this.setOrganization(n.getObjectValue(AutomationResponseOrganization::createFromDiscriminatorValue)); });
        deserializerMap.put("organizationId", (n) -> { this.setOrganizationId(n.getStringValue()); });
        deserializerMap.put("scheduleStartedAt", (n) -> { this.setScheduleStartedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("scope", (n) -> { this.setScope(n.getStringValue()); });
        deserializerMap.put("stopOnReply", (n) -> { this.setStopOnReply(n.getBooleanValue()); });
        deserializerMap.put("timeZoneId", (n) -> { this.setTimeZoneId(n.getStringValue()); });
        deserializerMap.put("triggers", (n) -> { this.setTriggers(n.getCollectionOfObjectValues(AutomationTrigger::createFromDiscriminatorValue)); });
        deserializerMap.put("user", (n) -> { this.setUser(n.getObjectValue(AutomationResponseUser::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getIntegerValue()); });
        deserializerMap.put("visibility", (n) -> { this.setVisibility(n.getStringValue()); });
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
     * Gets the isSystemManaged property value. Indicates whether Leadping manages this automation configuration response automatically instead of a user.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsSystemManaged() {
        return this.isSystemManaged;
    }
    /**
     * Gets the lastRunAt property value. UTC timestamp when this automation last ran.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastRunAt() {
        return this.lastRunAt;
    }
    /**
     * Gets the lastRunStatus property value. Status from the most recent automation run.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastRunStatus() {
        return this.lastRunStatus;
    }
    /**
     * Gets the managementLevel property value. Management level that controls whether Leadping or the organization owns this automation setting.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getManagementLevel() {
        return this.managementLevel;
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
     * Gets the organization property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @return a {@link AutomationResponseOrganization}
     */
    @jakarta.annotation.Nullable
    public AutomationResponseOrganization getOrganization() {
        return this.organization;
    }
    /**
     * Gets the organizationId property value. Organization ID that owns this automation.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationId() {
        return this.organizationId;
    }
    /**
     * Gets the scheduleStartedAt property value. When the current automation version was saved and its schedule started.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getScheduleStartedAt() {
        return this.scheduleStartedAt;
    }
    /**
     * Gets the scope property value. Scope that limits where this automation configuration response applies in Leadping.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getScope() {
        return this.scope;
    }
    /**
     * Gets the stopOnReply property value. Ends an enrolled leads run when an inbound SMS or MMS arrives.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getStopOnReply() {
        return this.stopOnReply;
    }
    /**
     * Gets the timeZoneId property value. Time zone used by workflow time and day conditions in preview and runtime. Defaults to UTC.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimeZoneId() {
        return this.timeZoneId;
    }
    /**
     * Gets the triggers property value. Automation triggers that can start this workflow.
     * @return a {@link java.util.List<AutomationTrigger>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationTrigger> getTriggers() {
        return this.triggers;
    }
    /**
     * Gets the user property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @return a {@link AutomationResponseUser}
     */
    @jakarta.annotation.Nullable
    public AutomationResponseUser getUser() {
        return this.user;
    }
    /**
     * Gets the version property value. Version number for this automation configuration response schema or saved configuration.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getVersion() {
        return this.version;
    }
    /**
     * Gets the visibility property value. Visibility level that controls who can see this automation configuration response.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVisibility() {
        return this.visibility;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("actions", this.getActions());
        writer.writeCollectionOfObjectValues("conditionGroups", this.getConditionGroups());
        writer.writeCollectionOfObjectValues("connections", this.getConnections());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("createdByUserId", this.getCreatedByUserId());
        writer.writeStringValue("description", this.getDescription());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isDemo", this.getIsDemo());
        writer.writeBooleanValue("isSystemManaged", this.getIsSystemManaged());
        writer.writeOffsetDateTimeValue("lastRunAt", this.getLastRunAt());
        writer.writeStringValue("lastRunStatus", this.getLastRunStatus());
        writer.writeStringValue("managementLevel", this.getManagementLevel());
        writer.writeOffsetDateTimeValue("modifiedAt", this.getModifiedAt());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("organization", this.getOrganization());
        writer.writeStringValue("organizationId", this.getOrganizationId());
        writer.writeOffsetDateTimeValue("scheduleStartedAt", this.getScheduleStartedAt());
        writer.writeStringValue("scope", this.getScope());
        writer.writeBooleanValue("stopOnReply", this.getStopOnReply());
        writer.writeStringValue("timeZoneId", this.getTimeZoneId());
        writer.writeCollectionOfObjectValues("triggers", this.getTriggers());
        writer.writeObjectValue("user", this.getUser());
        writer.writeIntegerValue("version", this.getVersion());
        writer.writeStringValue("visibility", this.getVisibility());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the actions property value. Automation actions configured or returned for this workflow.
     * @param value Value to set for the actions property.
     */
    public void setActions(@jakarta.annotation.Nullable final java.util.List<AutomationAction> value) {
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
     * Sets the conditionGroups property value. Grouped automation conditions used to decide whether this workflow should run.
     * @param value Value to set for the conditionGroups property.
     */
    public void setConditionGroups(@jakarta.annotation.Nullable final java.util.List<AutomationConditionGroup> value) {
        this.conditionGroups = value;
    }
    /**
     * Sets the connections property value. Directed connections between nodes in this automation graph.
     * @param value Value to set for the connections property.
     */
    public void setConnections(@jakarta.annotation.Nullable final java.util.List<AutomationConnection> value) {
        this.connections = value;
    }
    /**
     * Sets the createdAt property value. UTC timestamp when the resource was created.
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdByUserId property value. User ID of the person who created this automation configuration response.
     * @param value Value to set for the createdByUserId property.
     */
    public void setCreatedByUserId(@jakarta.annotation.Nullable final String value) {
        this.createdByUserId = value;
    }
    /**
     * Sets the description property value. Human-readable description that explains this automation configuration response to API users.
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the enabled property value. Indicates whether this automation configuration response is active and available in the Leadping API.
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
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
     * Sets the isSystemManaged property value. Indicates whether Leadping manages this automation configuration response automatically instead of a user.
     * @param value Value to set for the isSystemManaged property.
     */
    public void setIsSystemManaged(@jakarta.annotation.Nullable final Boolean value) {
        this.isSystemManaged = value;
    }
    /**
     * Sets the lastRunAt property value. UTC timestamp when this automation last ran.
     * @param value Value to set for the lastRunAt property.
     */
    public void setLastRunAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastRunAt = value;
    }
    /**
     * Sets the lastRunStatus property value. Status from the most recent automation run.
     * @param value Value to set for the lastRunStatus property.
     */
    public void setLastRunStatus(@jakarta.annotation.Nullable final String value) {
        this.lastRunStatus = value;
    }
    /**
     * Sets the managementLevel property value. Management level that controls whether Leadping or the organization owns this automation setting.
     * @param value Value to set for the managementLevel property.
     */
    public void setManagementLevel(@jakarta.annotation.Nullable final String value) {
        this.managementLevel = value;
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
     * Sets the organization property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @param value Value to set for the organization property.
     */
    public void setOrganization(@jakarta.annotation.Nullable final AutomationResponseOrganization value) {
        this.organization = value;
    }
    /**
     * Sets the organizationId property value. Organization ID that owns this automation.
     * @param value Value to set for the organizationId property.
     */
    public void setOrganizationId(@jakarta.annotation.Nullable final String value) {
        this.organizationId = value;
    }
    /**
     * Sets the scheduleStartedAt property value. When the current automation version was saved and its schedule started.
     * @param value Value to set for the scheduleStartedAt property.
     */
    public void setScheduleStartedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.scheduleStartedAt = value;
    }
    /**
     * Sets the scope property value. Scope that limits where this automation configuration response applies in Leadping.
     * @param value Value to set for the scope property.
     */
    public void setScope(@jakarta.annotation.Nullable final String value) {
        this.scope = value;
    }
    /**
     * Sets the stopOnReply property value. Ends an enrolled leads run when an inbound SMS or MMS arrives.
     * @param value Value to set for the stopOnReply property.
     */
    public void setStopOnReply(@jakarta.annotation.Nullable final Boolean value) {
        this.stopOnReply = value;
    }
    /**
     * Sets the timeZoneId property value. Time zone used by workflow time and day conditions in preview and runtime. Defaults to UTC.
     * @param value Value to set for the timeZoneId property.
     */
    public void setTimeZoneId(@jakarta.annotation.Nullable final String value) {
        this.timeZoneId = value;
    }
    /**
     * Sets the triggers property value. Automation triggers that can start this workflow.
     * @param value Value to set for the triggers property.
     */
    public void setTriggers(@jakarta.annotation.Nullable final java.util.List<AutomationTrigger> value) {
        this.triggers = value;
    }
    /**
     * Sets the user property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @param value Value to set for the user property.
     */
    public void setUser(@jakarta.annotation.Nullable final AutomationResponseUser value) {
        this.user = value;
    }
    /**
     * Sets the version property value. Version number for this automation configuration response schema or saved configuration.
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final Integer value) {
        this.version = value;
    }
    /**
     * Sets the visibility property value. Visibility level that controls who can see this automation configuration response.
     * @param value Value to set for the visibility property.
     */
    public void setVisibility(@jakarta.annotation.Nullable final String value) {
        this.visibility = value;
    }
}
