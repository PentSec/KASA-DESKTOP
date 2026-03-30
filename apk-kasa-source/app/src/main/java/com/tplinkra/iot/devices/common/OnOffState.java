package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.events.EventConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum OnOffState {
    OFF(0, EventConstants.Device.NAME_OFF),
    ON(1, EventConstants.Device.NAME_ON);

    private String description;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f72852id;
    private static Map<Integer, OnOffState> id2OnOffState = new HashMap();
    private static Map<String, OnOffState> description2OnOffState = new HashMap();

    static {
        for (OnOffState onOffState : (OnOffState[]) OnOffState.class.getEnumConstants()) {
            id2OnOffState.put(Integer.valueOf(onOffState.getId()), onOffState);
            description2OnOffState.put(onOffState.getDescription(), onOffState);
        }
    }

    OnOffState(int i11, String str) {
        this.f72852id = i11;
        this.description = str;
    }

    public static OnOffState fromDescription(String str) {
        return description2OnOffState.get(str);
    }

    public static OnOffState fromId(int i11) {
        return id2OnOffState.get(Integer.valueOf(i11));
    }

    public String getDescription() {
        return this.description;
    }

    public int getId() {
        return this.f72852id;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setId(int i11) {
        this.f72852id = i11;
    }
}
