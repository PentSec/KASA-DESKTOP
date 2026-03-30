package fl0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.json.JSONException;

/* JADX INFO: compiled from: SkinCompatUserThemeManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static f f76121i = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f76125d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f76129h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, a> f76122a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f76123b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakHashMap<Integer, WeakReference<ColorStateList>> f76124c = new WeakHashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, String> f76126e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f76127f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final WeakHashMap<Integer, WeakReference<Drawable>> f76128g = new WeakHashMap<>();

    private f() {
        try {
            n();
        } catch (JSONException e11) {
            this.f76122a.clear();
            this.f76126e.clear();
            if (hl0.c.f77465a) {
                hl0.c.a("SkinCompatUserThemeManager", "startLoadFromSharedPreferences error: " + e11);
            }
        }
    }

    private void a(@ColorRes int i11, ColorStateList colorStateList) {
        if (colorStateList != null) {
            synchronized (this.f76123b) {
                this.f76124c.put(Integer.valueOf(i11), new WeakReference<>(colorStateList));
            }
        }
    }

    private void b(@DrawableRes int i11, Drawable drawable) {
        if (drawable != null) {
            synchronized (this.f76127f) {
                this.f76128g.put(Integer.valueOf(i11), new WeakReference<>(drawable));
            }
        }
    }

    private static boolean c(String str) {
        boolean z11 = !TextUtils.isEmpty(str) && new File(str).exists();
        if (hl0.c.f77465a && !z11) {
            hl0.c.a("SkinCompatUserThemeManager", "Invalid drawable path : " + str);
        }
        return z11;
    }

    public static f d() {
        return f76121i;
    }

    private ColorStateList e(@ColorRes int i11) {
        synchronized (this.f76123b) {
            WeakReference<ColorStateList> weakReference = this.f76124c.get(Integer.valueOf(i11));
            if (weakReference != null) {
                ColorStateList colorStateList = weakReference.get();
                if (colorStateList != null) {
                    return colorStateList;
                }
                this.f76124c.remove(Integer.valueOf(i11));
            }
            return null;
        }
    }

    private Drawable f(@DrawableRes int i11) {
        synchronized (this.f76127f) {
            WeakReference<Drawable> weakReference = this.f76128g.get(Integer.valueOf(i11));
            if (weakReference != null) {
                Drawable drawable = weakReference.get();
                if (drawable != null) {
                    return drawable;
                }
                this.f76128g.remove(Integer.valueOf(i11));
            }
            return null;
        }
    }

    private String j(int i11, String str) {
        dl0.e.a();
        throw null;
    }

    private void n() throws JSONException {
        hl0.b.a();
        throw null;
    }

    public a g(String str) {
        return this.f76122a.get(str);
    }

    public ColorStateList h(@ColorRes int i11) {
        a aVar;
        ColorStateList colorStateListE = e(i11);
        if (colorStateListE == null) {
            String strJ = j(i11, "color");
            if (!TextUtils.isEmpty(strJ) && (aVar = this.f76122a.get(strJ)) != null && (colorStateListE = aVar.c()) != null) {
                a(i11, colorStateListE);
            }
        }
        return colorStateListE;
    }

    public Drawable i(@DrawableRes int i11) {
        Drawable drawableF = f(i11);
        if (drawableF == null) {
            String strJ = j(i11, "drawable");
            if (!TextUtils.isEmpty(strJ)) {
                String str = this.f76126e.get(strJ);
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit = str.split(SSLClient.COLON);
                    String str2 = strArrSplit[0];
                    int iIntValue = strArrSplit.length == 2 ? Integer.valueOf(strArrSplit[1]).intValue() : 0;
                    if (c(str2)) {
                        if (iIntValue == 0) {
                            drawableF = Drawable.createFromPath(str2);
                        } else {
                            Matrix matrix = new Matrix();
                            matrix.postRotate(iIntValue);
                            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str2);
                            drawableF = new BitmapDrawable((Resources) null, Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true));
                        }
                        if (drawableF != null) {
                            b(i11, drawableF);
                        }
                    }
                }
            }
        }
        return drawableF;
    }

    boolean k() {
        return this.f76125d;
    }

    boolean l() {
        return this.f76129h;
    }

    void m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f76122a.remove(str);
        this.f76125d = this.f76122a.isEmpty();
    }
}
