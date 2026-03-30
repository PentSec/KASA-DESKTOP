package com.tplinkra.iot.events;

import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class DevicePassthroughNotification {

    @c("iot.device.notification")
    private Message message;

    public static final class DevicePassthroughNotificationBuilder {
        private Message message;

        public static DevicePassthroughNotificationBuilder aDevicePassthroughNotification() {
            return new DevicePassthroughNotificationBuilder();
        }

        public DevicePassthroughNotification build() {
            DevicePassthroughNotification devicePassthroughNotification = new DevicePassthroughNotification();
            devicePassthroughNotification.setMessage(this.message);
            return devicePassthroughNotification;
        }

        public DevicePassthroughNotificationBuilder message(Message message) {
            this.message = message;
            return this;
        }

        private DevicePassthroughNotificationBuilder() {
        }
    }

    public static DevicePassthroughNotificationBuilder builder() {
        return new DevicePassthroughNotificationBuilder();
    }

    public Message getMessage() {
        return this.message;
    }

    public void setMessage(Message message) {
        this.message = message;
    }
}
