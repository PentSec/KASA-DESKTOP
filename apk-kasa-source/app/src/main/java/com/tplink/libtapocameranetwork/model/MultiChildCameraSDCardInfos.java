package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.devices.hub.AbstractHub;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MultiChildCameraSDCardInfos;", "", "deviceList", "", "Lcom/tplink/libtapocameranetwork/model/SingleChildCameraSDCardInfo;", "(Ljava/util/List;)V", AbstractHub.getDeviceList, "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MultiChildCameraSDCardInfos {

    @z3.c("device_list")
    private final List<SingleChildCameraSDCardInfo> deviceList;

    public MultiChildCameraSDCardInfos(List<SingleChildCameraSDCardInfo> deviceList) {
        j.h(deviceList, "deviceList");
        this.deviceList = deviceList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiChildCameraSDCardInfos copy$default(MultiChildCameraSDCardInfos multiChildCameraSDCardInfos, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = multiChildCameraSDCardInfos.deviceList;
        }
        return multiChildCameraSDCardInfos.copy(list);
    }

    public final List<SingleChildCameraSDCardInfo> component1() {
        return this.deviceList;
    }

    public final MultiChildCameraSDCardInfos copy(List<SingleChildCameraSDCardInfo> deviceList) {
        j.h(deviceList, "deviceList");
        return new MultiChildCameraSDCardInfos(deviceList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MultiChildCameraSDCardInfos) && j.c(this.deviceList, ((MultiChildCameraSDCardInfos) other).deviceList);
    }

    public final List<SingleChildCameraSDCardInfo> getDeviceList() {
        return this.deviceList;
    }

    public int hashCode() {
        return this.deviceList.hashCode();
    }

    public String toString() {
        return "MultiChildCameraSDCardInfos(deviceList=" + this.deviceList + ')';
    }
}
