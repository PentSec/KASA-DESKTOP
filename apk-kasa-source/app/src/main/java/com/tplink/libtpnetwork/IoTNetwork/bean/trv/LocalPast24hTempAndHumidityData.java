package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: ReportBeans.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\f\u001a\u00020\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0007¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0015\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0007HÆ\u0003J\u008d\u0001\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\f\u001a\u00020\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0007HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\bHÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\"\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/LocalPast24hTempAndHumidityData;", "", "localTime", "", "tempUnit", "", "past24hTemp", "", "", "past24hTempException", "past24hHumidity", "past24hHumidityException", "heatingTime", "targetTemp", "deviceStates", "(JLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/util/List;)V", "getDeviceStates", "()Ljava/util/List;", "getHeatingTime", "()I", "getLocalTime", "()J", "getPast24hHumidity", "getPast24hHumidityException", "getPast24hTemp", "getPast24hTempException", "getTargetTemp", "getTempUnit", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LocalPast24hTempAndHumidityData {

    @c("deviceState")
    private final List<List<String>> deviceStates;

    @c("heating_time")
    private final int heatingTime;

    @c("local_time")
    private final long localTime;

    @c("past24h_humidity")
    private final List<Integer> past24hHumidity;

    @c("past24h_humidity_exception")
    private final List<Integer> past24hHumidityException;

    @c("past24h_temp")
    private final List<Integer> past24hTemp;

    @c("past24h_temp_exception")
    private final List<Integer> past24hTempException;

    @c("target_temp")
    private final List<Integer> targetTemp;

    @c("temp_unit")
    private final String tempUnit;

    public LocalPast24hTempAndHumidityData(long j11, String tempUnit, List<Integer> past24hTemp, List<Integer> past24hTempException, List<Integer> past24hHumidity, List<Integer> past24hHumidityException, int i11, List<Integer> targetTemp, List<List<String>> deviceStates) {
        j.h(tempUnit, "tempUnit");
        j.h(past24hTemp, "past24hTemp");
        j.h(past24hTempException, "past24hTempException");
        j.h(past24hHumidity, "past24hHumidity");
        j.h(past24hHumidityException, "past24hHumidityException");
        j.h(targetTemp, "targetTemp");
        j.h(deviceStates, "deviceStates");
        this.localTime = j11;
        this.tempUnit = tempUnit;
        this.past24hTemp = past24hTemp;
        this.past24hTempException = past24hTempException;
        this.past24hHumidity = past24hHumidity;
        this.past24hHumidityException = past24hHumidityException;
        this.heatingTime = i11;
        this.targetTemp = targetTemp;
        this.deviceStates = deviceStates;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getLocalTime() {
        return this.localTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTempUnit() {
        return this.tempUnit;
    }

    public final List<Integer> component3() {
        return this.past24hTemp;
    }

    public final List<Integer> component4() {
        return this.past24hTempException;
    }

    public final List<Integer> component5() {
        return this.past24hHumidity;
    }

    public final List<Integer> component6() {
        return this.past24hHumidityException;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getHeatingTime() {
        return this.heatingTime;
    }

    public final List<Integer> component8() {
        return this.targetTemp;
    }

    public final List<List<String>> component9() {
        return this.deviceStates;
    }

    public final LocalPast24hTempAndHumidityData copy(long localTime, String tempUnit, List<Integer> past24hTemp, List<Integer> past24hTempException, List<Integer> past24hHumidity, List<Integer> past24hHumidityException, int heatingTime, List<Integer> targetTemp, List<List<String>> deviceStates) {
        j.h(tempUnit, "tempUnit");
        j.h(past24hTemp, "past24hTemp");
        j.h(past24hTempException, "past24hTempException");
        j.h(past24hHumidity, "past24hHumidity");
        j.h(past24hHumidityException, "past24hHumidityException");
        j.h(targetTemp, "targetTemp");
        j.h(deviceStates, "deviceStates");
        return new LocalPast24hTempAndHumidityData(localTime, tempUnit, past24hTemp, past24hTempException, past24hHumidity, past24hHumidityException, heatingTime, targetTemp, deviceStates);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalPast24hTempAndHumidityData)) {
            return false;
        }
        LocalPast24hTempAndHumidityData localPast24hTempAndHumidityData = (LocalPast24hTempAndHumidityData) other;
        return this.localTime == localPast24hTempAndHumidityData.localTime && j.c(this.tempUnit, localPast24hTempAndHumidityData.tempUnit) && j.c(this.past24hTemp, localPast24hTempAndHumidityData.past24hTemp) && j.c(this.past24hTempException, localPast24hTempAndHumidityData.past24hTempException) && j.c(this.past24hHumidity, localPast24hTempAndHumidityData.past24hHumidity) && j.c(this.past24hHumidityException, localPast24hTempAndHumidityData.past24hHumidityException) && this.heatingTime == localPast24hTempAndHumidityData.heatingTime && j.c(this.targetTemp, localPast24hTempAndHumidityData.targetTemp) && j.c(this.deviceStates, localPast24hTempAndHumidityData.deviceStates);
    }

    public final List<List<String>> getDeviceStates() {
        return this.deviceStates;
    }

    public final int getHeatingTime() {
        return this.heatingTime;
    }

    public final long getLocalTime() {
        return this.localTime;
    }

    public final List<Integer> getPast24hHumidity() {
        return this.past24hHumidity;
    }

    public final List<Integer> getPast24hHumidityException() {
        return this.past24hHumidityException;
    }

    public final List<Integer> getPast24hTemp() {
        return this.past24hTemp;
    }

    public final List<Integer> getPast24hTempException() {
        return this.past24hTempException;
    }

    public final List<Integer> getTargetTemp() {
        return this.targetTemp;
    }

    public final String getTempUnit() {
        return this.tempUnit;
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(this.localTime) * 31) + this.tempUnit.hashCode()) * 31) + this.past24hTemp.hashCode()) * 31) + this.past24hTempException.hashCode()) * 31) + this.past24hHumidity.hashCode()) * 31) + this.past24hHumidityException.hashCode()) * 31) + Integer.hashCode(this.heatingTime)) * 31) + this.targetTemp.hashCode()) * 31) + this.deviceStates.hashCode();
    }

    public String toString() {
        return "LocalPast24hTempAndHumidityData(localTime=" + this.localTime + ", tempUnit=" + this.tempUnit + ", past24hTemp=" + this.past24hTemp + ", past24hTempException=" + this.past24hTempException + ", past24hHumidity=" + this.past24hHumidity + ", past24hHumidityException=" + this.past24hHumidityException + ", heatingTime=" + this.heatingTime + ", targetTemp=" + this.targetTemp + ", deviceStates=" + this.deviceStates + ')';
    }
}
