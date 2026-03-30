package com.tplink.libbasenetwork.base;

import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libcloud.enumerate.EnumUserRole;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplinkra.iot.context.DeviceContextImpl;
import java.io.Serializable;
import java.util.Map;
import n7.b;

/* JADX INFO: loaded from: classes6.dex */
public class TPBaseDeviceContext<T extends BaseALIoTDevice> implements Serializable {
    protected String deviceIdMD5;
    protected T iotDevice;
    protected b tcAccountContext;

    public TPBaseDeviceContext() {
    }

    private String getThingGatewayUrl() {
        T t11 = this.iotDevice;
        if (t11 != null) {
            return t11.getThingGatewayUrl();
        }
        return null;
    }

    public b getAccountContext() {
        return this.tcAccountContext;
    }

    @Nullable
    public T getCameraDevice() {
        return (T) getIoTDevice();
    }

    @Nullable
    public String getDeviceId() {
        T t11 = this.iotDevice;
        if (t11 != null) {
            return t11.getDeviceId();
        }
        return null;
    }

    public String getDeviceIdMD5() {
        T t11 = this.iotDevice;
        return t11 != null ? t11.getDeviceIdMD5() : this.deviceIdMD5;
    }

    public T getIoTDevice() {
        return this.iotDevice;
    }

    @Nullable
    public T getRobotDevice() {
        return (T) getIoTDevice();
    }

    public b getTcAccountContext() {
        return this.tcAccountContext;
    }

    public ThingDevice getThingDevice() {
        T t11 = this.iotDevice;
        if (t11 != null) {
            return t11.getThingDevice();
        }
        return null;
    }

    public String getThingGatewayUrlV2() {
        T t11 = this.iotDevice;
        String thingGatewayUrlV2 = t11 != null ? t11.getThingGatewayUrlV2() : null;
        return !ac0.b.d(thingGatewayUrlV2) ? thingGatewayUrlV2 : getThingGatewayUrl();
    }

    @Nullable
    public ThingModel getThingModel() {
        return null;
    }

    @Nullable
    public String getThingModelId() {
        return null;
    }

    public String getThingName() {
        T t11 = this.iotDevice;
        if (t11 == null || t11.getThingDevice() == null) {
            return null;
        }
        return this.iotDevice.getThingDevice().getThingName();
    }

    public ThingShadow getThingShadow() {
        T t11 = this.iotDevice;
        if (t11 != null) {
            return t11.getThingShadow();
        }
        return null;
    }

    public long getThingShadowVersion() {
        ThingShadow thingShadow = getThingShadow();
        if (thingShadow != null) {
            return thingShadow.getVersion();
        }
        return 0L;
    }

    public String getThingUrl() {
        T t11 = this.iotDevice;
        if (t11 == null || t11.getThingDevice() == null) {
            return null;
        }
        return this.iotDevice.getThingDevice().getThingUrl();
    }

    public boolean isOwner() {
        T t11 = this.iotDevice;
        if (t11 == null) {
            return false;
        }
        if (t11.getCloudIoTDevice() != null && this.iotDevice.getCloudIoTDevice().getRole() != null) {
            return this.iotDevice.getCloudIoTDevice().getRole() == EnumUserRole.ROLE_OWNER;
        }
        if (this.iotDevice.getThingDevice() != null && this.iotDevice.getThingDevice().getThingInfo() != null) {
            return this.iotDevice.getThingDevice().getThingInfo().getRole() == EnumUserRole.ROLE_OWNER.getValue();
        }
        TPDiscoverDevice tDPDevice = this.iotDevice.getTDPDevice();
        if (tDPDevice == null) {
            return false;
        }
        TDPIoTDevice tdpIoTDevice = tDPDevice.getTdpIoTDevice();
        if (tdpIoTDevice != null) {
            return ac0.a.h(this.tcAccountContext.e().getCloudUserName()).equalsIgnoreCase(tdpIoTDevice.getOwner());
        }
        DeviceContextImpl kasaUdpDevice = tDPDevice.getKasaUdpDevice();
        if (kasaUdpDevice == null) {
            return false;
        }
        String cloudUserName = this.tcAccountContext.e().getCloudUserName();
        return cloudUserName.equalsIgnoreCase(kasaUdpDevice.getUsername()) || cloudUserName.equals(kasaUdpDevice.getBoundEmail());
    }

    public boolean isSubDevice() {
        T t11 = this.iotDevice;
        return t11 != null && t11.isTapoSubDevice();
    }

    public boolean isSupportChild() {
        T t11 = this.iotDevice;
        return t11 != null && t11.isSupportChild();
    }

    public boolean isTapoPowerStripChildDevice() {
        T t11 = this.iotDevice;
        return t11 != null && t11.isTapoPowerStripChildDevice();
    }

    public boolean isTapoSwitchChildDevice() {
        T t11 = this.iotDevice;
        return t11 != null && t11.isTapoSwitchChildDevice();
    }

    public boolean isThingOnline() {
        T t11 = this.iotDevice;
        return t11 != null && t11.isThingOnline();
    }

    public boolean isWiFiSwitchDevice() {
        T t11 = this.iotDevice;
        return t11 != null && t11.isWiFiSwitchDevice();
    }

    public void setIoTDevice(T t11) {
        this.iotDevice = t11;
    }

    public void setTcAccountContext(b bVar) {
        this.tcAccountContext = bVar;
    }

    public void setThingShadow(ThingShadow thingShadow) {
        T t11 = this.iotDevice;
        if (t11 != null) {
            t11.setThingShadow(thingShadow);
        }
    }

    public void updateThingShadow(long j11, Map<String, Object> map) {
        updateThingShadow(j11, map, null);
    }

    public TPBaseDeviceContext(String str, b bVar) {
        this.deviceIdMD5 = str;
        this.tcAccountContext = bVar;
    }

    public void updateThingShadow(long j11, Map<String, Object> map, Map<String, Object> map2) {
        T t11 = this.iotDevice;
        if (t11 != null) {
            t11.updateThingShadow(j11, map, map2);
        }
    }
}
