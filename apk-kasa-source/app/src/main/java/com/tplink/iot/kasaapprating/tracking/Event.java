package com.tplink.iot.kasaapprating.tracking;

/* JADX INFO: loaded from: classes4.dex */
public enum Event {
    PROMPT_INTERACTION_EVENT,
    PROMPT_SHOWN_DATE_EVENT,
    USER_RATING_EVENT,
    DEVICE_INSTALL_DATE_EVENT;

    private static String fromValue(Event event) {
        return event.name().toLowerCase();
    }

    public String getTrackingKey() {
        return fromValue(this);
    }
}
