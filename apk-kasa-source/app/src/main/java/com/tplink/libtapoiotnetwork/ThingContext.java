package com.tplink.libtapoiotnetwork;

import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplinkra.common.schema.Nullable;
import java.util.Map;
import n7.b;

/* JADX INFO: loaded from: classes6.dex */
public class ThingContext extends TPBaseDeviceContext<ALIoTDevice> {
    private ThingModel thingModel;

    public ThingContext(String str, b bVar) {
        super(str, bVar);
    }

    private String getThingGatewayUrl() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALIoTDevice) t11).getThingGatewayUrl();
        }
        return null;
    }

    public String getLang() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALIoTDevice) t11).getLang();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public ThingDevice getThingDevice() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALIoTDevice) t11).getThingDevice();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public String getThingGatewayUrlV2() {
        T t11 = this.iotDevice;
        String thingGatewayUrlV2 = t11 != 0 ? ((ALIoTDevice) t11).getThingGatewayUrlV2() : null;
        return !ac0.b.d(thingGatewayUrlV2) ? thingGatewayUrlV2 : getThingGatewayUrl();
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    @Nullable
    public ThingModel getThingModel() {
        return this.thingModel;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    @Nullable
    public String getThingModelId() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALIoTDevice) t11).getThingModelId();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public String getThingName() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALIoTDevice) t11).getThingName();
        }
        return null;
    }

    public ThingSetting getThingSetting() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALIoTDevice) t11).getThingSetting();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public ThingShadow getThingShadow() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALIoTDevice) t11).getThingShadow();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public long getThingShadowVersion() {
        ThingShadow thingShadow = getThingShadow();
        if (thingShadow != null) {
            return thingShadow.getVersion();
        }
        return 0L;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public String getThingUrl() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALIoTDevice) t11).getThingUrl();
        }
        return null;
    }

    public boolean isDataFromThing() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALIoTDevice) t11).isDataFromThing();
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public boolean isThingOnline() {
        T t11 = this.iotDevice;
        return t11 != 0 && ((ALIoTDevice) t11).isThingOnline();
    }

    public void setDataFromThing(boolean z11) {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            ((ALIoTDevice) t11).setDataFromThing(z11);
        }
    }

    public void setThingModel(ThingModel thingModel) {
        this.thingModel = thingModel;
    }

    public void setThingSetting(ThingSetting thingSetting) {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            ((ALIoTDevice) t11).setThingSetting(thingSetting);
        }
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public void setThingShadow(ThingShadow thingShadow) {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            ((ALIoTDevice) t11).setThingShadow(thingShadow);
        }
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public void updateThingShadow(long j11, Map<String, Object> map) {
        updateThingShadow(j11, map, null);
    }

    public ThingContext(b bVar, ALIoTDevice aLIoTDevice) {
        this.tcAccountContext = bVar;
        if (aLIoTDevice != null) {
            this.deviceIdMD5 = aLIoTDevice.getDeviceIdMD5();
            this.iotDevice = aLIoTDevice;
        }
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public void updateThingShadow(long j11, Map<String, Object> map, Map<String, Object> map2) {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            ((ALIoTDevice) t11).updateThingShadow(j11, map, map2);
        }
    }
}
