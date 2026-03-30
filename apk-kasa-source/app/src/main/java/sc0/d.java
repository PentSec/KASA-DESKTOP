package sc0;

import android.graphics.Color;
import android.opengl.GLES20;
import android.opengl.GLES30;
import com.tplink.libtpappcommonmedia.bean.detect.DetectRect;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: GLRectProgram.java */
/* JADX INFO: loaded from: classes6.dex */
public class d implements qc0.c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float[] f88869u = {-1.0f, 1.0f, 0.0f, 0.0f, -1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f88870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f88871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f88872c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f88875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f88876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f88877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f88878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f88879j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f88880k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f88881l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f88882m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f88883n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f88884o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f88885p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f88886q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f88873d = new int[1];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f88874e = new int[1];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f88887r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f88888s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Object f88889t = new Object();

    public d() {
        int iC = tc0.c.c(qc0.d.e(), qc0.d.c());
        this.f88870a = iC;
        this.f88871b = GLES20.glGetAttribLocation(iC, "a_position");
        this.f88872c = GLES20.glGetUniformLocation(this.f88870a, "u_MVPMatrix");
        g();
        tc0.c.b();
        d();
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
    }

    private void d() {
        GLES30.glGenVertexArrays(1, this.f88873d, 0);
        GLES20.glGenBuffers(1, this.f88874e, 0);
        GLES30.glBindVertexArray(this.f88873d[0]);
        GLES20.glBindBuffer(34962, this.f88874e[0]);
        float[] fArr = f88869u;
        GLES20.glBufferData(34962, fArr.length * 4, tc0.c.e(fArr), 35048);
        GLES20.glEnableVertexAttribArray(this.f88871b);
        GLES20.glVertexAttribPointer(this.f88871b, 4, 5126, false, 16, 0);
        GLES20.glBindBuffer(34962, 0);
        GLES30.glBindVertexArray(0);
    }

    private void f(DetectRect detectRect) {
        int i11;
        float f11 = detectRect.pixelOfWidth * 1.0f;
        float f12 = detectRect.pixelOfHeight * 1.0f;
        int i12 = detectRect.f68041x;
        int i13 = detectRect.f68042y;
        int i14 = detectRect.width;
        int i15 = detectRect.height;
        int i16 = detectRect.color;
        int i17 = detectRect.pixels;
        GLES20.glUniform1i(this.f88875f, 1);
        GLES20.glUniform1f(this.f88876g, i12 / f11);
        GLES20.glUniform1f(this.f88877h, i13 / f12);
        GLES20.glUniform1f(this.f88878i, i14 / f11);
        GLES20.glUniform1f(this.f88879j, i15 / f12);
        GLES20.glUniform4f(this.f88880k, Color.red(i16) / 255.0f, Color.green(i16) / 255.0f, Color.blue(i16) / 255.0f, 1.0f);
        float f13 = i17;
        GLES20.glUniform1f(this.f88881l, f13 / f12);
        GLES20.glUniform1f(this.f88882m, f13 / f11);
        if (this.f88887r) {
            i11 = 0;
            if (p40.d.i().g(detectRect.type.getLabel(), i12, i13, i14, i15, i17, detectRect.pixelOfWidth, detectRect.pixelOfHeight, detectRect.pixelOfHeight / 720.0f) != null) {
                GLES20.glUniform1f(this.f88883n, r3[0] / f11);
                GLES20.glUniform1f(this.f88884o, r3[1] / f12);
                GLES20.glUniform1f(this.f88885p, r3[2] / f11);
                GLES20.glUniform1f(this.f88886q, r3[3] / f12);
            } else {
                GLES20.glUniform1f(this.f88883n, 0.0f);
                GLES20.glUniform1f(this.f88884o, 0.0f);
                GLES20.glUniform1f(this.f88885p, 0.0f);
                GLES20.glUniform1f(this.f88886q, 0.0f);
            }
        } else {
            i11 = 0;
            GLES20.glUniform1f(this.f88883n, 0.0f);
            GLES20.glUniform1f(this.f88884o, 0.0f);
            GLES20.glUniform1f(this.f88885p, 0.0f);
            GLES20.glUniform1f(this.f88886q, 0.0f);
        }
        GLES20.glDrawArrays(4, i11, 6);
        tc0.c.b();
    }

    private void g() {
        this.f88875f = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.enable");
        this.f88876g = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.area.minX");
        this.f88877h = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.area.minY");
        this.f88878i = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.area.width");
        this.f88879j = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.area.height");
        this.f88880k = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.color");
        this.f88881l = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.horizontalLineWidth");
        this.f88882m = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.verticalLineWidth");
        this.f88883n = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.label.minX");
        this.f88884o = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.label.minY");
        this.f88885p = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.label.width");
        this.f88886q = GLES20.glGetUniformLocation(this.f88870a, "detectRegion.label.height");
    }

    private void h() {
        GLES20.glDeleteBuffers(1, this.f88874e, 0);
        GLES30.glDeleteVertexArrays(1, this.f88873d, 0);
    }

    @Override // qc0.c
    public void a() {
        synchronized (this.f88889t) {
            if (this.f88888s) {
                return;
            }
            h();
            this.f88888s = true;
        }
    }

    @Override // qc0.c
    public void b(float[] mvpMatrix, List<DetectRect> rectList) {
        e(mvpMatrix, rectList, false);
    }

    @Override // qc0.c
    public void c(boolean textLabel) {
        this.f88887r = textLabel;
    }

    public void e(float[] mvpMatrix, List<DetectRect> rectList, boolean clear) {
        if (clear) {
            GLES20.glClear(16384);
        }
        GLES20.glUseProgram(this.f88870a);
        tc0.c.b();
        GLES20.glPixelStorei(3317, 1);
        GLES20.glUniformMatrix4fv(this.f88872c, 1, false, mvpMatrix, 0);
        GLES30.glBindVertexArray(this.f88873d[0]);
        tc0.c.b();
        Iterator<DetectRect> it = rectList.iterator();
        while (it.hasNext()) {
            f(it.next());
        }
        GLES30.glBindVertexArray(0);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        synchronized (this.f88889t) {
            if (this.f88888s) {
                return;
            }
            h();
            this.f88888s = true;
        }
    }
}
