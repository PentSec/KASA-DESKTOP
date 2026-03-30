package com.tplink.libtpnetwork.IoTNetwork.bean.plug.result;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: ElectricityPriceConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;", "", "type", "", "constantPrice", "", "timeOfUseConfig", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/TimeOfUseConfig;", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/TimeOfUseConfig;)V", "getConstantPrice", "()Ljava/lang/Integer;", "setConstantPrice", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTimeOfUseConfig", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/TimeOfUseConfig;", "setTimeOfUseConfig", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/TimeOfUseConfig;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/TimeOfUseConfig;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ElectricityPriceConfig {

    @c("constant_price")
    private Integer constantPrice;

    @c("time_of_use_config")
    private TimeOfUseConfig timeOfUseConfig;

    @c("type")
    private String type;

    public ElectricityPriceConfig(String str, Integer num, TimeOfUseConfig timeOfUseConfig) {
        this.type = str;
        this.constantPrice = num;
        this.timeOfUseConfig = timeOfUseConfig;
    }

    public static /* synthetic */ ElectricityPriceConfig copy$default(ElectricityPriceConfig electricityPriceConfig, String str, Integer num, TimeOfUseConfig timeOfUseConfig, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = electricityPriceConfig.type;
        }
        if ((i11 & 2) != 0) {
            num = electricityPriceConfig.constantPrice;
        }
        if ((i11 & 4) != 0) {
            timeOfUseConfig = electricityPriceConfig.timeOfUseConfig;
        }
        return electricityPriceConfig.copy(str, num, timeOfUseConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getConstantPrice() {
        return this.constantPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TimeOfUseConfig getTimeOfUseConfig() {
        return this.timeOfUseConfig;
    }

    public final ElectricityPriceConfig copy(String type, Integer constantPrice, TimeOfUseConfig timeOfUseConfig) {
        return new ElectricityPriceConfig(type, constantPrice, timeOfUseConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ElectricityPriceConfig)) {
            return false;
        }
        ElectricityPriceConfig electricityPriceConfig = (ElectricityPriceConfig) other;
        return j.c(this.type, electricityPriceConfig.type) && j.c(this.constantPrice, electricityPriceConfig.constantPrice) && j.c(this.timeOfUseConfig, electricityPriceConfig.timeOfUseConfig);
    }

    public final Integer getConstantPrice() {
        return this.constantPrice;
    }

    public final TimeOfUseConfig getTimeOfUseConfig() {
        return this.timeOfUseConfig;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.constantPrice;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        TimeOfUseConfig timeOfUseConfig = this.timeOfUseConfig;
        return iHashCode2 + (timeOfUseConfig != null ? timeOfUseConfig.hashCode() : 0);
    }

    public final void setConstantPrice(Integer num) {
        this.constantPrice = num;
    }

    public final void setTimeOfUseConfig(TimeOfUseConfig timeOfUseConfig) {
        this.timeOfUseConfig = timeOfUseConfig;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "ElectricityPriceConfig(type=" + this.type + ", constantPrice=" + this.constantPrice + ", timeOfUseConfig=" + this.timeOfUseConfig + ')';
    }
}
