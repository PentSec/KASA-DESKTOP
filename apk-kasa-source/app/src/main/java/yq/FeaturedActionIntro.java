package yq;

import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: yq.e, reason: from toString */
/* JADX INFO: compiled from: FeaturedActionChooseItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0016\u001a\u00020\b\u0012\b\b\u0001\u0010\u0018\u001a\u00020\b\u0012\b\b\u0001\u0010\u001a\u001a\u00020\b\u0012\b\b\u0001\u0010\u001b\u001a\u00020\b\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001f\u0010 J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\r\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006!"}, d2 = {"Lyq/e;", "", "Landroid/content/Context;", "context", "Lyq/b;", "f", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "b", "I", "e", "()I", "titleId", "c", "smartNameId", "d", "descriptionId", "sceneImgId", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "tipTextId", "<init>", "(Ljava/lang/String;IIIILjava/lang/Integer;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class FeaturedActionIntro {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int titleId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int smartNameId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int descriptionId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int sceneImgId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer tipTextId;

    public FeaturedActionIntro(String id2, @StringRes int i11, @StringRes int i12, @StringRes int i13, @DrawableRes int i14, @StringRes Integer num) {
        j.h(id2, "id");
        this.id = id2;
        this.titleId = i11;
        this.smartNameId = i12;
        this.descriptionId = i13;
        this.sceneImgId = i14;
        this.tipTextId = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDescriptionId() {
        return this.descriptionId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getSceneImgId() {
        return this.sceneImgId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getSmartNameId() {
        return this.smartNameId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getTipTextId() {
        return this.tipTextId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getTitleId() {
        return this.titleId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeaturedActionIntro)) {
            return false;
        }
        FeaturedActionIntro featuredActionIntro = (FeaturedActionIntro) other;
        return j.c(this.id, featuredActionIntro.id) && this.titleId == featuredActionIntro.titleId && this.smartNameId == featuredActionIntro.smartNameId && this.descriptionId == featuredActionIntro.descriptionId && this.sceneImgId == featuredActionIntro.sceneImgId && j.c(this.tipTextId, featuredActionIntro.tipTextId);
    }

    public final FeaturedActionChooseItem f(Context context) {
        j.h(context, "context");
        String str = this.id;
        String string = context.getString(this.titleId);
        j.g(string, "context.getString(titleId)");
        String string2 = context.getString(this.descriptionId);
        j.g(string2, "context.getString(descriptionId)");
        int i11 = this.sceneImgId;
        Integer num = this.tipTextId;
        FeaturedActionChooseItem featuredActionChooseItem = new FeaturedActionChooseItem(str, string, string2, i11, num != null ? context.getString(num.intValue()) : null);
        featuredActionChooseItem.e(Integer.valueOf(this.titleId));
        return featuredActionChooseItem;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + Integer.hashCode(this.titleId)) * 31) + Integer.hashCode(this.smartNameId)) * 31) + Integer.hashCode(this.descriptionId)) * 31) + Integer.hashCode(this.sceneImgId)) * 31;
        Integer num = this.tipTextId;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "FeaturedActionIntro(id=" + this.id + ", titleId=" + this.titleId + ", smartNameId=" + this.smartNameId + ", descriptionId=" + this.descriptionId + ", sceneImgId=" + this.sceneImgId + ", tipTextId=" + this.tipTextId + ')';
    }

    public /* synthetic */ FeaturedActionIntro(String str, int i11, int i12, int i13, int i14, Integer num, int i15, f fVar) {
        this(str, i11, i12, i13, i14, (i15 & 32) != 0 ? null : num);
    }
}
