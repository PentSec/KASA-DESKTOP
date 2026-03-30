package com.tplink.libtpnetwork.robotnetwork;

import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import n7.b;

/* JADX INFO: loaded from: classes6.dex */
public class TPRobotDeviceContext extends TPBaseDeviceContext<ALRobotDevice> {
    private ThingModel thingModel;

    public TPRobotDeviceContext(String str, b bVar) {
        super(str, bVar);
    }

    @Nullable
    public RobotState getCurRobotState() {
        T t11 = this.iotDevice;
        if (t11 == 0 || ((ALRobotDevice) t11).getRobotBaseDeviceInfo() == null) {
            return null;
        }
        return ((ALRobotDevice) this.iotDevice).getRobotBaseDeviceInfo().getCurRobotState();
    }

    @Nullable
    public RobotComponent getRobotComponent() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALRobotDevice) t11).getDeviceComponet();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    @Nullable
    public ThingModel getThingModel() {
        return this.thingModel;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    public String getThingModelId() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALRobotDevice) t11).getThingModelId();
        }
        return null;
    }

    public ThingSetting getThingSetting() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALRobotDevice) t11).getThingSetting();
        }
        return null;
    }

    public boolean isDataFromThing() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALRobotDevice) t11).isDataFromThing();
        }
        return false;
    }

    public void setDataFromThing(boolean z11) {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            ((ALRobotDevice) t11).setDataFromThing(z11);
        }
    }

    public void setThingModel(ThingModel thingModel) {
        this.thingModel = thingModel;
    }

    public void setThingSetting(ThingSetting thingSetting) {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            ((ALRobotDevice) t11).setThingSetting(thingSetting);
        }
    }

    public TPRobotDeviceContext(b bVar, BaseALIoTDevice baseALIoTDevice) {
        this.tcAccountContext = bVar;
        if (baseALIoTDevice != null) {
            this.deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        }
        if (baseALIoTDevice instanceof ALRobotDevice) {
            this.iotDevice = (ALRobotDevice) baseALIoTDevice;
        }
    }
}
