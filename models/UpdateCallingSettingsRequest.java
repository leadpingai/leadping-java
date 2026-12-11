package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Updates the supplied calling preferences and preserves omitted values.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateCallingSettingsRequest implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Generating AI summaries of completed calls.
     */
    private Boolean aiSummarization;
    /**
     * Recording calls for playback.
     */
    private Boolean callRecording;
    /**
     * Transcribing calls live and retaining the transcript after hangup.
     */
    private Boolean callTranscription;
    /**
     * Instantiates a new {@link UpdateCallingSettingsRequest} and sets the default values.
     */
    public UpdateCallingSettingsRequest() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateCallingSettingsRequest}
     */
    @jakarta.annotation.Nonnull
    public static UpdateCallingSettingsRequest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateCallingSettingsRequest();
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
     * Gets the aiSummarization property value. Generating AI summaries of completed calls.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAiSummarization() {
        return this.aiSummarization;
    }
    /**
     * Gets the callRecording property value. Recording calls for playback.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCallRecording() {
        return this.callRecording;
    }
    /**
     * Gets the callTranscription property value. Transcribing calls live and retaining the transcript after hangup.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCallTranscription() {
        return this.callTranscription;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("aiSummarization", (n) -> { this.setAiSummarization(n.getBooleanValue()); });
        deserializerMap.put("callRecording", (n) -> { this.setCallRecording(n.getBooleanValue()); });
        deserializerMap.put("callTranscription", (n) -> { this.setCallTranscription(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("aiSummarization", this.getAiSummarization());
        writer.writeBooleanValue("callRecording", this.getCallRecording());
        writer.writeBooleanValue("callTranscription", this.getCallTranscription());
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
     * Sets the aiSummarization property value. Generating AI summaries of completed calls.
     * @param value Value to set for the aiSummarization property.
     */
    public void setAiSummarization(@jakarta.annotation.Nullable final Boolean value) {
        this.aiSummarization = value;
    }
    /**
     * Sets the callRecording property value. Recording calls for playback.
     * @param value Value to set for the callRecording property.
     */
    public void setCallRecording(@jakarta.annotation.Nullable final Boolean value) {
        this.callRecording = value;
    }
    /**
     * Sets the callTranscription property value. Transcribing calls live and retaining the transcript after hangup.
     * @param value Value to set for the callTranscription property.
     */
    public void setCallTranscription(@jakarta.annotation.Nullable final Boolean value) {
        this.callTranscription = value;
    }
}
