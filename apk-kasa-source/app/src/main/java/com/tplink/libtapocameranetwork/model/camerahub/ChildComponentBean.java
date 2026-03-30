package com.tplink.libtapocameranetwork.model.camerahub;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/ChildComponentBean;", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", LocalDBAbstractLightingEffect.VERSION, "", "(Ljava/lang/String;I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getVersion", "()I", "setVersion", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ChildComponentBean {

    @c(alternate = {"id"}, value = AppMeasurementSdk.ConditionalUserProperty.NAME)
    private String name;

    @c(alternate = {"ver_code"}, value = LocalDBAbstractLightingEffect.VERSION)
    private int version;

    public ChildComponentBean(String name, int i11) {
        j.h(name, "name");
        this.name = name;
        this.version = i11;
    }

    public static /* synthetic */ ChildComponentBean copy$default(ChildComponentBean childComponentBean, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = childComponentBean.name;
        }
        if ((i12 & 2) != 0) {
            i11 = childComponentBean.version;
        }
        return childComponentBean.copy(str, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    public final ChildComponentBean copy(String name, int version) {
        j.h(name, "name");
        return new ChildComponentBean(name, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildComponentBean)) {
            return false;
        }
        ChildComponentBean childComponentBean = (ChildComponentBean) other;
        return j.c(this.name, childComponentBean.name) && this.version == childComponentBean.version;
    }

    public final String getName() {
        return this.name;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + Integer.hashCode(this.version);
    }

    public final void setName(String str) {
        j.h(str, "<set-?>");
        this.name = str;
    }

    public final void setVersion(int i11) {
        this.version = i11;
    }

    public String toString() {
        return "ChildComponentBean(name=" + this.name + ", version=" + this.version + ')';
    }
}
