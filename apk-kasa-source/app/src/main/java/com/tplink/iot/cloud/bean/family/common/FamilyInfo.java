package com.tplink.iot.cloud.bean.family.common;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class FamilyInfo {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24847id;

    @c("default")
    private boolean isDefault;
    private String name;
    private List<RoomInfo> rooms;

    public FamilyInfo() {
    }

    public String getId() {
        return this.f24847id;
    }

    public String getName() {
        return this.name;
    }

    public List<RoomInfo> getRooms() {
        return this.rooms;
    }

    public boolean isDefault() {
        return this.isDefault;
    }

    public void setDefault(boolean z11) {
        this.isDefault = z11;
    }

    public void setId(String str) {
        this.f24847id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRooms(List<RoomInfo> list) {
        this.rooms = list;
    }

    public FamilyInfo(String str, String str2) {
        this.f24847id = str;
        this.name = str2;
    }
}
