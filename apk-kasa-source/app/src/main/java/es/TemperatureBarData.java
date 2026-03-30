package es;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: renamed from: es.m, reason: from toString */
/* JADX INFO: compiled from: ChartDataUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR'\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000eR'\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0010\u0010\u000eR'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0018"}, d2 = {"Les/m;", "", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "highTemp", "b", "c", "lowTemp", "highTempException", "d", "lowTempException", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class TemperatureBarData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final ArrayList<Float> highTemp;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final ArrayList<Float> lowTemp;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final ArrayList<Float> highTempException;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final ArrayList<Float> lowTempException;

    public TemperatureBarData(ArrayList<Float> highTemp, ArrayList<Float> lowTemp, ArrayList<Float> highTempException, ArrayList<Float> lowTempException) {
        kotlin.jvm.internal.j.h(highTemp, "highTemp");
        kotlin.jvm.internal.j.h(lowTemp, "lowTemp");
        kotlin.jvm.internal.j.h(highTempException, "highTempException");
        kotlin.jvm.internal.j.h(lowTempException, "lowTempException");
        this.highTemp = highTemp;
        this.lowTemp = lowTemp;
        this.highTempException = highTempException;
        this.lowTempException = lowTempException;
    }

    public final ArrayList<Float> a() {
        return this.highTemp;
    }

    public final ArrayList<Float> b() {
        return this.highTempException;
    }

    public final ArrayList<Float> c() {
        return this.lowTemp;
    }

    public final ArrayList<Float> d() {
        return this.lowTempException;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemperatureBarData)) {
            return false;
        }
        TemperatureBarData temperatureBarData = (TemperatureBarData) other;
        return kotlin.jvm.internal.j.c(this.highTemp, temperatureBarData.highTemp) && kotlin.jvm.internal.j.c(this.lowTemp, temperatureBarData.lowTemp) && kotlin.jvm.internal.j.c(this.highTempException, temperatureBarData.highTempException) && kotlin.jvm.internal.j.c(this.lowTempException, temperatureBarData.lowTempException);
    }

    public int hashCode() {
        return (((((this.highTemp.hashCode() * 31) + this.lowTemp.hashCode()) * 31) + this.highTempException.hashCode()) * 31) + this.lowTempException.hashCode();
    }

    public String toString() {
        return "TemperatureBarData(highTemp=" + this.highTemp + ", lowTemp=" + this.lowTemp + ", highTempException=" + this.highTempException + ", lowTempException=" + this.lowTempException + ')';
    }
}
