package b;

import android.util.TypedValue;
import android.view.View;
import androidx.annotation.IdRes;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TypedValue f909a = new TypedValue();

    public static <T> T a(Object obj, String str, int i11, String str2, int i12, Class<T> cls) {
        try {
            return cls.cast(obj);
        } catch (ClassCastException e11) {
            throw new IllegalStateException("Parameter #" + (i11 + 1) + " of method '" + str + "' was of the wrong type for parameter #" + (i12 + 1) + " of method '" + str2 + "'. See cause for more info.", e11);
        }
    }

    public static <T> T b(View view, @IdRes int i11, String str, Class<T> cls) {
        try {
            return cls.cast(view);
        } catch (ClassCastException e11) {
            throw new IllegalStateException("View '" + e(view, i11) + "' with ID " + i11 + " for " + str + " was of the wrong type. See cause for more info.", e11);
        }
    }

    public static View c(View view, @IdRes int i11, String str) {
        View viewFindViewById = view.findViewById(i11);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw new IllegalStateException("Required view '" + e(view, i11) + "' with ID " + i11 + " for " + str + " was not found. If this view is optional add '@Nullable' (fields) or '@Optional' (methods) annotation.");
    }

    public static <T> T d(View view, @IdRes int i11, String str, Class<T> cls) {
        return (T) b(c(view, i11, str), i11, str, cls);
    }

    private static String e(View view, @IdRes int i11) {
        return view.isInEditMode() ? "<unavailable while editing>" : view.getContext().getResources().getResourceEntryName(i11);
    }
}
