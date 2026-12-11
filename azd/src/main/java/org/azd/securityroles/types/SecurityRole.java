package org.azd.securityroles.types;

/*
----------------------------------------------------------
	GENERATED FILE, should be edited to suit the purpose.
----------------------------------------------------------
*/

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.azd.abstractions.serializer.SerializableEntity;

/**
 * 
**/
@JsonIgnoreProperties(ignoreUnknown = true)
public class SecurityRole extends SerializableEntity {
	/**
 	* Permissions the role is allowed. 
	**/
	@JsonProperty("allowPermissions")
	private Integer allowPermissions;
	/**
 	* Permissions the role is denied. 
	**/
	@JsonProperty("denyPermissions")
	private Integer denyPermissions;
	/**
 	* Description of user access defined by the role 
	**/
	@JsonProperty("description")
	private String description;
	/**
 	* User-friendly name of the role.
	**/
	@JsonProperty("displayName")
	private String displayName;
	/**
 	* Globally unique identifier for the role. 
	**/
	@JsonProperty("identifier")
	private String identifier;
	/**
 	* Unique name of the role in the scope. 
	**/
	@JsonProperty("name")
	private String name;
	/**
 	* Returns the id of the ParentScope. 
	**/
	@JsonProperty("scope")
	private String scope;

	public Integer getAllowPermissions() { return allowPermissions; }

	public void setAllowPermissions(Integer allowPermissions) { this.allowPermissions = allowPermissions; }

	public Integer getDenyPermissions() { return denyPermissions; }

	public void setDenyPermissions(Integer denyPermissions) { this.denyPermissions = denyPermissions; }

	public String getDescription() { return description; }

	public void setDescription(String description) { this.description = description; }

	public String getDisplayName() { return displayName; }

	public void setDisplayName(String displayName) { this.displayName = displayName; }

	public String getIdentifier() { return identifier; }

	public void setIdentifier(String identifier) { this.identifier = identifier; }

	public String getName() { return name; }

	public void setName(String name) { this.name = name; }

	public String getScope() { return scope; }

	public void setScope(String scope) { this.scope = scope; }
}
