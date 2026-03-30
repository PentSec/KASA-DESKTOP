package com.tplinkra.devicegroups.model;

/* JADX INFO: loaded from: classes7.dex */
public class GroupItem {
    private DeviceFilter deviceFilter;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72612id;
    private GroupItemType type;

    public static final class Builder {
        private Builder() {
        }
    }

    public DeviceFilter getDeviceFilter() {
        return this.deviceFilter;
    }

    public String getId() {
        return this.f72612id;
    }

    public GroupItemType getType() {
        return this.type;
    }

    public void setDeviceFilter(DeviceFilter deviceFilter) {
        this.deviceFilter = deviceFilter;
    }

    public void setId(String str) {
        this.f72612id = str;
    }

    public void setType(GroupItemType groupItemType) {
        this.type = groupItemType;
    }
}
