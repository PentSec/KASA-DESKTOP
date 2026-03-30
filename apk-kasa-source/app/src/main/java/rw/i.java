package rw;

import android.graphics.PorterDuff;
import rw.e;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final e.c f88499a = new a();

    /* JADX INFO: compiled from: ViewUtils.java */
    class a implements e.c {
        a() {
        }

        @Override // rw.e.c
        public e createAnimator() {
            return new e(new f());
        }
    }

    public static e a() {
        return f88499a.createAnimator();
    }

    public static PorterDuff.Mode b(int i11, PorterDuff.Mode mode) {
        return i11 != 3 ? i11 != 5 ? i11 != 9 ? i11 != 14 ? i11 != 15 ? mode : PorterDuff.Mode.SCREEN : PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_ATOP : PorterDuff.Mode.SRC_IN : PorterDuff.Mode.SRC_OVER;
    }
}
