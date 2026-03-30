package x40;

import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttException;

/* JADX INFO: compiled from: MP3TrackReader.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f92472a = {44100, 48000, 32000};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final short[][][] f92473b = {new short[][]{new short[]{0, 32, 64, 96, MqttException.REASON_CODE_SUBSCRIBE_FAILED, 160, 192, 224, Http2CodecUtil.MAX_WEIGHT, 288, 320, 352, 384, 416, 448}, new short[]{0, 32, 48, 56, 64, 80, 96, 112, MqttException.REASON_CODE_SUBSCRIBE_FAILED, 160, 192, 224, Http2CodecUtil.MAX_WEIGHT, 320, 384}, new short[]{0, 32, 40, 48, 56, 64, 80, 96, 112, MqttException.REASON_CODE_SUBSCRIBE_FAILED, 160, 192, 224, Http2CodecUtil.MAX_WEIGHT, 320}}, new short[][]{new short[]{0, 32, 48, 56, 64, 80, 96, 112, MqttException.REASON_CODE_SUBSCRIBE_FAILED, 144, 160, 176, 192, 224, Http2CodecUtil.MAX_WEIGHT}, new short[]{0, 8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, MqttException.REASON_CODE_SUBSCRIBE_FAILED, 144, 160}, new short[]{0, 8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, MqttException.REASON_CODE_SUBSCRIBE_FAILED, 144, 160}}};

    /* JADX INFO: compiled from: MP3TrackReader.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f92475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f92476c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f92477d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f92478e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f92479f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f92480g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f92481h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f92482i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f92483j;

        private b() {
        }
    }

    /* JADX INFO: compiled from: MP3TrackReader.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f92484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f92485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f92486c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f92487d;

        public c(int frameSize, int sampleRate, int channels, int bitRate) {
            this.f92484a = frameSize;
            this.f92485b = sampleRate;
            this.f92486c = channels;
            this.f92487d = bitRate;
        }
    }

    private boolean a(int header) {
        return ((header & (-2097152)) != -2097152 || ((header >> 17) & 3) == 0 || ((header >> 12) & 15) == 15 || ((header >> 10) & 3) == 3) ? false : true;
    }

    private b b(int header) {
        int i11;
        int i12;
        if (!a(header)) {
            return null;
        }
        b bVar = new b();
        if ((1048576 & header) != 0) {
            i11 = 0;
            bVar.f92483j = (524288 & header) != 0 ? 0 : 1;
        } else {
            bVar.f92483j = 1;
            i11 = 1;
        }
        int i13 = 4 - ((header >> 17) & 3);
        bVar.f92476c = i13;
        int i14 = (header >> 10) & 3;
        int i15 = f92472a[i14];
        int i16 = bVar.f92483j;
        int i17 = i15 >> (i16 + i11);
        bVar.f92478e = i14 + ((i11 + i16) * 3);
        bVar.f92475b = ((header >> 16) & 1) ^ 1;
        bVar.f92477d = i17;
        int i18 = (header >> 12) & 15;
        int i19 = (header >> 9) & 1;
        int i21 = (header >> 6) & 3;
        bVar.f92481h = i21;
        bVar.f92482i = (header >> 4) & 3;
        if (i21 == 3) {
            bVar.f92480g = 1;
        } else {
            bVar.f92480g = 2;
        }
        if (i18 == 0) {
            return null;
        }
        short s11 = f92473b[i16][i13 - 1][i18];
        bVar.f92479f = s11 * 1000;
        if (i13 != 1) {
            i12 = (i13 != 2 ? (s11 * 144000) / (i17 << i16) : (s11 * 144000) / i17) + i19;
        } else {
            i12 = (((s11 * 12000) / i17) + i19) * 4;
        }
        bVar.f92474a = i12;
        return bVar;
    }

    private int c(int header) {
        b bVarB = b(header);
        if (bVarB != null) {
            return bVarB.f92479f;
        }
        return 0;
    }

    private int e(int header) {
        b bVarB = b(header);
        if (bVarB != null) {
            return bVarB.f92480g;
        }
        return 0;
    }

    private int g(ByteBuffer bb2) {
        return ((bb2.get(0) & 255) * 16777216) + ((bb2.get(1) & 255) * 65536) + ((bb2.get(2) & 255) * 256) + (bb2.get(3) & 255);
    }

    private int h(byte[] mp3, int startIndex) {
        return ((mp3[startIndex] & 255) * 16777216) + ((mp3[startIndex + 1] & 255) * 65536) + ((mp3[startIndex + 2] & 255) * 256) + (mp3[startIndex + 3] & 255);
    }

    private c i(int header) {
        b bVarB = b(header);
        if (bVarB != null) {
            return new c(bVarB.f92474a, bVarB.f92477d, bVarB.f92480g, bVarB.f92479f);
        }
        return null;
    }

    private int k(int header) {
        b bVarB = b(header);
        if (bVarB != null) {
            return bVarB.f92477d;
        }
        return 0;
    }

    private b m(n4.a channel) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        while (byteBufferAllocate.position() < 4) {
            if (channel.read(byteBufferAllocate) == -1) {
                return null;
            }
        }
        if (byteBufferAllocate.get(0) == 84 && byteBufferAllocate.get(1) == 65 && byteBufferAllocate.get(2) == 71) {
            return null;
        }
        return b(g(byteBufferAllocate));
    }

    public int d(byte[] mp3, int startIndex) {
        return c(h(mp3, startIndex));
    }

    public int f(byte[] mp3, int startIndex) {
        return e(h(mp3, startIndex));
    }

    public c j(byte[] mp3, int startIndex) {
        return i(h(mp3, startIndex));
    }

    public int l(byte[] mp3, int startIndex) {
        return k(h(mp3, startIndex));
    }

    public List<ByteBuffer> n(n4.a channel) throws IOException {
        LinkedList linkedList = new LinkedList();
        while (true) {
            long jPosition = channel.position();
            b bVarM = m(channel);
            if (bVarM == null) {
                return linkedList;
            }
            channel.position(jPosition);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bVarM.f92474a);
            channel.read(byteBufferAllocate);
            byteBufferAllocate.rewind();
            linkedList.add(byteBufferAllocate);
        }
    }
}
