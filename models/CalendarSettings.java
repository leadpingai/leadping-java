package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Google Calendar connection status, appointment destination and calendars checked for scheduling conflicts.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CalendarSettings implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The calendars property
     */
    private java.util.List<CalendarChoice> calendars;
    /**
     * The check property
     */
    private java.util.List<String> check;
    /**
     * The configured property
     */
    private Boolean configured;
    /**
     * The connected property
     */
    private Boolean connected;
    /**
     * The destination property
     */
    private String destination;
    /**
     * The needsAttention property
     */
    private Boolean needsAttention;
    /**
     * Instantiates a new {@link CalendarSettings} and sets the default values.
     */
    public CalendarSettings() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CalendarSettings}
     */
    @jakarta.annotation.Nonnull
    public static CalendarSettings createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CalendarSettings();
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
     * Gets the calendars property value. The calendars property
     * @return a {@link java.util.List<CalendarChoice>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CalendarChoice> getCalendars() {
        return this.calendars;
    }
    /**
     * Gets the check property value. The check property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getCheck() {
        return this.check;
    }
    /**
     * Gets the configured property value. The configured property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConfigured() {
        return this.configured;
    }
    /**
     * Gets the connected property value. The connected property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConnected() {
        return this.connected;
    }
    /**
     * Gets the destination property value. The destination property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDestination() {
        return this.destination;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("calendars", (n) -> { this.setCalendars(n.getCollectionOfObjectValues(CalendarChoice::createFromDiscriminatorValue)); });
        deserializerMap.put("check", (n) -> { this.setCheck(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("configured", (n) -> { this.setConfigured(n.getBooleanValue()); });
        deserializerMap.put("connected", (n) -> { this.setConnected(n.getBooleanValue()); });
        deserializerMap.put("destination", (n) -> { this.setDestination(n.getStringValue()); });
        deserializerMap.put("needsAttention", (n) -> { this.setNeedsAttention(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the needsAttention property value. The needsAttention property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNeedsAttention() {
        return this.needsAttention;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("calendars", this.getCalendars());
        writer.writeCollectionOfPrimitiveValues("check", this.getCheck());
        writer.writeBooleanValue("configured", this.getConfigured());
        writer.writeBooleanValue("connected", this.getConnected());
        writer.writeStringValue("destination", this.getDestination());
        writer.writeBooleanValue("needsAttention", this.getNeedsAttention());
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
     * Sets the calendars property value. The calendars property
     * @param value Value to set for the calendars property.
     */
    public void setCalendars(@jakarta.annotation.Nullable final java.util.List<CalendarChoice> value) {
        this.calendars = value;
    }
    /**
     * Sets the check property value. The check property
     * @param value Value to set for the check property.
     */
    public void setCheck(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.check = value;
    }
    /**
     * Sets the configured property value. The configured property
     * @param value Value to set for the configured property.
     */
    public void setConfigured(@jakarta.annotation.Nullable final Boolean value) {
        this.configured = value;
    }
    /**
     * Sets the connected property value. The connected property
     * @param value Value to set for the connected property.
     */
    public void setConnected(@jakarta.annotation.Nullable final Boolean value) {
        this.connected = value;
    }
    /**
     * Sets the destination property value. The destination property
     * @param value Value to set for the destination property.
     */
    public void setDestination(@jakarta.annotation.Nullable final String value) {
        this.destination = value;
    }
    /**
     * Sets the needsAttention property value. The needsAttention property
     * @param value Value to set for the needsAttention property.
     */
    public void setNeedsAttention(@jakarta.annotation.Nullable final Boolean value) {
        this.needsAttention = value;
    }
}
