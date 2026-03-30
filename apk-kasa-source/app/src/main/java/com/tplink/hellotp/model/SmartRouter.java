package com.tplink.hellotp.model;

import androidx.annotation.Nullable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tplink.hellotp.model.BaseDevice;
import com.tplink.smarthome.model.SmartDevice;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.router.impl.InternetStatus;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;

/* JADX INFO: loaded from: classes3.dex */
public class SmartRouter extends SmartDevice {
    public static final String DEVICE_TYPE = "IOT.ROUTER";
    private static final long serialVersionUID = 6018911704634610327L;
    private transient AccessPoint accessPoint2g;
    private transient AccessPoint accessPoint5g;
    private transient AccessPoint guestAccessPoint2g;
    private transient AccessPoint guestAccessPoint5g;
    private int guestClientsCount;
    private String lanIPAddress;
    private String lanMac;
    private String region;
    private String systemUpTime;
    private String timeZoneString;
    private boolean wan2gEnable;
    private boolean wan2gGuestEnable;
    private boolean wan5gEnable;
    private boolean wan5gGuestEnable;
    private WanConnectionStatus wanConnectionStatus;
    private WanConnectionType wanConnectionType;
    private String wanMac2g;
    private String wanMac5g;
    private int wirelessClientsCount;

    public SmartRouter() {
        setType("IOT.ROUTER");
        this.typeOrder = BaseDevice.TypeOrder.SMART_ROUTER.ordinal();
    }

    @JsonIgnore
    public static boolean isSmartRouter(String str) {
        return "IOT.ROUTER".equalsIgnoreCase(str);
    }

    public AccessPoint getAccessPoint2g() {
        return this.accessPoint2g;
    }

    public AccessPoint getAccessPoint5g() {
        return this.accessPoint5g;
    }

    public AccessPoint getGuestAccessPoint2g() {
        return this.guestAccessPoint2g;
    }

    public AccessPoint getGuestAccessPoint5g() {
        return this.guestAccessPoint5g;
    }

    public int getGuestClientsCount() {
        return this.guestClientsCount;
    }

    public String getLanIPAddress() {
        return this.lanIPAddress;
    }

    public String getLanMac() {
        return this.lanMac;
    }

    public String getRegion() {
        return this.region;
    }

    public String getSystemUpTime() {
        return this.systemUpTime;
    }

    public String getTimeZoneString() {
        return this.timeZoneString;
    }

    @Nullable
    public WanConnectionStatus getWanConnectionStatus() {
        return this.wanConnectionStatus;
    }

    @Nullable
    public WanConnectionType getWanConnectionType() {
        return this.wanConnectionType;
    }

    public String getWanMac2g() {
        return this.wanMac2g;
    }

    public String getWanMac5g() {
        return this.wanMac5g;
    }

    public int getWirelessClientsCount() {
        return this.wirelessClientsCount;
    }

    public boolean isWan2gEnable() {
        return this.wan2gEnable;
    }

    public boolean isWan2gGuestEnable() {
        return this.wan2gGuestEnable;
    }

    public boolean isWan5gEnable() {
        return this.wan5gEnable;
    }

    public boolean isWan5gGuestEnable() {
        return this.wan5gGuestEnable;
    }

    public void mergeRouterModule(SmartRouter smartRouter) {
        setWanMac2g(smartRouter.getWanMac2g());
        setWanMac5g(smartRouter.getWanMac5g());
        setWan2gEnable(smartRouter.isWan2gEnable());
        setWan5gEnable(smartRouter.isWan5gEnable());
        setWan2gGuestEnable(smartRouter.isWan2gGuestEnable());
        setWan5gGuestEnable(smartRouter.isWan5gGuestEnable());
        setWirelessClientsCount(smartRouter.getWirelessClientsCount());
        setGuestClientsCount(smartRouter.getGuestClientsCount());
        setRegion(smartRouter.getRegion());
        setTimeZoneString(smartRouter.getTimeZoneString());
        setTime(smartRouter.getTime());
        setSystemUpTime(smartRouter.getSystemUpTime());
        setLanMac(smartRouter.getLanMac());
        setLanIPAddress(smartRouter.getLanIPAddress());
        setWanConnectionType(smartRouter.getWanConnectionType());
        setWanConnectionStatus(smartRouter.getWanConnectionStatus());
    }

    public void setAccessPoint2g(AccessPoint accessPoint) {
        this.accessPoint2g = accessPoint;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setAccessPoint2g(accessPoint);
        }
    }

    public void setAccessPoint5g(AccessPoint accessPoint) {
        this.accessPoint5g = accessPoint;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setAccessPoint5g(accessPoint);
        }
    }

    public void setGuestAccessPoint2g(AccessPoint accessPoint) {
        this.guestAccessPoint2g = accessPoint;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setGuestAccessPoint2g(accessPoint);
        }
    }

    public void setGuestAccessPoint5g(AccessPoint accessPoint) {
        this.guestAccessPoint5g = accessPoint;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setGuestAccessPoint5g(accessPoint);
        }
    }

    public void setGuestClientsCount(int i11) {
        this.guestClientsCount = i11;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setGuestClientsCount(Integer.valueOf(i11));
        }
    }

    public void setLanIPAddress(String str) {
        this.lanIPAddress = str;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setLanIPAddress(str);
        }
    }

    public void setLanMac(String str) {
        this.lanMac = str;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setLanMac(str);
        }
    }

    public void setRegion(String str) {
        this.region = str;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setRegion(str);
        }
    }

    public void setSystemUpTime(String str) {
        this.systemUpTime = str;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            try {
                ((RouterDeviceState) deviceState).setSystemUpTime(Integer.valueOf(str));
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
            }
        }
    }

    public void setTimeZoneString(String str) {
        this.timeZoneString = str;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setTimeZoneString(str);
        }
    }

    public void setWan2gEnable(boolean z11) {
        this.wan2gEnable = z11;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setWan2gEnable(Boolean.valueOf(z11));
        }
    }

    public void setWan2gGuestEnable(boolean z11) {
        this.wan2gGuestEnable = z11;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setWan2gGuestEnable(Boolean.valueOf(z11));
        }
    }

    public void setWan5gEnable(boolean z11) {
        this.wan5gEnable = z11;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setWan5gEnable(Boolean.valueOf(z11));
        }
    }

    public void setWan5gGuestEnable(boolean z11) {
        this.wan5gGuestEnable = z11;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setWan5gGuestEnable(Boolean.valueOf(z11));
        }
    }

    public void setWanConnectionStatus(WanConnectionStatus wanConnectionStatus) {
        this.wanConnectionStatus = wanConnectionStatus;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setWanConnectionStatus(InternetStatus.valueOf(wanConnectionStatus.getValue().toUpperCase()));
        }
    }

    public void setWanConnectionType(WanConnectionType wanConnectionType) {
        this.wanConnectionType = wanConnectionType;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setWanConnectionType(com.tplinkra.iot.devices.router.impl.WanConnectionType.fromValue(wanConnectionType.getValue()));
        }
    }

    public void setWanMac2g(String str) {
        this.wanMac2g = str;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setWanMac2g(str);
        }
    }

    public void setWanMac5g(String str) {
        this.wanMac5g = str;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setWanMac5g(str);
        }
    }

    public void setWirelessClientsCount(int i11) {
        this.wirelessClientsCount = i11;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.ROUTER".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        DeviceState deviceState = this.deviceContext.getDeviceState();
        if (deviceState == null) {
            deviceState = new RouterDeviceState();
            this.deviceContext.setDeviceState(deviceState);
        }
        if (deviceState instanceof RouterDeviceState) {
            ((RouterDeviceState) deviceState).setWirelessClientsCount(Integer.valueOf(i11));
        }
    }
}
