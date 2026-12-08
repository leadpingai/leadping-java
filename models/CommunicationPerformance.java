package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Period totals and daily or weekly communication trends.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommunicationPerformance implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Communication outcomes over a reporting interval. Missing samples produce a null rate or average.
     */
    private CommunicationPerformancePoint total;
    /**
     * The trend property
     */
    private java.util.List<CommunicationPerformancePoint> trend;
    /**
     * Instantiates a new {@link CommunicationPerformance} and sets the default values.
     */
    public CommunicationPerformance() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommunicationPerformance}
     */
    @jakarta.annotation.Nonnull
    public static CommunicationPerformance createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommunicationPerformance();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("total", (n) -> { this.setTotal(n.getObjectValue(CommunicationPerformancePoint::createFromDiscriminatorValue)); });
        deserializerMap.put("trend", (n) -> { this.setTrend(n.getCollectionOfObjectValues(CommunicationPerformancePoint::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the total property value. Communication outcomes over a reporting interval. Missing samples produce a null rate or average.
     * @return a {@link CommunicationPerformancePoint}
     */
    @jakarta.annotation.Nullable
    public CommunicationPerformancePoint getTotal() {
        return this.total;
    }
    /**
     * Gets the trend property value. The trend property
     * @return a {@link java.util.List<CommunicationPerformancePoint>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CommunicationPerformancePoint> getTrend() {
        return this.trend;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("total", this.getTotal());
        writer.writeCollectionOfObjectValues("trend", this.getTrend());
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
     * Sets the total property value. Communication outcomes over a reporting interval. Missing samples produce a null rate or average.
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final CommunicationPerformancePoint value) {
        this.total = value;
    }
    /**
     * Sets the trend property value. The trend property
     * @param value Value to set for the trend property.
     */
    public void setTrend(@jakarta.annotation.Nullable final java.util.List<CommunicationPerformancePoint> value) {
        this.trend = value;
    }
}
