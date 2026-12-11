package org.azd.securityroles;

import org.azd.abstractions.BaseRequestBuilder;
import org.azd.authentication.AccessTokenCredential;
import org.azd.securityroles.roleassignments.RoleAssignmentsRequestBuilder;
import org.azd.securityroles.roledefinitions.RoleDefinitionsRequestBuilder;

/**
 * Provides access to Azure DevOps security role APIs.
 */
public class SecurityRolesRequestBuilder extends BaseRequestBuilder {
    /**
     * Creates a security roles request builder.
     *
     * @param organizationUrl       Azure DevOps organization URL.
     * @param accessTokenCredential Access token credential.
     */
    public SecurityRolesRequestBuilder(String organizationUrl, AccessTokenCredential accessTokenCredential) {
        super(organizationUrl, accessTokenCredential);
    }

    /**
     * Provides access to role assignments for resources.
     *
     * @return Role assignments request builder.
     */
    public RoleAssignmentsRequestBuilder roleAssignments() {
        return new RoleAssignmentsRequestBuilder(organizationUrl, accessTokenCredential);
    }

    /**
     * Provides access to role definitions for scopes.
     *
     * @return Role definitions request builder.
     */
    public RoleDefinitionsRequestBuilder roleDefinitions() {
        return new RoleDefinitionsRequestBuilder(organizationUrl, accessTokenCredential);
    }
}
