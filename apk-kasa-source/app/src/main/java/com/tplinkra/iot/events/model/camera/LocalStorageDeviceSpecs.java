package com.tplinkra.iot.events.model.camera;

/* JADX INFO: loaded from: classes7.dex */
public class LocalStorageDeviceSpecs {
    private String manufacturer;
    private String model;
    private String storageCapacityUnit;
    private String storageCapacityValue;

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public String getStorageCapacityUnit() {
        return this.storageCapacityUnit;
    }

    public String getStorageCapacityValue() {
        return this.storageCapacityValue;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setStorageCapacityUnit(String str) {
        this.storageCapacityUnit = str;
    }

    public void setStorageCapacityValue(String str) {
        this.storageCapacityValue = str;
    }
}
