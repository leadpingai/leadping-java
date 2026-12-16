package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Outcomes for leads currently assigned to an organization user.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UserMetricsRow implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Name for the lead metrics row.
     */
    private String name;
    /**
     * Current outcomes for non-deleted, non-demo leads created in the selected period.
     */
    private CustomerLeadOutcomes outcomes;
    /**
     * Period totals and daily or weekly communication trends.
     */
    private CommunicationPerformance performance;
    /**
     * Current outcomes for non-deleted, non-demo leads created in the selected period.
     */
    private CustomerLeadOutcomes previousOutcomes;
    /**
     * Identifier of the user.
     */
    private String userId;
    /**
     * Instantiates a new {@link UserMetricsRow} and sets the default values.
     */
    public UserMetricsRow() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UserMetricsRow}
     */
    @jakarta.annotation.Nonnull
    public static UserMetricsRow createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UserMetricsRow();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("outcomes", (n) -> { this.setOutcomes(n.getObjectValue(CustomerLeadOutcomes::createFromDiscriminatorValue)); });
        deserializerMap.put("performance", (n) -> { this.setPerformance(n.getObjectValue(CommunicationPerformance::createFromDiscriminatorValue)); });
        deserializerMap.put("previousOutcomes", (n) -> { this.setPreviousOutcomes(n.getObjectValue(CustomerLeadOutcomes::createFromDiscriminatorValue)); });
        deserializerMap.put("userId", (n) -> { this.setUserId(n.getStringValue()); });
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
     * Gets the performance property value. Period totals and daily or weekly communication trends.
     * @return a {@link CommunicationPerformance}
     */
    @jakarta.annotation.Nullable
    public CommunicationPerformance getPerformance() {
        return this.performance;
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
     * Gets the userId property value. Identifier of the user.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUserId() {
        return this.userId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("outcomes", this.getOutcomes());
        writer.writeObjectValue("performance", this.getPerformance());
        writer.writeObjectValue("previousOutcomes", this.getPreviousOutcomes());
        writer.writeStringValue("userId", this.getUserId());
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
     * Sets the performance property value. Period totals and daily or weekly communication trends.
     * @param value Value to set for the performance property.
     */
    public void setPerformance(@jakarta.annotation.Nullable final CommunicationPerformance value) {
        this.performance = value;
    }
    /**
     * Sets the previousOutcomes property value. Current outcomes for non-deleted, non-demo leads created in the selected period.
     * @param value Value to set for the previousOutcomes property.
     */
    public void setPreviousOutcomes(@jakarta.annotation.Nullable final CustomerLeadOutcomes value) {
        this.previousOutcomes = value;
    }
    /**
     * Sets the userId property value. Identifier of the user.
     * @param value Value to set for the userId property.
     */
    public void setUserId(@jakarta.annotation.Nullable final String value) {
        this.userId = value;
    }
}
