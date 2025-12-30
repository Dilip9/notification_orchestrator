package gouri.notification.notification_orchestrator.model;

import lombok.Data;

@Data
public class UserPreference {
    private boolean promoOptIn;
    private String preferredChannel; // e.g., "EMAIL", "SMS", "PUSH"
    private int promoLimitPerDay;

}
