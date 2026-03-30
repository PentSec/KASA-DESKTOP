package yk0;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import pub.devrel.easypermissions.RationaleDialogFragmentCompat;

/* JADX INFO: compiled from: SupportFragmentPermissionHelper.java */
/* JADX INFO: loaded from: classes8.dex */
class c extends b<Fragment> {
    public c(@NonNull Fragment fragment) {
        super(fragment);
    }

    @Override // yk0.b
    public Context a() {
        return b().getActivity();
    }

    @Override // yk0.b
    @SuppressLint({"NewApi"})
    public void e(@NonNull String str, @StringRes int i11, @StringRes int i12, int i13, @NonNull String... strArr) {
        if (f(strArr)) {
            RationaleDialogFragmentCompat.Jc(i11, i12, str, i13, strArr).show(b().getChildFragmentManager(), "RationaleDialogFragmentCompat");
        } else {
            b().requestPermissions(strArr, i13);
        }
    }

    @Override // yk0.b
    public boolean g(@NonNull String str) {
        return b().shouldShowRequestPermissionRationale(str);
    }
}
