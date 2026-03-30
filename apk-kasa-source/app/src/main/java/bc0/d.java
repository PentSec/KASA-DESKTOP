package bc0;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import com.tplink.libtpffmpeg.FFMpegCodec;
import com.tplink.libtpmediakitutility.DecoderProperty;

/* JADX INFO: compiled from: FFMpegCodecWrapper.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f1203p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private FFMpegCodec f1204q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1205r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1206s;

    public d(boolean realTime) {
        super(realTime);
        this.f1203p = "FFmpeg";
        this.f1205r = false;
        this.f1206s = 0;
    }

    private void C() {
        YUVBuffer yUVBufferB;
        if (this.f1189b.get() && this.f1191d.get() && this.f1204q != null) {
            do {
                int iB = this.f1204q.b();
                if (iB >= 0) {
                    if (this.f1190c.get()) {
                        return;
                    }
                    try {
                        yUVBufferB = B();
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                        yUVBufferB = null;
                    }
                    if (yUVBufferB == null || yUVBufferB.outputIndex < 0) {
                        this.f1204q.h(iB);
                        return;
                    }
                    yUVBufferB.outputIndex = iB;
                    boolean zE = this.f1204q.e(yUVBufferB, iB);
                    if (!yUVBufferB.validate() || this.f1206s <= 0) {
                        this.f1204q.h(iB);
                        this.f1189b.set(false);
                        this.f1205r = false;
                        this.f1206s = 0;
                        return;
                    }
                    if (zE) {
                        this.f1196i.remove(Long.valueOf(yUVBufferB.presentationTimeUs));
                        Long lRemove = this.f1195h.remove(Long.valueOf(yUVBufferB.presentationTimeUs));
                        if (this.f1205r && lRemove == null) {
                            this.f1204q.h(iB);
                            this.f1189b.set(false);
                            this.f1205r = false;
                            this.f1206s = 0;
                            return;
                        }
                        if (lRemove != null) {
                            this.f1197j = lRemove.longValue();
                        }
                        yUVBufferB.timestamp = this.f1197j;
                        x(yUVBufferB);
                    } else {
                        this.f1204q.h(iB);
                    }
                } else if (iB == -81) {
                    v70.d.c(this.f1203p, "decodeOutput EXTERNAL info change");
                    y();
                    z();
                    this.f1191d.set(false);
                    this.f1189b.set(false);
                    return;
                }
                if (iB < 0) {
                    return;
                }
            } while (this.f1189b.get());
        }
    }

    @Override // bc0.b, bc0.g
    public void a(@NonNull YUVBuffer buffer) {
        if (this.f1190c.get()) {
            return;
        }
        FFMpegCodec fFMpegCodec = this.f1204q;
        if (fFMpegCodec != null) {
            fFMpegCodec.h(buffer.outputIndex);
        }
        super.a(buffer);
    }

    @Override // bc0.g
    public void b() {
        FFMpegCodec fFMpegCodec;
        if (this.f1189b.get() && d() > 0 && (fFMpegCodec = this.f1204q) != null) {
            fFMpegCodec.c();
        }
        if (this.f1205r) {
            this.f1206s--;
        } else {
            this.f1205r = true;
            this.f1206s = 10;
        }
        C();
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
                p();
                z();
                this.f1191d.set(k(data) == 0);
            }
        }
    }

    @Override // bc0.b
    protected void h() {
        super.h();
        this.f1205r = false;
        this.f1206s = 0;
    }

    @Override // bc0.b
    protected int j(StreamMediaData data) {
        int i11;
        int[] iArrT = t(data.rawData);
        int i12 = iArrT[0];
        if (i12 > 0 && (i11 = iArrT[1]) > 0) {
            byte[] bArr = new byte[i12];
            System.arraycopy(data.rawData, 0, bArr, 0, i12);
            DecoderProperty.a aVar = new DecoderProperty.a();
            this.f1194g.a(bArr, aVar);
            int iB = aVar.b();
            int iA = aVar.a();
            if (iB > 0 && iA > 0) {
                byte[] bArr2 = new byte[i11];
                this.f1193f = bArr2;
                System.arraycopy(data.rawData, 0, bArr2, 0, i11);
                FFMpegCodec fFMpegCodec = new FFMpegCodec();
                this.f1204q = fFMpegCodec;
                byte[] bArr3 = this.f1193f;
                boolean zF = fFMpegCodec.f(MediaMimeType.VIDEO_AVC, iB, iA, bArr3, bArr3.length);
                if (zF) {
                    i(false);
                }
                return zF ? 0 : -1;
            }
        }
        return -1;
    }

    @Override // bc0.b
    protected int l(StreamMediaData data) {
        int i11;
        int[] iArrU = u(data.rawData);
        int i12 = iArrU[0];
        if (i12 > 0 && (i11 = iArrU[1]) > 0 && iArrU[2] > 0) {
            int i13 = i11 - i12;
            byte[] bArr = new byte[i13];
            System.arraycopy(data.rawData, i12, bArr, 0, i13);
            int i14 = iArrU[2];
            DecoderProperty.a aVar = new DecoderProperty.a();
            this.f1194g.b(bArr, aVar);
            int iB = aVar.b();
            int iA = aVar.a();
            if (iB > 0 && iA > 0) {
                byte[] bArr2 = new byte[i14];
                this.f1193f = bArr2;
                System.arraycopy(data.rawData, 0, bArr2, 0, i14);
                FFMpegCodec fFMpegCodec = new FFMpegCodec();
                this.f1204q = fFMpegCodec;
                byte[] bArr3 = this.f1193f;
                boolean zF = fFMpegCodec.f(MediaMimeType.VIDEO_HEVC, iB, iA, bArr3, bArr3.length);
                if (zF) {
                    i(false);
                }
                return zF ? 0 : -1;
            }
        }
        return -1;
    }

    @Override // bc0.b
    protected void m(StreamMediaData streamMediaData) {
        byte[] bArr;
        Long lRemove;
        if (this.f1204q == null || (bArr = streamMediaData.rawData) == null || bArr.length == 0) {
            return;
        }
        long j11 = streamMediaData.ptsUs;
        long j12 = streamMediaData.playTimeMs;
        while (this.f1191d.get() && !this.f1190c.get()) {
            int iA = this.f1204q.a(bArr, bArr.length, j11);
            if ((iA >= 0) && this.f1189b.get()) {
                if (this.f1195h.size() > 64 && this.f1196i.size() > 64 && (lRemove = this.f1196i.remove(0)) != null) {
                    this.f1195h.remove(lRemove);
                }
                this.f1195h.put(Long.valueOf(j11), Long.valueOf(j12));
                this.f1196i.add(Long.valueOf(j11));
                return;
            }
            if (iA == -80) {
                n();
            }
            if (iA == -81 || iA == -2) {
                v70.d.c(this.f1203p, "decodeInput EXTERNAL info change");
                y();
                z();
                this.f1191d.set(false);
                this.f1189b.set(false);
                return;
            }
            if (!this.f1189b.get()) {
                return;
            }
        }
    }

    @Override // bc0.b
    protected void n() {
        YUVBuffer yUVBufferB;
        if (this.f1189b.get() && this.f1191d.get() && this.f1204q != null) {
            do {
                int iB = this.f1204q.b();
                if (iB >= 0) {
                    if (this.f1190c.get()) {
                        return;
                    }
                    try {
                        yUVBufferB = B();
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                        yUVBufferB = null;
                    }
                    if (yUVBufferB == null || yUVBufferB.outputIndex < 0) {
                        this.f1204q.h(iB);
                        return;
                    }
                    yUVBufferB.outputIndex = iB;
                    if (this.f1204q.e(yUVBufferB, iB)) {
                        this.f1196i.remove(Long.valueOf(yUVBufferB.presentationTimeUs));
                        Long lRemove = this.f1195h.remove(Long.valueOf(yUVBufferB.presentationTimeUs));
                        if (lRemove != null) {
                            this.f1197j = lRemove.longValue();
                        }
                        yUVBufferB.timestamp = this.f1197j;
                        x(yUVBufferB);
                    } else {
                        this.f1204q.h(iB);
                    }
                } else if (iB == -81) {
                    v70.d.c(this.f1203p, "decodeOutput EXTERNAL info change");
                    y();
                    z();
                    this.f1191d.set(false);
                    this.f1189b.set(false);
                    return;
                }
                if (iB < 0) {
                    return;
                }
            } while (this.f1189b.get());
        }
    }

    @Override // bc0.b
    protected String r() {
        return "ffmpegCodec";
    }

    @Override // bc0.b
    protected void z() {
        FFMpegCodec fFMpegCodec = this.f1204q;
        if (fFMpegCodec != null) {
            fFMpegCodec.d();
            this.f1204q.g();
            this.f1204q = null;
        }
    }
}
