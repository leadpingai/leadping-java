package ai.leadping.openapi.sms.organizations.item;

import ai.leadping.openapi.sms.organizations.item.scheduled.ScheduledRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /sms/organizations/{organizationId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithOrganizationItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The scheduled property
     * @return a {@link ScheduledRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ScheduledRequestBuilder scheduled() {
        return new ScheduledRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithOrganizationItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithOrganizationItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/sms/organizations/{organizationId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithOrganizationItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithOrganizationItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/sms/organizations/{organizationId}", rawUrl);
    }
}
