package fl0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.annotation.AnyRes;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.content.res.AppCompatResources;

/* JADX INFO: compiled from: SkinCompatResources.java */
/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile d f76097e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f76098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f76099b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f76100c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f76101d = true;

    private d() {
    }

    public static int a(Context context, int i11) {
        return e().f(context, i11);
    }

    public static ColorStateList b(Context context, int i11) {
        return e().g(context, i11);
    }

    public static Drawable c(Context context, int i11) {
        return e().h(context, i11);
    }

    public static Drawable d(Context context, int i11) {
        return e().i(context, i11);
    }

    public static d e() {
        if (f76097e == null) {
            synchronized (d.class) {
                if (f76097e == null) {
                    f76097e = new d();
                }
            }
        }
        return f76097e;
    }

    private int f(Context context, int i11) {
        int iL;
        ColorStateList colorStateListH;
        return (f.d().k() || (colorStateListH = f.d().h(i11)) == null) ? (this.f76101d || (iL = l(context, i11)) == 0) ? context.getResources().getColor(i11) : this.f76098a.getColor(iL) : colorStateListH.getDefaultColor();
    }

    private ColorStateList g(Context context, int i11) {
        int iL;
        ColorStateList colorStateListH;
        return (f.d().k() || (colorStateListH = f.d().h(i11)) == null) ? (this.f76101d || (iL = l(context, i11)) == 0) ? context.getResources().getColorStateList(i11) : this.f76098a.getColorStateList(iL) : colorStateListH;
    }

    private Drawable h(Context context, int i11) {
        int iL;
        Drawable drawableI;
        ColorStateList colorStateListH;
        return (f.d().k() || (colorStateListH = f.d().h(i11)) == null) ? (f.d().l() || (drawableI = f.d().i(i11)) == null) ? (this.f76101d || (iL = l(context, i11)) == 0) ? context.getResources().getDrawable(i11) : this.f76098a.getDrawable(iL) : drawableI : new ColorDrawable(colorStateListH.getDefaultColor());
    }

    private Drawable i(Context context, int i11) {
        Drawable drawableI;
        ColorStateList colorStateListH;
        if (!AppCompatDelegate.isCompatVectorFromResourcesEnabled()) {
            return h(context, i11);
        }
        if (!this.f76101d) {
            try {
                return b.l().n(context, i11);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return (f.d().k() || (colorStateListH = f.d().h(i11)) == null) ? (f.d().l() || (drawableI = f.d().i(i11)) == null) ? AppCompatResources.getDrawable(context, i11) : drawableI : new ColorDrawable(colorStateListH.getDefaultColor());
    }

    private void j(Context context, @AnyRes int i11, TypedValue typedValue, boolean z11) {
        int iL;
        if (this.f76101d || (iL = l(context, i11)) == 0) {
            context.getResources().getValue(i11, typedValue, z11);
        } else {
            this.f76098a.getValue(iL, typedValue, z11);
        }
    }

    private XmlResourceParser k(Context context, int i11) {
        int iL;
        return (this.f76101d || (iL = l(context, i11)) == 0) ? context.getResources().getXml(i11) : this.f76098a.getXml(iL);
    }

    private int l(Context context, int i11) {
        try {
            return this.f76098a.getIdentifier(TextUtils.isEmpty(null) ? context.getResources().getResourceEntryName(i11) : null, context.getResources().getResourceTypeName(i11), this.f76099b);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static void m(Context context, @AnyRes int i11, TypedValue typedValue, boolean z11) {
        e().j(context, i11, typedValue, z11);
    }

    public static XmlResourceParser n(Context context, int i11) {
        return e().k(context, i11);
    }

    public boolean o() {
        return this.f76101d;
    }
}
