package pub.devrel.easypermissions;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class EasyPermissions {

    public interface PermissionCallbacks extends ActivityCompat.OnRequestPermissionsResultCallback {
        void hg(int i11, List<String> list);

        void pa(int i11, List<String> list);
    }

    public static boolean a(Context context, @NonNull String... strArr) {
        if (context == null) {
            throw new IllegalArgumentException("Can't check permissions for null context");
        }
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    private static boolean b(@NonNull Object obj) {
        if (!obj.getClass().getSimpleName().endsWith("_")) {
            return false;
        }
        try {
            return Class.forName("org.androidannotations.api.view.HasViews").isInstance(obj);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static void c(@NonNull Object obj, int i11, @NonNull String[] strArr) {
        int[] iArr = new int[strArr.length];
        for (int i12 = 0; i12 < strArr.length; i12++) {
            iArr[i12] = 0;
        }
        d(i11, strArr, iArr, obj);
    }

    public static void d(int i11, @NonNull String[] strArr, @NonNull int[] iArr, @NonNull Object... objArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < strArr.length; i12++) {
            String str = strArr[i12];
            if (iArr[i12] == 0) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        for (Object obj : objArr) {
            if (!arrayList.isEmpty() && (obj instanceof PermissionCallbacks)) {
                ((PermissionCallbacks) obj).hg(i11, arrayList);
            }
            if (!arrayList2.isEmpty() && (obj instanceof PermissionCallbacks)) {
                ((PermissionCallbacks) obj).pa(i11, arrayList2);
            }
            if (!arrayList.isEmpty() && arrayList2.isEmpty()) {
                j(obj, i11);
            }
        }
    }

    public static void e(@NonNull Activity activity, @NonNull String str, @StringRes int i11, @StringRes int i12, int i13, @NonNull String... strArr) {
        i(yk0.b.c(activity), str, i11, i12, i13, strArr);
    }

    public static void f(@NonNull Activity activity, @NonNull String str, int i11, @NonNull String... strArr) {
        e(activity, str, R.string.ok, R.string.cancel, i11, strArr);
    }

    public static void g(@NonNull Fragment fragment, @NonNull String str, @StringRes int i11, @StringRes int i12, int i13, @NonNull String... strArr) {
        i(yk0.b.d(fragment), str, i11, i12, i13, strArr);
    }

    public static void h(@NonNull Fragment fragment, @NonNull String str, int i11, @NonNull String... strArr) {
        g(fragment, str, R.string.ok, R.string.cancel, i11, strArr);
    }

    private static void i(@NonNull yk0.b bVar, @NonNull String str, @StringRes int i11, @StringRes int i12, int i13, @NonNull String... strArr) {
        if (a(bVar.a(), strArr)) {
            c(bVar.b(), i13, strArr);
        } else {
            bVar.e(str, i11, i12, i13, strArr);
        }
    }

    private static void j(@NonNull Object obj, int i11) {
        Class<?> superclass = obj.getClass();
        if (b(obj)) {
            superclass = superclass.getSuperclass();
        }
        while (superclass != null) {
            for (Method method : superclass.getDeclaredMethods()) {
                if (method.isAnnotationPresent(xk0.a.class) && ((xk0.a) method.getAnnotation(xk0.a.class)).value() == i11) {
                    if (method.getParameterTypes().length > 0) {
                        throw new RuntimeException("Cannot execute method " + method.getName() + " because it is non-void method and/or has input parameters.");
                    }
                    try {
                        if (!method.isAccessible()) {
                            method.setAccessible(true);
                        }
                        method.invoke(obj, new Object[0]);
                    } catch (IllegalAccessException e11) {
                        Log.e("EasyPermissions", "runDefaultMethod:IllegalAccessException", e11);
                    } catch (InvocationTargetException e12) {
                        Log.e("EasyPermissions", "runDefaultMethod:InvocationTargetException", e12);
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
    }
}
