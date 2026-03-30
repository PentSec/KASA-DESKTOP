package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.delete.d, reason: from toString */
/* JADX INFO: compiled from: DeleteEffectResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\t\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/d;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "deletedEffect", "d", "replacementEffect", "", "c", "Ljava/util/List;", "()Ljava/util/List;", "completedDevices", "failedDevices", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DeleteEffectResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String deletedEffect;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String replacementEffect;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> completedDevices;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> failedDevices;

    public DeleteEffectResult(String str, String str2, List<String> completedDevices, List<String> failedDevices) {
        j.h(completedDevices, "completedDevices");
        j.h(failedDevices, "failedDevices");
        this.deletedEffect = str;
        this.replacementEffect = str2;
        this.completedDevices = completedDevices;
        this.failedDevices = failedDevices;
    }

    public final List<String> a() {
        return this.completedDevices;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDeletedEffect() {
        return this.deletedEffect;
    }

    public final List<String> c() {
        return this.failedDevices;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getReplacementEffect() {
        return this.replacementEffect;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteEffectResult)) {
            return false;
        }
        DeleteEffectResult deleteEffectResult = (DeleteEffectResult) other;
        return j.c(this.deletedEffect, deleteEffectResult.deletedEffect) && j.c(this.replacementEffect, deleteEffectResult.replacementEffect) && j.c(this.completedDevices, deleteEffectResult.completedDevices) && j.c(this.failedDevices, deleteEffectResult.failedDevices);
    }

    public int hashCode() {
        String str = this.deletedEffect;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.replacementEffect;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.completedDevices.hashCode()) * 31) + this.failedDevices.hashCode();
    }

    public String toString() {
        return "DeleteEffectResult(deletedEffect=" + this.deletedEffect + ", replacementEffect=" + this.replacementEffect + ", completedDevices=" + this.completedDevices + ", failedDevices=" + this.failedDevices + ')';
    }

    public /* synthetic */ DeleteEffectResult(String str, String str2, List list, List list2, int i11, f fVar) {
        this(str, str2, (i11 & 4) != 0 ? r.i() : list, (i11 & 8) != 0 ? r.i() : list2);
    }
}
