package pc0;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: YUVGLRenderer.java */
/* JADX INFO: loaded from: classes6.dex */
public class e extends a {

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private static final String f86449i2 = "e";
    private YUVBuffer I;
    private int L;
    private int M;
    private boolean M1;
    private int P;
    private final Object V1;
    private int[] W;
    private int Y;
    private qc0.a Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private qc0.e f86450b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private final Runnable f86451b2;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private qc0.c f86453p0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final HandlerThread f86456x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private Handler f86457y1;
    protected final AtomicReference<YUVBuffer> H = new AtomicReference<>();
    private final ByteBuffer[] Q = new ByteBuffer[3];
    private final AtomicBoolean X = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private AtomicBoolean f86452i1 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private AtomicBoolean f86454p1 = new AtomicBoolean(true);

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private AtomicBoolean f86455v1 = new AtomicBoolean(false);

    public e(int programId) {
        HandlerThread handlerThread = new HandlerThread("CAPTURE THREAD");
        this.f86456x1 = handlerThread;
        this.M1 = false;
        this.V1 = new Object();
        this.f86451b2 = new Runnable() { // from class: pc0.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f86448a.A();
            }
        };
        this.A = programId;
        this.Z = null;
        handlerThread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        ByteBuffer[] byteBufferArr;
        synchronized (this.V1) {
            if (this.M1) {
                v70.d.e(f86449i2, "captureRunnable but releaseBuffers");
                E();
                return;
            }
            YUVBuffer yUVBuffer = this.I;
            if (yUVBuffer == null || yUVBuffer.yuvStrides == null || (byteBufferArr = yUVBuffer.yuvPlanes) == null) {
                v70.d.e(f86449i2, "outputBuffer invalid");
                E();
                return;
            }
            try {
            } catch (Exception e11) {
                v70.d.e(f86449i2, "outputBuffer copyYuvBuffer error: " + e11);
            }
            if (byteBufferArr[0].remaining() != 0 && yUVBuffer.yuvPlanes[1].remaining() != 0) {
                if (!w(yUVBuffer)) {
                    v70.d.e(f86449i2, "copyYuvBuffer error");
                    E();
                    return;
                }
                v70.d.e(f86449i2, "outputBuffer copyYuvBuffer done");
                try {
                    int i11 = this.L;
                    int i12 = this.M;
                    int i13 = this.P;
                    if (i11 > 0 && i12 > 0 && i13 > 0) {
                        String strZ = z();
                        int[] iArr = this.W;
                        if (iArr == null || iArr.length < i11 * i12) {
                            this.W = new int[i11 * i12];
                        }
                        if (!TextUtils.isEmpty(strZ)) {
                            Bitmap bitmapA = f.a(this.W, this.Q, i11, i12, i13);
                            File file = new File(strZ);
                            if (file.exists()) {
                                file.delete();
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            bitmapA.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            bitmapA.recycle();
                            if (this.f86431c) {
                                this.f86429a.g(this.A, strZ);
                            } else {
                                this.f86429a.f(this.A, strZ);
                            }
                        }
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                E();
                return;
            }
            v70.d.e(f86449i2, "outputBuffer remaining = 0");
            E();
        }
    }

    private void E() {
        this.f86430b = false;
        this.f86431c = false;
        this.f86432d = null;
        this.f86433e = false;
        this.X.set(false);
    }

    private void s(int colorFormat) {
        if (this.Z == null || colorFormat != this.Y || this.f86455v1.get()) {
            v70.d.c(f86449i2, "mColorFormat " + this.Y + " colorFormat " + colorFormat);
            this.Y = colorFormat;
            qc0.a aVar = this.Z;
            if (aVar != null) {
                aVar.a();
            }
            this.Z = x();
        }
    }

    private void t() {
        if (this.f86453p0 == null || this.f86455v1.get()) {
            qc0.c cVar = this.f86453p0;
            if (cVar != null) {
                cVar.a();
            }
            this.f86453p0 = qc0.b.d();
        }
    }

    private void u() {
        if (this.f86450b1 == null || this.f86455v1.get()) {
            qc0.e eVar = this.f86450b1;
            if (eVar != null) {
                eVar.a();
            }
            if (p40.d.i().n()) {
                this.f86450b1 = qc0.b.e();
            }
        }
    }

    private void v(ByteBuffer[] yuvPlanes, int frameFormat) {
        ByteBuffer byteBuffer = this.Q[0];
        if (byteBuffer == null || byteBuffer.capacity() < yuvPlanes[0].limit()) {
            this.Q[0] = ByteBuffer.allocate(yuvPlanes[0].limit());
        } else {
            this.Q[0].clear();
        }
        yuvPlanes[0].mark();
        this.Q[0].put(yuvPlanes[0]);
        yuvPlanes[0].reset();
        ByteBuffer byteBuffer2 = this.Q[1];
        if (byteBuffer2 == null || byteBuffer2.capacity() < yuvPlanes[1].limit()) {
            this.Q[1] = ByteBuffer.allocate(yuvPlanes[1].limit());
        } else {
            this.Q[1].clear();
        }
        yuvPlanes[1].mark();
        this.Q[1].put(yuvPlanes[1]);
        yuvPlanes[1].reset();
        if (frameFormat == 10) {
            ByteBuffer byteBuffer3 = this.Q[2];
            if (byteBuffer3 == null || byteBuffer3.capacity() < yuvPlanes[2].limit()) {
                this.Q[2] = ByteBuffer.allocate(yuvPlanes[2].limit());
            } else {
                this.Q[2].clear();
            }
            yuvPlanes[2].mark();
            this.Q[2].put(yuvPlanes[2]);
            yuvPlanes[2].reset();
        }
    }

    private boolean w(YUVBuffer outputBuffer) {
        try {
            this.L = outputBuffer.width;
            this.M = outputBuffer.height;
            int i11 = outputBuffer.frameFormat;
            this.P = i11;
            v(outputBuffer.yuvPlanes, i11);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    private qc0.a x() {
        return this.Y == 11 ? qc0.b.c() : qc0.b.b();
    }

    private void y() {
        qc0.e eVar;
        c cVar;
        YUVBuffer andSet = this.H.getAndSet(null);
        if (andSet == null && this.I == null) {
            return;
        }
        if (andSet != null) {
            YUVBuffer yUVBuffer = this.I;
            if (yUVBuffer != null && (cVar = this.B) != null) {
                cVar.p(yUVBuffer);
            }
            this.I = andSet;
        }
        YUVBuffer yUVBuffer2 = this.I;
        if (yUVBuffer2.yuvStrides == null || yUVBuffer2.yuvPlanes == null) {
            return;
        }
        int i11 = yUVBuffer2.height;
        if (i11 != this.f86442s || yUVBuffer2.width != this.f86441r) {
            this.f86442s = i11;
            this.f86441r = yUVBuffer2.width;
            h();
        }
        s(yUVBuffer2.frameFormat);
        qc0.a aVar = this.Z;
        if (aVar != null) {
            aVar.b(yUVBuffer2, e());
        }
        if (this.f86452i1.get() && !yUVBuffer2.detectRectList.isEmpty()) {
            boolean z11 = this.f86454p1.get();
            t();
            if (z11) {
                u();
            }
            qc0.c cVar2 = this.f86453p0;
            if (cVar2 != null) {
                cVar2.c(z11);
                this.f86453p0.b(e(), yUVBuffer2.detectRectList);
            }
            if (z11 && (eVar = this.f86450b1) != null) {
                eVar.b(e(), yUVBuffer2.detectRectList);
            }
        }
        this.f86455v1.set(false);
    }

    private String z() {
        if (!this.f86431c) {
            if (TextUtils.isEmpty(this.f86432d)) {
                return o40.a.c() + File.separator + System.currentTimeMillis() + ".jpg";
            }
            return o40.a.c() + File.separator + "pre_" + this.f86432d + "_" + System.currentTimeMillis() + ".jpg";
        }
        String strE = o40.a.e();
        if (this.f86433e) {
            strE = o40.a.f();
            o40.a.a(strE);
        }
        if (TextUtils.isEmpty(this.f86432d)) {
            return strE + File.separator + System.currentTimeMillis() + ".jpg";
        }
        return strE + File.separator + this.f86432d + "_" + System.currentTimeMillis() + ".jpg";
    }

    public void B() {
        synchronized (this.V1) {
            this.M1 = false;
        }
        v70.d.e(f86449i2, "onConfig");
    }

    public void C() {
        Handler handler = this.f86457y1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f86456x1.quitSafely();
    }

    public void D() {
        synchronized (this.V1) {
            this.M1 = true;
            this.H.set(null);
            this.I = null;
            qc0.a aVar = this.Z;
            if (aVar != null) {
                aVar.a();
            }
            qc0.c cVar = this.f86453p0;
            if (cVar != null) {
                cVar.a();
            }
            qc0.e eVar = this.f86450b1;
            if (eVar != null) {
                eVar.a();
            }
        }
        v70.d.e(f86449i2, "releaseBuffers");
    }

    public void F(boolean useDetectRegion) {
        this.f86452i1.set(useDetectRegion);
    }

    public void G(boolean useTextLabel) {
        this.f86454p1.set(useTextLabel);
    }

    @Override // pc0.a
    protected void a() {
        if ((this.f86430b || this.f86431c) && !this.X.get()) {
            this.X.set(true);
            if (this.f86430b && this.f86431c) {
                this.f86430b = false;
            }
            if (this.f86429a == null) {
                E();
                return;
            }
            if (this.f86457y1 == null) {
                this.f86457y1 = new Handler(this.f86456x1.getLooper());
            }
            this.f86457y1.post(this.f86451b2);
        }
    }

    @Override // pc0.a
    public void l(YUVBuffer outputBuffer) {
        c cVar;
        YUVBuffer andSet = this.H.getAndSet(outputBuffer);
        if (andSet == null || (cVar = this.B) == null) {
            return;
        }
        cVar.p(andSet);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl2) {
        synchronized (this.V1) {
            if (this.M1) {
                v70.d.e(f86449i2, "onDrawFrame but releaseBuffers");
            } else {
                y();
            }
        }
    }
}
