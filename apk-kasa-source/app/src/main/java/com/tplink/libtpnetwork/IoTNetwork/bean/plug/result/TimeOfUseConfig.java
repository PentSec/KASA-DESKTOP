package com.tplink.libtpnetwork.IoTNetwork.bean.plug.result;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: ElectricityPriceConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0007\"\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/TimeOfUseConfig;", "", "summerConfig", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;", "winterConfig", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;)V", "getSummerConfig", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;", "getWinterConfig", "setWinterConfig", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TimeOfUseConfig {

    @c("summer")
    private final SeasonConfig summerConfig;

    @c("winter")
    private SeasonConfig winterConfig;

    public TimeOfUseConfig(SeasonConfig summerConfig, SeasonConfig winterConfig) {
        j.h(summerConfig, "summerConfig");
        j.h(winterConfig, "winterConfig");
        this.summerConfig = summerConfig;
        this.winterConfig = winterConfig;
    }

    public static /* synthetic */ TimeOfUseConfig copy$default(TimeOfUseConfig timeOfUseConfig, SeasonConfig seasonConfig, SeasonConfig seasonConfig2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            seasonConfig = timeOfUseConfig.summerConfig;
        }
        if ((i11 & 2) != 0) {
            seasonConfig2 = timeOfUseConfig.winterConfig;
        }
        return timeOfUseConfig.copy(seasonConfig, seasonConfig2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SeasonConfig getSummerConfig() {
        return this.summerConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SeasonConfig getWinterConfig() {
        return this.winterConfig;
    }

    public final TimeOfUseConfig copy(SeasonConfig summerConfig, SeasonConfig winterConfig) {
        j.h(summerConfig, "summerConfig");
        j.h(winterConfig, "winterConfig");
        return new TimeOfUseConfig(summerConfig, winterConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeOfUseConfig)) {
            return false;
        }
        TimeOfUseConfig timeOfUseConfig = (TimeOfUseConfig) other;
        return j.c(this.summerConfig, timeOfUseConfig.summerConfig) && j.c(this.winterConfig, timeOfUseConfig.winterConfig);
    }

    public final SeasonConfig getSummerConfig() {
        return this.summerConfig;
    }

    public final SeasonConfig getWinterConfig() {
        return this.winterConfig;
    }

    public int hashCode() {
        return (this.summerConfig.hashCode() * 31) + this.winterConfig.hashCode();
    }

    public final void setWinterConfig(SeasonConfig seasonConfig) {
        j.h(seasonConfig, "<set-?>");
        this.winterConfig = seasonConfig;
    }

    public String toString() {
        return "TimeOfUseConfig(summerConfig=" + this.summerConfig + ", winterConfig=" + this.winterConfig + ')';
    }
}
