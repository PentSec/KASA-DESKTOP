package com.tplink.iot.devicecommon.utils;

import androidx.fragment.app.FragmentManager;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceResetUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Landroidx/fragment/app/FragmentManager;", "fm", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class d {
    public static final void a(BaseALIoTDevice baseALIoTDevice, FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        if (baseALIoTDevice == null) {
            return;
        }
        if (baseALIoTDevice.isTapoProtocolSwitch()) {
            pr.a.f86751a.k(fm2, baseALIoTDevice);
            return;
        }
        if (baseALIoTDevice.isTapoSensor()) {
            a0.H(fm2, baseALIoTDevice);
            return;
        }
        if (baseALIoTDevice.isTapoEnergy()) {
            if (tr.a.q(baseALIoTDevice)) {
                tr.a.v(fm2);
            }
        } else if (baseALIoTDevice.isTapoRemodelKasaEnergy() && es.g.e(baseALIoTDevice)) {
            es.g.g(fm2);
        }
    }
}
