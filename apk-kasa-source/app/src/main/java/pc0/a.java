package pc0;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: BaseGLRenderer.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements GLSurfaceView.Renderer {
    protected int A;
    protected c B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f86429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f86430b;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f86439p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f86440q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f86431c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f86432d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f86433e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f86434f = 1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected float f86435g = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected float f86436i = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f86437k = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f86438o = 0.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected int f86441r = 16;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected int f86442s = 9;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f86443v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f86444w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float[] f86445x = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float[] f86446y = new float[16];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float[] f86447z = new float[16];

    private void i() {
        Matrix.setIdentityM(this.f86445x, 0);
        int i11 = this.f86439p;
        int i12 = this.f86442s;
        int i13 = i11 * i12;
        int i14 = this.f86440q;
        int i15 = this.f86441r;
        if (i13 >= i14 * i15) {
            this.f86435g = (i14 * i15) / (i11 * i12);
            this.f86436i = 1.0f;
        } else {
            this.f86435g = 1.0f;
            this.f86436i = (i11 * i12) / (i14 * i15);
        }
        if (this.f86443v && Math.abs(this.f86437k) > f()) {
            this.f86437k = this.f86437k > 0.0f ? f() : -f();
        }
        if (this.f86444w && Math.abs(this.f86438o) > c()) {
            this.f86438o = this.f86438o > 0.0f ? c() : -c();
        }
        Matrix.translateM(this.f86445x, 0, this.f86437k, this.f86438o, 0.0f);
        Matrix.scaleM(this.f86445x, 0, this.f86435g, this.f86436i, 1.0f);
        float[] fArr = this.f86445x;
        float f11 = this.f86434f;
        Matrix.scaleM(fArr, 0, f11, f11, 0.0f);
    }

    protected abstract void a();

    public void b(String prefix) {
        this.f86430b = true;
        this.f86432d = prefix;
        a();
    }

    public float c() {
        float fD = (this.f86434f - 1.0f) - ((1.0f - d()) * this.f86434f);
        if (fD < 0.0f) {
            return 0.0f;
        }
        return fD;
    }

    public float d() {
        return this.f86436i;
    }

    protected float[] e() {
        float[] fArr = new float[16];
        Matrix.multiplyMM(fArr, 0, this.f86447z, 0, this.f86445x, 0);
        Matrix.multiplyMM(fArr, 0, this.f86446y, 0, fArr, 0);
        return fArr;
    }

    public float f() {
        float fG = (this.f86434f - 1.0f) - ((1.0f - g()) * this.f86434f);
        if (fG < 0.0f) {
            return 0.0f;
        }
        return fG;
    }

    public float g() {
        return this.f86435g;
    }

    public void h() {
        j(1.0f);
    }

    public void j(float scale) {
        this.f86434f = scale;
        this.f86437k = 0.0f;
        this.f86438o = 0.0f;
        i();
    }

    public void k(b onSnapshotListener) {
        this.f86429a = onSnapshotListener;
    }

    public abstract void l(YUVBuffer outputBuffer);

    public void m(c yuvBufferConsumedListener) {
        this.B = yuvBufferConsumedListener;
    }

    public void n(String prefix) {
        this.f86431c = true;
        this.f86432d = prefix;
        a();
    }

    public void o(String prefix, boolean tmp) {
        this.f86431c = true;
        this.f86432d = prefix;
        this.f86433e = tmp;
        a();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl2, int width, int height) {
        if (this.f86439p != width && this.f86440q != height) {
            int i11 = this.f86442s;
            int i12 = width * i11;
            int i13 = this.f86441r;
            this.f86443v = i12 > height * i13;
            this.f86444w = i11 * width < height * i13;
        }
        this.f86439p = width;
        this.f86440q = height;
        GLES20.glViewport(0, 0, width, height);
        Matrix.frustumM(this.f86446y, 0, -1.0f, 1.0f, -1.0f, 1.0f, 80.0f, 90.0f);
        Matrix.setLookAtM(this.f86447z, 0, 0.0f, 0.0f, 80.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        i();
    }

    public void p(float transX, float transY) {
        this.f86437k = transX;
        this.f86438o = transY;
        i();
    }

    public void q(int frameWidth, int frameHeight) {
        if (frameWidth <= 0 || frameHeight <= 0) {
            return;
        }
        this.f86441r = frameWidth;
        this.f86442s = frameHeight;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl2, EGLConfig config) {
    }
}
