package ai.leadping.openapi.organizations.apikeys;

import ai.leadping.openapi.organizations.apikeys.item.ApiKeysItemRequestBuilder;
import ai.leadping.openapi.organizations.apikeys.my.MyRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /organizations/api-keys
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiKeysRequestBuilder extends BaseRequestBuilder {
    /**
     * The my property
     * @return a {@link MyRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MyRequestBuilder my() {
        return new MyRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the ai.leadping.openapi.organizations.apiKeys.item collection
     * @param id Identifier of the organization API key to preview.
     * @return a {@link ApiKeysItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ApiKeysItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new ApiKeysItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ApiKeysRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ApiKeysRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/api-keys", pathParameters);
    }
    /**
     * Instantiates a new {@link ApiKeysRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ApiKeysRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/api-keys", rawUrl);
    }
}
