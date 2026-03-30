package s4;

import android.os.Bundle;
import t4.d;
import u4.b;

/* JADX INFO: compiled from: ActivityMviDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public interface a<V extends u4.b, P extends t4.d<V, ?>> {
    Object a();

    void b(Bundle bundle);

    void c();

    void onContentChanged();

    void onCreate(Bundle bundle);

    void onDestroy();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStart();

    void onStop();
}
