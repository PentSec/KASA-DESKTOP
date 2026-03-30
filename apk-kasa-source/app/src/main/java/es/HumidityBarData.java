package es;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: renamed from: es.e, reason: from toString */
/* JADX INFO: compiled from: ChartDataUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR'\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000eR'\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0010\u0010\u000eR'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0018"}, d2 = {"Les/e;", "", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "highHumidity", "b", "c", "lowHumidity", "highHumidityException", "d", "lowHumidityException", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class HumidityBarData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final ArrayList<Float> highHumidity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final ArrayList<Float> lowHumidity;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final ArrayList<Float> highHumidityException;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final ArrayList<Float> lowHumidityException;

    public HumidityBarData(ArrayList<Float> highHumidity, ArrayList<Float> lowHumidity, ArrayList<Float> highHumidityException, ArrayList<Float> lowHumidityException) {
        kotlin.jvm.internal.j.h(highHumidity, "highHumidity");
        kotlin.jvm.internal.j.h(lowHumidity, "lowHumidity");
        kotlin.jvm.internal.j.h(highHumidityException, "highHumidityException");
        kotlin.jvm.internal.j.h(lowHumidityException, "lowHumidityException");
        this.highHumidity = highHumidity;
        this.lowHumidity = lowHumidity;
        this.highHumidityException = highHumidityException;
        this.lowHumidityException = lowHumidityException;
    }

    public final ArrayList<Float> a() {
        return this.highHumidity;
    }

    public final ArrayList<Float> b() {
        return this.highHumidityException;
    }

    public final ArrayList<Float> c() {
        return this.lowHumidity;
    }

    public final ArrayList<Float> d() {
        return this.lowHumidityException;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HumidityBarData)) {
            return false;
        }
        HumidityBarData humidityBarData = (HumidityBarData) other;
        return kotlin.jvm.internal.j.c(this.highHumidity, humidityBarData.highHumidity) && kotlin.jvm.internal.j.c(this.lowHumidity, humidityBarData.lowHumidity) && kotlin.jvm.internal.j.c(this.highHumidityException, humidityBarData.highHumidityException) && kotlin.jvm.internal.j.c(this.lowHumidityException, humidityBarData.lowHumidityException);
    }

    public int hashCode() {
        return (((((this.highHumidity.hashCode() * 31) + this.lowHumidity.hashCode()) * 31) + this.highHumidityException.hashCode()) * 31) + this.lowHumidityException.hashCode();
    }

    public String toString() {
        return "HumidityBarData(highHumidity=" + this.highHumidity + ", lowHumidity=" + this.lowHumidity + ", highHumidityException=" + this.highHumidityException + ", lowHumidityException=" + this.lowHumidityException + ')';
    }
}
