package com.tplinkra.iot.events.data;

/* JADX INFO: loaded from: classes7.dex */
public class SceneEventData extends EventData {
    private String alias;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72899id;

    public String getAlias() {
        return this.alias;
    }

    public Long getId() {
        return this.f72899id;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setId(Long l11) {
        this.f72899id = l11;
    }
}
