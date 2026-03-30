package sc0;

import android.opengl.GLES20;
import android.opengl.GLES30;
import androidx.work.Data;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: GLProgram.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements qc0.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f88850l = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f88851m = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f88852n = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float[] f88853o = {-1.0f, 1.0f, 0.0f, 0.0f, -1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f88855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f88856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f88857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f88858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f88859f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f88862i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f88854a = getClass().getSimpleName();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f88863j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f88864k = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f88860g = new int[1];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f88861h = new int[1];

    public a(int strides) {
        this.f88862i = strides;
        this.f88859f = new int[strides];
        c();
        v70.d.c(this.f88854a, "program: " + h());
    }

    private void c() {
        int iC = tc0.c.c(k(), g());
        this.f88855b = iC;
        GLES20.glUseProgram(iC);
        tc0.c.b();
        this.f88858e = GLES20.glGetAttribLocation(this.f88855b, "a_position");
        this.f88857d = GLES20.glGetUniformLocation(this.f88855b, "colorConversion");
        this.f88856c = GLES20.glGetUniformLocation(this.f88855b, "u_MVPMatrix");
        tc0.c.b();
        d();
        e();
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
    }

    private void d() {
        GLES20.glGenTextures(this.f88862i, this.f88859f, 0);
        for (int i11 = 0; i11 < this.f88862i; i11++) {
            GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f88855b, i()[i11]), i11);
            GLES20.glActiveTexture(33984 + i11);
            GLES20.glBindTexture(3553, this.f88859f[i11]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
        }
        tc0.c.b();
    }

    private void e() {
        GLES30.glGenVertexArrays(1, this.f88860g, 0);
        GLES20.glGenBuffers(1, this.f88861h, 0);
        GLES30.glBindVertexArray(this.f88860g[0]);
        GLES20.glBindBuffer(34962, this.f88861h[0]);
        float[] fArr = f88853o;
        GLES20.glBufferData(34962, fArr.length * 4, tc0.c.e(fArr), 35048);
        GLES20.glEnableVertexAttribArray(this.f88858e);
        GLES20.glVertexAttribPointer(this.f88858e, 4, 5126, false, 16, 0);
        GLES20.glBindBuffer(34962, 0);
        GLES30.glBindVertexArray(0);
    }

    private void f(YUVBuffer outputBuffer, float[] mvpMatrix) {
        if (outputBuffer.yuvStrides == null || outputBuffer.yuvPlanes == null) {
            return;
        }
        GLES20.glClear(16384);
        tc0.c.b();
        GLES20.glUseProgram(this.f88855b);
        tc0.c.b();
        GLES20.glUniformMatrix3fv(this.f88857d, 1, false, f88850l, 0);
        GLES20.glUniformMatrix4fv(this.f88856c, 1, false, mvpMatrix, 0);
        GLES30.glBindVertexArray(this.f88860g[0]);
        tc0.c.b();
        int[] iArr = (int[]) tc0.a.a(outputBuffer.yuvStrides);
        ByteBuffer[] byteBufferArr = (ByteBuffer[]) tc0.a.a(outputBuffer.yuvPlanes);
        for (int i11 = 0; i11 < this.f88862i; i11++) {
            int iJ = j(i11, iArr);
            int i12 = outputBuffer.height;
            if (i11 != 0) {
                i12 = (i12 + 1) / 2;
            }
            GLES20.glActiveTexture(33984 + i11);
            GLES20.glBindTexture(3553, this.f88859f[i11]);
            GLES20.glPixelStorei(3317, 1);
            GLES20.glTexImage2D(3553, 0, l()[i11], iJ, i12, 0, l()[i11], 5121, byteBufferArr[i11]);
        }
        GLES20.glDrawArrays(4, 0, 6);
        tc0.c.b();
        GLES30.glBindVertexArray(0);
        GLES20.glBindTexture(3553, 0);
    }

    private void m() {
        GLES20.glDeleteProgram(this.f88855b);
        GLES20.glDeleteBuffers(1, this.f88861h, 0);
        GLES30.glDeleteVertexArrays(1, this.f88860g, 0);
        GLES20.glDeleteTextures(this.f88862i, this.f88859f, 0);
    }

    @Override // qc0.a
    public void a() {
        synchronized (this.f88864k) {
            if (this.f88863j) {
                return;
            }
            m();
            this.f88863j = true;
        }
    }

    @Override // qc0.a
    public void b(YUVBuffer outputBuffer, float[] mvpMatrix) {
        try {
            f(outputBuffer, mvpMatrix);
        } catch (Exception e11) {
            v70.d.e("program", "drawTextures:" + e11);
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        synchronized (this.f88864k) {
            if (this.f88863j) {
                return;
            }
            m();
            this.f88863j = true;
        }
    }

    protected abstract String g();

    protected abstract String h();

    protected abstract String[] i();

    protected abstract int j(int i11, int[] yuvStrides);

    protected abstract String k();

    protected abstract int[] l();
}
