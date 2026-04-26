package org.example.properties;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public class ApplicationProperties {

    private String name;

    @Value("#{'${app.roles}'.split('-')}")
    private String[] rolesArray;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String[] getRolesArray() {
        return rolesArray == null ? new String[0] : Arrays.copyOf(rolesArray, rolesArray.length);
    }

    public void setRolesArray(String[] rolesArray) {
        this.rolesArray = rolesArray == null ? null : Arrays.copyOf(rolesArray, rolesArray.length);
    }
}
