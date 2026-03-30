package com.tplink.hellotp.model;

import android.text.TextUtils;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tplink.hellotp.model.BaseDevice;
import com.tplink.hellotp.model.rest.RestRangeExtender;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import org.json.b;

/* JADX INFO: loaded from: classes3.dex */
public class RangeExtender extends BaseDevice {
    public static final String DEVICE_TYPE = "IOT.RANGEEXTENDER";
    public long applyConfigTime;
    public String bssid2G;
    public String bssid5G;
    public int clientNum2G;
    public int clientNum5G;
    public boolean connectedUplink2G;
    public boolean connectedUplink5G;
    public boolean enabledDownlink2g;
    public boolean enabledDownlink5g;
    public boolean enabledUplink2G;
    public boolean enabledUplink5G;
    public String firmware;
    public String passphrase2G;
    public String passphrase5G;
    public String password;
    public String ssid2G;
    public String ssid5G;
    public int uplinkTime2G;
    public int uplinkTime5G;
    public String username;

    public RangeExtender() {
        setType("IOT.RANGEEXTENDER");
        this.typeOrder = BaseDevice.TypeOrder.RANGE_EXTENDER.ordinal();
    }

    @Override // com.tplink.hellotp.model.BaseDevice
    @JsonIgnore
    public DeviceContext getDeviceContext() {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setDeviceModel(getModel());
        deviceContextImpl.setDeviceId(getDeviceId());
        deviceContextImpl.setDeviceType(getType());
        deviceContextImpl.setDeviceAlias(getName());
        deviceContextImpl.setIPAddress(getIp());
        deviceContextImpl.setDeviceAddress(getMac());
        deviceContextImpl.setIsLocal(Boolean.valueOf(isLocalOnline()));
        deviceContextImpl.setUsername(this.username);
        deviceContextImpl.setPassword(this.password);
        if (!Utils.h0(this.deviceCategory)) {
            deviceContextImpl.setDeviceCategory(DeviceCategory.fromValue(this.deviceCategory));
        }
        setLocalDiscoveryTtl(getLocalDiscoveryTtl());
        RangeExtenderDeviceState rangeExtenderDeviceState = new RangeExtenderDeviceState();
        deviceContextImpl.setDeviceState(rangeExtenderDeviceState);
        rangeExtenderDeviceState.setMac2g(this.bssid2G);
        rangeExtenderDeviceState.setMac5g(this.bssid5G);
        rangeExtenderDeviceState.setEnabledDownlink2G(Boolean.valueOf(this.enabledDownlink2g));
        rangeExtenderDeviceState.setEnabledDownlink5G(Boolean.valueOf(this.enabledDownlink5g));
        rangeExtenderDeviceState.setEnabledUplink2G(Boolean.valueOf(this.enabledUplink2G));
        rangeExtenderDeviceState.setEnabledUplink5G(Boolean.valueOf(this.enabledUplink5G));
        rangeExtenderDeviceState.setConnectedUplink2G(Boolean.valueOf(this.connectedUplink2G));
        rangeExtenderDeviceState.setConnectedUplink5G(Boolean.valueOf(this.connectedUplink5G));
        rangeExtenderDeviceState.setClientNum2G(Integer.valueOf(this.clientNum2G));
        rangeExtenderDeviceState.setClientNum5G(Integer.valueOf(this.clientNum5G));
        rangeExtenderDeviceState.setUplinkTime2G(Integer.valueOf(this.uplinkTime2G));
        rangeExtenderDeviceState.setUplinkTime5G(Integer.valueOf(this.uplinkTime5G));
        rangeExtenderDeviceState.setApplyConfigTime(Long.valueOf(this.applyConfigTime));
        return deviceContextImpl;
    }

    @Override // com.tplink.hellotp.model.BaseDevice
    public String getMac() {
        return !TextUtils.isEmpty(this.bssid2G) ? this.bssid2G : this.bssid5G;
    }

    public int getSmallestUplinkTime() {
        boolean z11 = this.connectedUplink2G;
        if (z11 && !this.connectedUplink5G) {
            return this.uplinkTime2G;
        }
        if (!z11 && this.connectedUplink5G) {
            return this.uplinkTime5G;
        }
        if (!z11 || !this.connectedUplink5G) {
            return 0;
        }
        int i11 = this.uplinkTime2G;
        int i12 = this.uplinkTime5G;
        return i11 < i12 ? i11 : i12;
    }

    public void merge(RangeExtender rangeExtender) {
        if (!TextUtils.isEmpty(this.ssid2G) && !this.ssid2G.equals(rangeExtender.ssid2G)) {
            this.passphrase2G = null;
        }
        if (!TextUtils.isEmpty(this.ssid5G) && !this.ssid5G.equals(rangeExtender.ssid5G)) {
            this.passphrase5G = null;
        }
        if (!TextUtils.isEmpty(rangeExtender.f21599ip)) {
            this.f21599ip = rangeExtender.f21599ip;
        }
        if (!TextUtils.isEmpty(rangeExtender.getMac())) {
            setMac(rangeExtender.getMac());
        }
        if (!TextUtils.isEmpty(rangeExtender.name)) {
            this.name = rangeExtender.name;
        }
        if (!TextUtils.isEmpty(rangeExtender.ssid2G)) {
            this.ssid2G = rangeExtender.ssid2G;
        }
        if (!TextUtils.isEmpty(rangeExtender.ssid5G)) {
            this.ssid5G = rangeExtender.ssid5G;
        }
        if (!TextUtils.isEmpty(rangeExtender.bssid2G)) {
            this.bssid2G = rangeExtender.bssid2G.toUpperCase();
        }
        if (!TextUtils.isEmpty(rangeExtender.bssid5G)) {
            this.bssid5G = rangeExtender.bssid5G.toUpperCase();
        }
        if (!TextUtils.isEmpty(rangeExtender.passphrase2G)) {
            this.passphrase2G = rangeExtender.passphrase2G;
        }
        if (!TextUtils.isEmpty(rangeExtender.passphrase5G)) {
            this.passphrase5G = rangeExtender.passphrase5G;
        }
        if (!TextUtils.isEmpty(rangeExtender.username)) {
            this.username = rangeExtender.username;
        }
        if (!TextUtils.isEmpty(rangeExtender.password)) {
            this.password = rangeExtender.password;
        }
        if (!TextUtils.isEmpty(rangeExtender.firmware)) {
            this.firmware = rangeExtender.firmware;
        }
        this.enabledUplink2G = rangeExtender.enabledUplink2G;
        this.enabledUplink5G = rangeExtender.enabledUplink5G;
        this.enabledDownlink2g = rangeExtender.enabledDownlink2g;
        this.enabledDownlink5g = rangeExtender.enabledDownlink5g;
        this.connectedUplink2G = rangeExtender.connectedUplink2G;
        this.connectedUplink5G = rangeExtender.connectedUplink5G;
        this.clientNum2G = rangeExtender.clientNum2G;
        this.clientNum5G = rangeExtender.clientNum5G;
        this.uplinkTime2G = rangeExtender.uplinkTime2G;
        this.uplinkTime5G = rangeExtender.uplinkTime5G;
    }

    public b toJson(RangeExtender rangeExtender) {
        return new b();
    }

    public RangeExtender(RestRangeExtender restRangeExtender) {
        this();
        this.name = restRangeExtender.f21774b;
        this.f21599ip = restRangeExtender.f21775c;
        setMac(restRangeExtender.f21787o);
        if (TextUtils.isEmpty(restRangeExtender.f21787o)) {
            setMac(restRangeExtender.f21788p);
        }
        this.isLocalOnline = true;
        if (!TextUtils.isEmpty(restRangeExtender.f21787o)) {
            this.bssid2G = restRangeExtender.f21787o.toUpperCase();
        }
        if (!TextUtils.isEmpty(restRangeExtender.f21788p)) {
            this.bssid5G = restRangeExtender.f21788p.toUpperCase();
        }
        Integer num = restRangeExtender.f21779g;
        if (num != null) {
            this.enabledDownlink2g = num.equals(1);
        }
        Integer num2 = restRangeExtender.f21780h;
        if (num2 != null) {
            this.enabledDownlink5g = num2.equals(1);
        }
        Integer num3 = restRangeExtender.f21777e;
        if (num3 != null) {
            this.enabledUplink2G = num3.equals(1);
        }
        Integer num4 = restRangeExtender.f21778f;
        if (num4 != null) {
            this.enabledUplink5G = num4.equals(1);
        }
        String str = restRangeExtender.f21781i;
        if (str != null) {
            this.connectedUplink2G = str.equals("true");
        }
        String str2 = restRangeExtender.f21782j;
        if (str2 != null) {
            this.connectedUplink5G = str2.equals("true");
        }
        Integer num5 = restRangeExtender.f21783k;
        if (num5 != null) {
            this.clientNum2G = num5.intValue();
        }
        Integer num6 = restRangeExtender.f21784l;
        if (num6 != null) {
            this.clientNum5G = num6.intValue();
        }
        Integer num7 = restRangeExtender.f21785m;
        if (num7 != null) {
            this.uplinkTime2G = num7.intValue();
        }
        Integer num8 = restRangeExtender.f21786n;
        if (num8 != null) {
            this.uplinkTime5G = num8.intValue();
        }
    }

    public RangeExtender(DeviceContext deviceContext) {
        this();
        setModel(deviceContext.getDeviceModel());
        setDeviceId(deviceContext.getDeviceId());
        setType(deviceContext.getDeviceType());
        this.name = deviceContext.getDeviceAlias();
        this.f21599ip = deviceContext.getIPAddress();
        setMac(deviceContext.getDeviceAddress());
        setLocalOnline(org.apache.commons.lang.b.d(deviceContext.isLocal()));
        this.username = deviceContext.getUsername();
        this.password = deviceContext.getPassword();
        if (deviceContext.getDeviceCategory() != null) {
            this.deviceCategory = deviceContext.getDeviceCategory().value();
        }
        if (deviceContext.getLocalTTL() != null) {
            setLocalDiscoveryTtl(deviceContext.getLocalTTL().intValue());
        }
        if (deviceContext.getDeviceState() == null || !(deviceContext.getDeviceState() instanceof RangeExtenderDeviceState)) {
            return;
        }
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) deviceContext.getDeviceState();
        this.bssid2G = rangeExtenderDeviceState.getMac2g();
        this.bssid5G = rangeExtenderDeviceState.getMac5g();
        this.enabledDownlink2g = rangeExtenderDeviceState.getEnabledDownlink2G().booleanValue();
        this.enabledDownlink5g = rangeExtenderDeviceState.getEnabledDownlink5G().booleanValue();
        this.enabledUplink2G = rangeExtenderDeviceState.getEnabledUplink2G().booleanValue();
        this.enabledUplink5G = rangeExtenderDeviceState.getEnabledUplink5G().booleanValue();
        this.connectedUplink2G = rangeExtenderDeviceState.getConnectedUplink2G().booleanValue();
        this.connectedUplink5G = rangeExtenderDeviceState.getConnectedUplink5G().booleanValue();
        this.clientNum2G = rangeExtenderDeviceState.getClientNum2G().intValue();
        this.clientNum5G = rangeExtenderDeviceState.getClientNum5G().intValue();
        this.uplinkTime2G = rangeExtenderDeviceState.getUplinkTime2G().intValue();
        this.uplinkTime5G = rangeExtenderDeviceState.getUplinkTime5G().intValue();
        if (rangeExtenderDeviceState.getApplyConfigTime() != null) {
            this.applyConfigTime = rangeExtenderDeviceState.getApplyConfigTime().longValue();
        }
    }
}
