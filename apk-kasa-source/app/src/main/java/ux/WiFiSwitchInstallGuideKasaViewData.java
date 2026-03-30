package ux;

import android.annotation.SuppressLint;
import androidx.annotation.StringRes;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: ux.a, reason: from toString */
/* JADX INFO: compiled from: WiFiSwitchInstallGuideModels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0001\u0010\r\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\fR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0010\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\t\u0010\u001a¨\u0006\u001f"}, d2 = {"Lux/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "g", "()I", "titleId", "b", "descriptionId", "c", "d", "primaryButtonTextId", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "secondaryButtonTextId", "linkButtonTextId", "f", "Ljava/lang/String;", "()Ljava/lang/String;", "svgPath", "animationPath", "<init>", "(IIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class WiFiSwitchInstallGuideKasaViewData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int titleId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int descriptionId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int primaryButtonTextId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer secondaryButtonTextId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer linkButtonTextId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String svgPath;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String animationPath;

    public WiFiSwitchInstallGuideKasaViewData(@StringRes int i11, @StringRes int i12, @StringRes int i13, @StringRes Integer num, @StringRes Integer num2, @SuppressLint({"SupportAnnotationUsage"}) String svgPath, String animationPath) {
        j.h(svgPath, "svgPath");
        j.h(animationPath, "animationPath");
        this.titleId = i11;
        this.descriptionId = i12;
        this.primaryButtonTextId = i13;
        this.secondaryButtonTextId = num;
        this.linkButtonTextId = num2;
        this.svgPath = svgPath;
        this.animationPath = animationPath;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnimationPath() {
        return this.animationPath;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDescriptionId() {
        return this.descriptionId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getLinkButtonTextId() {
        return this.linkButtonTextId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getPrimaryButtonTextId() {
        return this.primaryButtonTextId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getSecondaryButtonTextId() {
        return this.secondaryButtonTextId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WiFiSwitchInstallGuideKasaViewData)) {
            return false;
        }
        WiFiSwitchInstallGuideKasaViewData wiFiSwitchInstallGuideKasaViewData = (WiFiSwitchInstallGuideKasaViewData) other;
        return this.titleId == wiFiSwitchInstallGuideKasaViewData.titleId && this.descriptionId == wiFiSwitchInstallGuideKasaViewData.descriptionId && this.primaryButtonTextId == wiFiSwitchInstallGuideKasaViewData.primaryButtonTextId && j.c(this.secondaryButtonTextId, wiFiSwitchInstallGuideKasaViewData.secondaryButtonTextId) && j.c(this.linkButtonTextId, wiFiSwitchInstallGuideKasaViewData.linkButtonTextId) && j.c(this.svgPath, wiFiSwitchInstallGuideKasaViewData.svgPath) && j.c(this.animationPath, wiFiSwitchInstallGuideKasaViewData.animationPath);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSvgPath() {
        return this.svgPath;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getTitleId() {
        return this.titleId;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.titleId) * 31) + Integer.hashCode(this.descriptionId)) * 31) + Integer.hashCode(this.primaryButtonTextId)) * 31;
        Integer num = this.secondaryButtonTextId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.linkButtonTextId;
        return ((((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.svgPath.hashCode()) * 31) + this.animationPath.hashCode();
    }

    public String toString() {
        return "WiFiSwitchInstallGuideKasaViewData(titleId=" + this.titleId + ", descriptionId=" + this.descriptionId + ", primaryButtonTextId=" + this.primaryButtonTextId + ", secondaryButtonTextId=" + this.secondaryButtonTextId + ", linkButtonTextId=" + this.linkButtonTextId + ", svgPath=" + this.svgPath + ", animationPath=" + this.animationPath + ')';
    }

    public /* synthetic */ WiFiSwitchInstallGuideKasaViewData(int i11, int i12, int i13, Integer num, Integer num2, String str, String str2, int i14, f fVar) {
        this(i11, i12, (i14 & 4) != 0 ? R.string.common_next : i13, (i14 & 8) != 0 ? null : num, (i14 & 16) != 0 ? null : num2, (i14 & 32) != 0 ? "" : str, (i14 & 64) != 0 ? "" : str2);
    }
}
