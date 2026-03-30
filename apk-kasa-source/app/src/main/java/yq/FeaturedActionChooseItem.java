package yq;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: yq.b, reason: from toString */
/* JADX INFO: compiled from: FeaturedActionChooseItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\u000bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\r\u0010\u0014R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0017\u0010\u000bR$\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0010\u0010\u001b\"\u0004\b\u0016\u0010\u001c¨\u0006 "}, d2 = {"Lyq/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "id", "b", "d", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "c", "getDescription", "description", "I", "()I", "sceneImgId", "e", "getTipText", "tipText", "f", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "templateTypeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class FeaturedActionChooseItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String description;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int sceneImgId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String tipText;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @StringRes
    private Integer templateTypeId;

    public FeaturedActionChooseItem(String id2, String title, String description, @DrawableRes int i11, String str) {
        j.h(id2, "id");
        j.h(title, "title");
        j.h(description, "description");
        this.id = id2;
        this.title = title;
        this.description = description;
        this.sceneImgId = i11;
        this.tipText = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getSceneImgId() {
        return this.sceneImgId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getTemplateTypeId() {
        return this.templateTypeId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final void e(Integer num) {
        this.templateTypeId = num;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeaturedActionChooseItem)) {
            return false;
        }
        FeaturedActionChooseItem featuredActionChooseItem = (FeaturedActionChooseItem) other;
        return j.c(this.id, featuredActionChooseItem.id) && j.c(this.title, featuredActionChooseItem.title) && j.c(this.description, featuredActionChooseItem.description) && this.sceneImgId == featuredActionChooseItem.sceneImgId && j.c(this.tipText, featuredActionChooseItem.tipText);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.sceneImgId)) * 31;
        String str = this.tipText;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FeaturedActionChooseItem(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", sceneImgId=" + this.sceneImgId + ", tipText=" + this.tipText + ')';
    }
}
