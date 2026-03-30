package rc0;

import android.graphics.Color;
import android.opengl.GLES20;
import androidx.work.Data;
import com.tplink.libtpappcommonmedia.bean.detect.DetectRect;
import com.tplink.libtpappcommonmedia.freetype.GlyphBaseBean;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GL20TextProgram.java */
/* JADX INFO: loaded from: classes6.dex */
public class e implements qc0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f87971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f87972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f87973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f87974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f87975e = new int[1];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f87976f = new int[1];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<String, p40.a> f87977g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f87978h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f87979i = new Object();

    public e() {
        c();
    }

    private void c() {
        int iC = tc0.c.c(qc0.d.e(), qc0.d.d());
        this.f87971a = iC;
        this.f87972b = GLES20.glGetAttribLocation(iC, "a_position");
        this.f87973c = GLES20.glGetUniformLocation(this.f87971a, "s_textTexture");
        this.f87974d = GLES20.glGetUniformLocation(this.f87971a, "u_MVPMatrix");
        e();
        tc0.c.b();
        g();
        tc0.c.b();
        d();
        tc0.c.b();
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
    }

    private void d() {
        GLES20.glGenTextures(1, this.f87976f, 0);
        GLES20.glBindBuffer(3553, this.f87976f[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
    }

    private void e() {
        GLES20.glGenBuffers(1, this.f87975e, 0);
        GLES20.glBindBuffer(34962, this.f87975e[0]);
        GLES20.glBufferData(34962, 96, null, 35048);
        GLES20.glEnableVertexAttribArray(this.f87972b);
        GLES20.glVertexAttribPointer(this.f87972b, 4, 5126, false, 16, 0);
        GLES20.glBindBuffer(34962, 0);
    }

    private void g() {
        GLES20.glPixelStorei(3317, 1);
        for (char c11 = 0; c11 < 128; c11 = (char) (c11 + 1)) {
            GlyphBaseBean glyphBaseBeanF = p40.d.i().f(c11);
            if (glyphBaseBeanF != null) {
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                GLES20.glBindTexture(3553, iArr[0]);
                GLES20.glTexImage2D(3553, 0, 6409, glyphBaseBeanF.bitmapWidth, glyphBaseBeanF.bitmapRows, 0, 6409, 5121, glyphBaseBeanF.buffer);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                p40.a aVar = new p40.a();
                aVar.f86242a = iArr[0];
                int[] iArr2 = aVar.f86243b;
                iArr2[0] = glyphBaseBeanF.bitmapWidth;
                iArr2[1] = glyphBaseBeanF.bitmapRows;
                int[] iArr3 = aVar.f86244c;
                iArr3[0] = glyphBaseBeanF.bitmapLeft;
                iArr3[1] = glyphBaseBeanF.bitmapTop;
                aVar.f86245d = glyphBaseBeanF.advanceX;
                this.f87977g.put(String.valueOf(c11), aVar);
            }
        }
        GLES20.glBindTexture(3553, 0);
    }

    private void h() {
        GLES20.glDeleteProgram(this.f87971a);
        GLES20.glDeleteBuffers(1, this.f87975e, 0);
        GLES20.glDeleteTextures(1, this.f87976f, 0);
        int size = this.f87977g.size();
        int[] iArr = new int[size];
        Iterator<Map.Entry<String, p40.a>> it = this.f87977g.entrySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = it.next().getValue().f86242a;
            i11++;
        }
        GLES20.glDeleteTextures(size, iArr, 0);
    }

    private void i(String text, int color, float x11, float y11, int width, int height, float scale) {
        char c11;
        GLES20.glUniform3f(GLES20.glGetUniformLocation(this.f87971a, "u_textColor"), Color.red(color) / 255.0f, Color.green(color) / 255.0f, Color.blue(color) / 255.0f);
        char c12 = 34962;
        GLES20.glBindBuffer(34962, this.f87975e[0]);
        GLES20.glEnableVertexAttribArray(this.f87972b);
        GLES20.glVertexAttribPointer(this.f87972b, 4, 5126, false, 16, 0);
        tc0.c.b();
        char[] charArray = text.toCharArray();
        int length = charArray.length;
        float f11 = x11;
        int i11 = 0;
        while (i11 < length) {
            p40.a aVar = this.f87977g.get(String.valueOf(charArray[i11]));
            if (aVar == null) {
                c11 = c12;
            } else {
                int[] iArr = aVar.f86244c;
                float f12 = width;
                float f13 = ((iArr[0] * scale) + f11) / f12;
                float f14 = height;
                float f15 = (y11 - ((r13 - iArr[1]) * scale)) / f14;
                float f16 = ((aVar.f86243b[1] * scale) / f14) + f15;
                float f17 = ((r11[0] * scale) / f12) + f13;
                float[] fArr = {f13, f16, 0.0f, 0.0f, f13, f15, 0.0f, 1.0f, f17, f15, 1.0f, 1.0f, f13, f16, 0.0f, 0.0f, f17, f15, 1.0f, 1.0f, f17, f16, 1.0f, 0.0f};
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, aVar.f86242a);
                GLES20.glUniform1i(this.f87973c, 0);
                tc0.c.b();
                c11 = 34962;
                GLES20.glBindBuffer(34962, this.f87975e[0]);
                GLES20.glBufferSubData(34962, 0, 96, tc0.c.e(fArr));
                tc0.c.b();
                GLES20.glBindBuffer(34962, 0);
                GLES20.glDrawArrays(4, 0, 6);
                f11 += (aVar.f86245d >> 6) * scale;
            }
            i11++;
            c12 = c11;
        }
        tc0.c.b();
        GLES20.glBindTexture(3553, 0);
    }

    @Override // qc0.e
    public void a() {
        synchronized (this.f87979i) {
            if (this.f87978h) {
                return;
            }
            h();
            this.f87978h = true;
        }
    }

    @Override // qc0.e
    public void b(float[] mvpMatrix, List<DetectRect> rectList) {
        f(mvpMatrix, rectList, false);
    }

    public void f(float[] mvpMatrix, List<DetectRect> rectList, boolean clear) {
        if (clear) {
            GLES20.glClear(16384);
        }
        GLES20.glUseProgram(this.f87971a);
        tc0.c.b();
        GLES20.glPixelStorei(3317, 1);
        GLES20.glUniformMatrix4fv(this.f87974d, 1, false, mvpMatrix, 0);
        for (DetectRect detectRect : rectList) {
            String label = detectRect.type.getLabel();
            int i11 = detectRect.pixels;
            float f11 = detectRect.pixelOfHeight / 720.0f;
            if (p40.d.i().g(label, detectRect.f68041x, detectRect.f68042y, detectRect.width, detectRect.height, detectRect.pixels, detectRect.pixelOfWidth, detectRect.pixelOfHeight, f11) != null) {
                int iJ = p40.d.i().j(label);
                float f12 = (r4[0] + i11) * 1.0f;
                float f13 = (((r4[1] + r4[3]) + i11) - iJ) * 1.0f;
                i(label, -1, ((int) ((f12 / r12) * (r12 * 2))) - r12, r7 - ((int) ((f13 / r7) * (r7 * 2))), detectRect.pixelOfWidth, detectRect.pixelOfHeight, f11 * 2.0f);
            }
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        synchronized (this.f87979i) {
            if (this.f87978h) {
                return;
            }
            h();
            this.f87978h = true;
        }
    }
}
