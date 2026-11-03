package org.azd.securityroles.roleassignments;

import org.azd.abstractions.BaseRequestBuilder;
import org.azd.authentication.AccessTokenCredential;
import org.azd.common.ApiVersion;
import org.azd.exceptions.AzDException;
import org.azd.securityroles.types.RoleAssignments;

import java.util.concurrent.CompletableFuture;

public class RoleAssignmentsRequestBuilder extends BaseRequestBuilder {
    public RoleAssignmentsRequestBuilder(String organizationUrl, AccessTokenCredential accessTokenCredential) {
        super(organizationUrl, accessTokenCredential, "securityroles", "9461c234-c84c-4ed2-b918-2f0f92ad0a35", ApiVersion.SECURITY_ROLES);
    }

    public CompletableFuture<RoleAssignments> listAsync(String scopeId, String resourceId) throws AzDException {
        return builder()
                .serviceEndpoint("scopeId", scopeId)
                .serviceEndpoint("resourceId", resourceId)
                .build()
                .executeAsync(RoleAssignments.class);
    }
}
