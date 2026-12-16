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
 * Aggregates an organization&apos;s lead performance, response speed, communication usage, automation health, and activation insights.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomerAnalyticsResponse implements AdditionalDataHolder, Parsable {
    /**
     * Summarizes an organization&apos;s progress and blockers across onboarding, billing, telephony, compliance, and launch readiness.
     */
    private CustomerActivationHealth activationHealth;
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
     * Date and time when this Leadping customer analytics was generated.
     */
    private OffsetDateTime generatedAt;
    /**
     * Whether the report includes demo data, subject to the current display preference.
     */
    private Boolean includesDemoData;
    /**
     * Current outcomes for non-deleted, non-demo leads created in the selected period.
     */
    private CustomerLeadOutcomes leadOutcomes;
    /**
     * Collection of lead sources included with this Leadping customer analytics.
     */
    private java.util.List<CustomerLeadSourceBreakdown> leadSources;
    /**
     * Measures lead creation, qualification, and conversion activity within one reporting time bucket.
     */
    private CustomerLeadTrend leadTrend;
    /**
     * Date and time when this Leadping customer analytics was needs attention.
     */
    private java.util.List<CustomerNeedsAttentionItem> needsAttention;
    /**
     * Period totals and daily or weekly communication trends.
     */
    private CommunicationPerformance performance;
    /**
     * Current outcomes for non-deleted, non-demo leads created in the selected period.
     */
    private CustomerLeadOutcomes previousOutcomes;
    /**
     * Defines the inclusive reporting window and comparison window used to calculate Leadping analytics.
     */
    private AnalyticsDateRange range;
    /**
     * Measures how quickly and consistently an organization responds to leads across supported communication channels.
     */
    private CustomerResponseMetrics responseMetrics;
    /**
     * Lead intake and conversions for each configured source.
     */
    private java.util.List<SourceMetricsRow> sourceMetrics;
    /**
     * Name of the source when the report covers a single source.
     */
    private String sourceName;
    /**
     * Summarizes an organization&apos;s primary lead, response, communication, and conversion KPIs for the selected period.
     */
    private CustomerAnalyticsSummary summary;
    /**
     * Selected-period lead outcomes by current assignee for each organization user.
     */
    private java.util.List<UserMetricsRow> userMetrics;
    /**
     * Instantiates a new {@link CustomerAnalyticsResponse} and sets the default values.
     */
    public CustomerAnalyticsResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomerAnalyticsResponse}
     */
    @jakarta.annotation.Nonnull
    public static CustomerAnalyticsResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomerAnalyticsResponse();
    }
    /**
     * Gets the activationHealth property value. Summarizes an organization&apos;s progress and blockers across onboarding, billing, telephony, compliance, and launch readiness.
     * @return a {@link CustomerActivationHealth}
     */
    @jakarta.annotation.Nullable
    public CustomerActivationHealth getActivationHealth() {
        return this.activationHealth;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("activationHealth", (n) -> { this.setActivationHealth(n.getObjectValue(CustomerActivationHealth::createFromDiscriminatorValue)); });
        deserializerMap.put("automationHealth", (n) -> { this.setAutomationHealth(n.getObjectValue(CustomerAutomationHealth::createFromDiscriminatorValue)); });
        deserializerMap.put("automationMetrics", (n) -> { this.setAutomationMetrics(n.getCollectionOfObjectValues(AutomationMetricsRow::createFromDiscriminatorValue)); });
        deserializerMap.put("communicationUsage", (n) -> { this.setCommunicationUsage(n.getObjectValue(CustomerCommunicationUsage::createFromDiscriminatorValue)); });
        deserializerMap.put("generatedAt", (n) -> { this.setGeneratedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("includesDemoData", (n) -> { this.setIncludesDemoData(n.getBooleanValue()); });
        deserializerMap.put("leadOutcomes", (n) -> { this.setLeadOutcomes(n.getObjectValue(CustomerLeadOutcomes::createFromDiscriminatorValue)); });
        deserializerMap.put("leadSources", (n) -> { this.setLeadSources(n.getCollectionOfObjectValues(CustomerLeadSourceBreakdown::createFromDiscriminatorValue)); });
        deserializerMap.put("leadTrend", (n) -> { this.setLeadTrend(n.getObjectValue(CustomerLeadTrend::createFromDiscriminatorValue)); });
        deserializerMap.put("needsAttention", (n) -> { this.setNeedsAttention(n.getCollectionOfObjectValues(CustomerNeedsAttentionItem::createFromDiscriminatorValue)); });
        deserializerMap.put("performance", (n) -> { this.setPerformance(n.getObjectValue(CommunicationPerformance::createFromDiscriminatorValue)); });
        deserializerMap.put("previousOutcomes", (n) -> { this.setPreviousOutcomes(n.getObjectValue(CustomerLeadOutcomes::createFromDiscriminatorValue)); });
        deserializerMap.put("range", (n) -> { this.setRange(n.getObjectValue(AnalyticsDateRange::createFromDiscriminatorValue)); });
        deserializerMap.put("responseMetrics", (n) -> { this.setResponseMetrics(n.getObjectValue(CustomerResponseMetrics::createFromDiscriminatorValue)); });
        deserializerMap.put("sourceMetrics", (n) -> { this.setSourceMetrics(n.getCollectionOfObjectValues(SourceMetricsRow::createFromDiscriminatorValue)); });
        deserializerMap.put("sourceName", (n) -> { this.setSourceName(n.getStringValue()); });
        deserializerMap.put("summary", (n) -> { this.setSummary(n.getObjectValue(CustomerAnalyticsSummary::createFromDiscriminatorValue)); });
        deserializerMap.put("userMetrics", (n) -> { this.setUserMetrics(n.getCollectionOfObjectValues(UserMetricsRow::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the generatedAt property value. Date and time when this Leadping customer analytics was generated.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getGeneratedAt() {
        return this.generatedAt;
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
     * Gets the leadSources property value. Collection of lead sources included with this Leadping customer analytics.
     * @return a {@link java.util.List<CustomerLeadSourceBreakdown>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomerLeadSourceBreakdown> getLeadSources() {
        return this.leadSources;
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
     * Gets the needsAttention property value. Date and time when this Leadping customer analytics was needs attention.
     * @return a {@link java.util.List<CustomerNeedsAttentionItem>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomerNeedsAttentionItem> getNeedsAttention() {
        return this.needsAttention;
    }
    /**
     * Gets the performance property value. Period totals and daily or weekly communication trends.
     * @return a {@link CommunicationPerformance}
     */
    @jakarta.annotation.Nullable
    public CommunicationPerformance getPerformance() {
        return this.performance;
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
     * Gets the range property value. Defines the inclusive reporting window and comparison window used to calculate Leadping analytics.
     * @return a {@link AnalyticsDateRange}
     */
    @jakarta.annotation.Nullable
    public AnalyticsDateRange getRange() {
        return this.range;
    }
    /**
     * Gets the responseMetrics property value. Measures how quickly and consistently an organization responds to leads across supported communication channels.
     * @return a {@link CustomerResponseMetrics}
     */
    @jakarta.annotation.Nullable
    public CustomerResponseMetrics getResponseMetrics() {
        return this.responseMetrics;
    }
    /**
     * Gets the sourceMetrics property value. Lead intake and conversions for each configured source.
     * @return a {@link java.util.List<SourceMetricsRow>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SourceMetricsRow> getSourceMetrics() {
        return this.sourceMetrics;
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
     * Gets the summary property value. Summarizes an organization&apos;s primary lead, response, communication, and conversion KPIs for the selected period.
     * @return a {@link CustomerAnalyticsSummary}
     */
    @jakarta.annotation.Nullable
    public CustomerAnalyticsSummary getSummary() {
        return this.summary;
    }
    /**
     * Gets the userMetrics property value. Selected-period lead outcomes by current assignee for each organization user.
     * @return a {@link java.util.List<UserMetricsRow>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<UserMetricsRow> getUserMetrics() {
        return this.userMetrics;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("activationHealth", this.getActivationHealth());
        writer.writeObjectValue("automationHealth", this.getAutomationHealth());
        writer.writeCollectionOfObjectValues("automationMetrics", this.getAutomationMetrics());
        writer.writeObjectValue("communicationUsage", this.getCommunicationUsage());
        writer.writeOffsetDateTimeValue("generatedAt", this.getGeneratedAt());
        writer.writeBooleanValue("includesDemoData", this.getIncludesDemoData());
        writer.writeObjectValue("leadOutcomes", this.getLeadOutcomes());
        writer.writeCollectionOfObjectValues("leadSources", this.getLeadSources());
        writer.writeObjectValue("leadTrend", this.getLeadTrend());
        writer.writeCollectionOfObjectValues("needsAttention", this.getNeedsAttention());
        writer.writeObjectValue("performance", this.getPerformance());
        writer.writeObjectValue("previousOutcomes", this.getPreviousOutcomes());
        writer.writeObjectValue("range", this.getRange());
        writer.writeObjectValue("responseMetrics", this.getResponseMetrics());
        writer.writeCollectionOfObjectValues("sourceMetrics", this.getSourceMetrics());
        writer.writeStringValue("sourceName", this.getSourceName());
        writer.writeObjectValue("summary", this.getSummary());
        writer.writeCollectionOfObjectValues("userMetrics", this.getUserMetrics());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the activationHealth property value. Summarizes an organization&apos;s progress and blockers across onboarding, billing, telephony, compliance, and launch readiness.
     * @param value Value to set for the activationHealth property.
     */
    public void setActivationHealth(@jakarta.annotation.Nullable final CustomerActivationHealth value) {
        this.activationHealth = value;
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
     * Sets the generatedAt property value. Date and time when this Leadping customer analytics was generated.
     * @param value Value to set for the generatedAt property.
     */
    public void setGeneratedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.generatedAt = value;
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
     * Sets the leadSources property value. Collection of lead sources included with this Leadping customer analytics.
     * @param value Value to set for the leadSources property.
     */
    public void setLeadSources(@jakarta.annotation.Nullable final java.util.List<CustomerLeadSourceBreakdown> value) {
        this.leadSources = value;
    }
    /**
     * Sets the leadTrend property value. Measures lead creation, qualification, and conversion activity within one reporting time bucket.
     * @param value Value to set for the leadTrend property.
     */
    public void setLeadTrend(@jakarta.annotation.Nullable final CustomerLeadTrend value) {
        this.leadTrend = value;
    }
    /**
     * Sets the needsAttention property value. Date and time when this Leadping customer analytics was needs attention.
     * @param value Value to set for the needsAttention property.
     */
    public void setNeedsAttention(@jakarta.annotation.Nullable final java.util.List<CustomerNeedsAttentionItem> value) {
        this.needsAttention = value;
    }
    /**
     * Sets the performance property value. Period totals and daily or weekly communication trends.
     * @param value Value to set for the performance property.
     */
    public void setPerformance(@jakarta.annotation.Nullable final CommunicationPerformance value) {
        this.performance = value;
    }
    /**
     * Sets the previousOutcomes property value. Current outcomes for non-deleted, non-demo leads created in the selected period.
     * @param value Value to set for the previousOutcomes property.
     */
    public void setPreviousOutcomes(@jakarta.annotation.Nullable final CustomerLeadOutcomes value) {
        this.previousOutcomes = value;
    }
    /**
     * Sets the range property value. Defines the inclusive reporting window and comparison window used to calculate Leadping analytics.
     * @param value Value to set for the range property.
     */
    public void setRange(@jakarta.annotation.Nullable final AnalyticsDateRange value) {
        this.range = value;
    }
    /**
     * Sets the responseMetrics property value. Measures how quickly and consistently an organization responds to leads across supported communication channels.
     * @param value Value to set for the responseMetrics property.
     */
    public void setResponseMetrics(@jakarta.annotation.Nullable final CustomerResponseMetrics value) {
        this.responseMetrics = value;
    }
    /**
     * Sets the sourceMetrics property value. Lead intake and conversions for each configured source.
     * @param value Value to set for the sourceMetrics property.
     */
    public void setSourceMetrics(@jakarta.annotation.Nullable final java.util.List<SourceMetricsRow> value) {
        this.sourceMetrics = value;
    }
    /**
     * Sets the sourceName property value. Name of the source when the report covers a single source.
     * @param value Value to set for the sourceName property.
     */
    public void setSourceName(@jakarta.annotation.Nullable final String value) {
        this.sourceName = value;
    }
    /**
     * Sets the summary property value. Summarizes an organization&apos;s primary lead, response, communication, and conversion KPIs for the selected period.
     * @param value Value to set for the summary property.
     */
    public void setSummary(@jakarta.annotation.Nullable final CustomerAnalyticsSummary value) {
        this.summary = value;
    }
    /**
     * Sets the userMetrics property value. Selected-period lead outcomes by current assignee for each organization user.
     * @param value Value to set for the userMetrics property.
     */
    public void setUserMetrics(@jakarta.annotation.Nullable final java.util.List<UserMetricsRow> value) {
        this.userMetrics = value;
    }
}
