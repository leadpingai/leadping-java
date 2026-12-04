package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Defines the fields clients can send when working with lead source.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SourceRequest implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Whether to validate consent certificates during intake. Skipped validation leaves consent unverified.
     */
    private Boolean automaticConsentValidation;
    /**
     * Whether to look up lead phone numbers during intake. When disabled, lookup is required before calling or texting.
     */
    private Boolean automaticPhoneLookup;
    /**
     * Maximum new leads accepted per UTC day. Null means unlimited; zero pauses intake.
     */
    private Integer dailyLeadLimit;
    /**
     * Tag IDs automatically assigned to leads created by this source.
     */
    private java.util.List<String> defaultTagIds;
    /**
     * Tag names automatically assigned to leads created by this source.
     */
    private java.util.List<String> defaultTagNames;
    /**
     * Human-readable description that explains this lead source request to API users.
     */
    private String description;
    /**
     * US contact-address states rejected during source intake.
     */
    private java.util.List<String> excludedStates;
    /**
     * Human-readable source name.
     */
    private String name;
    /**
     * Whether to normalize capitalization in incoming lead names and cities.
     */
    private Boolean normalizeIncomingData;
    /**
     * Indicates whether leads from this source must include a TrustedForm or Leadping Consent certificate for consent proof.
     */
    private Boolean requiresTrustedForm;
    /**
     * Instantiates a new {@link SourceRequest} and sets the default values.
     */
    public SourceRequest() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SourceRequest}
     */
    @jakarta.annotation.Nonnull
    public static SourceRequest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SourceRequest();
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
     * Gets the defaultTagNames property value. Tag names automatically assigned to leads created by this source.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getDefaultTagNames() {
        return this.defaultTagNames;
    }
    /**
     * Gets the description property value. Human-readable description that explains this lead source request to API users.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("automaticConsentValidation", (n) -> { this.setAutomaticConsentValidation(n.getBooleanValue()); });
        deserializerMap.put("automaticPhoneLookup", (n) -> { this.setAutomaticPhoneLookup(n.getBooleanValue()); });
        deserializerMap.put("dailyLeadLimit", (n) -> { this.setDailyLeadLimit(n.getIntegerValue()); });
        deserializerMap.put("defaultTagIds", (n) -> { this.setDefaultTagIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("defaultTagNames", (n) -> { this.setDefaultTagNames(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("excludedStates", (n) -> { this.setExcludedStates(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("normalizeIncomingData", (n) -> { this.setNormalizeIncomingData(n.getBooleanValue()); });
        deserializerMap.put("requiresTrustedForm", (n) -> { this.setRequiresTrustedForm(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the name property value. Human-readable source name.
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
     * Gets the requiresTrustedForm property value. Indicates whether leads from this source must include a TrustedForm or Leadping Consent certificate for consent proof.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequiresTrustedForm() {
        return this.requiresTrustedForm;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("automaticConsentValidation", this.getAutomaticConsentValidation());
        writer.writeBooleanValue("automaticPhoneLookup", this.getAutomaticPhoneLookup());
        writer.writeIntegerValue("dailyLeadLimit", this.getDailyLeadLimit());
        writer.writeCollectionOfPrimitiveValues("defaultTagIds", this.getDefaultTagIds());
        writer.writeCollectionOfPrimitiveValues("defaultTagNames", this.getDefaultTagNames());
        writer.writeStringValue("description", this.getDescription());
        writer.writeCollectionOfPrimitiveValues("excludedStates", this.getExcludedStates());
        writer.writeStringValue("name", this.getName());
        writer.writeBooleanValue("normalizeIncomingData", this.getNormalizeIncomingData());
        writer.writeBooleanValue("requiresTrustedForm", this.getRequiresTrustedForm());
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
     * Sets the defaultTagNames property value. Tag names automatically assigned to leads created by this source.
     * @param value Value to set for the defaultTagNames property.
     */
    public void setDefaultTagNames(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.defaultTagNames = value;
    }
    /**
     * Sets the description property value. Human-readable description that explains this lead source request to API users.
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the excludedStates property value. US contact-address states rejected during source intake.
     * @param value Value to set for the excludedStates property.
     */
    public void setExcludedStates(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.excludedStates = value;
    }
    /**
     * Sets the name property value. Human-readable source name.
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
     * Sets the requiresTrustedForm property value. Indicates whether leads from this source must include a TrustedForm or Leadping Consent certificate for consent proof.
     * @param value Value to set for the requiresTrustedForm property.
     */
    public void setRequiresTrustedForm(@jakarta.annotation.Nullable final Boolean value) {
        this.requiresTrustedForm = value;
    }
}
