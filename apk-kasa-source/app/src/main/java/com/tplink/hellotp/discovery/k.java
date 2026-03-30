package com.tplink.hellotp.discovery;

import androidx.annotation.NonNull;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: SlotComparator.java */
/* JADX INFO: loaded from: classes3.dex */
public class k implements Comparator<DeviceContext> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map<String, Integer> f11270a;

    public k(@NonNull Map<String, Integer> map) {
        this.f11270a = map;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(DeviceContext deviceContext, DeviceContext deviceContext2) {
        if (deviceContext == null || deviceContext2 == null || !this.f11270a.containsKey(deviceContext.getDeviceId()) || !this.f11270a.containsKey(deviceContext2.getDeviceId())) {
            return -1;
        }
        return this.f11270a.get(deviceContext.getDeviceId()).intValue() - this.f11270a.get(deviceContext2.getDeviceId()).intValue();
    }
}
