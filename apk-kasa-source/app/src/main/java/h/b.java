package h;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.airbnb.lottie.c;
import com.airbnb.lottie.h;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import n.f;
import n.j;

/* JADX INFO: compiled from: ImageAssetManager.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f76807d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f76808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f76809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, h> f76810c;

    public b(Drawable.Callback callback, String str, c cVar, Map<String, h> map) {
        this.f76809b = str;
        if (!TextUtils.isEmpty(str)) {
            if (this.f76809b.charAt(r4.length() - 1) != '/') {
                this.f76809b += '/';
            }
        }
        if (callback instanceof View) {
            this.f76808a = ((View) callback).getContext();
            this.f76810c = map;
            d(cVar);
        } else {
            f.c("LottieDrawable must be inside of a view for images to work.");
            this.f76810c = new HashMap();
            this.f76808a = null;
        }
    }

    private Bitmap c(String str, @Nullable Bitmap bitmap) {
        synchronized (f76807d) {
            this.f76810c.get(str).f(bitmap);
        }
        return bitmap;
    }

    @Nullable
    public Bitmap a(String str) {
        h hVar = this.f76810c.get(str);
        if (hVar == null) {
            return null;
        }
        Bitmap bitmapA = hVar.a();
        if (bitmapA != null) {
            return bitmapA;
        }
        String strB = hVar.b();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = BR.playbackViewModel;
        if (strB.startsWith("data:") && strB.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strB.substring(strB.indexOf(44) + 1), 0);
                return c(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e11) {
                f.d("data URL did not have correct base64 format.", e11);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f76809b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            return c(str, j.l(BitmapFactory.decodeStream(this.f76808a.getAssets().open(this.f76809b + strB), null, options), hVar.e(), hVar.c()));
        } catch (IOException e12) {
            f.d("Unable to open asset.", e12);
            return null;
        }
    }

    public boolean b(Context context) {
        return (context == null && this.f76808a == null) || this.f76808a.equals(context);
    }

    public void d(@Nullable c cVar) {
    }
}
