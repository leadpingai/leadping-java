package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Provider-accepted sends and attributed prospect replies for one template.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MessageTemplateMetricsRow implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Median minutes from an accepted send to its first attributed reply, or null for no replies.
     */
    private Double medianReplyMinutes;
    /**
     * The current template name or its recorded name for a deleted template.
     */
    private String name;
    /**
     * Sends followed by a prospect reply within seven days and before another accepted send.
     */
    private Integer replied;
    /**
     * Provider-accepted template sends during the reporting period.
     */
    private Integer sent;
    /**
     * The identifier of the message template used for the send.
     */
    private String templateId;
    /**
     * Instantiates a new {@link MessageTemplateMetricsRow} and sets the default values.
     */
    public MessageTemplateMetricsRow() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MessageTemplateMetricsRow}
     */
    @jakarta.annotation.Nonnull
    public static MessageTemplateMetricsRow createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MessageTemplateMetricsRow();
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
        deserializerMap.put("medianReplyMinutes", (n) -> { this.setMedianReplyMinutes(n.getDoubleValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("replied", (n) -> { this.setReplied(n.getIntegerValue()); });
        deserializerMap.put("sent", (n) -> { this.setSent(n.getIntegerValue()); });
        deserializerMap.put("templateId", (n) -> { this.setTemplateId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the medianReplyMinutes property value. Median minutes from an accepted send to its first attributed reply, or null for no replies.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMedianReplyMinutes() {
        return this.medianReplyMinutes;
    }
    /**
     * Gets the name property value. The current template name or its recorded name for a deleted template.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the replied property value. Sends followed by a prospect reply within seven days and before another accepted send.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getReplied() {
        return this.replied;
    }
    /**
     * Gets the sent property value. Provider-accepted template sends during the reporting period.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSent() {
        return this.sent;
    }
    /**
     * Gets the templateId property value. The identifier of the message template used for the send.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTemplateId() {
        return this.templateId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("medianReplyMinutes", this.getMedianReplyMinutes());
        writer.writeStringValue("name", this.getName());
        writer.writeIntegerValue("replied", this.getReplied());
        writer.writeIntegerValue("sent", this.getSent());
        writer.writeStringValue("templateId", this.getTemplateId());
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
     * Sets the medianReplyMinutes property value. Median minutes from an accepted send to its first attributed reply, or null for no replies.
     * @param value Value to set for the medianReplyMinutes property.
     */
    public void setMedianReplyMinutes(@jakarta.annotation.Nullable final Double value) {
        this.medianReplyMinutes = value;
    }
    /**
     * Sets the name property value. The current template name or its recorded name for a deleted template.
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the replied property value. Sends followed by a prospect reply within seven days and before another accepted send.
     * @param value Value to set for the replied property.
     */
    public void setReplied(@jakarta.annotation.Nullable final Integer value) {
        this.replied = value;
    }
    /**
     * Sets the sent property value. Provider-accepted template sends during the reporting period.
     * @param value Value to set for the sent property.
     */
    public void setSent(@jakarta.annotation.Nullable final Integer value) {
        this.sent = value;
    }
    /**
     * Sets the templateId property value. The identifier of the message template used for the send.
     * @param value Value to set for the templateId property.
     */
    public void setTemplateId(@jakarta.annotation.Nullable final String value) {
        this.templateId = value;
    }
}
