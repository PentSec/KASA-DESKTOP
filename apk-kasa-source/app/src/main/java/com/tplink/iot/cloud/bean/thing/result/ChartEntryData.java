package com.tplink.iot.cloud.bean.thing.result;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempReportResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0003J/\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\"\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/ChartEntryData;", "", "targetTemp", "", "insideTemp", "", "deviceState", "", "", "(IFLjava/util/List;)V", "getDeviceState", "()Ljava/util/List;", "setDeviceState", "(Ljava/util/List;)V", "getInsideTemp", "()F", "setInsideTemp", "(F)V", "getTargetTemp", "()I", "setTargetTemp", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ChartEntryData {
    private List<String> deviceState;
    private float insideTemp;
    private int targetTemp;

    public ChartEntryData(int i11, float f11, List<String> deviceState) {
        j.h(deviceState, "deviceState");
        this.targetTemp = i11;
        this.insideTemp = f11;
        this.deviceState = deviceState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChartEntryData copy$default(ChartEntryData chartEntryData, int i11, float f11, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = chartEntryData.targetTemp;
        }
        if ((i12 & 2) != 0) {
            f11 = chartEntryData.insideTemp;
        }
        if ((i12 & 4) != 0) {
            list = chartEntryData.deviceState;
        }
        return chartEntryData.copy(i11, f11, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTargetTemp() {
        return this.targetTemp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getInsideTemp() {
        return this.insideTemp;
    }

    public final List<String> component3() {
        return this.deviceState;
    }

    public final ChartEntryData copy(int targetTemp, float insideTemp, List<String> deviceState) {
        j.h(deviceState, "deviceState");
        return new ChartEntryData(targetTemp, insideTemp, deviceState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChartEntryData)) {
            return false;
        }
        ChartEntryData chartEntryData = (ChartEntryData) other;
        return this.targetTemp == chartEntryData.targetTemp && Float.compare(this.insideTemp, chartEntryData.insideTemp) == 0 && j.c(this.deviceState, chartEntryData.deviceState);
    }

    public final List<String> getDeviceState() {
        return this.deviceState;
    }

    public final float getInsideTemp() {
        return this.insideTemp;
    }

    public final int getTargetTemp() {
        return this.targetTemp;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.targetTemp) * 31) + Float.hashCode(this.insideTemp)) * 31) + this.deviceState.hashCode();
    }

    public final void setDeviceState(List<String> list) {
        j.h(list, "<set-?>");
        this.deviceState = list;
    }

    public final void setInsideTemp(float f11) {
        this.insideTemp = f11;
    }

    public final void setTargetTemp(int i11) {
        this.targetTemp = i11;
    }

    public String toString() {
        return "ChartEntryData(targetTemp=" + this.targetTemp + ", insideTemp=" + this.insideTemp + ", deviceState=" + this.deviceState + ')';
    }
}
