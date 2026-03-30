package es;

import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: es.d, reason: from toString */
/* JADX INFO: compiled from: ChartDataUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0014\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Les/d;", "", "Lpf0/j;", "a", "", "b", "", "toString", "", "hashCode", "other", "equals", "", "F", "c", "()F", "insideTemp", "d", "targetTemp", "e", "tempException", "", "Ljava/util/List;", "getDeviceStateList", "()Ljava/util/List;", "deviceStateList", "<init>", "(FFFLjava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DetailEntry {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final float insideTemp;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final float targetTemp;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final float tempException;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> deviceStateList;

    public DetailEntry(float f11, float f12, float f13, List<String> deviceStateList) {
        kotlin.jvm.internal.j.h(deviceStateList, "deviceStateList");
        this.insideTemp = f11;
        this.targetTemp = f12;
        this.tempException = f13;
        this.deviceStateList = deviceStateList;
    }

    public final void a() {
        this.deviceStateList.add(EnumTRVState.TRV_WINDOW_OPEN);
    }

    public final boolean b() {
        return this.deviceStateList.contains(EnumTRVState.TRV_WINDOW_OPEN);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getInsideTemp() {
        return this.insideTemp;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getTargetTemp() {
        return this.targetTemp;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getTempException() {
        return this.tempException;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailEntry)) {
            return false;
        }
        DetailEntry detailEntry = (DetailEntry) other;
        return Float.compare(this.insideTemp, detailEntry.insideTemp) == 0 && Float.compare(this.targetTemp, detailEntry.targetTemp) == 0 && Float.compare(this.tempException, detailEntry.tempException) == 0 && kotlin.jvm.internal.j.c(this.deviceStateList, detailEntry.deviceStateList);
    }

    public int hashCode() {
        return (((((Float.hashCode(this.insideTemp) * 31) + Float.hashCode(this.targetTemp)) * 31) + Float.hashCode(this.tempException)) * 31) + this.deviceStateList.hashCode();
    }

    public String toString() {
        return "DetailEntry(insideTemp=" + this.insideTemp + ", targetTemp=" + this.targetTemp + ", tempException=" + this.tempException + ", deviceStateList=" + this.deviceStateList + ')';
    }

    public /* synthetic */ DetailEntry(float f11, float f12, float f13, List list, int i11, kotlin.jvm.internal.f fVar) {
        this(f11, f12, f13, (i11 & 8) != 0 ? new ArrayList() : list);
    }
}
