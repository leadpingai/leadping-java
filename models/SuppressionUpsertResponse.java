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
 * The stored recipient suppression and the outcome of this write.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SuppressionUpsertResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Chronological audit history of suppression and release changes.
     */
    private java.util.List<SuppressionEntryAudit> audit;
    /**
     * Communication channel affected by the suppression, such as SMS, voice, email, or all channels.
     */
    private String channel;
    /**
     * True when this request created the entry. False when a matching entry already existed.
     */
    private Boolean created;
    /**
     * Unique Leadping identifier for the suppression entry.
     */
    private String id;
    /**
     * Whether this record belongs to demo data.
     */
    private Boolean isDemo;
    /**
     * The associated lead&apos;s profile image URL, when available.
     */
    private String leadAvatarUrl;
    /**
     * The associated lead&apos;s email address, used for Gravatar fallback.
     */
    private String leadEmail;
    /**
     * Display name of the associated lead, when available.
     */
    private String leadName;
    /**
     * Suppressed email address normalized for matching.
     */
    private String normalizedEmail;
    /**
     * Suppressed phone number normalized to a consistent format.
     */
    private String normalizedPhoneNumber;
    /**
     * Identifier of the organization that owns the suppression entry.
     */
    private String organizationId;
    /**
     * Human-readable reason the recipient was suppressed or subsequently released.
     */
    private String reason;
    /**
     * Provider or customer identifier used to recognize the suppressed recipient.
     */
    private String recipientIdentifier;
    /**
     * UTC timestamp when the suppression was released, or null while it remains active.
     */
    private OffsetDateTime releasedAt;
    /**
     * System or workflow that created the suppression.
     */
    private String source;
    /**
     * Current lifecycle state, such as active or released.
     */
    private String status;
    /**
     * UTC timestamp when the suppression became active.
     */
    private OffsetDateTime suppressedAt;
    /**
     * Instantiates a new {@link SuppressionUpsertResponse} and sets the default values.
     */
    public SuppressionUpsertResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SuppressionUpsertResponse}
     */
    @jakarta.annotation.Nonnull
    public static SuppressionUpsertResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SuppressionUpsertResponse();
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
     * Gets the audit property value. Chronological audit history of suppression and release changes.
     * @return a {@link java.util.List<SuppressionEntryAudit>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SuppressionEntryAudit> getAudit() {
        return this.audit;
    }
    /**
     * Gets the channel property value. Communication channel affected by the suppression, such as SMS, voice, email, or all channels.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getChannel() {
        return this.channel;
    }
    /**
     * Gets the created property value. True when this request created the entry. False when a matching entry already existed.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCreated() {
        return this.created;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(17);
        deserializerMap.put("audit", (n) -> { this.setAudit(n.getCollectionOfObjectValues(SuppressionEntryAudit::createFromDiscriminatorValue)); });
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getStringValue()); });
        deserializerMap.put("created", (n) -> { this.setCreated(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isDemo", (n) -> { this.setIsDemo(n.getBooleanValue()); });
        deserializerMap.put("leadAvatarUrl", (n) -> { this.setLeadAvatarUrl(n.getStringValue()); });
        deserializerMap.put("leadEmail", (n) -> { this.setLeadEmail(n.getStringValue()); });
        deserializerMap.put("leadName", (n) -> { this.setLeadName(n.getStringValue()); });
        deserializerMap.put("normalizedEmail", (n) -> { this.setNormalizedEmail(n.getStringValue()); });
        deserializerMap.put("normalizedPhoneNumber", (n) -> { this.setNormalizedPhoneNumber(n.getStringValue()); });
        deserializerMap.put("organizationId", (n) -> { this.setOrganizationId(n.getStringValue()); });
        deserializerMap.put("reason", (n) -> { this.setReason(n.getStringValue()); });
        deserializerMap.put("recipientIdentifier", (n) -> { this.setRecipientIdentifier(n.getStringValue()); });
        deserializerMap.put("releasedAt", (n) -> { this.setReleasedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getStringValue()); });
        deserializerMap.put("suppressedAt", (n) -> { this.setSuppressedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. Unique Leadping identifier for the suppression entry.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the isDemo property value. Whether this record belongs to demo data.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsDemo() {
        return this.isDemo;
    }
    /**
     * Gets the leadAvatarUrl property value. The associated lead&apos;s profile image URL, when available.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadAvatarUrl() {
        return this.leadAvatarUrl;
    }
    /**
     * Gets the leadEmail property value. The associated lead&apos;s email address, used for Gravatar fallback.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadEmail() {
        return this.leadEmail;
    }
    /**
     * Gets the leadName property value. Display name of the associated lead, when available.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLeadName() {
        return this.leadName;
    }
    /**
     * Gets the normalizedEmail property value. Suppressed email address normalized for matching.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNormalizedEmail() {
        return this.normalizedEmail;
    }
    /**
     * Gets the normalizedPhoneNumber property value. Suppressed phone number normalized to a consistent format.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNormalizedPhoneNumber() {
        return this.normalizedPhoneNumber;
    }
    /**
     * Gets the organizationId property value. Identifier of the organization that owns the suppression entry.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationId() {
        return this.organizationId;
    }
    /**
     * Gets the reason property value. Human-readable reason the recipient was suppressed or subsequently released.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReason() {
        return this.reason;
    }
    /**
     * Gets the recipientIdentifier property value. Provider or customer identifier used to recognize the suppressed recipient.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRecipientIdentifier() {
        return this.recipientIdentifier;
    }
    /**
     * Gets the releasedAt property value. UTC timestamp when the suppression was released, or null while it remains active.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReleasedAt() {
        return this.releasedAt;
    }
    /**
     * Gets the source property value. System or workflow that created the suppression.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSource() {
        return this.source;
    }
    /**
     * Gets the status property value. Current lifecycle state, such as active or released.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStatus() {
        return this.status;
    }
    /**
     * Gets the suppressedAt property value. UTC timestamp when the suppression became active.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSuppressedAt() {
        return this.suppressedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("audit", this.getAudit());
        writer.writeStringValue("channel", this.getChannel());
        writer.writeBooleanValue("created", this.getCreated());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isDemo", this.getIsDemo());
        writer.writeStringValue("leadAvatarUrl", this.getLeadAvatarUrl());
        writer.writeStringValue("leadEmail", this.getLeadEmail());
        writer.writeStringValue("leadName", this.getLeadName());
        writer.writeStringValue("normalizedEmail", this.getNormalizedEmail());
        writer.writeStringValue("normalizedPhoneNumber", this.getNormalizedPhoneNumber());
        writer.writeStringValue("organizationId", this.getOrganizationId());
        writer.writeStringValue("reason", this.getReason());
        writer.writeStringValue("recipientIdentifier", this.getRecipientIdentifier());
        writer.writeOffsetDateTimeValue("releasedAt", this.getReleasedAt());
        writer.writeStringValue("source", this.getSource());
        writer.writeStringValue("status", this.getStatus());
        writer.writeOffsetDateTimeValue("suppressedAt", this.getSuppressedAt());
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
     * Sets the audit property value. Chronological audit history of suppression and release changes.
     * @param value Value to set for the audit property.
     */
    public void setAudit(@jakarta.annotation.Nullable final java.util.List<SuppressionEntryAudit> value) {
        this.audit = value;
    }
    /**
     * Sets the channel property value. Communication channel affected by the suppression, such as SMS, voice, email, or all channels.
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final String value) {
        this.channel = value;
    }
    /**
     * Sets the created property value. True when this request created the entry. False when a matching entry already existed.
     * @param value Value to set for the created property.
     */
    public void setCreated(@jakarta.annotation.Nullable final Boolean value) {
        this.created = value;
    }
    /**
     * Sets the id property value. Unique Leadping identifier for the suppression entry.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the isDemo property value. Whether this record belongs to demo data.
     * @param value Value to set for the isDemo property.
     */
    public void setIsDemo(@jakarta.annotation.Nullable final Boolean value) {
        this.isDemo = value;
    }
    /**
     * Sets the leadAvatarUrl property value. The associated lead&apos;s profile image URL, when available.
     * @param value Value to set for the leadAvatarUrl property.
     */
    public void setLeadAvatarUrl(@jakarta.annotation.Nullable final String value) {
        this.leadAvatarUrl = value;
    }
    /**
     * Sets the leadEmail property value. The associated lead&apos;s email address, used for Gravatar fallback.
     * @param value Value to set for the leadEmail property.
     */
    public void setLeadEmail(@jakarta.annotation.Nullable final String value) {
        this.leadEmail = value;
    }
    /**
     * Sets the leadName property value. Display name of the associated lead, when available.
     * @param value Value to set for the leadName property.
     */
    public void setLeadName(@jakarta.annotation.Nullable final String value) {
        this.leadName = value;
    }
    /**
     * Sets the normalizedEmail property value. Suppressed email address normalized for matching.
     * @param value Value to set for the normalizedEmail property.
     */
    public void setNormalizedEmail(@jakarta.annotation.Nullable final String value) {
        this.normalizedEmail = value;
    }
    /**
     * Sets the normalizedPhoneNumber property value. Suppressed phone number normalized to a consistent format.
     * @param value Value to set for the normalizedPhoneNumber property.
     */
    public void setNormalizedPhoneNumber(@jakarta.annotation.Nullable final String value) {
        this.normalizedPhoneNumber = value;
    }
    /**
     * Sets the organizationId property value. Identifier of the organization that owns the suppression entry.
     * @param value Value to set for the organizationId property.
     */
    public void setOrganizationId(@jakarta.annotation.Nullable final String value) {
        this.organizationId = value;
    }
    /**
     * Sets the reason property value. Human-readable reason the recipient was suppressed or subsequently released.
     * @param value Value to set for the reason property.
     */
    public void setReason(@jakarta.annotation.Nullable final String value) {
        this.reason = value;
    }
    /**
     * Sets the recipientIdentifier property value. Provider or customer identifier used to recognize the suppressed recipient.
     * @param value Value to set for the recipientIdentifier property.
     */
    public void setRecipientIdentifier(@jakarta.annotation.Nullable final String value) {
        this.recipientIdentifier = value;
    }
    /**
     * Sets the releasedAt property value. UTC timestamp when the suppression was released, or null while it remains active.
     * @param value Value to set for the releasedAt property.
     */
    public void setReleasedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.releasedAt = value;
    }
    /**
     * Sets the source property value. System or workflow that created the suppression.
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final String value) {
        this.source = value;
    }
    /**
     * Sets the status property value. Current lifecycle state, such as active or released.
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final String value) {
        this.status = value;
    }
    /**
     * Sets the suppressedAt property value. UTC timestamp when the suppression became active.
     * @param value Value to set for the suppressedAt property.
     */
    public void setSuppressedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.suppressedAt = value;
    }
}
