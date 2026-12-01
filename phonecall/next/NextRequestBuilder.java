package ai.leadping.openapi.phonecall.next;

import ai.leadping.openapi.phonecall.next.item.WithRequestItemRequestBuilder;
import ai.leadping.openapi.phonecall.next.mobile.MobileRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
/**
 * Builds and executes requests for operations under /phone-call/next
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NextRequestBuilder extends BaseRequestBuilder {
    /**
     * The mobile property
     * @return a {@link MobileRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MobileRequestBuilder mobile() {
        return new MobileRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the ai.leadping.openapi.phoneCall.next.item collection
     * @param requestId The identifier to reuse when retrying the same request.
     * @return a {@link WithRequestItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithRequestItemRequestBuilder byRequestId(@jakarta.annotation.Nonnull final UUID requestId) {
        Objects.requireNonNull(requestId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("requestId", requestId);
        return new WithRequestItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link NextRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public NextRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/phone-call/next", pathParameters);
    }
    /**
     * Instantiates a new {@link NextRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public NextRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/phone-call/next", rawUrl);
    }
}
