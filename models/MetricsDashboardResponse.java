package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Lead outcomes and channel activity for the selected organization or source.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MetricsDashboardResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Summarizes automation coverage, execution success, failures, and workflows requiring organization attention.
     */
    private CustomerAutomationHealth automationHealth;
    /**
     * Lead cohorts grouped by automation run during each intake period.
     */
    private java.util.List<AutomationMetricsRow> automationMetrics;
    /**
     * Aggregates an organization&apos;s SMS, MMS, and calling activity, delivery outcomes, and billable usage over time.
     */
    private CustomerCommunicationUsage communicationUsage;
    /**
     * Whether the report includes demo data, subject to the current display preference.
     */
    private Boolean includesDemoData;
    /**
     * Current outcomes for non-deleted, non-demo leads created in the selected period.
     */
    private CustomerLeadOutcomes leadOutcomes;
    /**
     * Measures lead creation, qualification, and conversion activity within one reporting time bucket.
     */
    private CustomerLeadTrend leadTrend;
    /**
     * Current outcomes for non-deleted, non-demo leads created in the selected period.
     */
    private CustomerLeadOutcomes previousOutcomes;
    /**
     * Name of the source when the report covers a single source.
     */
    private String sourceName;
    /**
     * Instantiates a new {@link MetricsDashboardResponse} and sets the default values.
     */
    public MetricsDashboardResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MetricsDashboardResponse}
     */
    @jakarta.annotation.Nonnull
    public static MetricsDashboardResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MetricsDashboardResponse();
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
     * Gets the automationHealth property value. Summarizes automation coverage, execution success, failures, and workflows requiring organization attention.
     * @return a {@link CustomerAutomationHealth}
     */
    @jakarta.annotation.Nullable
    public CustomerAutomationHealth getAutomationHealth() {
        return this.automationHealth;
    }
    /**
     * Gets the automationMetrics property value. Lead cohorts grouped by automation run during each intake period.
     * @return a {@link java.util.List<AutomationMetricsRow>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationMetricsRow> getAutomationMetrics() {
        return this.automationMetrics;
    }
    /**
     * Gets the communicationUsage property value. Aggregates an organization&apos;s SMS, MMS, and calling activity, delivery outcomes, and billable usage over time.
     * @return a {@link CustomerCommunicationUsage}
     */
    @jakarta.annotation.Nullable
    public CustomerCommunicationUsage getCommunicationUsage() {
        return this.communicationUsage;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("automationHealth", (n) -> { this.setAutomationHealth(n.getObjectValue(CustomerAutomationHealth::createFromDiscriminatorValue)); });
        deserializerMap.put("automationMetrics", (n) -> { this.setAutomationMetrics(n.getCollectionOfObjectValues(AutomationMetricsRow::createFromDiscriminatorValue)); });
        deserializerMap.put("communicationUsage", (n) -> { this.setCommunicationUsage(n.getObjectValue(CustomerCommunicationUsage::createFromDiscriminatorValue)); });
        deserializerMap.put("includesDemoData", (n) -> { this.setIncludesDemoData(n.getBooleanValue()); });
        deserializerMap.put("leadOutcomes", (n) -> { this.setLeadOutcomes(n.getObjectValue(CustomerLeadOutcomes::createFromDiscriminatorValue)); });
        deserializerMap.put("leadTrend", (n) -> { this.setLeadTrend(n.getObjectValue(CustomerLeadTrend::createFromDiscriminatorValue)); });
        deserializerMap.put("previousOutcomes", (n) -> { this.setPreviousOutcomes(n.getObjectValue(CustomerLeadOutcomes::createFromDiscriminatorValue)); });
        deserializerMap.put("sourceName", (n) -> { this.setSourceName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the includesDemoData property value. Whether the report includes demo data, subject to the current display preference.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIncludesDemoData() {
        return this.includesDemoData;
    }
    /**
     * Gets the leadOutcomes property value. Current outcomes for non-deleted, non-demo leads created in the selected period.
     * @return a {@link CustomerLeadOutcomes}
     */
    @jakarta.annotation.Nullable
    public CustomerLeadOutcomes getLeadOutcomes() {
        return this.leadOutcomes;
    }
    /**
     * Gets the leadTrend property value. Measures lead creation, qualification, and conversion activity within one reporting time bucket.
     * @return a {@link CustomerLeadTrend}
     */
    @jakarta.annotation.Nullable
    public CustomerLeadTrend getLeadTrend() {
        return this.leadTrend;
    }
    /**
     * Gets the previousOutcomes property value. Current outcomes for non-deleted, non-demo leads created in the selected period.
     * @return a {@link CustomerLeadOutcomes}
     */
    @jakarta.annotation.Nullable
    public CustomerLeadOutcomes getPreviousOutcomes() {
        return this.previousOutcomes;
    }
    /**
     * Gets the sourceName property value. Name of the source when the report covers a single source.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSourceName() {
        return this.sourceName;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("automationHealth", this.getAutomationHealth());
        writer.writeCollectionOfObjectValues("automationMetrics", this.getAutomationMetrics());
        writer.writeObjectValue("communicationUsage", this.getCommunicationUsage());
        writer.writeBooleanValue("includesDemoData", this.getIncludesDemoData());
        writer.writeObjectValue("leadOutcomes", this.getLeadOutcomes());
        writer.writeObjectValue("leadTrend", this.getLeadTrend());
        writer.writeObjectValue("previousOutcomes", this.getPreviousOutcomes());
        writer.writeStringValue("sourceName", this.getSourceName());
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
     * Sets the automationHealth property value. Summarizes automation coverage, execution success, failures, and workflows requiring organization attention.
     * @param value Value to set for the automationHealth property.
     */
    public void setAutomationHealth(@jakarta.annotation.Nullable final CustomerAutomationHealth value) {
        this.automationHealth = value;
    }
    /**
     * Sets the automationMetrics property value. Lead cohorts grouped by automation run during each intake period.
     * @param value Value to set for the automationMetrics property.
     */
    public void setAutomationMetrics(@jakarta.annotation.Nullable final java.util.List<AutomationMetricsRow> value) {
        this.automationMetrics = value;
    }
    /**
     * Sets the communicationUsage property value. Aggregates an organization&apos;s SMS, MMS, and calling activity, delivery outcomes, and billable usage over time.
     * @param value Value to set for the communicationUsage property.
     */
    public void setCommunicationUsage(@jakarta.annotation.Nullable final CustomerCommunicationUsage value) {
        this.communicationUsage = value;
    }
    /**
     * Sets the includesDemoData property value. Whether the report includes demo data, subject to the current display preference.
     * @param value Value to set for the includesDemoData property.
     */
    public void setIncludesDemoData(@jakarta.annotation.Nullable final Boolean value) {
        this.includesDemoData = value;
    }
    /**
     * Sets the leadOutcomes property value. Current outcomes for non-deleted, non-demo leads created in the selected period.
     * @param value Value to set for the leadOutcomes property.
     */
    public void setLeadOutcomes(@jakarta.annotation.Nullable final CustomerLeadOutcomes value) {
        this.leadOutcomes = value;
    }
    /**
     * Sets the leadTrend property value. Measures lead creation, qualification, and conversion activity within one reporting time bucket.
     * @param value Value to set for the leadTrend property.
     */
    public void setLeadTrend(@jakarta.annotation.Nullable final CustomerLeadTrend value) {
        this.leadTrend = value;
    }
    /**
     * Sets the previousOutcomes property value. Current outcomes for non-deleted, non-demo leads created in the selected period.
     * @param value Value to set for the previousOutcomes property.
     */
    public void setPreviousOutcomes(@jakarta.annotation.Nullable final CustomerLeadOutcomes value) {
        this.previousOutcomes = value;
    }
    /**
     * Sets the sourceName property value. Name of the source when the report covers a single source.
     * @param value Value to set for the sourceName property.
     */
    public void setSourceName(@jakarta.annotation.Nullable final String value) {
        this.sourceName = value;
    }
}
