package re0;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import android.view.SurfaceHolder;
import java.io.IOException;

/* JADX INFO: compiled from: CameraManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f88026k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f88027l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f88028m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static c f88029n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f88030o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f88031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f88032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Camera f88033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Rect f88034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Rect f88035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f88036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f88037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f88038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final h f88039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f88040j;

    static {
        int i11;
        try {
            i11 = Integer.parseInt(Build.VERSION.SDK);
        } catch (NumberFormatException unused) {
            i11 = 10000;
        }
        f88030o = i11;
    }

    private c(Context context) {
        this.f88031a = context;
        b bVar = new b(context);
        this.f88032b = bVar;
        boolean z11 = Integer.parseInt(Build.VERSION.SDK) > 3;
        this.f88038h = z11;
        this.f88039i = new h(bVar, z11);
        this.f88040j = new a();
    }

    public static c c() {
        return f88029n;
    }

    public static void i(Context context) {
        if (f88029n == null) {
            f88029n = new c(context);
        }
    }

    public g a(byte[] bArr, int i11, int i12) {
        Rect rectG = g();
        int iE = this.f88032b.e();
        String strF = this.f88032b.f();
        if (iE == 16 || iE == 17) {
            return new g(bArr, i11, i12, rectG.left, rectG.top, rectG.width(), rectG.height());
        }
        if ("yuv420p".equals(strF)) {
            return new g(bArr, i11, i12, rectG.left, rectG.top, rectG.width(), rectG.height());
        }
        throw new IllegalArgumentException("Unsupported picture format: " + iE + '/' + strF);
    }

    public void b() {
        if (this.f88033c != null) {
            d.a();
            this.f88033c.release();
            this.f88033c = null;
        }
    }

    public a d() {
        return this.f88040j;
    }

    public Camera e() {
        return this.f88033c;
    }

    public Rect f() {
        try {
            Point pointG = this.f88032b.g();
            if (this.f88033c == null) {
                return null;
            }
            int i11 = (pointG.x - f88026k) / 2;
            int i12 = f88028m;
            if (i12 == -1) {
                i12 = (pointG.y - f88027l) / 2;
            }
            Rect rect = new Rect(i11, i12, f88026k + i11, f88027l + i12);
            this.f88034d = rect;
            return rect;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public Rect g() {
        if (this.f88035e == null) {
            Rect rect = new Rect(f());
            Point pointC = this.f88032b.c();
            Point pointG = this.f88032b.g();
            int i11 = rect.left;
            int i12 = pointC.y;
            int i13 = pointG.x;
            rect.left = (i11 * i12) / i13;
            rect.right = (rect.right * i12) / i13;
            int i14 = rect.top;
            int i15 = pointC.x;
            int i16 = pointG.y;
            rect.top = (i14 * i15) / i16;
            rect.bottom = (rect.bottom * i15) / i16;
            this.f88035e = rect;
        }
        return this.f88035e;
    }

    public h h() {
        return this.f88039i;
    }

    public boolean j() {
        return this.f88037g;
    }

    public boolean k() {
        return this.f88038h;
    }

    public void l(SurfaceHolder surfaceHolder) throws IOException {
        if (this.f88033c == null) {
            Camera cameraOpen = Camera.open();
            this.f88033c = cameraOpen;
            if (cameraOpen == null) {
                throw new IOException();
            }
            cameraOpen.setPreviewDisplay(surfaceHolder);
            if (!this.f88036f) {
                this.f88036f = true;
                this.f88032b.h(this.f88033c);
            }
            this.f88032b.i(this.f88033c);
            d.a();
        }
    }

    public void m(Handler handler, int i11) {
        if (this.f88033c == null || !this.f88037g) {
            return;
        }
        this.f88040j.a(handler, i11);
        this.f88033c.autoFocus(this.f88040j);
    }

    public void n(Handler handler, int i11) {
        if (this.f88033c == null || !this.f88037g) {
            return;
        }
        this.f88039i.a(handler, i11);
        if (this.f88038h) {
            this.f88033c.setOneShotPreviewCallback(this.f88039i);
        } else {
            this.f88033c.setPreviewCallback(this.f88039i);
        }
    }

    public void o(boolean z11) {
        this.f88037g = z11;
    }

    public void p() {
        Camera camera = this.f88033c;
        if (camera == null || this.f88037g) {
            return;
        }
        camera.startPreview();
        this.f88037g = true;
    }

    public void q() {
        Camera camera = this.f88033c;
        if (camera == null || !this.f88037g) {
            return;
        }
        if (!this.f88038h) {
            camera.setPreviewCallback(null);
        }
        this.f88033c.stopPreview();
        this.f88039i.a(null, 0);
        this.f88040j.a(null, 0);
        this.f88037g = false;
    }
}
