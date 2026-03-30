package yk0;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: PermissionHelper.java */
/* JADX INFO: loaded from: classes8.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public abstract class b<T> {

    /* JADX INFO: renamed from: a */
    private T f93400a;

    public b(@NonNull T t11) {
        this.f93400a = t11;
    }

    @NonNull
    public static b c(Activity activity) {
        return new a(activity);
    }

    @NonNull
    public static b d(Fragment fragment) {
        return new c(fragment);
    }

    public abstract Context a();

    @NonNull
    public T b() {
        return this.f93400a;
    }

    public abstract void e(@NonNull String str, @StringRes int i11, @StringRes int i12, int i13, @NonNull String... strArr);

    public boolean f(@NonNull String... strArr) {
        for (String str : strArr) {
            if (g(str)) {
                return true;
            }
        }
        return false;
    }

    public abstract boolean g(@NonNull String str);

    @RequiresApi(api = 11)
    protected void h(@NonNull FragmentManager fragmentManager, @NonNull String str, @StringRes int i11, @StringRes int i12, int i13, @NonNull String... strArr) {
        pub.devrel.easypermissions.c.a(i11, i12, str, i13, strArr).show(fragmentManager, "RationaleDialogFragment");
    }
}
