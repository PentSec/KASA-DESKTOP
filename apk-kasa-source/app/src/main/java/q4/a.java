package q4;

import android.os.Bundle;
import p4.a;
import p4.b;

/* JADX INFO: compiled from: ActivityMvpDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public interface a<V extends p4.b, P extends p4.a<V>> {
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
