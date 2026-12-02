package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Defines the fields clients can send when working with automation preview.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationPreviewRequest implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Public Leadping API schema for automation request snapshot data.
     */
    private AutomationRequestSnapshot automation;
    /**
     * The decisionActionId property
     */
    private String decisionActionId;
    /**
     * The exampleReply property
     */
    private String exampleReply;
    /**
     * The previousMessage property
     */
    private String previousMessage;
    /**
     * Automation trigger type that starts the workflow.
     */
    private String triggerType;
    /**
     * Instantiates a new {@link AutomationPreviewRequest} and sets the default values.
     */
    public AutomationPreviewRequest() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomationPreviewRequest}
     */
    @jakarta.annotation.Nonnull
    public static AutomationPreviewRequest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomationPreviewRequest();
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
     * Gets the automation property value. Public Leadping API schema for automation request snapshot data.
     * @return a {@link AutomationRequestSnapshot}
     */
    @jakarta.annotation.Nullable
    public AutomationRequestSnapshot getAutomation() {
        return this.automation;
    }
    /**
     * Gets the decisionActionId property value. The decisionActionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDecisionActionId() {
        return this.decisionActionId;
    }
    /**
     * Gets the exampleReply property value. The exampleReply property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExampleReply() {
        return this.exampleReply;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("automation", (n) -> { this.setAutomation(n.getObjectValue(AutomationRequestSnapshot::createFromDiscriminatorValue)); });
        deserializerMap.put("decisionActionId", (n) -> { this.setDecisionActionId(n.getStringValue()); });
        deserializerMap.put("exampleReply", (n) -> { this.setExampleReply(n.getStringValue()); });
        deserializerMap.put("previousMessage", (n) -> { this.setPreviousMessage(n.getStringValue()); });
        deserializerMap.put("triggerType", (n) -> { this.setTriggerType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the previousMessage property value. The previousMessage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPreviousMessage() {
        return this.previousMessage;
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
        writer.writeObjectValue("automation", this.getAutomation());
        writer.writeStringValue("decisionActionId", this.getDecisionActionId());
        writer.writeStringValue("exampleReply", this.getExampleReply());
        writer.writeStringValue("previousMessage", this.getPreviousMessage());
        writer.writeStringValue("triggerType", this.getTriggerType());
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
     * Sets the automation property value. Public Leadping API schema for automation request snapshot data.
     * @param value Value to set for the automation property.
     */
    public void setAutomation(@jakarta.annotation.Nullable final AutomationRequestSnapshot value) {
        this.automation = value;
    }
    /**
     * Sets the decisionActionId property value. The decisionActionId property
     * @param value Value to set for the decisionActionId property.
     */
    public void setDecisionActionId(@jakarta.annotation.Nullable final String value) {
        this.decisionActionId = value;
    }
    /**
     * Sets the exampleReply property value. The exampleReply property
     * @param value Value to set for the exampleReply property.
     */
    public void setExampleReply(@jakarta.annotation.Nullable final String value) {
        this.exampleReply = value;
    }
    /**
     * Sets the previousMessage property value. The previousMessage property
     * @param value Value to set for the previousMessage property.
     */
    public void setPreviousMessage(@jakarta.annotation.Nullable final String value) {
        this.previousMessage = value;
    }
    /**
     * Sets the triggerType property value. Automation trigger type that starts the workflow.
     * @param value Value to set for the triggerType property.
     */
    public void setTriggerType(@jakarta.annotation.Nullable final String value) {
        this.triggerType = value;
    }
}
