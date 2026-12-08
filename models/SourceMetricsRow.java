package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Selected-period intake and conversions attributed to one configured source.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SourceMetricsRow implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The converted property
     */
    private Integer converted;
    /**
     * The errors property
     */
    private Integer errors;
    /**
     * The leads property
     */
    private Integer leads;
    /**
     * The name property
     */
    private String name;
    /**
     * Current outcomes for non-deleted, non-demo leads created in the selected period.
     */
    private CustomerLeadOutcomes outcomes;
    /**
     * The sourceId property
     */
    private String sourceId;
    /**
     * Instantiates a new {@link SourceMetricsRow} and sets the default values.
     */
    public SourceMetricsRow() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SourceMetricsRow}
     */
    @jakarta.annotation.Nonnull
    public static SourceMetricsRow createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SourceMetricsRow();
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
     * Gets the converted property value. The converted property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getConverted() {
        return this.converted;
    }
    /**
     * Gets the errors property value. The errors property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getErrors() {
        return this.errors;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("converted", (n) -> { this.setConverted(n.getIntegerValue()); });
        deserializerMap.put("errors", (n) -> { this.setErrors(n.getIntegerValue()); });
        deserializerMap.put("leads", (n) -> { this.setLeads(n.getIntegerValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("outcomes", (n) -> { this.setOutcomes(n.getObjectValue(CustomerLeadOutcomes::createFromDiscriminatorValue)); });
        deserializerMap.put("sourceId", (n) -> { this.setSourceId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the leads property value. The leads property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getLeads() {
        return this.leads;
    }
    /**
     * Gets the name property value. The name property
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
     * Gets the sourceId property value. The sourceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSourceId() {
        return this.sourceId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("converted", this.getConverted());
        writer.writeIntegerValue("errors", this.getErrors());
        writer.writeIntegerValue("leads", this.getLeads());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("outcomes", this.getOutcomes());
        writer.writeStringValue("sourceId", this.getSourceId());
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
     * Sets the converted property value. The converted property
     * @param value Value to set for the converted property.
     */
    public void setConverted(@jakarta.annotation.Nullable final Integer value) {
        this.converted = value;
    }
    /**
     * Sets the errors property value. The errors property
     * @param value Value to set for the errors property.
     */
    public void setErrors(@jakarta.annotation.Nullable final Integer value) {
        this.errors = value;
    }
    /**
     * Sets the leads property value. The leads property
     * @param value Value to set for the leads property.
     */
    public void setLeads(@jakarta.annotation.Nullable final Integer value) {
        this.leads = value;
    }
    /**
     * Sets the name property value. The name property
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
     * Sets the sourceId property value. The sourceId property
     * @param value Value to set for the sourceId property.
     */
    public void setSourceId(@jakarta.annotation.Nullable final String value) {
        this.sourceId = value;
    }
}
