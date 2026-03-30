package com.tplink.libtapocameranetwork;

import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import n7.b;

/* JADX INFO: loaded from: classes6.dex */
public class TPCameraDeviceContext extends TPBaseDeviceContext<ALCameraDevice> {
    private ThingModel thingModel;

    public TPCameraDeviceContext(String str, b bVar) {
        super(str, bVar);
    }

    private String getThingGatewayUrl() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALCameraDevice) t11).getThingGatewayUrl();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public String getThingGatewayUrlV2() {
        T t11 = this.iotDevice;
        String thingGatewayUrlV2 = t11 != 0 ? ((ALCameraDevice) t11).getThingGatewayUrlV2() : null;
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
            return ((ALCameraDevice) t11).getThingModelId();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public String getThingName() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALCameraDevice) t11).getThingName();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public String getThingUrl() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALCameraDevice) t11).getThingUrl();
        }
        return null;
    }

    public void setThingModel(ThingModel thingModel) {
        this.thingModel = thingModel;
    }

    public TPCameraDeviceContext(b bVar, ALCameraDevice aLCameraDevice) {
        this.tcAccountContext = bVar;
        if (aLCameraDevice != null) {
            this.deviceIdMD5 = aLCameraDevice.getDeviceIdMD5();
            this.iotDevice = aLCameraDevice;
        }
    }
}
