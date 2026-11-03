package org.azd.securityroles.types;

/*
----------------------------------------------------------
	GENERATED FILE, should be edited to suit the purpose.
----------------------------------------------------------
*/


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.azd.abstractions.serializer.SerializableEntity;
import org.azd.common.types.Author;
import org.azd.enums.RoleAccess;

/**
 * 
**/
@JsonIgnoreProperties(ignoreUnknown = true)
public class RoleAssignment extends SerializableEntity {
	/**
 	* Designates the role as explicitly assigned or inherited. 
	**/
	@JsonProperty("access")
	private RoleAccess access;
	/**
 	* User-friendly description of access assignment.
	**/
	@JsonProperty("accessDisplayName")
	private String accessDisplayName;
	/**
 	* The user to whom the role is assigned. 
	**/
	@JsonProperty("identity")
	private Author identity;
	/**
 	* The role assigned to the user. 
	**/
	@JsonProperty("role")
	private SecurityRole role;

	public RoleAccess getAccess() { return access; }

	public void setAccess(RoleAccess access) { this.access = access; }

	public String getAccessDisplayName() { return accessDisplayName; }

	public void setAccessDisplayName(String accessDisplayName) { this.accessDisplayName = accessDisplayName; }

	public Author getIdentity() { return identity; }

	public void setIdentity(Author identity) { this.identity = identity; }

	public SecurityRole getRole() { return role; }

	public void setRole(SecurityRole role) { this.role = role; }
}
