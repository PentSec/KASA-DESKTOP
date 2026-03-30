package bc0;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import com.tplink.libtpmediakitutility.DecoderProperty;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MediaCodecWrapperLegacy.java */
/* JADX INFO: loaded from: classes6.dex */
public class f extends b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f1217p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1218q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1219r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1220s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1221t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1222u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1223v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1224w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private MediaCodec f1225x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final MediaCodec.BufferInfo f1226y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f1227z;

    public f(boolean realTime) {
        this(true, realTime);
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
                    v70.d.e(this.f1217p, "checkAvcCodec error:" + e11);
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
                    v70.d.e(this.f1217p, "checkHevcCodec error:" + e11);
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
            int iDequeueInputBuffer = this.f1225x.dequeueInputBuffer(8000L);
            if (iDequeueInputBuffer >= 0) {
                G(iDequeueInputBuffer).clear();
                this.f1225x.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 0);
                i11--;
                v70.d.e(this.f1217p, "drainUntilEmpty " + i11);
            } else if (iDequeueInputBuffer == -1) {
                n();
            }
            if (this.f1190c.get() || !this.f1189b.get()) {
                return;
            }
        } while (i11 > 0);
    }

    private ByteBuffer G(int inputIndex) {
        return this.f1225x.getInputBuffer(inputIndex);
    }

    private ByteBuffer H(int outputIndex) {
        return this.f1225x.getOutputBuffer(outputIndex);
    }

    private String I(String mimeType) {
        boolean z11;
        int codecCount = MediaCodecList.getCodecCount();
        for (int i11 = 0; i11 < codecCount; i11++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i11);
            if (!codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                int length = supportedTypes.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        z11 = false;
                        break;
                    }
                    if (supportedTypes[i12].equals(mimeType)) {
                        z11 = true;
                        break;
                    }
                    i12++;
                }
                if (z11 && codecInfoAt.getName().startsWith("OMX.google")) {
                    return codecInfoAt.getName();
                }
            }
        }
        return null;
    }

    private boolean J() {
        String str = Build.BRAND;
        return str.contains("Neffos") || str.contains("neffos");
    }

    private int K(MediaFormat mediaFormat, String key) {
        try {
            return mediaFormat.getInteger(key);
        } catch (Exception unused) {
            return -1;
        }
    }

    private void L(MediaFormat mediaFormat) {
        this.f1218q = K(mediaFormat, "color-format");
        this.f1219r = K(mediaFormat, "width");
        this.f1220s = K(mediaFormat, "height");
        this.f1221t = K(mediaFormat, "stride");
        this.f1222u = K(mediaFormat, "crop-top");
        int iK = K(mediaFormat, "crop-bottom");
        this.f1224w = -1;
        int i11 = this.f1222u;
        if (i11 != -1 && iK != -1) {
            this.f1224w = (iK - i11) + 1;
        }
        int iK2 = K(mediaFormat, "crop-left");
        int iK3 = K(mediaFormat, "crop-right");
        if (iK2 >= 0 && iK3 != -1) {
            this.f1223v = iK3 + 1;
        }
        if (this.f1221t <= 0) {
            this.f1221t = this.f1219r;
        }
        if (this.f1223v <= 0) {
            this.f1223v = this.f1219r;
        }
        if (this.f1224w <= 0) {
            this.f1224w = this.f1220s;
        }
    }

    private void M(YUVBuffer yuvBuffer) {
        this.f1196i.remove(Long.valueOf(this.f1226y.presentationTimeUs));
        Long lRemove = this.f1195h.remove(Long.valueOf(this.f1226y.presentationTimeUs));
        if (lRemove != null) {
            this.f1197j = lRemove.longValue();
        }
        yuvBuffer.timestamp = this.f1197j;
        x(yuvBuffer);
    }

    private boolean N(int width, int height) {
        boolean z11 = !this.f1227z && J() && (width > 1920 || height > 1080);
        v70.d.e(this.f1217p, "useSoftwareConfig: " + z11);
        return z11;
    }

    @Override // bc0.b, bc0.g
    public void a(@NonNull YUVBuffer buffer) {
        if (!this.f1190c.get() && this.f1189b.get()) {
            try {
                this.f1225x.releaseOutputBuffer(buffer.outputIndex, false);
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
                    this.f1227z = true;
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
        int i13 = i11 - i12;
        byte[] bArr2 = new byte[i13];
        this.f1193f = new byte[i11];
        System.arraycopy(data.rawData, 0, bArr, 0, i12);
        System.arraycopy(data.rawData, i12, bArr2, 0, i13);
        System.arraycopy(data.rawData, 0, this.f1193f, 0, i11);
        DecoderProperty.a aVar = new DecoderProperty.a();
        this.f1194g.a(bArr, aVar);
        if (aVar.b() <= 0 || aVar.a() <= 0) {
            return -1;
        }
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", MediaMimeType.VIDEO_AVC);
        if (N(aVar.b(), aVar.a())) {
            mediaFormat.setInteger("width", 1920);
            mediaFormat.setInteger("height", 1080);
            mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(DecoderProperty.f69889a));
            mediaFormat.setByteBuffer("csd-1", ByteBuffer.wrap(DecoderProperty.f69890b));
        } else {
            mediaFormat.setInteger("width", aVar.b());
            mediaFormat.setInteger("height", aVar.a());
            mediaFormat.setInteger("max-width", aVar.b());
            mediaFormat.setInteger("max-height", aVar.a());
            mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
            mediaFormat.setByteBuffer("csd-1", ByteBuffer.wrap(bArr2));
        }
        try {
            if (this.f1227z) {
                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(MediaMimeType.VIDEO_AVC);
                this.f1225x = mediaCodecCreateDecoderByType;
                mediaFormat.setInteger("color-format", s(mediaCodecCreateDecoderByType.getCodecInfo().getCapabilitiesForType(MediaMimeType.VIDEO_AVC)));
            } else {
                String strI = I(MediaMimeType.VIDEO_AVC);
                if (strI == null) {
                    return -81;
                }
                v70.d.c(this.f1217p, "software decoder " + strI);
                this.f1225x = MediaCodec.createByCodecName(strI);
            }
            this.f1225x.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
            this.f1225x.start();
            i(this.f1227z);
            return 0;
        } catch (Exception e11) {
            v70.d.e(this.f1217p, "current decoder: " + this.f1227z);
            v70.d.e(this.f1217p, "decoder config error:" + e11);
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
            this.f1225x = mediaCodecCreateDecoderByType;
            mediaCodecCreateDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
            this.f1225x.start();
            i(this.f1227z);
            return 0;
        } catch (Exception e11) {
            v70.d.e(this.f1217p, "decoder config error:" + e11);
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
                int iDequeueInputBuffer = this.f1225x.dequeueInputBuffer(8000L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer byteBufferG = G(iDequeueInputBuffer);
                    byteBufferG.clear();
                    byteBufferG.put(bArr);
                    this.f1225x.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, j11, 0);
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
                v70.d.c(this.f1217p, "input decoder error: " + e11);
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
        if (this.f1189b.get() && this.f1191d.get() && this.f1225x != null) {
            do {
                try {
                    int iDequeueOutputBuffer = this.f1225x.dequeueOutputBuffer(this.f1226y, 8000L);
                    if (iDequeueOutputBuffer >= 0) {
                        ByteBuffer byteBufferH = H(iDequeueOutputBuffer);
                        if (byteBufferH != null) {
                            YUVBuffer yUVBufferB = B();
                            if (yUVBufferB.outputIndex >= 0 && !this.f1190c.get()) {
                                yUVBufferB.outputIndex = iDequeueOutputBuffer;
                                if (yUVBufferB.initParams(this.f1218q, this.f1221t, this.f1219r, this.f1220s, this.f1222u, this.f1223v, this.f1224w, this.f1226y.presentationTimeUs, byteBufferH)) {
                                    M(yUVBufferB);
                                }
                            }
                            return;
                        }
                        this.f1225x.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    } else if (iDequeueOutputBuffer == -2) {
                        MediaFormat outputFormat = this.f1225x.getOutputFormat();
                        L(outputFormat);
                        v70.d.c(this.f1217p, "outputFormat " + outputFormat);
                    }
                    if (iDequeueOutputBuffer == -1) {
                        return;
                    }
                } catch (Exception e11) {
                    v70.d.c(this.f1217p, "decoder output error: " + e11);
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
        MediaCodec mediaCodec = this.f1225x;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.f1225x.release();
                this.f1225x = null;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        this.f1191d.set(false);
    }

    public f(boolean isHwDecoder, boolean realTime) {
        super(realTime);
        this.f1217p = "MediaCodecWrapperLegacy";
        this.f1226y = new MediaCodec.BufferInfo();
        this.f1227z = isHwDecoder;
        v70.d.e(this.f1217p, "isHwDecoder " + isHwDecoder);
    }
}
