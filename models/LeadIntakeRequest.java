package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Defines the fields clients can send when working with lead intake.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LeadIntakeRequest implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * First street address line submitted by the lead intake source.
     */
    private String address1;
    /**
     * Second street address line submitted by the lead intake source.
     */
    private String address2;
    /**
     * Lead birth date used for demographic matching and insurance intake workflows.
     */
    private LocalDate birthDate;
    /**
     * Original source capture timestamp.
     */
    private OffsetDateTime capturedAt;
    /**
     * Original visitor IP as reported by the source.
     */
    private String captureIpAddress;
    /**
     * Original visitor user agent as reported by the source.
     */
    private String captureUserAgent;
    /**
     * City for the lead or organization postal address.
     */
    private String city;
    /**
     * Business information for the company represented by a lead contact.
     */
    private LeadIntakeRequestCompany company;
    /**
     * Explicitly attests to SMS consent when consentCertificateType is Other. Allows manual calls and texts only.
     */
    private Boolean consentAttested;
    /**
     * The provider responsible for a lead&apos;s consent certificate.
     */
    private LeadIntakeRequestConsentCertificateType consentCertificateType;
    /**
     * Certificate URL used as proof of consumer consent.
     */
    private String consentCertificateUrl;
    /**
     * Preferred contact language, channel, and callback windows; does not grant consent.
     */
    private LeadIntakeRequestContactPreferences contactPreferences;
    /**
     * ISO 3166-1 alpha-2 contact address country code.
     */
    private String country;
    /**
     * ISO 4217 acquisition price currency.
     */
    private String currency;
    /**
     * Industry-specific JSON scalar or scalar-array answers; keys are stable field identifiers.
     */
    private LeadIntakeRequestCustomFields customFields;
    /**
     * Lead date of birth supplied by intake sources and normalized into the lead profile.
     */
    private LocalDate dateOfBirth;
    /**
     * Alias for price. When both are supplied, their amounts must agree.
     */
    private Double directPostPrice;
    /**
     * Email address for the person represented by this lead intake request.
     */
    private String email;
    /**
     * External system identifier used to reconcile this lead intake request across integrations.
     */
    private String externalId;
    /**
     * First name of the lead, user, or contact represented by this lead intake request.
     */
    private String firstName;
    /**
     * Lead gender supplied by intake sources and normalized when possible.
     */
    private String gender;
    /**
     * Stable delivery key reused when retrying the same lead submission to this source.
     */
    private String idempotencyKey;
    /**
     * Details of the service or purchase requested by a lead.
     */
    private LeadIntakeRequestInquiry inquiry;
    /**
     * Landing page URL where the lead submitted their information.
     */
    private String landingPage;
    /**
     * Last name of the lead, user, or contact represented by this lead intake request.
     */
    private String lastName;
    /**
     * Contact phone number. Use E.164 with a leading + for international numbers.
     */
    private String phone;
    /**
     * Source-provided phone type, such as mobile, landline, or VoIP, used during lead intake normalization.
     */
    private String phoneType;
    /**
     * Postal code for the lead or organization address.
     */
    private String postalCode;
    /**
     * Lead price or transaction price supplied to the Leadping API.
     */
    private Double price;
    /**
     * Product or offer associated with the lead or source.
     */
    private String product;
    /**
     * Public Leadping API schema for lead demographic profile data.
     */
    private LeadIntakeRequestProfile profile;
    /**
     * Publisher identifier.
     */
    private String pubId;
    /**
     * Referring page or traffic source that sent the lead into Leadping.
     */
    private String referrer;
    /**
     * Seller-provided lead identifier used to deduplicate and reconcile lead delivery.
     */
    private String sellerLeadId;
    /**
     * Alternate seller-provided lead identifier used during intake normalization.
     */
    private String sellerLeadIdentifier;
    /**
     * Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     */
    private LeadIntakeRequestServiceAddress serviceAddress;
    /**
     * Source-provided key-value metadata retained for lead attribution and integration troubleshooting.
     */
    private LeadIntakeRequestSourceMetadata sourceMetadata;
    /**
     * State, province, or region for the lead or organization postal address.
     */
    private String state;
    /**
     * Affiliate or publisher sub ID captured for lead attribution.
     */
    private String subId;
    /**
     * Tag IDs assigned to or filtered against this lead.
     */
    private java.util.List<String> tagIds;
    /**
     * Tag names assigned to this lead when matching existing tags by name.
     */
    private java.util.List<String> tagNames;
    /**
     * Contact time zone identifier.
     */
    private String timeZoneId;
    /**
     * UTM campaign parameter captured for lead attribution reporting.
     */
    private String utmCampaign;
    /**
     * UTM content parameter captured for lead attribution reporting.
     */
    private String utmContent;
    /**
     * UTM medium parameter captured for lead attribution reporting.
     */
    private String utmMedium;
    /**
     * UTM source parameter captured for lead attribution reporting.
     */
    private String utmSource;
    /**
     * UTM term parameter captured for lead attribution reporting.
     */
    private String utmTerm;
    /**
     * Industry vertical used for lead routing, compliance review, and reporting.
     */
    private String vertical;
    /**
     * ZIP code submitted by the lead intake source.
     */
    private String zip;
    /**
     * Instantiates a new {@link LeadIntakeRequest} and sets the default values.
     */
    public LeadIntakeRequest() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LeadIntakeRequest}
     */
    @jakarta.annotation.Nonnull
    public static LeadIntakeRequest createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LeadIntakeRequest();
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
     * Gets the address1 property value. First street address line submitted by the lead intake source.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAddress1() {
        return this.address1;
    }
    /**
     * Gets the address2 property value. Second street address line submitted by the lead intake source.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAddress2() {
        return this.address2;
    }
    /**
     * Gets the birthDate property value. Lead birth date used for demographic matching and insurance intake workflows.
     * @return a {@link LocalDate}
     */
    @jakarta.annotation.Nullable
    public LocalDate getBirthDate() {
        return this.birthDate;
    }
    /**
     * Gets the capturedAt property value. Original source capture timestamp.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCapturedAt() {
        return this.capturedAt;
    }
    /**
     * Gets the captureIpAddress property value. Original visitor IP as reported by the source.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCaptureIpAddress() {
        return this.captureIpAddress;
    }
    /**
     * Gets the captureUserAgent property value. Original visitor user agent as reported by the source.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCaptureUserAgent() {
        return this.captureUserAgent;
    }
    /**
     * Gets the city property value. City for the lead or organization postal address.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCity() {
        return this.city;
    }
    /**
     * Gets the company property value. Business information for the company represented by a lead contact.
     * @return a {@link LeadIntakeRequestCompany}
     */
    @jakarta.annotation.Nullable
    public LeadIntakeRequestCompany getCompany() {
        return this.company;
    }
    /**
     * Gets the consentAttested property value. Explicitly attests to SMS consent when consentCertificateType is Other. Allows manual calls and texts only.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConsentAttested() {
        return this.consentAttested;
    }
    /**
     * Gets the consentCertificateType property value. The provider responsible for a lead&apos;s consent certificate.
     * @return a {@link LeadIntakeRequestConsentCertificateType}
     */
    @jakarta.annotation.Nullable
    public LeadIntakeRequestConsentCertificateType getConsentCertificateType() {
        return this.consentCertificateType;
    }
    /**
     * Gets the consentCertificateUrl property value. Certificate URL used as proof of consumer consent.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConsentCertificateUrl() {
        return this.consentCertificateUrl;
    }
    /**
     * Gets the contactPreferences property value. Preferred contact language, channel, and callback windows; does not grant consent.
     * @return a {@link LeadIntakeRequestContactPreferences}
     */
    @jakarta.annotation.Nullable
    public LeadIntakeRequestContactPreferences getContactPreferences() {
        return this.contactPreferences;
    }
    /**
     * Gets the country property value. ISO 3166-1 alpha-2 contact address country code.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCountry() {
        return this.country;
    }
    /**
     * Gets the currency property value. ISO 4217 acquisition price currency.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * Gets the customFields property value. Industry-specific JSON scalar or scalar-array answers; keys are stable field identifiers.
     * @return a {@link LeadIntakeRequestCustomFields}
     */
    @jakarta.annotation.Nullable
    public LeadIntakeRequestCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the dateOfBirth property value. Lead date of birth supplied by intake sources and normalized into the lead profile.
     * @return a {@link LocalDate}
     */
    @jakarta.annotation.Nullable
    public LocalDate getDateOfBirth() {
        return this.dateOfBirth;
    }
    /**
     * Gets the directPostPrice property value. Alias for price. When both are supplied, their amounts must agree.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDirectPostPrice() {
        return this.directPostPrice;
    }
    /**
     * Gets the email property value. Email address for the person represented by this lead intake request.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmail() {
        return this.email;
    }
    /**
     * Gets the externalId property value. External system identifier used to reconcile this lead intake request across integrations.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalId() {
        return this.externalId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(49);
        deserializerMap.put("address1", (n) -> { this.setAddress1(n.getStringValue()); });
        deserializerMap.put("address2", (n) -> { this.setAddress2(n.getStringValue()); });
        deserializerMap.put("birthDate", (n) -> { this.setBirthDate(n.getLocalDateValue()); });
        deserializerMap.put("capturedAt", (n) -> { this.setCapturedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("captureIpAddress", (n) -> { this.setCaptureIpAddress(n.getStringValue()); });
        deserializerMap.put("captureUserAgent", (n) -> { this.setCaptureUserAgent(n.getStringValue()); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getStringValue()); });
        deserializerMap.put("company", (n) -> { this.setCompany(n.getObjectValue(LeadIntakeRequestCompany::createFromDiscriminatorValue)); });
        deserializerMap.put("consentAttested", (n) -> { this.setConsentAttested(n.getBooleanValue()); });
        deserializerMap.put("consentCertificateType", (n) -> { this.setConsentCertificateType(n.getEnumValue(LeadIntakeRequestConsentCertificateType::forValue)); });
        deserializerMap.put("consentCertificateUrl", (n) -> { this.setConsentCertificateUrl(n.getStringValue()); });
        deserializerMap.put("contactPreferences", (n) -> { this.setContactPreferences(n.getObjectValue(LeadIntakeRequestContactPreferences::createFromDiscriminatorValue)); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(LeadIntakeRequestCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("dateOfBirth", (n) -> { this.setDateOfBirth(n.getLocalDateValue()); });
        deserializerMap.put("directPostPrice", (n) -> { this.setDirectPostPrice(n.getDoubleValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getStringValue()); });
        deserializerMap.put("gender", (n) -> { this.setGender(n.getStringValue()); });
        deserializerMap.put("idempotencyKey", (n) -> { this.setIdempotencyKey(n.getStringValue()); });
        deserializerMap.put("inquiry", (n) -> { this.setInquiry(n.getObjectValue(LeadIntakeRequestInquiry::createFromDiscriminatorValue)); });
        deserializerMap.put("landingPage", (n) -> { this.setLandingPage(n.getStringValue()); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("phoneType", (n) -> { this.setPhoneType(n.getStringValue()); });
        deserializerMap.put("postalCode", (n) -> { this.setPostalCode(n.getStringValue()); });
        deserializerMap.put("price", (n) -> { this.setPrice(n.getDoubleValue()); });
        deserializerMap.put("product", (n) -> { this.setProduct(n.getStringValue()); });
        deserializerMap.put("profile", (n) -> { this.setProfile(n.getObjectValue(LeadIntakeRequestProfile::createFromDiscriminatorValue)); });
        deserializerMap.put("pubId", (n) -> { this.setPubId(n.getStringValue()); });
        deserializerMap.put("referrer", (n) -> { this.setReferrer(n.getStringValue()); });
        deserializerMap.put("sellerLeadId", (n) -> { this.setSellerLeadId(n.getStringValue()); });
        deserializerMap.put("sellerLeadIdentifier", (n) -> { this.setSellerLeadIdentifier(n.getStringValue()); });
        deserializerMap.put("serviceAddress", (n) -> { this.setServiceAddress(n.getObjectValue(LeadIntakeRequestServiceAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("sourceMetadata", (n) -> { this.setSourceMetadata(n.getObjectValue(LeadIntakeRequestSourceMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("state", (n) -> { this.setState(n.getStringValue()); });
        deserializerMap.put("subId", (n) -> { this.setSubId(n.getStringValue()); });
        deserializerMap.put("tagIds", (n) -> { this.setTagIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("tagNames", (n) -> { this.setTagNames(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("timeZoneId", (n) -> { this.setTimeZoneId(n.getStringValue()); });
        deserializerMap.put("utmCampaign", (n) -> { this.setUtmCampaign(n.getStringValue()); });
        deserializerMap.put("utmContent", (n) -> { this.setUtmContent(n.getStringValue()); });
        deserializerMap.put("utmMedium", (n) -> { this.setUtmMedium(n.getStringValue()); });
        deserializerMap.put("utmSource", (n) -> { this.setUtmSource(n.getStringValue()); });
        deserializerMap.put("utmTerm", (n) -> { this.setUtmTerm(n.getStringValue()); });
        deserializerMap.put("vertical", (n) -> { this.setVertical(n.getStringValue()); });
        deserializerMap.put("zip", (n) -> { this.setZip(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the firstName property value. First name of the lead, user, or contact represented by this lead intake request.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFirstName() {
        return this.firstName;
    }
    /**
     * Gets the gender property value. Lead gender supplied by intake sources and normalized when possible.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGender() {
        return this.gender;
    }
    /**
     * Gets the idempotencyKey property value. Stable delivery key reused when retrying the same lead submission to this source.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIdempotencyKey() {
        return this.idempotencyKey;
    }
    /**
     * Gets the inquiry property value. Details of the service or purchase requested by a lead.
     * @return a {@link LeadIntakeRequestInquiry}
     */
    @jakarta.annotation.Nullable
    public LeadIntakeRequestInquiry getInquiry() {
        return this.inquiry;
    }
    /**
     * Gets the landingPage property value. Landing page URL where the lead submitted their information.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLandingPage() {
        return this.landingPage;
    }
    /**
     * Gets the lastName property value. Last name of the lead, user, or contact represented by this lead intake request.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastName() {
        return this.lastName;
    }
    /**
     * Gets the phone property value. Contact phone number. Use E.164 with a leading + for international numbers.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhone() {
        return this.phone;
    }
    /**
     * Gets the phoneType property value. Source-provided phone type, such as mobile, landline, or VoIP, used during lead intake normalization.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhoneType() {
        return this.phoneType;
    }
    /**
     * Gets the postalCode property value. Postal code for the lead or organization address.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPostalCode() {
        return this.postalCode;
    }
    /**
     * Gets the price property value. Lead price or transaction price supplied to the Leadping API.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPrice() {
        return this.price;
    }
    /**
     * Gets the product property value. Product or offer associated with the lead or source.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProduct() {
        return this.product;
    }
    /**
     * Gets the profile property value. Public Leadping API schema for lead demographic profile data.
     * @return a {@link LeadIntakeRequestProfile}
     */
    @jakarta.annotation.Nullable
    public LeadIntakeRequestProfile getProfile() {
        return this.profile;
    }
    /**
     * Gets the pubId property value. Publisher identifier.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPubId() {
        return this.pubId;
    }
    /**
     * Gets the referrer property value. Referring page or traffic source that sent the lead into Leadping.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReferrer() {
        return this.referrer;
    }
    /**
     * Gets the sellerLeadId property value. Seller-provided lead identifier used to deduplicate and reconcile lead delivery.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSellerLeadId() {
        return this.sellerLeadId;
    }
    /**
     * Gets the sellerLeadIdentifier property value. Alternate seller-provided lead identifier used during intake normalization.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSellerLeadIdentifier() {
        return this.sellerLeadIdentifier;
    }
    /**
     * Gets the serviceAddress property value. Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     * @return a {@link LeadIntakeRequestServiceAddress}
     */
    @jakarta.annotation.Nullable
    public LeadIntakeRequestServiceAddress getServiceAddress() {
        return this.serviceAddress;
    }
    /**
     * Gets the sourceMetadata property value. Source-provided key-value metadata retained for lead attribution and integration troubleshooting.
     * @return a {@link LeadIntakeRequestSourceMetadata}
     */
    @jakarta.annotation.Nullable
    public LeadIntakeRequestSourceMetadata getSourceMetadata() {
        return this.sourceMetadata;
    }
    /**
     * Gets the state property value. State, province, or region for the lead or organization postal address.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getState() {
        return this.state;
    }
    /**
     * Gets the subId property value. Affiliate or publisher sub ID captured for lead attribution.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSubId() {
        return this.subId;
    }
    /**
     * Gets the tagIds property value. Tag IDs assigned to or filtered against this lead.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTagIds() {
        return this.tagIds;
    }
    /**
     * Gets the tagNames property value. Tag names assigned to this lead when matching existing tags by name.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTagNames() {
        return this.tagNames;
    }
    /**
     * Gets the timeZoneId property value. Contact time zone identifier.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimeZoneId() {
        return this.timeZoneId;
    }
    /**
     * Gets the utmCampaign property value. UTM campaign parameter captured for lead attribution reporting.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUtmCampaign() {
        return this.utmCampaign;
    }
    /**
     * Gets the utmContent property value. UTM content parameter captured for lead attribution reporting.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUtmContent() {
        return this.utmContent;
    }
    /**
     * Gets the utmMedium property value. UTM medium parameter captured for lead attribution reporting.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUtmMedium() {
        return this.utmMedium;
    }
    /**
     * Gets the utmSource property value. UTM source parameter captured for lead attribution reporting.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUtmSource() {
        return this.utmSource;
    }
    /**
     * Gets the utmTerm property value. UTM term parameter captured for lead attribution reporting.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUtmTerm() {
        return this.utmTerm;
    }
    /**
     * Gets the vertical property value. Industry vertical used for lead routing, compliance review, and reporting.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVertical() {
        return this.vertical;
    }
    /**
     * Gets the zip property value. ZIP code submitted by the lead intake source.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getZip() {
        return this.zip;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("address1", this.getAddress1());
        writer.writeStringValue("address2", this.getAddress2());
        writer.writeLocalDateValue("birthDate", this.getBirthDate());
        writer.writeOffsetDateTimeValue("capturedAt", this.getCapturedAt());
        writer.writeStringValue("captureIpAddress", this.getCaptureIpAddress());
        writer.writeStringValue("captureUserAgent", this.getCaptureUserAgent());
        writer.writeStringValue("city", this.getCity());
        writer.writeObjectValue("company", this.getCompany());
        writer.writeBooleanValue("consentAttested", this.getConsentAttested());
        writer.writeEnumValue("consentCertificateType", this.getConsentCertificateType());
        writer.writeStringValue("consentCertificateUrl", this.getConsentCertificateUrl());
        writer.writeObjectValue("contactPreferences", this.getContactPreferences());
        writer.writeStringValue("country", this.getCountry());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeLocalDateValue("dateOfBirth", this.getDateOfBirth());
        writer.writeDoubleValue("directPostPrice", this.getDirectPostPrice());
        writer.writeStringValue("email", this.getEmail());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeStringValue("firstName", this.getFirstName());
        writer.writeStringValue("gender", this.getGender());
        writer.writeStringValue("idempotencyKey", this.getIdempotencyKey());
        writer.writeObjectValue("inquiry", this.getInquiry());
        writer.writeStringValue("landingPage", this.getLandingPage());
        writer.writeStringValue("lastName", this.getLastName());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeStringValue("phoneType", this.getPhoneType());
        writer.writeStringValue("postalCode", this.getPostalCode());
        writer.writeDoubleValue("price", this.getPrice());
        writer.writeStringValue("product", this.getProduct());
        writer.writeObjectValue("profile", this.getProfile());
        writer.writeStringValue("pubId", this.getPubId());
        writer.writeStringValue("referrer", this.getReferrer());
        writer.writeStringValue("sellerLeadId", this.getSellerLeadId());
        writer.writeStringValue("sellerLeadIdentifier", this.getSellerLeadIdentifier());
        writer.writeObjectValue("serviceAddress", this.getServiceAddress());
        writer.writeObjectValue("sourceMetadata", this.getSourceMetadata());
        writer.writeStringValue("state", this.getState());
        writer.writeStringValue("subId", this.getSubId());
        writer.writeCollectionOfPrimitiveValues("tagIds", this.getTagIds());
        writer.writeCollectionOfPrimitiveValues("tagNames", this.getTagNames());
        writer.writeStringValue("timeZoneId", this.getTimeZoneId());
        writer.writeStringValue("utmCampaign", this.getUtmCampaign());
        writer.writeStringValue("utmContent", this.getUtmContent());
        writer.writeStringValue("utmMedium", this.getUtmMedium());
        writer.writeStringValue("utmSource", this.getUtmSource());
        writer.writeStringValue("utmTerm", this.getUtmTerm());
        writer.writeStringValue("vertical", this.getVertical());
        writer.writeStringValue("zip", this.getZip());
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
     * Sets the address1 property value. First street address line submitted by the lead intake source.
     * @param value Value to set for the address1 property.
     */
    public void setAddress1(@jakarta.annotation.Nullable final String value) {
        this.address1 = value;
    }
    /**
     * Sets the address2 property value. Second street address line submitted by the lead intake source.
     * @param value Value to set for the address2 property.
     */
    public void setAddress2(@jakarta.annotation.Nullable final String value) {
        this.address2 = value;
    }
    /**
     * Sets the birthDate property value. Lead birth date used for demographic matching and insurance intake workflows.
     * @param value Value to set for the birthDate property.
     */
    public void setBirthDate(@jakarta.annotation.Nullable final LocalDate value) {
        this.birthDate = value;
    }
    /**
     * Sets the capturedAt property value. Original source capture timestamp.
     * @param value Value to set for the capturedAt property.
     */
    public void setCapturedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.capturedAt = value;
    }
    /**
     * Sets the captureIpAddress property value. Original visitor IP as reported by the source.
     * @param value Value to set for the captureIpAddress property.
     */
    public void setCaptureIpAddress(@jakarta.annotation.Nullable final String value) {
        this.captureIpAddress = value;
    }
    /**
     * Sets the captureUserAgent property value. Original visitor user agent as reported by the source.
     * @param value Value to set for the captureUserAgent property.
     */
    public void setCaptureUserAgent(@jakarta.annotation.Nullable final String value) {
        this.captureUserAgent = value;
    }
    /**
     * Sets the city property value. City for the lead or organization postal address.
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final String value) {
        this.city = value;
    }
    /**
     * Sets the company property value. Business information for the company represented by a lead contact.
     * @param value Value to set for the company property.
     */
    public void setCompany(@jakarta.annotation.Nullable final LeadIntakeRequestCompany value) {
        this.company = value;
    }
    /**
     * Sets the consentAttested property value. Explicitly attests to SMS consent when consentCertificateType is Other. Allows manual calls and texts only.
     * @param value Value to set for the consentAttested property.
     */
    public void setConsentAttested(@jakarta.annotation.Nullable final Boolean value) {
        this.consentAttested = value;
    }
    /**
     * Sets the consentCertificateType property value. The provider responsible for a lead&apos;s consent certificate.
     * @param value Value to set for the consentCertificateType property.
     */
    public void setConsentCertificateType(@jakarta.annotation.Nullable final LeadIntakeRequestConsentCertificateType value) {
        this.consentCertificateType = value;
    }
    /**
     * Sets the consentCertificateUrl property value. Certificate URL used as proof of consumer consent.
     * @param value Value to set for the consentCertificateUrl property.
     */
    public void setConsentCertificateUrl(@jakarta.annotation.Nullable final String value) {
        this.consentCertificateUrl = value;
    }
    /**
     * Sets the contactPreferences property value. Preferred contact language, channel, and callback windows; does not grant consent.
     * @param value Value to set for the contactPreferences property.
     */
    public void setContactPreferences(@jakarta.annotation.Nullable final LeadIntakeRequestContactPreferences value) {
        this.contactPreferences = value;
    }
    /**
     * Sets the country property value. ISO 3166-1 alpha-2 contact address country code.
     * @param value Value to set for the country property.
     */
    public void setCountry(@jakarta.annotation.Nullable final String value) {
        this.country = value;
    }
    /**
     * Sets the currency property value. ISO 4217 acquisition price currency.
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the customFields property value. Industry-specific JSON scalar or scalar-array answers; keys are stable field identifiers.
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final LeadIntakeRequestCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the dateOfBirth property value. Lead date of birth supplied by intake sources and normalized into the lead profile.
     * @param value Value to set for the dateOfBirth property.
     */
    public void setDateOfBirth(@jakarta.annotation.Nullable final LocalDate value) {
        this.dateOfBirth = value;
    }
    /**
     * Sets the directPostPrice property value. Alias for price. When both are supplied, their amounts must agree.
     * @param value Value to set for the directPostPrice property.
     */
    public void setDirectPostPrice(@jakarta.annotation.Nullable final Double value) {
        this.directPostPrice = value;
    }
    /**
     * Sets the email property value. Email address for the person represented by this lead intake request.
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
        this.email = value;
    }
    /**
     * Sets the externalId property value. External system identifier used to reconcile this lead intake request across integrations.
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the firstName property value. First name of the lead, user, or contact represented by this lead intake request.
     * @param value Value to set for the firstName property.
     */
    public void setFirstName(@jakarta.annotation.Nullable final String value) {
        this.firstName = value;
    }
    /**
     * Sets the gender property value. Lead gender supplied by intake sources and normalized when possible.
     * @param value Value to set for the gender property.
     */
    public void setGender(@jakarta.annotation.Nullable final String value) {
        this.gender = value;
    }
    /**
     * Sets the idempotencyKey property value. Stable delivery key reused when retrying the same lead submission to this source.
     * @param value Value to set for the idempotencyKey property.
     */
    public void setIdempotencyKey(@jakarta.annotation.Nullable final String value) {
        this.idempotencyKey = value;
    }
    /**
     * Sets the inquiry property value. Details of the service or purchase requested by a lead.
     * @param value Value to set for the inquiry property.
     */
    public void setInquiry(@jakarta.annotation.Nullable final LeadIntakeRequestInquiry value) {
        this.inquiry = value;
    }
    /**
     * Sets the landingPage property value. Landing page URL where the lead submitted their information.
     * @param value Value to set for the landingPage property.
     */
    public void setLandingPage(@jakarta.annotation.Nullable final String value) {
        this.landingPage = value;
    }
    /**
     * Sets the lastName property value. Last name of the lead, user, or contact represented by this lead intake request.
     * @param value Value to set for the lastName property.
     */
    public void setLastName(@jakarta.annotation.Nullable final String value) {
        this.lastName = value;
    }
    /**
     * Sets the phone property value. Contact phone number. Use E.164 with a leading + for international numbers.
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final String value) {
        this.phone = value;
    }
    /**
     * Sets the phoneType property value. Source-provided phone type, such as mobile, landline, or VoIP, used during lead intake normalization.
     * @param value Value to set for the phoneType property.
     */
    public void setPhoneType(@jakarta.annotation.Nullable final String value) {
        this.phoneType = value;
    }
    /**
     * Sets the postalCode property value. Postal code for the lead or organization address.
     * @param value Value to set for the postalCode property.
     */
    public void setPostalCode(@jakarta.annotation.Nullable final String value) {
        this.postalCode = value;
    }
    /**
     * Sets the price property value. Lead price or transaction price supplied to the Leadping API.
     * @param value Value to set for the price property.
     */
    public void setPrice(@jakarta.annotation.Nullable final Double value) {
        this.price = value;
    }
    /**
     * Sets the product property value. Product or offer associated with the lead or source.
     * @param value Value to set for the product property.
     */
    public void setProduct(@jakarta.annotation.Nullable final String value) {
        this.product = value;
    }
    /**
     * Sets the profile property value. Public Leadping API schema for lead demographic profile data.
     * @param value Value to set for the profile property.
     */
    public void setProfile(@jakarta.annotation.Nullable final LeadIntakeRequestProfile value) {
        this.profile = value;
    }
    /**
     * Sets the pubId property value. Publisher identifier.
     * @param value Value to set for the pubId property.
     */
    public void setPubId(@jakarta.annotation.Nullable final String value) {
        this.pubId = value;
    }
    /**
     * Sets the referrer property value. Referring page or traffic source that sent the lead into Leadping.
     * @param value Value to set for the referrer property.
     */
    public void setReferrer(@jakarta.annotation.Nullable final String value) {
        this.referrer = value;
    }
    /**
     * Sets the sellerLeadId property value. Seller-provided lead identifier used to deduplicate and reconcile lead delivery.
     * @param value Value to set for the sellerLeadId property.
     */
    public void setSellerLeadId(@jakarta.annotation.Nullable final String value) {
        this.sellerLeadId = value;
    }
    /**
     * Sets the sellerLeadIdentifier property value. Alternate seller-provided lead identifier used during intake normalization.
     * @param value Value to set for the sellerLeadIdentifier property.
     */
    public void setSellerLeadIdentifier(@jakarta.annotation.Nullable final String value) {
        this.sellerLeadIdentifier = value;
    }
    /**
     * Sets the serviceAddress property value. Describes a physical or mailing address using international locality, administrative-area, postal-code, and country fields.
     * @param value Value to set for the serviceAddress property.
     */
    public void setServiceAddress(@jakarta.annotation.Nullable final LeadIntakeRequestServiceAddress value) {
        this.serviceAddress = value;
    }
    /**
     * Sets the sourceMetadata property value. Source-provided key-value metadata retained for lead attribution and integration troubleshooting.
     * @param value Value to set for the sourceMetadata property.
     */
    public void setSourceMetadata(@jakarta.annotation.Nullable final LeadIntakeRequestSourceMetadata value) {
        this.sourceMetadata = value;
    }
    /**
     * Sets the state property value. State, province, or region for the lead or organization postal address.
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final String value) {
        this.state = value;
    }
    /**
     * Sets the subId property value. Affiliate or publisher sub ID captured for lead attribution.
     * @param value Value to set for the subId property.
     */
    public void setSubId(@jakarta.annotation.Nullable final String value) {
        this.subId = value;
    }
    /**
     * Sets the tagIds property value. Tag IDs assigned to or filtered against this lead.
     * @param value Value to set for the tagIds property.
     */
    public void setTagIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.tagIds = value;
    }
    /**
     * Sets the tagNames property value. Tag names assigned to this lead when matching existing tags by name.
     * @param value Value to set for the tagNames property.
     */
    public void setTagNames(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.tagNames = value;
    }
    /**
     * Sets the timeZoneId property value. Contact time zone identifier.
     * @param value Value to set for the timeZoneId property.
     */
    public void setTimeZoneId(@jakarta.annotation.Nullable final String value) {
        this.timeZoneId = value;
    }
    /**
     * Sets the utmCampaign property value. UTM campaign parameter captured for lead attribution reporting.
     * @param value Value to set for the utmCampaign property.
     */
    public void setUtmCampaign(@jakarta.annotation.Nullable final String value) {
        this.utmCampaign = value;
    }
    /**
     * Sets the utmContent property value. UTM content parameter captured for lead attribution reporting.
     * @param value Value to set for the utmContent property.
     */
    public void setUtmContent(@jakarta.annotation.Nullable final String value) {
        this.utmContent = value;
    }
    /**
     * Sets the utmMedium property value. UTM medium parameter captured for lead attribution reporting.
     * @param value Value to set for the utmMedium property.
     */
    public void setUtmMedium(@jakarta.annotation.Nullable final String value) {
        this.utmMedium = value;
    }
    /**
     * Sets the utmSource property value. UTM source parameter captured for lead attribution reporting.
     * @param value Value to set for the utmSource property.
     */
    public void setUtmSource(@jakarta.annotation.Nullable final String value) {
        this.utmSource = value;
    }
    /**
     * Sets the utmTerm property value. UTM term parameter captured for lead attribution reporting.
     * @param value Value to set for the utmTerm property.
     */
    public void setUtmTerm(@jakarta.annotation.Nullable final String value) {
        this.utmTerm = value;
    }
    /**
     * Sets the vertical property value. Industry vertical used for lead routing, compliance review, and reporting.
     * @param value Value to set for the vertical property.
     */
    public void setVertical(@jakarta.annotation.Nullable final String value) {
        this.vertical = value;
    }
    /**
     * Sets the zip property value. ZIP code submitted by the lead intake source.
     * @param value Value to set for the zip property.
     */
    public void setZip(@jakarta.annotation.Nullable final String value) {
        this.zip = value;
    }
}
