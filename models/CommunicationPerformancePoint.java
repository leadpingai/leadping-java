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
 * Communication outcomes over a reporting interval. Missing samples produce a null rate or average.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommunicationPerformancePoint implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The answeredCalls property
     */
    private Integer answeredCalls;
    /**
     * The automatedOptOuts property
     */
    private Integer automatedOptOuts;
    /**
     * The averageCallSeconds property
     */
    private Double averageCallSeconds;
    /**
     * The averageResponseSeconds property
     */
    private Double averageResponseSeconds;
    /**
     * The optedOutLeads property
     */
    private Integer optedOutLeads;
    /**
     * The optOutPercent property
     */
    private Double optOutPercent;
    /**
     * The replies property
     */
    private Integer replies;
    /**
     * The startAt property
     */
    private OffsetDateTime startAt;
    /**
     * The textedLeads property
     */
    private Integer textedLeads;
    /**
     * Instantiates a new {@link CommunicationPerformancePoint} and sets the default values.
     */
    public CommunicationPerformancePoint() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommunicationPerformancePoint}
     */
    @jakarta.annotation.Nonnull
    public static CommunicationPerformancePoint createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommunicationPerformancePoint();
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
     * Gets the answeredCalls property value. The answeredCalls property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAnsweredCalls() {
        return this.answeredCalls;
    }
    /**
     * Gets the automatedOptOuts property value. The automatedOptOuts property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAutomatedOptOuts() {
        return this.automatedOptOuts;
    }
    /**
     * Gets the averageCallSeconds property value. The averageCallSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAverageCallSeconds() {
        return this.averageCallSeconds;
    }
    /**
     * Gets the averageResponseSeconds property value. The averageResponseSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAverageResponseSeconds() {
        return this.averageResponseSeconds;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("answeredCalls", (n) -> { this.setAnsweredCalls(n.getIntegerValue()); });
        deserializerMap.put("automatedOptOuts", (n) -> { this.setAutomatedOptOuts(n.getIntegerValue()); });
        deserializerMap.put("averageCallSeconds", (n) -> { this.setAverageCallSeconds(n.getDoubleValue()); });
        deserializerMap.put("averageResponseSeconds", (n) -> { this.setAverageResponseSeconds(n.getDoubleValue()); });
        deserializerMap.put("optedOutLeads", (n) -> { this.setOptedOutLeads(n.getIntegerValue()); });
        deserializerMap.put("optOutPercent", (n) -> { this.setOptOutPercent(n.getDoubleValue()); });
        deserializerMap.put("replies", (n) -> { this.setReplies(n.getIntegerValue()); });
        deserializerMap.put("startAt", (n) -> { this.setStartAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("textedLeads", (n) -> { this.setTextedLeads(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the optedOutLeads property value. The optedOutLeads property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getOptedOutLeads() {
        return this.optedOutLeads;
    }
    /**
     * Gets the optOutPercent property value. The optOutPercent property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOptOutPercent() {
        return this.optOutPercent;
    }
    /**
     * Gets the replies property value. The replies property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getReplies() {
        return this.replies;
    }
    /**
     * Gets the startAt property value. The startAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStartAt() {
        return this.startAt;
    }
    /**
     * Gets the textedLeads property value. The textedLeads property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTextedLeads() {
        return this.textedLeads;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("answeredCalls", this.getAnsweredCalls());
        writer.writeIntegerValue("automatedOptOuts", this.getAutomatedOptOuts());
        writer.writeDoubleValue("averageCallSeconds", this.getAverageCallSeconds());
        writer.writeDoubleValue("averageResponseSeconds", this.getAverageResponseSeconds());
        writer.writeIntegerValue("optedOutLeads", this.getOptedOutLeads());
        writer.writeDoubleValue("optOutPercent", this.getOptOutPercent());
        writer.writeIntegerValue("replies", this.getReplies());
        writer.writeOffsetDateTimeValue("startAt", this.getStartAt());
        writer.writeIntegerValue("textedLeads", this.getTextedLeads());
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
     * Sets the answeredCalls property value. The answeredCalls property
     * @param value Value to set for the answeredCalls property.
     */
    public void setAnsweredCalls(@jakarta.annotation.Nullable final Integer value) {
        this.answeredCalls = value;
    }
    /**
     * Sets the automatedOptOuts property value. The automatedOptOuts property
     * @param value Value to set for the automatedOptOuts property.
     */
    public void setAutomatedOptOuts(@jakarta.annotation.Nullable final Integer value) {
        this.automatedOptOuts = value;
    }
    /**
     * Sets the averageCallSeconds property value. The averageCallSeconds property
     * @param value Value to set for the averageCallSeconds property.
     */
    public void setAverageCallSeconds(@jakarta.annotation.Nullable final Double value) {
        this.averageCallSeconds = value;
    }
    /**
     * Sets the averageResponseSeconds property value. The averageResponseSeconds property
     * @param value Value to set for the averageResponseSeconds property.
     */
    public void setAverageResponseSeconds(@jakarta.annotation.Nullable final Double value) {
        this.averageResponseSeconds = value;
    }
    /**
     * Sets the optedOutLeads property value. The optedOutLeads property
     * @param value Value to set for the optedOutLeads property.
     */
    public void setOptedOutLeads(@jakarta.annotation.Nullable final Integer value) {
        this.optedOutLeads = value;
    }
    /**
     * Sets the optOutPercent property value. The optOutPercent property
     * @param value Value to set for the optOutPercent property.
     */
    public void setOptOutPercent(@jakarta.annotation.Nullable final Double value) {
        this.optOutPercent = value;
    }
    /**
     * Sets the replies property value. The replies property
     * @param value Value to set for the replies property.
     */
    public void setReplies(@jakarta.annotation.Nullable final Integer value) {
        this.replies = value;
    }
    /**
     * Sets the startAt property value. The startAt property
     * @param value Value to set for the startAt property.
     */
    public void setStartAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.startAt = value;
    }
    /**
     * Sets the textedLeads property value. The textedLeads property
     * @param value Value to set for the textedLeads property.
     */
    public void setTextedLeads(@jakarta.annotation.Nullable final Integer value) {
        this.textedLeads = value;
    }
}
