package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Execution counts and measured duration for one local calendar day.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationMetricsDay implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The date property
     */
    private LocalDate date;
    /**
     * The measuredRuns property
     */
    private Integer measuredRuns;
    /**
     * The runs property
     */
    private Integer runs;
    /**
     * The totalSeconds property
     */
    private Double totalSeconds;
    /**
     * Instantiates a new {@link AutomationMetricsDay} and sets the default values.
     */
    public AutomationMetricsDay() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomationMetricsDay}
     */
    @jakarta.annotation.Nonnull
    public static AutomationMetricsDay createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomationMetricsDay();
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
     * Gets the date property value. The date property
     * @return a {@link LocalDate}
     */
    @jakarta.annotation.Nullable
    public LocalDate getDate() {
        return this.date;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("date", (n) -> { this.setDate(n.getLocalDateValue()); });
        deserializerMap.put("measuredRuns", (n) -> { this.setMeasuredRuns(n.getIntegerValue()); });
        deserializerMap.put("runs", (n) -> { this.setRuns(n.getIntegerValue()); });
        deserializerMap.put("totalSeconds", (n) -> { this.setTotalSeconds(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the measuredRuns property value. The measuredRuns property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMeasuredRuns() {
        return this.measuredRuns;
    }
    /**
     * Gets the runs property value. The runs property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getRuns() {
        return this.runs;
    }
    /**
     * Gets the totalSeconds property value. The totalSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalSeconds() {
        return this.totalSeconds;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeLocalDateValue("date", this.getDate());
        writer.writeIntegerValue("measuredRuns", this.getMeasuredRuns());
        writer.writeIntegerValue("runs", this.getRuns());
        writer.writeDoubleValue("totalSeconds", this.getTotalSeconds());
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
     * Sets the date property value. The date property
     * @param value Value to set for the date property.
     */
    public void setDate(@jakarta.annotation.Nullable final LocalDate value) {
        this.date = value;
    }
    /**
     * Sets the measuredRuns property value. The measuredRuns property
     * @param value Value to set for the measuredRuns property.
     */
    public void setMeasuredRuns(@jakarta.annotation.Nullable final Integer value) {
        this.measuredRuns = value;
    }
    /**
     * Sets the runs property value. The runs property
     * @param value Value to set for the runs property.
     */
    public void setRuns(@jakarta.annotation.Nullable final Integer value) {
        this.runs = value;
    }
    /**
     * Sets the totalSeconds property value. The totalSeconds property
     * @param value Value to set for the totalSeconds property.
     */
    public void setTotalSeconds(@jakarta.annotation.Nullable final Double value) {
        this.totalSeconds = value;
    }
}
