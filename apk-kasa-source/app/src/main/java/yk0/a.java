package yk0;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.app.ActivityCompat;

/* JADX INFO: compiled from: ActivityPermissionHelper.java */
/* JADX INFO: loaded from: classes8.dex */
class a extends b<Activity> {
    public a(Activity activity) {
        super(activity);
    }

    @Override // yk0.b
    public Context a() {
        return b();
    }

    @Override // yk0.b
    @SuppressLint({"NewApi"})
    public void e(@NonNull String str, @StringRes int i11, @StringRes int i12, int i13, @NonNull String... strArr) {
        if (f(strArr)) {
            h(b().getFragmentManager(), str, i11, i12, i13, strArr);
        } else {
            ActivityCompat.requestPermissions(b(), strArr, i13);
        }
    }

    @Override // yk0.b
    public boolean g(@NonNull String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(b(), str);
    }
}
