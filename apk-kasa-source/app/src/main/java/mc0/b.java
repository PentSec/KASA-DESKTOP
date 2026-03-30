package mc0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tplink.libtpappcommonmedia.bean.stream.DataFormat;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import com.tplink.libtpmediakitutility.DecoderProperty;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import x40.g;
import z40.a;

/* JADX INFO: compiled from: HlsMP4Output.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements g.a, a.InterfaceC0820a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int[] f82713u = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350, 0, 0, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b80.a f82716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f82717d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private z40.a f82720g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private lc0.c f82722i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MediaFormat f82727n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MediaFormat f82728o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte[] f82729p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f82730q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f82731r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82714a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f82715b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f82718e = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final DecoderProperty f82732s = new DecoderProperty();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f82723j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f82724k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MediaCodec.BufferInfo f82725l = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f82726m = ByteBuffer.allocateDirect(524288);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<StreamMediaData> f82733t = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f82719f = new g(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final kc0.a f82721h = new kc0.a();

    private void A(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer, long ptsUs) {
        b80.a aVar = this.f82716c;
        if (aVar == null || !this.f82724k) {
            return;
        }
        if (this.f82723j <= 0) {
            this.f82723j = ptsUs;
        }
        long j11 = ptsUs - this.f82723j;
        bufferInfo.presentationTimeUs = j11;
        if (j11 < 0) {
            return;
        }
        aVar.g(byteBuffer, bufferInfo);
    }

    private void e(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer, long ptsUs) {
        if ((bufferInfo.flags & 2) != 0) {
            return;
        }
        StreamMediaData streamMediaData = new StreamMediaData();
        streamMediaData.format = DataFormat.AUDIO_MP2T;
        streamMediaData.mimeType = MediaMimeType.AUDIO_AAC;
        streamMediaData.offset = 0;
        int i11 = bufferInfo.size;
        streamMediaData.size = i11;
        streamMediaData.flags = bufferInfo.flags;
        byte[] bArr = new byte[i11];
        streamMediaData.rawData = bArr;
        byteBuffer.get(bArr);
        streamMediaData.ptsUs = ptsUs;
        this.f82733t.add(streamMediaData);
    }

    private void f(MediaCodec.BufferInfo bufferInfo, byte[] rawData, long ptsUs) {
        if ((bufferInfo.flags & 2) != 0) {
            return;
        }
        StreamMediaData streamMediaData = new StreamMediaData();
        streamMediaData.format = DataFormat.AUDIO_MP2T;
        streamMediaData.mimeType = MediaMimeType.AUDIO_AAC;
        streamMediaData.offset = 0;
        streamMediaData.size = bufferInfo.size;
        streamMediaData.flags = bufferInfo.flags;
        streamMediaData.rawData = rawData;
        streamMediaData.ptsUs = ptsUs;
        this.f82733t.add(streamMediaData);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void g(byte[] r8, java.lang.String r9, long r10) {
        /*
            r7 = this;
            com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData r0 = new com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData
            r0.<init>()
            com.tplink.libtpappcommonmedia.bean.stream.DataFormat r1 = com.tplink.libtpappcommonmedia.bean.stream.DataFormat.VIDEO_MP2T
            r0.format = r1
            r0.mimeType = r9
            r1 = 0
            r0.offset = r1
            int r2 = r8.length
            r0.size = r2
            java.lang.String r2 = "video/avc"
            boolean r9 = r2.equals(r9)
            r2 = -1
            r3 = 2
            r4 = 4
            r5 = 1
            if (r9 == 0) goto L3e
            r9 = r8[r4]
            r4 = r9 & 31
            r6 = 5
            if (r4 != r6) goto L25
            goto L47
        L25:
            r4 = r9 & 31
            r5 = 7
            if (r4 == r5) goto L6e
            r4 = r9 & 31
            r5 = 8
            if (r4 != r5) goto L31
            goto L6e
        L31:
            r3 = r9 & 31
            r4 = 6
            if (r3 == r4) goto L3c
            r9 = r9 & 31
            r3 = 9
            if (r9 != r3) goto L6f
        L3c:
            r1 = r2
            goto L6f
        L3e:
            r9 = r8[r4]
            r4 = r9 & 126(0x7e, float:1.77E-43)
            int r4 = r4 >> r5
            r6 = 19
            if (r4 != r6) goto L49
        L47:
            r1 = r5
            goto L6f
        L49:
            r4 = r9 & 126(0x7e, float:1.77E-43)
            int r4 = r4 >> r5
            r6 = 32
            if (r4 == r6) goto L6e
            r4 = r9 & 126(0x7e, float:1.77E-43)
            int r4 = r4 >> r5
            r6 = 33
            if (r4 == r6) goto L6e
            r4 = r9 & 126(0x7e, float:1.77E-43)
            int r4 = r4 >> r5
            r6 = 34
            if (r4 != r6) goto L5f
            goto L6e
        L5f:
            r3 = r9 & 126(0x7e, float:1.77E-43)
            int r3 = r3 >> r5
            r4 = 39
            if (r3 == r4) goto L3c
            r9 = r9 & 126(0x7e, float:1.77E-43)
            int r9 = r9 >> r5
            r3 = 40
            if (r9 != r3) goto L6f
            goto L3c
        L6e:
            r1 = r3
        L6f:
            if (r1 < 0) goto L7c
            r0.flags = r1
            r0.rawData = r8
            r0.ptsUs = r10
            java.util.List<com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData> r8 = r7.f82733t
            r8.add(r0)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mc0.b.g(byte[], java.lang.String, long):void");
    }

    private void h(StreamMediaData esBuffer) {
        if (!this.f82721h.l()) {
            this.f82721h.a(esBuffer.mimeType, esBuffer.rawData);
        }
        if (this.f82721h.l() && this.f82727n == null) {
            this.f82727n = this.f82721h.i();
            this.f82729p = this.f82721h.j();
            this.f82730q = this.f82721h.k();
            this.f82731r = this.f82721h.h();
        }
    }

    private void j() {
        z40.a aVar = this.f82720g;
        if (aVar != null) {
            aVar.j();
            this.f82720g = null;
        }
        this.f82728o = null;
    }

    private void k() {
        kc0.a aVar = this.f82721h;
        if (aVar != null) {
            aVar.f();
        }
        this.f82727n = null;
        this.f82729p = null;
        this.f82730q = -1;
        this.f82731r = -1;
    }

    private boolean m(byte[] external1, int length1, byte[] external2, int length2) {
        if (external1 == null && external2 == null) {
            return false;
        }
        if (external1 == null || external2 == null || length1 != length2) {
            return true;
        }
        for (int i11 = 0; i11 < length1; i11++) {
            if (external1[i11] != external2[i11]) {
                return true;
            }
        }
        return false;
    }

    private String o() {
        if (this.f82717d.contains(".mp4")) {
            String str = this.f82717d;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("_");
            int i11 = this.f82718e;
            this.f82718e = i11 + 1;
            sb2.append(i11);
            sb2.append(".mp4");
            return str.replace(".mp4", sb2.toString());
        }
        String str2 = this.f82717d;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("_");
        int i12 = this.f82718e;
        this.f82718e = i12 + 1;
        sb3.append(i12);
        sb3.append(".mp4");
        return str2.replace(".MP4", sb3.toString());
    }

    private DecoderProperty.a p(byte[] sps, String mimeType) {
        if (MediaMimeType.VIDEO_AVC.equals(mimeType)) {
            DecoderProperty.a aVar = new DecoderProperty.a();
            this.f82732s.a(sps, aVar);
            return aVar;
        }
        DecoderProperty.a aVar2 = new DecoderProperty.a();
        this.f82732s.b(sps, aVar2);
        return aVar2;
    }

    private boolean q(StreamMediaData esBuffer) {
        if (esBuffer.mimeType.equals(MediaMimeType.VIDEO_AVC)) {
            byte[] bArr = esBuffer.rawData;
            if (bArr.length >= 5) {
                for (int i11 = 0; i11 < bArr.length - 4; i11++) {
                    if (bArr[i11] == 0 && bArr[i11 + 1] == 0 && bArr[i11 + 2] == 0 && bArr[i11 + 3] == 1 && (bArr[i11 + 4] & 31) == 7) {
                        return true;
                    }
                }
            }
        } else {
            byte[] bArr2 = esBuffer.rawData;
            if (bArr2.length >= 5) {
                for (int i12 = 0; i12 < bArr2.length - 4; i12++) {
                    if (bArr2[i12] == 0 && bArr2[i12 + 1] == 0 && bArr2[i12 + 2] == 0 && bArr2[i12 + 3] == 1 && ((bArr2[i12 + 4] & 126) >> 1) == 32) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int r(StreamMediaData o12, StreamMediaData o22) {
        return Long.compare(o12.ptsUs, o22.ptsUs);
    }

    private void s() {
        byte[] bArr;
        Collections.sort(this.f82733t, new Comparator() { // from class: mc0.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return b.r((StreamMediaData) obj, (StreamMediaData) obj2);
            }
        });
        for (StreamMediaData streamMediaData : this.f82733t) {
            if (streamMediaData != null && (bArr = streamMediaData.rawData) != null) {
                MediaCodec.BufferInfo bufferInfo = this.f82725l;
                bufferInfo.size = streamMediaData.size;
                bufferInfo.flags = streamMediaData.flags;
                bufferInfo.offset = streamMediaData.offset;
                bufferInfo.presentationTimeUs = streamMediaData.ptsUs;
                ByteBuffer byteBuffer = this.f82726m;
                if (byteBuffer == null || bArr.length > byteBuffer.capacity()) {
                    this.f82726m = ByteBuffer.allocateDirect(streamMediaData.rawData.length);
                }
                this.f82726m.clear();
                this.f82726m.put(streamMediaData.rawData);
                if (streamMediaData.isVideo()) {
                    A(this.f82725l, this.f82726m, streamMediaData.ptsUs);
                } else {
                    z(this.f82725l, this.f82726m, streamMediaData.ptsUs);
                }
            }
        }
    }

    private byte[] t(StreamMediaData esBuffer) {
        List<byte[]> listB = this.f82719f.b(esBuffer.rawData);
        if (listB.size() <= 1) {
            return null;
        }
        if (MediaMimeType.VIDEO_AVC.equals(esBuffer.mimeType)) {
            for (byte[] bArr : listB) {
                if ((bArr[4] & 31) == 7) {
                    return bArr;
                }
            }
        } else {
            for (byte[] bArr2 : listB) {
                if (((bArr2[4] & 126) >> 1) == 33) {
                    return bArr2;
                }
            }
        }
        return null;
    }

    private void w() {
        lc0.c cVar;
        x();
        s();
        long j11 = this.f82723j;
        y();
        k();
        l();
        String strO = o();
        if (new File(this.f82717d).renameTo(new File(strO)) && (cVar = this.f82722i) != null) {
            cVar.a(strO, j11);
        }
        this.f82725l = new MediaCodec.BufferInfo();
        this.f82716c = new b80.a(this.f82717d);
    }

    private void x() {
        if (this.f82724k) {
            return;
        }
        MediaFormat mediaFormat = this.f82727n;
        if (mediaFormat != null) {
            this.f82716c.b(mediaFormat);
        }
        MediaFormat mediaFormat2 = this.f82728o;
        if (mediaFormat2 != null) {
            this.f82716c.a(mediaFormat2);
        }
        if (this.f82727n == null && this.f82728o == null) {
            return;
        }
        this.f82716c.c();
        this.f82724k = true;
    }

    private void y() {
        b80.a aVar = this.f82716c;
        if (aVar != null) {
            aVar.d();
        }
        this.f82724k = false;
        this.f82723j = 0L;
    }

    private void z(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer, long ptsUs) {
        b80.a aVar = this.f82716c;
        if (aVar == null || !this.f82724k) {
            return;
        }
        if (this.f82723j <= 0) {
            this.f82723j = ptsUs;
        }
        long j11 = ptsUs - this.f82723j;
        bufferInfo.presentationTimeUs = j11;
        if (j11 < 0) {
            return;
        }
        aVar.e(byteBuffer, bufferInfo);
    }

    @Override // z40.a.InterfaceC0820a
    public void a(MediaFormat format) {
        if (this.f82728o == null) {
            this.f82728o = format;
        }
    }

    @Override // x40.g.a
    public void b(byte[] data, String mime, long ptsUs) {
        g(data, mime, ptsUs);
    }

    @Override // z40.a.InterfaceC0820a
    public void c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long ptsUs) {
        e(bufferInfo, byteBuffer, ptsUs);
    }

    public void i(String mp4FileName) {
        this.f82717d = mp4FileName;
        this.f82716c = new b80.a(mp4FileName);
    }

    public void l() {
        if (this.f82726m != null) {
            this.f82726m = null;
        }
        this.f82733t.clear();
    }

    public void n() {
        x();
        s();
        y();
        k();
        j();
    }

    public void u(StreamMediaData esBuffer) {
        byte[] bArr;
        byte[] bArrT;
        if (esBuffer == null || (bArr = esBuffer.rawData) == null) {
            return;
        }
        long j11 = esBuffer.dtsUs;
        if (j11 <= 0) {
            j11 = esBuffer.ptsUs;
        }
        if (esBuffer.isVideo()) {
            if (this.f82729p != null && q(esBuffer) && (bArrT = t(esBuffer)) != null) {
                byte[] bArr2 = this.f82729p;
                if (m(bArr2, bArr2.length, bArrT, bArrT.length)) {
                    DecoderProperty.a aVarP = p(bArrT, esBuffer.mimeType);
                    if (this.f82730q != aVarP.b() || this.f82731r != aVarP.a()) {
                        w();
                    }
                }
            }
            h(esBuffer);
            this.f82719f.a(bArr, esBuffer.mimeType, j11);
            return;
        }
        if (!MediaMimeType.AUDIO_AAC.equals(esBuffer.mimeType)) {
            if (this.f82720g == null) {
                z40.a aVar = new z40.a(this);
                this.f82720g = aVar;
                aVar.h(esBuffer.samplesRate, esBuffer.bitRate, esBuffer.channels);
            }
            if (this.f82720g.e()) {
                try {
                    this.f82720g.a(bArr, j11);
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (this.f82728o == null && bArr.length >= 4 && bArr[0] == -1 && bArr[1] == -15) {
            try {
                byte b11 = bArr[2];
                int i11 = (b11 & 255) >>> 6;
                int i12 = ((b11 & 255) >>> 2) & 15;
                int i13 = ((b11 & 1) << 2) | ((bArr[3] & 255) >>> 6);
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[]{(byte) (((i11 + 1) << 3) | (i12 >>> 1)), (byte) ((i12 << 7) | (i13 << 3))});
                int i14 = f82713u[i12];
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", MediaMimeType.AUDIO_AAC);
                mediaFormat.setByteBuffer("csd-0", byteBufferWrap);
                mediaFormat.setInteger("sample-rate", i14);
                mediaFormat.setInteger("channel-count", i13);
                this.f82728o = mediaFormat;
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        if (this.f82728o != null) {
            if (bArr.length <= 7 || bArr[0] != -1 || bArr[1] != -15) {
                f(this.f82725l, bArr, j11);
                return;
            }
            int length = bArr.length - 7;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, 7, bArr3, 0, bArr.length - 7);
            MediaCodec.BufferInfo bufferInfo = this.f82725l;
            bufferInfo.flags = 0;
            bufferInfo.offset = 0;
            bufferInfo.presentationTimeUs = j11;
            bufferInfo.size = length;
            f(bufferInfo, bArr3, j11);
        }
    }

    public void v(lc0.c callback) {
        this.f82722i = callback;
    }
}
