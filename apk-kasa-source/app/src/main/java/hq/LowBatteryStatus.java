package hq;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: renamed from: hq.b, reason: from toString */
/* JADX INFO: compiled from: LowBatteryStatus.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0003B\u001b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0015"}, d2 = {"Lhq/b;", "", "", "a", "", "toString", "", "hashCode", "other", "equals", "Z", "c", "()Z", "e", "(Z)V", "isLow", "b", "d", "isDisallowUpgrade", "<init>", "(ZZ)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class LowBatteryStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isLow;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isDisallowUpgrade;

    /* JADX WARN: Illegal instructions before constructor call */
    public LowBatteryStatus() {
        boolean z11 = false;
        this(z11, z11, 3, null);
    }

    public final boolean a() {
        return this.isLow || this.isDisallowUpgrade;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsDisallowUpgrade() {
        return this.isDisallowUpgrade;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsLow() {
        return this.isLow;
    }

    public final void d(boolean z11) {
        this.isDisallowUpgrade = z11;
    }

    public final void e(boolean z11) {
        this.isLow = z11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LowBatteryStatus)) {
            return false;
        }
        LowBatteryStatus lowBatteryStatus = (LowBatteryStatus) other;
        return this.isLow == lowBatteryStatus.isLow && this.isDisallowUpgrade == lowBatteryStatus.isDisallowUpgrade;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z11 = this.isLow;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        boolean z12 = this.isDisallowUpgrade;
        return i11 + (z12 ? 1 : z12);
    }

    public String toString() {
        return "LowBatteryStatus(isLow=" + this.isLow + ", isDisallowUpgrade=" + this.isDisallowUpgrade + ')';
    }

    public LowBatteryStatus(boolean z11, boolean z12) {
        this.isLow = z11;
        this.isDisallowUpgrade = z12;
    }

    public /* synthetic */ LowBatteryStatus(boolean z11, boolean z12, int i11, f fVar) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12);
    }
}
