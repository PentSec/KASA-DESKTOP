package com.tplink.iot.widget.camerapreview;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.tplink.iot.widget.camerapreview.n, reason: from toString */
/* JADX INFO: compiled from: DisplayViewState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b(\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001\tB¯\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b@\u0010AJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000J\u0006\u0010\b\u001a\u00020\u0007J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\fJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\fJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001aHÖ\u0001J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b#\u0010 R\u0019\u0010'\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010%\u001a\u0004\b&\u0010\fR\u0019\u0010)\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010%\u001a\u0004\b(\u0010\fR\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b*\u0010 R\u0019\u0010-\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010%\u001a\u0004\b,\u0010\fR\u0019\u0010/\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b.\u0010\fR\u0019\u00101\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b0\u0010\fR\u0019\u00103\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b2\u0010\fR\u0019\u00107\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b5\u00106R\u0019\u00109\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b8\u0010\fR\u0019\u0010;\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b:\u0010\fR\u0019\u0010=\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b<\u0010\fR\u0019\u0010?\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b>\u0010 ¨\u0006B"}, d2 = {"Lcom/tplink/iot/widget/camerapreview/n;", "", "", "tag", "B", "preState", "z", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "a", "g", "h", "()Ljava/lang/Boolean;", "i", "j", "k", "l", "m", "n", "", "b", "c", "d", "e", "f", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "p", Device.DEVICE_NAME, "Ljava/lang/Boolean;", "s", "initialing", "v", IoTSubDevice.STATUS_ONLINE, "o", "deviceInfo", "w", "playing", "getPause", "pause", "t", "loading", "q", "error", "Ljava/lang/Throwable;", "getErrorReason", "()Ljava/lang/Throwable;", "errorReason", "r", "funcBtnVisible", "y", "updating", "u", "needForceUpdate", "x", "speed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Throwable;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DisplayViewState {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String tag;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String deviceName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean initialing;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean online;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String deviceInfo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean playing;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean pause;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean loading;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean error;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final Throwable errorReason;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean funcBtnVisible;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean updating;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean needForceUpdate;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final String speed;

    /* JADX INFO: renamed from: com.tplink.iot.widget.camerapreview.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DisplayViewState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010\u0003\u001a\u00020\u0002J'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u0006\u0010\f\u001a\u00020\u0002J\u0006\u0010\r\u001a\u00020\u0002J\u0006\u0010\u000e\u001a\u00020\u0002J\u0006\u0010\u000f\u001a\u00020\u0002J\u000e\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0002J\u0006\u0010\u0014\u001a\u00020\u0002J\u0006\u0010\u0015\u001a\u00020\u0002J\u0006\u0010\u0016\u001a\u00020\u0002J\u0006\u0010\u0017\u001a\u00020\u0002J\u0010\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/widget/camerapreview/n$a;", "", "Lcom/tplink/iot/widget/camerapreview/n;", "e", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "info", "", "initialing", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tplink/iot/widget/camerapreview/n;", "j", "i", "h", "f", "a", "", "errorReason", "b", "g", "n", "c", "d", "l", "speed", "m", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final DisplayViewState a() {
            Boolean bool = Boolean.FALSE;
            return new DisplayViewState(null, null, null, null, null, bool, bool, bool, bool, null, Boolean.TRUE, null, null, null, 14367, null);
        }

        public final DisplayViewState b(Throwable errorReason) {
            kotlin.jvm.internal.j.h(errorReason, "errorReason");
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            return new DisplayViewState(null, null, null, null, null, bool, bool, bool, bool2, errorReason, bool2, null, null, null, 14367, null);
        }

        public final DisplayViewState c() {
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            return new DisplayViewState(null, null, null, null, null, null, null, bool, null, null, bool2, bool, bool2, null, 9087, null);
        }

        public final DisplayViewState d() {
            return new DisplayViewState(null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, null, null, 15359, null);
        }

        public final DisplayViewState e() {
            return new DisplayViewState(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }

        public final DisplayViewState f() {
            Boolean bool = Boolean.FALSE;
            return new DisplayViewState(null, null, null, null, null, bool, bool, Boolean.TRUE, bool, null, bool, null, null, null, 14367, null);
        }

        public final DisplayViewState g() {
            Boolean bool = Boolean.FALSE;
            return new DisplayViewState(null, null, null, null, null, null, null, bool, null, null, Boolean.TRUE, bool, bool, null, 9087, null);
        }

        public final DisplayViewState h() {
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            return new DisplayViewState(null, null, null, null, null, bool, bool2, bool, bool, null, bool2, null, null, null, 14367, null);
        }

        public final DisplayViewState i() {
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = Boolean.FALSE;
            return new DisplayViewState(null, null, null, null, null, bool, bool2, bool2, bool2, null, null, null, null, null, 14367, null);
        }

        public final DisplayViewState j(String name, String info, Boolean initialing) {
            kotlin.jvm.internal.j.h(name, "name");
            kotlin.jvm.internal.j.h(info, "info");
            Boolean bool = Boolean.FALSE;
            return new DisplayViewState(null, name, initialing, bool, info, bool, bool, bool, bool, null, bool, bool, bool, null, 8705, null);
        }

        public final DisplayViewState k(String name, String info, Boolean initialing) {
            kotlin.jvm.internal.j.h(name, "name");
            kotlin.jvm.internal.j.h(info, "info");
            return new DisplayViewState(null, name, initialing, Boolean.TRUE, info, null, null, null, null, null, null, null, null, null, 16353, null);
        }

        public final DisplayViewState l() {
            return new DisplayViewState(null, null, null, null, null, null, null, null, null, null, Boolean.TRUE, null, null, null, 15359, null);
        }

        public final DisplayViewState m(String speed) {
            return new DisplayViewState(null, null, null, null, null, null, null, null, null, null, null, null, null, speed, 8191, null);
        }

        public final DisplayViewState n() {
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = Boolean.FALSE;
            return new DisplayViewState(null, null, null, bool, null, null, null, bool, null, null, bool2, bool, bool2, null, 9079, null);
        }

        private Companion() {
        }
    }

    public DisplayViewState() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public final boolean A() {
        if (kotlin.jvm.internal.j.c(this.error, Boolean.TRUE)) {
            Throwable th2 = this.errorReason;
            if ((th2 instanceof MediaException) && ((MediaException) th2).getErrorCode() == -52405) {
                return true;
            }
        }
        return false;
    }

    public final DisplayViewState B(String tag) {
        kotlin.jvm.internal.j.h(tag, "tag");
        this.tag = tag;
        return this;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Throwable getErrorReason() {
        return this.errorReason;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getFuncBtnVisible() {
        return this.funcBtnVisible;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getUpdating() {
        return this.updating;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getNeedForceUpdate() {
        return this.needForceUpdate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayViewState)) {
            return false;
        }
        DisplayViewState displayViewState = (DisplayViewState) other;
        return kotlin.jvm.internal.j.c(this.tag, displayViewState.tag) && kotlin.jvm.internal.j.c(this.deviceName, displayViewState.deviceName) && kotlin.jvm.internal.j.c(this.initialing, displayViewState.initialing) && kotlin.jvm.internal.j.c(this.online, displayViewState.online) && kotlin.jvm.internal.j.c(this.deviceInfo, displayViewState.deviceInfo) && kotlin.jvm.internal.j.c(this.playing, displayViewState.playing) && kotlin.jvm.internal.j.c(this.pause, displayViewState.pause) && kotlin.jvm.internal.j.c(this.loading, displayViewState.loading) && kotlin.jvm.internal.j.c(this.error, displayViewState.error) && kotlin.jvm.internal.j.c(this.errorReason, displayViewState.errorReason) && kotlin.jvm.internal.j.c(this.funcBtnVisible, displayViewState.funcBtnVisible) && kotlin.jvm.internal.j.c(this.updating, displayViewState.updating) && kotlin.jvm.internal.j.c(this.needForceUpdate, displayViewState.needForceUpdate) && kotlin.jvm.internal.j.c(this.speed, displayViewState.speed);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getInitialing() {
        return this.initialing;
    }

    public int hashCode() {
        String str = this.tag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deviceName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.initialing;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.online;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.deviceInfo;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool3 = this.playing;
        int iHashCode6 = (iHashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.pause;
        int iHashCode7 = (iHashCode6 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.loading;
        int iHashCode8 = (iHashCode7 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.error;
        int iHashCode9 = (iHashCode8 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Throwable th2 = this.errorReason;
        int iHashCode10 = (iHashCode9 + (th2 == null ? 0 : th2.hashCode())) * 31;
        Boolean bool7 = this.funcBtnVisible;
        int iHashCode11 = (iHashCode10 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.updating;
        int iHashCode12 = (iHashCode11 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.needForceUpdate;
        int iHashCode13 = (iHashCode12 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        String str4 = this.speed;
        return iHashCode13 + (str4 != null ? str4.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Boolean getOnline() {
        return this.online;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getDeviceInfo() {
        return this.deviceInfo;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getPlaying() {
        return this.playing;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Boolean getPause() {
        return this.pause;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getLoading() {
        return this.loading;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Boolean getError() {
        return this.error;
    }

    public final String o() {
        return this.deviceInfo;
    }

    public final String p() {
        return this.deviceName;
    }

    public final Boolean q() {
        return this.error;
    }

    public final Boolean r() {
        return this.funcBtnVisible;
    }

    public final Boolean s() {
        return this.initialing;
    }

    public final Boolean t() {
        return this.loading;
    }

    public String toString() {
        return "DisplayViewState(tag=" + this.tag + ", deviceName=" + this.deviceName + ", initialing=" + this.initialing + ", online=" + this.online + ", deviceInfo=" + this.deviceInfo + ", playing=" + this.playing + ", pause=" + this.pause + ", loading=" + this.loading + ", error=" + this.error + ", errorReason=" + this.errorReason + ", funcBtnVisible=" + this.funcBtnVisible + ", updating=" + this.updating + ", needForceUpdate=" + this.needForceUpdate + ", speed=" + this.speed + ')';
    }

    public final Boolean u() {
        return this.needForceUpdate;
    }

    public final Boolean v() {
        return this.online;
    }

    public final Boolean w() {
        return this.playing;
    }

    public final String x() {
        return this.speed;
    }

    public final Boolean y() {
        return this.updating;
    }

    public final DisplayViewState z(DisplayViewState preState) {
        kotlin.jvm.internal.j.h(preState, "preState");
        return new DisplayViewState(getTag() == null ? preState.getTag() : getTag(), getDeviceName() == null ? preState.getDeviceName() : getDeviceName(), getInitialing() == null ? preState.getInitialing() : getInitialing(), getOnline() == null ? preState.getOnline() : getOnline(), getDeviceInfo() == null ? preState.getDeviceInfo() : getDeviceInfo(), getPlaying() == null ? preState.getPlaying() : getPlaying(), getPause() == null ? preState.getPause() : getPause(), getLoading() == null ? preState.getLoading() : getLoading(), getError() == null ? preState.getError() : getError(), getErrorReason() == null ? preState.getErrorReason() : getErrorReason(), getFuncBtnVisible() == null ? preState.getFuncBtnVisible() : getFuncBtnVisible(), getUpdating() == null ? preState.getUpdating() : getUpdating(), getNeedForceUpdate() == null ? preState.getNeedForceUpdate() : getNeedForceUpdate(), getSpeed() == null ? preState.getSpeed() : getSpeed());
    }

    public DisplayViewState(String str, String str2, Boolean bool, Boolean bool2, String str3, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Throwable th2, Boolean bool7, Boolean bool8, Boolean bool9, String str4) {
        this.tag = str;
        this.deviceName = str2;
        this.initialing = bool;
        this.online = bool2;
        this.deviceInfo = str3;
        this.playing = bool3;
        this.pause = bool4;
        this.loading = bool5;
        this.error = bool6;
        this.errorReason = th2;
        this.funcBtnVisible = bool7;
        this.updating = bool8;
        this.needForceUpdate = bool9;
        this.speed = str4;
    }

    public /* synthetic */ DisplayViewState(String str, String str2, Boolean bool, Boolean bool2, String str3, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Throwable th2, Boolean bool7, Boolean bool8, Boolean bool9, String str4, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : bool, (i11 & 8) != 0 ? null : bool2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : bool3, (i11 & 64) != 0 ? null : bool4, (i11 & 128) != 0 ? null : bool5, (i11 & 256) != 0 ? null : bool6, (i11 & 512) != 0 ? null : th2, (i11 & 1024) != 0 ? null : bool7, (i11 & 2048) != 0 ? null : bool8, (i11 & 4096) != 0 ? null : bool9, (i11 & 8192) == 0 ? str4 : null);
    }
}
