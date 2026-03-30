package es;

import kotlin.Metadata;

/* JADX INFO: renamed from: es.h, reason: from toString */
/* JADX INFO: compiled from: ChartDataUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0004\u0012\u0006\u0010\u001e\u001a\u00020\u001a\u0012\b\b\u0002\u0010 \u001a\u00020\t\u0012\b\b\u0002\u0010\"\u001a\u00020\t\u0012\b\b\u0002\u0010#\u001a\u00020\u0004\u0012\b\b\u0002\u0010$\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\n\u0010\u0014R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010 \u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\"\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b!\u0010\rR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u0018\u0010\u0014¨\u0006'"}, d2 = {"Les/h;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "F", "f", "()F", "tempMax", "b", "h", "tempMin", "c", "I", "()I", "hmdtMax", "d", "hmdtMin", "e", "heatingSum", "", "J", "j", "()J", "timestamp", "g", "tempMaxException", "i", "tempMinException", "hmdtMaxException", "hmdtMinException", "<init>", "(FFIIIJFFII)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class MonthOrYearItemLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final float tempMax;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final float tempMin;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int hmdtMax;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int hmdtMin;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int heatingSum;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final float tempMaxException;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final float tempMinException;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final int hmdtMaxException;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final int hmdtMinException;

    public MonthOrYearItemLocal(float f11, float f12, int i11, int i12, int i13, long j11, float f13, float f14, int i14, int i15) {
        this.tempMax = f11;
        this.tempMin = f12;
        this.hmdtMax = i11;
        this.hmdtMin = i12;
        this.heatingSum = i13;
        this.timestamp = j11;
        this.tempMaxException = f13;
        this.tempMinException = f14;
        this.hmdtMaxException = i14;
        this.hmdtMinException = i15;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getHeatingSum() {
        return this.heatingSum;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getHmdtMax() {
        return this.hmdtMax;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getHmdtMaxException() {
        return this.hmdtMaxException;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getHmdtMin() {
        return this.hmdtMin;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getHmdtMinException() {
        return this.hmdtMinException;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonthOrYearItemLocal)) {
            return false;
        }
        MonthOrYearItemLocal monthOrYearItemLocal = (MonthOrYearItemLocal) other;
        return Float.compare(this.tempMax, monthOrYearItemLocal.tempMax) == 0 && Float.compare(this.tempMin, monthOrYearItemLocal.tempMin) == 0 && this.hmdtMax == monthOrYearItemLocal.hmdtMax && this.hmdtMin == monthOrYearItemLocal.hmdtMin && this.heatingSum == monthOrYearItemLocal.heatingSum && this.timestamp == monthOrYearItemLocal.timestamp && Float.compare(this.tempMaxException, monthOrYearItemLocal.tempMaxException) == 0 && Float.compare(this.tempMinException, monthOrYearItemLocal.tempMinException) == 0 && this.hmdtMaxException == monthOrYearItemLocal.hmdtMaxException && this.hmdtMinException == monthOrYearItemLocal.hmdtMinException;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getTempMax() {
        return this.tempMax;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final float getTempMaxException() {
        return this.tempMaxException;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final float getTempMin() {
        return this.tempMin;
    }

    public int hashCode() {
        return (((((((((((((((((Float.hashCode(this.tempMax) * 31) + Float.hashCode(this.tempMin)) * 31) + Integer.hashCode(this.hmdtMax)) * 31) + Integer.hashCode(this.hmdtMin)) * 31) + Integer.hashCode(this.heatingSum)) * 31) + Long.hashCode(this.timestamp)) * 31) + Float.hashCode(this.tempMaxException)) * 31) + Float.hashCode(this.tempMinException)) * 31) + Integer.hashCode(this.hmdtMaxException)) * 31) + Integer.hashCode(this.hmdtMinException);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final float getTempMinException() {
        return this.tempMinException;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public String toString() {
        return "MonthOrYearItemLocal(tempMax=" + this.tempMax + ", tempMin=" + this.tempMin + ", hmdtMax=" + this.hmdtMax + ", hmdtMin=" + this.hmdtMin + ", heatingSum=" + this.heatingSum + ", timestamp=" + this.timestamp + ", tempMaxException=" + this.tempMaxException + ", tempMinException=" + this.tempMinException + ", hmdtMaxException=" + this.hmdtMaxException + ", hmdtMinException=" + this.hmdtMinException + ')';
    }

    public /* synthetic */ MonthOrYearItemLocal(float f11, float f12, int i11, int i12, int i13, long j11, float f13, float f14, int i14, int i15, int i16, kotlin.jvm.internal.f fVar) {
        this((i16 & 1) != 0 ? -1000.0f : f11, (i16 & 2) != 0 ? -1000.0f : f12, (i16 & 4) != 0 ? -1000 : i11, (i16 & 8) != 0 ? -1000 : i12, (i16 & 16) != 0 ? -1000 : i13, j11, (i16 & 64) != 0 ? -1000.0f : f13, (i16 & 128) != 0 ? -1000.0f : f14, (i16 & 256) != 0 ? -1000 : i14, (i16 & 512) != 0 ? -1000 : i15);
    }
}
