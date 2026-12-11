# Security Roles

- [REST API](https://learn.microsoft.com/en-us/rest/api/azure/devops/securityroles/?view=azure-devops-rest-7.1)
- API Version: 7.1-preview.1

## Example

After creating an authenticated client as described in [Security](./Security.md), use
`securityRoles()` to work with role definitions and assignments:

```java
String scopeId = "serviceendpoint";
String resourceId = "service-endpoint-id";
String identityId = "identity-id";

// List the role definitions available for a scope.
var definitions = client.securityRoles()
        .roleDefinitions()
        .list(scopeId);

// List assignments for a resource.
var assignments = client.securityRoles()
        .roleAssignments()
        .list(scopeId, resourceId);

// Assign an existing role to an identity.
UserRoleAssignmentRef assignment = new UserRoleAssignmentRef();
assignment.setRoleName("Reader");
assignment.setUserId(identityId);
client.securityRoles()
        .roleAssignments()
        .set(scopeId, resourceId, identityId, assignment);

// Update whether the resource inherits role assignments from its scope.
client.securityRoles()
        .roleAssignments()
        .changeInheritance(scopeId, resourceId, true);

// Remove the identity's role assignment from the resource.
client.securityRoles()
        .roleAssignments()
        .remove(scopeId, resourceId, identityId);
```

Role assignment operations require appropriate security-management permissions. The role
name must be one of the definitions returned for the target scope.
