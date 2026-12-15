package org.azd.securityroles.types;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.azd.abstractions.serializer.SerializableCollectionEntity;

import java.util.List;

/**
 * Collection of role definitions returned by Azure DevOps.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class RoleDefinitions extends SerializableCollectionEntity {
    @JsonProperty("value")
    private List<SecurityRole> roleDefinitions;

    public List<SecurityRole> getRoleDefinitions() {
        return roleDefinitions;
    }

    public void setRoleDefinitions(List<SecurityRole> roleDefinitions) {
        this.roleDefinitions = roleDefinitions;
    }
}
