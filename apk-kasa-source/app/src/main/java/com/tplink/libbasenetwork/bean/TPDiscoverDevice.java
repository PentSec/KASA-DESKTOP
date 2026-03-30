package com.tplink.libbasenetwork.bean;

import ac0.a;
import androidx.annotation.Nullable;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplinkra.iot.context.DeviceContextImpl;

/* JADX INFO: loaded from: classes6.dex */
public class TPDiscoverDevice {
    private DeviceContextImpl kasaUdpDevice;
    private TDPIoTDevice tdpIoTDevice;

    public TPDiscoverDevice(TDPIoTDevice tDPIoTDevice) {
        this.tdpIoTDevice = tDPIoTDevice;
    }

    public String getDeviceIdMd5() {
        DeviceContextImpl deviceContextImpl = this.kasaUdpDevice;
        if (deviceContextImpl != null) {
            return a.h(deviceContextImpl.getDeviceId());
        }
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        if (tDPIoTDevice != null) {
            return tDPIoTDevice.getDeviceIdMd5();
        }
        return null;
    }

    @Nullable
    public String getDeviceModel() {
        DeviceContextImpl deviceContextImpl = this.kasaUdpDevice;
        if (deviceContextImpl != null) {
            return deviceContextImpl.getDeviceModel();
        }
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        if (tDPIoTDevice != null) {
            return tDPIoTDevice.getDeviceModel();
        }
        return null;
    }

    public String getDeviceName() {
        DeviceContextImpl deviceContextImpl = this.kasaUdpDevice;
        if (deviceContextImpl != null) {
            return deviceContextImpl.getDeviceAlias();
        }
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        return tDPIoTDevice != null ? tDPIoTDevice.getDeviceModel() : "";
    }

    public DeviceContextImpl getKasaUdpDevice() {
        return this.kasaUdpDevice;
    }

    @Nullable
    public String getMac() {
        DeviceContextImpl deviceContextImpl = this.kasaUdpDevice;
        if (deviceContextImpl != null) {
            return deviceContextImpl.getDeviceAddress();
        }
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        if (tDPIoTDevice != null) {
            return tDPIoTDevice.getMac();
        }
        return null;
    }

    @Nullable
    public String getObdSrc() {
        DeviceContextImpl deviceContextImpl = this.kasaUdpDevice;
        if (deviceContextImpl != null) {
            if (deviceContextImpl.getOnboardingSource() != null) {
                return this.kasaUdpDevice.getOnboardingSource().getValue();
            }
            return null;
        }
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        if (tDPIoTDevice != null) {
            return tDPIoTDevice.getObdSrc();
        }
        return null;
    }

    @Nullable
    public String getOwner() {
        DeviceContextImpl deviceContextImpl = this.kasaUdpDevice;
        if (deviceContextImpl != null) {
            return deviceContextImpl.getUsername();
        }
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        if (tDPIoTDevice != null) {
            return tDPIoTDevice.getOwner();
        }
        return null;
    }

    public TDPIoTDevice getTdpIoTDevice() {
        return this.tdpIoTDevice;
    }

    public boolean isFactoryDefault() {
        TDPIoTDevice tDPIoTDevice;
        if (this.kasaUdpDevice == null && (tDPIoTDevice = this.tdpIoTDevice) != null) {
            return tDPIoTDevice.isFactoryDefault();
        }
        return false;
    }

    public void setKasaUdpDevice(DeviceContextImpl deviceContextImpl) {
        this.kasaUdpDevice = deviceContextImpl;
    }

    public void setTdpIoTDevice(TDPIoTDevice tDPIoTDevice) {
        this.tdpIoTDevice = tDPIoTDevice;
    }

    public TPDiscoverDevice(DeviceContextImpl deviceContextImpl) {
        this.kasaUdpDevice = deviceContextImpl;
    }
}
