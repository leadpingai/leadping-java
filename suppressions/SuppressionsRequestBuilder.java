package ai.leadping.openapi.suppressions;

import ai.leadping.openapi.models.ProblemDetails;
import ai.leadping.openapi.models.SuppressionEntryRequest;
import ai.leadping.openapi.models.SuppressionUpsertResponse;
import ai.leadping.openapi.suppressions.admin.AdminRequestBuilder;
import ai.leadping.openapi.suppressions.all.AllRequestBuilder;
import ai.leadping.openapi.suppressions.check.CheckRequestBuilder;
import ai.leadping.openapi.suppressions.item.SuppressionsItemRequestBuilder;
import ai.leadping.openapi.suppressions.release.ReleaseRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /suppressions
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SuppressionsRequestBuilder extends BaseRequestBuilder {
    /**
     * The admin property
     * @return a {@link AdminRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AdminRequestBuilder admin() {
        return new AdminRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The all property
     * @return a {@link AllRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AllRequestBuilder all() {
        return new AllRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The check property
     * @return a {@link CheckRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CheckRequestBuilder check() {
        return new CheckRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The release property
     * @return a {@link ReleaseRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReleaseRequestBuilder release() {
        return new ReleaseRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the ai.leadping.openapi.suppressions.item collection
     * @param id The unique identifier of the suppression entry to retrieve.
     * @return a {@link SuppressionsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SuppressionsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new SuppressionsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link SuppressionsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SuppressionsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/suppressions", pathParameters);
    }
    /**
     * Instantiates a new {@link SuppressionsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SuppressionsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/suppressions", rawUrl);
    }
    /**
     * Creates the suppression if it does not exist. Matches within the current organization by channel, normalizedrecipient and suppression source. A matching entry keeps its ID and is updated or reactivated according tothe suppression history. The created field reports whether this request inserted the entry.
     * @param body Defines a recipient and communication channel to suppress, release, or check before Leadping sends outreach.
     * @return a {@link SuppressionUpsertResponse}
     * @throws ProblemDetails When receiving a 400 status code
     * @throws ProblemDetails When receiving a 401 status code
     * @throws ProblemDetails When receiving a 403 status code
     * @throws ProblemDetails When receiving a 404 status code
     * @throws ProblemDetails When receiving a 415 status code
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public SuppressionUpsertResponse post(@jakarta.annotation.Nonnull final SuppressionEntryRequest body) {
        return post(body, null);
    }
    /**
     * Creates the suppression if it does not exist. Matches within the current organization by channel, normalizedrecipient and suppression source. A matching entry keeps its ID and is updated or reactivated according tothe suppression history. The created field reports whether this request inserted the entry.
     * @param body Defines a recipient and communication channel to suppress, release, or check before Leadping sends outreach.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link SuppressionUpsertResponse}
     * @throws ProblemDetails When receiving a 400 status code
     * @throws ProblemDetails When receiving a 401 status code
     * @throws ProblemDetails When receiving a 403 status code
     * @throws ProblemDetails When receiving a 404 status code
     * @throws ProblemDetails When receiving a 415 status code
     * @throws ProblemDetails When receiving a 429 status code
     * @throws ProblemDetails When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public SuppressionUpsertResponse post(@jakarta.annotation.Nonnull final SuppressionEntryRequest body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("401", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("403", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("404", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("415", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("429", ProblemDetails::createFromDiscriminatorValue);
        errorMapping.put("500", ProblemDetails::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, SuppressionUpsertResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates the suppression if it does not exist. Matches within the current organization by channel, normalizedrecipient and suppression source. A matching entry keeps its ID and is updated or reactivated according tothe suppression history. The created field reports whether this request inserted the entry.
     * @param body Defines a recipient and communication channel to suppress, release, or check before Leadping sends outreach.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final SuppressionEntryRequest body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates the suppression if it does not exist. Matches within the current organization by channel, normalizedrecipient and suppression source. A matching entry keeps its ID and is updated or reactivated according tothe suppression history. The created field reports whether this request inserted the entry.
     * @param body Defines a recipient and communication channel to suppress, release, or check before Leadping sends outreach.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final SuppressionEntryRequest body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link SuppressionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SuppressionsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new SuppressionsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
