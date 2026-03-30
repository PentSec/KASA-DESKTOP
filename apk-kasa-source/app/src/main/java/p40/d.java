package p40;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import com.tplink.libtpappcommonmedia.freetype.FreeTypeWrapper;
import com.tplink.libtpappcommonmedia.freetype.GlyphBaseBean;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: GlyphManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FreeTypeWrapper f86249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f86250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, GlyphBaseBean> f86251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicBoolean f86252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AtomicBoolean f86253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicReference<String> f86254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f86256h;

    /* JADX INFO: compiled from: GlyphManager.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f86257a = new d();
    }

    private void c(final Context context) {
        if (new File(k(context)).exists()) {
            this.f86254f.set(k(context));
        } else {
            new Thread(new Runnable() { // from class: p40.b
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f86246a.o(context);
                }
            }, "check-ttf").start();
        }
    }

    private int d(int dpValue, Context context) {
        return (int) TypedValue.applyDimension(1, dpValue, context.getResources().getDisplayMetrics());
    }

    private String e(Context context) {
        File externalFilesDir = context.getExternalFilesDir("");
        return externalFilesDir != null ? externalFilesDir.getPath() : "";
    }

    public static d i() {
        return b.f86257a;
    }

    private String k(Context context) {
        String strE = e(context);
        if (TextUtils.isEmpty(strE)) {
            return "";
        }
        File file = new File(strE, "font");
        if (!(!file.exists() ? file.mkdir() : true)) {
            return "";
        }
        return file.getAbsolutePath() + File.separator + "Antonio-Regular.ttf";
    }

    private void l(Context context) {
        String[] strArrSplit = ((ActivityManager) context.getSystemService("activity")).getDeviceConfigurationInfo().getGlEsVersion().split("\\.");
        try {
            this.f86255g = Integer.parseInt(strArrSplit[0]);
            this.f86256h = Integer.parseInt(strArrSplit[1]);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(final Context context) throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th2;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream2;
        IOException e11;
        try {
            try {
                inputStreamOpen = context.getAssets().open("font/Roboto-Regular.ttf");
                try {
                    fileOutputStream2 = new FileOutputStream(k(context), true);
                } catch (IOException e12) {
                    fileOutputStream2 = null;
                    e11 = e12;
                } catch (Throwable th3) {
                    fileOutputStream = null;
                    th2 = th3;
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                            this.f86254f.set(k(context));
                            throw th2;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    this.f86254f.set(k(context));
                    throw th2;
                }
            } catch (IOException e14) {
                fileOutputStream2 = null;
                e11 = e14;
                inputStreamOpen = null;
            } catch (Throwable th4) {
                fileOutputStream = null;
                th2 = th4;
                inputStreamOpen = null;
            }
            try {
                byte[] bArr = new byte[512];
                for (int i11 = inputStreamOpen.read(bArr); i11 > 0; i11 = inputStreamOpen.read(bArr)) {
                    fileOutputStream2.write(bArr, 0, i11);
                    fileOutputStream2.flush();
                }
                try {
                    inputStreamOpen.close();
                    fileOutputStream2.close();
                } catch (IOException e15) {
                    e = e15;
                    e.printStackTrace();
                }
            } catch (IOException e16) {
                e11 = e16;
                e11.printStackTrace();
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e17) {
                        e = e17;
                        e.printStackTrace();
                    }
                }
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
            }
            this.f86254f.set(k(context));
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        String str = this.f86254f.get();
        if (TextUtils.isEmpty(str)) {
            this.f86252d.set(false);
            return;
        }
        if (!this.f86249a.a(str)) {
            this.f86252d.set(false);
            return;
        }
        this.f86249a.d(this.f86250b);
        for (char c11 = 'A'; c11 < 'z'; c11 = (char) (c11 + 1)) {
            GlyphBaseBean glyphBaseBeanB = this.f86249a.b(c11);
            if (glyphBaseBeanB != null) {
                this.f86251c.put(String.valueOf(c11), glyphBaseBeanB);
            }
        }
        this.f86249a.c();
        this.f86253e.set(true);
        this.f86252d.set(false);
    }

    private void q() {
        if (this.f86252d.get()) {
            return;
        }
        this.f86252d.set(true);
        new Thread(new Runnable() { // from class: p40.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f86248a.p();
            }
        }, "char-loading").start();
    }

    public GlyphBaseBean f(char character) {
        if (n()) {
            return this.f86251c.get(String.valueOf(character));
        }
        return null;
    }

    public int[] g(String label, int x11, int y11, int w11, int h11, int pixel, int pixelOfWidth, int pixelOfHeight, float ratio) {
        int i11;
        int[] iArrH = h(label);
        int i12 = iArrH[0];
        if (i12 == 0 || (i11 = iArrH[1]) == 0) {
            return null;
        }
        int[] iArr = new int[4];
        int i13 = (int) (i12 * ratio);
        int i14 = (int) (i11 * ratio);
        if ((y11 - pixel) - i14 > 0) {
            iArr[0] = x11;
            int i15 = pixel * 2;
            iArr[1] = (y11 - i14) - i15;
            iArr[2] = i13 + i15;
            iArr[3] = i14 + i15;
        } else if ((x11 - pixel) - i13 > 0) {
            int i16 = pixel * 2;
            iArr[0] = (x11 - i13) - i16;
            iArr[1] = y11;
            iArr[2] = i13 + i16;
            iArr[3] = i14 + i16;
        } else {
            int i17 = h11 + y11;
            if (i17 + pixel < pixelOfHeight) {
                iArr[0] = x11;
                iArr[1] = i17;
                int i18 = pixel * 2;
                iArr[2] = i13 + i18;
                iArr[3] = i14 + i18;
            } else {
                int i19 = w11 + x11;
                if (i19 + pixel < pixelOfWidth) {
                    iArr[0] = i19;
                    iArr[1] = y11;
                    int i21 = pixel * 2;
                    iArr[2] = i13 + i21;
                    iArr[3] = i14 + i21;
                } else {
                    iArr[0] = x11;
                    int i22 = pixel * 2;
                    iArr[1] = (y11 - i14) - i22;
                    iArr[2] = i13 + i22;
                    iArr[3] = i14 + i22;
                }
            }
        }
        return iArr;
    }

    public int[] h(String text) {
        if (!n()) {
            return new int[]{0, 0};
        }
        int i11 = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (char c11 : text.toCharArray()) {
            GlyphBaseBean glyphBaseBeanF = f(c11);
            if (glyphBaseBeanF != null) {
                i11 += glyphBaseBeanF.advanceX >> 6;
                iMax = Math.max(iMax, glyphBaseBeanF.bitmapRows - glyphBaseBeanF.bitmapTop);
                iMax2 = Math.max(iMax2, glyphBaseBeanF.bitmapTop);
            }
        }
        return new int[]{i11, iMax + iMax2};
    }

    public int j(String text) {
        if (!n()) {
            return 0;
        }
        int iMax = 0;
        for (char c11 : text.toCharArray()) {
            GlyphBaseBean glyphBaseBeanF = f(c11);
            if (glyphBaseBeanF != null) {
                iMax = Math.max(iMax, glyphBaseBeanF.bitmapRows - glyphBaseBeanF.bitmapTop);
            }
        }
        return iMax;
    }

    public void m(Context context) {
        r(d(14, context));
        l(context);
        c(context);
    }

    public boolean n() {
        boolean z11 = this.f86253e.get();
        if (!z11) {
            q();
        }
        return z11;
    }

    public void r(int pixels) {
        this.f86250b = pixels;
    }

    private d() {
        this.f86249a = new FreeTypeWrapper();
        this.f86250b = 60;
        this.f86251c = new HashMap();
        this.f86252d = new AtomicBoolean(false);
        this.f86253e = new AtomicBoolean(false);
        this.f86254f = new AtomicReference<>(null);
        this.f86255g = 2;
        this.f86256h = 0;
    }
}
