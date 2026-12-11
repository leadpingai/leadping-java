package ai.leadping.openapi.organizations.item;

import ai.leadping.openapi.organizations.item.calling.CallingRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /organizations/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationsItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The calling property
     * @return a {@link CallingRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CallingRequestBuilder calling() {
        return new CallingRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link OrganizationsItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public OrganizationsItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{id}", pathParameters);
    }
    /**
     * Instantiates a new {@link OrganizationsItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public OrganizationsItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/organizations/{id}", rawUrl);
    }
}
