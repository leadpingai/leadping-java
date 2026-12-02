package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Defines the fields clients can send when working with automation configuration.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationRequest implements AdditionalDataHolder, Parsable {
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
     * Human-readable description that explains this automation configuration request to API users.
     */
    private String description;
    /**
     * Set to true to enable a valid workflow or false to save it disabled. When omitted on update, an active workflow stays enabled only if the edited definition is runnable.
     */
    private Boolean enabled;
    /**
     * Stable unique identifier of an existing resource to update; omit it when the API assigns an identifier during creation.
     */
    private String id;
    /**
     * Human-readable display name for the resource, subject to the API&apos;s maximum name length.
     */
    private String name;
    /**
     * Scope that limits where this automation configuration request applies in Leadping.
     */
    private String scope;
    /**
     * Ends an enrolled leads run when an inbound SMS or MMS arrives.
     */
    private Boolean stopOnReply;
    /**
     * Time zone used by workflow time and day conditions in preview and runtime. New workflows default to the organization&apos;s time zone.
     */
    private String timeZoneId;
    /**
     * Automation triggers that can start this workflow.
     */
    private java.util.List<AutomationTrigger> triggers;
    /**
     * Version number for this automation configuration request schema or saved configuration.
     */
    private Integer version;
    /**
     * Visibility level that controls who can see this automation configuration request.
     */
    private String visibility;
    /**
     * Instantiates a new {@link AutomationRequest} and sets the default values.
     */
    public AutomationRequest() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomationRequest}
     */
    @jakarta.annotation.Nonnull
    public static AutomationRequest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomationRequest();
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
     * Gets the description property value. Human-readable description that explains this automation configuration request to API users.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the enabled property value. Set to true to enable a valid workflow or false to save it disabled. When omitted on update, an active workflow stays enabled only if the edited definition is runnable.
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("actions", (n) -> { this.setActions(n.getCollectionOfObjectValues(AutomationAction::createFromDiscriminatorValue)); });
        deserializerMap.put("conditionGroups", (n) -> { this.setConditionGroups(n.getCollectionOfObjectValues(AutomationConditionGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("connections", (n) -> { this.setConnections(n.getCollectionOfObjectValues(AutomationConnection::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("scope", (n) -> { this.setScope(n.getStringValue()); });
        deserializerMap.put("stopOnReply", (n) -> { this.setStopOnReply(n.getBooleanValue()); });
        deserializerMap.put("timeZoneId", (n) -> { this.setTimeZoneId(n.getStringValue()); });
        deserializerMap.put("triggers", (n) -> { this.setTriggers(n.getCollectionOfObjectValues(AutomationTrigger::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getIntegerValue()); });
        deserializerMap.put("visibility", (n) -> { this.setVisibility(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. Stable unique identifier of an existing resource to update; omit it when the API assigns an identifier during creation.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the name property value. Human-readable display name for the resource, subject to the API&apos;s maximum name length.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the scope property value. Scope that limits where this automation configuration request applies in Leadping.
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
     * Gets the timeZoneId property value. Time zone used by workflow time and day conditions in preview and runtime. New workflows default to the organization&apos;s time zone.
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
     * Gets the version property value. Version number for this automation configuration request schema or saved configuration.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getVersion() {
        return this.version;
    }
    /**
     * Gets the visibility property value. Visibility level that controls who can see this automation configuration request.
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
        writer.writeStringValue("description", this.getDescription());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("scope", this.getScope());
        writer.writeBooleanValue("stopOnReply", this.getStopOnReply());
        writer.writeStringValue("timeZoneId", this.getTimeZoneId());
        writer.writeCollectionOfObjectValues("triggers", this.getTriggers());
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
     * Sets the description property value. Human-readable description that explains this automation configuration request to API users.
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the enabled property value. Set to true to enable a valid workflow or false to save it disabled. When omitted on update, an active workflow stays enabled only if the edited definition is runnable.
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the id property value. Stable unique identifier of an existing resource to update; omit it when the API assigns an identifier during creation.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the name property value. Human-readable display name for the resource, subject to the API&apos;s maximum name length.
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the scope property value. Scope that limits where this automation configuration request applies in Leadping.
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
     * Sets the timeZoneId property value. Time zone used by workflow time and day conditions in preview and runtime. New workflows default to the organization&apos;s time zone.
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
     * Sets the version property value. Version number for this automation configuration request schema or saved configuration.
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final Integer value) {
        this.version = value;
    }
    /**
     * Sets the visibility property value. Visibility level that controls who can see this automation configuration request.
     * @param value Value to set for the visibility property.
     */
    public void setVisibility(@jakarta.annotation.Nullable final String value) {
        this.visibility = value;
    }
}
