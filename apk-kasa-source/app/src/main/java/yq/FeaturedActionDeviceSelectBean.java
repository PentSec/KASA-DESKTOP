package yq;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: yq.d, reason: from toString */
/* JADX INFO: compiled from: FeaturedActionDeviceSelectBean.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\nB3\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\"\u0010#B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010$B\u0011\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010%B\u0011\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\"\u0010&J\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\n\u0010\u0016R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u000f\u0010\u001aR\"\u0010!\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006'"}, d2 = {"Lyq/d;", "", "", "e", "", "toString", "", "hashCode", "other", "equals", "a", "I", "d", "()I", "type", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Lyq/c;", "Lyq/c;", "()Lyq/c;", "deviceInfo", "Lyq/a;", "Lyq/a;", "()Lyq/a;", "devicePlaceholder", "Z", "f", "()Z", "g", "(Z)V", "isSelected", "<init>", "(ILjava/lang/String;Lyq/c;Lyq/a;)V", "(Ljava/lang/String;)V", "(Lyq/c;)V", "(Lyq/a;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class FeaturedActionDeviceSelectBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final FeaturedActionDeviceInfo deviceInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final DevicePlaceholder devicePlaceholder;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isSelected;

    public FeaturedActionDeviceSelectBean(int i11, String str, FeaturedActionDeviceInfo featuredActionDeviceInfo, DevicePlaceholder devicePlaceholder) {
        this.type = i11;
        this.title = str;
        this.deviceInfo = featuredActionDeviceInfo;
        this.devicePlaceholder = devicePlaceholder;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FeaturedActionDeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DevicePlaceholder getDevicePlaceholder() {
        return this.devicePlaceholder;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public final boolean e() {
        return this.type == 1;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeaturedActionDeviceSelectBean)) {
            return false;
        }
        FeaturedActionDeviceSelectBean featuredActionDeviceSelectBean = (FeaturedActionDeviceSelectBean) other;
        return this.type == featuredActionDeviceSelectBean.type && j.c(this.title, featuredActionDeviceSelectBean.title) && j.c(this.deviceInfo, featuredActionDeviceSelectBean.deviceInfo) && j.c(this.devicePlaceholder, featuredActionDeviceSelectBean.devicePlaceholder);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void g(boolean z11) {
        this.isSelected = z11;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.type) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        FeaturedActionDeviceInfo featuredActionDeviceInfo = this.deviceInfo;
        int iHashCode3 = (iHashCode2 + (featuredActionDeviceInfo == null ? 0 : featuredActionDeviceInfo.hashCode())) * 31;
        DevicePlaceholder devicePlaceholder = this.devicePlaceholder;
        return iHashCode3 + (devicePlaceholder != null ? devicePlaceholder.hashCode() : 0);
    }

    public String toString() {
        return "FeaturedActionDeviceSelectBean(type=" + this.type + ", title=" + this.title + ", deviceInfo=" + this.deviceInfo + ", devicePlaceholder=" + this.devicePlaceholder + ')';
    }

    public /* synthetic */ FeaturedActionDeviceSelectBean(int i11, String str, FeaturedActionDeviceInfo featuredActionDeviceInfo, DevicePlaceholder devicePlaceholder, int i12, f fVar) {
        this(i11, (i12 & 2) != 0 ? null : str, (i12 & 4) != 0 ? null : featuredActionDeviceInfo, (i12 & 8) != 0 ? null : devicePlaceholder);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeaturedActionDeviceSelectBean(String title) {
        this(0, title, null, null, 12, null);
        j.h(title, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeaturedActionDeviceSelectBean(FeaturedActionDeviceInfo deviceInfo) {
        this(1, null, deviceInfo, null, 8, null);
        j.h(deviceInfo, "deviceInfo");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeaturedActionDeviceSelectBean(DevicePlaceholder devicePlaceholder) {
        this(2, null, null, devicePlaceholder);
        j.h(devicePlaceholder, "devicePlaceholder");
    }
}
