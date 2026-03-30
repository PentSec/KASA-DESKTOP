package com.tplinkra.notifications.model;

/* JADX INFO: loaded from: classes7.dex */
public enum NotificationChannel {
    email(0),
    push(1),
    sms(2),
    phone(3),
    silentPush(4);


    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f73495id;

    NotificationChannel(int i11) {
        this.f73495id = i11;
    }

    public static NotificationChannel fromId(int i11) {
        for (NotificationChannel notificationChannel : values()) {
            if (notificationChannel.getId() == i11) {
                return notificationChannel;
            }
        }
        throw new IllegalArgumentException("NotificationChannel not found for id: " + i11);
    }

    public int getId() {
        return this.f73495id;
    }
}
