package com.tplink.libtpnetwork.IoTNetwork.bean.plug.result;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: ElectricityPriceConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002Bk\u0012\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0002\u0010\fJ\u0019\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0019\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\u0019\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\u0080\u0001\u0010$\u001a\u00020\u00002\u0018\b\u0002\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\"\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\"\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0010R.\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R.\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019¨\u0006,"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;", "", "()V", "period", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "offPeak", "midPeak", "onPeak", "weekdayConfig", "weekendConfig", "(Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getMidPeak", "()Ljava/lang/Integer;", "setMidPeak", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getOffPeak", "setOffPeak", "getOnPeak", "setOnPeak", "getPeriod", "()Ljava/util/ArrayList;", "setPeriod", "(Ljava/util/ArrayList;)V", "getWeekdayConfig", "setWeekdayConfig", "getWeekendConfig", "setWeekendConfig", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/ArrayList;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/ArrayList;Ljava/util/ArrayList;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SeasonConfig {

    @c("midpeak")
    private Integer midPeak;

    @c("offpeak")
    private Integer offPeak;

    @c("onpeak")
    private Integer onPeak;

    @c("period")
    private ArrayList<Integer> period;

    @c("weekday_config")
    private ArrayList<Integer> weekdayConfig;

    @c("weekend_config")
    private ArrayList<Integer> weekendConfig;

    public SeasonConfig(ArrayList<Integer> period, Integer num, Integer num2, Integer num3, ArrayList<Integer> weekdayConfig, ArrayList<Integer> weekendConfig) {
        j.h(period, "period");
        j.h(weekdayConfig, "weekdayConfig");
        j.h(weekendConfig, "weekendConfig");
        this.period = period;
        this.offPeak = num;
        this.midPeak = num2;
        this.onPeak = num3;
        this.weekdayConfig = weekdayConfig;
        this.weekendConfig = weekendConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SeasonConfig copy$default(SeasonConfig seasonConfig, ArrayList arrayList, Integer num, Integer num2, Integer num3, ArrayList arrayList2, ArrayList arrayList3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            arrayList = seasonConfig.period;
        }
        if ((i11 & 2) != 0) {
            num = seasonConfig.offPeak;
        }
        Integer num4 = num;
        if ((i11 & 4) != 0) {
            num2 = seasonConfig.midPeak;
        }
        Integer num5 = num2;
        if ((i11 & 8) != 0) {
            num3 = seasonConfig.onPeak;
        }
        Integer num6 = num3;
        if ((i11 & 16) != 0) {
            arrayList2 = seasonConfig.weekdayConfig;
        }
        ArrayList arrayList4 = arrayList2;
        if ((i11 & 32) != 0) {
            arrayList3 = seasonConfig.weekendConfig;
        }
        return seasonConfig.copy(arrayList, num4, num5, num6, arrayList4, arrayList3);
    }

    public final ArrayList<Integer> component1() {
        return this.period;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getOffPeak() {
        return this.offPeak;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMidPeak() {
        return this.midPeak;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getOnPeak() {
        return this.onPeak;
    }

    public final ArrayList<Integer> component5() {
        return this.weekdayConfig;
    }

    public final ArrayList<Integer> component6() {
        return this.weekendConfig;
    }

    public final SeasonConfig copy(ArrayList<Integer> period, Integer offPeak, Integer midPeak, Integer onPeak, ArrayList<Integer> weekdayConfig, ArrayList<Integer> weekendConfig) {
        j.h(period, "period");
        j.h(weekdayConfig, "weekdayConfig");
        j.h(weekendConfig, "weekendConfig");
        return new SeasonConfig(period, offPeak, midPeak, onPeak, weekdayConfig, weekendConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeasonConfig)) {
            return false;
        }
        SeasonConfig seasonConfig = (SeasonConfig) other;
        return j.c(this.period, seasonConfig.period) && j.c(this.offPeak, seasonConfig.offPeak) && j.c(this.midPeak, seasonConfig.midPeak) && j.c(this.onPeak, seasonConfig.onPeak) && j.c(this.weekdayConfig, seasonConfig.weekdayConfig) && j.c(this.weekendConfig, seasonConfig.weekendConfig);
    }

    public final Integer getMidPeak() {
        return this.midPeak;
    }

    public final Integer getOffPeak() {
        return this.offPeak;
    }

    public final Integer getOnPeak() {
        return this.onPeak;
    }

    public final ArrayList<Integer> getPeriod() {
        return this.period;
    }

    public final ArrayList<Integer> getWeekdayConfig() {
        return this.weekdayConfig;
    }

    public final ArrayList<Integer> getWeekendConfig() {
        return this.weekendConfig;
    }

    public int hashCode() {
        int iHashCode = this.period.hashCode() * 31;
        Integer num = this.offPeak;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.midPeak;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.onPeak;
        return ((((iHashCode3 + (num3 != null ? num3.hashCode() : 0)) * 31) + this.weekdayConfig.hashCode()) * 31) + this.weekendConfig.hashCode();
    }

    public final void setMidPeak(Integer num) {
        this.midPeak = num;
    }

    public final void setOffPeak(Integer num) {
        this.offPeak = num;
    }

    public final void setOnPeak(Integer num) {
        this.onPeak = num;
    }

    public final void setPeriod(ArrayList<Integer> arrayList) {
        j.h(arrayList, "<set-?>");
        this.period = arrayList;
    }

    public final void setWeekdayConfig(ArrayList<Integer> arrayList) {
        j.h(arrayList, "<set-?>");
        this.weekdayConfig = arrayList;
    }

    public final void setWeekendConfig(ArrayList<Integer> arrayList) {
        j.h(arrayList, "<set-?>");
        this.weekendConfig = arrayList;
    }

    public String toString() {
        return "SeasonConfig(period=" + this.period + ", offPeak=" + this.offPeak + ", midPeak=" + this.midPeak + ", onPeak=" + this.onPeak + ", weekdayConfig=" + this.weekdayConfig + ", weekendConfig=" + this.weekendConfig + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeasonConfig() {
        this(r.e(0, 0, 0, 0), 0, 0, 0, new ArrayList(24), new ArrayList(24));
        for (int i11 = 0; i11 < 24; i11++) {
            this.weekdayConfig.add(1);
            this.weekendConfig.add(1);
        }
    }
}
