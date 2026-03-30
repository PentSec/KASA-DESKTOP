package fl0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.collection.LruCache;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: SkinCompatDrawableManager.java */
/* JADX INFO: loaded from: classes8.dex */
final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f76080h = "b";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static b f76082j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap<Context, SparseArray<ColorStateList>> f76090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayMap<String, InterfaceC0489b> f76091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SparseArray<String> f76092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f76093d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakHashMap<Context, LongSparseArray<WeakReference<Drawable.ConstantState>>> f76094e = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TypedValue f76095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f76096g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final PorterDuff.Mode f76081i = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f76083k = new a(6);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f76084l = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f76085m = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f76086n = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl_dark, R.drawable.abc_text_select_handle_middle_mtrl_dark, R.drawable.abc_text_select_handle_right_mtrl_dark, R.drawable.abc_text_select_handle_left_mtrl_light, R.drawable.abc_text_select_handle_middle_mtrl_light, R.drawable.abc_text_select_handle_right_mtrl_light};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f76087o = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f76088p = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f76089q = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material};

    /* JADX INFO: compiled from: SkinCompatDrawableManager.java */
    private static class a extends LruCache<Integer, PorterDuffColorFilter> {
        public a(int i11) {
            super(i11);
        }

        private static int generateCacheKey(int i11, PorterDuff.Mode mode) {
            return ((i11 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter get(int i11, PorterDuff.Mode mode) {
            return get(Integer.valueOf(generateCacheKey(i11, mode)));
        }

        PorterDuffColorFilter put(int i11, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return put(Integer.valueOf(generateCacheKey(i11, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: renamed from: fl0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SkinCompatDrawableManager.java */
    private interface InterfaceC0489b {
        Drawable createFromXmlInner(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme);
    }

    b() {
    }

    private boolean a(@NonNull Context context, long j11, @NonNull Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        synchronized (this.f76093d) {
            LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.f76094e.get(context);
            if (longSparseArray == null) {
                longSparseArray = new LongSparseArray<>();
                this.f76094e.put(context, longSparseArray);
            }
            longSparseArray.put(j11, new WeakReference<>(constantState));
        }
        return true;
    }

    private void b(@NonNull Context context, @DrawableRes int i11, @NonNull ColorStateList colorStateList) {
        if (this.f76090a == null) {
            this.f76090a = new WeakHashMap<>();
        }
        SparseArray<ColorStateList> sparseArray = this.f76090a.get(context);
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            this.f76090a.put(context, sparseArray);
        }
        sparseArray.append(i11, colorStateList);
    }

    private static boolean c(int[] iArr, int i11) {
        for (int i12 : iArr) {
            if (i12 == i11) {
                return true;
            }
        }
        return false;
    }

    private void d(@NonNull Context context) {
        if (this.f76096g) {
            return;
        }
        this.f76096g = true;
        Drawable drawableN = n(context, R.drawable.abc_vector_test);
        if (drawableN == null || !u(drawableN)) {
            this.f76096g = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private ColorStateList e(@NonNull Context context) {
        return f(context, 0);
    }

    private ColorStateList f(@NonNull Context context, @ColorInt int i11) {
        int iE = e.e(context, R.attr.colorControlHighlight);
        return new ColorStateList(new int[][]{e.f76103b, e.f76112k, e.f76106e, e.f76116o}, new int[]{e.b(context, R.attr.colorButtonNormal), ColorUtils.compositeColors(iE, i11), ColorUtils.compositeColors(iE, i11), i11});
    }

    private static long g(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private ColorStateList h(@NonNull Context context) {
        return f(context, e.e(context, R.attr.colorAccent));
    }

    private ColorStateList i(@NonNull Context context) {
        return f(context, e.e(context, R.attr.colorButtonNormal));
    }

    private Drawable j(@NonNull Context context, @DrawableRes int i11) {
        if (this.f76095f == null) {
            this.f76095f = new TypedValue();
        }
        TypedValue typedValue = this.f76095f;
        d.m(context, i11, typedValue, true);
        long jG = g(typedValue);
        Drawable drawableM = m(context, jG);
        if (drawableM != null) {
            return drawableM;
        }
        if (i11 == R.drawable.abc_cab_background_top_material) {
            drawableM = new LayerDrawable(new Drawable[]{n(context, R.drawable.abc_cab_background_internal_bg), n(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
        }
        if (drawableM != null) {
            drawableM.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, jG, drawableM);
        }
        return drawableM;
    }

    private ColorStateList k(Context context) {
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        int i11 = R.attr.colorSwitchThumbNormal;
        ColorStateList colorStateListG = e.g(context, i11);
        if (colorStateListG == null || !colorStateListG.isStateful()) {
            iArr[0] = e.f76103b;
            iArr2[0] = e.b(context, i11);
            iArr[1] = e.f76113l;
            iArr2[1] = e.e(context, R.attr.colorControlActivated);
            iArr[2] = e.f76116o;
            iArr2[2] = e.e(context, i11);
        } else {
            int[] iArr3 = e.f76103b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListG.getColorForState(iArr3, 0);
            iArr[1] = e.f76113l;
            iArr2[1] = e.e(context, R.attr.colorControlActivated);
            iArr[2] = e.f76116o;
            iArr2[2] = colorStateListG.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public static b l() {
        if (f76082j == null) {
            b bVar = new b();
            f76082j = bVar;
            t(bVar);
        }
        return f76082j;
    }

    private Drawable m(@NonNull Context context, long j11) {
        synchronized (this.f76093d) {
            LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.f76094e.get(context);
            if (longSparseArray == null) {
                return null;
            }
            WeakReference<Drawable.ConstantState> weakReference = longSparseArray.get(j11);
            if (weakReference != null) {
                Drawable.ConstantState constantState = weakReference.get();
                if (constantState != null) {
                    return constantState.newDrawable(context.getResources());
                }
                longSparseArray.delete(j11);
            }
            return null;
        }
    }

    public static PorterDuffColorFilter p(int i11, PorterDuff.Mode mode) {
        a aVar = f76083k;
        PorterDuffColorFilter porterDuffColorFilter = aVar.get(i11, mode);
        if (porterDuffColorFilter != null) {
            return porterDuffColorFilter;
        }
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i11, mode);
        aVar.put(i11, mode, porterDuffColorFilter2);
        return porterDuffColorFilter2;
    }

    private ColorStateList r(@NonNull Context context, @DrawableRes int i11) {
        SparseArray<ColorStateList> sparseArray;
        WeakHashMap<Context, SparseArray<ColorStateList>> weakHashMap = this.f76090a;
        if (weakHashMap == null || (sparseArray = weakHashMap.get(context)) == null) {
            return null;
        }
        return sparseArray.get(i11);
    }

    static PorterDuff.Mode s(int i11) {
        if (i11 == R.drawable.abc_switch_thumb_material) {
            return PorterDuff.Mode.MULTIPLY;
        }
        return null;
    }

    private static boolean u(@NonNull Drawable drawable) {
        return (drawable instanceof VectorDrawableCompat) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable v(@NonNull Context context, @DrawableRes int i11) {
        int next;
        ArrayMap<String, InterfaceC0489b> arrayMap = this.f76091b;
        if (arrayMap == null || arrayMap.isEmpty()) {
            return null;
        }
        SparseArray<String> sparseArray = this.f76092c;
        if (sparseArray != null) {
            String str = sparseArray.get(i11);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f76091b.get(str) == null)) {
                return null;
            }
        } else {
            this.f76092c = new SparseArray<>();
        }
        if (this.f76095f == null) {
            this.f76095f = new TypedValue();
        }
        TypedValue typedValue = this.f76095f;
        d.m(context, i11, typedValue, true);
        long jG = g(typedValue);
        Drawable drawableM = m(context, jG);
        if (drawableM != null) {
            return drawableM;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xmlResourceParserN = d.n(context, i11);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParserN);
                do {
                    next = xmlResourceParserN.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xmlResourceParserN.getName();
                this.f76092c.append(i11, name);
                InterfaceC0489b interfaceC0489b = this.f76091b.get(name);
                if (interfaceC0489b != null) {
                    drawableM = interfaceC0489b.createFromXmlInner(context, xmlResourceParserN, attributeSetAsAttributeSet, null);
                }
                if (drawableM != null) {
                    drawableM.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jG, drawableM);
                }
            } catch (Exception e11) {
                Log.e(f76080h, "Exception while inflating drawable", e11);
            }
        }
        if (drawableM == null) {
            this.f76092c.append(i11, "appcompat_skip_skip");
        }
        return drawableM;
    }

    private static void w(Drawable drawable, int i11, PorterDuff.Mode mode) {
        if (c.a(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = f76081i;
        }
        drawable.setColorFilter(p(i11, mode));
    }

    private Drawable x(@NonNull Context context, @DrawableRes int i11, boolean z11, @NonNull Drawable drawable) {
        ColorStateList colorStateListQ = q(context, i11);
        if (colorStateListQ != null) {
            if (c.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable drawableWrap = DrawableCompat.wrap(drawable);
            DrawableCompat.setTintList(drawableWrap, colorStateListQ);
            PorterDuff.Mode modeS = s(i11);
            if (modeS == null) {
                return drawableWrap;
            }
            DrawableCompat.setTintMode(drawableWrap, modeS);
            return drawableWrap;
        }
        if (i11 == R.drawable.abc_seekbar_track_material) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
            int i12 = R.attr.colorControlNormal;
            int iE = e.e(context, i12);
            PorterDuff.Mode mode = f76081i;
            w(drawableFindDrawableByLayerId, iE, mode);
            w(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), e.e(context, i12), mode);
            w(layerDrawable.findDrawableByLayerId(android.R.id.progress), e.e(context, R.attr.colorControlActivated), mode);
            return drawable;
        }
        if (i11 != R.drawable.abc_ratingbar_material && i11 != R.drawable.abc_ratingbar_indicator_material && i11 != R.drawable.abc_ratingbar_small_material) {
            if (y(context, i11, drawable) || !z11) {
                return drawable;
            }
            return null;
        }
        LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
        Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
        int iB = e.b(context, R.attr.colorControlNormal);
        PorterDuff.Mode mode2 = f76081i;
        w(drawableFindDrawableByLayerId2, iB, mode2);
        Drawable drawableFindDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress);
        int i13 = R.attr.colorControlActivated;
        w(drawableFindDrawableByLayerId3, e.e(context, i13), mode2);
        w(layerDrawable2.findDrawableByLayerId(android.R.id.progress), e.e(context, i13), mode2);
        return drawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean y(@androidx.annotation.NonNull android.content.Context r7, @androidx.annotation.DrawableRes int r8, @androidx.annotation.NonNull android.graphics.drawable.Drawable r9) {
        /*
            android.graphics.PorterDuff$Mode r0 = fl0.b.f76081i
            int[] r1 = fl0.b.f76084l
            boolean r1 = c(r1, r8)
            r2 = 1
            r3 = 0
            r4 = -1
            if (r1 == 0) goto L13
            int r8 = androidx.appcompat.R.attr.colorControlNormal
        Lf:
            r1 = r0
            r5 = r2
        L11:
            r0 = r4
            goto L4d
        L13:
            int[] r1 = fl0.b.f76086n
            boolean r1 = c(r1, r8)
            if (r1 == 0) goto L1e
            int r8 = androidx.appcompat.R.attr.colorControlActivated
            goto Lf
        L1e:
            int[] r1 = fl0.b.f76087o
            boolean r1 = c(r1, r8)
            r5 = 16842801(0x1010031, float:2.3693695E-38)
            if (r1 == 0) goto L30
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
        L2b:
            r1 = r0
            r0 = r4
            r8 = r5
            r5 = r2
            goto L4d
        L30:
            int r1 = androidx.appcompat.R.drawable.abc_list_divider_mtrl_alpha
            if (r8 != r1) goto L44
            r8 = 1109603123(0x42233333, float:40.8)
            int r8 = java.lang.Math.round(r8)
            r1 = 16842800(0x1010030, float:2.3693693E-38)
            r5 = r2
            r6 = r0
            r0 = r8
            r8 = r1
            r1 = r6
            goto L4d
        L44:
            int r1 = androidx.appcompat.R.drawable.abc_dialog_material_background
            if (r8 != r1) goto L49
            goto L2b
        L49:
            r1 = r0
            r8 = r3
            r5 = r8
            goto L11
        L4d:
            if (r5 == 0) goto L6a
            boolean r3 = fl0.c.a(r9)
            if (r3 == 0) goto L59
            android.graphics.drawable.Drawable r9 = r9.mutate()
        L59:
            int r7 = fl0.e.e(r7, r8)
            android.graphics.PorterDuffColorFilter r7 = p(r7, r1)
            r9.setColorFilter(r7)
            if (r0 == r4) goto L69
            r9.setAlpha(r0)
        L69:
            return r2
        L6a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: fl0.b.y(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }

    public Drawable n(@NonNull Context context, @DrawableRes int i11) {
        return o(context, i11, false);
    }

    Drawable o(@NonNull Context context, @DrawableRes int i11, boolean z11) {
        d(context);
        Drawable drawableV = v(context, i11);
        if (drawableV == null) {
            drawableV = j(context, i11);
        }
        if (drawableV == null) {
            drawableV = d.c(context, i11);
        }
        if (drawableV != null) {
            drawableV = x(context, i11, z11, drawableV);
        }
        if (drawableV != null) {
            c.b(drawableV);
        }
        return drawableV;
    }

    ColorStateList q(@NonNull Context context, @DrawableRes int i11) {
        ColorStateList colorStateListR = r(context, i11);
        if (colorStateListR == null) {
            if (i11 == R.drawable.abc_edit_text_material) {
                colorStateListR = d.b(context, R.color.abc_tint_edittext);
            } else if (i11 == R.drawable.abc_switch_track_mtrl_alpha) {
                colorStateListR = d.b(context, R.color.abc_tint_switch_track);
            } else if (i11 == R.drawable.abc_switch_thumb_material) {
                colorStateListR = k(context);
            } else if (i11 == R.drawable.abc_btn_default_mtrl_shape) {
                colorStateListR = i(context);
            } else if (i11 == R.drawable.abc_btn_borderless_material) {
                colorStateListR = e(context);
            } else if (i11 == R.drawable.abc_btn_colored_material) {
                colorStateListR = h(context);
            } else if (i11 == R.drawable.abc_spinner_mtrl_am_alpha || i11 == R.drawable.abc_spinner_textfield_background_material) {
                colorStateListR = d.b(context, R.color.abc_tint_spinner);
            } else if (c(f76085m, i11)) {
                colorStateListR = e.g(context, R.attr.colorControlNormal);
            } else if (c(f76088p, i11)) {
                colorStateListR = d.b(context, R.color.abc_tint_default);
            } else if (c(f76089q, i11)) {
                colorStateListR = d.b(context, R.color.abc_tint_btn_checkable);
            } else if (i11 == R.drawable.abc_seekbar_thumb_material) {
                colorStateListR = d.b(context, R.color.abc_tint_seek_thumb);
            }
            if (colorStateListR != null) {
                b(context, i11, colorStateListR);
            }
        }
        return colorStateListR;
    }

    private static void t(@NonNull b bVar) {
    }
}
