package yq;

import androidx.annotation.DrawableRes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: yq.a, reason: from toString */
/* JADX INFO: compiled from: FeaturedActionDeviceSelectBean.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001b"}, d2 = {"Lyq/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "()I", "iconRes", "b", "Ljava/lang/String;", "()Ljava/lang/String;", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lcom/tplink/libtpnetwork/enumerate/EnumIoTCategory;", "c", "Lcom/tplink/libtpnetwork/enumerate/EnumIoTCategory;", "getCategory", "()Lcom/tplink/libtpnetwork/enumerate/EnumIoTCategory;", "category", "d", "url", "<init>", "(ILjava/lang/String;Lcom/tplink/libtpnetwork/enumerate/EnumIoTCategory;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DevicePlaceholder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int iconRes;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumIoTCategory category;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String url;

    public DevicePlaceholder(@DrawableRes int i11, String name, EnumIoTCategory category, String url) {
        j.h(name, "name");
        j.h(category, "category");
        j.h(url, "url");
        this.iconRes = i11;
        this.name = name;
        this.category = category;
        this.url = url;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DevicePlaceholder)) {
            return false;
        }
        DevicePlaceholder devicePlaceholder = (DevicePlaceholder) other;
        return this.iconRes == devicePlaceholder.iconRes && j.c(this.name, devicePlaceholder.name) && this.category == devicePlaceholder.category && j.c(this.url, devicePlaceholder.url);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.iconRes) * 31) + this.name.hashCode()) * 31) + this.category.hashCode()) * 31) + this.url.hashCode();
    }

    public String toString() {
        return "DevicePlaceholder(iconRes=" + this.iconRes + ", name=" + this.name + ", category=" + this.category + ", url=" + this.url + ')';
    }

    public /* synthetic */ DevicePlaceholder(int i11, String str, EnumIoTCategory enumIoTCategory, String str2, int i12, f fVar) {
        this(i11, str, enumIoTCategory, (i12 & 8) != 0 ? "https://www.kasasmart.com/us/" : str2);
    }
}
