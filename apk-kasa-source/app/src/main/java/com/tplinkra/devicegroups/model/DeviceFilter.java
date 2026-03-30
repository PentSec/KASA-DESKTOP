package com.tplinkra.devicegroups.model;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceFilter {
    private static final SDKLogger logger = SDKLogger.v(DeviceFilter.class);
    private List<String> deviceCategories;
    private List<String> deviceModels;
    private List<String> deviceTraits;
    private List<String> deviceTypes;

    public static final class Builder {
        private DeviceFilter deviceFilter = new DeviceFilter();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DeviceFilter)) {
            return false;
        }
        DeviceFilter deviceFilter = (DeviceFilter) obj;
        try {
            Utils.i(this.deviceCategories, deviceFilter.deviceCategories, "deviceCategories");
            Utils.i(this.deviceTypes, deviceFilter.deviceTypes, "deviceTypes");
            Utils.i(this.deviceModels, deviceFilter.deviceModels, "deviceModels");
            Utils.i(this.deviceTraits, deviceFilter.deviceTraits, "deviceTraits");
            return true;
        } catch (RuntimeException e11) {
            logger.l(e11.getMessage(), e11);
            return false;
        }
    }

    public List<String> getDeviceCategories() {
        return this.deviceCategories;
    }

    public List<String> getDeviceModels() {
        return this.deviceModels;
    }

    public List<String> getDeviceTraits() {
        return this.deviceTraits;
    }

    public List<String> getDeviceTypes() {
        return this.deviceTypes;
    }

    public void setDeviceCategories(List<String> list) {
        this.deviceCategories = list;
    }

    public void setDeviceModels(List<String> list) {
        this.deviceModels = list;
    }

    public void setDeviceTraits(List<String> list) {
        this.deviceTraits = list;
    }

    public void setDeviceTypes(List<String> list) {
        this.deviceTypes = list;
    }
}
