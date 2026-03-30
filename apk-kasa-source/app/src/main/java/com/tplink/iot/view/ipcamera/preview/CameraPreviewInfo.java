package com.tplink.iot.view.ipcamera.preview;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplinkra.db.android.model.LocalDBScene;
import kotlin.Metadata;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\b\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001\u0015BA\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b+\u0010,B\u0011\b\u0016\u0012\u0006\u0010-\u001a\u00020\u0007¢\u0006\u0004\b+\u0010.J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016JQ\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0014\u001a\u00020\fHÆ\u0001J\t\u0010\u0016\u001a\u00020\fHÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÖ\u0003R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b%\u0010\u001c\"\u0004\b'\u0010(R\u0017\u0010\u0014\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u0010\u001a\u001a\u0004\b*\u0010\u001c¨\u0006/"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "Lgp/c;", "Landroid/os/Parcelable;", "", "a", "", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "Lpf0/j;", "writeToParcel", "", "deviceIdMD5", AppMeasurementSdk.ConditionalUserProperty.NAME, "info", "", IoTSubDevice.STATUS_ONLINE, "initialing", LocalDBScene.IMAGEURL, FirebaseAnalytics.Param.LOCATION, "b", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "j", "c", "f", "Z", "l", "()Z", "o", "(Z)V", "e", "h", "m", "(Ljava/lang/String;)V", "g", "i", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "source", "(Landroid/os/Parcel;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CameraPreviewInfo implements gp.c, Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String deviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String info;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean online;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean initialing;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private String imageUrl;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String location;
    public static final Parcelable.Creator<CameraPreviewInfo> CREATOR = new a();

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/tplink/iot/view/ipcamera/preview/CameraPreviewInfo$a", "Landroid/os/Parcelable$Creator;", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "Landroid/os/Parcel;", "source", "a", "", "size", "", "b", "(I)[Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Parcelable.Creator<CameraPreviewInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CameraPreviewInfo createFromParcel(Parcel source) {
            kotlin.jvm.internal.j.h(source, "source");
            return new CameraPreviewInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CameraPreviewInfo[] newArray(int size) {
            return new CameraPreviewInfo[size];
        }
    }

    public CameraPreviewInfo(String deviceIdMD5, String name, String info, boolean z11, boolean z12, String str, String location) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        kotlin.jvm.internal.j.h(name, "name");
        kotlin.jvm.internal.j.h(info, "info");
        kotlin.jvm.internal.j.h(location, "location");
        this.deviceIdMD5 = deviceIdMD5;
        this.name = name;
        this.info = info;
        this.online = z11;
        this.initialing = z12;
        this.imageUrl = str;
        this.location = location;
    }

    public static /* synthetic */ CameraPreviewInfo c(CameraPreviewInfo cameraPreviewInfo, String str, String str2, String str3, boolean z11, boolean z12, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = cameraPreviewInfo.deviceIdMD5;
        }
        if ((i11 & 2) != 0) {
            str2 = cameraPreviewInfo.name;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = cameraPreviewInfo.info;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            z11 = cameraPreviewInfo.online;
        }
        boolean z13 = z11;
        if ((i11 & 16) != 0) {
            z12 = cameraPreviewInfo.initialing;
        }
        boolean z14 = z12;
        if ((i11 & 32) != 0) {
            str4 = cameraPreviewInfo.imageUrl;
        }
        String str8 = str4;
        if ((i11 & 64) != 0) {
            str5 = cameraPreviewInfo.location;
        }
        return cameraPreviewInfo.b(str, str6, str7, z13, z14, str8, str5);
    }

    @Override // gp.c
    public Object a() {
        return c(this, null, null, null, false, false, null, null, BR.liveTagVisible, null);
    }

    public final CameraPreviewInfo b(String deviceIdMD5, String name, String info, boolean online, boolean initialing, String imageUrl, String location) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        kotlin.jvm.internal.j.h(name, "name");
        kotlin.jvm.internal.j.h(info, "info");
        kotlin.jvm.internal.j.h(location, "location");
        return new CameraPreviewInfo(deviceIdMD5, name, info, online, initialing, imageUrl, location);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraPreviewInfo)) {
            return false;
        }
        CameraPreviewInfo cameraPreviewInfo = (CameraPreviewInfo) other;
        return kotlin.jvm.internal.j.c(this.deviceIdMD5, cameraPreviewInfo.deviceIdMD5) && kotlin.jvm.internal.j.c(this.name, cameraPreviewInfo.name) && kotlin.jvm.internal.j.c(this.info, cameraPreviewInfo.info) && this.online == cameraPreviewInfo.online && this.initialing == cameraPreviewInfo.initialing && kotlin.jvm.internal.j.c(this.imageUrl, cameraPreviewInfo.imageUrl) && kotlin.jvm.internal.j.c(this.location, cameraPreviewInfo.location);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getInitialing() {
        return this.initialing;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((this.deviceIdMD5.hashCode() * 31) + this.name.hashCode()) * 31) + this.info.hashCode()) * 31;
        boolean z11 = this.online;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int i11 = (iHashCode + r12) * 31;
        boolean z12 = this.initialing;
        int i12 = (i11 + (z12 ? 1 : z12)) * 31;
        String str = this.imageUrl;
        return ((i12 + (str == null ? 0 : str.hashCode())) * 31) + this.location.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getOnline() {
        return this.online;
    }

    public final void m(String str) {
        this.imageUrl = str;
    }

    public final void o(boolean z11) {
        this.online = z11;
    }

    public String toString() {
        return "CameraPreviewInfo(deviceIdMD5=" + this.deviceIdMD5 + ", name=" + this.name + ", info=" + this.info + ", online=" + this.online + ", initialing=" + this.initialing + ", imageUrl=" + this.imageUrl + ", location=" + this.location + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i11) {
        kotlin.jvm.internal.j.h(dest, "dest");
        dest.writeString(this.deviceIdMD5);
        dest.writeString(this.name);
        dest.writeString(this.info);
        dest.writeInt(this.online ? 1 : 0);
        dest.writeInt(this.initialing ? 1 : 0);
        dest.writeString(this.imageUrl);
        dest.writeString(this.location);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CameraPreviewInfo(Parcel source) {
        kotlin.jvm.internal.j.h(source, "source");
        String string = source.readString();
        String str = string == null ? "" : string;
        String string2 = source.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = source.readString();
        String str3 = string3 == null ? "" : string3;
        boolean z11 = 1 == source.readInt();
        boolean z12 = 1 == source.readInt();
        String string4 = source.readString();
        String string5 = source.readString();
        this(str, str2, str3, z11, z12, string4, string5 == null ? "" : string5);
    }
}
