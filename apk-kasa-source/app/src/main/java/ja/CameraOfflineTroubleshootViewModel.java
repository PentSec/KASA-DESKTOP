package ja;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import hn.BulletPointTipItemViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: ja.c, reason: from toString */
/* JADX INFO: compiled from: CameraOfflineTroubleshootViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\t\u0010\u0011¨\u0006\u0015"}, d2 = {"Lja/c;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "", "Lhn/a;", "Ljava/util/List;", "()Ljava/util/List;", "tips", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CameraOfflineTroubleshootViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<BulletPointTipItemViewModel> tips;

    public CameraOfflineTroubleshootViewModel(String title, List<BulletPointTipItemViewModel> tips) {
        j.h(title, "title");
        j.h(tips, "tips");
        this.title = title;
        this.tips = tips;
    }

    public final List<BulletPointTipItemViewModel> a() {
        return this.tips;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraOfflineTroubleshootViewModel)) {
            return false;
        }
        CameraOfflineTroubleshootViewModel cameraOfflineTroubleshootViewModel = (CameraOfflineTroubleshootViewModel) other;
        return j.c(this.title, cameraOfflineTroubleshootViewModel.title) && j.c(this.tips, cameraOfflineTroubleshootViewModel.tips);
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.tips.hashCode();
    }

    public String toString() {
        return "CameraOfflineTroubleshootViewModel(title=" + this.title + ", tips=" + this.tips + ')';
    }
}
