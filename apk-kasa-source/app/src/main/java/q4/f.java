package q4;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import p4.a;
import p4.b;

/* JADX INFO: compiled from: FragmentMvpDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public interface f<V extends p4.b, P extends p4.a<V>> {
    void a(Activity activity);

    void b();

    void c(View view, @Nullable Bundle bundle);

    void d(Bundle bundle);

    void onCreate(Bundle bundle);

    void onDestroy();

    void onDestroyView();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStart();

    void onStop();
}
