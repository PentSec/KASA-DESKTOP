package com.tplinkra.iot.devices.common;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ClassADeviceState extends DeviceState {
    private Map<String, Integer> childSlotsInfo;
    private Integer numChildren;

    public Map<String, Integer> getChildSlotsInfo() {
        return this.childSlotsInfo;
    }

    @Override // com.tplinkra.iot.devices.common.DeviceState
    public DeviceState getNew() {
        return new ClassADeviceState();
    }

    public Integer getNumChildren() {
        return this.numChildren;
    }

    @Override // com.tplinkra.iot.devices.common.DeviceState
    public void merge(DeviceState deviceState) {
        super.merge(deviceState);
        if (deviceState instanceof ClassADeviceState) {
            ClassADeviceState classADeviceState = (ClassADeviceState) deviceState;
            if (classADeviceState.getNumChildren() != null) {
                setNumChildren(classADeviceState.getNumChildren());
            }
            if (classADeviceState.getChildSlotsInfo() != null) {
                setChildSlotsInfo(classADeviceState.getChildSlotsInfo());
            }
        }
    }

    public void setChildSlotsInfo(Map<String, Integer> map) {
        this.childSlotsInfo = map;
    }

    public void setNumChildren(Integer num) {
        this.numChildren = num;
    }

    @Override // com.tplinkra.iot.devices.common.DeviceState
    /* JADX INFO: renamed from: clone */
    public DeviceState mo132clone() {
        ClassADeviceState classADeviceState = (ClassADeviceState) super.mo132clone();
        classADeviceState.setNumChildren(getNumChildren());
        classADeviceState.setChildSlotsInfo(getChildSlotsInfo());
        return classADeviceState;
    }
}
