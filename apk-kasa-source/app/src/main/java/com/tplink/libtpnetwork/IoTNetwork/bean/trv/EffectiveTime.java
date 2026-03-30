package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: EffectiveTime.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJJ\u0010\u001e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010#\u001a\u00020\u0005H\u0016J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR\"\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EffectiveTime;", "", "type", "", "startMin", "", "endMin", "sunriseOffset", "sunsetOffset", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getEndMin", "()Ljava/lang/Integer;", "setEndMin", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getStartMin", "setStartMin", "getSunriseOffset", "setSunriseOffset", "getSunsetOffset", "setSunsetOffset", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EffectiveTime;", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EffectiveTime {

    @c("end_min")
    private Integer endMin;

    @c("start_min")
    private Integer startMin;

    @c("sunrise_offset")
    private Integer sunriseOffset;

    @c("sunset_offset")
    private Integer sunsetOffset;
    private String type;

    public EffectiveTime(@EffectiveTimeType String str, Integer num, Integer num2, Integer num3, Integer num4) {
        this.type = str;
        this.startMin = num;
        this.endMin = num2;
        this.sunriseOffset = num3;
        this.sunsetOffset = num4;
    }

    public static /* synthetic */ EffectiveTime copy$default(EffectiveTime effectiveTime, String str, Integer num, Integer num2, Integer num3, Integer num4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = effectiveTime.type;
        }
        if ((i11 & 2) != 0) {
            num = effectiveTime.startMin;
        }
        Integer num5 = num;
        if ((i11 & 4) != 0) {
            num2 = effectiveTime.endMin;
        }
        Integer num6 = num2;
        if ((i11 & 8) != 0) {
            num3 = effectiveTime.sunriseOffset;
        }
        Integer num7 = num3;
        if ((i11 & 16) != 0) {
            num4 = effectiveTime.sunsetOffset;
        }
        return effectiveTime.copy(str, num5, num6, num7, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStartMin() {
        return this.startMin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getEndMin() {
        return this.endMin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSunriseOffset() {
        return this.sunriseOffset;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getSunsetOffset() {
        return this.sunsetOffset;
    }

    public final EffectiveTime copy(@EffectiveTimeType String type, Integer startMin, Integer endMin, Integer sunriseOffset, Integer sunsetOffset) {
        return new EffectiveTime(type, startMin, endMin, sunriseOffset, sunsetOffset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!j.c(EffectiveTime.class, other != null ? other.getClass() : null)) {
            return false;
        }
        j.f(other, "null cannot be cast to non-null type com.tplink.libtpnetwork.IoTNetwork.bean.trv.EffectiveTime");
        EffectiveTime effectiveTime = (EffectiveTime) other;
        return j.c(this.type, effectiveTime.type) && j.c(this.startMin, effectiveTime.startMin) && j.c(this.endMin, effectiveTime.endMin) && j.c(this.sunriseOffset, effectiveTime.sunriseOffset) && j.c(this.sunsetOffset, effectiveTime.sunsetOffset);
    }

    public final Integer getEndMin() {
        return this.endMin;
    }

    public final Integer getStartMin() {
        return this.startMin;
    }

    public final Integer getSunriseOffset() {
        return this.sunriseOffset;
    }

    public final Integer getSunsetOffset() {
        return this.sunsetOffset;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Integer num = this.startMin;
        int iIntValue = (iHashCode + (num != null ? num.intValue() : 0)) * 31;
        Integer num2 = this.endMin;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        Integer num3 = this.sunriseOffset;
        int iIntValue3 = (iIntValue2 + (num3 != null ? num3.intValue() : 0)) * 31;
        Integer num4 = this.sunsetOffset;
        return iIntValue3 + (num4 != null ? num4.intValue() : 0);
    }

    public final void setEndMin(Integer num) {
        this.endMin = num;
    }

    public final void setStartMin(Integer num) {
        this.startMin = num;
    }

    public final void setSunriseOffset(Integer num) {
        this.sunriseOffset = num;
    }

    public final void setSunsetOffset(Integer num) {
        this.sunsetOffset = num;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "EffectiveTime(type=" + this.type + ", startMin=" + this.startMin + ", endMin=" + this.endMin + ", sunriseOffset=" + this.sunriseOffset + ", sunsetOffset=" + this.sunsetOffset + ')';
    }
}
