package x6;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.constant.RefreshState;

/* JADX INFO: compiled from: RefreshKernel.java */
/* JADX INFO: loaded from: classes3.dex */
public interface e {
    ValueAnimator a(int i11);

    @NonNull
    f b();

    e c();

    e d(int i11, boolean z11);

    e e(@NonNull a aVar, int i11);

    e f(@NonNull RefreshState refreshState);
}
