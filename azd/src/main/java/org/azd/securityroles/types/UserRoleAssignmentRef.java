package org.azd.securityroles.types;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.azd.abstractions.serializer.SerializableEntity;

/**
 * Role and identity information used to create a role assignment.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserRoleAssignmentRef extends SerializableEntity {
    @JsonProperty("roleName")
    private String roleName;
    @JsonProperty("uniqueName")
    private String uniqueName;
    @JsonProperty("userId")
    private String userId;

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getUniqueName() {
        return uniqueName;
    }

    public void setUniqueName(String uniqueName) {
        this.uniqueName = uniqueName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
