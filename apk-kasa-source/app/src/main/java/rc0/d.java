package rc0;

import android.graphics.Color;
import android.opengl.GLES20;
import com.tplink.libtpappcommonmedia.bean.detect.DetectRect;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: GL20RectProgram.java */
/* JADX INFO: loaded from: classes6.dex */
public class d implements qc0.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float[] f87951t = {-1.0f, 1.0f, 0.0f, 0.0f, -1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f87952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f87953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f87954c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f87956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f87957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f87958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f87959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f87960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f87961j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f87962k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f87963l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f87964m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f87965n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f87966o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f87967p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f87955d = new int[1];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f87968q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f87969r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f87970s = new Object();

    public d() {
        int iC = tc0.c.c(qc0.d.e(), qc0.d.c());
        this.f87952a = iC;
        this.f87953b = GLES20.glGetAttribLocation(iC, "a_position");
        this.f87954c = GLES20.glGetUniformLocation(this.f87952a, "u_MVPMatrix");
        g();
        tc0.c.b();
        d();
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
    }

    private void d() {
        GLES20.glGenBuffers(1, this.f87955d, 0);
        GLES20.glBindBuffer(34962, this.f87955d[0]);
        float[] fArr = f87951t;
        GLES20.glBufferData(34962, fArr.length * 4, tc0.c.e(fArr), 35048);
        GLES20.glEnableVertexAttribArray(this.f87953b);
        GLES20.glVertexAttribPointer(this.f87953b, 4, 5126, false, 16, 0);
        GLES20.glBindBuffer(34962, 0);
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
        GLES20.glUniform1i(this.f87956e, 1);
        GLES20.glUniform1f(this.f87957f, i12 / f11);
        GLES20.glUniform1f(this.f87958g, i13 / f12);
        GLES20.glUniform1f(this.f87959h, i14 / f11);
        GLES20.glUniform1f(this.f87960i, i15 / f12);
        GLES20.glUniform4f(this.f87961j, Color.red(i16) / 255.0f, Color.green(i16) / 255.0f, Color.blue(i16) / 255.0f, 1.0f);
        float f13 = i17;
        GLES20.glUniform1f(this.f87962k, f13 / f12);
        GLES20.glUniform1f(this.f87963l, f13 / f11);
        if (this.f87968q) {
            i11 = 0;
            if (p40.d.i().g(detectRect.type.getLabel(), i12, i13, i14, i15, i17, detectRect.pixelOfWidth, detectRect.pixelOfHeight, detectRect.pixelOfHeight / 720.0f) != null) {
                GLES20.glUniform1f(this.f87964m, r3[0] / f11);
                GLES20.glUniform1f(this.f87965n, r3[1] / f12);
                GLES20.glUniform1f(this.f87966o, r3[2] / f11);
                GLES20.glUniform1f(this.f87967p, r3[3] / f12);
            } else {
                GLES20.glUniform1f(this.f87964m, 0.0f);
                GLES20.glUniform1f(this.f87965n, 0.0f);
                GLES20.glUniform1f(this.f87966o, 0.0f);
                GLES20.glUniform1f(this.f87967p, 0.0f);
            }
        } else {
            i11 = 0;
            GLES20.glUniform1f(this.f87964m, 0.0f);
            GLES20.glUniform1f(this.f87965n, 0.0f);
            GLES20.glUniform1f(this.f87966o, 0.0f);
            GLES20.glUniform1f(this.f87967p, 0.0f);
        }
        GLES20.glDrawArrays(4, i11, 6);
        tc0.c.b();
    }

    private void g() {
        this.f87956e = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.enable");
        this.f87957f = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.area.minX");
        this.f87958g = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.area.minY");
        this.f87959h = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.area.width");
        this.f87960i = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.area.height");
        this.f87961j = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.color");
        this.f87962k = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.horizontalLineWidth");
        this.f87963l = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.verticalLineWidth");
        this.f87964m = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.label.minX");
        this.f87965n = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.label.minY");
        this.f87966o = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.label.width");
        this.f87967p = GLES20.glGetUniformLocation(this.f87952a, "detectRegion.label.height");
    }

    private void h() {
        GLES20.glDeleteBuffers(1, this.f87955d, 0);
    }

    @Override // qc0.c
    public void a() {
        synchronized (this.f87970s) {
            if (this.f87969r) {
                return;
            }
            h();
            this.f87969r = true;
        }
    }

    @Override // qc0.c
    public void b(float[] mvpMatrix, List<DetectRect> rectList) {
        e(mvpMatrix, rectList, false);
    }

    @Override // qc0.c
    public void c(boolean textLabel) {
        this.f87968q = textLabel;
    }

    public void e(float[] mvpMatrix, List<DetectRect> rectList, boolean clear) {
        if (clear) {
            GLES20.glClear(16384);
        }
        GLES20.glUseProgram(this.f87952a);
        tc0.c.b();
        GLES20.glPixelStorei(3317, 1);
        GLES20.glUniformMatrix4fv(this.f87954c, 1, false, mvpMatrix, 0);
        GLES20.glBindBuffer(34962, this.f87955d[0]);
        GLES20.glEnableVertexAttribArray(this.f87953b);
        GLES20.glVertexAttribPointer(this.f87953b, 4, 5126, false, 16, 0);
        tc0.c.b();
        Iterator<DetectRect> it = rectList.iterator();
        while (it.hasNext()) {
            f(it.next());
        }
        tc0.c.b();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        synchronized (this.f87970s) {
            if (this.f87969r) {
                return;
            }
            h();
            this.f87969r = true;
        }
    }
}
