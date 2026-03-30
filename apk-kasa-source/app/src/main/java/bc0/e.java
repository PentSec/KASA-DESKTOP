package bc0;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import com.tplink.libtpmediakitutility.DecoderProperty;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MediaCodecWrapper.java */
/* JADX INFO: loaded from: classes6.dex */
public class e extends b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f1207p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1208q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1209r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1210s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1211t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1212u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1213v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1214w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private MediaCodec f1215x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final MediaCodec.BufferInfo f1216y;

    public e(boolean realTime) {
        super(realTime);
        this.f1207p = "MediaCodec";
        this.f1216y = new MediaCodec.BufferInfo();
    }

    private boolean C(StreamMediaData data) {
        int i11;
        int[] iArrT = t(data.rawData);
        int i12 = iArrT[0];
        if (i12 > 0 && (i11 = iArrT[1]) > 0) {
            byte[] bArr = new byte[i12];
            int i13 = i11 - i12;
            byte[] bArr2 = new byte[i13];
            System.arraycopy(data.rawData, 0, bArr, 0, i12);
            System.arraycopy(data.rawData, i12, bArr2, 0, i13);
            DecoderProperty.a aVar = new DecoderProperty.a();
            this.f1194g.a(bArr, aVar);
            if (aVar.b() > 0 && aVar.a() > 0) {
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", MediaMimeType.VIDEO_AVC);
                mediaFormat.setInteger("width", aVar.b());
                mediaFormat.setInteger("height", aVar.a());
                mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
                mediaFormat.setByteBuffer("csd-1", ByteBuffer.wrap(bArr2));
                try {
                    MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(MediaMimeType.VIDEO_AVC);
                    mediaCodecCreateDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
                    mediaCodecCreateDecoderByType.start();
                    mediaCodecCreateDecoderByType.stop();
                    mediaCodecCreateDecoderByType.release();
                    return true;
                } catch (Exception e11) {
                    v70.d.e(this.f1207p, "checkAvcCodec error:" + e11);
                }
            }
        }
        return false;
    }

    private boolean D(StreamMediaData data) {
        int i11;
        int[] iArrU = u(data.rawData);
        int i12 = iArrU[0];
        if (i12 > 0 && (i11 = iArrU[1]) > 0 && iArrU[2] > 0) {
            int i13 = i11 - i12;
            byte[] bArr = new byte[i13];
            System.arraycopy(data.rawData, i12, bArr, 0, i13);
            int i14 = iArrU[2];
            byte[] bArr2 = new byte[i14];
            this.f1193f = bArr2;
            System.arraycopy(data.rawData, 0, bArr2, 0, i14);
            DecoderProperty.a aVar = new DecoderProperty.a();
            this.f1194g.b(bArr, aVar);
            if (aVar.b() > 0 && aVar.a() > 0) {
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", MediaMimeType.VIDEO_HEVC);
                mediaFormat.setInteger("width", aVar.b());
                mediaFormat.setInteger("height", aVar.a());
                mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(this.f1193f));
                try {
                    MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(MediaMimeType.VIDEO_HEVC);
                    mediaCodecCreateDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
                    mediaCodecCreateDecoderByType.start();
                    mediaCodecCreateDecoderByType.stop();
                    mediaCodecCreateDecoderByType.release();
                    return true;
                } catch (Exception e11) {
                    v70.d.e(this.f1207p, "checkHevcCodec error:" + e11);
                }
            }
        }
        return false;
    }

    private boolean E(StreamMediaData data) {
        if (data.hasConfigInfo) {
            return MediaMimeType.VIDEO_AVC.equals(data.mimeType) ? C(data) : D(data);
        }
        return false;
    }

    private void F() {
        int i11 = 4;
        do {
            int iDequeueInputBuffer = this.f1215x.dequeueInputBuffer(8000L);
            if (iDequeueInputBuffer >= 0) {
                G(iDequeueInputBuffer).clear();
                this.f1215x.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 0);
                i11--;
                v70.d.e(this.f1207p, "drainUntilEmpty " + i11);
            } else if (iDequeueInputBuffer == -1) {
                n();
            }
            if (this.f1190c.get() || !this.f1189b.get()) {
                return;
            }
        } while (i11 > 0);
    }

    private ByteBuffer G(int inputIndex) {
        return this.f1215x.getInputBuffer(inputIndex);
    }

    private ByteBuffer H(int outputIndex) {
        return this.f1215x.getOutputBuffer(outputIndex);
    }

    private int I(MediaFormat mediaFormat, String key) {
        try {
            return mediaFormat.getInteger(key);
        } catch (Exception unused) {
            return -1;
        }
    }

    private void J(MediaFormat mediaFormat) {
        this.f1208q = I(mediaFormat, "color-format");
        this.f1209r = I(mediaFormat, "width");
        this.f1210s = I(mediaFormat, "height");
        this.f1211t = I(mediaFormat, "stride");
        this.f1212u = I(mediaFormat, "crop-top");
        int I = I(mediaFormat, "crop-bottom");
        this.f1214w = -1;
        int i11 = this.f1212u;
        if (i11 != -1 && I != -1) {
            this.f1214w = (I - i11) + 1;
        }
        int I2 = I(mediaFormat, "crop-left");
        int I3 = I(mediaFormat, "crop-right");
        if (I2 >= 0 && I3 != -1) {
            this.f1213v = I3 + 1;
        }
        if (this.f1211t <= 0) {
            this.f1211t = this.f1209r;
        }
        if (this.f1213v <= 0) {
            this.f1213v = this.f1209r;
        }
        if (this.f1214w <= 0) {
            this.f1214w = this.f1210s;
        }
    }

    private void K(YUVBuffer yuvBuffer) {
        this.f1196i.remove(Long.valueOf(this.f1216y.presentationTimeUs));
        Long lRemove = this.f1195h.remove(Long.valueOf(this.f1216y.presentationTimeUs));
        if (lRemove != null) {
            this.f1197j = lRemove.longValue();
        }
        yuvBuffer.timestamp = this.f1197j;
        x(yuvBuffer);
    }

    @Override // bc0.b, bc0.g
    public void a(@NonNull YUVBuffer buffer) {
        if (!this.f1190c.get() && this.f1189b.get()) {
            try {
                this.f1215x.releaseOutputBuffer(buffer.outputIndex, false);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        super.a(buffer);
    }

    @Override // bc0.g
    public void b() {
        F();
        n();
    }

    @Override // bc0.b
    protected void e(StreamMediaData data) {
        byte[] bArr;
        if (this.f1193f == null || !data.hasConfigInfo || (bArr = data.rawData) == null || bArr.length == 0) {
            return;
        }
        int i11 = MediaMimeType.VIDEO_AVC.equals(data.mimeType) ? t(data.rawData)[1] : u(data.rawData)[2];
        if (i11 > 0) {
            byte[] bArr2 = this.f1193f;
            if (q(bArr2, bArr2.length, data.rawData, i11)) {
                if (!E(data)) {
                    this.f1189b.set(false);
                    this.f1191d.set(false);
                    p();
                } else {
                    p();
                    z();
                    boolean z11 = k(data) == 0;
                    this.f1191d.set(z11);
                    this.f1189b.set(z11);
                }
            }
        }
    }

    @Override // bc0.b
    protected int j(StreamMediaData data) {
        int i11;
        int[] iArrT = t(data.rawData);
        int i12 = iArrT[0];
        if (i12 <= 0 || (i11 = iArrT[1]) <= 0) {
            return -1;
        }
        byte[] bArr = new byte[i12];
        this.f1193f = new byte[i11];
        System.arraycopy(data.rawData, 0, bArr, 0, i12);
        System.arraycopy(data.rawData, 0, this.f1193f, 0, i11);
        DecoderProperty.a aVar = new DecoderProperty.a();
        this.f1194g.a(bArr, aVar);
        if (aVar.b() <= 0 || aVar.a() <= 0) {
            return -1;
        }
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", MediaMimeType.VIDEO_AVC);
        mediaFormat.setInteger("width", aVar.b());
        mediaFormat.setInteger("height", aVar.a());
        mediaFormat.setInteger("max-width", aVar.b());
        mediaFormat.setInteger("max-height", aVar.a());
        mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(this.f1193f));
        try {
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(MediaMimeType.VIDEO_AVC);
            this.f1215x = mediaCodecCreateDecoderByType;
            mediaFormat.setInteger("color-format", s(mediaCodecCreateDecoderByType.getCodecInfo().getCapabilitiesForType(MediaMimeType.VIDEO_AVC)));
            this.f1215x.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
            this.f1215x.start();
            i(true);
            return 0;
        } catch (Exception e11) {
            v70.d.e(this.f1207p, "decoder config error:" + e11);
            return -81;
        }
    }

    @Override // bc0.b
    protected int l(StreamMediaData data) {
        int i11;
        int[] iArrU = u(data.rawData);
        int i12 = iArrU[0];
        if (i12 <= 0 || (i11 = iArrU[1]) <= 0 || iArrU[2] <= 0) {
            return -1;
        }
        int i13 = i11 - i12;
        byte[] bArr = new byte[i13];
        System.arraycopy(data.rawData, i12, bArr, 0, i13);
        int i14 = iArrU[2];
        byte[] bArr2 = new byte[i14];
        this.f1193f = bArr2;
        System.arraycopy(data.rawData, 0, bArr2, 0, i14);
        DecoderProperty.a aVar = new DecoderProperty.a();
        this.f1194g.b(bArr, aVar);
        if (aVar.b() <= 0 || aVar.a() <= 0) {
            return -1;
        }
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", MediaMimeType.VIDEO_HEVC);
        mediaFormat.setInteger("width", aVar.b());
        mediaFormat.setInteger("height", aVar.a());
        mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(this.f1193f));
        try {
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(MediaMimeType.VIDEO_HEVC);
            this.f1215x = mediaCodecCreateDecoderByType;
            mediaCodecCreateDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
            this.f1215x.start();
            i(true);
            return 0;
        } catch (Exception e11) {
            v70.d.e(this.f1207p, "decoder config error:" + e11);
            return -81;
        }
    }

    @Override // bc0.b
    protected void m(StreamMediaData streamMediaData) {
        Long lRemove;
        byte[] bArr = streamMediaData.rawData;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        long j11 = streamMediaData.ptsUs;
        long j12 = streamMediaData.playTimeMs;
        boolean z11 = false;
        do {
            try {
                int iDequeueInputBuffer = this.f1215x.dequeueInputBuffer(8000L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer byteBufferG = G(iDequeueInputBuffer);
                    byteBufferG.clear();
                    byteBufferG.put(bArr);
                    this.f1215x.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, j11, 0);
                    z11 = true;
                } else if (iDequeueInputBuffer == -1) {
                    n();
                }
                if (this.f1190c.get()) {
                    return;
                }
                if (z11 && this.f1189b.get()) {
                    if (this.f1195h.size() > 64 && this.f1196i.size() > 64 && (lRemove = this.f1196i.remove(0)) != null) {
                        this.f1195h.remove(lRemove);
                    }
                    this.f1195h.put(Long.valueOf(j11), Long.valueOf(j12));
                    this.f1196i.add(Long.valueOf(j11));
                    return;
                }
            } catch (Exception e11) {
                v70.d.c(this.f1207p, "input decoder error: " + e11);
                y();
                z();
                h();
                this.f1191d.set(false);
                this.f1189b.set(false);
                return;
            }
        } while (this.f1189b.get());
    }

    @Override // bc0.b
    protected void n() {
        if (this.f1189b.get() && this.f1191d.get() && this.f1215x != null) {
            do {
                try {
                    int iDequeueOutputBuffer = this.f1215x.dequeueOutputBuffer(this.f1216y, 8000L);
                    if (iDequeueOutputBuffer >= 0) {
                        ByteBuffer byteBufferH = H(iDequeueOutputBuffer);
                        if (byteBufferH != null) {
                            YUVBuffer yUVBufferB = B();
                            if (yUVBufferB.outputIndex < 0) {
                                this.f1215x.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                return;
                            } else {
                                if (this.f1190c.get()) {
                                    return;
                                }
                                yUVBufferB.outputIndex = iDequeueOutputBuffer;
                                if (yUVBufferB.initParams(this.f1208q, this.f1211t, this.f1209r, this.f1210s, this.f1212u, this.f1213v, this.f1214w, this.f1216y.presentationTimeUs, byteBufferH)) {
                                    K(yUVBufferB);
                                }
                            }
                        }
                        this.f1215x.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    } else if (iDequeueOutputBuffer == -2) {
                        MediaFormat outputFormat = this.f1215x.getOutputFormat();
                        J(outputFormat);
                        v70.d.c(this.f1207p, "outputFormat " + outputFormat);
                        int i11 = this.f1208q;
                        if (i11 != 19 && i11 != 21) {
                            v70.d.c(this.f1207p, "error format: " + this.f1208q);
                            this.f1189b.set(false);
                        }
                    }
                    if (iDequeueOutputBuffer == -1) {
                        return;
                    }
                } catch (Exception e11) {
                    v70.d.c(this.f1207p, "decoder output error: " + e11);
                    y();
                    z();
                    h();
                    this.f1189b.set(false);
                    return;
                }
            } while (this.f1189b.get());
        }
    }

    @Override // bc0.b
    protected String r() {
        return "mediaCodec";
    }

    @Override // bc0.b
    protected void z() {
        MediaCodec mediaCodec = this.f1215x;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.f1215x.release();
                this.f1215x = null;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        this.f1191d.set(false);
    }
}
