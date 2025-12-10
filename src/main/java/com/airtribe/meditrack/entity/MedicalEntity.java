package com.airtribe.meditrack.entity;

/**
 * Abstract base class for medical entities demonstrating Template Method pattern.
 * Provides common behavior and validation framework for all medical entities.
 */
public abstract class MedicalEntity {
    protected final String id;

    protected MedicalEntity(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
        this.id = id;
    }

    public String getId() {
        return id;
    }

    /**
     * Template method for validation - subclasses override validateSpecific()
     */
    public final boolean validate() {
        if (!validateId()) {
            return false;
        }
        return validateSpecific();
    }

    /**
     * Common ID validation
     */
    protected boolean validateId() {
        return id != null && !id.trim().isEmpty();
    }

    /**
     * Subclasses implement specific validation logic
     */
    protected abstract boolean validateSpecific();

    /**
     * Template method for display - provides consistent formatting
     */
    public final String display() {
        return String.format("[%s] %s", getEntityType(), getDisplayDetails());
    }

    /**
     * Subclasses provide entity type name
     */
    protected abstract String getEntityType();

    /**
     * Subclasses provide specific display details
     */
    protected abstract String getDisplayDetails();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MedicalEntity that = (MedicalEntity) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
