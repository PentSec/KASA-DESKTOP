package com.tplink.hellotp.features.smartactions.manage.picker.filter;

import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SwitchRuleDeviceFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/smartactions/manage/picker/filter/SwitchRuleDeviceFilter;", "Lcom/tplink/hellotp/features/smartactions/manage/picker/filter/SmartActionDeviceFilter;", "userEmail", "", "(Ljava/lang/String;)V", "excludeDevice", "", "deviceContext", "Lcom/tplinkra/iot/devices/DeviceContext;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SwitchRuleDeviceFilter extends SmartActionDeviceFilter {
    public SwitchRuleDeviceFilter(String str) {
        super(str);
    }

    @Override // com.tplink.hellotp.features.smartactions.manage.picker.filter.SmartActionDeviceFilter, com.tplink.hellotp.features.device.devicelist.DeviceListDisplayFilter, com.tplink.hellotp.features.device.filter.AbstractDeviceListFilter, com.tplink.hellotp.features.device.filter.DeviceListFilter
    public boolean excludeDevice(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        j.g(deviceTypeFrom, "getDeviceTypeFrom(deviceContext)");
        return !(DeviceType.SMART_SWITCH == deviceTypeFrom || DeviceType.SMART_DIMMER == deviceTypeFrom) || super.excludeDevice(deviceContext);
    }
}
