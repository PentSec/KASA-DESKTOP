package x6;

import a7.i;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: RefreshContent.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b {
    void M(MotionEvent motionEvent);

    void a(boolean z11);

    ValueAnimator.AnimatorUpdateListener b(int i11);

    void c(int i11, int i12, int i13);

    boolean d();

    void e(i iVar);

    @NonNull
    View f();

    boolean g();

    @NonNull
    View getView();

    void i(e eVar, View view, View view2);
}
