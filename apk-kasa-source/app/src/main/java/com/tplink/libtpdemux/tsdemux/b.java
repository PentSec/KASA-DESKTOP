package com.tplink.libtpdemux.tsdemux;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpappcommonmedia.bean.stream.DataFormat;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import x40.e;
import x40.i;

/* JADX INFO: compiled from: MPEGTSDemuxer.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i f69585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i f69586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private i f69587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private i f69588m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private InterfaceC0414b f69589n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f69578c = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e f69584i = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f69577b = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, d> f69576a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f69579d = new byte[BR.sortMode];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f69580e = new byte[BR.sortMode];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f69581f = System.currentTimeMillis() / 1000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f69582g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f69583h = 0;

    /* JADX INFO: compiled from: MPEGTSDemuxer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f69590a;

        static {
            int[] iArr = new int[ESStreamType.values().length];
            f69590a = iArr;
            try {
                iArr[ESStreamType.H264.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69590a[ESStreamType.H265.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69590a[ESStreamType.PCMA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69590a[ESStreamType.PCMU.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f69590a[ESStreamType.PCM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f69590a[ESStreamType.MP2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f69590a[ESStreamType.MP3.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f69590a[ESStreamType.AAC.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.libtpdemux.tsdemux.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MPEGTSDemuxer.java */
    public interface InterfaceC0414b {
        void n(StreamMediaData esBuffer, int programID);
    }

    /* JADX INFO: compiled from: MPEGTSDemuxer.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f69591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TSPacketType f69592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f69593c;

        public c(int errorCode, TSPacketType type, int headOffset) {
            this.f69591a = errorCode;
            this.f69592b = type;
            this.f69593c = headOffset;
        }
    }

    private c A(byte[] tsData, TSPacketType type) {
        if (71 != (tsData[0] & 255)) {
            return new c(-1, type, 0);
        }
        byte b11 = tsData[3];
        if ((b11 & 16) == 0) {
            return new c(-1, type, 0);
        }
        int i11 = (b11 & 32) != 0 ? 5 + (tsData[4] & 255) : 4;
        int iG = g(tsData);
        if (8191 == iG && x(tsData, i11) > 0) {
            i iVar = this.f69585j;
            if (iVar != null) {
                iVar.h(this.f69581f * 1000000);
            }
            i iVar2 = this.f69586k;
            if (iVar2 != null) {
                iVar2.h(this.f69581f * 1000000);
            }
            i iVar3 = this.f69587l;
            if (iVar3 != null) {
                iVar3.h(this.f69581f * 1000000);
            }
            i iVar4 = this.f69588m;
            if (iVar4 != null) {
                iVar4.h(this.f69581f * 1000000);
            }
        }
        if (iG == 0) {
            return new c(0, TSPacketType.TS_PACKET_TYPE_PAT, i11 + (tsData[i11] & 255) + 1);
        }
        if (this.f69576a.isEmpty()) {
            return new c(-1, type, i11);
        }
        int iD = d(iG);
        if (iD <= 0) {
            return k() == iG ? new c(0, TSPacketType.TS_PACKET_TYPE_VIDEO, i11) : j() == iG ? new c(0, TSPacketType.TS_PACKET_TYPE_AUDIO, i11) : new c(-1, type, i11);
        }
        this.f69577b = iD;
        return new c(0, TSPacketType.TS_PACKET_TYPE_PMT, i11 + (tsData[i11] & 255) + 1);
    }

    private boolean F(byte[] pes, int length, com.tplink.libtpdemux.tsdemux.a esParam) {
        if (pes == null || 9 > length) {
            return false;
        }
        if (!t(pes)) {
            return false;
        }
        if (esParam.e() == ESStreamType.PCMA) {
            esParam.n(1);
            esParam.y(8000);
        } else if (esParam.e() == ESStreamType.PCMU) {
            esParam.n(1);
            esParam.y(16000);
        } else if (esParam.e() == ESStreamType.MP2) {
            int i11 = (pes[8] & 255) + 9;
            if (i11 + 3 > length || 255 != (pes[i11] & 255) || 224 != (pes[i11 + 1] & 240)) {
                return false;
            }
            e.c cVarJ = this.f69584i.j(pes, i11);
            if (cVarJ != null) {
                esParam.n(cVarJ.f92486c);
                esParam.y(cVarJ.f92485b);
                esParam.u(cVarJ.f92484a);
                esParam.m(cVarJ.f92487d);
            }
        } else if (esParam.e() == ESStreamType.MP3) {
            int i12 = (pes[8] & 255) + 9;
            if (i12 + 3 > length || 255 != (pes[i12] & 255) || 240 != (pes[i12 + 1] & 240)) {
                return false;
            }
            e.c cVarJ2 = this.f69584i.j(pes, i12);
            if (cVarJ2 != null) {
                esParam.n(cVarJ2.f92486c);
                esParam.y(cVarJ2.f92485b);
                esParam.u(cVarJ2.f92484a);
                esParam.m(cVarJ2.f92487d);
            }
        } else {
            if (esParam.e() != ESStreamType.AAC) {
                v70.d.c("MPEGTSDemuxer", "know audio decode type!");
                return false;
            }
            int i13 = (pes[8] & 255) + 9;
            int i14 = i13 + 3;
            if (i14 > length) {
                return false;
            }
            if (255 != (pes[i13] & 255) || 240 != (pes[i13 + 1] & 240)) {
                return false;
            }
            int i15 = i13 + 2;
            int i16 = (pes[i15] & 60) >> 2;
            if (i16 == 0) {
                esParam.y(96000);
            } else if (1 == i16) {
                esParam.y(88200);
            } else if (2 == i16) {
                esParam.y(64000);
            } else if (3 == i16) {
                esParam.y(48000);
            } else if (4 == i16) {
                esParam.y(44100);
            } else if (5 == i16) {
                esParam.y(32000);
            } else if (6 == i16) {
                esParam.y(24000);
            } else if (7 == i16) {
                esParam.y(22050);
            } else if (8 == i16) {
                esParam.y(16000);
            } else if (9 == i16) {
                esParam.y(12000);
            } else if (10 == i16) {
                esParam.y(11025);
            } else if (11 == i16) {
                esParam.y(8000);
            } else {
                if (12 != i16) {
                    v70.d.c("MPEGTSDemuxer", "unkown audio frequency");
                    return false;
                }
                esParam.y(7350);
            }
            int i17 = ((pes[i15] & 1) << 2) + ((pes[i14] & 192) >> 6);
            if (i17 == 0) {
                esParam.n(0);
            } else if (1 == i17) {
                esParam.n(1);
            } else if (2 == i17) {
                esParam.n(2);
            } else if (3 == i17) {
                esParam.n(3);
            } else if (4 == i17) {
                esParam.n(4);
            } else if (5 == i17) {
                esParam.n(5);
            } else if (6 == i17) {
                esParam.n(6);
            } else {
                if (7 != i17) {
                    v70.d.c("MPEGTSDemuxer", "unknow audio channle num!");
                    return false;
                }
                esParam.n(8);
            }
        }
        return true;
    }

    private void a(byte[] data, int length, d program) {
        if (data == null || length <= 0 || length > program.f69627h.remaining()) {
            return;
        }
        program.f69627h.put(data, 0, length);
    }

    private void b(byte[] data, int length, d program) {
        if (data == null || length <= 0 || length > program.f69626g.remaining()) {
            return;
        }
        program.f69626g.put(data, 0, length);
    }

    private boolean c(byte[] es_data, int offset, ESStreamType encodeType) {
        return ESStreamType.H265 == encodeType ? o(es_data, offset) : m(es_data, offset);
    }

    private int d(int pid) {
        for (Map.Entry<Integer, d> entry : this.f69576a.entrySet()) {
            if (entry.getValue().f69620a == pid) {
                return entry.getKey().intValue();
            }
        }
        return -1;
    }

    private int[] e(byte[] data) {
        int length;
        if (data != null && data.length > 6) {
            int i11 = 0;
            boolean z11 = false;
            int i12 = 0;
            while (true) {
                if (i11 >= data.length - 5) {
                    length = 0;
                    break;
                }
                if (z11 || data[i11] != 0 || data[i11 + 1] != 0 || data[i11 + 2] != 0 || (data[i11 + 3] & 255) != 1 || (data[i11 + 4] & 31) != 6 || (data[i11 + 5] & 31) != 5) {
                    if (z11 && data[i11] == 0 && data[i11 + 1] == 0 && data[i11 + 2] == 0 && data[i11 + 3] == 1) {
                        length = i11 - i12;
                        break;
                    }
                } else {
                    i12 = i11;
                    z11 = true;
                }
                i11++;
            }
            if (z11 && length == 0) {
                length = data.length - i12;
            }
            if (z11) {
                return new int[]{i12, length};
            }
        }
        return null;
    }

    private String f(ESStreamType streamType) {
        switch (a.f69590a[streamType.ordinal()]) {
            case 1:
                return MediaMimeType.VIDEO_AVC;
            case 2:
                return MediaMimeType.VIDEO_HEVC;
            case 3:
                return MediaMimeType.AUDIO_G711_ALAW;
            case 4:
                return MediaMimeType.AUDIO_G711_MLAW;
            case 5:
                return MediaMimeType.AUDIO_RAW;
            case 6:
            case 7:
                return MediaMimeType.AUDIO_MPEG;
            case 8:
                return MediaMimeType.AUDIO_AAC;
            default:
                return "";
        }
    }

    private int g(byte[] tsData) {
        return h(tsData, 0);
    }

    private int h(byte[] tsData, int offset) {
        if (tsData == null || tsData.length + offset < 2) {
            return -1;
        }
        return ((((tsData[offset + 1] & 31) << 8) & 7936) + (tsData[offset + 2] & 255)) & 8191;
    }

    private d i() {
        return this.f69576a.get(Integer.valueOf(this.f69577b));
    }

    private int j() {
        d dVar = this.f69576a.get(Integer.valueOf(this.f69577b));
        if (dVar != null) {
            return dVar.f69622c;
        }
        return -1;
    }

    private int k() {
        d dVar = this.f69576a.get(Integer.valueOf(this.f69577b));
        if (dVar != null) {
            return dVar.f69621b;
        }
        return -1;
    }

    private ESFrameType l(byte[] es_data, int offset, ESStreamType encodeType) {
        return ESStreamType.H265 == encodeType ? p(es_data, offset) : n(es_data, offset);
    }

    private boolean m(byte[] es_data, int offset) {
        byte b11 = es_data[offset + 4];
        return (b11 & 31) == 5 || (b11 & 31) == 2 || (b11 & 31) == 7 || (b11 & 31) == 8;
    }

    private ESFrameType n(byte[] es_data, int offset) {
        if (es_data == null) {
            return ESFrameType.ES_FRAME_TYPE_INVALID;
        }
        ESFrameType eSFrameTypeValueOf = ESFrameType.valueOf(es_data[offset + 4] & 31);
        return eSFrameTypeValueOf != null ? eSFrameTypeValueOf : ESFrameType.ES_FRAME_TYPE_INVALID;
    }

    private boolean o(byte[] es_data, int offset) {
        byte b11 = es_data[offset + 4];
        return ((b11 & 126) >> 1) == 32 || ((b11 & 126) >> 1) == 33 || ((b11 & 126) >> 1) == 34 || ((b11 & 126) >> 1) == 19;
    }

    private ESFrameType p(byte[] es_data, int offset) {
        if (es_data == null) {
            return ESFrameType.ES_FRAME_TYPE_INVALID;
        }
        int i11 = (es_data[offset + 4] & 126) >> 1;
        if (i11 == 0) {
            return ESFrameType.H265_NALUTYPE_SLICEN;
        }
        if (i11 == 1) {
            return ESFrameType.H265_NALUTYPE_SLICER;
        }
        ESFrameType eSFrameTypeValueOf = ESFrameType.valueOf(i11);
        return eSFrameTypeValueOf != null ? eSFrameTypeValueOf : ESFrameType.ES_FRAME_TYPE_INVALID;
    }

    private boolean q(ESStreamType type, byte[] data) {
        if (ESStreamType.H264 == type) {
            if (data.length >= 5) {
                for (int i11 = 0; i11 < data.length - 4; i11++) {
                    if (data[i11] == 0 && data[i11 + 1] == 0 && data[i11 + 2] == 1 && (data[i11 + 3] & 31) == 7) {
                        return true;
                    }
                }
            }
        } else if (data.length >= 5) {
            for (int i12 = 0; i12 < data.length - 4; i12++) {
                if (data[i12] == 0 && data[i12 + 1] == 0 && data[i12 + 2] == 1 && ((data[i12 + 3] & 126) >> 1) == 32) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean r(ESStreamType type, byte[] data) {
        if (ESStreamType.H264 == type && data != null && data.length >= 6) {
            for (int i11 = 0; i11 < data.length - 5; i11++) {
                if (data[i11] == 0 && data[i11 + 1] == 0 && data[i11 + 2] == 0 && (data[i11 + 3] & 255) == 1 && (data[i11 + 4] & 31) == 6 && (data[i11 + 5] & 31) == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    private int s(byte high, byte low) {
        return (((high & 255) << 8) | (low & 255)) & 65535;
    }

    private boolean t(byte[] pes) {
        return pes != null && pes.length >= 3 && (pes[0] & 255) == 0 && (pes[1] & 255) == 0 && (pes[2] & 255) == 1;
    }

    private long u(byte high, byte low) {
        return (((high & 255) << 8) | (low & 255)) & 65535;
    }

    private boolean v(ByteBuffer data, int length) {
        if (data != null && length >= 4) {
            int i11 = length - 3;
            int i12 = 3;
            while (i11 >= 0) {
                if ((data.get(i12) & 255) != 1) {
                    i12++;
                    i11--;
                } else {
                    if ((data.get(i12 - 1) & 255) == 0 && (data.get(i12 - 2) & 255) == 0 && (data.get(i12 - 3) & 255) == 0) {
                        return true;
                    }
                    i12 += 4;
                    i11 -= 4;
                }
            }
        }
        return false;
    }

    private StreamMediaData w(byte[] data, com.tplink.libtpdemux.tsdemux.a esParam) {
        int[] iArrE;
        StreamMediaData streamMediaData = new StreamMediaData();
        streamMediaData.rawData = data;
        ESType eSTypeF = esParam.f();
        ESType eSType = ESType.ES_TYPE_VIDEO;
        streamMediaData.format = eSTypeF == eSType ? DataFormat.VIDEO_MP2T : DataFormat.AUDIO_MP2T;
        streamMediaData.mimeType = f(esParam.e());
        streamMediaData.isKeyFrame = esParam.k();
        streamMediaData.hasConfigInfo = q(esParam.e(), data);
        streamMediaData.channels = esParam.c();
        streamMediaData.samplesRate = esParam.i();
        streamMediaData.frameSize = esParam.g();
        streamMediaData.bitRate = esParam.b();
        int i11 = 0;
        if (esParam.f() == eSType) {
            if (this.f69585j == null) {
                this.f69585j = new i(esParam.j() * 1000000);
            }
            streamMediaData.playTimeMs = this.f69585j.e() / 1000;
            streamMediaData.ptsUs = this.f69585j.b(esParam.h());
            if (this.f69587l == null) {
                this.f69587l = new i(esParam.j() * 1000000);
            }
            streamMediaData.dtsUs = this.f69587l.b(esParam.d());
            if (streamMediaData.isKeyFrame) {
                v70.d.c("MPEGTSDemuxer", "last frameCount: " + this.f69583h + " timeOffset " + this.f69585j.d());
                this.f69583h = 0;
            }
            this.f69583h++;
        } else {
            if (this.f69586k == null) {
                this.f69586k = new i(esParam.j() * 1000000);
            }
            streamMediaData.playTimeMs = this.f69586k.e() / 1000;
            streamMediaData.ptsUs = this.f69586k.b(esParam.h());
            if (this.f69588m == null) {
                this.f69588m = new i(esParam.j() * 1000000);
            }
            streamMediaData.dtsUs = this.f69588m.b(esParam.d());
        }
        if (esParam.f() == eSType) {
            if (r(esParam.e(), data) && (iArrE = e(data)) != null && iArrE.length == 2) {
                int i12 = iArrE[0];
                int i13 = iArrE[1];
                byte[] bArr = new byte[i13];
                streamMediaData.sei = bArr;
                System.arraycopy(data, i12, bArr, 0, i13);
                if (data.length - i13 > 4) {
                    byte[] bArr2 = new byte[data.length - i13];
                    if (i12 > 4) {
                        System.arraycopy(data, 0, bArr2, 0, i12);
                        i11 = i12 + 0;
                    }
                    if ((data.length - i13) - i12 > 4) {
                        System.arraycopy(data, i13 + i12, bArr2, i11, (data.length - i13) - i12);
                    }
                    streamMediaData.rawData = bArr2;
                } else {
                    streamMediaData.rawData = new byte[0];
                }
            }
            int i14 = this.f69582g;
            if (i14 >= 0) {
                streamMediaData.panoramaIndex = i14;
                this.f69582g = -1;
            }
        }
        return streamMediaData;
    }

    private long x(byte[] tsData, int headOffset) {
        int i11 = tsData[headOffset] & 255;
        if (i11 == 1) {
            this.f69581f = (((long) (tsData[headOffset + 3] & 255)) * 72057594037927936L) + (((long) (tsData[headOffset + 4] & 255)) * 281474976710656L) + (((long) (tsData[headOffset + 5] & 255)) * 1099511627776L) + (((long) (tsData[headOffset + 6] & 255)) * 4294967296L) + (((long) (tsData[headOffset + 7] & 255)) * 16777216) + (((long) (tsData[headOffset + 8] & 255)) * PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) + (((long) (tsData[headOffset + 9] & 255)) * 256) + ((long) (tsData[headOffset + 10] & 255));
            v70.d.c("MPEGTSDemuxer", "lastUCT " + this.f69581f);
            return this.f69581f;
        }
        if (i11 == 17) {
            this.f69582g = tsData[headOffset + 1] & 255;
            return -1L;
        }
        if (i11 != 18) {
            return -1L;
        }
        StreamMediaData streamMediaData = new StreamMediaData();
        streamMediaData.rawData = new byte[0];
        streamMediaData.format = DataFormat.VOD_STREAM_FINISH;
        i iVar = this.f69585j;
        if (iVar != null) {
            streamMediaData.ptsUs = iVar.c();
            streamMediaData.playTimeMs = this.f69585j.e() / 1000;
        }
        i iVar2 = this.f69587l;
        if (iVar2 != null) {
            streamMediaData.dtsUs = iVar2.c();
        }
        this.f69589n.n(streamMediaData, this.f69577b);
        return -1L;
    }

    private com.tplink.libtpdemux.tsdemux.c y(byte[] pes, int pesLength) {
        if (!t(pes)) {
            return null;
        }
        com.tplink.libtpdemux.tsdemux.c cVar = new com.tplink.libtpdemux.tsdemux.c();
        int i11 = 0;
        cVar.f69594a = (pes[0] & 16711680) | (pes[1] & 65280) | (pes[2] & 255);
        byte b11 = pes[3];
        cVar.f69595b = b11;
        cVar.f69596c = b11;
        if ((b11 & 255) != 224 && (b11 & 255) != 192 && (b11 & 255) != 250 && (b11 & 255) != 253) {
            v70.d.c("MPEGTSDemuxer", "Abnormal Stream ID " + cVar.f69595b);
            cVar.B = true;
            return cVar;
        }
        cVar.f69597d = s(pes[4], pes[5]);
        int i12 = 6;
        if ((cVar.f69595b & 255) != 191) {
            byte b12 = pes[7];
            int i13 = (b12 & 192) >> 6;
            cVar.f69604k = i13;
            cVar.f69605l = (b12 & 32) >> 5;
            cVar.f69606m = (b12 & 16) >> 4;
            cVar.f69607n = (b12 & 8) >> 3;
            int i14 = pes[8];
            int i15 = 14;
            if (i13 == 2) {
                cVar.f69598e = pes[9] & 14;
                cVar.f69599f = u(pes[10], pes[11]) & 65534;
                long jU = (u(pes[12], pes[13]) >> 1) & 32767;
                cVar.f69600g = jU;
                i14 -= 5;
                long j11 = jU | (cVar.f69598e << 29) | (cVar.f69599f << 14);
                cVar.f69619z = j11;
                cVar.A = j11;
            } else if (i13 == 3) {
                cVar.f69598e = pes[9] & 14;
                cVar.f69599f = u(pes[10], pes[11]) & 65534;
                cVar.f69600g = (u(pes[12], pes[13]) >> 1) & 32767;
                cVar.f69601h = pes[14] & 14;
                cVar.f69602i = u(pes[15], pes[16]) & 65534;
                long jU2 = (u(pes[17], pes[18]) >> 1) & 32767;
                cVar.f69603j = jU2;
                i14 -= 10;
                cVar.f69619z = (cVar.f69598e << 29) | (cVar.f69599f << 14) | cVar.f69600g;
                cVar.A = jU2 | (cVar.f69601h << 29) | (cVar.f69602i << 14);
                i15 = 19;
            } else {
                i15 = 9;
            }
            int i16 = cVar.f69605l;
            if (i16 == 1) {
                i15 += 6;
                i14 -= 6;
            }
            if (i16 == 1) {
                i15 += 3;
                i14 -= 3;
            }
            if (cVar.f69607n == 1) {
                cVar.f69608o = (pes[i15] & 224) >> 5;
                i15++;
                i14--;
            }
            if (cVar.f69609p == 1) {
                i15++;
                i14--;
            }
            if (cVar.f69610q == 1) {
                i15++;
                i14 -= 2;
            }
            i11 = i14;
            i12 = i15;
            if (cVar.f69611r == 1) {
                int i17 = (pes[i12] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) >> 7;
                cVar.f69612s = i17;
                i12++;
                i11--;
                if (i17 == 1) {
                    i12 += 16;
                    i11 -= 16;
                }
                if (cVar.f69613t == 1) {
                    i12++;
                    i11--;
                }
                if (cVar.f69614u == 1) {
                    i12 += 2;
                    i11 -= 2;
                }
                if (cVar.f69615v == 1) {
                    i12 += 2;
                    i11 -= 2;
                }
                if (cVar.f69616w == 1) {
                    int i18 = pes[i12] & 127;
                    i12 = i12 + 1 + i18;
                    i11 = (i11 - 1) - i18;
                }
            }
        }
        int i19 = i12 + i11;
        cVar.f69617x = i19;
        int i21 = pesLength - i19;
        cVar.f69618y = i21;
        if (i19 < 0 || i21 < 0) {
            v70.d.c("MPEGTSDemuxer", "esOffset esLength invalid");
            cVar.B = true;
        }
        return cVar;
    }

    private void z(byte[] pktData) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        if (pktData != null) {
            int length = pktData.length;
            int i18 = BR.sortMode;
            if (188 > length) {
                return;
            }
            int length2 = pktData.length;
            System.arraycopy(pktData, 0, this.f69579d, 0, BR.sortMode);
            int i19 = length2 - 188;
            int i21 = 188;
            while (i19 >= 0) {
                c cVarA = A(this.f69579d, TSPacketType.TS_PACKET_TYPE_INVALID);
                int i22 = cVarA.f69591a;
                TSPacketType tSPacketType = cVarA.f69592b;
                int i23 = cVarA.f69593c;
                if (i22 == 0) {
                    if (TSPacketType.TS_PACKET_TYPE_PAT == tSPacketType) {
                        System.arraycopy(this.f69579d, i23, this.f69580e, 0, 188 - i23);
                        byte[] bArr = this.f69580e;
                        if ((bArr[0] & 255) == 0 && (bArr[5] & 1) != 0) {
                            int i24 = (((((bArr[1] & BinaryMemcacheOpcodes.PREPEND) & 255) << 8) + (bArr[2] & 255)) - 9) / 4;
                            if (this.f69578c) {
                                v70.d.c("MPEGTSDemuxer", "programCount " + i24);
                                this.f69578c = false;
                            }
                            for (int i25 = 0; i25 != i24; i25++) {
                                int i26 = (i25 * 4) + 8;
                                byte[] bArr2 = this.f69580e;
                                int i27 = (bArr2[i26] & 255) << 8;
                                int i28 = i26 + 1;
                                int i29 = (i27 + bArr2[i28]) & 255;
                                int iH = h(bArr2, i28);
                                if (this.f69576a.get(Integer.valueOf(i29)) == null) {
                                    this.f69576a.put(Integer.valueOf(i29), new d(iH));
                                }
                            }
                        } else if (i21 >= pktData.length || (i11 = i21 + BR.sortMode) > pktData.length) {
                            return;
                        } else {
                            System.arraycopy(pktData, i21, this.f69579d, 0, i18);
                        }
                    } else if (TSPacketType.TS_PACKET_TYPE_PMT == tSPacketType) {
                        d dVarI = i();
                        if (dVarI == null) {
                            return;
                        }
                        byte[] bArr3 = dVarI.f69628i;
                        System.arraycopy(this.f69579d, i23, bArr3, 0, 188 - i23);
                        if (2 == (bArr3[0] & 255) && (bArr3[5] & 1) != 0) {
                            int i31 = ((((bArr3[1] & BinaryMemcacheOpcodes.PREPEND) & 255) << 8) + (bArr3[2] & 255)) - 13;
                            int i32 = 12;
                            while (i31 > 0) {
                                if ((bArr3[i32] & 255) == 27) {
                                    dVarI.f69621b = h(bArr3, i32);
                                    dVarI.f69623d.s(ESStreamType.H264);
                                }
                                if ((bArr3[i32] & 255) == 36) {
                                    dVarI.f69621b = h(bArr3, i32);
                                    dVarI.f69623d.s(ESStreamType.H265);
                                }
                                if ((bArr3[i32] & 255) == 15) {
                                    dVarI.f69622c = h(bArr3, i32);
                                    dVarI.f69624e.s(ESStreamType.AAC);
                                }
                                if ((bArr3[i32] & 255) == 144) {
                                    dVarI.f69622c = h(bArr3, i32);
                                    dVarI.f69624e.s(ESStreamType.PCMA);
                                }
                                if ((bArr3[i32] & 255) == 145) {
                                    dVarI.f69622c = h(bArr3, i32);
                                    dVarI.f69624e.s(ESStreamType.PCMU);
                                }
                                if ((bArr3[i32] & 255) == 4) {
                                    dVarI.f69622c = h(bArr3, i32);
                                    dVarI.f69624e.s(ESStreamType.MP2);
                                }
                                if ((bArr3[i32] & 255) == 3) {
                                    dVarI.f69622c = h(bArr3, i32);
                                    dVarI.f69624e.s(ESStreamType.MP3);
                                }
                                int i33 = (bArr3[i32 + 3] & BinaryMemcacheOpcodes.PREPEND) + (bArr3[i32 + 4] & 255);
                                i32 += i33 + 4 + 1;
                                i31 = ((i31 - i33) - 4) - 1;
                            }
                        } else {
                            if (i21 >= pktData.length) {
                                return;
                            }
                            i17 = i21 + BR.sortMode;
                            if (i17 > pktData.length) {
                                v70.d.c("MPEGTSDemuxer", "out of range 232");
                                return;
                            }
                            System.arraycopy(pktData, i21, this.f69579d, 0, BR.sortMode);
                            i19 -= 188;
                            i21 = i17;
                            i18 = BR.sortMode;
                        }
                    } else if (TSPacketType.TS_PACKET_TYPE_VIDEO == tSPacketType) {
                        d dVarI2 = i();
                        if (dVarI2 == null) {
                            return;
                        }
                        byte[] bArr4 = dVarI2.f69629j;
                        byte[] bArr5 = dVarI2.f69630k;
                        int i34 = 188 - i23;
                        System.arraycopy(this.f69579d, i23, bArr4, 0, i34);
                        com.tplink.libtpdemux.tsdemux.c cVarY = y(bArr4, i34);
                        if (cVarY != null) {
                            i14 = cVarY.f69617x;
                            i13 = cVarY.f69618y;
                        } else {
                            i13 = i34;
                            i14 = 0;
                        }
                        if (cVarY == null || !cVarY.B) {
                            System.arraycopy(bArr4, i14, bArr5, 0, i13);
                        }
                        if (cVarY == null) {
                            b(bArr5, i13, dVarI2);
                        } else if (!cVarY.B) {
                            com.tplink.libtpdemux.tsdemux.a aVar = dVarI2.f69623d;
                            ByteBuffer byteBuffer = dVarI2.f69626g;
                            if (v(byteBuffer, byteBuffer.position())) {
                                aVar.t(ESType.ES_TYPE_VIDEO);
                                if (this.f69589n != null) {
                                    dVarI2.f69626g.flip();
                                    byte[] bArr6 = new byte[dVarI2.f69626g.remaining()];
                                    dVarI2.f69626g.get(bArr6);
                                    ESStreamType eSStreamTypeE = aVar.e();
                                    aVar.w(c(bArr6, 0, eSStreamTypeE));
                                    aVar.v(l(bArr6, 0, eSStreamTypeE));
                                    aVar.B(this.f69581f);
                                    aVar.x(cVarY.f69619z);
                                    long j11 = cVarY.A;
                                    if (j11 <= 0) {
                                        j11 = cVarY.f69619z;
                                    }
                                    aVar.r(j11);
                                    this.f69589n.n(w(bArr6, aVar), this.f69577b);
                                    aVar.l();
                                }
                            }
                            dVarI2.f69626g.clear();
                            aVar.w(false);
                            b(bArr5, i13, dVarI2);
                        }
                    } else if (TSPacketType.TS_PACKET_TYPE_AUDIO == tSPacketType) {
                        d dVarI3 = i();
                        if (dVarI3 == null) {
                            return;
                        }
                        byte[] bArr7 = dVarI3.f69629j;
                        byte[] bArr8 = dVarI3.f69630k;
                        int i35 = 188 - i23;
                        System.arraycopy(this.f69579d, i23, bArr7, 0, i35);
                        if (dVarI3.f69625f) {
                            F(bArr7, i35, dVarI3.f69624e);
                            com.tplink.libtpdemux.tsdemux.c cVarY2 = y(bArr7, i35);
                            if (cVarY2 != null) {
                                i16 = cVarY2.f69617x;
                                i15 = cVarY2.f69618y;
                            } else {
                                i15 = i35;
                                i16 = 0;
                            }
                            if (cVarY2 == null || !cVarY2.B) {
                                System.arraycopy(bArr7, i16, bArr8, 0, i15);
                            }
                            if (cVarY2 == null) {
                                a(bArr8, i15, dVarI3);
                            } else if (!cVarY2.B) {
                                com.tplink.libtpdemux.tsdemux.a aVar2 = dVarI3.f69624e;
                                aVar2.t(ESType.ES_TYPE_AUDIO);
                                if (this.f69589n != null) {
                                    dVarI3.f69627h.flip();
                                    byte[] bArr9 = new byte[dVarI3.f69627h.remaining()];
                                    dVarI3.f69627h.get(bArr9);
                                    aVar2.B(this.f69581f);
                                    aVar2.x(cVarY2.f69619z);
                                    long j12 = cVarY2.A;
                                    if (j12 <= 0) {
                                        j12 = cVarY2.f69619z;
                                    }
                                    aVar2.r(j12);
                                    this.f69589n.n(w(bArr9, aVar2), this.f69577b);
                                    aVar2.l();
                                }
                                dVarI3.f69627h.clear();
                                a(bArr8, i15, dVarI3);
                            }
                        } else if (F(bArr7, i35, dVarI3.f69624e)) {
                            dVarI3.f69625f = true;
                            i18 = BR.sortMode;
                        } else {
                            if (i21 >= pktData.length || (i17 = i21 + BR.sortMode) > pktData.length) {
                                return;
                            }
                            System.arraycopy(pktData, i21, this.f69579d, 0, BR.sortMode);
                            i19 -= 188;
                            i21 = i17;
                            i18 = BR.sortMode;
                        }
                    } else {
                        v70.d.c("MPEGTSDemuxer", "unknow ts format");
                    }
                    if (i21 >= pktData.length || (i12 = i21 + BR.sortMode) > pktData.length) {
                        return;
                    }
                    System.arraycopy(pktData, i21, this.f69579d, 0, BR.sortMode);
                    i19 -= 188;
                    i21 = i12;
                    i18 = 188;
                } else if (i21 >= pktData.length || (i11 = i21 + BR.sortMode) > pktData.length) {
                    return;
                } else {
                    System.arraycopy(pktData, i21, this.f69579d, 0, i18);
                }
                i19 -= 188;
                i21 = i11;
            }
        }
    }

    public void B(byte[] raw, int length) {
        try {
            if (raw.length > length) {
                raw = Arrays.copyOf(raw, length);
            }
            z(raw);
        } catch (Exception e11) {
            e11.printStackTrace();
            v70.d.e("MPEGTSDemuxer", "parser:" + e11);
        }
    }

    public void C() {
        this.f69576a.clear();
        this.f69582g = -1;
    }

    public void D() {
        i iVar = this.f69585j;
        if (iVar != null) {
            iVar.g(this.f69581f * 1000000);
        }
        i iVar2 = this.f69586k;
        if (iVar2 != null) {
            iVar2.g(this.f69581f * 1000000);
        }
        i iVar3 = this.f69587l;
        if (iVar3 != null) {
            iVar3.g(this.f69581f * 1000000);
        }
        i iVar4 = this.f69588m;
        if (iVar4 != null) {
            iVar4.g(this.f69581f * 1000000);
        }
    }

    public void E(InterfaceC0414b callback) {
        this.f69589n = callback;
    }
}
