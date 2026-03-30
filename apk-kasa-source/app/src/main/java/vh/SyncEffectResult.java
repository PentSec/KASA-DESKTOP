package vh;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: vh.a, reason: from toString */
/* JADX INFO: compiled from: SyncEffectResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\t\u0010\u0014¨\u0006\u001a"}, d2 = {"Lvh/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "getTargetEffect", "()Ljava/lang/String;", "targetEffect", "b", "updatedEffect", "", "c", "Ljava/util/List;", "getCompletedDevices", "()Ljava/util/List;", "completedDevices", "d", "failedDevices", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class SyncEffectResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String targetEffect;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String updatedEffect;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> completedDevices;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> failedDevices;

    public SyncEffectResult(String str, String updatedEffect, List<String> completedDevices, List<String> failedDevices) {
        j.h(updatedEffect, "updatedEffect");
        j.h(completedDevices, "completedDevices");
        j.h(failedDevices, "failedDevices");
        this.targetEffect = str;
        this.updatedEffect = updatedEffect;
        this.completedDevices = completedDevices;
        this.failedDevices = failedDevices;
    }

    public final List<String> a() {
        return this.failedDevices;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUpdatedEffect() {
        return this.updatedEffect;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncEffectResult)) {
            return false;
        }
        SyncEffectResult syncEffectResult = (SyncEffectResult) other;
        return j.c(this.targetEffect, syncEffectResult.targetEffect) && j.c(this.updatedEffect, syncEffectResult.updatedEffect) && j.c(this.completedDevices, syncEffectResult.completedDevices) && j.c(this.failedDevices, syncEffectResult.failedDevices);
    }

    public int hashCode() {
        String str = this.targetEffect;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.updatedEffect.hashCode()) * 31) + this.completedDevices.hashCode()) * 31) + this.failedDevices.hashCode();
    }

    public String toString() {
        return "SyncEffectResult(targetEffect=" + this.targetEffect + ", updatedEffect=" + this.updatedEffect + ", completedDevices=" + this.completedDevices + ", failedDevices=" + this.failedDevices + ')';
    }

    public /* synthetic */ SyncEffectResult(String str, String str2, List list, List list2, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : str, str2, (i11 & 4) != 0 ? r.i() : list, (i11 & 8) != 0 ? r.i() : list2);
    }
}
