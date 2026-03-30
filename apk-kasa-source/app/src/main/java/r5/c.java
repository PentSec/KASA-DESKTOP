package r5;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import androidx.databinding.library.baseAdapters.BR;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import t5.g;

/* JADX INFO: compiled from: PermissionUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lr5/c;", "", "Landroid/content/Context;", "context", "", "a", "Landroid/app/Activity;", "activity", "Lq5/g;", "onPermissionResult", "Lpf0/j;", "f", "e", "d", "Landroid/app/Fragment;", "fragment", "b", "c", "g", "(Landroid/app/Fragment;)V", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f87655a = new c();

    private c() {
    }

    public static final boolean a(Context context) {
        j.h(context, "context");
        return f87655a.d(context);
    }

    private final void b(Fragment fragment) {
        if (s5.b.f88741a.b()) {
            s5.a.a(fragment);
            return;
        }
        try {
            c(fragment);
        } catch (Exception e11) {
            g gVar = g.f89921a;
            String stackTraceString = Log.getStackTraceString(e11);
            j.g(stackTraceString, "getStackTraceString(e)");
            gVar.b("PermissionUtils--->", stackTraceString);
        }
    }

    public static final void c(Fragment fragment) {
        j.h(fragment, "fragment");
        try {
            Field declaredField = Settings.class.getDeclaredField("ACTION_MANAGE_OVERLAY_PERMISSION");
            j.g(declaredField, "clazz.getDeclaredField(\"…NAGE_OVERLAY_PERMISSION\")");
            Intent intent = new Intent(declaredField.get(null).toString());
            intent.setData(Uri.parse(j.p("package:", fragment.getActivity().getPackageName())));
            fragment.startActivityForResult(intent, BR.summary);
        } catch (Exception e11) {
            g.f89921a.b("PermissionUtils--->", String.valueOf(e11));
        }
    }

    private final boolean d(Context context) {
        if (s5.b.f88741a.b()) {
            return e(context);
        }
        try {
            Method declaredMethod = Settings.class.getDeclaredMethod("canDrawOverlays", Context.class);
            j.g(declaredMethod, "clazz.getDeclaredMethod(…ys\", Context::class.java)");
            Object objInvoke = declaredMethod.invoke(null, context);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        } catch (Exception e11) {
            Log.e("PermissionUtils--->", Log.getStackTraceString(e11));
            return true;
        }
    }

    private final boolean e(Context context) {
        return s5.a.b(context);
    }

    public static final void f(Activity activity, q5.g onPermissionResult) {
        j.h(activity, "activity");
        j.h(onPermissionResult, "onPermissionResult");
        b.INSTANCE.a(activity, onPermissionResult);
    }

    public final void g(Fragment fragment) {
        j.h(fragment, "fragment");
        b(fragment);
    }
}
