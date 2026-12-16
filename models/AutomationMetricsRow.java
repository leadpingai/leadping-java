package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Distinct leads reached by one automation in each period.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationMetricsRow implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The automationId property
     */
    private String automationId;
    /**
     * Name for the lead metrics row.
     */
    private String name;
    /**
     * Current outcomes for non-deleted, non-demo leads created in the selected period.
     */
    private CustomerLeadOutcomes outcomes;
    /**
     * Current outcomes for non-deleted, non-demo leads created in the selected period.
     */
    private CustomerLeadOutcomes previousOutcomes;
    /**
     * Instantiates a new {@link AutomationMetricsRow} and sets the default values.
     */
    public AutomationMetricsRow() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomationMetricsRow}
     */
    @jakarta.annotation.Nonnull
    public static AutomationMetricsRow createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomationMetricsRow();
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
     * Gets the automationId property value. The automationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAutomationId() {
        return this.automationId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("automationId", (n) -> { this.setAutomationId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("outcomes", (n) -> { this.setOutcomes(n.getObjectValue(CustomerLeadOutcomes::createFromDiscriminatorValue)); });
        deserializerMap.put("previousOutcomes", (n) -> { this.setPreviousOutcomes(n.getObjectValue(CustomerLeadOutcomes::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the name property value. Name for the lead metrics row.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the outcomes property value. Current outcomes for non-deleted, non-demo leads created in the selected period.
     * @return a {@link CustomerLeadOutcomes}
     */
    @jakarta.annotation.Nullable
    public CustomerLeadOutcomes getOutcomes() {
        return this.outcomes;
    }
    /**
     * Gets the previousOutcomes property value. Current outcomes for non-deleted, non-demo leads created in the selected period.
     * @return a {@link CustomerLeadOutcomes}
     */
    @jakarta.annotation.Nullable
    public CustomerLeadOutcomes getPreviousOutcomes() {
        return this.previousOutcomes;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("automationId", this.getAutomationId());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("outcomes", this.getOutcomes());
        writer.writeObjectValue("previousOutcomes", this.getPreviousOutcomes());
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
     * Sets the automationId property value. The automationId property
     * @param value Value to set for the automationId property.
     */
    public void setAutomationId(@jakarta.annotation.Nullable final String value) {
        this.automationId = value;
    }
    /**
     * Sets the name property value. Name for the lead metrics row.
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the outcomes property value. Current outcomes for non-deleted, non-demo leads created in the selected period.
     * @param value Value to set for the outcomes property.
     */
    public void setOutcomes(@jakarta.annotation.Nullable final CustomerLeadOutcomes value) {
        this.outcomes = value;
    }
    /**
     * Sets the previousOutcomes property value. Current outcomes for non-deleted, non-demo leads created in the selected period.
     * @param value Value to set for the previousOutcomes property.
     */
    public void setPreviousOutcomes(@jakarta.annotation.Nullable final CustomerLeadOutcomes value) {
        this.previousOutcomes = value;
    }
}
