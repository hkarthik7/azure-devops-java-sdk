package org.azd.securityroles.roleassignments;

import org.azd.abstractions.BaseRequestBuilder;
import org.azd.authentication.AccessTokenCredential;
import org.azd.common.ApiVersion;
import org.azd.exceptions.AzDException;
import org.azd.http.ClientRequest;
import org.azd.securityroles.types.RoleAssignment;
import org.azd.securityroles.types.RoleAssignments;
import org.azd.securityroles.types.UserRoleAssignmentRef;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Provides methods to query and manage resource role assignments.
 */
public class RoleAssignmentsRequestBuilder extends BaseRequestBuilder {
    public RoleAssignmentsRequestBuilder(String organizationUrl, AccessTokenCredential accessTokenCredential) {
        super(organizationUrl, accessTokenCredential, "securityroles", "9461c234-c84c-4ed2-b918-2f0f92ad0a35", ApiVersion.SECURITY_ROLES);
    }

    /**
     * Gets role assignments for a resource.
     *
     * @param scopeId    Id of the assigned scope.
     * @param resourceId Id of the resource in the scope.
     * @return Role assignments for the resource.
     * @throws AzDException Default API exception handler.
     */
    public CompletableFuture<RoleAssignments> listAsync(String scopeId, String resourceId) throws AzDException {
        return assignmentsRequest(scopeId, resourceId)
                .build()
                .executeAsync(RoleAssignments.class);
    }

    /**
     * Gets role assignments for a resource.
     *
     * @param scopeId    Id of the assigned scope.
     * @param resourceId Id of the resource in the scope.
     * @return Role assignments for the resource.
     * @throws AzDException Default API exception handler.
     */
    public RoleAssignments list(String scopeId, String resourceId) throws AzDException {
        return assignmentsRequest(scopeId, resourceId)
                .build()
                .execute(RoleAssignments.class);
    }

    /**
     * Sets a role assignment on a resource.
     *
     * @param scopeId    Id of the assigned scope.
     * @param resourceId Id of the resource in the scope.
     * @param identityId Id of the identity receiving the assignment.
     * @param assignment Role assignment details.
     * @return The created role assignment.
     * @throws AzDException Default API exception handler.
     */
    public CompletableFuture<RoleAssignment> setAsync(String scopeId, String resourceId,
                                                       String identityId, UserRoleAssignmentRef assignment)
            throws AzDException {
        return assignmentsRequest(scopeId, resourceId)
                .serviceEndpoint("identityId", identityId)
                .PUT(assignment)
                .build()
                .executeAsync(RoleAssignment.class);
    }

    /**
     * Sets a role assignment on a resource.
     *
     * @param scopeId    Id of the assigned scope.
     * @param resourceId Id of the resource in the scope.
     * @param identityId Id of the identity receiving the assignment.
     * @param assignment Role assignment details.
     * @return The created role assignment.
     * @throws AzDException Default API exception handler.
     */
    public RoleAssignment set(String scopeId, String resourceId, String identityId,
                              UserRoleAssignmentRef assignment) throws AzDException {
        return assignmentsRequest(scopeId, resourceId)
                .serviceEndpoint("identityId", identityId)
                .PUT(assignment)
                .build()
                .execute(RoleAssignment.class);
    }

    /**
     * Sets role assignments on a resource.
     *
     * @param scopeId     Id of the assigned scope.
     * @param resourceId  Id of the resource in the scope.
     * @param assignments Roles and identities to assign.
     * @return The resulting role assignments.
     * @throws AzDException Default API exception handler.
     */
    public CompletableFuture<RoleAssignments> setAsync(String scopeId, String resourceId,
                                                        List<UserRoleAssignmentRef> assignments)
            throws AzDException {
        return setRequest(scopeId, resourceId, assignments, null)
                .executeAsync(RoleAssignments.class);
    }

    /**
     * Sets role assignments on a resource.
     *
     * @param scopeId     Id of the assigned scope.
     * @param resourceId  Id of the resource in the scope.
     * @param assignments Roles and identities to assign.
     * @return The resulting role assignments.
     * @throws AzDException Default API exception handler.
     */
    public RoleAssignments set(String scopeId, String resourceId,
                                List<UserRoleAssignmentRef> assignments) throws AzDException {
        return setRequest(scopeId, resourceId, assignments, null)
                .execute(RoleAssignments.class);
    }

    /**
     * Sets role assignments on a resource, optionally limiting assignments to the caller's identity domain.
     *
     * @param scopeId                       Id of the assigned scope.
     * @param resourceId                    Id of the resource in the scope.
     * @param assignments                   Roles and identities to assign.
     * @param limitToCallerIdentityDomain   Whether assignments are limited to the caller's identity domain.
     * @return The resulting role assignments.
     * @throws AzDException Default API exception handler.
     */
    public CompletableFuture<RoleAssignments> setAsync(String scopeId, String resourceId,
                                                        List<UserRoleAssignmentRef> assignments,
                                                        boolean limitToCallerIdentityDomain)
            throws AzDException {
        return setRequest(scopeId, resourceId, assignments, limitToCallerIdentityDomain)
                .executeAsync(RoleAssignments.class);
    }

    /**
     * Sets role assignments on a resource, optionally limiting assignments to the caller's identity domain.
     *
     * @param scopeId                     Id of the assigned scope.
     * @param resourceId                  Id of the resource in the scope.
     * @param assignments                 Roles and identities to assign.
     * @param limitToCallerIdentityDomain Whether assignments are limited to the caller's identity domain.
     * @return The resulting role assignments.
     * @throws AzDException Default API exception handler.
     */
    public RoleAssignments set(String scopeId, String resourceId,
                                List<UserRoleAssignmentRef> assignments,
                                boolean limitToCallerIdentityDomain) throws AzDException {
        return setRequest(scopeId, resourceId, assignments, limitToCallerIdentityDomain)
                .execute(RoleAssignments.class);
    }

    /**
     * Removes a role assignment from a resource.
     *
     * @param scopeId    Id of the assigned scope.
     * @param resourceId Id of the resource in the scope.
     * @param identityId Id of the identity whose assignment is removed.
     * @return Completion of the operation.
     * @throws AzDException Default API exception handler.
     */
    public CompletableFuture<Void> removeAsync(String scopeId, String resourceId, String identityId)
            throws AzDException {
        return assignmentsRequest(scopeId, resourceId)
                .serviceEndpoint("identityId", identityId)
                .DELETE()
                .build()
                .executePrimitiveAsync();
    }

    /**
     * Removes a role assignment from a resource.
     *
     * @param scopeId    Id of the assigned scope.
     * @param resourceId Id of the resource in the scope.
     * @param identityId Id of the identity whose assignment is removed.
     * @return Completion of the operation.
     * @throws AzDException Default API exception handler.
     */
    public Void remove(String scopeId, String resourceId, String identityId) throws AzDException {
        return assignmentsRequest(scopeId, resourceId)
                .serviceEndpoint("identityId", identityId)
                .DELETE()
                .build()
                .executePrimitive();
    }

    /**
     * Removes role assignments from a resource.
     *
     * @param scopeId     Id of the assigned scope.
     * @param resourceId  Id of the resource in the scope.
     * @param identityIds Ids of the identities whose assignments are removed.
     * @return Completion of the operation.
     * @throws AzDException Default API exception handler.
     */
    public CompletableFuture<Void> removeAsync(String scopeId, String resourceId, List<String> identityIds)
            throws AzDException {
        return assignmentsRequest(scopeId, resourceId)
                .PATCH(identityIds)
                .build()
                .executePrimitiveAsync();
    }

    /**
     * Removes role assignments from a resource.
     *
     * @param scopeId     Id of the assigned scope.
     * @param resourceId  Id of the resource in the scope.
     * @param identityIds Ids of the identities whose assignments are removed.
     * @return Completion of the operation.
     * @throws AzDException Default API exception handler.
     */
    public Void remove(String scopeId, String resourceId, List<String> identityIds) throws AzDException {
        return assignmentsRequest(scopeId, resourceId)
                .PATCH(identityIds)
                .build()
                .executePrimitive();
    }

    /**
     * Enables or disables inherited permissions for a resource.
     *
     * @param scopeId          Id of the assigned scope.
     * @param resourceId       Id of the resource in the scope.
     * @param inheritPermissions Whether permissions are inherited.
     * @return Completion of the operation.
     * @throws AzDException Default API exception handler.
     */
    public CompletableFuture<Void> changeInheritanceAsync(String scopeId, String resourceId, boolean inheritPermissions)
            throws AzDException {
        return assignmentsRequest(scopeId, resourceId)
                .query("inheritPermissions", inheritPermissions)
                .PATCH(null)
                .build()
                .executePrimitiveAsync();
    }

    /**
     * Enables or disables inherited permissions for a resource.
     *
     * @param scopeId           Id of the assigned scope.
     * @param resourceId        Id of the resource in the scope.
     * @param inheritPermissions Whether permissions are inherited.
     * @return Completion of the operation.
     * @throws AzDException Default API exception handler.
     */
    public Void changeInheritance(String scopeId, String resourceId, boolean inheritPermissions) throws AzDException {
        return assignmentsRequest(scopeId, resourceId)
                .query("inheritPermissions", inheritPermissions)
                .PATCH(null)
                .build()
                .executePrimitive();
    }

    private ClientRequest.Builder assignmentsRequest(String scopeId, String resourceId) {
        return builder()
                .serviceEndpoint("scopeId", scopeId)
                .serviceEndpoint("resourceId", resourceId);
    }

    private ClientRequest setRequest(String scopeId, String resourceId,
                                     List<UserRoleAssignmentRef> assignments,
                                     Boolean limitToCallerIdentityDomain) {
        var request = assignmentsRequest(scopeId, resourceId).PUT(assignments);
        if (limitToCallerIdentityDomain != null) {
            request.query("limitToCallerIdentityDomain", limitToCallerIdentityDomain);
        }
        return request.build();
    }
}
