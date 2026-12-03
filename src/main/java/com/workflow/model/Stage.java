package com.workflow.model;

public enum Stage {
        REQUESTED("Requested"), SKETCH("Sketch"), LINEART("Lineart"),
    COLOR("Color"), RENDER("Render"), CLIENT_APPROVAL("Client Approval"),
    COMPLETE("Complete"), DENIED("Denied");

    private final String label;

    Stage(String label) { this.label = label; }

    public String getLabel() { return label; }
}