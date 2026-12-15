package org.azd.unittests;

import org.azd.MockParameters;
import org.azd.UnitTestConfiguration;
import org.azd.abstractions.InstanceFactory;
import org.azd.abstractions.serializer.SerializerContext;
import org.azd.authentication.PersonalAccessTokenCredential;
import org.azd.enums.Instance;
import org.azd.exceptions.AzDException;
import org.azd.securityroles.SecurityRolesRequestBuilder;
import org.azd.securityroles.types.UserRoleAssignmentRef;
import org.azd.serviceclient.AzDService;
import org.azd.serviceclient.AzDServiceClient;
import org.junit.Assume;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

public class SecurityRolesRequestBuilderTest {
    private static final SerializerContext serializer = InstanceFactory.createSerializerContext();
    private static AzDServiceClient client;
    private static UnitTestConfiguration testConfiguration;
    private static SecurityRolesRequestBuilder securityRoles;

    @Before
    public void init() throws AzDException {
        String dir = System.getProperty("user.dir");
        var file = new File(dir + "/src/test/java/org/azd/_unitTest.json");
        var configFile = new File(dir + "/src/test/java/org/azd/config.json");
        var parameters = serializer.deserialize(file, MockParameters.class);
        testConfiguration = serializer.deserialize(configFile, UnitTestConfiguration.class);
        var pat = new PersonalAccessTokenCredential(
                Instance.BASE_INSTANCE.append(parameters.getO()), "My-Project", parameters.getT());
        client = AzDService.builder()
                .authentication(pat)
                .buildClient();
        securityRoles = client.securityRoles();
    }

    @Test
    public void shouldListRoleDefinitions() throws AzDException {
        var definitions = securityRoles.roleDefinitions().list("distributedtask.serviceendpointrole");
        assertFalse(definitions.getRoleDefinitions().isEmpty());
    }

    @Test
    public void shouldListRoleAssignments() throws AzDException {
        Optional<String> resourceId = client.serviceEndpoint().endpoints().list().getServiceEndpoints()
                .stream()
                .map(endpoint -> endpoint.getId())
                .findFirst();
        Assume.assumeTrue(resourceId.isPresent());

        securityRoles.roleAssignments().list("distributedtask.serviceendpointrole", resourceId.get());
    }

    @Test
    public void shouldSetRoleAssignment() throws AzDException {
        UserRoleAssignmentRef assignment = new UserRoleAssignmentRef();
        assignment.setRoleName("Reader");
        assignment.setUserId("00000000-0000-0000-0000-000000000000");

        try {
            securityRoles.roleAssignments().set(
                    "distributedtask.serviceendpointrole",
                    "00000000-0000-0000-0000-000000000000",
                    "00000000-0000-0000-0000-000000000000",
                    assignment);
        } finally {
            securityRoles.roleAssignments().remove(
                    "distributedtask.serviceendpointrole",
                    "00000000-0000-0000-0000-000000000000",
                    "00000000-0000-0000-0000-000000000000");
        }
    }

    @Test(expected = AzDException.class)
    public void shouldSetRoleAssignments() throws AzDException {
        UserRoleAssignmentRef assignment = new UserRoleAssignmentRef();
        assignment.setRoleName("Reader");
        assignment.setUserId("00000000-0000-0000-0000-000000000000");

        try {
            var result = securityRoles.roleAssignments().set(
                    "distributedtask.serviceendpointrole",
                    "00000000-0000-0000-0000-000000000000",
                    List.of(assignment),
                    true);
            assertNotNull(result);
        } finally {
            securityRoles.roleAssignments().remove(
                    "distributedtask.serviceendpointrole",
                    "00000000-0000-0000-0000-000000000000",
                    List.of("00000000-0000-0000-0000-000000000000"));
        }
    }

    @Test
    public void shouldRemoveRoleAssignment() throws AzDException {
        securityRoles.roleAssignments().remove(
                "distributedtask.serviceendpointrole",
                "00000000-0000-0000-0000-000000000000",
                "00000000-0000-0000-0000-000000000000");
    }

    @Test
    public void shouldRemoveRoleAssignments() throws AzDException {
        securityRoles.roleAssignments().remove(
                "distributedtask.serviceendpointrole",
                "00000000-0000-0000-0000-000000000000",
                List.of("00000000-0000-0000-0000-000000000000"));
    }

    @Test
    public void shouldChangeRoleAssignmentInheritance() throws AzDException {
        securityRoles.roleAssignments().changeInheritance(
                "distributedtask.serviceendpointrole",
                "00000000-0000-0000-0000-000000000000",
                false);
    }
}
