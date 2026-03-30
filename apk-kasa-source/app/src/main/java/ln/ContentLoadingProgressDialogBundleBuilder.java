package ln;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: ln.a, reason: from toString */
/* JADX INFO: compiled from: ContentLoadingProgressDialogBundleBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lln/a;", "", "Landroid/os/Bundle;", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/Integer;", "getLayoutRes", "()Ljava/lang/Integer;", "layoutRes", "b", "getTheme", "theme", "c", "Ljava/lang/Boolean;", "getUseProgressIndicator", "()Ljava/lang/Boolean;", "useProgressIndicator", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ContentLoadingProgressDialogBundleBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer layoutRes;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer theme;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean useProgressIndicator;

    public ContentLoadingProgressDialogBundleBuilder() {
        this(null, null, null, 7, null);
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.layoutRes;
        if (num != null) {
            bundle.putInt("EXTRA_KEY_LAYOUT_RES", num.intValue());
        }
        Integer num2 = this.theme;
        if (num2 != null) {
            bundle.putInt("EXTRA_KEY_THEME", num2.intValue());
        }
        Boolean bool = this.useProgressIndicator;
        if (bool != null) {
            bundle.putBoolean("EXTRA_KEY_USE_PROGRESS_INDICATOR", bool.booleanValue());
        }
        return bundle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentLoadingProgressDialogBundleBuilder)) {
            return false;
        }
        ContentLoadingProgressDialogBundleBuilder contentLoadingProgressDialogBundleBuilder = (ContentLoadingProgressDialogBundleBuilder) other;
        return j.c(this.layoutRes, contentLoadingProgressDialogBundleBuilder.layoutRes) && j.c(this.theme, contentLoadingProgressDialogBundleBuilder.theme) && j.c(this.useProgressIndicator, contentLoadingProgressDialogBundleBuilder.useProgressIndicator);
    }

    public int hashCode() {
        Integer num = this.layoutRes;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.theme;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.useProgressIndicator;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "ContentLoadingProgressDialogBundleBuilder(layoutRes=" + this.layoutRes + ", theme=" + this.theme + ", useProgressIndicator=" + this.useProgressIndicator + ')';
    }

    public ContentLoadingProgressDialogBundleBuilder(Integer num, Integer num2, Boolean bool) {
        this.layoutRes = num;
        this.theme = num2;
        this.useProgressIndicator = bool;
    }

    public /* synthetic */ ContentLoadingProgressDialogBundleBuilder(Integer num, Integer num2, Boolean bool, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : bool);
    }
}
