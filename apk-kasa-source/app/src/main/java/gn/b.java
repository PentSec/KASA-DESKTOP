package gn;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.google.firebase.messaging.Constants;
import com.tplink.hellotp.ui.Size;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ViewAnimatorHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¨\u0006\r"}, d2 = {"Lgn/b;", "", "Landroid/view/View;", "view", "Lcom/tplink/hellotp/ui/k;", Constants.MessagePayloadKeys.FROM, "to", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Lgn/c;", "b", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f76734a = new b();

    private b() {
    }

    public static /* synthetic */ c c(b bVar, View view, Size size, Size size2, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            size = null;
        }
        Size size3 = size;
        if ((i11 & 8) != 0) {
            j11 = 300;
        }
        return bVar.b(view, size3, size2, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Size size, View view) {
        j.h(view, "$view");
        if (size != null) {
            if (size.getWidth() >= 0) {
                view.getLayoutParams().width = size.getWidth();
            }
            if (size.getHeight() >= 0) {
                view.getLayoutParams().height = size.getHeight();
            }
        }
    }

    public final c b(final View view, final Size from, Size to2, long duration) {
        j.h(view, "view");
        j.h(to2, "to");
        c animator = c.c(view).m(new Runnable() { // from class: gn.a
            @Override // java.lang.Runnable
            public final void run() {
                b.d(from, view);
            }
        }).h(duration).i(new DecelerateInterpolator());
        if (to2.getWidth() >= 0) {
            animator.k(to2.getWidth());
        }
        if (to2.getHeight() >= 0) {
            animator.e(to2.getHeight());
        }
        j.g(animator, "animator");
        return animator;
    }
}
