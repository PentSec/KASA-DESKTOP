package es;

import kotlin.Metadata;

/* JADX INFO: renamed from: es.j, reason: from toString */
/* JADX INFO: compiled from: SmartControlUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0012\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u000e\u0010\u0011R\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0015\u0010\f¨\u0006\u0019"}, d2 = {"Les/j;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "c", "()I", "startMin", "b", "endMin", "Z", "()Z", "frostProtectionOn", "d", "targetTemp", "e", "time", "<init>", "(IIZII)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ScheduleRule {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int startMin;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int endMin;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean frostProtectionOn;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int targetTemp;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int time;

    public ScheduleRule(int i11, int i12, boolean z11, int i13, int i14) {
        this.startMin = i11;
        this.endMin = i12;
        this.frostProtectionOn = z11;
        this.targetTemp = i13;
        this.time = i14;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getEndMin() {
        return this.endMin;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getFrostProtectionOn() {
        return this.frostProtectionOn;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getStartMin() {
        return this.startMin;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getTargetTemp() {
        return this.targetTemp;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getTime() {
        return this.time;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduleRule)) {
            return false;
        }
        ScheduleRule scheduleRule = (ScheduleRule) other;
        return this.startMin == scheduleRule.startMin && this.endMin == scheduleRule.endMin && this.frostProtectionOn == scheduleRule.frostProtectionOn && this.targetTemp == scheduleRule.targetTemp && this.time == scheduleRule.time;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.startMin) * 31) + Integer.hashCode(this.endMin)) * 31;
        boolean z11 = this.frostProtectionOn;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return ((((iHashCode + r12) * 31) + Integer.hashCode(this.targetTemp)) * 31) + Integer.hashCode(this.time);
    }

    public String toString() {
        return "ScheduleRule(startMin=" + this.startMin + ", endMin=" + this.endMin + ", frostProtectionOn=" + this.frostProtectionOn + ", targetTemp=" + this.targetTemp + ", time=" + this.time + ')';
    }
}
