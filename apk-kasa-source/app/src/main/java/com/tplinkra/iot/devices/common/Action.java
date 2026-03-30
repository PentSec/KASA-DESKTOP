package com.tplinkra.iot.devices.common;

/* JADX INFO: loaded from: classes7.dex */
public enum Action {
    NONE(-1),
    OFF(0),
    ON(1),
    CUSTOM(2),
    CUSTOM_DIMMER(3),
    PATROL_OFF(4),
    PATROL_ON(5);

    private int value;

    Action(int i11) {
        this.value = i11;
    }

    public static Action fromValue(int i11) {
        for (Action action : values()) {
            if (action.getValue() == i11) {
                return action;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i11) {
        this.value = i11;
    }
}
