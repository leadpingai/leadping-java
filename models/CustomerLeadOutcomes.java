package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Current outcomes for non-deleted, non-demo leads created in the selected period.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomerLeadOutcomes implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * All bookings, including repeat appointments.
     */
    private Integer appointmentsBooked;
    /**
     * Distinct leads with at least one booking.
     */
    private Integer bookedLeads;
    /**
     * Cancelled appointments.
     */
    private Integer cancelledAppointments;
    /**
     * Appointments explicitly marked complete.
     */
    private Integer completedAppointments;
    /**
     * Distinct leads with a prospect reply or answered call since creation, through generation time.
     */
    private Integer contactedLeads;
    /**
     * Leads with a booking at or after first contact.
     */
    private Integer contactedThenBookedLeads;
    /**
     * Leads whose current status category is Converted.
     */
    private Integer convertedLeads;
    /**
     * Median minutes from intake to first booking among booked leads.
     */
    private Double medianBookingMinutes;
    /**
     * Median time to the first manual SMS send attempt or placed outbound call, among attempted leads only.
     */
    private Double medianFirstAttemptMinutes;
    /**
     * Enabled, unarchived open or qualified leads with an overdue incomplete follow-up, or neither a manual attempt nor contact.
     */
    private Integer needsFollowUpLeads;
    /**
     * Appointments explicitly marked as no-shows.
     */
    private Integer noShowAppointments;
    /**
     * Leads currently marked qualified.
     */
    private Integer qualifiedLeads;
    /**
     * Number of non-deleted, non-demo leads created in the selected period.
     */
    private Integer totalLeads;
    /**
     * Instantiates a new {@link CustomerLeadOutcomes} and sets the default values.
     */
    public CustomerLeadOutcomes() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomerLeadOutcomes}
     */
    @jakarta.annotation.Nonnull
    public static CustomerLeadOutcomes createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomerLeadOutcomes();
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
     * Gets the appointmentsBooked property value. All bookings, including repeat appointments.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAppointmentsBooked() {
        return this.appointmentsBooked;
    }
    /**
     * Gets the bookedLeads property value. Distinct leads with at least one booking.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getBookedLeads() {
        return this.bookedLeads;
    }
    /**
     * Gets the cancelledAppointments property value. Cancelled appointments.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getCancelledAppointments() {
        return this.cancelledAppointments;
    }
    /**
     * Gets the completedAppointments property value. Appointments explicitly marked complete.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getCompletedAppointments() {
        return this.completedAppointments;
    }
    /**
     * Gets the contactedLeads property value. Distinct leads with a prospect reply or answered call since creation, through generation time.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getContactedLeads() {
        return this.contactedLeads;
    }
    /**
     * Gets the contactedThenBookedLeads property value. Leads with a booking at or after first contact.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getContactedThenBookedLeads() {
        return this.contactedThenBookedLeads;
    }
    /**
     * Gets the convertedLeads property value. Leads whose current status category is Converted.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getConvertedLeads() {
        return this.convertedLeads;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("appointmentsBooked", (n) -> { this.setAppointmentsBooked(n.getIntegerValue()); });
        deserializerMap.put("bookedLeads", (n) -> { this.setBookedLeads(n.getIntegerValue()); });
        deserializerMap.put("cancelledAppointments", (n) -> { this.setCancelledAppointments(n.getIntegerValue()); });
        deserializerMap.put("completedAppointments", (n) -> { this.setCompletedAppointments(n.getIntegerValue()); });
        deserializerMap.put("contactedLeads", (n) -> { this.setContactedLeads(n.getIntegerValue()); });
        deserializerMap.put("contactedThenBookedLeads", (n) -> { this.setContactedThenBookedLeads(n.getIntegerValue()); });
        deserializerMap.put("convertedLeads", (n) -> { this.setConvertedLeads(n.getIntegerValue()); });
        deserializerMap.put("medianBookingMinutes", (n) -> { this.setMedianBookingMinutes(n.getDoubleValue()); });
        deserializerMap.put("medianFirstAttemptMinutes", (n) -> { this.setMedianFirstAttemptMinutes(n.getDoubleValue()); });
        deserializerMap.put("needsFollowUpLeads", (n) -> { this.setNeedsFollowUpLeads(n.getIntegerValue()); });
        deserializerMap.put("noShowAppointments", (n) -> { this.setNoShowAppointments(n.getIntegerValue()); });
        deserializerMap.put("qualifiedLeads", (n) -> { this.setQualifiedLeads(n.getIntegerValue()); });
        deserializerMap.put("totalLeads", (n) -> { this.setTotalLeads(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the medianBookingMinutes property value. Median minutes from intake to first booking among booked leads.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMedianBookingMinutes() {
        return this.medianBookingMinutes;
    }
    /**
     * Gets the medianFirstAttemptMinutes property value. Median time to the first manual SMS send attempt or placed outbound call, among attempted leads only.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMedianFirstAttemptMinutes() {
        return this.medianFirstAttemptMinutes;
    }
    /**
     * Gets the needsFollowUpLeads property value. Enabled, unarchived open or qualified leads with an overdue incomplete follow-up, or neither a manual attempt nor contact.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getNeedsFollowUpLeads() {
        return this.needsFollowUpLeads;
    }
    /**
     * Gets the noShowAppointments property value. Appointments explicitly marked as no-shows.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getNoShowAppointments() {
        return this.noShowAppointments;
    }
    /**
     * Gets the qualifiedLeads property value. Leads currently marked qualified.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getQualifiedLeads() {
        return this.qualifiedLeads;
    }
    /**
     * Gets the totalLeads property value. Number of non-deleted, non-demo leads created in the selected period.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTotalLeads() {
        return this.totalLeads;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("appointmentsBooked", this.getAppointmentsBooked());
        writer.writeIntegerValue("bookedLeads", this.getBookedLeads());
        writer.writeIntegerValue("cancelledAppointments", this.getCancelledAppointments());
        writer.writeIntegerValue("completedAppointments", this.getCompletedAppointments());
        writer.writeIntegerValue("contactedLeads", this.getContactedLeads());
        writer.writeIntegerValue("contactedThenBookedLeads", this.getContactedThenBookedLeads());
        writer.writeIntegerValue("convertedLeads", this.getConvertedLeads());
        writer.writeDoubleValue("medianBookingMinutes", this.getMedianBookingMinutes());
        writer.writeDoubleValue("medianFirstAttemptMinutes", this.getMedianFirstAttemptMinutes());
        writer.writeIntegerValue("needsFollowUpLeads", this.getNeedsFollowUpLeads());
        writer.writeIntegerValue("noShowAppointments", this.getNoShowAppointments());
        writer.writeIntegerValue("qualifiedLeads", this.getQualifiedLeads());
        writer.writeIntegerValue("totalLeads", this.getTotalLeads());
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
     * Sets the appointmentsBooked property value. All bookings, including repeat appointments.
     * @param value Value to set for the appointmentsBooked property.
     */
    public void setAppointmentsBooked(@jakarta.annotation.Nullable final Integer value) {
        this.appointmentsBooked = value;
    }
    /**
     * Sets the bookedLeads property value. Distinct leads with at least one booking.
     * @param value Value to set for the bookedLeads property.
     */
    public void setBookedLeads(@jakarta.annotation.Nullable final Integer value) {
        this.bookedLeads = value;
    }
    /**
     * Sets the cancelledAppointments property value. Cancelled appointments.
     * @param value Value to set for the cancelledAppointments property.
     */
    public void setCancelledAppointments(@jakarta.annotation.Nullable final Integer value) {
        this.cancelledAppointments = value;
    }
    /**
     * Sets the completedAppointments property value. Appointments explicitly marked complete.
     * @param value Value to set for the completedAppointments property.
     */
    public void setCompletedAppointments(@jakarta.annotation.Nullable final Integer value) {
        this.completedAppointments = value;
    }
    /**
     * Sets the contactedLeads property value. Distinct leads with a prospect reply or answered call since creation, through generation time.
     * @param value Value to set for the contactedLeads property.
     */
    public void setContactedLeads(@jakarta.annotation.Nullable final Integer value) {
        this.contactedLeads = value;
    }
    /**
     * Sets the contactedThenBookedLeads property value. Leads with a booking at or after first contact.
     * @param value Value to set for the contactedThenBookedLeads property.
     */
    public void setContactedThenBookedLeads(@jakarta.annotation.Nullable final Integer value) {
        this.contactedThenBookedLeads = value;
    }
    /**
     * Sets the convertedLeads property value. Leads whose current status category is Converted.
     * @param value Value to set for the convertedLeads property.
     */
    public void setConvertedLeads(@jakarta.annotation.Nullable final Integer value) {
        this.convertedLeads = value;
    }
    /**
     * Sets the medianBookingMinutes property value. Median minutes from intake to first booking among booked leads.
     * @param value Value to set for the medianBookingMinutes property.
     */
    public void setMedianBookingMinutes(@jakarta.annotation.Nullable final Double value) {
        this.medianBookingMinutes = value;
    }
    /**
     * Sets the medianFirstAttemptMinutes property value. Median time to the first manual SMS send attempt or placed outbound call, among attempted leads only.
     * @param value Value to set for the medianFirstAttemptMinutes property.
     */
    public void setMedianFirstAttemptMinutes(@jakarta.annotation.Nullable final Double value) {
        this.medianFirstAttemptMinutes = value;
    }
    /**
     * Sets the needsFollowUpLeads property value. Enabled, unarchived open or qualified leads with an overdue incomplete follow-up, or neither a manual attempt nor contact.
     * @param value Value to set for the needsFollowUpLeads property.
     */
    public void setNeedsFollowUpLeads(@jakarta.annotation.Nullable final Integer value) {
        this.needsFollowUpLeads = value;
    }
    /**
     * Sets the noShowAppointments property value. Appointments explicitly marked as no-shows.
     * @param value Value to set for the noShowAppointments property.
     */
    public void setNoShowAppointments(@jakarta.annotation.Nullable final Integer value) {
        this.noShowAppointments = value;
    }
    /**
     * Sets the qualifiedLeads property value. Leads currently marked qualified.
     * @param value Value to set for the qualifiedLeads property.
     */
    public void setQualifiedLeads(@jakarta.annotation.Nullable final Integer value) {
        this.qualifiedLeads = value;
    }
    /**
     * Sets the totalLeads property value. Number of non-deleted, non-demo leads created in the selected period.
     * @param value Value to set for the totalLeads property.
     */
    public void setTotalLeads(@jakarta.annotation.Nullable final Integer value) {
        this.totalLeads = value;
    }
}
