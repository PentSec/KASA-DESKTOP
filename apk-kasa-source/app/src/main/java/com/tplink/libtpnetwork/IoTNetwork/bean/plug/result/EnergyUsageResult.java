package com.tplink.libtpnetwork.IoTNetwork.bean.plug.result;

import android.annotation.SuppressLint;
import com.tplink.iot.cloud.bean.thing.common.ThingEnergyUsage;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import qb0.a;
import z3.c;

/* JADX INFO: compiled from: EnergyUsageResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001PB\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u0095\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f\u0012\u0014\u0010\u0010\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f\u0018\u00010\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0002\u0010\u0014J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fHÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fHÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\b0\u000fHÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00100J\t\u0010B\u001a\u00020\bHÆ\u0003J\t\u0010C\u001a\u00020\bHÆ\u0003J\t\u0010D\u001a\u00020\bHÆ\u0003J\t\u0010E\u001a\u00020\bHÆ\u0003J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fHÆ\u0003J\u0017\u0010G\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f\u0018\u00010\u000fHÆ\u0003J¶\u0001\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u000fHÆ\u0001¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020\bHÖ\u0001J\b\u0010N\u001a\u00020\"H\u0003J\t\u0010O\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001e\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R\u001e\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b/\u00100\"\u0004\b1\u00102R(\u0010\u0010\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001a\"\u0004\b5\u0010\u001cR\u0011\u00106\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b7\u0010\u0016R\u001e\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0016\"\u0004\b9\u0010\u0018R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0016\"\u0004\b;\u0010\u0018¨\u0006Q"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult;", "", "thingEnergyUsage", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEnergyUsage;", "(Lcom/tplink/iot/cloud/bean/thing/common/ThingEnergyUsage;)V", "localTime", "", "todayRuntime", "", "past7Runtime", "monthRuntime", "todayEnergy", "monthEnergy", "currentPower", "past24h", "", "past7d", "past30d", "past1y", "electricityCharge", "(Ljava/lang/String;ILjava/lang/Integer;IIIILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCurrentPower", "()I", "setCurrentPower", "(I)V", "getElectricityCharge", "()Ljava/util/List;", "setElectricityCharge", "(Ljava/util/List;)V", "getLocalTime", "()Ljava/lang/String;", "setLocalTime", "(Ljava/lang/String;)V", "localTimeInMS", "", "getLocalTimeInMS", "()J", "getMonthEnergy", "setMonthEnergy", "getMonthRuntime", "setMonthRuntime", "getPast1y", "setPast1y", "getPast24h", "setPast24h", "getPast30d", "setPast30d", "getPast7Runtime", "()Ljava/lang/Integer;", "setPast7Runtime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPast7d", "setPast7d", "past7dCount", "getPast7dCount", "getTodayEnergy", "setTodayEnergy", "getTodayRuntime", "setTodayRuntime", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;ILjava/lang/Integer;IIIILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult;", "equals", "", "other", "hashCode", "parseLocalTime", "toString", "PowerDataBeanV1", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EnergyUsageResult {

    @c("current_power")
    private int currentPower;

    @c("electricity_charge")
    private List<Integer> electricityCharge;

    @c("local_time")
    private String localTime;

    @c("month_energy")
    private int monthEnergy;

    @c("month_runtime")
    private int monthRuntime;
    private List<Integer> past1y;
    private List<Integer> past24h;
    private List<Integer> past30d;

    @c("past7_runtime")
    private Integer past7Runtime;
    private List<? extends List<Integer>> past7d;

    @c("today_energy")
    private int todayEnergy;

    @c("today_runtime")
    private int todayRuntime;

    /* JADX INFO: compiled from: EnergyUsageResult.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult$PowerDataBeanV1;", "", "past24h", "", "", "past7d", "timeInMillis", "", "(Ljava/util/List;Ljava/util/List;J)V", "getPast24h", "()Ljava/util/List;", "getPast7d", "getTimeInMillis", "()J", "setTimeInMillis", "(J)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class PowerDataBeanV1 {
        public static final String PLUG_POWER_DATA_V1_KEY = "plug_power_data_v1";
        private final List<Integer> past24h;
        private final List<Integer> past7d;
        private long timeInMillis;

        public PowerDataBeanV1(List<Integer> past24h, List<Integer> past7d, long j11) {
            j.h(past24h, "past24h");
            j.h(past7d, "past7d");
            this.past24h = past24h;
            this.past7d = past7d;
            this.timeInMillis = j11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PowerDataBeanV1 copy$default(PowerDataBeanV1 powerDataBeanV1, List list, List list2, long j11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = powerDataBeanV1.past24h;
            }
            if ((i11 & 2) != 0) {
                list2 = powerDataBeanV1.past7d;
            }
            if ((i11 & 4) != 0) {
                j11 = powerDataBeanV1.timeInMillis;
            }
            return powerDataBeanV1.copy(list, list2, j11);
        }

        public final List<Integer> component1() {
            return this.past24h;
        }

        public final List<Integer> component2() {
            return this.past7d;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getTimeInMillis() {
            return this.timeInMillis;
        }

        public final PowerDataBeanV1 copy(List<Integer> past24h, List<Integer> past7d, long timeInMillis) {
            j.h(past24h, "past24h");
            j.h(past7d, "past7d");
            return new PowerDataBeanV1(past24h, past7d, timeInMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PowerDataBeanV1)) {
                return false;
            }
            PowerDataBeanV1 powerDataBeanV1 = (PowerDataBeanV1) other;
            return j.c(this.past24h, powerDataBeanV1.past24h) && j.c(this.past7d, powerDataBeanV1.past7d) && this.timeInMillis == powerDataBeanV1.timeInMillis;
        }

        public final List<Integer> getPast24h() {
            return this.past24h;
        }

        public final List<Integer> getPast7d() {
            return this.past7d;
        }

        public final long getTimeInMillis() {
            return this.timeInMillis;
        }

        public int hashCode() {
            return (((this.past24h.hashCode() * 31) + this.past7d.hashCode()) * 31) + Long.hashCode(this.timeInMillis);
        }

        public final void setTimeInMillis(long j11) {
            this.timeInMillis = j11;
        }

        public String toString() {
            return "PowerDataBeanV1(past24h=" + this.past24h + ", past7d=" + this.past7d + ", timeInMillis=" + this.timeInMillis + ')';
        }
    }

    public EnergyUsageResult(String str, int i11, Integer num, int i12, int i13, int i14, int i15, List<Integer> list, List<? extends List<Integer>> list2, List<Integer> list3, List<Integer> list4, List<Integer> electricityCharge) {
        j.h(electricityCharge, "electricityCharge");
        this.localTime = str;
        this.todayRuntime = i11;
        this.past7Runtime = num;
        this.monthRuntime = i12;
        this.todayEnergy = i13;
        this.monthEnergy = i14;
        this.currentPower = i15;
        this.past24h = list;
        this.past7d = list2;
        this.past30d = list3;
        this.past1y = list4;
        this.electricityCharge = electricityCharge;
    }

    @SuppressLint({"SimpleDateFormat"})
    private final long parseLocalTime() {
        Date date;
        try {
            date = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").parse(this.localTime);
            if (date == null) {
                date = new Date();
            }
        } catch (Exception e11) {
            a.e("Parse local time failed: " + e11);
            date = new Date();
        }
        return date.getTime();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocalTime() {
        return this.localTime;
    }

    public final List<Integer> component10() {
        return this.past30d;
    }

    public final List<Integer> component11() {
        return this.past1y;
    }

    public final List<Integer> component12() {
        return this.electricityCharge;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTodayRuntime() {
        return this.todayRuntime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPast7Runtime() {
        return this.past7Runtime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMonthRuntime() {
        return this.monthRuntime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTodayEnergy() {
        return this.todayEnergy;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMonthEnergy() {
        return this.monthEnergy;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCurrentPower() {
        return this.currentPower;
    }

    public final List<Integer> component8() {
        return this.past24h;
    }

    public final List<List<Integer>> component9() {
        return this.past7d;
    }

    public final EnergyUsageResult copy(String localTime, int todayRuntime, Integer past7Runtime, int monthRuntime, int todayEnergy, int monthEnergy, int currentPower, List<Integer> past24h, List<? extends List<Integer>> past7d, List<Integer> past30d, List<Integer> past1y, List<Integer> electricityCharge) {
        j.h(electricityCharge, "electricityCharge");
        return new EnergyUsageResult(localTime, todayRuntime, past7Runtime, monthRuntime, todayEnergy, monthEnergy, currentPower, past24h, past7d, past30d, past1y, electricityCharge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnergyUsageResult)) {
            return false;
        }
        EnergyUsageResult energyUsageResult = (EnergyUsageResult) other;
        return j.c(this.localTime, energyUsageResult.localTime) && this.todayRuntime == energyUsageResult.todayRuntime && j.c(this.past7Runtime, energyUsageResult.past7Runtime) && this.monthRuntime == energyUsageResult.monthRuntime && this.todayEnergy == energyUsageResult.todayEnergy && this.monthEnergy == energyUsageResult.monthEnergy && this.currentPower == energyUsageResult.currentPower && j.c(this.past24h, energyUsageResult.past24h) && j.c(this.past7d, energyUsageResult.past7d) && j.c(this.past30d, energyUsageResult.past30d) && j.c(this.past1y, energyUsageResult.past1y) && j.c(this.electricityCharge, energyUsageResult.electricityCharge);
    }

    public final int getCurrentPower() {
        return this.currentPower;
    }

    public final List<Integer> getElectricityCharge() {
        return this.electricityCharge;
    }

    public final String getLocalTime() {
        return this.localTime;
    }

    public final long getLocalTimeInMS() {
        return parseLocalTime();
    }

    public final int getMonthEnergy() {
        return this.monthEnergy;
    }

    public final int getMonthRuntime() {
        return this.monthRuntime;
    }

    public final List<Integer> getPast1y() {
        return this.past1y;
    }

    public final List<Integer> getPast24h() {
        return this.past24h;
    }

    public final List<Integer> getPast30d() {
        return this.past30d;
    }

    public final Integer getPast7Runtime() {
        return this.past7Runtime;
    }

    public final List<List<Integer>> getPast7d() {
        return this.past7d;
    }

    public final int getPast7dCount() {
        List listU;
        List<? extends List<Integer>> list = this.past7d;
        if (list == null || (listU = s.u(list)) == null) {
            return 0;
        }
        return listU.size();
    }

    public final int getTodayEnergy() {
        return this.todayEnergy;
    }

    public final int getTodayRuntime() {
        return this.todayRuntime;
    }

    public int hashCode() {
        String str = this.localTime;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.todayRuntime)) * 31;
        Integer num = this.past7Runtime;
        int iHashCode2 = (((((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.monthRuntime)) * 31) + Integer.hashCode(this.todayEnergy)) * 31) + Integer.hashCode(this.monthEnergy)) * 31) + Integer.hashCode(this.currentPower)) * 31;
        List<Integer> list = this.past24h;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<? extends List<Integer>> list2 = this.past7d;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.past30d;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Integer> list4 = this.past1y;
        return ((iHashCode5 + (list4 != null ? list4.hashCode() : 0)) * 31) + this.electricityCharge.hashCode();
    }

    public final void setCurrentPower(int i11) {
        this.currentPower = i11;
    }

    public final void setElectricityCharge(List<Integer> list) {
        j.h(list, "<set-?>");
        this.electricityCharge = list;
    }

    public final void setLocalTime(String str) {
        this.localTime = str;
    }

    public final void setMonthEnergy(int i11) {
        this.monthEnergy = i11;
    }

    public final void setMonthRuntime(int i11) {
        this.monthRuntime = i11;
    }

    public final void setPast1y(List<Integer> list) {
        this.past1y = list;
    }

    public final void setPast24h(List<Integer> list) {
        this.past24h = list;
    }

    public final void setPast30d(List<Integer> list) {
        this.past30d = list;
    }

    public final void setPast7Runtime(Integer num) {
        this.past7Runtime = num;
    }

    public final void setPast7d(List<? extends List<Integer>> list) {
        this.past7d = list;
    }

    public final void setTodayEnergy(int i11) {
        this.todayEnergy = i11;
    }

    public final void setTodayRuntime(int i11) {
        this.todayRuntime = i11;
    }

    public String toString() {
        return "EnergyUsageResult(localTime=" + this.localTime + ", todayRuntime=" + this.todayRuntime + ", past7Runtime=" + this.past7Runtime + ", monthRuntime=" + this.monthRuntime + ", todayEnergy=" + this.todayEnergy + ", monthEnergy=" + this.monthEnergy + ", currentPower=" + this.currentPower + ", past24h=" + this.past24h + ", past7d=" + this.past7d + ", past30d=" + this.past30d + ", past1y=" + this.past1y + ", electricityCharge=" + this.electricityCharge + ')';
    }

    public EnergyUsageResult(ThingEnergyUsage thingEnergyUsage) {
        this("", 0, 0, 0, 0, 0, 0, r.i(), r.i(), r.i(), r.i(), r.i());
        if (thingEnergyUsage != null) {
            this.localTime = thingEnergyUsage.getLocalTime();
            this.todayRuntime = thingEnergyUsage.getTodayRuntime();
            this.past7Runtime = Integer.valueOf(thingEnergyUsage.getPast7Runtime());
            this.monthRuntime = thingEnergyUsage.getMonthRuntime();
            this.todayEnergy = thingEnergyUsage.getTodayEnergy();
            this.monthEnergy = thingEnergyUsage.getMonthEnergy();
            this.past24h = thingEnergyUsage.getPast24h();
            this.past7d = thingEnergyUsage.getPast7d();
            this.past30d = thingEnergyUsage.getPast30d();
            this.past1y = thingEnergyUsage.getPast1y();
            this.currentPower = thingEnergyUsage.getCurrentPower();
        }
    }
}
