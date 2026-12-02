package ai.leadping.openapi.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * A page of inbox conversations with optional action counts and refresh timing.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConversationPage implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The continuationToken property
     */
    private String continuationToken;
    /**
     * Time until a scheduled eligibility change, excluding periodic score re-ranking.
     */
    private String eligibilityRefreshAfter;
    /**
     * The items property
     */
    private java.util.List<ConversationResponse> items;
    /**
     * Visible unanswered conversations, capped at ReplyCountDisplayLimit + 1. Included on request.
     */
    private Integer needsReplyCount;
    /**
     * The authorized conversation IDs included in the capped reply count.
     */
    private java.util.List<String> needsReplyIds;
    /**
     * The pageSize property
     */
    private Integer pageSize;
    /**
     * Time remaining until a scheduled action or contact window could change this page, measured on the server.
     */
    private String refreshAfter;
    /**
     * Describes conversation data returned by Leadping.
     */
    private ConversationPageSelectedConversation selectedConversation;
    /**
     * The totalCount property
     */
    private Integer totalCount;
    /**
     * Instantiates a new {@link ConversationPage} and sets the default values.
     */
    public ConversationPage() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConversationPage}
     */
    @jakarta.annotation.Nonnull
    public static ConversationPage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConversationPage();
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
     * Gets the continuationToken property value. The continuationToken property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContinuationToken() {
        return this.continuationToken;
    }
    /**
     * Gets the eligibilityRefreshAfter property value. Time until a scheduled eligibility change, excluding periodic score re-ranking.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEligibilityRefreshAfter() {
        return this.eligibilityRefreshAfter;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("continuationToken", (n) -> { this.setContinuationToken(n.getStringValue()); });
        deserializerMap.put("eligibilityRefreshAfter", (n) -> { this.setEligibilityRefreshAfter(n.getStringValue()); });
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(ConversationResponse::createFromDiscriminatorValue)); });
        deserializerMap.put("needsReplyCount", (n) -> { this.setNeedsReplyCount(n.getIntegerValue()); });
        deserializerMap.put("needsReplyIds", (n) -> { this.setNeedsReplyIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("pageSize", (n) -> { this.setPageSize(n.getIntegerValue()); });
        deserializerMap.put("refreshAfter", (n) -> { this.setRefreshAfter(n.getStringValue()); });
        deserializerMap.put("selectedConversation", (n) -> { this.setSelectedConversation(n.getObjectValue(ConversationPageSelectedConversation::createFromDiscriminatorValue)); });
        deserializerMap.put("totalCount", (n) -> { this.setTotalCount(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the items property value. The items property
     * @return a {@link java.util.List<ConversationResponse>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ConversationResponse> getItems() {
        return this.items;
    }
    /**
     * Gets the needsReplyCount property value. Visible unanswered conversations, capped at ReplyCountDisplayLimit + 1. Included on request.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getNeedsReplyCount() {
        return this.needsReplyCount;
    }
    /**
     * Gets the needsReplyIds property value. The authorized conversation IDs included in the capped reply count.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getNeedsReplyIds() {
        return this.needsReplyIds;
    }
    /**
     * Gets the pageSize property value. The pageSize property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPageSize() {
        return this.pageSize;
    }
    /**
     * Gets the refreshAfter property value. Time remaining until a scheduled action or contact window could change this page, measured on the server.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRefreshAfter() {
        return this.refreshAfter;
    }
    /**
     * Gets the selectedConversation property value. Describes conversation data returned by Leadping.
     * @return a {@link ConversationPageSelectedConversation}
     */
    @jakarta.annotation.Nullable
    public ConversationPageSelectedConversation getSelectedConversation() {
        return this.selectedConversation;
    }
    /**
     * Gets the totalCount property value. The totalCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTotalCount() {
        return this.totalCount;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("continuationToken", this.getContinuationToken());
        writer.writeStringValue("eligibilityRefreshAfter", this.getEligibilityRefreshAfter());
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeIntegerValue("needsReplyCount", this.getNeedsReplyCount());
        writer.writeCollectionOfPrimitiveValues("needsReplyIds", this.getNeedsReplyIds());
        writer.writeIntegerValue("pageSize", this.getPageSize());
        writer.writeStringValue("refreshAfter", this.getRefreshAfter());
        writer.writeObjectValue("selectedConversation", this.getSelectedConversation());
        writer.writeIntegerValue("totalCount", this.getTotalCount());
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
     * Sets the continuationToken property value. The continuationToken property
     * @param value Value to set for the continuationToken property.
     */
    public void setContinuationToken(@jakarta.annotation.Nullable final String value) {
        this.continuationToken = value;
    }
    /**
     * Sets the eligibilityRefreshAfter property value. Time until a scheduled eligibility change, excluding periodic score re-ranking.
     * @param value Value to set for the eligibilityRefreshAfter property.
     */
    public void setEligibilityRefreshAfter(@jakarta.annotation.Nullable final String value) {
        this.eligibilityRefreshAfter = value;
    }
    /**
     * Sets the items property value. The items property
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<ConversationResponse> value) {
        this.items = value;
    }
    /**
     * Sets the needsReplyCount property value. Visible unanswered conversations, capped at ReplyCountDisplayLimit + 1. Included on request.
     * @param value Value to set for the needsReplyCount property.
     */
    public void setNeedsReplyCount(@jakarta.annotation.Nullable final Integer value) {
        this.needsReplyCount = value;
    }
    /**
     * Sets the needsReplyIds property value. The authorized conversation IDs included in the capped reply count.
     * @param value Value to set for the needsReplyIds property.
     */
    public void setNeedsReplyIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.needsReplyIds = value;
    }
    /**
     * Sets the pageSize property value. The pageSize property
     * @param value Value to set for the pageSize property.
     */
    public void setPageSize(@jakarta.annotation.Nullable final Integer value) {
        this.pageSize = value;
    }
    /**
     * Sets the refreshAfter property value. Time remaining until a scheduled action or contact window could change this page, measured on the server.
     * @param value Value to set for the refreshAfter property.
     */
    public void setRefreshAfter(@jakarta.annotation.Nullable final String value) {
        this.refreshAfter = value;
    }
    /**
     * Sets the selectedConversation property value. Describes conversation data returned by Leadping.
     * @param value Value to set for the selectedConversation property.
     */
    public void setSelectedConversation(@jakarta.annotation.Nullable final ConversationPageSelectedConversation value) {
        this.selectedConversation = value;
    }
    /**
     * Sets the totalCount property value. The totalCount property
     * @param value Value to set for the totalCount property.
     */
    public void setTotalCount(@jakarta.annotation.Nullable final Integer value) {
        this.totalCount = value;
    }
}
