package h;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import i.h;
import java.util.HashMap;
import java.util.Map;
import n.f;

/* JADX INFO: compiled from: FontAssetManager.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AssetManager f76805d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h<String> f76802a = new h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<h<String>, Typeface> f76803b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Typeface> f76804c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f76806e = ".ttf";

    public a(Drawable.Callback callback, @Nullable com.airbnb.lottie.b bVar) {
        if (callback instanceof View) {
            this.f76805d = ((View) callback).getContext().getAssets();
        } else {
            f.c("LottieDrawable must be inside of a view for images to work.");
            this.f76805d = null;
        }
    }

    private Typeface a(String str) {
        Typeface typeface = this.f76804c.get(str);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f76805d, "fonts/" + str + this.f76806e);
        this.f76804c.put(str, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    private Typeface d(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i11 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i11 ? typeface : Typeface.create(typeface, i11);
    }

    public Typeface b(String str, String str2) {
        this.f76802a.b(str, str2);
        Typeface typeface = this.f76803b.get(this.f76802a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceD = d(a(str), str2);
        this.f76803b.put(this.f76802a, typefaceD);
        return typefaceD;
    }

    public void c(@Nullable com.airbnb.lottie.b bVar) {
    }
}
