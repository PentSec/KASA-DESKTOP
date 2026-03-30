package p2;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import androidx.work.WorkRequest;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.t;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.firebase.FirebaseError;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import k2.h;
import k2.i;
import k2.j;
import k2.m;
import k2.v;
import k2.w;
import k2.y;

/* JADX INFO: compiled from: MatroskaExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements h {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final m f86142b0 = new m() { // from class: p2.d
        @Override // k2.m
        public final h[] c() {
            return e.A();
        }
    };

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final byte[] f86143c0 = {49, 10, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA, 48, 48, 48, 10};

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final byte[] f86144d0 = s0.g0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final byte[] f86145e0 = {68, 105, 97, 108, 111, 103, 117, 101, HttpConstants.COLON, 32, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final UUID f86146f0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final Map<String, Integer> f86147g0;
    private long A;
    private long B;

    @Nullable
    private t C;

    @Nullable
    private t D;
    private boolean E;
    private boolean F;
    private int G;
    private long H;
    private long I;
    private int J;
    private int K;
    private int[] L;
    private int M;
    private int N;
    private int O;
    private int P;
    private boolean Q;
    private int R;
    private int S;
    private int T;
    private boolean U;
    private boolean V;
    private boolean W;
    private int X;
    private byte Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p2.c f86148a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private j f86149a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f86150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<c> f86151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f86152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f86153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d0 f86154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d0 f86155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d0 f86156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d0 f86157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d0 f86158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d0 f86159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d0 f86160l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final d0 f86161m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final d0 f86162n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ByteBuffer f86163o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f86164p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f86165q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f86166r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f86167s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f86168t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    private c f86169u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f86170v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f86171w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f86172x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f86173y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f86174z;

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    private final class b implements p2.b {
        private b() {
        }

        @Override // p2.b
        public void a(int id2) throws ParserException {
            e.this.o(id2);
        }

        @Override // p2.b
        public void b(int id2, double value) throws ParserException {
            e.this.r(id2, value);
        }

        @Override // p2.b
        public void c(int id2, long value) throws ParserException {
            e.this.x(id2, value);
        }

        @Override // p2.b
        public void d(int id2, int contentsSize, i input) throws IOException {
            e.this.l(id2, contentsSize, input);
        }

        @Override // p2.b
        public void e(int id2, String value) throws ParserException {
            e.this.H(id2, value);
        }

        @Override // p2.b
        public void f(int id2, long contentPosition, long contentSize) throws ParserException {
            e.this.G(id2, contentPosition, contentSize);
        }

        @Override // p2.b
        public int g(int id2) {
            return e.this.u(id2);
        }

        @Override // p2.b
        public boolean h(int id2) {
            return e.this.z(id2);
        }
    }

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    private static final class c {
        public int A;
        public int B;
        public int C;
        public float D;
        public float E;
        public float F;
        public float G;
        public float H;
        public float I;
        public float J;
        public float K;
        public float L;
        public float M;
        public byte[] N;
        public int O;
        public int P;
        public int Q;
        public long R;
        public long S;
        public d T;
        public boolean U;
        public boolean V;
        private String W;
        public y X;
        public int Y;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f86176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f86177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f86178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f86179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f86180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f86181f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f86182g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f86183h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f86184i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public y.a f86185j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f86186k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public DrmInitData f86187l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f86188m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f86189n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f86190o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f86191p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f86192q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f86193r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f86194s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f86195t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f86196u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public byte[] f86197v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f86198w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f86199x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f86200y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f86201z;

        private c() {
            this.f86188m = -1;
            this.f86189n = -1;
            this.f86190o = -1;
            this.f86191p = -1;
            this.f86192q = 0;
            this.f86193r = -1;
            this.f86194s = 0.0f;
            this.f86195t = 0.0f;
            this.f86196u = 0.0f;
            this.f86197v = null;
            this.f86198w = -1;
            this.f86199x = false;
            this.f86200y = -1;
            this.f86201z = -1;
            this.A = -1;
            this.B = 1000;
            this.C = 200;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = -1.0f;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = -1.0f;
            this.K = -1.0f;
            this.L = -1.0f;
            this.M = -1.0f;
            this.O = 1;
            this.P = -1;
            this.Q = 8000;
            this.R = 0L;
            this.S = 0L;
            this.V = true;
            this.W = "eng";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e() {
            com.google.android.exoplayer2.util.a.e(this.X);
        }

        private byte[] f(String codecId) throws ParserException {
            byte[] bArr = this.f86186k;
            if (bArr != null) {
                return bArr;
            }
            String strValueOf = String.valueOf(codecId);
            throw ParserException.createForMalformedContainer(strValueOf.length() != 0 ? "Missing CodecPrivate for codec ".concat(strValueOf) : new String("Missing CodecPrivate for codec "), null);
        }

        @Nullable
        private byte[] g() {
            if (this.D == -1.0f || this.E == -1.0f || this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f || this.M == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.D * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.L + 0.5f));
            byteBufferOrder.putShort((short) (this.M + 0.5f));
            byteBufferOrder.putShort((short) this.B);
            byteBufferOrder.putShort((short) this.C);
            return bArr;
        }

        private static Pair<String, List<byte[]>> j(d0 buffer) throws ParserException {
            try {
                buffer.Q(16);
                long jT = buffer.t();
                if (jT == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (jT == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (jT != 826496599) {
                    s.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArrD = buffer.d();
                for (int iE = buffer.e() + 20; iE < bArrD.length - 4; iE++) {
                    if (bArrD[iE] == 0 && bArrD[iE + 1] == 0 && bArrD[iE + 2] == 1 && bArrD[iE + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrD, iE, bArrD.length)));
                    }
                }
                throw ParserException.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
            }
        }

        private static boolean k(d0 buffer) throws ParserException {
            try {
                int iV = buffer.v();
                if (iV == 1) {
                    return true;
                }
                if (iV != 65534) {
                    return false;
                }
                buffer.P(24);
                if (buffer.w() == e.f86146f0.getMostSignificantBits()) {
                    if (buffer.w() == e.f86146f0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing MS/ACM codec private", null);
            }
        }

        private static List<byte[]> l(byte[] codecPrivate) throws ParserException {
            int i11;
            int i12;
            try {
                if (codecPrivate[0] != 2) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i13 = 0;
                int i14 = 1;
                while (true) {
                    i11 = codecPrivate[i14];
                    if ((i11 & 255) != 255) {
                        break;
                    }
                    i13 += 255;
                    i14++;
                }
                int i15 = i14 + 1;
                int i16 = i13 + (i11 & 255);
                int i17 = 0;
                while (true) {
                    i12 = codecPrivate[i15];
                    if ((i12 & 255) != 255) {
                        break;
                    }
                    i17 += 255;
                    i15++;
                }
                int i18 = i15 + 1;
                int i19 = i17 + (i12 & 255);
                if (codecPrivate[i18] != 1) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr = new byte[i16];
                System.arraycopy(codecPrivate, i18, bArr, 0, i16);
                int i21 = i18 + i16;
                if (codecPrivate[i21] != 3) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i22 = i21 + i19;
                if (codecPrivate[i22] != 5) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[codecPrivate.length - i22];
                System.arraycopy(codecPrivate, i22, bArr2, 0, codecPrivate.length - i22);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr);
                arrayList.add(bArr2);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:200:0x0445  */
        /* JADX WARN: Removed duplicated region for block: B:205:0x045d  */
        /* JADX WARN: Removed duplicated region for block: B:206:0x045f  */
        /* JADX WARN: Removed duplicated region for block: B:209:0x046c  */
        /* JADX WARN: Removed duplicated region for block: B:210:0x047e  */
        /* JADX WARN: Removed duplicated region for block: B:258:0x0534  */
        /* JADX WARN: Removed duplicated region for block: B:275:0x0587  */
        /* JADX WARN: Removed duplicated region for block: B:4:0x0015  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void h(k2.j r20, int r21) throws com.google.android.exoplayer2.ParserException {
            /*
                Method dump skipped, instruction units count: 1686
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p2.e.c.h(k2.j, int):void");
        }

        public void i() {
            d dVar = this.T;
            if (dVar != null) {
                dVar.a(this);
            }
        }

        public void m() {
            d dVar = this.T;
            if (dVar != null) {
                dVar.b();
            }
        }
    }

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f86202a = new byte[10];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f86203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f86204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f86205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f86206e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f86207f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f86208g;

        public void a(c track) {
            if (this.f86204c > 0) {
                track.X.a(this.f86205d, this.f86206e, this.f86207f, this.f86208g, track.f86185j);
                this.f86204c = 0;
            }
        }

        public void b() {
            this.f86203b = false;
            this.f86204c = 0;
        }

        public void c(c track, long timeUs, int flags, int size, int offset) {
            if (this.f86203b) {
                int i11 = this.f86204c;
                int i12 = i11 + 1;
                this.f86204c = i12;
                if (i11 == 0) {
                    this.f86205d = timeUs;
                    this.f86206e = flags;
                    this.f86207f = 0;
                }
                this.f86207f += size;
                this.f86208g = offset;
                if (i12 >= 16) {
                    a(track);
                }
            }
        }

        public void d(i input) throws IOException {
            if (this.f86203b) {
                return;
            }
            input.g(this.f86202a, 0, 10);
            input.i();
            if (com.google.android.exoplayer2.audio.b.i(this.f86202a) == 0) {
                return;
            }
            this.f86203b = true;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", Integer.valueOf(SubsamplingScaleImageView.ORIENTATION_270));
        f86147g0 = Collections.unmodifiableMap(map);
    }

    public e() {
        this(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h[] A() {
        return new h[]{new e()};
    }

    private boolean B(v seekPosition, long currentPosition) {
        if (this.f86173y) {
            this.A = currentPosition;
            seekPosition.f80553a = this.f86174z;
            this.f86173y = false;
            return true;
        }
        if (this.f86170v) {
            long j11 = this.A;
            if (j11 != -1) {
                seekPosition.f80553a = j11;
                this.A = -1L;
                return true;
            }
        }
        return false;
    }

    private void C(i input, int requiredLength) throws IOException {
        if (this.f86155g.f() >= requiredLength) {
            return;
        }
        if (this.f86155g.b() < requiredLength) {
            d0 d0Var = this.f86155g;
            d0Var.c(Math.max(d0Var.b() * 2, requiredLength));
        }
        input.readFully(this.f86155g.d(), this.f86155g.f(), requiredLength - this.f86155g.f());
        this.f86155g.O(requiredLength);
    }

    private void D() {
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = 0;
        this.Y = (byte) 0;
        this.Z = false;
        this.f86158j.L(0);
    }

    private long E(long unscaledTimecode) throws ParserException {
        long j11 = this.f86166r;
        if (j11 != -9223372036854775807L) {
            return s0.E0(unscaledTimecode, j11, 1000L);
        }
        throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void F(String codecId, long durationUs, byte[] subtitleData) {
        byte[] bArrS;
        int i11;
        codecId.hashCode();
        if (codecId.equals("S_TEXT/ASS")) {
            bArrS = s(durationUs, "%01d:%02d:%02d:%02d", WorkRequest.MIN_BACKOFF_MILLIS);
            i11 = 21;
        } else {
            if (!codecId.equals("S_TEXT/UTF8")) {
                throw new IllegalArgumentException();
            }
            bArrS = s(durationUs, "%02d:%02d:%02d,%03d", 1000L);
            i11 = 19;
        }
        System.arraycopy(bArrS, 0, subtitleData, i11, bArrS.length);
    }

    private int I(i input, c track, int size) throws IOException {
        int i11;
        if ("S_TEXT/UTF8".equals(track.f86177b)) {
            J(input, f86143c0, size);
            return q();
        }
        if ("S_TEXT/ASS".equals(track.f86177b)) {
            J(input, f86145e0, size);
            return q();
        }
        y yVar = track.X;
        if (!this.U) {
            if (track.f86183h) {
                this.O &= -1073741825;
                if (!this.V) {
                    input.readFully(this.f86155g.d(), 0, 1);
                    this.R++;
                    if ((this.f86155g.d()[0] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 128) {
                        throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.Y = this.f86155g.d()[0];
                    this.V = true;
                }
                byte b11 = this.Y;
                if ((b11 & 1) == 1) {
                    boolean z11 = (b11 & 2) == 2;
                    this.O |= 1073741824;
                    if (!this.Z) {
                        input.readFully(this.f86160l.d(), 0, 8);
                        this.R += 8;
                        this.Z = true;
                        this.f86155g.d()[0] = (byte) ((z11 ? 128 : 0) | 8);
                        this.f86155g.P(0);
                        yVar.f(this.f86155g, 1, 1);
                        this.S++;
                        this.f86160l.P(0);
                        yVar.f(this.f86160l, 8, 1);
                        this.S += 8;
                    }
                    if (z11) {
                        if (!this.W) {
                            input.readFully(this.f86155g.d(), 0, 1);
                            this.R++;
                            this.f86155g.P(0);
                            this.X = this.f86155g.D();
                            this.W = true;
                        }
                        int i12 = this.X * 4;
                        this.f86155g.L(i12);
                        input.readFully(this.f86155g.d(), 0, i12);
                        this.R += i12;
                        short s11 = (short) ((this.X / 2) + 1);
                        int i13 = (s11 * 6) + 2;
                        ByteBuffer byteBuffer = this.f86163o;
                        if (byteBuffer == null || byteBuffer.capacity() < i13) {
                            this.f86163o = ByteBuffer.allocate(i13);
                        }
                        this.f86163o.position(0);
                        this.f86163o.putShort(s11);
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            i11 = this.X;
                            if (i14 >= i11) {
                                break;
                            }
                            int iH = this.f86155g.H();
                            if (i14 % 2 == 0) {
                                this.f86163o.putShort((short) (iH - i15));
                            } else {
                                this.f86163o.putInt(iH - i15);
                            }
                            i14++;
                            i15 = iH;
                        }
                        int i16 = (size - this.R) - i15;
                        if (i11 % 2 == 1) {
                            this.f86163o.putInt(i16);
                        } else {
                            this.f86163o.putShort((short) i16);
                            this.f86163o.putInt(0);
                        }
                        this.f86161m.N(this.f86163o.array(), i13);
                        yVar.f(this.f86161m, i13, 1);
                        this.S += i13;
                    }
                }
            } else {
                byte[] bArr = track.f86184i;
                if (bArr != null) {
                    this.f86158j.N(bArr, bArr.length);
                }
            }
            if (track.f86181f > 0) {
                this.O |= 268435456;
                this.f86162n.L(0);
                this.f86155g.L(4);
                this.f86155g.d()[0] = (byte) ((size >> 24) & 255);
                this.f86155g.d()[1] = (byte) ((size >> 16) & 255);
                this.f86155g.d()[2] = (byte) ((size >> 8) & 255);
                this.f86155g.d()[3] = (byte) (size & 255);
                yVar.f(this.f86155g, 4, 2);
                this.S += 4;
            }
            this.U = true;
        }
        int iF = size + this.f86158j.f();
        if (!"V_MPEG4/ISO/AVC".equals(track.f86177b) && !"V_MPEGH/ISO/HEVC".equals(track.f86177b)) {
            if (track.T != null) {
                com.google.android.exoplayer2.util.a.g(this.f86158j.f() == 0);
                track.T.d(input);
            }
            while (true) {
                int i17 = this.R;
                if (i17 >= iF) {
                    break;
                }
                int iK = K(input, yVar, iF - i17);
                this.R += iK;
                this.S += iK;
            }
        } else {
            byte[] bArrD = this.f86154f.d();
            bArrD[0] = 0;
            bArrD[1] = 0;
            bArrD[2] = 0;
            int i18 = track.Y;
            int i19 = 4 - i18;
            while (this.R < iF) {
                int i21 = this.T;
                if (i21 == 0) {
                    L(input, bArrD, i19, i18);
                    this.R += i18;
                    this.f86154f.P(0);
                    this.T = this.f86154f.H();
                    this.f86153e.P(0);
                    yVar.b(this.f86153e, 4);
                    this.S += 4;
                } else {
                    int iK2 = K(input, yVar, i21);
                    this.R += iK2;
                    this.S += iK2;
                    this.T -= iK2;
                }
            }
        }
        if ("A_VORBIS".equals(track.f86177b)) {
            this.f86156h.P(0);
            yVar.b(this.f86156h, 4);
            this.S += 4;
        }
        return q();
    }

    private void J(i input, byte[] samplePrefix, int size) throws IOException {
        int length = samplePrefix.length + size;
        if (this.f86159k.b() < length) {
            this.f86159k.M(Arrays.copyOf(samplePrefix, length + size));
        } else {
            System.arraycopy(samplePrefix, 0, this.f86159k.d(), 0, samplePrefix.length);
        }
        input.readFully(this.f86159k.d(), samplePrefix.length, size);
        this.f86159k.P(0);
        this.f86159k.O(length);
    }

    private int K(i input, y output, int length) throws IOException {
        int iA = this.f86158j.a();
        if (iA <= 0) {
            return output.e(input, length, false);
        }
        int iMin = Math.min(length, iA);
        output.b(this.f86158j, iMin);
        return iMin;
    }

    private void L(i input, byte[] target, int offset, int length) throws IOException {
        int iMin = Math.min(length, this.f86158j.a());
        input.readFully(target, offset + iMin, length - iMin);
        if (iMin > 0) {
            this.f86158j.j(target, offset, iMin);
        }
    }

    private void i(int id2) throws ParserException {
        if (this.C == null || this.D == null) {
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Element ");
            sb2.append(id2);
            sb2.append(" must be in a Cues");
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
    }

    private void j(int id2) throws ParserException {
        if (this.f86169u != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(43);
        sb2.append("Element ");
        sb2.append(id2);
        sb2.append(" must be in a TrackEntry");
        throw ParserException.createForMalformedContainer(sb2.toString(), null);
    }

    private void k() {
        com.google.android.exoplayer2.util.a.i(this.f86149a0);
    }

    private w m(@Nullable t cueTimesUs, @Nullable t cueClusterPositions) {
        int i11;
        if (this.f86165q == -1 || this.f86168t == -9223372036854775807L || cueTimesUs == null || cueTimesUs.c() == 0 || cueClusterPositions == null || cueClusterPositions.c() != cueTimesUs.c()) {
            return new w.b(this.f86168t);
        }
        int iC = cueTimesUs.c();
        int[] iArrCopyOf = new int[iC];
        long[] jArrCopyOf = new long[iC];
        long[] jArrCopyOf2 = new long[iC];
        long[] jArrCopyOf3 = new long[iC];
        int i12 = 0;
        for (int i13 = 0; i13 < iC; i13++) {
            jArrCopyOf3[i13] = cueTimesUs.b(i13);
            jArrCopyOf[i13] = this.f86165q + cueClusterPositions.b(i13);
        }
        while (true) {
            i11 = iC - 1;
            if (i12 >= i11) {
                break;
            }
            int i14 = i12 + 1;
            iArrCopyOf[i12] = (int) (jArrCopyOf[i14] - jArrCopyOf[i12]);
            jArrCopyOf2[i12] = jArrCopyOf3[i14] - jArrCopyOf3[i12];
            i12 = i14;
        }
        iArrCopyOf[i11] = (int) ((this.f86165q + this.f86164p) - jArrCopyOf[i11]);
        long j11 = this.f86168t - jArrCopyOf3[i11];
        jArrCopyOf2[i11] = j11;
        if (j11 <= 0) {
            StringBuilder sb2 = new StringBuilder(72);
            sb2.append("Discarding last cue point with unexpected duration: ");
            sb2.append(j11);
            s.h("MatroskaExtractor", sb2.toString());
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i11);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i11);
        }
        return new k2.c(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    private void n(c track, long timeUs, int flags, int size, int offset) {
        d dVar = track.T;
        if (dVar != null) {
            dVar.c(track, timeUs, flags, size, offset);
        } else {
            if ("S_TEXT/UTF8".equals(track.f86177b) || "S_TEXT/ASS".equals(track.f86177b)) {
                if (this.K > 1) {
                    s.h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.I;
                    if (j11 == -9223372036854775807L) {
                        s.h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        F(track.f86177b, j11, this.f86159k.d());
                        int iE = this.f86159k.e();
                        while (true) {
                            if (iE >= this.f86159k.f()) {
                                break;
                            }
                            if (this.f86159k.d()[iE] == 0) {
                                this.f86159k.O(iE);
                                break;
                            }
                            iE++;
                        }
                        y yVar = track.X;
                        d0 d0Var = this.f86159k;
                        yVar.b(d0Var, d0Var.f());
                        size += this.f86159k.f();
                    }
                }
            }
            if ((268435456 & flags) != 0) {
                if (this.K > 1) {
                    flags &= -268435457;
                } else {
                    int iF = this.f86162n.f();
                    track.X.f(this.f86162n, iF, 2);
                    size += iF;
                }
            }
            track.X.a(timeUs, flags, size, offset, track.f86185j);
        }
        this.F = true;
    }

    private static int[] p(@Nullable int[] array, int length) {
        return array == null ? new int[length] : array.length >= length ? array : new int[Math.max(array.length * 2, length)];
    }

    private int q() {
        int i11 = this.S;
        D();
        return i11;
    }

    private static byte[] s(long timeUs, String timecodeFormat, long lastTimecodeValueScalingFactor) {
        com.google.android.exoplayer2.util.a.a(timeUs != -9223372036854775807L);
        int i11 = (int) (timeUs / 3600000000L);
        long j11 = timeUs - (((long) (i11 * 3600)) * 1000000);
        int i12 = (int) (j11 / 60000000);
        long j12 = j11 - (((long) (i12 * 60)) * 1000000);
        int i13 = (int) (j12 / 1000000);
        return s0.g0(String.format(Locale.US, timecodeFormat, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf((int) ((j12 - (((long) i13) * 1000000)) / lastTimecodeValueScalingFactor))));
    }

    private c t(int currentElementId) throws ParserException {
        j(currentElementId);
        return this.f86169u;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static boolean y(String codecId) {
        codecId.hashCode();
        byte b11 = -1;
        switch (codecId.hashCode()) {
            case -2095576542:
                if (codecId.equals("V_MPEG4/ISO/AP")) {
                    b11 = 0;
                }
                break;
            case -2095575984:
                if (codecId.equals("V_MPEG4/ISO/SP")) {
                    b11 = 1;
                }
                break;
            case -1985379776:
                if (codecId.equals("A_MS/ACM")) {
                    b11 = 2;
                }
                break;
            case -1784763192:
                if (codecId.equals("A_TRUEHD")) {
                    b11 = 3;
                }
                break;
            case -1730367663:
                if (codecId.equals("A_VORBIS")) {
                    b11 = 4;
                }
                break;
            case -1482641358:
                if (codecId.equals("A_MPEG/L2")) {
                    b11 = 5;
                }
                break;
            case -1482641357:
                if (codecId.equals("A_MPEG/L3")) {
                    b11 = 6;
                }
                break;
            case -1373388978:
                if (codecId.equals("V_MS/VFW/FOURCC")) {
                    b11 = 7;
                }
                break;
            case -933872740:
                if (codecId.equals("S_DVBSUB")) {
                    b11 = 8;
                }
                break;
            case -538363189:
                if (codecId.equals("V_MPEG4/ISO/ASP")) {
                    b11 = 9;
                }
                break;
            case -538363109:
                if (codecId.equals("V_MPEG4/ISO/AVC")) {
                    b11 = 10;
                }
                break;
            case -425012669:
                if (codecId.equals("S_VOBSUB")) {
                    b11 = 11;
                }
                break;
            case -356037306:
                if (codecId.equals("A_DTS/LOSSLESS")) {
                    b11 = 12;
                }
                break;
            case 62923557:
                if (codecId.equals("A_AAC")) {
                    b11 = 13;
                }
                break;
            case 62923603:
                if (codecId.equals("A_AC3")) {
                    b11 = 14;
                }
                break;
            case 62927045:
                if (codecId.equals("A_DTS")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 82318131:
                if (codecId.equals("V_AV1")) {
                    b11 = 16;
                }
                break;
            case 82338133:
                if (codecId.equals("V_VP8")) {
                    b11 = 17;
                }
                break;
            case 82338134:
                if (codecId.equals("V_VP9")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 99146302:
                if (codecId.equals("S_HDMV/PGS")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 444813526:
                if (codecId.equals("V_THEORA")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 542569478:
                if (codecId.equals("A_DTS/EXPRESS")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 635596514:
                if (codecId.equals("A_PCM/FLOAT/IEEE")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 725948237:
                if (codecId.equals("A_PCM/INT/BIG")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 725957860:
                if (codecId.equals("A_PCM/INT/LIT")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 738597099:
                if (codecId.equals("S_TEXT/ASS")) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 855502857:
                if (codecId.equals("V_MPEGH/ISO/HEVC")) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 1422270023:
                if (codecId.equals("S_TEXT/UTF8")) {
                    b11 = 27;
                }
                break;
            case 1809237540:
                if (codecId.equals("V_MPEG2")) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 1950749482:
                if (codecId.equals("A_EAC3")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 1950789798:
                if (codecId.equals("A_FLAC")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 1951062397:
                if (codecId.equals("A_OPUS")) {
                    b11 = 31;
                }
                break;
        }
        switch (b11) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
                return true;
            default:
                return false;
        }
    }

    @CallSuper
    protected void G(int id2, long contentPosition, long contentSize) throws ParserException {
        k();
        if (id2 == 160) {
            this.Q = false;
            return;
        }
        if (id2 == 174) {
            this.f86169u = new c();
            return;
        }
        if (id2 == 187) {
            this.E = false;
            return;
        }
        if (id2 == 19899) {
            this.f86171w = -1;
            this.f86172x = -1L;
            return;
        }
        if (id2 == 20533) {
            t(id2).f86183h = true;
            return;
        }
        if (id2 == 21968) {
            t(id2).f86199x = true;
            return;
        }
        if (id2 == 408125543) {
            long j11 = this.f86165q;
            if (j11 != -1 && j11 != contentPosition) {
                throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", null);
            }
            this.f86165q = contentPosition;
            this.f86164p = contentSize;
            return;
        }
        if (id2 == 475249515) {
            this.C = new t();
            this.D = new t();
        } else if (id2 == 524531317 && !this.f86170v) {
            if (this.f86152d && this.f86174z != -1) {
                this.f86173y = true;
            } else {
                this.f86149a0.g(new w.b(this.f86168t));
                this.f86170v = true;
            }
        }
    }

    @CallSuper
    protected void H(int id2, String value) throws ParserException {
        if (id2 == 134) {
            t(id2).f86177b = value;
            return;
        }
        if (id2 != 17026) {
            if (id2 == 21358) {
                t(id2).f86176a = value;
                return;
            } else {
                if (id2 != 2274716) {
                    return;
                }
                t(id2).W = value;
                return;
            }
        }
        if ("webm".equals(value) || "matroska".equals(value)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(value).length() + 22);
        sb2.append("DocType ");
        sb2.append(value);
        sb2.append(" not supported");
        throw ParserException.createForMalformedContainer(sb2.toString(), null);
    }

    @Override // k2.h
    @CallSuper
    public void a(long position, long timeUs) {
        this.B = -9223372036854775807L;
        this.G = 0;
        this.f86148a.reset();
        this.f86150b.e();
        D();
        for (int i11 = 0; i11 < this.f86151c.size(); i11++) {
            this.f86151c.valueAt(i11).m();
        }
    }

    @Override // k2.h
    public final void b(j output) {
        this.f86149a0 = output;
    }

    @Override // k2.h
    public final boolean c(i input) throws IOException {
        return new f().b(input);
    }

    @Override // k2.h
    public final int f(i input, v seekPosition) throws IOException {
        this.F = false;
        boolean zA = true;
        while (zA && !this.F) {
            zA = this.f86148a.a(input);
            if (zA && B(seekPosition, input.getPosition())) {
                return 1;
            }
        }
        if (zA) {
            return 0;
        }
        for (int i11 = 0; i11 < this.f86151c.size(); i11++) {
            c cVarValueAt = this.f86151c.valueAt(i11);
            cVarValueAt.e();
            cVarValueAt.i();
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0239, code lost:
    
        throw com.google.android.exoplayer2.ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
     */
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void l(int r23, int r24, k2.i r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 759
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p2.e.l(int, int, k2.i):void");
    }

    @CallSuper
    protected void o(int id2) throws ParserException {
        k();
        if (id2 == 160) {
            if (this.G != 2) {
                return;
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.K; i12++) {
                i11 += this.L[i12];
            }
            c cVar = this.f86151c.get(this.M);
            cVar.e();
            for (int i13 = 0; i13 < this.K; i13++) {
                long j11 = ((long) ((cVar.f86180e * i13) / 1000)) + this.H;
                int i14 = this.O;
                if (i13 == 0 && !this.Q) {
                    i14 |= 1;
                }
                int i15 = this.L[i13];
                i11 -= i15;
                n(cVar, j11, i14, i15, i11);
            }
            this.G = 0;
            return;
        }
        if (id2 == 174) {
            c cVar2 = (c) com.google.android.exoplayer2.util.a.i(this.f86169u);
            String str = cVar2.f86177b;
            if (str == null) {
                throw ParserException.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
            }
            if (y(str)) {
                cVar2.h(this.f86149a0, cVar2.f86178c);
                this.f86151c.put(cVar2.f86178c, cVar2);
            }
            this.f86169u = null;
            return;
        }
        if (id2 == 19899) {
            int i16 = this.f86171w;
            if (i16 != -1) {
                long j12 = this.f86172x;
                if (j12 != -1) {
                    if (i16 == 475249515) {
                        this.f86174z = j12;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (id2 == 25152) {
            j(id2);
            c cVar3 = this.f86169u;
            if (cVar3.f86183h) {
                if (cVar3.f86185j == null) {
                    throw ParserException.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f86187l = new DrmInitData(new DrmInitData.SchemeData(com.google.android.exoplayer2.i.f4675a, "video/webm", this.f86169u.f86185j.f80562b));
                return;
            }
            return;
        }
        if (id2 == 28032) {
            j(id2);
            c cVar4 = this.f86169u;
            if (cVar4.f86183h && cVar4.f86184i != null) {
                throw ParserException.createForMalformedContainer("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (id2 == 357149030) {
            if (this.f86166r == -9223372036854775807L) {
                this.f86166r = 1000000L;
            }
            long j13 = this.f86167s;
            if (j13 != -9223372036854775807L) {
                this.f86168t = E(j13);
                return;
            }
            return;
        }
        if (id2 == 374648427) {
            if (this.f86151c.size() == 0) {
                throw ParserException.createForMalformedContainer("No valid tracks were found", null);
            }
            this.f86149a0.l();
        } else {
            if (id2 != 475249515) {
                return;
            }
            if (!this.f86170v) {
                this.f86149a0.g(m(this.C, this.D));
                this.f86170v = true;
            }
            this.C = null;
            this.D = null;
        }
    }

    @CallSuper
    protected void r(int id2, double value) throws ParserException {
        if (id2 == 181) {
            t(id2).Q = (int) value;
        }
        if (id2 == 17545) {
            this.f86167s = (long) value;
            return;
        }
        switch (id2) {
            case 21969:
                t(id2).D = (float) value;
                break;
            case 21970:
                t(id2).E = (float) value;
                break;
            case 21971:
                t(id2).F = (float) value;
                break;
            case 21972:
                t(id2).G = (float) value;
                break;
            case 21973:
                t(id2).H = (float) value;
                break;
            case 21974:
                t(id2).I = (float) value;
                break;
            case 21975:
                t(id2).J = (float) value;
                break;
            case 21976:
                t(id2).K = (float) value;
                break;
            case 21977:
                t(id2).L = (float) value;
                break;
            case 21978:
                t(id2).M = (float) value;
                break;
            default:
                switch (id2) {
                    case 30323:
                        t(id2).f86194s = (float) value;
                        break;
                    case 30324:
                        t(id2).f86195t = (float) value;
                        break;
                    case 30325:
                        t(id2).f86196u = (float) value;
                        break;
                }
                break;
        }
    }

    @CallSuper
    protected int u(int id2) {
        switch (id2) {
            case BR.macAddress /* 131 */:
            case BR.mapNameVisible /* 136 */:
            case BR.openQuestion1 /* 155 */:
            case BR.playVM /* 159 */:
            case BR.robotSetupViewModel /* 176 */:
            case BR.sendClickListener /* 179 */:
            case BR.sirenDuration /* 186 */:
            case BR.verifyClickListener /* 215 */:
            case BR.wirelessInfo /* 231 */:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case BR.maintenanceImgId /* 134 */:
            case FirebaseError.ERROR_WEAK_PASSWORD /* 17026 */:
            case 21358:
            case 2274716:
                return 3;
            case BR.playbackViewModel /* 160 */:
            case BR.privacyOnHintText /* 166 */:
            case BR.richNotificationStatus /* 174 */:
            case BR.settingVM /* 183 */:
            case BR.smartInfo /* 187 */:
            case BR.visible /* 224 */:
            case BR.visibleOfFloodLight /* 225 */:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case BR.position /* 161 */:
            case BR.presenter /* 163 */:
            case BR.previewCoverVisibility /* 165 */:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case BR.setting /* 181 */:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    protected void v(c track, i input, int contentSize) throws IOException {
        if (track.f86182g != 1685485123 && track.f86182g != 1685480259) {
            input.l(contentSize);
            return;
        }
        byte[] bArr = new byte[contentSize];
        track.N = bArr;
        input.readFully(bArr, 0, contentSize);
    }

    protected void w(c track, int blockAdditionalId, i input, int contentSize) throws IOException {
        if (blockAdditionalId != 4 || !"V_VP9".equals(track.f86177b)) {
            input.l(contentSize);
        } else {
            this.f86162n.L(contentSize);
            input.readFully(this.f86162n.d(), 0, contentSize);
        }
    }

    @CallSuper
    protected void x(int id2, long value) throws ParserException {
        if (id2 == 20529) {
            if (value == 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingOrder ");
            sb2.append(value);
            sb2.append(" not supported");
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        if (id2 == 20530) {
            if (value == 1) {
                return;
            }
            StringBuilder sb3 = new StringBuilder(55);
            sb3.append("ContentEncodingScope ");
            sb3.append(value);
            sb3.append(" not supported");
            throw ParserException.createForMalformedContainer(sb3.toString(), null);
        }
        switch (id2) {
            case BR.macAddress /* 131 */:
                t(id2).f86179d = (int) value;
                return;
            case BR.mapNameVisible /* 136 */:
                t(id2).V = value == 1;
                return;
            case BR.openQuestion1 /* 155 */:
                this.I = E(value);
                return;
            case BR.playVM /* 159 */:
                t(id2).O = (int) value;
                return;
            case BR.robotSetupViewModel /* 176 */:
                t(id2).f86188m = (int) value;
                return;
            case BR.sendClickListener /* 179 */:
                i(id2);
                this.C.a(E(value));
                return;
            case BR.sirenDuration /* 186 */:
                t(id2).f86189n = (int) value;
                return;
            case BR.verifyClickListener /* 215 */:
                t(id2).f86178c = (int) value;
                return;
            case BR.wirelessInfo /* 231 */:
                this.B = E(value);
                return;
            case 238:
                this.P = (int) value;
                return;
            case 241:
                if (this.E) {
                    return;
                }
                i(id2);
                this.D.a(value);
                this.E = true;
                return;
            case 251:
                this.Q = true;
                return;
            case 16871:
                t(id2).f86182g = (int) value;
                return;
            case 16980:
                if (value == 3) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder(50);
                sb4.append("ContentCompAlgo ");
                sb4.append(value);
                sb4.append(" not supported");
                throw ParserException.createForMalformedContainer(sb4.toString(), null);
            case 17029:
                if (value < 1 || value > 2) {
                    StringBuilder sb5 = new StringBuilder(53);
                    sb5.append("DocTypeReadVersion ");
                    sb5.append(value);
                    sb5.append(" not supported");
                    throw ParserException.createForMalformedContainer(sb5.toString(), null);
                }
                return;
            case 17143:
                if (value == 1) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(50);
                sb6.append("EBMLReadVersion ");
                sb6.append(value);
                sb6.append(" not supported");
                throw ParserException.createForMalformedContainer(sb6.toString(), null);
            case 18401:
                if (value == 5) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(49);
                sb7.append("ContentEncAlgo ");
                sb7.append(value);
                sb7.append(" not supported");
                throw ParserException.createForMalformedContainer(sb7.toString(), null);
            case 18408:
                if (value == 1) {
                    return;
                }
                StringBuilder sb8 = new StringBuilder(56);
                sb8.append("AESSettingsCipherMode ");
                sb8.append(value);
                sb8.append(" not supported");
                throw ParserException.createForMalformedContainer(sb8.toString(), null);
            case 21420:
                this.f86172x = value + this.f86165q;
                return;
            case 21432:
                int i11 = (int) value;
                j(id2);
                if (i11 == 0) {
                    this.f86169u.f86198w = 0;
                    return;
                }
                if (i11 == 1) {
                    this.f86169u.f86198w = 2;
                    return;
                } else if (i11 == 3) {
                    this.f86169u.f86198w = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.f86169u.f86198w = 3;
                    return;
                }
            case 21680:
                t(id2).f86190o = (int) value;
                return;
            case 21682:
                t(id2).f86192q = (int) value;
                return;
            case 21690:
                t(id2).f86191p = (int) value;
                return;
            case 21930:
                t(id2).U = value == 1;
                return;
            case 21998:
                t(id2).f86181f = (int) value;
                return;
            case 22186:
                t(id2).R = value;
                return;
            case 22203:
                t(id2).S = value;
                return;
            case 25188:
                t(id2).P = (int) value;
                return;
            case 30321:
                j(id2);
                int i12 = (int) value;
                if (i12 == 0) {
                    this.f86169u.f86193r = 0;
                    return;
                }
                if (i12 == 1) {
                    this.f86169u.f86193r = 1;
                    return;
                } else if (i12 == 2) {
                    this.f86169u.f86193r = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f86169u.f86193r = 3;
                    return;
                }
            case 2352003:
                t(id2).f86180e = (int) value;
                return;
            case 2807729:
                this.f86166r = value;
                return;
            default:
                switch (id2) {
                    case 21945:
                        j(id2);
                        int i13 = (int) value;
                        if (i13 == 1) {
                            this.f86169u.A = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.f86169u.A = 1;
                            return;
                        }
                    case 21946:
                        j(id2);
                        int iB = ColorInfo.b((int) value);
                        if (iB != -1) {
                            this.f86169u.f86201z = iB;
                            return;
                        }
                        return;
                    case 21947:
                        j(id2);
                        this.f86169u.f86199x = true;
                        int iA = ColorInfo.a((int) value);
                        if (iA != -1) {
                            this.f86169u.f86200y = iA;
                            return;
                        }
                        return;
                    case 21948:
                        t(id2).B = (int) value;
                        return;
                    case 21949:
                        t(id2).C = (int) value;
                        return;
                    default:
                        return;
                }
        }
    }

    @CallSuper
    protected boolean z(int id2) {
        return id2 == 357149030 || id2 == 524531317 || id2 == 475249515 || id2 == 374648427;
    }

    public e(int flags) {
        this(new p2.a(), flags);
    }

    e(p2.c reader, int flags) {
        this.f86165q = -1L;
        this.f86166r = -9223372036854775807L;
        this.f86167s = -9223372036854775807L;
        this.f86168t = -9223372036854775807L;
        this.f86174z = -1L;
        this.A = -1L;
        this.B = -9223372036854775807L;
        this.f86148a = reader;
        reader.b(new b());
        this.f86152d = (flags & 1) == 0;
        this.f86150b = new g();
        this.f86151c = new SparseArray<>();
        this.f86155g = new d0(4);
        this.f86156h = new d0(ByteBuffer.allocate(4).putInt(-1).array());
        this.f86157i = new d0(4);
        this.f86153e = new d0(x.f6693a);
        this.f86154f = new d0(4);
        this.f86158j = new d0();
        this.f86159k = new d0();
        this.f86160l = new d0(8);
        this.f86161m = new d0();
        this.f86162n = new d0();
        this.L = new int[1];
    }

    @Override // k2.h
    public final void release() {
    }
}
