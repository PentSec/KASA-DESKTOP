package com.tplink.iot.robot.detail.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotErrorStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotErrorInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0010B\u001f\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001c\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006 "}, d2 = {"Lcom/tplink/iot/robot/detail/model/RobotErrorInfo;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lpf0/j;", "writeToParcel", "a", "I", "()I", "errorCode", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "errorInfoText", "", "J", "()J", "errorId", "<init>", "(ILjava/lang/String;J)V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class RobotErrorInfo implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int errorCode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String errorInfoText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final long errorId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<RobotErrorInfo> CREATOR = new b();

    /* JADX INFO: renamed from: com.tplink.iot.robot.detail.model.RobotErrorInfo$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotErrorInfo.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/detail/model/RobotErrorInfo$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotErrorStatus;", "error", "Lcom/tplink/iot/robot/detail/model/RobotErrorInfo;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotErrorInfo a(Context context, RobotErrorStatus error) {
            j.h(context, "context");
            j.h(error, "error");
            String strI = RobotUtils.f48893a.i(context, error.getErrorCode());
            if (strI != null) {
                return new RobotErrorInfo(error.getErrorCode(), strI, error.getErrorId());
            }
            return null;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotErrorInfo.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b implements Parcelable.Creator<RobotErrorInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RobotErrorInfo createFromParcel(Parcel parcel) {
            j.h(parcel, "parcel");
            return new RobotErrorInfo(parcel.readInt(), parcel.readString(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final RobotErrorInfo[] newArray(int i11) {
            return new RobotErrorInfo[i11];
        }
    }

    public RobotErrorInfo(int i11, String errorInfoText, long j11) {
        j.h(errorInfoText, "errorInfoText");
        this.errorCode = i11;
        this.errorInfoText = errorInfoText;
        this.errorId = j11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getErrorId() {
        return this.errorId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getErrorInfoText() {
        return this.errorInfoText;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotErrorInfo)) {
            return false;
        }
        RobotErrorInfo robotErrorInfo = (RobotErrorInfo) other;
        return this.errorCode == robotErrorInfo.errorCode && j.c(this.errorInfoText, robotErrorInfo.errorInfoText) && this.errorId == robotErrorInfo.errorId;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.errorCode) * 31) + this.errorInfoText.hashCode()) * 31) + Long.hashCode(this.errorId);
    }

    public String toString() {
        return "RobotErrorInfo(errorCode=" + this.errorCode + ", errorInfoText=" + this.errorInfoText + ", errorId=" + this.errorId + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i11) {
        j.h(out, "out");
        out.writeInt(this.errorCode);
        out.writeString(this.errorInfoText);
        out.writeLong(this.errorId);
    }
}
