package com.tplink.libtpnetwork.IoTNetwork.bean.smart;

import com.tplink.libtpnetwork.enumerate.EnumSmartAvailability;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartActionAvailability.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0006\u0010\u001a\u001a\u00020\u0004J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/smart/SmartActionAvailability;", "", "()V", "isShortcut", "", "triggerAvailability", "Lcom/tplink/libtpnetwork/enumerate/EnumSmartAvailability;", "actionAvailability", "(ZLcom/tplink/libtpnetwork/enumerate/EnumSmartAvailability;Lcom/tplink/libtpnetwork/enumerate/EnumSmartAvailability;)V", "getActionAvailability", "()Lcom/tplink/libtpnetwork/enumerate/EnumSmartAvailability;", "setActionAvailability", "(Lcom/tplink/libtpnetwork/enumerate/EnumSmartAvailability;)V", "()Z", "setShortcut", "(Z)V", "getTriggerAvailability", "setTriggerAvailability", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "isAvailable", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SmartActionAvailability {
    private EnumSmartAvailability actionAvailability;
    private boolean isShortcut;
    private EnumSmartAvailability triggerAvailability;

    public SmartActionAvailability(boolean z11, EnumSmartAvailability triggerAvailability, EnumSmartAvailability actionAvailability) {
        j.h(triggerAvailability, "triggerAvailability");
        j.h(actionAvailability, "actionAvailability");
        this.isShortcut = z11;
        this.triggerAvailability = triggerAvailability;
        this.actionAvailability = actionAvailability;
    }

    public static /* synthetic */ SmartActionAvailability copy$default(SmartActionAvailability smartActionAvailability, boolean z11, EnumSmartAvailability enumSmartAvailability, EnumSmartAvailability enumSmartAvailability2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = smartActionAvailability.isShortcut;
        }
        if ((i11 & 2) != 0) {
            enumSmartAvailability = smartActionAvailability.triggerAvailability;
        }
        if ((i11 & 4) != 0) {
            enumSmartAvailability2 = smartActionAvailability.actionAvailability;
        }
        return smartActionAvailability.copy(z11, enumSmartAvailability, enumSmartAvailability2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsShortcut() {
        return this.isShortcut;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EnumSmartAvailability getTriggerAvailability() {
        return this.triggerAvailability;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EnumSmartAvailability getActionAvailability() {
        return this.actionAvailability;
    }

    public final SmartActionAvailability copy(boolean isShortcut, EnumSmartAvailability triggerAvailability, EnumSmartAvailability actionAvailability) {
        j.h(triggerAvailability, "triggerAvailability");
        j.h(actionAvailability, "actionAvailability");
        return new SmartActionAvailability(isShortcut, triggerAvailability, actionAvailability);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartActionAvailability)) {
            return false;
        }
        SmartActionAvailability smartActionAvailability = (SmartActionAvailability) other;
        return this.isShortcut == smartActionAvailability.isShortcut && this.triggerAvailability == smartActionAvailability.triggerAvailability && this.actionAvailability == smartActionAvailability.actionAvailability;
    }

    public final EnumSmartAvailability getActionAvailability() {
        return this.actionAvailability;
    }

    public final EnumSmartAvailability getTriggerAvailability() {
        return this.triggerAvailability;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z11 = this.isShortcut;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        return (((r02 * 31) + this.triggerAvailability.hashCode()) * 31) + this.actionAvailability.hashCode();
    }

    public final boolean isAvailable() {
        return this.triggerAvailability.isAvailable() && this.actionAvailability.isAvailable();
    }

    public final boolean isShortcut() {
        return this.isShortcut;
    }

    public final void setActionAvailability(EnumSmartAvailability enumSmartAvailability) {
        j.h(enumSmartAvailability, "<set-?>");
        this.actionAvailability = enumSmartAvailability;
    }

    public final void setShortcut(boolean z11) {
        this.isShortcut = z11;
    }

    public final void setTriggerAvailability(EnumSmartAvailability enumSmartAvailability) {
        j.h(enumSmartAvailability, "<set-?>");
        this.triggerAvailability = enumSmartAvailability;
    }

    public String toString() {
        return "SmartActionAvailability(isShortcut=" + this.isShortcut + ", triggerAvailability=" + this.triggerAvailability + ", actionAvailability=" + this.actionAvailability + ')';
    }

    public SmartActionAvailability() {
        this(true, EnumSmartAvailability.AVAILABLE, EnumSmartAvailability.UNAVAILABLE);
    }
}
