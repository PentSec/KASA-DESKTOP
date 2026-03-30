package es;

import androidx.core.app.NotificationManagerCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: es.b, reason: from toString */
/* JADX INFO: compiled from: ChartDataUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0004\b\"\u0010#J\u0006\u0010\u0003\u001a\u00020\u0002J6\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bJ\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00138\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00138\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b \u0010\u0016¨\u0006$"}, d2 = {"Les/b;", "", "Lpf0/j;", "a", "", "temp", "tempException", "", "humidity", "humidityException", "targetTemp", "", "isWindowOpen", "b", "", "toString", "hashCode", "other", "equals", "", "Ljava/util/List;", "g", "()Ljava/util/List;", "temperatureList", "f", "temperatureExceptionList", "c", "d", "humidityList", "humidityExceptionList", "e", "targetTempList", "h", "windowOpenList", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DayHistoryDataLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Float> temperatureList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Float> temperatureExceptionList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Integer> humidityList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Integer> humidityExceptionList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Float> targetTempList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Boolean> windowOpenList;

    public DayHistoryDataLocal() {
        this(null, null, null, null, null, null, 63, null);
    }

    public final void a() {
        List<Float> list = this.temperatureList;
        Float fValueOf = Float.valueOf(-1000.0f);
        list.add(fValueOf);
        this.temperatureExceptionList.add(fValueOf);
        List<Integer> list2 = this.humidityList;
        Integer numValueOf = Integer.valueOf(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED);
        list2.add(numValueOf);
        this.humidityExceptionList.add(numValueOf);
        this.targetTempList.add(fValueOf);
        this.windowOpenList.add(Boolean.FALSE);
    }

    public final void b(float f11, float f12, int i11, int i12, float f13, boolean z11) {
        this.temperatureList.add(Float.valueOf(f11));
        this.temperatureExceptionList.add(Float.valueOf(f12));
        this.humidityList.add(Integer.valueOf(i11));
        this.humidityExceptionList.add(Integer.valueOf(i12));
        this.targetTempList.add(Float.valueOf(f13));
        this.windowOpenList.add(Boolean.valueOf(z11));
    }

    public final List<Integer> c() {
        return this.humidityExceptionList;
    }

    public final List<Integer> d() {
        return this.humidityList;
    }

    public final List<Float> e() {
        return this.targetTempList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DayHistoryDataLocal)) {
            return false;
        }
        DayHistoryDataLocal dayHistoryDataLocal = (DayHistoryDataLocal) other;
        return kotlin.jvm.internal.j.c(this.temperatureList, dayHistoryDataLocal.temperatureList) && kotlin.jvm.internal.j.c(this.temperatureExceptionList, dayHistoryDataLocal.temperatureExceptionList) && kotlin.jvm.internal.j.c(this.humidityList, dayHistoryDataLocal.humidityList) && kotlin.jvm.internal.j.c(this.humidityExceptionList, dayHistoryDataLocal.humidityExceptionList) && kotlin.jvm.internal.j.c(this.targetTempList, dayHistoryDataLocal.targetTempList) && kotlin.jvm.internal.j.c(this.windowOpenList, dayHistoryDataLocal.windowOpenList);
    }

    public final List<Float> f() {
        return this.temperatureExceptionList;
    }

    public final List<Float> g() {
        return this.temperatureList;
    }

    public final List<Boolean> h() {
        return this.windowOpenList;
    }

    public int hashCode() {
        return (((((((((this.temperatureList.hashCode() * 31) + this.temperatureExceptionList.hashCode()) * 31) + this.humidityList.hashCode()) * 31) + this.humidityExceptionList.hashCode()) * 31) + this.targetTempList.hashCode()) * 31) + this.windowOpenList.hashCode();
    }

    public String toString() {
        return "DayHistoryDataLocal(temperatureList=" + this.temperatureList + ", temperatureExceptionList=" + this.temperatureExceptionList + ", humidityList=" + this.humidityList + ", humidityExceptionList=" + this.humidityExceptionList + ", targetTempList=" + this.targetTempList + ", windowOpenList=" + this.windowOpenList + ')';
    }

    public DayHistoryDataLocal(List<Float> temperatureList, List<Float> temperatureExceptionList, List<Integer> humidityList, List<Integer> humidityExceptionList, List<Float> targetTempList, List<Boolean> windowOpenList) {
        kotlin.jvm.internal.j.h(temperatureList, "temperatureList");
        kotlin.jvm.internal.j.h(temperatureExceptionList, "temperatureExceptionList");
        kotlin.jvm.internal.j.h(humidityList, "humidityList");
        kotlin.jvm.internal.j.h(humidityExceptionList, "humidityExceptionList");
        kotlin.jvm.internal.j.h(targetTempList, "targetTempList");
        kotlin.jvm.internal.j.h(windowOpenList, "windowOpenList");
        this.temperatureList = temperatureList;
        this.temperatureExceptionList = temperatureExceptionList;
        this.humidityList = humidityList;
        this.humidityExceptionList = humidityExceptionList;
        this.targetTempList = targetTempList;
        this.windowOpenList = windowOpenList;
    }

    public /* synthetic */ DayHistoryDataLocal(List list, List list2, List list3, List list4, List list5, List list6, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? new ArrayList() : list, (i11 & 2) != 0 ? new ArrayList() : list2, (i11 & 4) != 0 ? new ArrayList() : list3, (i11 & 8) != 0 ? new ArrayList() : list4, (i11 & 16) != 0 ? new ArrayList() : list5, (i11 & 32) != 0 ? new ArrayList() : list6);
    }
}
