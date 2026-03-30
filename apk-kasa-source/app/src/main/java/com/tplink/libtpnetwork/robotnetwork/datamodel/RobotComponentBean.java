package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplink.iot.cloud.bean.thing.common.ThingComponent;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponentBean;", "", "thingComponent", "Lcom/tplink/iot/cloud/bean/thing/common/ThingComponent;", "(Lcom/tplink/iot/cloud/bean/thing/common/ThingComponent;)V", "id", "", LocalDBAbstractLightingEffect.VERSION, "", "(Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getVersion", "()I", "setVersion", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotComponentBean {
    private String id;

    @c("ver_code")
    private int version;

    public RobotComponentBean(String id2, int i11) {
        j.h(id2, "id");
        this.id = id2;
        this.version = i11;
    }

    public static /* synthetic */ RobotComponentBean copy$default(RobotComponentBean robotComponentBean, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = robotComponentBean.id;
        }
        if ((i12 & 2) != 0) {
            i11 = robotComponentBean.version;
        }
        return robotComponentBean.copy(str, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    public final RobotComponentBean copy(String id2, int version) {
        j.h(id2, "id");
        return new RobotComponentBean(id2, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotComponentBean)) {
            return false;
        }
        RobotComponentBean robotComponentBean = (RobotComponentBean) other;
        return j.c(this.id, robotComponentBean.id) && this.version == robotComponentBean.version;
    }

    public final String getId() {
        return this.id;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + Integer.hashCode(this.version);
    }

    public final void setId(String str) {
        j.h(str, "<set-?>");
        this.id = str;
    }

    public final void setVersion(int i11) {
        this.version = i11;
    }

    public String toString() {
        return "RobotComponentBean(id=" + this.id + ", version=" + this.version + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RobotComponentBean(ThingComponent thingComponent) {
        j.h(thingComponent, "thingComponent");
        String id2 = thingComponent.getId();
        j.g(id2, "thingComponent.id");
        this(id2, thingComponent.getVerCode());
    }
}
