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
 * Lead source configuration and identifying information for attribution.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SourceResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Masked preview of the source API key for compact display.
     */
    private String apiKeyPreview;
    /**
     * UTC timestamp when the source credential was most recently rotated.
     */
    private OffsetDateTime apiKeyRotatedAt;
    /**
     * Whether to validate consent certificates during intake. Skipped validation leaves consent unverified.
     */
    private Boolean automaticConsentValidation;
    /**
     * Whether to look up lead phone numbers during intake. When disabled, lookup is required before calling or texting.
     */
    private Boolean automaticPhoneLookup;
    /**
     * Indicates whether the organization or sender passed compliance review.
     */
    private Boolean complianceApproved;
    /**
     * Configured cost charged when this source creates a billable lead.
     */
    private Double costPerLead;
    /**
     * UTC timestamp when the resource was created.
     */
    private OffsetDateTime createdAt;
    /**
     * Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     */
    private SourceResponseCreatedByUser createdByUser;
    /**
     * Email used to resolve the creator&apos;s avatar.
     */
    private String createdByUserEmail;
    /**
     * Maximum new leads accepted per UTC day. Null means unlimited; zero pauses intake.
     */
    private Integer dailyLeadLimit;
    /**
     * Tag IDs automatically assigned to leads created by this source.
     */
    private java.util.List<String> defaultTagIds;
    /**
     * Default tag summaries automatically applied to leads from this source.
     */
    private java.util.List<TagSummary> defaultTags;
    /**
     * Human-readable description that explains this lead source response to API users.
     */
    private String description;
    /**
     * Indicates whether this lead source response is active and available in the Leadping API.
     */
    private Boolean enabled;
    /**
     * US contact-address states rejected during source intake.
     */
    private java.util.List<String> excludedStates;
    /**
     * UTC timestamp when this source first delivered a lead to Leadping.
     */
    private OffsetDateTime firstLeadReceivedAt;
    /**
     * Stable unique identifier of the resource.
     */
    private String id;
    /**
     * Whether this record belongs to demo data.
     */
    private Boolean isDemo;
    /**
     * UTC timestamp when this source most recently delivered a lead to Leadping.
     */
    private OffsetDateTime lastLeadReceivedAt;
    /**
     * Destination market for new submissions when attached.
     */
    private String marketId;
    /**
     * UTC timestamp when the resource was last modified, or null when it has not been updated.
     */
    private OffsetDateTime modifiedAt;
    /**
     * Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     */
    private SourceResponseModifiedByUser modifiedByUser;
    /**
     * Human-readable display name of the resource.
     */
    private String name;
    /**
     * Whether to normalize capitalization in incoming lead names and cities.
     */
    private Boolean normalizeIncomingData;
    /**
     * Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     */
    private SourceResponseOrganization organization;
    /**
     * Read-only intake exclusions inherited from the organization that owns this source.
     */
    private java.util.List<String> organizationExcludedStates;
    /**
     * Indicates whether leads from this source must include a TrustedForm or Leadping Consent certificate for consent proof.
     */
    private Boolean requiresTrustedForm;
    /**
     * Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     */
    private SourceResponseUser user;
    /**
     * Instantiates a new {@link SourceResponse} and sets the default values.
     */
    public SourceResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SourceResponse}
     */
    @jakarta.annotation.Nonnull
    public static SourceResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SourceResponse();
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
     * Gets the apiKeyPreview property value. Masked preview of the source API key for compact display.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getApiKeyPreview() {
        return this.apiKeyPreview;
    }
    /**
     * Gets the apiKeyRotatedAt property value. UTC timestamp when the source credential was most recently rotated.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getApiKeyRotatedAt() {
        return this.apiKeyRotatedAt;
    }
    /**
     * Gets the automaticConsentValidation property value. Whether to validate consent certificates during intake. Skipped validation leaves consent unverified.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomaticConsentValidation() {
        return this.automaticConsentValidation;
    }
    /**
     * Gets the automaticPhoneLookup property value. Whether to look up lead phone numbers during intake. When disabled, lookup is required before calling or texting.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomaticPhoneLookup() {
        return this.automaticPhoneLookup;
    }
    /**
     * Gets the complianceApproved property value. Indicates whether the organization or sender passed compliance review.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getComplianceApproved() {
        return this.complianceApproved;
    }
    /**
     * Gets the costPerLead property value. Configured cost charged when this source creates a billable lead.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCostPerLead() {
        return this.costPerLead;
    }
    /**
     * Gets the createdAt property value. UTC timestamp when the resource was created.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the createdByUser property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @return a {@link SourceResponseCreatedByUser}
     */
    @jakarta.annotation.Nullable
    public SourceResponseCreatedByUser getCreatedByUser() {
        return this.createdByUser;
    }
    /**
     * Gets the createdByUserEmail property value. Email used to resolve the creator&apos;s avatar.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedByUserEmail() {
        return this.createdByUserEmail;
    }
    /**
     * Gets the dailyLeadLimit property value. Maximum new leads accepted per UTC day. Null means unlimited; zero pauses intake.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getDailyLeadLimit() {
        return this.dailyLeadLimit;
    }
    /**
     * Gets the defaultTagIds property value. Tag IDs automatically assigned to leads created by this source.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getDefaultTagIds() {
        return this.defaultTagIds;
    }
    /**
     * Gets the defaultTags property value. Default tag summaries automatically applied to leads from this source.
     * @return a {@link java.util.List<TagSummary>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TagSummary> getDefaultTags() {
        return this.defaultTags;
    }
    /**
     * Gets the description property value. Human-readable description that explains this lead source response to API users.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the enabled property value. Indicates whether this lead source response is active and available in the Leadping API.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * Gets the excludedStates property value. US contact-address states rejected during source intake.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getExcludedStates() {
        return this.excludedStates;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(28);
        deserializerMap.put("apiKeyPreview", (n) -> { this.setApiKeyPreview(n.getStringValue()); });
        deserializerMap.put("apiKeyRotatedAt", (n) -> { this.setApiKeyRotatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("automaticConsentValidation", (n) -> { this.setAutomaticConsentValidation(n.getBooleanValue()); });
        deserializerMap.put("automaticPhoneLookup", (n) -> { this.setAutomaticPhoneLookup(n.getBooleanValue()); });
        deserializerMap.put("complianceApproved", (n) -> { this.setComplianceApproved(n.getBooleanValue()); });
        deserializerMap.put("costPerLead", (n) -> { this.setCostPerLead(n.getDoubleValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdByUser", (n) -> { this.setCreatedByUser(n.getObjectValue(SourceResponseCreatedByUser::createFromDiscriminatorValue)); });
        deserializerMap.put("createdByUserEmail", (n) -> { this.setCreatedByUserEmail(n.getStringValue()); });
        deserializerMap.put("dailyLeadLimit", (n) -> { this.setDailyLeadLimit(n.getIntegerValue()); });
        deserializerMap.put("defaultTagIds", (n) -> { this.setDefaultTagIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("defaultTags", (n) -> { this.setDefaultTags(n.getCollectionOfObjectValues(TagSummary::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("excludedStates", (n) -> { this.setExcludedStates(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("firstLeadReceivedAt", (n) -> { this.setFirstLeadReceivedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isDemo", (n) -> { this.setIsDemo(n.getBooleanValue()); });
        deserializerMap.put("lastLeadReceivedAt", (n) -> { this.setLastLeadReceivedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("marketId", (n) -> { this.setMarketId(n.getStringValue()); });
        deserializerMap.put("modifiedAt", (n) -> { this.setModifiedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("modifiedByUser", (n) -> { this.setModifiedByUser(n.getObjectValue(SourceResponseModifiedByUser::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("normalizeIncomingData", (n) -> { this.setNormalizeIncomingData(n.getBooleanValue()); });
        deserializerMap.put("organization", (n) -> { this.setOrganization(n.getObjectValue(SourceResponseOrganization::createFromDiscriminatorValue)); });
        deserializerMap.put("organizationExcludedStates", (n) -> { this.setOrganizationExcludedStates(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("requiresTrustedForm", (n) -> { this.setRequiresTrustedForm(n.getBooleanValue()); });
        deserializerMap.put("user", (n) -> { this.setUser(n.getObjectValue(SourceResponseUser::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the firstLeadReceivedAt property value. UTC timestamp when this source first delivered a lead to Leadping.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFirstLeadReceivedAt() {
        return this.firstLeadReceivedAt;
    }
    /**
     * Gets the id property value. Stable unique identifier of the resource.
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
     * Gets the lastLeadReceivedAt property value. UTC timestamp when this source most recently delivered a lead to Leadping.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastLeadReceivedAt() {
        return this.lastLeadReceivedAt;
    }
    /**
     * Gets the marketId property value. Destination market for new submissions when attached.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMarketId() {
        return this.marketId;
    }
    /**
     * Gets the modifiedAt property value. UTC timestamp when the resource was last modified, or null when it has not been updated.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getModifiedAt() {
        return this.modifiedAt;
    }
    /**
     * Gets the modifiedByUser property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @return a {@link SourceResponseModifiedByUser}
     */
    @jakarta.annotation.Nullable
    public SourceResponseModifiedByUser getModifiedByUser() {
        return this.modifiedByUser;
    }
    /**
     * Gets the name property value. Human-readable display name of the resource.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the normalizeIncomingData property value. Whether to normalize capitalization in incoming lead names and cities.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNormalizeIncomingData() {
        return this.normalizeIncomingData;
    }
    /**
     * Gets the organization property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @return a {@link SourceResponseOrganization}
     */
    @jakarta.annotation.Nullable
    public SourceResponseOrganization getOrganization() {
        return this.organization;
    }
    /**
     * Gets the organizationExcludedStates property value. Read-only intake exclusions inherited from the organization that owns this source.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getOrganizationExcludedStates() {
        return this.organizationExcludedStates;
    }
    /**
     * Gets the requiresTrustedForm property value. Indicates whether leads from this source must include a TrustedForm or Leadping Consent certificate for consent proof.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequiresTrustedForm() {
        return this.requiresTrustedForm;
    }
    /**
     * Gets the user property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @return a {@link SourceResponseUser}
     */
    @jakarta.annotation.Nullable
    public SourceResponseUser getUser() {
        return this.user;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("apiKeyPreview", this.getApiKeyPreview());
        writer.writeOffsetDateTimeValue("apiKeyRotatedAt", this.getApiKeyRotatedAt());
        writer.writeBooleanValue("automaticConsentValidation", this.getAutomaticConsentValidation());
        writer.writeBooleanValue("automaticPhoneLookup", this.getAutomaticPhoneLookup());
        writer.writeBooleanValue("complianceApproved", this.getComplianceApproved());
        writer.writeDoubleValue("costPerLead", this.getCostPerLead());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("createdByUser", this.getCreatedByUser());
        writer.writeStringValue("createdByUserEmail", this.getCreatedByUserEmail());
        writer.writeIntegerValue("dailyLeadLimit", this.getDailyLeadLimit());
        writer.writeCollectionOfPrimitiveValues("defaultTagIds", this.getDefaultTagIds());
        writer.writeCollectionOfObjectValues("defaultTags", this.getDefaultTags());
        writer.writeStringValue("description", this.getDescription());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeCollectionOfPrimitiveValues("excludedStates", this.getExcludedStates());
        writer.writeOffsetDateTimeValue("firstLeadReceivedAt", this.getFirstLeadReceivedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isDemo", this.getIsDemo());
        writer.writeOffsetDateTimeValue("lastLeadReceivedAt", this.getLastLeadReceivedAt());
        writer.writeStringValue("marketId", this.getMarketId());
        writer.writeOffsetDateTimeValue("modifiedAt", this.getModifiedAt());
        writer.writeObjectValue("modifiedByUser", this.getModifiedByUser());
        writer.writeStringValue("name", this.getName());
        writer.writeBooleanValue("normalizeIncomingData", this.getNormalizeIncomingData());
        writer.writeObjectValue("organization", this.getOrganization());
        writer.writeCollectionOfPrimitiveValues("organizationExcludedStates", this.getOrganizationExcludedStates());
        writer.writeBooleanValue("requiresTrustedForm", this.getRequiresTrustedForm());
        writer.writeObjectValue("user", this.getUser());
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
     * Sets the apiKeyPreview property value. Masked preview of the source API key for compact display.
     * @param value Value to set for the apiKeyPreview property.
     */
    public void setApiKeyPreview(@jakarta.annotation.Nullable final String value) {
        this.apiKeyPreview = value;
    }
    /**
     * Sets the apiKeyRotatedAt property value. UTC timestamp when the source credential was most recently rotated.
     * @param value Value to set for the apiKeyRotatedAt property.
     */
    public void setApiKeyRotatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.apiKeyRotatedAt = value;
    }
    /**
     * Sets the automaticConsentValidation property value. Whether to validate consent certificates during intake. Skipped validation leaves consent unverified.
     * @param value Value to set for the automaticConsentValidation property.
     */
    public void setAutomaticConsentValidation(@jakarta.annotation.Nullable final Boolean value) {
        this.automaticConsentValidation = value;
    }
    /**
     * Sets the automaticPhoneLookup property value. Whether to look up lead phone numbers during intake. When disabled, lookup is required before calling or texting.
     * @param value Value to set for the automaticPhoneLookup property.
     */
    public void setAutomaticPhoneLookup(@jakarta.annotation.Nullable final Boolean value) {
        this.automaticPhoneLookup = value;
    }
    /**
     * Sets the complianceApproved property value. Indicates whether the organization or sender passed compliance review.
     * @param value Value to set for the complianceApproved property.
     */
    public void setComplianceApproved(@jakarta.annotation.Nullable final Boolean value) {
        this.complianceApproved = value;
    }
    /**
     * Sets the costPerLead property value. Configured cost charged when this source creates a billable lead.
     * @param value Value to set for the costPerLead property.
     */
    public void setCostPerLead(@jakarta.annotation.Nullable final Double value) {
        this.costPerLead = value;
    }
    /**
     * Sets the createdAt property value. UTC timestamp when the resource was created.
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdByUser property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @param value Value to set for the createdByUser property.
     */
    public void setCreatedByUser(@jakarta.annotation.Nullable final SourceResponseCreatedByUser value) {
        this.createdByUser = value;
    }
    /**
     * Sets the createdByUserEmail property value. Email used to resolve the creator&apos;s avatar.
     * @param value Value to set for the createdByUserEmail property.
     */
    public void setCreatedByUserEmail(@jakarta.annotation.Nullable final String value) {
        this.createdByUserEmail = value;
    }
    /**
     * Sets the dailyLeadLimit property value. Maximum new leads accepted per UTC day. Null means unlimited; zero pauses intake.
     * @param value Value to set for the dailyLeadLimit property.
     */
    public void setDailyLeadLimit(@jakarta.annotation.Nullable final Integer value) {
        this.dailyLeadLimit = value;
    }
    /**
     * Sets the defaultTagIds property value. Tag IDs automatically assigned to leads created by this source.
     * @param value Value to set for the defaultTagIds property.
     */
    public void setDefaultTagIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.defaultTagIds = value;
    }
    /**
     * Sets the defaultTags property value. Default tag summaries automatically applied to leads from this source.
     * @param value Value to set for the defaultTags property.
     */
    public void setDefaultTags(@jakarta.annotation.Nullable final java.util.List<TagSummary> value) {
        this.defaultTags = value;
    }
    /**
     * Sets the description property value. Human-readable description that explains this lead source response to API users.
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the enabled property value. Indicates whether this lead source response is active and available in the Leadping API.
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the excludedStates property value. US contact-address states rejected during source intake.
     * @param value Value to set for the excludedStates property.
     */
    public void setExcludedStates(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.excludedStates = value;
    }
    /**
     * Sets the firstLeadReceivedAt property value. UTC timestamp when this source first delivered a lead to Leadping.
     * @param value Value to set for the firstLeadReceivedAt property.
     */
    public void setFirstLeadReceivedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.firstLeadReceivedAt = value;
    }
    /**
     * Sets the id property value. Stable unique identifier of the resource.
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
     * Sets the lastLeadReceivedAt property value. UTC timestamp when this source most recently delivered a lead to Leadping.
     * @param value Value to set for the lastLeadReceivedAt property.
     */
    public void setLastLeadReceivedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastLeadReceivedAt = value;
    }
    /**
     * Sets the marketId property value. Destination market for new submissions when attached.
     * @param value Value to set for the marketId property.
     */
    public void setMarketId(@jakarta.annotation.Nullable final String value) {
        this.marketId = value;
    }
    /**
     * Sets the modifiedAt property value. UTC timestamp when the resource was last modified, or null when it has not been updated.
     * @param value Value to set for the modifiedAt property.
     */
    public void setModifiedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.modifiedAt = value;
    }
    /**
     * Sets the modifiedByUser property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @param value Value to set for the modifiedByUser property.
     */
    public void setModifiedByUser(@jakarta.annotation.Nullable final SourceResponseModifiedByUser value) {
        this.modifiedByUser = value;
    }
    /**
     * Sets the name property value. Human-readable display name of the resource.
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the normalizeIncomingData property value. Whether to normalize capitalization in incoming lead names and cities.
     * @param value Value to set for the normalizeIncomingData property.
     */
    public void setNormalizeIncomingData(@jakarta.annotation.Nullable final Boolean value) {
        this.normalizeIncomingData = value;
    }
    /**
     * Sets the organization property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @param value Value to set for the organization property.
     */
    public void setOrganization(@jakarta.annotation.Nullable final SourceResponseOrganization value) {
        this.organization = value;
    }
    /**
     * Sets the organizationExcludedStates property value. Read-only intake exclusions inherited from the organization that owns this source.
     * @param value Value to set for the organizationExcludedStates property.
     */
    public void setOrganizationExcludedStates(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.organizationExcludedStates = value;
    }
    /**
     * Sets the requiresTrustedForm property value. Indicates whether leads from this source must include a TrustedForm or Leadping Consent certificate for consent proof.
     * @param value Value to set for the requiresTrustedForm property.
     */
    public void setRequiresTrustedForm(@jakarta.annotation.Nullable final Boolean value) {
        this.requiresTrustedForm = value;
    }
    /**
     * Sets the user property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @param value Value to set for the user property.
     */
    public void setUser(@jakarta.annotation.Nullable final SourceResponseUser value) {
        this.user = value;
    }
}
