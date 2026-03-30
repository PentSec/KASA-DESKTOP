package u4;

import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import u4.b;

/* JADX INFO: compiled from: MvpPresenter.java */
/* JADX INFO: loaded from: classes2.dex */
public interface a<V extends b> {
    @UiThread
    void a(@NonNull V v11);

    @UiThread
    void b();

    @UiThread
    void destroy();
}
