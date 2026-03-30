package com.tplink.libtpnetwork.robotnetwork.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b-\b\u0087\b\u0018\u0000 Y2\u00020\u0001:\u0001YB\u0089\u0001\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bW\u0010XJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\n\u001a\u00020\bHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\bHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0098\u0001\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001b\u001a\u00020\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\t\u0010$\u001a\u00020\u0004HÖ\u0001J\t\u0010%\u001a\u00020\bHÖ\u0001J\u0013\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010)\u001a\u00020\bHÖ\u0001J\u0019\u0010.\u001a\u00020-2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\bHÖ\u0001R$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\u0017\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\u0018\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010\u0019\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u00109\u001a\u0004\b>\u0010;\"\u0004\b?\u0010=R$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010/\u001a\u0004\b@\u00101\"\u0004\bA\u00103R\"\u0010\u001b\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u00109\u001a\u0004\bB\u0010;\"\u0004\bC\u0010=R$\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010I\u001a\u0004\bJ\u0010\u0010\"\u0004\bK\u0010LR$\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010I\u001a\u0004\bM\u0010\u0010\"\u0004\bN\u0010LR$\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010I\u001a\u0004\bO\u0010\u0010\"\u0004\bP\u0010LR$\u0010 \u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010Q\u001a\u0004\bR\u0010\u0014\"\u0004\bS\u0010TR$\u0010!\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010I\u001a\u0004\bU\u0010\u0010\"\u0004\bV\u0010L¨\u0006Z"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "Landroid/os/Parcelable;", "Lcom/tplink/iot/cloud/bean/robot/ScheduleRule;", "toCloudModel", "", "component1", "", "component2", "", "component3", "component4", "component5", "component6", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "component7", "component8", "()Ljava/lang/Integer;", "component9", "component10", "component11", "()Ljava/lang/Boolean;", "component12", "id", PreviewAudio.AUDIO_ENABLE, "sMin", "weekDay", RtspHeaders.Values.MODE, "alarmMin", "cleanAttr", "year", "month", "day", AbstractAuthentication.cancel, "invalid", "copy", "(Ljava/lang/String;ZIILjava/lang/String;ILcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lpf0/j;", "writeToParcel", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "Z", AbstractCamera.getEnable, "()Z", AbstractCamera.setEnable, "(Z)V", "I", "getSMin", "()I", "setSMin", "(I)V", "getWeekDay", "setWeekDay", AbstractSmartPlug.getMode, AbstractSmartPlug.setMode, "getAlarmMin", "setAlarmMin", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "getCleanAttr", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "setCleanAttr", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;)V", "Ljava/lang/Integer;", "getYear", "setYear", "(Ljava/lang/Integer;)V", "getMonth", "setMonth", "getDay", "setDay", "Ljava/lang/Boolean;", "getCancel", "setCancel", "(Ljava/lang/Boolean;)V", "getInvalid", "setInvalid", "<init>", "(Ljava/lang/String;ZIILjava/lang/String;ILcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ScheduleRule implements Parcelable {

    @c("alarm_min")
    private int alarmMin;
    private Boolean cancel;

    @c("clean_attr")
    private CleanAttr cleanAttr;
    private Integer day;
    private boolean enable;
    private String id;
    private Integer invalid;
    private String mode;
    private Integer month;

    @c("s_min")
    private int sMin;

    @c("week_day")
    private int weekDay;
    private Integer year;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ScheduleRule> CREATOR = new Creator();

    /* JADX INFO: compiled from: DataModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule$Companion;", "", "()V", "createFromCloudModel", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "cloudScheduleRule", "Lcom/tplink/iot/cloud/bean/robot/ScheduleRule;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final ScheduleRule createFromCloudModel(com.tplink.iot.cloud.bean.robot.ScheduleRule cloudScheduleRule) {
            j.h(cloudScheduleRule, "cloudScheduleRule");
            String id2 = cloudScheduleRule.getId();
            boolean enable = cloudScheduleRule.getEnable();
            int sMin = cloudScheduleRule.getSMin();
            int weekDay = cloudScheduleRule.getWeekDay();
            String mode = cloudScheduleRule.getMode();
            int alarmMin = cloudScheduleRule.getAlarmMin();
            com.tplink.iot.cloud.bean.robot.CleanAttr cleanAttr = cloudScheduleRule.getCleanAttr();
            return new ScheduleRule(id2, enable, sMin, weekDay, mode, alarmMin, cleanAttr != null ? CleanAttr.INSTANCE.createFromCloudModel(cleanAttr) : null, cloudScheduleRule.getYear(), cloudScheduleRule.getMonth(), cloudScheduleRule.getDay(), cloudScheduleRule.getCancel(), cloudScheduleRule.getInvalid());
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DataModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ScheduleRule> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScheduleRule createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            j.h(parcel, "parcel");
            String string = parcel.readString();
            boolean z11 = parcel.readInt() != 0;
            int i11 = parcel.readInt();
            int i12 = parcel.readInt();
            String string2 = parcel.readString();
            int i13 = parcel.readInt();
            CleanAttr cleanAttrCreateFromParcel = parcel.readInt() == 0 ? null : CleanAttr.CREATOR.createFromParcel(parcel);
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new ScheduleRule(string, z11, i11, i12, string2, i13, cleanAttrCreateFromParcel, numValueOf, numValueOf2, numValueOf3, boolValueOf, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScheduleRule[] newArray(int i11) {
            return new ScheduleRule[i11];
        }
    }

    public ScheduleRule(String str, boolean z11, int i11, int i12, String str2, int i13, CleanAttr cleanAttr, Integer num, Integer num2, Integer num3, Boolean bool, Integer num4) {
        this.id = str;
        this.enable = z11;
        this.sMin = i11;
        this.weekDay = i12;
        this.mode = str2;
        this.alarmMin = i13;
        this.cleanAttr = cleanAttr;
        this.year = num;
        this.month = num2;
        this.day = num3;
        this.cancel = bool;
        this.invalid = num4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getCancel() {
        return this.cancel;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getInvalid() {
        return this.invalid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSMin() {
        return this.sMin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWeekDay() {
        return this.weekDay;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAlarmMin() {
        return this.alarmMin;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CleanAttr getCleanAttr() {
        return this.cleanAttr;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getYear() {
        return this.year;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getMonth() {
        return this.month;
    }

    public final ScheduleRule copy(String id2, boolean enable, int sMin, int weekDay, String mode, int alarmMin, CleanAttr cleanAttr, Integer year, Integer month, Integer day, Boolean cancel, Integer invalid) {
        return new ScheduleRule(id2, enable, sMin, weekDay, mode, alarmMin, cleanAttr, year, month, day, cancel, invalid);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduleRule)) {
            return false;
        }
        ScheduleRule scheduleRule = (ScheduleRule) other;
        return j.c(this.id, scheduleRule.id) && this.enable == scheduleRule.enable && this.sMin == scheduleRule.sMin && this.weekDay == scheduleRule.weekDay && j.c(this.mode, scheduleRule.mode) && this.alarmMin == scheduleRule.alarmMin && j.c(this.cleanAttr, scheduleRule.cleanAttr) && j.c(this.year, scheduleRule.year) && j.c(this.month, scheduleRule.month) && j.c(this.day, scheduleRule.day) && j.c(this.cancel, scheduleRule.cancel) && j.c(this.invalid, scheduleRule.invalid);
    }

    public final int getAlarmMin() {
        return this.alarmMin;
    }

    public final Boolean getCancel() {
        return this.cancel;
    }

    public final CleanAttr getCleanAttr() {
        return this.cleanAttr;
    }

    public final Integer getDay() {
        return this.day;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getInvalid() {
        return this.invalid;
    }

    public final String getMode() {
        return this.mode;
    }

    public final Integer getMonth() {
        return this.month;
    }

    public final int getSMin() {
        return this.sMin;
    }

    public final int getWeekDay() {
        return this.weekDay;
    }

    public final Integer getYear() {
        return this.year;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z11 = this.enable;
        ?? r22 = z11;
        if (z11) {
            r22 = 1;
        }
        int iHashCode2 = (((((iHashCode + r22) * 31) + Integer.hashCode(this.sMin)) * 31) + Integer.hashCode(this.weekDay)) * 31;
        String str2 = this.mode;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.alarmMin)) * 31;
        CleanAttr cleanAttr = this.cleanAttr;
        int iHashCode4 = (iHashCode3 + (cleanAttr == null ? 0 : cleanAttr.hashCode())) * 31;
        Integer num = this.year;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.month;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.day;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.cancel;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num4 = this.invalid;
        return iHashCode8 + (num4 != null ? num4.hashCode() : 0);
    }

    public final void setAlarmMin(int i11) {
        this.alarmMin = i11;
    }

    public final void setCancel(Boolean bool) {
        this.cancel = bool;
    }

    public final void setCleanAttr(CleanAttr cleanAttr) {
        this.cleanAttr = cleanAttr;
    }

    public final void setDay(Integer num) {
        this.day = num;
    }

    public final void setEnable(boolean z11) {
        this.enable = z11;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setInvalid(Integer num) {
        this.invalid = num;
    }

    public final void setMode(String str) {
        this.mode = str;
    }

    public final void setMonth(Integer num) {
        this.month = num;
    }

    public final void setSMin(int i11) {
        this.sMin = i11;
    }

    public final void setWeekDay(int i11) {
        this.weekDay = i11;
    }

    public final void setYear(Integer num) {
        this.year = num;
    }

    public final com.tplink.iot.cloud.bean.robot.ScheduleRule toCloudModel() {
        String str = this.id;
        boolean z11 = this.enable;
        int i11 = this.sMin;
        int i12 = this.weekDay;
        String str2 = this.mode;
        int i13 = this.alarmMin;
        CleanAttr cleanAttr = this.cleanAttr;
        return new com.tplink.iot.cloud.bean.robot.ScheduleRule(str, z11, i11, i12, str2, i13, cleanAttr != null ? cleanAttr.toCloudModel() : null, this.year, this.month, this.day, this.cancel, this.invalid);
    }

    public String toString() {
        return "ScheduleRule(id=" + this.id + ", enable=" + this.enable + ", sMin=" + this.sMin + ", weekDay=" + this.weekDay + ", mode=" + this.mode + ", alarmMin=" + this.alarmMin + ", cleanAttr=" + this.cleanAttr + ", year=" + this.year + ", month=" + this.month + ", day=" + this.day + ", cancel=" + this.cancel + ", invalid=" + this.invalid + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i11) {
        j.h(out, "out");
        out.writeString(this.id);
        out.writeInt(this.enable ? 1 : 0);
        out.writeInt(this.sMin);
        out.writeInt(this.weekDay);
        out.writeString(this.mode);
        out.writeInt(this.alarmMin);
        CleanAttr cleanAttr = this.cleanAttr;
        if (cleanAttr == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            cleanAttr.writeToParcel(out, i11);
        }
        Integer num = this.year;
        if (num == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num.intValue());
        }
        Integer num2 = this.month;
        if (num2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num2.intValue());
        }
        Integer num3 = this.day;
        if (num3 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num3.intValue());
        }
        Boolean bool = this.cancel;
        if (bool == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num4 = this.invalid;
        if (num4 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num4.intValue());
        }
    }

    public /* synthetic */ ScheduleRule(String str, boolean z11, int i11, int i12, String str2, int i13, CleanAttr cleanAttr, Integer num, Integer num2, Integer num3, Boolean bool, Integer num4, int i14, f fVar) {
        this(str, z11, (i14 & 4) != 0 ? 0 : i11, (i14 & 8) != 0 ? 0 : i12, (i14 & 16) != 0 ? "once" : str2, (i14 & 32) != 0 ? 0 : i13, cleanAttr, (i14 & 128) != 0 ? null : num, (i14 & 256) != 0 ? null : num2, (i14 & 512) != 0 ? null : num3, (i14 & 1024) != 0 ? null : bool, (i14 & 2048) != 0 ? null : num4);
    }
}
