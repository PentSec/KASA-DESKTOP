package rw;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ViewGroupUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f88496a = new b();

    /* JADX INFO: compiled from: ViewGroupUtils.java */
    private interface a {
        void a(ViewGroup viewGroup, View view, Rect rect);
    }

    /* JADX INFO: compiled from: ViewGroupUtils.java */
    private static class b implements a {
        b() {
        }

        @Override // rw.g.a
        public void a(ViewGroup viewGroup, View view, Rect rect) {
            h.b(viewGroup, view, rect);
        }
    }

    public static void a(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        b(viewGroup, view, rect);
    }

    static void b(ViewGroup viewGroup, View view, Rect rect) {
        f88496a.a(viewGroup, view, rect);
    }
}
