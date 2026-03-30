package com.tplink.iot.viewmodel.home;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.Comparator;

/* JADX INFO: compiled from: HomeOnlineBaseDeviceListComparator.java */
/* JADX INFO: loaded from: classes5.dex */
public class g0 implements Comparator<BaseALIoTDevice> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(BaseALIoTDevice baseALIoTDevice, BaseALIoTDevice baseALIoTDevice2) {
        return j.a(baseALIoTDevice, baseALIoTDevice2);
    }
}
