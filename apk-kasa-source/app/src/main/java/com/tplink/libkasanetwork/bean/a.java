package com.tplink.libkasanetwork.bean;

import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.i;

/* JADX INFO: compiled from: ALKasaDevice.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\"\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005\"\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0005\"\u0015\u0010\r\u001a\u00020\n*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0015\u0010\u000e\u001a\u00020\n*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\f\"\u0015\u0010\u000f\u001a\u00020\n*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\f\"\u0015\u0010\u0011\u001a\u00020\n*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\f¨\u0006\u0012"}, d2 = {"", Device.DEVICE_MODEL, "e", "", "a", "Ljava/util/List;", "pureKasaDimmerSwitchModels", "b", "pureKasaDimmerPlugModels", "Lcom/tplink/libkasanetwork/bean/ALKasaDevice;", "", "c", "(Lcom/tplink/libkasanetwork/bean/ALKasaDevice;)Z", "isDimmerSwitch", "isDimmerPlug", "isDimmerPlugOrSwitch", "d", "isNonDimmerPlugOrSwitch", "libkasanetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f65750a = r.l(DeviceRegistry.SmartPlug.HS220, DeviceRegistry.SmartPlug.KS220M, DeviceRegistry.SmartPlug.ES20M, DeviceRegistry.SmartPlug.KS230, DeviceRegistry.SmartPlug.KS220);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f65751b = q.d(DeviceRegistry.SmartPlug.KP405);

    public static final boolean a(ALKasaDevice aLKasaDevice) {
        j.h(aLKasaDevice, "<this>");
        String deviceModel = aLKasaDevice.getDeviceModel();
        j.g(deviceModel, "deviceModel");
        return qz.a.c(aLKasaDevice) && f65751b.contains(e(deviceModel));
    }

    public static final boolean b(ALKasaDevice aLKasaDevice) {
        j.h(aLKasaDevice, "<this>");
        return c(aLKasaDevice) || a(aLKasaDevice);
    }

    public static final boolean c(ALKasaDevice aLKasaDevice) {
        j.h(aLKasaDevice, "<this>");
        String deviceModel = aLKasaDevice.getDeviceModel();
        j.g(deviceModel, "deviceModel");
        return qz.a.f(aLKasaDevice) && f65750a.contains(e(deviceModel));
    }

    public static final boolean d(ALKasaDevice aLKasaDevice) {
        j.h(aLKasaDevice, "<this>");
        return qz.a.d(aLKasaDevice) && !b(aLKasaDevice);
    }

    private static final String e(String str) {
        List<String> listA;
        String str2;
        i iVarFind$default = Regex.find$default(new Regex("([a-zA-z0-9]+)\\(.*?\\)"), str, 0, 2, null);
        return (iVarFind$default == null || (listA = iVarFind$default.a()) == null || (str2 = (String) CollectionsKt___CollectionsKt.O(listA, 1)) == null) ? str : str2;
    }
}
