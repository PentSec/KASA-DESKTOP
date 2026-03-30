package jx;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: jx.a, reason: from toString */
/* JADX INFO: compiled from: CameraC720InstallGuideModels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0001\u0010\r\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0015\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\t\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\fR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u001b"}, d2 = {"Ljx/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "f", "()I", "titleId", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "descriptionId", "c", "imageId", "d", "primaryButtonTextId", "e", "secondaryButtonTextId", "thirdTextId", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Integer;Ljava/lang/Integer;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CameraC720InstallGuideViewData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int titleId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer descriptionId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer imageId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int primaryButtonTextId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer secondaryButtonTextId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer thirdTextId;

    public CameraC720InstallGuideViewData(@StringRes int i11, @StringRes Integer num, @DrawableRes Integer num2, @StringRes int i12, @StringRes Integer num3, @StringRes Integer num4) {
        this.titleId = i11;
        this.descriptionId = num;
        this.imageId = num2;
        this.primaryButtonTextId = i12;
        this.secondaryButtonTextId = num3;
        this.thirdTextId = num4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getDescriptionId() {
        return this.descriptionId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getImageId() {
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
    public final Integer getThirdTextId() {
        return this.thirdTextId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraC720InstallGuideViewData)) {
            return false;
        }
        CameraC720InstallGuideViewData cameraC720InstallGuideViewData = (CameraC720InstallGuideViewData) other;
        return this.titleId == cameraC720InstallGuideViewData.titleId && j.c(this.descriptionId, cameraC720InstallGuideViewData.descriptionId) && j.c(this.imageId, cameraC720InstallGuideViewData.imageId) && this.primaryButtonTextId == cameraC720InstallGuideViewData.primaryButtonTextId && j.c(this.secondaryButtonTextId, cameraC720InstallGuideViewData.secondaryButtonTextId) && j.c(this.thirdTextId, cameraC720InstallGuideViewData.thirdTextId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getTitleId() {
        return this.titleId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.titleId) * 31;
        Integer num = this.descriptionId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.imageId;
        int iHashCode3 = (((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + Integer.hashCode(this.primaryButtonTextId)) * 31;
        Integer num3 = this.secondaryButtonTextId;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.thirdTextId;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        return "CameraC720InstallGuideViewData(titleId=" + this.titleId + ", descriptionId=" + this.descriptionId + ", imageId=" + this.imageId + ", primaryButtonTextId=" + this.primaryButtonTextId + ", secondaryButtonTextId=" + this.secondaryButtonTextId + ", thirdTextId=" + this.thirdTextId + ')';
    }

    public /* synthetic */ CameraC720InstallGuideViewData(int i11, Integer num, Integer num2, int i12, Integer num3, Integer num4, int i13, f fVar) {
        this(i11, (i13 & 2) != 0 ? null : num, (i13 & 4) != 0 ? null : num2, (i13 & 8) != 0 ? R.string.common_next : i12, (i13 & 16) != 0 ? null : num3, (i13 & 32) == 0 ? num4 : null);
    }
}
