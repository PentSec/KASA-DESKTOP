package com.tplink.libtapocameranetwork.model.camerahub;

import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/ChildDeviceComponent;", "", "deviceId", "", "componentList", "", "Lcom/tplink/libtapocameranetwork/model/camerahub/ChildComponentBean;", "(Ljava/lang/String;Ljava/util/List;)V", "getComponentList", "()Ljava/util/List;", "getDeviceId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "transformIntoCameraComponent", "Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ChildDeviceComponent {

    @c("component_list")
    private final List<ChildComponentBean> componentList;

    @c("device_id")
    private final String deviceId;

    public ChildDeviceComponent(String deviceId, List<ChildComponentBean> componentList) {
        j.h(deviceId, "deviceId");
        j.h(componentList, "componentList");
        this.deviceId = deviceId;
        this.componentList = componentList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChildDeviceComponent copy$default(ChildDeviceComponent childDeviceComponent, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = childDeviceComponent.deviceId;
        }
        if ((i11 & 2) != 0) {
            list = childDeviceComponent.componentList;
        }
        return childDeviceComponent.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final List<ChildComponentBean> component2() {
        return this.componentList;
    }

    public final ChildDeviceComponent copy(String deviceId, List<ChildComponentBean> componentList) {
        j.h(deviceId, "deviceId");
        j.h(componentList, "componentList");
        return new ChildDeviceComponent(deviceId, componentList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildDeviceComponent)) {
            return false;
        }
        ChildDeviceComponent childDeviceComponent = (ChildDeviceComponent) other;
        return j.c(this.deviceId, childDeviceComponent.deviceId) && j.c(this.componentList, childDeviceComponent.componentList);
    }

    public final List<ChildComponentBean> getComponentList() {
        return this.componentList;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public int hashCode() {
        return (this.deviceId.hashCode() * 31) + this.componentList.hashCode();
    }

    public String toString() {
        return "ChildDeviceComponent(deviceId=" + this.deviceId + ", componentList=" + this.componentList + ')';
    }

    public final CameraComponent transformIntoCameraComponent() {
        List<ChildComponentBean> list = this.componentList;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        for (ChildComponentBean childComponentBean : list) {
            arrayList.add(new ComponentBean(childComponentBean.getName(), childComponentBean.getVersion()));
        }
        return new CameraComponent(new ArrayList(arrayList));
    }
}
