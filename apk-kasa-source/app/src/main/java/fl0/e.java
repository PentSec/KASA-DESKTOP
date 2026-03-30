package fl0;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: compiled from: SkinCompatThemeUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f76102a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f76103b = {-16842910};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[] f76104c = {R.attr.state_enabled};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[] f76105d = {R.attr.state_window_focused};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[] f76106e = {R.attr.state_focused};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int[] f76107f = {R.attr.state_activated};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int[] f76108g = {R.attr.state_accelerated};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int[] f76109h = {R.attr.state_hovered};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int[] f76110i = {R.attr.state_drag_can_accept};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int[] f76111j = {R.attr.state_drag_hovered};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int[] f76112k = {R.attr.state_pressed};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int[] f76113l = {R.attr.state_checked};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int[] f76114m = {R.attr.state_selected};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int[] f76115n = {-16842919, -16842908};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int[] f76116o = new int[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f76117p = new int[1];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f76118q = {androidx.appcompat.R.attr.colorPrimary};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f76119r = {androidx.appcompat.R.attr.colorPrimaryDark};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f76120s = {androidx.appcompat.R.attr.colorAccent};

    public static int a(Context context) {
        return c(context, f76119r);
    }

    public static int b(Context context, int i11) {
        ColorStateList colorStateListG = g(context, i11);
        if (colorStateListG != null && colorStateListG.isStateful()) {
            return colorStateListG.getColorForState(f76103b, colorStateListG.getDefaultColor());
        }
        TypedValue typedValueH = h();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueH, true);
        return f(context, i11, typedValueH.getFloat());
    }

    private static int c(Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    @RequiresApi(api = 21)
    public static int d(Context context) {
        return c(context, new int[]{R.attr.statusBarColor});
    }

    public static int e(Context context, int i11) {
        int[] iArr = f76117p;
        iArr[0] = i11;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            if (resourceId != 0) {
                return d.a(context, resourceId);
            }
            return 0;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static int f(Context context, int i11, float f11) {
        return ColorUtils.setAlphaComponent(e(context, i11), Math.round(Color.alpha(r0) * f11));
    }

    public static ColorStateList g(Context context, int i11) {
        int[] iArr = f76117p;
        iArr[0] = i11;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            if (resourceId != 0) {
                return d.b(context, resourceId);
            }
            return null;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private static TypedValue h() {
        ThreadLocal<TypedValue> threadLocal = f76102a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static int i(Context context) {
        return c(context, new int[]{R.attr.windowBackground});
    }
}
