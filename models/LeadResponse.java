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
 * Lead contact details, source attribution and current workflow status.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LeadResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * UTC timestamp when this record was archived.
     */
    private OffsetDateTime archivedAt;
    /**
     * User ID of the person who archived this record.
     */
    private String archivedByUserId;
    /**
     * Optional note explaining why the lead was archived.
     */
    private String archiveNote;
    /**
     * Defines why a lead was removed from the active working pipeline.
     */
    private Integer archiveReason;
    /**
     * Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     */
    private LeadResponseAssignedTo assignedTo;
    /**
     * Leadping user currently responsible for this lead, or null when it is in the unassigned queue.
     */
    private String assignedToUserId;
    /**
     * Names of the distinct automations in which this lead is currently enrolled.
     */
    private java.util.List<String> automationNames;
    /**
     * Business information for the company represented by a lead contact.
     */
    private LeadResponseCompany company;
    /**
     * Public Leadping API schema for lead contact profile data.
     */
    private LeadContact contact;
    /**
     * Preferred contact language, channel, and callback windows; does not grant consent.
     */
    private LeadResponseContactPreferences contactPreferences;
    /**
     * UTC timestamp when the resource was created.
     */
    private OffsetDateTime createdAt;
    /**
     * Summary schema for Leadping API current lead status change summary data used in dashboards and reports.
     */
    private LeadResponseCurrentLeadStatus currentLeadStatus;
    /**
     * Industry-specific JSON scalar or scalar-array answers; keys are stable field identifiers.
     */
    private LeadResponseCustomFields customFields;
    /**
     * UTC timestamp when this lead was soft deleted.
     */
    private OffsetDateTime deletedAt;
    /**
     * User ID of the person who soft deleted this lead.
     */
    private String deletedByUserId;
    /**
     * Whether the lead is enabled.
     */
    private Boolean enabled;
    /**
     * Whether a platform admin approved source consent specifically for this lead and phone.
     */
    private Boolean hasAdminSourceConsent;
    /**
     * Whether the uploader attested to automated quote texts for this phone.
     */
    private Boolean hasFileAttestation;
    /**
     * Whether the source provides consent for manual quote calls and manual or automated quote texts to this recipient.
     */
    private Boolean hasSourceSmsConsent;
    /**
     * Stable unique identifier of the resource.
     */
    private String id;
    /**
     * Details of the service or purchase requested by a lead.
     */
    private LeadResponseInquiry inquiry;
    /**
     * Indicates whether the lead has been archived in Leadping.
     */
    private Boolean isArchived;
    /**
     * Whether this record belongs to demo data.
     */
    private Boolean isDemo;
    /**
     * Public Leadping API schema for lead attribution metadata data.
     */
    private LeadMetadata metadata;
    /**
     * UTC timestamp when the resource was last modified, or null when it has not been updated.
     */
    private OffsetDateTime modifiedAt;
    /**
     * Describes Leadping&apos;s canonical identity for a phone number, including normalization, carrier, line type, reputation, and lookup history.
     */
    private LeadResponsePhoneIdentity phoneIdentity;
    /**
     * An intake match. Earlier lead details are supplied only when visible to the viewer.
     */
    private LeadResponsePossibleDuplicate possibleDuplicate;
    /**
     * Defines the asynchronous verification and enrichment lifecycle for a lead.
     */
    private LeadResponseProcessingStatus processingStatus;
    /**
     * UTC timestamp when the processing stage last changed.
     */
    private OffsetDateTime processingStatusChangedAt;
    /**
     * Explanation when asynchronous lead processing is blocked or fails.
     */
    private String processingStatusReason;
    /**
     * Public Leadping API schema for lead demographic profile data.
     */
    private LeadResponseProfile profile;
    /**
     * Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     */
    private LeadResponseServiceAddress serviceAddress;
    /**
     * Tags currently attached to this lead, source, or record.
     */
    private java.util.List<TagSummary> tags;
    /**
     * Instantiates a new {@link LeadResponse} and sets the default values.
     */
    public LeadResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LeadResponse}
     */
    @jakarta.annotation.Nonnull
    public static LeadResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LeadResponse();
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
     * Gets the archivedAt property value. UTC timestamp when this record was archived.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getArchivedAt() {
        return this.archivedAt;
    }
    /**
     * Gets the archivedByUserId property value. User ID of the person who archived this record.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getArchivedByUserId() {
        return this.archivedByUserId;
    }
    /**
     * Gets the archiveNote property value. Optional note explaining why the lead was archived.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getArchiveNote() {
        return this.archiveNote;
    }
    /**
     * Gets the archiveReason property value. Defines why a lead was removed from the active working pipeline.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getArchiveReason() {
        return this.archiveReason;
    }
    /**
     * Gets the assignedTo property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @return a {@link LeadResponseAssignedTo}
     */
    @jakarta.annotation.Nullable
    public LeadResponseAssignedTo getAssignedTo() {
        return this.assignedTo;
    }
    /**
     * Gets the assignedToUserId property value. Leadping user currently responsible for this lead, or null when it is in the unassigned queue.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAssignedToUserId() {
        return this.assignedToUserId;
    }
    /**
     * Gets the automationNames property value. Names of the distinct automations in which this lead is currently enrolled.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAutomationNames() {
        return this.automationNames;
    }
    /**
     * Gets the company property value. Business information for the company represented by a lead contact.
     * @return a {@link LeadResponseCompany}
     */
    @jakarta.annotation.Nullable
    public LeadResponseCompany getCompany() {
        return this.company;
    }
    /**
     * Gets the contact property value. Public Leadping API schema for lead contact profile data.
     * @return a {@link LeadContact}
     */
    @jakarta.annotation.Nullable
    public LeadContact getContact() {
        return this.contact;
    }
    /**
     * Gets the contactPreferences property value. Preferred contact language, channel, and callback windows; does not grant consent.
     * @return a {@link LeadResponseContactPreferences}
     */
    @jakarta.annotation.Nullable
    public LeadResponseContactPreferences getContactPreferences() {
        return this.contactPreferences;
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
     * Gets the currentLeadStatus property value. Summary schema for Leadping API current lead status change summary data used in dashboards and reports.
     * @return a {@link LeadResponseCurrentLeadStatus}
     */
    @jakarta.annotation.Nullable
    public LeadResponseCurrentLeadStatus getCurrentLeadStatus() {
        return this.currentLeadStatus;
    }
    /**
     * Gets the customFields property value. Industry-specific JSON scalar or scalar-array answers; keys are stable field identifiers.
     * @return a {@link LeadResponseCustomFields}
     */
    @jakarta.annotation.Nullable
    public LeadResponseCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the deletedAt property value. UTC timestamp when this lead was soft deleted.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDeletedAt() {
        return this.deletedAt;
    }
    /**
     * Gets the deletedByUserId property value. User ID of the person who soft deleted this lead.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDeletedByUserId() {
        return this.deletedByUserId;
    }
    /**
     * Gets the enabled property value. Whether the lead is enabled.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(33);
        deserializerMap.put("archivedAt", (n) -> { this.setArchivedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("archivedByUserId", (n) -> { this.setArchivedByUserId(n.getStringValue()); });
        deserializerMap.put("archiveNote", (n) -> { this.setArchiveNote(n.getStringValue()); });
        deserializerMap.put("archiveReason", (n) -> { this.setArchiveReason(n.getIntegerValue()); });
        deserializerMap.put("assignedTo", (n) -> { this.setAssignedTo(n.getObjectValue(LeadResponseAssignedTo::createFromDiscriminatorValue)); });
        deserializerMap.put("assignedToUserId", (n) -> { this.setAssignedToUserId(n.getStringValue()); });
        deserializerMap.put("automationNames", (n) -> { this.setAutomationNames(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("company", (n) -> { this.setCompany(n.getObjectValue(LeadResponseCompany::createFromDiscriminatorValue)); });
        deserializerMap.put("contact", (n) -> { this.setContact(n.getObjectValue(LeadContact::createFromDiscriminatorValue)); });
        deserializerMap.put("contactPreferences", (n) -> { this.setContactPreferences(n.getObjectValue(LeadResponseContactPreferences::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currentLeadStatus", (n) -> { this.setCurrentLeadStatus(n.getObjectValue(LeadResponseCurrentLeadStatus::createFromDiscriminatorValue)); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(LeadResponseCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("deletedAt", (n) -> { this.setDeletedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("deletedByUserId", (n) -> { this.setDeletedByUserId(n.getStringValue()); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("hasAdminSourceConsent", (n) -> { this.setHasAdminSourceConsent(n.getBooleanValue()); });
        deserializerMap.put("hasFileAttestation", (n) -> { this.setHasFileAttestation(n.getBooleanValue()); });
        deserializerMap.put("hasSourceSmsConsent", (n) -> { this.setHasSourceSmsConsent(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("inquiry", (n) -> { this.setInquiry(n.getObjectValue(LeadResponseInquiry::createFromDiscriminatorValue)); });
        deserializerMap.put("isArchived", (n) -> { this.setIsArchived(n.getBooleanValue()); });
        deserializerMap.put("isDemo", (n) -> { this.setIsDemo(n.getBooleanValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(LeadMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("modifiedAt", (n) -> { this.setModifiedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("phoneIdentity", (n) -> { this.setPhoneIdentity(n.getObjectValue(LeadResponsePhoneIdentity::createFromDiscriminatorValue)); });
        deserializerMap.put("possibleDuplicate", (n) -> { this.setPossibleDuplicate(n.getObjectValue(LeadResponsePossibleDuplicate::createFromDiscriminatorValue)); });
        deserializerMap.put("processingStatus", (n) -> { this.setProcessingStatus(n.getEnumValue(LeadResponseProcessingStatus::forValue)); });
        deserializerMap.put("processingStatusChangedAt", (n) -> { this.setProcessingStatusChangedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("processingStatusReason", (n) -> { this.setProcessingStatusReason(n.getStringValue()); });
        deserializerMap.put("profile", (n) -> { this.setProfile(n.getObjectValue(LeadResponseProfile::createFromDiscriminatorValue)); });
        deserializerMap.put("serviceAddress", (n) -> { this.setServiceAddress(n.getObjectValue(LeadResponseServiceAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("tags", (n) -> { this.setTags(n.getCollectionOfObjectValues(TagSummary::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the hasAdminSourceConsent property value. Whether a platform admin approved source consent specifically for this lead and phone.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasAdminSourceConsent() {
        return this.hasAdminSourceConsent;
    }
    /**
     * Gets the hasFileAttestation property value. Whether the uploader attested to automated quote texts for this phone.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasFileAttestation() {
        return this.hasFileAttestation;
    }
    /**
     * Gets the hasSourceSmsConsent property value. Whether the source provides consent for manual quote calls and manual or automated quote texts to this recipient.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasSourceSmsConsent() {
        return this.hasSourceSmsConsent;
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
     * Gets the inquiry property value. Details of the service or purchase requested by a lead.
     * @return a {@link LeadResponseInquiry}
     */
    @jakarta.annotation.Nullable
    public LeadResponseInquiry getInquiry() {
        return this.inquiry;
    }
    /**
     * Gets the isArchived property value. Indicates whether the lead has been archived in Leadping.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsArchived() {
        return this.isArchived;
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
     * Gets the metadata property value. Public Leadping API schema for lead attribution metadata data.
     * @return a {@link LeadMetadata}
     */
    @jakarta.annotation.Nullable
    public LeadMetadata getMetadata() {
        return this.metadata;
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
     * Gets the phoneIdentity property value. Describes Leadping&apos;s canonical identity for a phone number, including normalization, carrier, line type, reputation, and lookup history.
     * @return a {@link LeadResponsePhoneIdentity}
     */
    @jakarta.annotation.Nullable
    public LeadResponsePhoneIdentity getPhoneIdentity() {
        return this.phoneIdentity;
    }
    /**
     * Gets the possibleDuplicate property value. An intake match. Earlier lead details are supplied only when visible to the viewer.
     * @return a {@link LeadResponsePossibleDuplicate}
     */
    @jakarta.annotation.Nullable
    public LeadResponsePossibleDuplicate getPossibleDuplicate() {
        return this.possibleDuplicate;
    }
    /**
     * Gets the processingStatus property value. Defines the asynchronous verification and enrichment lifecycle for a lead.
     * @return a {@link LeadResponseProcessingStatus}
     */
    @jakarta.annotation.Nullable
    public LeadResponseProcessingStatus getProcessingStatus() {
        return this.processingStatus;
    }
    /**
     * Gets the processingStatusChangedAt property value. UTC timestamp when the processing stage last changed.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getProcessingStatusChangedAt() {
        return this.processingStatusChangedAt;
    }
    /**
     * Gets the processingStatusReason property value. Explanation when asynchronous lead processing is blocked or fails.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProcessingStatusReason() {
        return this.processingStatusReason;
    }
    /**
     * Gets the profile property value. Public Leadping API schema for lead demographic profile data.
     * @return a {@link LeadResponseProfile}
     */
    @jakarta.annotation.Nullable
    public LeadResponseProfile getProfile() {
        return this.profile;
    }
    /**
     * Gets the serviceAddress property value. Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     * @return a {@link LeadResponseServiceAddress}
     */
    @jakarta.annotation.Nullable
    public LeadResponseServiceAddress getServiceAddress() {
        return this.serviceAddress;
    }
    /**
     * Gets the tags property value. Tags currently attached to this lead, source, or record.
     * @return a {@link java.util.List<TagSummary>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TagSummary> getTags() {
        return this.tags;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("archivedAt", this.getArchivedAt());
        writer.writeStringValue("archivedByUserId", this.getArchivedByUserId());
        writer.writeStringValue("archiveNote", this.getArchiveNote());
        writer.writeIntegerValue("archiveReason", this.getArchiveReason());
        writer.writeObjectValue("assignedTo", this.getAssignedTo());
        writer.writeStringValue("assignedToUserId", this.getAssignedToUserId());
        writer.writeCollectionOfPrimitiveValues("automationNames", this.getAutomationNames());
        writer.writeObjectValue("company", this.getCompany());
        writer.writeObjectValue("contact", this.getContact());
        writer.writeObjectValue("contactPreferences", this.getContactPreferences());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("currentLeadStatus", this.getCurrentLeadStatus());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeOffsetDateTimeValue("deletedAt", this.getDeletedAt());
        writer.writeStringValue("deletedByUserId", this.getDeletedByUserId());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeBooleanValue("hasAdminSourceConsent", this.getHasAdminSourceConsent());
        writer.writeBooleanValue("hasFileAttestation", this.getHasFileAttestation());
        writer.writeBooleanValue("hasSourceSmsConsent", this.getHasSourceSmsConsent());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("inquiry", this.getInquiry());
        writer.writeBooleanValue("isArchived", this.getIsArchived());
        writer.writeBooleanValue("isDemo", this.getIsDemo());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeOffsetDateTimeValue("modifiedAt", this.getModifiedAt());
        writer.writeObjectValue("phoneIdentity", this.getPhoneIdentity());
        writer.writeObjectValue("possibleDuplicate", this.getPossibleDuplicate());
        writer.writeEnumValue("processingStatus", this.getProcessingStatus());
        writer.writeOffsetDateTimeValue("processingStatusChangedAt", this.getProcessingStatusChangedAt());
        writer.writeStringValue("processingStatusReason", this.getProcessingStatusReason());
        writer.writeObjectValue("profile", this.getProfile());
        writer.writeObjectValue("serviceAddress", this.getServiceAddress());
        writer.writeCollectionOfObjectValues("tags", this.getTags());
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
     * Sets the archivedAt property value. UTC timestamp when this record was archived.
     * @param value Value to set for the archivedAt property.
     */
    public void setArchivedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.archivedAt = value;
    }
    /**
     * Sets the archivedByUserId property value. User ID of the person who archived this record.
     * @param value Value to set for the archivedByUserId property.
     */
    public void setArchivedByUserId(@jakarta.annotation.Nullable final String value) {
        this.archivedByUserId = value;
    }
    /**
     * Sets the archiveNote property value. Optional note explaining why the lead was archived.
     * @param value Value to set for the archiveNote property.
     */
    public void setArchiveNote(@jakarta.annotation.Nullable final String value) {
        this.archiveNote = value;
    }
    /**
     * Sets the archiveReason property value. Defines why a lead was removed from the active working pipeline.
     * @param value Value to set for the archiveReason property.
     */
    public void setArchiveReason(@jakarta.annotation.Nullable final Integer value) {
        this.archiveReason = value;
    }
    /**
     * Sets the assignedTo property value. Provides a compact API reference to another resource using its stable identifier and human-readable display name.
     * @param value Value to set for the assignedTo property.
     */
    public void setAssignedTo(@jakarta.annotation.Nullable final LeadResponseAssignedTo value) {
        this.assignedTo = value;
    }
    /**
     * Sets the assignedToUserId property value. Leadping user currently responsible for this lead, or null when it is in the unassigned queue.
     * @param value Value to set for the assignedToUserId property.
     */
    public void setAssignedToUserId(@jakarta.annotation.Nullable final String value) {
        this.assignedToUserId = value;
    }
    /**
     * Sets the automationNames property value. Names of the distinct automations in which this lead is currently enrolled.
     * @param value Value to set for the automationNames property.
     */
    public void setAutomationNames(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.automationNames = value;
    }
    /**
     * Sets the company property value. Business information for the company represented by a lead contact.
     * @param value Value to set for the company property.
     */
    public void setCompany(@jakarta.annotation.Nullable final LeadResponseCompany value) {
        this.company = value;
    }
    /**
     * Sets the contact property value. Public Leadping API schema for lead contact profile data.
     * @param value Value to set for the contact property.
     */
    public void setContact(@jakarta.annotation.Nullable final LeadContact value) {
        this.contact = value;
    }
    /**
     * Sets the contactPreferences property value. Preferred contact language, channel, and callback windows; does not grant consent.
     * @param value Value to set for the contactPreferences property.
     */
    public void setContactPreferences(@jakarta.annotation.Nullable final LeadResponseContactPreferences value) {
        this.contactPreferences = value;
    }
    /**
     * Sets the createdAt property value. UTC timestamp when the resource was created.
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the currentLeadStatus property value. Summary schema for Leadping API current lead status change summary data used in dashboards and reports.
     * @param value Value to set for the currentLeadStatus property.
     */
    public void setCurrentLeadStatus(@jakarta.annotation.Nullable final LeadResponseCurrentLeadStatus value) {
        this.currentLeadStatus = value;
    }
    /**
     * Sets the customFields property value. Industry-specific JSON scalar or scalar-array answers; keys are stable field identifiers.
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final LeadResponseCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the deletedAt property value. UTC timestamp when this lead was soft deleted.
     * @param value Value to set for the deletedAt property.
     */
    public void setDeletedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.deletedAt = value;
    }
    /**
     * Sets the deletedByUserId property value. User ID of the person who soft deleted this lead.
     * @param value Value to set for the deletedByUserId property.
     */
    public void setDeletedByUserId(@jakarta.annotation.Nullable final String value) {
        this.deletedByUserId = value;
    }
    /**
     * Sets the enabled property value. Whether the lead is enabled.
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the hasAdminSourceConsent property value. Whether a platform admin approved source consent specifically for this lead and phone.
     * @param value Value to set for the hasAdminSourceConsent property.
     */
    public void setHasAdminSourceConsent(@jakarta.annotation.Nullable final Boolean value) {
        this.hasAdminSourceConsent = value;
    }
    /**
     * Sets the hasFileAttestation property value. Whether the uploader attested to automated quote texts for this phone.
     * @param value Value to set for the hasFileAttestation property.
     */
    public void setHasFileAttestation(@jakarta.annotation.Nullable final Boolean value) {
        this.hasFileAttestation = value;
    }
    /**
     * Sets the hasSourceSmsConsent property value. Whether the source provides consent for manual quote calls and manual or automated quote texts to this recipient.
     * @param value Value to set for the hasSourceSmsConsent property.
     */
    public void setHasSourceSmsConsent(@jakarta.annotation.Nullable final Boolean value) {
        this.hasSourceSmsConsent = value;
    }
    /**
     * Sets the id property value. Stable unique identifier of the resource.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the inquiry property value. Details of the service or purchase requested by a lead.
     * @param value Value to set for the inquiry property.
     */
    public void setInquiry(@jakarta.annotation.Nullable final LeadResponseInquiry value) {
        this.inquiry = value;
    }
    /**
     * Sets the isArchived property value. Indicates whether the lead has been archived in Leadping.
     * @param value Value to set for the isArchived property.
     */
    public void setIsArchived(@jakarta.annotation.Nullable final Boolean value) {
        this.isArchived = value;
    }
    /**
     * Sets the isDemo property value. Whether this record belongs to demo data.
     * @param value Value to set for the isDemo property.
     */
    public void setIsDemo(@jakarta.annotation.Nullable final Boolean value) {
        this.isDemo = value;
    }
    /**
     * Sets the metadata property value. Public Leadping API schema for lead attribution metadata data.
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final LeadMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the modifiedAt property value. UTC timestamp when the resource was last modified, or null when it has not been updated.
     * @param value Value to set for the modifiedAt property.
     */
    public void setModifiedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.modifiedAt = value;
    }
    /**
     * Sets the phoneIdentity property value. Describes Leadping&apos;s canonical identity for a phone number, including normalization, carrier, line type, reputation, and lookup history.
     * @param value Value to set for the phoneIdentity property.
     */
    public void setPhoneIdentity(@jakarta.annotation.Nullable final LeadResponsePhoneIdentity value) {
        this.phoneIdentity = value;
    }
    /**
     * Sets the possibleDuplicate property value. An intake match. Earlier lead details are supplied only when visible to the viewer.
     * @param value Value to set for the possibleDuplicate property.
     */
    public void setPossibleDuplicate(@jakarta.annotation.Nullable final LeadResponsePossibleDuplicate value) {
        this.possibleDuplicate = value;
    }
    /**
     * Sets the processingStatus property value. Defines the asynchronous verification and enrichment lifecycle for a lead.
     * @param value Value to set for the processingStatus property.
     */
    public void setProcessingStatus(@jakarta.annotation.Nullable final LeadResponseProcessingStatus value) {
        this.processingStatus = value;
    }
    /**
     * Sets the processingStatusChangedAt property value. UTC timestamp when the processing stage last changed.
     * @param value Value to set for the processingStatusChangedAt property.
     */
    public void setProcessingStatusChangedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.processingStatusChangedAt = value;
    }
    /**
     * Sets the processingStatusReason property value. Explanation when asynchronous lead processing is blocked or fails.
     * @param value Value to set for the processingStatusReason property.
     */
    public void setProcessingStatusReason(@jakarta.annotation.Nullable final String value) {
        this.processingStatusReason = value;
    }
    /**
     * Sets the profile property value. Public Leadping API schema for lead demographic profile data.
     * @param value Value to set for the profile property.
     */
    public void setProfile(@jakarta.annotation.Nullable final LeadResponseProfile value) {
        this.profile = value;
    }
    /**
     * Sets the serviceAddress property value. Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     * @param value Value to set for the serviceAddress property.
     */
    public void setServiceAddress(@jakarta.annotation.Nullable final LeadResponseServiceAddress value) {
        this.serviceAddress = value;
    }
    /**
     * Sets the tags property value. Tags currently attached to this lead, source, or record.
     * @param value Value to set for the tags property.
     */
    public void setTags(@jakarta.annotation.Nullable final java.util.List<TagSummary> value) {
        this.tags = value;
    }
}
