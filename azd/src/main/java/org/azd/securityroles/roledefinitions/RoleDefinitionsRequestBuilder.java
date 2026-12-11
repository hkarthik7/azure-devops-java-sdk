package org.azd.securityroles.roledefinitions;

import org.azd.abstractions.BaseRequestBuilder;
import org.azd.authentication.AccessTokenCredential;
import org.azd.common.ApiVersion;
import org.azd.exceptions.AzDException;
import org.azd.securityroles.types.RoleDefinitions;

import java.util.concurrent.CompletableFuture;

/**
 * Provides methods to retrieve security role definitions.
 */
public class RoleDefinitionsRequestBuilder extends BaseRequestBuilder {
    /**
     * Creates a role definitions request builder.
     *
     * @param organizationUrl       Azure DevOps organization URL.
     * @param accessTokenCredential Access token credential.
     */
    public RoleDefinitionsRequestBuilder(String organizationUrl, AccessTokenCredential accessTokenCredential) {
        super(organizationUrl, accessTokenCredential, "securityroles", "f4cc9a86-453c-48d2-b44d-d3bd5c105f4f",
                ApiVersion.SECURITY_ROLES);
    }

    /**
     * Gets the role definitions available in a scope.
     *
     * @param scopeId Id of the scope.
     * @return Role definitions for the scope.
     * @throws AzDException Default API exception handler.
     */
    public CompletableFuture<RoleDefinitions> listAsync(String scopeId) throws AzDException {
        return builder()
                .serviceEndpoint("scopeId", scopeId)
                .build()
                .executeAsync(RoleDefinitions.class);
    }

    /**
     * Gets the role definitions available in a scope.
     *
     * @param scopeId Id of the scope.
     * @return Role definitions for the scope.
     * @throws AzDException Default API exception handler.
     */
    public RoleDefinitions list(String scopeId) throws AzDException {
        return builder()
                .serviceEndpoint("scopeId", scopeId)
                .build()
                .execute(RoleDefinitions.class);
    }
}
