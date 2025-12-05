package com.guice.mastery.model;

import com.google.inject.AbstractModule;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import com.guice.mastery.GuiceService;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Google Guice model demonstrating dependency injection concepts
 * Extends BaseModel to inherit common functionality
 */
public class GuiceModel extends AbstractModule {

    private String name;
    private String description;
    private LocalDateTime createdAt;
    private boolean isActive;

    // Service dependencies injected by Guice
    @Inject
    private GuiceService guiceService;

    @Inject
    @Named("configValue")
    private String configurationValue;

    /**
     * Default constructor for Guice injection
     */
    public GuiceModel() {
        this.createdAt = LocalDateTime.now();
        this.isActive = true;
    }

    /**
     * Constructor with basic parameters
     */
    @Inject
    public GuiceModel(@Named("modelName") String name,
                     @Named("modelDescription") String description) {
        this();
        this.name = name;
        this.description = description;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getConfigurationValue() {
        return configurationValue;
    }

    /**
     * Business method utilizing injected service
     */
    public void processWithGuiceService() {
        if (guiceService != null) {
            guiceService.process(this);
        }
    }

    /**
     * Validation method
     */
    public boolean isValid() {
        return name != null && !name.trim().isEmpty()
               && description != null && !description.trim().isEmpty();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        GuiceModel that = (GuiceModel) obj;
        return isActive == that.isActive &&
               Objects.equals(name, that.name) &&
               Objects.equals(description, that.description) &&
               Objects.equals(createdAt, that.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description, createdAt, isActive);
    }

    @Override
    public String toString() {
        return "GuiceModel{" +
               "name='" + name + '\'' +
               ", description='" + description + '\'' +
               ", createdAt=" + createdAt +
               ", isActive=" + isActive +
               ", configurationValue='" + configurationValue + '\'' +
               '}';
    }
}