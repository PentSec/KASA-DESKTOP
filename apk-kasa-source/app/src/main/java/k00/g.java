package k00;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import androidx.work.Data;
import com.google.android.exoplayer2.util.m;
import com.google.android.exoplayer2.video.VideoDecoderOutputBuffer;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: GLFrameRenderer.java */
/* JADX INFO: loaded from: classes6.dex */
public class g implements GLSurfaceView.Renderer {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float[] f80431p = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float[] f80432q = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final float[] f80433r = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String[] f80434s = {"y_tex", "u_tex", "v_tex"};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final FloatBuffer f80435v = m.f(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GLSurfaceView f80436a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f80440e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f80442g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private VideoDecoderOutputBuffer f80445o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f80437b = new int[3];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference<VideoDecoderOutputBuffer> f80438c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FloatBuffer[] f80439d = new FloatBuffer[3];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f80441f = new int[3];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f80443i = new int[3];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f80444k = new int[3];

    public g(GLSurfaceView gLSurfaceView) {
        this.f80436a = gLSurfaceView;
        for (int i11 = 0; i11 < 3; i11++) {
            int[] iArr = this.f80443i;
            this.f80444k[i11] = -1;
            iArr[i11] = -1;
        }
    }

    private void b() {
        GLES20.glGenTextures(3, this.f80437b, 0);
        for (int i11 = 0; i11 < 3; i11++) {
            GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f80440e, f80434s[i11]), i11);
            GLES20.glActiveTexture(33984 + i11);
            GLES20.glBindTexture(3553, this.f80437b[i11]);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
        }
        m.b();
    }

    public void a(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        VideoDecoderOutputBuffer andSet = this.f80438c.getAndSet(videoDecoderOutputBuffer);
        if (andSet != null) {
            andSet.release();
        }
        this.f80436a.requestRender();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        VideoDecoderOutputBuffer andSet = this.f80438c.getAndSet(null);
        if (andSet == null && this.f80445o == null) {
            return;
        }
        if (andSet != null) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.f80445o;
            if (videoDecoderOutputBuffer != null) {
                videoDecoderOutputBuffer.release();
            }
            this.f80445o = andSet;
        }
        VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = this.f80445o;
        if (videoDecoderOutputBuffer2.yuvStrides == null || videoDecoderOutputBuffer2.yuvPlanes == null) {
            return;
        }
        float[] fArr = f80432q;
        int i11 = videoDecoderOutputBuffer2.colorspace;
        if (i11 == 1) {
            fArr = f80431p;
        } else if (i11 == 3) {
            fArr = f80433r;
        }
        GLES20.glUniformMatrix3fv(this.f80442g, 1, false, fArr, 0);
        int[] iArr = videoDecoderOutputBuffer2.yuvStrides;
        ByteBuffer[] byteBufferArr = videoDecoderOutputBuffer2.yuvPlanes;
        int i12 = 0;
        while (i12 < 3) {
            int i13 = i12 == 0 ? videoDecoderOutputBuffer2.height : (videoDecoderOutputBuffer2.height + 1) / 2;
            GLES20.glActiveTexture(33984 + i12);
            GLES20.glBindTexture(3553, this.f80437b[i12]);
            GLES20.glPixelStorei(3317, 1);
            GLES20.glTexImage2D(3553, 0, 6409, iArr[i12], i13, 0, 6409, 5121, byteBufferArr[i12]);
            i12++;
        }
        int i14 = videoDecoderOutputBuffer2.width;
        int i15 = (i14 + 1) / 2;
        int[] iArr2 = {i14, i15, i15};
        for (int i16 = 0; i16 < 3; i16++) {
            if (this.f80443i[i16] != iArr2[i16] || this.f80444k[i16] != iArr[i16]) {
                com.google.android.exoplayer2.util.a.g(iArr[i16] != 0);
                float f11 = iArr2[i16] / iArr[i16];
                this.f80439d[i16] = m.f(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f11, 0.0f, f11, 1.0f});
                GLES20.glVertexAttribPointer(this.f80441f[i16], 2, 5126, false, 0, (Buffer) this.f80439d[i16]);
                this.f80443i[i16] = iArr2[i16];
                this.f80444k[i16] = iArr[i16];
            }
        }
        GLES20.glClear(16384);
        GLES20.glDrawArrays(5, 0, 4);
        m.b();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i11, int i12) {
        GLES20.glViewport(0, 0, i11, i12);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int iC = m.c("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
        this.f80440e = iC;
        GLES20.glUseProgram(iC);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f80440e, "in_pos");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) f80435v);
        this.f80441f[0] = GLES20.glGetAttribLocation(this.f80440e, "in_tc_y");
        GLES20.glEnableVertexAttribArray(this.f80441f[0]);
        this.f80441f[1] = GLES20.glGetAttribLocation(this.f80440e, "in_tc_u");
        GLES20.glEnableVertexAttribArray(this.f80441f[1]);
        this.f80441f[2] = GLES20.glGetAttribLocation(this.f80440e, "in_tc_v");
        GLES20.glEnableVertexAttribArray(this.f80441f[2]);
        m.b();
        this.f80442g = GLES20.glGetUniformLocation(this.f80440e, "mColorConversion");
        m.b();
        b();
        m.b();
    }
}
