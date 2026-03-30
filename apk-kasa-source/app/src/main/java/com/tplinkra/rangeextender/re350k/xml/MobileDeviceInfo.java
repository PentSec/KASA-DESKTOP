package com.tplinkra.rangeextender.re350k.xml;

import com.tplinkra.db.android.model.Device;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "MobileDeviceInfo")
public class MobileDeviceInfo {

    @Element(name = Device.MANUFACTURER, required = false)
    private String manufacturer;

    @Element(name = "model", required = false)
    private String model;

    @Element(name = "uuid", required = false)
    private String uuid;

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }
}
