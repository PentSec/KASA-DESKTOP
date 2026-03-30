package com.tplink.iot.model.notification;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.tplink.iot.model.notification.d, reason: from toString */
/* JADX INFO: compiled from: DeviceOneTypeNotificationBean.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/model/notification/d;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "()I", "deviceType", "", "Lcom/tplink/iot/model/notification/DeviceNotificationBean;", "b", "Ljava/util/List;", "()Ljava/util/List;", "setDevices", "(Ljava/util/List;)V", "devices", "<init>", "(ILjava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DeviceOneTypeNotificationBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int deviceType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private List<DeviceNotificationBean> devices;

    public DeviceOneTypeNotificationBean(int i11, List<DeviceNotificationBean> devices) {
        kotlin.jvm.internal.j.h(devices, "devices");
        this.deviceType = i11;
        this.devices = devices;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDeviceType() {
        return this.deviceType;
    }

    public final List<DeviceNotificationBean> b() {
        return this.devices;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceOneTypeNotificationBean)) {
            return false;
        }
        DeviceOneTypeNotificationBean deviceOneTypeNotificationBean = (DeviceOneTypeNotificationBean) other;
        return this.deviceType == deviceOneTypeNotificationBean.deviceType && kotlin.jvm.internal.j.c(this.devices, deviceOneTypeNotificationBean.devices);
    }

    public int hashCode() {
        return (Integer.hashCode(this.deviceType) * 31) + this.devices.hashCode();
    }

    public String toString() {
        return "DeviceOneTypeNotificationBean(deviceType=" + this.deviceType + ", devices=" + this.devices + ')';
    }
}
