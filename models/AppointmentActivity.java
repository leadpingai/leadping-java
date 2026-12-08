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
 * An immutable snapshot of an appointment change and its actor.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AppointmentActivity implements AdditionalDataHolder, Parsable {
    /**
     * Identifier of the actor.
     */
    private String actorId;
    /**
     * Actor name.
     */
    private String actorName;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Assigned to name.
     */
    private String assignedToName;
    /**
     * Timestamp for on the appointment activity.
     */
    private OffsetDateTime at;
    /**
     * Timestamp for end on the appointment activity.
     */
    private OffsetDateTime endAt;
    /**
     * Notes.
     */
    private String notes;
    /**
     * Timestamp for reminder on the appointment activity.
     */
    private OffsetDateTime reminderAt;
    /**
     * Revision.
     */
    private Long revision;
    /**
     * Timestamp for start on the appointment activity.
     */
    private OffsetDateTime startAt;
    /**
     * Title for the appointment activity.
     */
    private String title;
    /**
     * Type for the appointment activity.
     */
    private String type;
    /**
     * Instantiates a new {@link AppointmentActivity} and sets the default values.
     */
    public AppointmentActivity() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AppointmentActivity}
     */
    @jakarta.annotation.Nonnull
    public static AppointmentActivity createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AppointmentActivity();
    }
    /**
     * Gets the actorId property value. Identifier of the actor.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorId() {
        return this.actorId;
    }
    /**
     * Gets the actorName property value. Actor name.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorName() {
        return this.actorName;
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
     * Gets the assignedToName property value. Assigned to name.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAssignedToName() {
        return this.assignedToName;
    }
    /**
     * Gets the at property value. Timestamp for on the appointment activity.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getAt() {
        return this.at;
    }
    /**
     * Gets the endAt property value. Timestamp for end on the appointment activity.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getEndAt() {
        return this.endAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("actorId", (n) -> { this.setActorId(n.getStringValue()); });
        deserializerMap.put("actorName", (n) -> { this.setActorName(n.getStringValue()); });
        deserializerMap.put("assignedToName", (n) -> { this.setAssignedToName(n.getStringValue()); });
        deserializerMap.put("at", (n) -> { this.setAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("endAt", (n) -> { this.setEndAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("notes", (n) -> { this.setNotes(n.getStringValue()); });
        deserializerMap.put("reminderAt", (n) -> { this.setReminderAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("revision", (n) -> { this.setRevision(n.getLongValue()); });
        deserializerMap.put("startAt", (n) -> { this.setStartAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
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
     * Gets the reminderAt property value. Timestamp for reminder on the appointment activity.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReminderAt() {
        return this.reminderAt;
    }
    /**
     * Gets the revision property value. Revision.
     * @return a {@link Long}
     */
    @jakarta.annotation.Nullable
    public Long getRevision() {
        return this.revision;
    }
    /**
     * Gets the startAt property value. Timestamp for start on the appointment activity.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStartAt() {
        return this.startAt;
    }
    /**
     * Gets the title property value. Title for the appointment activity.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
    }
    /**
     * Gets the type property value. Type for the appointment activity.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("actorId", this.getActorId());
        writer.writeStringValue("actorName", this.getActorName());
        writer.writeStringValue("assignedToName", this.getAssignedToName());
        writer.writeOffsetDateTimeValue("at", this.getAt());
        writer.writeOffsetDateTimeValue("endAt", this.getEndAt());
        writer.writeStringValue("notes", this.getNotes());
        writer.writeOffsetDateTimeValue("reminderAt", this.getReminderAt());
        writer.writeLongValue("revision", this.getRevision());
        writer.writeOffsetDateTimeValue("startAt", this.getStartAt());
        writer.writeStringValue("title", this.getTitle());
        writer.writeStringValue("type", this.getType());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the actorId property value. Identifier of the actor.
     * @param value Value to set for the actorId property.
     */
    public void setActorId(@jakarta.annotation.Nullable final String value) {
        this.actorId = value;
    }
    /**
     * Sets the actorName property value. Actor name.
     * @param value Value to set for the actorName property.
     */
    public void setActorName(@jakarta.annotation.Nullable final String value) {
        this.actorName = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the assignedToName property value. Assigned to name.
     * @param value Value to set for the assignedToName property.
     */
    public void setAssignedToName(@jakarta.annotation.Nullable final String value) {
        this.assignedToName = value;
    }
    /**
     * Sets the at property value. Timestamp for on the appointment activity.
     * @param value Value to set for the at property.
     */
    public void setAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.at = value;
    }
    /**
     * Sets the endAt property value. Timestamp for end on the appointment activity.
     * @param value Value to set for the endAt property.
     */
    public void setEndAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.endAt = value;
    }
    /**
     * Sets the notes property value. Notes.
     * @param value Value to set for the notes property.
     */
    public void setNotes(@jakarta.annotation.Nullable final String value) {
        this.notes = value;
    }
    /**
     * Sets the reminderAt property value. Timestamp for reminder on the appointment activity.
     * @param value Value to set for the reminderAt property.
     */
    public void setReminderAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.reminderAt = value;
    }
    /**
     * Sets the revision property value. Revision.
     * @param value Value to set for the revision property.
     */
    public void setRevision(@jakarta.annotation.Nullable final Long value) {
        this.revision = value;
    }
    /**
     * Sets the startAt property value. Timestamp for start on the appointment activity.
     * @param value Value to set for the startAt property.
     */
    public void setStartAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.startAt = value;
    }
    /**
     * Sets the title property value. Title for the appointment activity.
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the type property value. Type for the appointment activity.
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
