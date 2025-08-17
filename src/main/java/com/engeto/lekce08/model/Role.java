package com.engeto.lekce08.model;

public enum Role {
    USER("User"),
    ADMIN("Admin"),
    GUEST("Guest"),
    VIEWER("Viewer");

    private final String roleDescription;

    Role(String roleDescription) {
        this.roleDescription = roleDescription;
    }

    public String getRoleDescription() {
        return roleDescription;
    }
}
