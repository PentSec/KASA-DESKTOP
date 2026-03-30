package s4;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import t4.d;
import u4.b;

/* JADX INFO: compiled from: FragmentMviDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public interface d<V extends u4.b, P extends t4.d<V, ?>> {
    void a(Activity activity);

    void b();

    void c(View view, @Nullable Bundle bundle);

    void d(Bundle bundle);

    void e(Context context);

    void f(Fragment fragment);

    void onConfigurationChanged(Configuration configuration);

    void onCreate(Bundle bundle);

    void onDestroy();

    void onDestroyView();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStart();

    void onStop();
}
