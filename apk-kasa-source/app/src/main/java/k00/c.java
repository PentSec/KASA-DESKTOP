package k00;

import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.f;
import com.google.android.exoplayer2.video.VideoDecoderOutputBuffer;
import com.tplink.libbaseui.base.utils.hls.render.video.ExoVideoDecoderException;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpffmpeg.ExoFFMpegWrapper;

/* JADX INFO: compiled from: ExoFFmpegDecoder.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends e<u3.g, VideoDecoderOutputBuffer, ExoVideoDecoderException> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ExoFFMpegWrapper f80403n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f80404o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f80405p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f80406q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte[] f80407r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f80408s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f80409t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile int f80410u;

    static {
        ExoFFMpegWrapper.e("com/google/android/exoplayer2/video/VideoDecoderOutputBuffer", "initForYuvFrame", "(IIIII)Z", "data", "Ljava/nio/ByteBuffer;");
    }

    protected c(int i11, int i12, int i13, Format format) {
        super(new u3.g[i11], new VideoDecoderOutputBuffer[i12]);
        v(i13);
        this.f80406q = format.f4038q;
        this.f80404o = format.f4043x;
        this.f80405p = format.f4044y;
        this.f80407r = G(format);
        this.f80410u = -1;
    }

    private byte[] G(Format format) {
        if (!MediaMimeType.VIDEO_HEVC.equals(format.f4038q)) {
            if (!MediaMimeType.VIDEO_AVC.equals(format.f4038q) || format.f4040s.size() < 2) {
                return null;
            }
            byte[] bArr = format.f4040s.get(0);
            byte[] bArr2 = format.f4040s.get(1);
            byte[] bArr3 = new byte[bArr.length + bArr2.length];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
            return bArr3;
        }
        if (format.f4040s.size() < 3) {
            return null;
        }
        byte[] bArr4 = format.f4040s.get(0);
        byte[] bArr5 = format.f4040s.get(1);
        byte[] bArr6 = format.f4040s.get(2);
        byte[] bArr7 = new byte[bArr4.length + bArr5.length + bArr6.length];
        System.arraycopy(bArr4, 0, bArr7, 0, bArr4.length);
        System.arraycopy(bArr5, 0, bArr7, bArr4.length, bArr5.length);
        System.arraycopy(bArr6, 0, bArr7, bArr4.length + bArr5.length, bArr6.length);
        return bArr7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        H(videoDecoderOutputBuffer);
    }

    private void x() {
        this.f80408s = 0;
        this.f80409t = false;
    }

    private VideoDecoderOutputBuffer y() {
        return new VideoDecoderOutputBuffer(new f.a() { // from class: k00.b
            @Override // com.google.android.exoplayer2.decoder.f.a
            public final void a(com.google.android.exoplayer2.decoder.f fVar) {
                ((VideoDecoderOutputBuffer) fVar).clear();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k00.e
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public VideoDecoderOutputBuffer h() {
        return new VideoDecoderOutputBuffer(new f.a() { // from class: k00.a
            @Override // com.google.android.exoplayer2.decoder.f.a
            public final void a(com.google.android.exoplayer2.decoder.f fVar) {
                this.f80402a.I((VideoDecoderOutputBuffer) fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k00.e
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public ExoVideoDecoderException i(Throwable th2) {
        return new ExoVideoDecoderException("Unexpected decode error", th2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    @Override // k00.e
    @androidx.annotation.Nullable
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tplink.libbaseui.base.utils.hls.render.video.ExoVideoDecoderException j(u3.g r8, com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r9, boolean r10) {
        /*
            r7 = this;
            r0 = 0
            if (r10 == 0) goto L57
            com.google.android.exoplayer2.Format r10 = r8.f90542i
            if (r10 == 0) goto L35
            java.lang.String r1 = r7.f80406q
            java.lang.String r10 = r10.f4038q
            boolean r10 = r1.equalsIgnoreCase(r10)
            if (r10 != 0) goto L1f
            int r10 = r7.f80404o
            com.google.android.exoplayer2.Format r1 = r8.f90542i
            int r2 = r1.f4043x
            if (r10 != r2) goto L1f
            int r10 = r7.f80405p
            int r1 = r1.f4044y
            if (r10 == r1) goto L27
        L1f:
            com.google.android.exoplayer2.Format r10 = r8.f90542i
            byte[] r10 = r7.G(r10)
            r7.f80407r = r10
        L27:
            com.google.android.exoplayer2.Format r10 = r8.f90542i
            java.lang.String r1 = r10.f4038q
            r7.f80406q = r1
            int r1 = r10.f4043x
            r7.f80404o = r1
            int r10 = r10.f4044y
            r7.f80405p = r10
        L35:
            r7.x()
            com.tplink.libtpffmpeg.ExoFFMpegWrapper r10 = r7.f80403n
            if (r10 == 0) goto L57
            r10.f()
            com.tplink.libtpffmpeg.ExoFFMpegWrapper r1 = new com.tplink.libtpffmpeg.ExoFFMpegWrapper
            r1.<init>()
            r7.f80403n = r1
            java.lang.String r2 = r7.f80406q
            int r3 = r7.f80404o
            int r4 = r7.f80405p
            byte[] r5 = r7.f80407r
            if (r5 == 0) goto L53
            int r10 = r5.length
            r6 = r10
            goto L54
        L53:
            r6 = r0
        L54:
            r1.a(r2, r3, r4, r5, r6)
        L57:
            com.tplink.libtpffmpeg.ExoFFMpegWrapper r10 = r7.f80403n
            if (r10 != 0) goto L71
            com.tplink.libtpffmpeg.ExoFFMpegWrapper r1 = new com.tplink.libtpffmpeg.ExoFFMpegWrapper
            r1.<init>()
            r7.f80403n = r1
            java.lang.String r2 = r7.f80406q
            int r3 = r7.f80404o
            int r4 = r7.f80405p
            byte[] r5 = r7.f80407r
            if (r5 == 0) goto L6d
            int r0 = r5.length
        L6d:
            r6 = r0
            r1.a(r2, r3, r4, r5, r6)
        L71:
            java.nio.ByteBuffer r10 = r8.f4383b
            java.lang.Object r10 = com.google.android.exoplayer2.util.s0.j(r10)
            java.nio.ByteBuffer r10 = (java.nio.ByteBuffer) r10
            int r2 = r10.limit()
            byte[] r1 = new byte[r2]
            r10.get(r1)
            r10 = 0
            if (r2 <= 0) goto Lb8
            com.tplink.libtpffmpeg.ExoFFMpegWrapper r0 = r7.f80403n
            long r3 = r8.f4385d
            r5 = r9
            long r0 = r0.b(r1, r2, r3, r5)
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto La3
            boolean r2 = r8.isDecodeOnly()
            if (r2 != 0) goto La3
            int r8 = r7.f80410u
            r9.init(r0, r8, r10)
            r9.clear()
            goto Lb8
        La3:
            long r0 = r8.f4385d
            int r8 = r7.f80410u
            r9.init(r0, r8, r10)
            r9.clear()
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9.setFlags(r8)
            int r8 = r7.f80408s
            int r8 = r8 + 1
            r7.f80408s = r8
        Lb8:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: k00.c.j(u3.g, com.google.android.exoplayer2.video.VideoDecoderOutputBuffer, boolean):com.tplink.libbaseui.base.utils.hls.render.video.ExoVideoDecoderException");
    }

    @Override // com.google.android.exoplayer2.decoder.c
    @Nullable
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public VideoDecoderOutputBuffer c() throws ExoVideoDecoderException {
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) super.m();
        if (!this.f80409t || videoDecoderOutputBuffer != null) {
            return videoDecoderOutputBuffer;
        }
        int i11 = this.f80408s;
        if (i11 <= 0) {
            this.f80409t = false;
            VideoDecoderOutputBuffer videoDecoderOutputBufferY = y();
            videoDecoderOutputBufferY.setFlags(4);
            return videoDecoderOutputBufferY;
        }
        this.f80408s = i11 - 1;
        VideoDecoderOutputBuffer videoDecoderOutputBufferY2 = y();
        ExoFFMpegWrapper exoFFMpegWrapper = this.f80403n;
        if (exoFFMpegWrapper == null) {
            return videoDecoderOutputBufferY2;
        }
        long jD = exoFFMpegWrapper.d(videoDecoderOutputBufferY2);
        if (jD < 0) {
            return videoDecoderOutputBufferY2;
        }
        videoDecoderOutputBufferY2.init(jD, this.f80410u, null);
        videoDecoderOutputBufferY2.clear();
        return videoDecoderOutputBufferY2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k00.e
    @Nullable
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public ExoVideoDecoderException n(u3.g gVar, VideoDecoderOutputBuffer videoDecoderOutputBuffer, boolean z11) {
        if (this.f80408s <= 0) {
            return null;
        }
        this.f80409t = true;
        videoDecoderOutputBuffer.clear();
        return null;
    }

    public void F() {
        x();
        ExoFFMpegWrapper exoFFMpegWrapper = this.f80403n;
        if (exoFFMpegWrapper != null) {
            exoFFMpegWrapper.c();
        }
    }

    protected void H(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        super.s(videoDecoderOutputBuffer);
    }

    public void J(VideoDecoderOutputBuffer videoDecoderOutputBuffer, Surface surface) {
        ExoFFMpegWrapper exoFFMpegWrapper;
        int[] iArr;
        if (videoDecoderOutputBuffer.isDecodeOnly() || (exoFFMpegWrapper = this.f80403n) == null || (iArr = videoDecoderOutputBuffer.yuvStrides) == null || iArr.length < 2) {
            return;
        }
        exoFFMpegWrapper.g(videoDecoderOutputBuffer, videoDecoderOutputBuffer.width, videoDecoderOutputBuffer.height, iArr[0], iArr[1], videoDecoderOutputBuffer.colorspace, surface);
    }

    public void K(int i11) {
        this.f80410u = i11;
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public String getName() {
        return "ExoFFmpegDecoder";
    }

    @Override // k00.e, com.google.android.exoplayer2.decoder.c
    public void release() {
        super.release();
        x();
        ExoFFMpegWrapper exoFFMpegWrapper = this.f80403n;
        if (exoFFMpegWrapper != null) {
            exoFFMpegWrapper.f();
            this.f80403n = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // k00.e
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public u3.g g() {
        return new u3.g(2);
    }
}
