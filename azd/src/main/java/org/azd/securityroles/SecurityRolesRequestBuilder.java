package org.azd.securityroles;

import org.azd.abstractions.BaseRequestBuilder;
import org.azd.authentication.AccessTokenCredential;

public class SecurityRolesRequestBuilder extends BaseRequestBuilder {
    public SecurityRolesRequestBuilder(String organizationUrl, AccessTokenCredential accessTokenCredential) {
        super(organizationUrl, accessTokenCredential);
    }
}
