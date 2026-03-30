package com.tplink.hellotp.features.smartactions.manage.picker.filter;

import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartActionOnOffDeviceFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/smartactions/manage/picker/filter/SmartActionOnOffDeviceFilter;", "Lcom/tplink/hellotp/features/smartactions/manage/picker/filter/SmartActionDeviceFilter;", "userEmail", "", "blackListedDeviceIds", "", "(Ljava/lang/String;Ljava/util/List;)V", "deviceTypeList", "excludeDevice", "", "deviceContext", "Lcom/tplinkra/iot/devices/DeviceContext;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SmartActionOnOffDeviceFilter extends SmartActionDeviceFilter {
    private final List<String> blackListedDeviceIds;
    private final List<String> deviceTypeList;

    public SmartActionOnOffDeviceFilter(String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
    }

    @Override // com.tplink.hellotp.features.smartactions.manage.picker.filter.SmartActionDeviceFilter, com.tplink.hellotp.features.device.devicelist.DeviceListDisplayFilter, com.tplink.hellotp.features.device.filter.AbstractDeviceListFilter, com.tplink.hellotp.features.device.filter.DeviceListFilter
    public boolean excludeDevice(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        return !this.deviceTypeList.contains(deviceContext.getDeviceType()) || this.blackListedDeviceIds.contains(deviceContext.getDeviceId()) || super.excludeDevice(deviceContext);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartActionOnOffDeviceFilter(String str, List<String> blackListedDeviceIds) {
        super(str);
        j.h(blackListedDeviceIds, "blackListedDeviceIds");
        this.blackListedDeviceIds = blackListedDeviceIds;
        this.deviceTypeList = r.l("IOT.SMARTPLUGSWITCH", "IOT.SMARTBULB", "IOT.RANGEEXTENDER.SMARTPLUG");
    }

    public /* synthetic */ SmartActionOnOffDeviceFilter(String str, List list, int i11, f fVar) {
        this(str, (i11 & 2) != 0 ? r.i() : list);
    }
}
