package com.tplink.hellotp.discovery;

import com.tplink.hellotp.features.device.DeviceSections;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Comparator;

/* JADX INFO: compiled from: DeviceListComparator.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements Comparator<DeviceContext> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(DeviceContext deviceContext, DeviceContext deviceContext2) {
        if (b(deviceContext) < b(deviceContext2)) {
            return -1;
        }
        if (b(deviceContext) > b(deviceContext2)) {
            return 1;
        }
        String strB = org.apache.commons.lang.e.b(deviceContext.getDeviceAlias(), "");
        String strB2 = org.apache.commons.lang.e.b(deviceContext2.getDeviceAlias(), "");
        return strB.compareToIgnoreCase(strB2) == 0 ? deviceContext.getDeviceId().compareToIgnoreCase(deviceContext2.getDeviceId()) : strB.compareToIgnoreCase(strB2);
    }

    protected int b(DeviceContext deviceContext) {
        Integer numC;
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        if (deviceTypeFrom == DeviceType.UNKNOWN || (numC = DeviceSections.c(deviceTypeFrom)) == null) {
            return -1;
        }
        return numC.intValue();
    }
}
