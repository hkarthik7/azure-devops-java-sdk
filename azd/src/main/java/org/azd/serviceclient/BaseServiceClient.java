package org.azd.serviceclient;

import org.azd.abstractions.proxy.ProxyProvider;
import org.azd.accounts.AccountsRequestBuilder;
import org.azd.artifacts.ArtifactsRequestBuilder;
import org.azd.artifactspackagetypes.ArtifactsPackageTypesRequestBuilder;
import org.azd.authentication.AccessTokenCredential;
import org.azd.build.BuildBaseRequestBuilder;
import org.azd.common.ResourceId;
import org.azd.configurations.ClientConfigurationRequestBuilder;
import org.azd.core.CoreRequestBuilder;
import org.azd.dashboard.DashboardRequestBuilder;
import org.azd.distributedtask.DistributedTaskRequestBuilder;
import org.azd.exceptions.AzDException;
import org.azd.extensionmanagement.ExtensionManagementRequestBuilder;
import org.azd.featuremanagement.FeatureManagementRequestBuilder;
import org.azd.git.GitBaseRequestBuilder;
import org.azd.graph.GraphRequestBuilder;
import org.azd.helpers.HelpersRequestBuilder;
import org.azd.locations.LocationsBaseRequestBuilder;
import org.azd.memberentitlementmanagement.MemberEntitlementManagementRequestBuilder;
import org.azd.oauth.OAuthAccessTokenBuilder;
import org.azd.pipelines.PipelinesBaseRequestBuilder;
import org.azd.policy.PolicyRequestBuilder;
import org.azd.release.ReleaseBaseRequestBuilder;
import org.azd.security.SecurityRequestBuilder;
import org.azd.securityroles.SecurityRolesRequestBuilder;
import org.azd.serviceendpoint.ServiceEndpointRequestBuilder;
import org.azd.servicehooks.ServiceHooksRequestBuilder;
import org.azd.test.TestRequestBuilder;
import org.azd.wiki.WikiRequestBuilder;
import org.azd.work.WorkRequestBuilder;
import org.azd.workitemtracking.WorkItemTrackingRequestBuilder;

import java.net.URI;
import java.util.Objects;

/**
 * Concrete implementation of AzD service client. Responsible for creating the respective location url based on
 * organization url given and return the corresponding request builders.
 */
public class BaseServiceClient implements AzDServiceClient {
    /**
     * Access token credential.
     */
    private final AccessTokenCredential accessTokenCredential;
    /**
     * Organization url.
     */
    private final String organizationUrl;

    /**
     * Default constructor.
     *
     * @param accessTokenCredential Access token credential. {@link AccessTokenCredential}
     */
    public BaseServiceClient(AccessTokenCredential accessTokenCredential) {
        this.accessTokenCredential = Objects.requireNonNull(accessTokenCredential, "Access token credential cannot be null.");
        this.organizationUrl = Objects.requireNonNull(accessTokenCredential.getOrganizationUrl(), "Organization url cannot be null.");
        ProxyProvider.configure(this.organizationUrl);
    }

    /**
     * Request builder for accounts Api.
     *
     * @return Accounts base request builder. {@link AccountsRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/account/accounts?view=azure-devops-rest-7.1">Accounts</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public AccountsRequestBuilder accounts() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.ACCOUNT);
        // Remove the organization name from the request url.
        var pathToRemove = URI.create(locationUrl).getPath();
        // Accounts url doesn't return the correct url if sent with organization name.
        locationUrl = locationUrl.replace(pathToRemove, "");
        return new AccountsRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for artifacts Api.
     *
     * @return Artifacts base request builder. {@link ArtifactsRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/artifacts/feed-management?view=azure-devops-rest-7.1">Artifacts</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public ArtifactsRequestBuilder artifacts() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.PACKAGING);
        return new ArtifactsRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for artifacts package types Api.
     *
     * @return Artifacts Package Types base request builder. {@link ArtifactsPackageTypesRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/artifactspackagetypes/maven?view=azure-devops-rest-7.1">Artifacts Package Types</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public ArtifactsPackageTypesRequestBuilder artifactsPackageTypes() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.MAVEN);
        return new ArtifactsPackageTypesRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for build Api.
     *
     * @return Builds base request builder. {@link BuildBaseRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/build/?view=azure-devops-rest-7.1">Build</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public BuildBaseRequestBuilder build() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.BUILD);
        return new BuildBaseRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for configuring the AzD service client.
     *
     * @return Configuration request builder. {@link ClientConfigurationRequestBuilder}
     */
    @Override
    public ClientConfigurationRequestBuilder configuration() {
        return new ClientConfigurationRequestBuilder();
    }

    /**
     * Request builder for core Api.
     *
     * @return Core request builder. {@link CoreRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/core/?view=azure-devops-rest-7.1">Core</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public CoreRequestBuilder core() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.CORE);
        return new CoreRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Dashboard Api.
     *
     * @return Dashboard request builder. {@link DashboardRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/dashboard/?view=azure-devops-rest-7.2">Dashboard</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public DashboardRequestBuilder dashboard() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.DASHBOARD);
        return new DashboardRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for distributed task Api.
     *
     * @return Distributed task request builder. {@link DistributedTaskRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/distributedtask/?view=azure-devops-rest-7.1">Distributed Task</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public DistributedTaskRequestBuilder distributedTask() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.DISTRIBUTED_TASK);
        return new DistributedTaskRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for extension management Api.
     *
     * @return Extension management request builder. {@link ExtensionManagementRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/extensionmanagement/installed-extensions?view=azure-devops-rest-7.1">Extension Management</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public ExtensionManagementRequestBuilder extensionManagement() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.EXTENSION_MANAGEMENT);
        return new ExtensionManagementRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for feature management Api.
     * NOTE: This is an unpublished Api.
     *
     * @return Feature management request builder. {@link FeatureManagementRequestBuilder}
     * @throws AzDException Default Api exception handler
     */
    @Override
    public FeatureManagementRequestBuilder featureManagement() throws AzDException {
        return new FeatureManagementRequestBuilder(organizationUrl, accessTokenCredential);
    }

    /**
     * Organization url.
     *
     * @return Returns the organization url.
     */
    @Override
    public String getOrganizationUrl() {
        return organizationUrl;
    }

    /**
     * Request builder for Git Api.
     *
     * @return Git base request builder. {@link GitBaseRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/git/?view=azure-devops-rest-7.1">Git</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public GitBaseRequestBuilder git() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.GIT);
        return new GitBaseRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Graph Api.
     *
     * @return Graph request builder. {@link GraphRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/graph/?view=azure-devops-rest-7.1">Graph</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public GraphRequestBuilder graph() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.GRAPH);
        return new GraphRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Helper class request builder.
     *
     * @return HelpersRequestBuilder {@link HelpersRequestBuilder}
     */
    @Override
    public HelpersRequestBuilder helpers() {
        return new HelpersRequestBuilder(organizationUrl, accessTokenCredential);
    }

    /**
     * Request builder for locations Api.
     *
     * @return Location base request builder. {@link LocationsBaseRequestBuilder}
     * @throws AzDException Default Api exception handler
     */
    @Override
    public LocationsBaseRequestBuilder locations() throws AzDException {
        return new LocationsBaseRequestBuilder(organizationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Member entitlement management Api.
     *
     * @return Member entitlement management request builder. {@link MemberEntitlementManagementRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/memberentitlementmanagement/?view=azure-devops-rest-7.1">Member Entitlement Management</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public MemberEntitlementManagementRequestBuilder memberEntitlementManagement() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.MEMBER_ENTITLEMENT_MANAGEMENT);
        return new MemberEntitlementManagementRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for OAuth access token creation.
     *
     * @return OAuth access token builder.  {@link OAuthAccessTokenBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/azure/devops/integrate/get-started/authentication/oauth?toc=%2Fazure%2Fdevops%2Fmarketplace-extensibility%2Ftoc.json&view=azure-devops">OAuth2.0</a>
     */
    @Override
    public OAuthAccessTokenBuilder oauth() {
        return new OAuthAccessTokenBuilder();
    }

    /**
     * Request builder for Pipelines Api.
     *
     * @return Pipelines request builder. {@link PipelinesBaseRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/pipelines/?view=azure-devops-rest-7.1">Pipelines</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public PipelinesBaseRequestBuilder pipelines() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.PIPELINES);
        return new PipelinesBaseRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Policy Api.
     *
     * @return Policy request builder {@link PolicyRequestBuilder}
     * @see <a href="https://learn.microsoft.com/en-us/rest/api/azure/devops/policy/?view=azure-devops-rest-7.1">Policy</a>
     * @throws AzDException Default Api exception handler
     */
    @Override
    public PolicyRequestBuilder policy() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.POLICY);
        return new PolicyRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Release Api.
     *
     * @return Release Request builder {@link ReleaseBaseRequestBuilder}
     */
    @Override
    public ReleaseBaseRequestBuilder release() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.RELEASE);
        return new ReleaseBaseRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Security Api.
     *
     * @return Security Request builder {@link SecurityRequestBuilder}
     * @throws AzDException Default Api exception handler
     */
    @Override
    public SecurityRequestBuilder security() throws AzDException {
        return new SecurityRequestBuilder(organizationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Security Roles APIs.
     *
     * @return Security roles request builder.
     * @throws AzDException Default API exception handler.
     */
    @Override
    public SecurityRolesRequestBuilder securityRoles() throws AzDException {
        return new SecurityRolesRequestBuilder(organizationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Service endpoint Api.
     *
     * @return Service endpoint Request builder {@link ServiceEndpointRequestBuilder}
     * @throws AzDException Default Api exception handler
     */
    @Override
    public ServiceEndpointRequestBuilder serviceEndpoint() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.SERVICE_ENDPOINT);
        return new ServiceEndpointRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Service hooks Api.
     *
     * @return Service hooks Request builder {@link ServiceHooksRequestBuilder}
     * @throws AzDException Default Api exception handler
     */
    @Override
    public ServiceHooksRequestBuilder serviceHooks() {
        return new ServiceHooksRequestBuilder(organizationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Test Api.
     *
     * @return Test Request builder {@link TestRequestBuilder}
     * @throws AzDException Default Api exception handler
     */
    @Override
    public TestRequestBuilder test() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.TEST_ID);
        return new TestRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Wiki Api.
     *
     * @return Wiki Request builder {@link WikiRequestBuilder}
     * @throws AzDException Default Api exception handler
     */
    @Override
    public WikiRequestBuilder wiki() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.WIKI);
        return new WikiRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Work Api.
     *
     * @return Work Request builder {@link WorkRequestBuilder}
     * @throws AzDException Default Api exception handler
     */
    @Override
    public WorkRequestBuilder work() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.WORK);
        return new WorkRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Request builder for Work item tracking Api.
     *
     * @return Work item tracking Request builder {@link WorkItemTrackingRequestBuilder}
     * @throws AzDException Default Api exception handler
     */
    @Override
    public WorkItemTrackingRequestBuilder workItemTracking() throws AzDException {
        var locationUrl = getLocationUrl(ResourceId.WIT);
        return new WorkItemTrackingRequestBuilder(locationUrl, accessTokenCredential);
    }

    /**
     * Access token credential object.
     *
     * @return Access token credential object. {@link AccessTokenCredential}
     */
    @Override
    public AccessTokenCredential accessTokenCredential() {
        return accessTokenCredential;
    }

    /**
     * Helper method to create the location url based on resource id.
     *
     * @param resourceId Pass the resource id. {@link ResourceId}
     * @return Location url.
     * @throws AzDException Default Api exception handler
     */
    private String getLocationUrl(String resourceId) throws AzDException {
        if (resourceId == null || resourceId.isEmpty())
            throw new IllegalArgumentException("Resource Id cannot be empty.");
        return locations().getUrl(resourceId);
    }
}
