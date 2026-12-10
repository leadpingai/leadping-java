package ai.leadping.openapi.analytics.my.sources;

import ai.leadping.openapi.analytics.my.sources.item.WithSourceItemRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /analytics/my/sources
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SourcesRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the ai.leadping.openapi.analytics.my.sources.item collection
     * @param sourceId The lead source to report on.
     * @return a {@link WithSourceItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithSourceItemRequestBuilder bySourceId(@jakarta.annotation.Nonnull final String sourceId) {
        Objects.requireNonNull(sourceId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("sourceId", sourceId);
        return new WithSourceItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link SourcesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SourcesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/analytics/my/sources", pathParameters);
    }
    /**
     * Instantiates a new {@link SourcesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SourcesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/analytics/my/sources", rawUrl);
    }
}
