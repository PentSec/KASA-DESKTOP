package ux;

import android.annotation.SuppressLint;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: ux.b, reason: from toString */
/* JADX INFO: compiled from: WiFiSwitchInstallGuideModels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0001\u0010\r\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0013\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001d"}, d2 = {"Lux/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "f", "()I", "titleId", "b", "descriptionId", "c", "imageId", "d", "primaryButtonTextId", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "secondaryButtonTextId", "Ljava/lang/String;", "()Ljava/lang/String;", "svgPath", "<init>", "(IIIILjava/lang/Integer;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class WiFiSwitchInstallGuideViewData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int titleId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int descriptionId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int imageId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int primaryButtonTextId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer secondaryButtonTextId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String svgPath;

    public WiFiSwitchInstallGuideViewData(@StringRes int i11, @StringRes int i12, @DrawableRes int i13, @StringRes int i14, @StringRes Integer num, @SuppressLint({"SupportAnnotationUsage"}) String svgPath) {
        j.h(svgPath, "svgPath");
        this.titleId = i11;
        this.descriptionId = i12;
        this.imageId = i13;
        this.primaryButtonTextId = i14;
        this.secondaryButtonTextId = num;
        this.svgPath = svgPath;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDescriptionId() {
        return this.descriptionId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getPrimaryButtonTextId() {
        return this.primaryButtonTextId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getSecondaryButtonTextId() {
        return this.secondaryButtonTextId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSvgPath() {
        return this.svgPath;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WiFiSwitchInstallGuideViewData)) {
            return false;
        }
        WiFiSwitchInstallGuideViewData wiFiSwitchInstallGuideViewData = (WiFiSwitchInstallGuideViewData) other;
        return this.titleId == wiFiSwitchInstallGuideViewData.titleId && this.descriptionId == wiFiSwitchInstallGuideViewData.descriptionId && this.imageId == wiFiSwitchInstallGuideViewData.imageId && this.primaryButtonTextId == wiFiSwitchInstallGuideViewData.primaryButtonTextId && j.c(this.secondaryButtonTextId, wiFiSwitchInstallGuideViewData.secondaryButtonTextId) && j.c(this.svgPath, wiFiSwitchInstallGuideViewData.svgPath);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getTitleId() {
        return this.titleId;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.titleId) * 31) + Integer.hashCode(this.descriptionId)) * 31) + Integer.hashCode(this.imageId)) * 31) + Integer.hashCode(this.primaryButtonTextId)) * 31;
        Integer num = this.secondaryButtonTextId;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.svgPath.hashCode();
    }

    public String toString() {
        return "WiFiSwitchInstallGuideViewData(titleId=" + this.titleId + ", descriptionId=" + this.descriptionId + ", imageId=" + this.imageId + ", primaryButtonTextId=" + this.primaryButtonTextId + ", secondaryButtonTextId=" + this.secondaryButtonTextId + ", svgPath=" + this.svgPath + ')';
    }

    public /* synthetic */ WiFiSwitchInstallGuideViewData(int i11, int i12, int i13, int i14, Integer num, String str, int i15, f fVar) {
        this(i11, i12, i13, (i15 & 8) != 0 ? R.string.common_next : i14, (i15 & 16) != 0 ? null : num, (i15 & 32) != 0 ? "" : str);
    }
}
