package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
/**
 * Creates or reschedules an agent&apos;s callback appointment.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AppointmentRequest implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Identifier of the assigned to user.
     */
    private String assignedToUserId;
    /**
     * Reuse this identifier when retrying the same booking. It applies only to creation.
     */
    private UUID creationId;
    /**
     * Timestamp for end on the appointment.
     */
    private OffsetDateTime endAt;
    /**
     * Revision the caller expects when applying this change.
     */
    private Long expectedRevision;
    /**
     * Identifier of the lead.
     */
    private String leadId;
    /**
     * Notes.
     */
    private String notes;
    /**
     * Confirms a manual booking despite an external calendar conflict.
     */
    private Boolean overrideGoogleBusy;
    /**
     * Timestamp for start on the appointment.
     */
    private OffsetDateTime startAt;
    /**
     * Time zone identifier used to interpret local times.
     */
    private String timeZoneId;
    /**
     * Title for the appointment.
     */
    private String title;
    /**
     * Instantiates a new {@link AppointmentRequest} and sets the default values.
     */
    public AppointmentRequest() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AppointmentRequest}
     */
    @jakarta.annotation.Nonnull
    public static AppointmentRequest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AppointmentRequest();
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
     * Gets the assignedToUserId property value. Identifier of the assigned to user.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAssignedToUserId() {
        return this.assignedToUserId;
    }
    /**
     * Gets the creationId property value. Reuse this identifier when retrying the same booking. It applies only to creation.
     * @return a {@link UUID}
     */
    @jakarta.annotation.Nullable
    public UUID getCreationId() {
        return this.creationId;
    }
    /**
     * Gets the endAt property value. Timestamp for end on the appointment.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getEndAt() {
        return this.endAt;
    }
    /**
     * Gets the expectedRevision property value. Revision the caller expects when applying this change.
     * @return a {@link Long}
     */
    @jakarta.annotation.Nullable
    public Long getExpectedRevision() {
        return this.expectedRevision;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("assignedToUserId", (n) -> { this.setAssignedToUserId(n.getStringValue()); });
        deserializerMap.put("creationId", (n) -> { this.setCreationId(n.getUUIDValue()); });
        deserializerMap.put("endAt", (n) -> { this.setEndAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("expectedRevision", (n) -> { this.setExpectedRevision(n.getLongValue()); });
        deserializerMap.put("leadId", (n) -> { this.setLeadId(n.getStringValue()); });
        deserializerMap.put("notes", (n) -> { this.setNotes(n.getStringValue()); });
        deserializerMap.put("overrideGoogleBusy", (n) -> { this.setOverrideGoogleBusy(n.getBooleanValue()); });
        deserializerMap.put("startAt", (n) -> { this.setStartAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("timeZoneId", (n) -> { this.setTimeZoneId(n.getStringValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the leadId property value. Identifier of the lead.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadId() {
        return this.leadId;
    }
    /**
     * Gets the notes property value. Notes.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNotes() {
        return this.notes;
    }
    /**
     * Gets the overrideGoogleBusy property value. Confirms a manual booking despite an external calendar conflict.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getOverrideGoogleBusy() {
        return this.overrideGoogleBusy;
    }
    /**
     * Gets the startAt property value. Timestamp for start on the appointment.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStartAt() {
        return this.startAt;
    }
    /**
     * Gets the timeZoneId property value. Time zone identifier used to interpret local times.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimeZoneId() {
        return this.timeZoneId;
    }
    /**
     * Gets the title property value. Title for the appointment.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("assignedToUserId", this.getAssignedToUserId());
        writer.writeUUIDValue("creationId", this.getCreationId());
        writer.writeOffsetDateTimeValue("endAt", this.getEndAt());
        writer.writeLongValue("expectedRevision", this.getExpectedRevision());
        writer.writeStringValue("leadId", this.getLeadId());
        writer.writeStringValue("notes", this.getNotes());
        writer.writeBooleanValue("overrideGoogleBusy", this.getOverrideGoogleBusy());
        writer.writeOffsetDateTimeValue("startAt", this.getStartAt());
        writer.writeStringValue("timeZoneId", this.getTimeZoneId());
        writer.writeStringValue("title", this.getTitle());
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
     * Sets the assignedToUserId property value. Identifier of the assigned to user.
     * @param value Value to set for the assignedToUserId property.
     */
    public void setAssignedToUserId(@jakarta.annotation.Nullable final String value) {
        this.assignedToUserId = value;
    }
    /**
     * Sets the creationId property value. Reuse this identifier when retrying the same booking. It applies only to creation.
     * @param value Value to set for the creationId property.
     */
    public void setCreationId(@jakarta.annotation.Nullable final UUID value) {
        this.creationId = value;
    }
    /**
     * Sets the endAt property value. Timestamp for end on the appointment.
     * @param value Value to set for the endAt property.
     */
    public void setEndAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.endAt = value;
    }
    /**
     * Sets the expectedRevision property value. Revision the caller expects when applying this change.
     * @param value Value to set for the expectedRevision property.
     */
    public void setExpectedRevision(@jakarta.annotation.Nullable final Long value) {
        this.expectedRevision = value;
    }
    /**
     * Sets the leadId property value. Identifier of the lead.
     * @param value Value to set for the leadId property.
     */
    public void setLeadId(@jakarta.annotation.Nullable final String value) {
        this.leadId = value;
    }
    /**
     * Sets the notes property value. Notes.
     * @param value Value to set for the notes property.
     */
    public void setNotes(@jakarta.annotation.Nullable final String value) {
        this.notes = value;
    }
    /**
     * Sets the overrideGoogleBusy property value. Confirms a manual booking despite an external calendar conflict.
     * @param value Value to set for the overrideGoogleBusy property.
     */
    public void setOverrideGoogleBusy(@jakarta.annotation.Nullable final Boolean value) {
        this.overrideGoogleBusy = value;
    }
    /**
     * Sets the startAt property value. Timestamp for start on the appointment.
     * @param value Value to set for the startAt property.
     */
    public void setStartAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.startAt = value;
    }
    /**
     * Sets the timeZoneId property value. Time zone identifier used to interpret local times.
     * @param value Value to set for the timeZoneId property.
     */
    public void setTimeZoneId(@jakarta.annotation.Nullable final String value) {
        this.timeZoneId = value;
    }
    /**
     * Sets the title property value. Title for the appointment.
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
}
