package com.tplinkra.notifications.model;

/* JADX INFO: loaded from: classes7.dex */
public class ThrottleSettings {
    private Boolean enabled;
    private Long timeout;

    public static final class ThrottleSettingsBuilder {
        private Boolean enabled;
        private Long timeout;

        public static ThrottleSettingsBuilder aThrottleSettings() {
            return new ThrottleSettingsBuilder();
        }

        public ThrottleSettings build() {
            ThrottleSettings throttleSettings = new ThrottleSettings();
            throttleSettings.setEnabled(this.enabled);
            throttleSettings.setTimeout(this.timeout);
            return throttleSettings;
        }

        public ThrottleSettingsBuilder enabled(Boolean bool) {
            this.enabled = bool;
            return this;
        }

        public ThrottleSettingsBuilder timeout(Long l11) {
            this.timeout = l11;
            return this;
        }

        private ThrottleSettingsBuilder() {
        }
    }

    public static ThrottleSettingsBuilder builder() {
        return new ThrottleSettingsBuilder();
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public Long getTimeout() {
        return this.timeout;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public void setTimeout(Long l11) {
        this.timeout = l11;
    }
}
