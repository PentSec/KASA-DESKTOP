package com.tplink.iot.model.notification;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.tplink.iot.model.notification.b, reason: from toString */
/* JADX INFO: compiled from: DeviceNotificationFamilyBean.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\t\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/model/notification/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "familyId", "", "Lcom/tplink/iot/model/notification/d;", "Ljava/util/List;", "()Ljava/util/List;", "setFamilyDevices", "(Ljava/util/List;)V", "familyDevices", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DeviceNotificationFamilyBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String familyId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private List<DeviceOneTypeNotificationBean> familyDevices;

    public DeviceNotificationFamilyBean(String str, List<DeviceOneTypeNotificationBean> familyDevices) {
        kotlin.jvm.internal.j.h(familyDevices, "familyDevices");
        this.familyId = str;
        this.familyDevices = familyDevices;
    }

    public final List<DeviceOneTypeNotificationBean> a() {
        return this.familyDevices;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFamilyId() {
        return this.familyId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceNotificationFamilyBean)) {
            return false;
        }
        DeviceNotificationFamilyBean deviceNotificationFamilyBean = (DeviceNotificationFamilyBean) other;
        return kotlin.jvm.internal.j.c(this.familyId, deviceNotificationFamilyBean.familyId) && kotlin.jvm.internal.j.c(this.familyDevices, deviceNotificationFamilyBean.familyDevices);
    }

    public int hashCode() {
        String str = this.familyId;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.familyDevices.hashCode();
    }

    public String toString() {
        return "DeviceNotificationFamilyBean(familyId=" + this.familyId + ", familyDevices=" + this.familyDevices + ')';
    }
}
