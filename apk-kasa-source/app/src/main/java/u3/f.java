package u3;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.location.LocationRequestCompat;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.k;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.p0;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.video.DummySurface;
import com.google.android.exoplayer2.video.MediaCodecVideoDecoderException;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import u3.x;

/* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends MediaCodecRenderer {
    private static final int[] G5 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean H5;
    private static boolean I5;
    private float A5;

    @Nullable
    private y B5;
    private boolean C5;
    private int D5;

    @Nullable
    b E5;

    @Nullable
    private i F5;
    private final Context X4;
    private final l Y4;
    private final x.a Z4;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    private final long f90511a5;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    private final int f90512b5;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    private final boolean f90513c5;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    private a f90514d5;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    private boolean f90515e5;

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    private boolean f90516f5;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    @Nullable
    private Surface f90517g5;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    @Nullable
    private DummySurface f90518h5;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    private boolean f90519i5;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    private int f90520j5;

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    private boolean f90521k5;

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    private boolean f90522l5;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    private boolean f90523m5;

    /* JADX INFO: renamed from: n5, reason: collision with root package name */
    private long f90524n5;

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    private long f90525o5;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    private long f90526p5;

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    private int f90527q5;

    /* JADX INFO: renamed from: r5, reason: collision with root package name */
    private int f90528r5;

    /* JADX INFO: renamed from: s5, reason: collision with root package name */
    private int f90529s5;

    /* JADX INFO: renamed from: t5, reason: collision with root package name */
    private long f90530t5;

    /* JADX INFO: renamed from: u5, reason: collision with root package name */
    private long f90531u5;

    /* JADX INFO: renamed from: v5, reason: collision with root package name */
    private long f90532v5;

    /* JADX INFO: renamed from: w5, reason: collision with root package name */
    private int f90533w5;

    /* JADX INFO: renamed from: x5, reason: collision with root package name */
    private int f90534x5;

    /* JADX INFO: renamed from: y5, reason: collision with root package name */
    private int f90535y5;

    /* JADX INFO: renamed from: z5, reason: collision with root package name */
    private int f90536z5;

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f90537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f90538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f90539c;

        public a(int width, int height, int inputSize) {
            this.f90537a = width;
            this.f90538b = height;
            this.f90539c = inputSize;
        }
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    @RequiresApi(23)
    private final class b implements k.c, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f90540a;

        public b(com.google.android.exoplayer2.mediacodec.k codec) {
            Handler handlerX = s0.x(this);
            this.f90540a = handlerX;
            codec.i(this, handlerX);
        }

        private void b(long presentationTimeUs) {
            f fVar = f.this;
            if (this != fVar.E5) {
                return;
            }
            if (presentationTimeUs == LocationRequestCompat.PASSIVE_INTERVAL) {
                fVar.R1();
                return;
            }
            try {
                fVar.Q1(presentationTimeUs);
            } catch (ExoPlaybackException e11) {
                f.this.h1(e11);
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.k.c
        public void a(com.google.android.exoplayer2.mediacodec.k codec, long presentationTimeUs, long nanoTime) {
            if (s0.f6669a >= 30) {
                b(presentationTimeUs);
            } else {
                this.f90540a.sendMessageAtFrontOfQueue(Message.obtain(this.f90540a, 0, (int) (presentationTimeUs >> 32), (int) presentationTimeUs));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b(s0.P0(message.arg1, message.arg2));
            return true;
        }
    }

    public f(Context context, com.google.android.exoplayer2.mediacodec.n mediaCodecSelector, long allowedJoiningTimeMs, boolean enableDecoderFallback, @Nullable Handler eventHandler, @Nullable x eventListener, int maxDroppedFramesToNotify) {
        this(context, k.b.f4863a, mediaCodecSelector, allowedJoiningTimeMs, enableDecoderFallback, eventHandler, eventListener, maxDroppedFramesToNotify);
    }

    private static int A1(com.google.android.exoplayer2.mediacodec.l codecInfo, String sampleMimeType, int width, int height) {
        int i11;
        int iL;
        if (width != -1 && height != -1) {
            sampleMimeType.hashCode();
            i11 = 4;
            switch (sampleMimeType) {
                case "video/dolby-vision":
                case "video/avc":
                    String str = s0.f6672d;
                    if (!"BRAVIA 4K 2015".equals(str) && (!"Amazon".equals(s0.f6671c) || (!"KFSOWI".equals(str) && (!"AFTS".equals(str) || !codecInfo.f4870g)))) {
                        iL = s0.l(width, 16) * s0.l(height, 16) * 16 * 16;
                        i11 = 2;
                        return (iL * 3) / (i11 * 2);
                    }
                    break;
                case "video/3gpp":
                case "video/mp4v-es":
                case "video/x-vnd.on2.vp8":
                    iL = width * height;
                    i11 = 2;
                    return (iL * 3) / (i11 * 2);
                case "video/hevc":
                case "video/x-vnd.on2.vp9":
                    iL = width * height;
                    return (iL * 3) / (i11 * 2);
                default:
                    return -1;
            }
        }
        return -1;
    }

    private static Point B1(com.google.android.exoplayer2.mediacodec.l codecInfo, Format format) {
        int i11 = format.f4044y;
        int i12 = format.f4043x;
        boolean z11 = i11 > i12;
        int i13 = z11 ? i11 : i12;
        if (z11) {
            i11 = i12;
        }
        float f11 = i11 / i13;
        for (int i14 : G5) {
            int i15 = (int) (i14 * f11);
            if (i14 <= i13 || i15 <= i11) {
                break;
            }
            if (s0.f6669a >= 21) {
                int i16 = z11 ? i15 : i14;
                if (!z11) {
                    i14 = i15;
                }
                Point pointB = codecInfo.b(i16, i14);
                if (codecInfo.t(pointB.x, pointB.y, format.f4045z)) {
                    return pointB;
                }
            } else {
                try {
                    int iL = s0.l(i14, 16) * 16;
                    int iL2 = s0.l(i15, 16) * 16;
                    if (iL * iL2 <= MediaCodecUtil.M()) {
                        int i17 = z11 ? iL2 : iL;
                        if (!z11) {
                            iL = iL2;
                        }
                        return new Point(i17, iL);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    private static List<com.google.android.exoplayer2.mediacodec.l> D1(com.google.android.exoplayer2.mediacodec.n mediaCodecSelector, Format format, boolean requiresSecureDecoder, boolean requiresTunnelingDecoder) throws MediaCodecUtil.DecoderQueryException {
        Pair<Integer, Integer> pairP;
        String str = format.f4038q;
        if (str == null) {
            return Collections.emptyList();
        }
        List<com.google.android.exoplayer2.mediacodec.l> listT = MediaCodecUtil.t(mediaCodecSelector.a(str, requiresSecureDecoder, requiresTunnelingDecoder), format);
        if ("video/dolby-vision".equals(str) && (pairP = MediaCodecUtil.p(format)) != null) {
            int iIntValue = ((Integer) pairP.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                listT.addAll(mediaCodecSelector.a(MediaMimeType.VIDEO_HEVC, requiresSecureDecoder, requiresTunnelingDecoder));
            } else if (iIntValue == 512) {
                listT.addAll(mediaCodecSelector.a(MediaMimeType.VIDEO_AVC, requiresSecureDecoder, requiresTunnelingDecoder));
            }
        }
        return Collections.unmodifiableList(listT);
    }

    protected static int E1(com.google.android.exoplayer2.mediacodec.l codecInfo, Format format) {
        if (format.f4039r == -1) {
            return A1(codecInfo, format.f4038q, format.f4043x, format.f4044y);
        }
        int size = format.f4040s.size();
        int length = 0;
        for (int i11 = 0; i11 < size; i11++) {
            length += format.f4040s.get(i11).length;
        }
        return format.f4039r + length;
    }

    private static boolean G1(long earlyUs) {
        return earlyUs < -30000;
    }

    private static boolean H1(long earlyUs) {
        return earlyUs < -500000;
    }

    private void J1() {
        if (this.f90527q5 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.Z4.n(this.f90527q5, jElapsedRealtime - this.f90526p5);
            this.f90527q5 = 0;
            this.f90526p5 = jElapsedRealtime;
        }
    }

    private void L1() {
        int i11 = this.f90533w5;
        if (i11 != 0) {
            this.Z4.B(this.f90532v5, i11);
            this.f90532v5 = 0L;
            this.f90533w5 = 0;
        }
    }

    private void M1() {
        int i11 = this.f90534x5;
        if (i11 == -1 && this.f90535y5 == -1) {
            return;
        }
        y yVar = this.B5;
        if (yVar != null && yVar.f90599a == i11 && yVar.f90600b == this.f90535y5 && yVar.f90601c == this.f90536z5 && yVar.f90602d == this.A5) {
            return;
        }
        y yVar2 = new y(this.f90534x5, this.f90535y5, this.f90536z5, this.A5);
        this.B5 = yVar2;
        this.Z4.D(yVar2);
    }

    private void N1() {
        if (this.f90519i5) {
            this.Z4.A(this.f90517g5);
        }
    }

    private void O1() {
        y yVar = this.B5;
        if (yVar != null) {
            this.Z4.D(yVar);
        }
    }

    private void P1(long presentationTimeUs, long releaseTimeNs, Format format) {
        i iVar = this.F5;
        if (iVar != null) {
            iVar.a(presentationTimeUs, releaseTimeNs, format, v0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R1() {
        g1();
    }

    @RequiresApi(29)
    private static void U1(com.google.android.exoplayer2.mediacodec.k codec, byte[] hdr10PlusInfo) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", hdr10PlusInfo);
        codec.c(bundle);
    }

    private void V1() {
        this.f90525o5 = this.f90511a5 > 0 ? SystemClock.elapsedRealtime() + this.f90511a5 : -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [u3.l] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.exoplayer2.g, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, u3.f] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.exoplayer2.video.DummySurface] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void W1(@Nullable Object obj) throws ExoPlaybackException {
        ?? C = obj instanceof Surface ? (Surface) obj : 0;
        if (C == 0) {
            DummySurface dummySurface = this.f90518h5;
            if (dummySurface != null) {
                C = dummySurface;
            } else {
                com.google.android.exoplayer2.mediacodec.l lVarS0 = s0();
                if (lVarS0 != null && b2(lVarS0)) {
                    C = DummySurface.c(this.X4, lVarS0.f4870g);
                    this.f90518h5 = C;
                }
            }
        }
        if (this.f90517g5 == C) {
            if (C == 0 || C == this.f90518h5) {
                return;
            }
            O1();
            N1();
            return;
        }
        this.f90517g5 = C;
        this.Y4.o(C);
        this.f90519i5 = false;
        int state = getState();
        com.google.android.exoplayer2.mediacodec.k kVarR0 = r0();
        if (kVarR0 != null) {
            if (s0.f6669a < 23 || C == 0 || this.f90515e5) {
                Z0();
                J0();
            } else {
                X1(kVarR0, C);
            }
        }
        if (C == 0 || C == this.f90518h5) {
            u1();
            t1();
            return;
        }
        O1();
        t1();
        if (state == 2) {
            V1();
        }
    }

    private boolean b2(com.google.android.exoplayer2.mediacodec.l codecInfo) {
        return s0.f6669a >= 23 && !this.C5 && !v1(codecInfo.f4864a) && (!codecInfo.f4870g || DummySurface.b(this.X4));
    }

    private void t1() {
        com.google.android.exoplayer2.mediacodec.k kVarR0;
        this.f90521k5 = false;
        if (s0.f6669a < 23 || !this.C5 || (kVarR0 = r0()) == null) {
            return;
        }
        this.E5 = new b(kVarR0);
    }

    private void u1() {
        this.B5 = null;
    }

    @RequiresApi(21)
    private static void w1(MediaFormat mediaFormat, int tunnelingAudioSessionId) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", tunnelingAudioSessionId);
    }

    private static boolean x1() {
        return "NVIDIA".equals(s0.f6671c);
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private static boolean z1() {
        /*
            Method dump skipped, instruction units count: 3044
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.f.z1():boolean");
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @TargetApi(29)
    protected void B0(DecoderInputBuffer buffer) throws ExoPlaybackException {
        if (this.f90516f5) {
            ByteBuffer byteBuffer = (ByteBuffer) com.google.android.exoplayer2.util.a.e(buffer.f4386e);
            if (byteBuffer.remaining() >= 7) {
                byte b11 = byteBuffer.get();
                short s11 = byteBuffer.getShort();
                short s12 = byteBuffer.getShort();
                byte b12 = byteBuffer.get();
                byte b13 = byteBuffer.get();
                byteBuffer.position(0);
                if (b11 == -75 && s11 == 60 && s12 == 1 && b12 == 4 && b13 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    U1(r0(), bArr);
                }
            }
        }
    }

    protected a C1(com.google.android.exoplayer2.mediacodec.l codecInfo, Format format, Format[] streamFormats) {
        int iA1;
        int iMax = format.f4043x;
        int iMax2 = format.f4044y;
        int iE1 = E1(codecInfo, format);
        if (streamFormats.length == 1) {
            if (iE1 != -1 && (iA1 = A1(codecInfo, format.f4038q, format.f4043x, format.f4044y)) != -1) {
                iE1 = Math.min((int) (iE1 * 1.5f), iA1);
            }
            return new a(iMax, iMax2, iE1);
        }
        int length = streamFormats.length;
        boolean z11 = false;
        for (int i11 = 0; i11 < length; i11++) {
            Format formatE = streamFormats[i11];
            if (format.L != null && formatE.L == null) {
                formatE = formatE.a().J(format.L).E();
            }
            if (codecInfo.e(format, formatE).f4415d != 0) {
                int i12 = formatE.f4043x;
                z11 |= i12 == -1 || formatE.f4044y == -1;
                iMax = Math.max(iMax, i12);
                iMax2 = Math.max(iMax2, formatE.f4044y);
                iE1 = Math.max(iE1, E1(codecInfo, formatE));
            }
        }
        if (z11) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Resolutions unknown. Codec max resolution: ");
            sb2.append(iMax);
            sb2.append("x");
            sb2.append(iMax2);
            com.google.android.exoplayer2.util.s.h("MediaCodecVideoRenderer", sb2.toString());
            Point pointB1 = B1(codecInfo, format);
            if (pointB1 != null) {
                iMax = Math.max(iMax, pointB1.x);
                iMax2 = Math.max(iMax2, pointB1.y);
                iE1 = Math.max(iE1, A1(codecInfo, format.f4038q, iMax, iMax2));
                StringBuilder sb3 = new StringBuilder(57);
                sb3.append("Codec max resolution adjusted to: ");
                sb3.append(iMax);
                sb3.append("x");
                sb3.append(iMax2);
                com.google.android.exoplayer2.util.s.h("MediaCodecVideoRenderer", sb3.toString());
            }
        }
        return new a(iMax, iMax2, iE1);
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    protected MediaFormat F1(Format format, String codecMimeType, a codecMaxValues, float codecOperatingRate, boolean deviceNeedsNoPostProcessWorkaround, int tunnelingAudioSessionId) {
        Pair<Integer, Integer> pairP;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", codecMimeType);
        mediaFormat.setInteger("width", format.f4043x);
        mediaFormat.setInteger("height", format.f4044y);
        com.google.android.exoplayer2.util.v.e(mediaFormat, format.f4040s);
        com.google.android.exoplayer2.util.v.c(mediaFormat, "frame-rate", format.f4045z);
        com.google.android.exoplayer2.util.v.d(mediaFormat, "rotation-degrees", format.A);
        com.google.android.exoplayer2.util.v.b(mediaFormat, format.L);
        if ("video/dolby-vision".equals(format.f4038q) && (pairP = MediaCodecUtil.p(format)) != null) {
            com.google.android.exoplayer2.util.v.d(mediaFormat, "profile", ((Integer) pairP.first).intValue());
        }
        mediaFormat.setInteger("max-width", codecMaxValues.f90537a);
        mediaFormat.setInteger("max-height", codecMaxValues.f90538b);
        com.google.android.exoplayer2.util.v.d(mediaFormat, "max-input-size", codecMaxValues.f90539c);
        if (s0.f6669a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (codecOperatingRate != -1.0f) {
                mediaFormat.setFloat("operating-rate", codecOperatingRate);
            }
        }
        if (deviceNeedsNoPostProcessWorkaround) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (tunnelingAudioSessionId != 0) {
            w1(mediaFormat, tunnelingAudioSessionId);
        }
        return mediaFormat;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    protected void H() {
        u1();
        t1();
        this.f90519i5 = false;
        this.Y4.g();
        this.E5 = null;
        try {
            super.H();
        } finally {
            this.Z4.m(this.S4);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    protected void I(boolean joining, boolean mayRenderStartOfStream) throws ExoPlaybackException {
        super.I(joining, mayRenderStartOfStream);
        boolean z11 = C().f5035a;
        com.google.android.exoplayer2.util.a.g((z11 && this.D5 == 0) ? false : true);
        if (this.C5 != z11) {
            this.C5 = z11;
            Z0();
        }
        this.Z4.o(this.S4);
        this.Y4.h();
        this.f90522l5 = mayRenderStartOfStream;
        this.f90523m5 = false;
    }

    protected boolean I1(long positionUs, boolean treatDroppedBuffersAsSkipped) throws ExoPlaybackException {
        int iP = P(positionUs);
        if (iP == 0) {
            return false;
        }
        com.google.android.exoplayer2.decoder.d dVar = this.S4;
        dVar.f4409i++;
        int i11 = this.f90529s5 + iP;
        if (treatDroppedBuffersAsSkipped) {
            dVar.f4406f += i11;
        } else {
            d2(i11);
        }
        o0();
        return true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    protected void J(long positionUs, boolean joining) throws ExoPlaybackException {
        super.J(positionUs, joining);
        t1();
        this.Y4.l();
        this.f90530t5 = -9223372036854775807L;
        this.f90524n5 = -9223372036854775807L;
        this.f90528r5 = 0;
        if (joining) {
            V1();
        } else {
            this.f90525o5 = -9223372036854775807L;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    @TargetApi(17)
    protected void K() {
        try {
            super.K();
            DummySurface dummySurface = this.f90518h5;
            if (dummySurface != null) {
                if (this.f90517g5 == dummySurface) {
                    this.f90517g5 = null;
                }
                dummySurface.release();
                this.f90518h5 = null;
            }
        } catch (Throwable th2) {
            if (this.f90518h5 != null) {
                Surface surface = this.f90517g5;
                DummySurface dummySurface2 = this.f90518h5;
                if (surface == dummySurface2) {
                    this.f90517g5 = null;
                }
                dummySurface2.release();
                this.f90518h5 = null;
            }
            throw th2;
        }
    }

    void K1() {
        this.f90523m5 = true;
        if (this.f90521k5) {
            return;
        }
        this.f90521k5 = true;
        this.Z4.A(this.f90517g5);
        this.f90519i5 = true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    protected void L() {
        super.L();
        this.f90527q5 = 0;
        this.f90526p5 = SystemClock.elapsedRealtime();
        this.f90531u5 = SystemClock.elapsedRealtime() * 1000;
        this.f90532v5 = 0L;
        this.f90533w5 = 0;
        this.Y4.m();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    protected void M() {
        this.f90525o5 = -9223372036854775807L;
        J1();
        L1();
        this.Y4.n();
        super.M();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void M0(Exception codecError) {
        com.google.android.exoplayer2.util.s.d("MediaCodecVideoRenderer", "Video codec error", codecError);
        this.Z4.C(codecError);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void N0(String name, long initializedTimestampMs, long initializationDurationMs) {
        this.Z4.k(name, initializedTimestampMs, initializationDurationMs);
        this.f90515e5 = v1(name);
        this.f90516f5 = ((com.google.android.exoplayer2.mediacodec.l) com.google.android.exoplayer2.util.a.e(s0())).n();
        if (s0.f6669a < 23 || !this.C5) {
            return;
        }
        this.E5 = new b((com.google.android.exoplayer2.mediacodec.k) com.google.android.exoplayer2.util.a.e(r0()));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void O0(String name) {
        this.Z4.l(name);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @Nullable
    protected com.google.android.exoplayer2.decoder.e P0(u0 formatHolder) throws ExoPlaybackException {
        com.google.android.exoplayer2.decoder.e eVarP0 = super.P0(formatHolder);
        this.Z4.p(formatHolder.f5972b, eVarP0);
        return eVarP0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void Q0(Format format, @Nullable MediaFormat mediaFormat) {
        com.google.android.exoplayer2.mediacodec.k kVarR0 = r0();
        if (kVarR0 != null) {
            kVarR0.a(this.f90520j5);
        }
        if (this.C5) {
            this.f90534x5 = format.f4043x;
            this.f90535y5 = format.f4044y;
        } else {
            com.google.android.exoplayer2.util.a.e(mediaFormat);
            boolean z11 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f90534x5 = z11 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f90535y5 = z11 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f11 = format.B;
        this.A5 = f11;
        if (s0.f6669a >= 21) {
            int i11 = format.A;
            if (i11 == 90 || i11 == 270) {
                int i12 = this.f90534x5;
                this.f90534x5 = this.f90535y5;
                this.f90535y5 = i12;
                this.A5 = 1.0f / f11;
            }
        } else {
            this.f90536z5 = format.A;
        }
        this.Y4.i(format.f4045z);
    }

    protected void Q1(long presentationTimeUs) throws ExoPlaybackException {
        q1(presentationTimeUs);
        M1();
        this.S4.f4405e++;
        K1();
        R0(presentationTimeUs);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void R0(long presentationTimeUs) {
        super.R0(presentationTimeUs);
        if (this.C5) {
            return;
        }
        this.f90529s5--;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected com.google.android.exoplayer2.decoder.e S(com.google.android.exoplayer2.mediacodec.l codecInfo, Format oldFormat, Format newFormat) {
        com.google.android.exoplayer2.decoder.e eVarE = codecInfo.e(oldFormat, newFormat);
        int i11 = eVarE.f4416e;
        int i12 = newFormat.f4043x;
        a aVar = this.f90514d5;
        if (i12 > aVar.f90537a || newFormat.f4044y > aVar.f90538b) {
            i11 |= 256;
        }
        if (E1(codecInfo, newFormat) > this.f90514d5.f90539c) {
            i11 |= 64;
        }
        int i13 = i11;
        return new com.google.android.exoplayer2.decoder.e(codecInfo.f4864a, oldFormat, newFormat, i13 != 0 ? 0 : eVarE.f4415d, i13);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void S0() {
        super.S0();
        t1();
    }

    protected void S1(com.google.android.exoplayer2.mediacodec.k codec, int index, long presentationTimeUs) {
        M1();
        p0.a("releaseOutputBuffer");
        codec.f(index, true);
        p0.c();
        this.f90531u5 = SystemClock.elapsedRealtime() * 1000;
        this.S4.f4405e++;
        this.f90528r5 = 0;
        K1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void T0(DecoderInputBuffer buffer) throws ExoPlaybackException {
        boolean z11 = this.C5;
        if (!z11) {
            this.f90529s5++;
        }
        if (s0.f6669a >= 23 || !z11) {
            return;
        }
        Q1(buffer.f4385d);
    }

    @RequiresApi(21)
    protected void T1(com.google.android.exoplayer2.mediacodec.k codec, int index, long presentationTimeUs, long releaseTimeNs) {
        M1();
        p0.a("releaseOutputBuffer");
        codec.d(index, releaseTimeNs);
        p0.c();
        this.f90531u5 = SystemClock.elapsedRealtime() * 1000;
        this.S4.f4405e++;
        this.f90528r5 = 0;
        K1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean V0(long positionUs, long elapsedRealtimeUs, @Nullable com.google.android.exoplayer2.mediacodec.k codec, @Nullable ByteBuffer buffer, int bufferIndex, int bufferFlags, int sampleCount, long bufferPresentationTimeUs, boolean isDecodeOnlyBuffer, boolean isLastBuffer, Format format) throws ExoPlaybackException {
        boolean z11;
        long j11;
        com.google.android.exoplayer2.util.a.e(codec);
        if (this.f90524n5 == -9223372036854775807L) {
            this.f90524n5 = positionUs;
        }
        if (bufferPresentationTimeUs != this.f90530t5) {
            this.Y4.j(bufferPresentationTimeUs);
            this.f90530t5 = bufferPresentationTimeUs;
        }
        long jZ0 = z0();
        long j12 = bufferPresentationTimeUs - jZ0;
        if (isDecodeOnlyBuffer && !isLastBuffer) {
            c2(codec, bufferIndex, j12);
            return true;
        }
        double dA0 = A0();
        boolean z12 = getState() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j13 = (long) ((bufferPresentationTimeUs - positionUs) / dA0);
        if (z12) {
            j13 -= jElapsedRealtime - elapsedRealtimeUs;
        }
        if (this.f90517g5 == this.f90518h5) {
            if (!G1(j13)) {
                return false;
            }
            c2(codec, bufferIndex, j12);
            e2(j13);
            return true;
        }
        long j14 = jElapsedRealtime - this.f90531u5;
        if (this.f90523m5 ? this.f90521k5 : !(z12 || this.f90522l5)) {
            j11 = j14;
            z11 = false;
        } else {
            z11 = true;
            j11 = j14;
        }
        if (this.f90525o5 == -9223372036854775807L && positionUs >= jZ0 && (z11 || (z12 && a2(j13, j11)))) {
            long jNanoTime = System.nanoTime();
            P1(j12, jNanoTime, format);
            if (s0.f6669a >= 21) {
                T1(codec, bufferIndex, j12, jNanoTime);
            } else {
                S1(codec, bufferIndex, j12);
            }
            e2(j13);
            return true;
        }
        if (z12 && positionUs != this.f90524n5) {
            long jNanoTime2 = System.nanoTime();
            long jB = this.Y4.b((j13 * 1000) + jNanoTime2);
            long j15 = (jB - jNanoTime2) / 1000;
            boolean z13 = this.f90525o5 != -9223372036854775807L;
            if (Y1(j15, elapsedRealtimeUs, isLastBuffer) && I1(positionUs, z13)) {
                return false;
            }
            if (Z1(j15, elapsedRealtimeUs, isLastBuffer)) {
                if (z13) {
                    c2(codec, bufferIndex, j12);
                } else {
                    y1(codec, bufferIndex, j12);
                }
                e2(j15);
                return true;
            }
            if (s0.f6669a >= 21) {
                if (j15 < 50000) {
                    P1(j12, jB, format);
                    T1(codec, bufferIndex, j12, jB);
                    e2(j15);
                    return true;
                }
            } else if (j15 < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                if (j15 > 11000) {
                    try {
                        Thread.sleep((j15 - WorkRequest.MIN_BACKOFF_MILLIS) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                P1(j12, jB, format);
                S1(codec, bufferIndex, j12);
                e2(j15);
                return true;
            }
        }
        return false;
    }

    @RequiresApi(23)
    protected void X1(com.google.android.exoplayer2.mediacodec.k codec, Surface surface) {
        codec.k(surface);
    }

    protected boolean Y1(long earlyUs, long elapsedRealtimeUs, boolean isLastBuffer) {
        return H1(earlyUs) && !isLastBuffer;
    }

    protected boolean Z1(long earlyUs, long elapsedRealtimeUs, boolean isLastBuffer) {
        return G1(earlyUs) && !isLastBuffer;
    }

    protected boolean a2(long earlyUs, long elapsedSinceLastRenderUs) {
        return G1(earlyUs) && elapsedSinceLastRenderUs > 100000;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void b1() {
        super.b1();
        this.f90529s5 = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected MediaCodecDecoderException c0(Throwable cause, @Nullable com.google.android.exoplayer2.mediacodec.l codecInfo) {
        return new MediaCodecVideoDecoderException(cause, codecInfo, this.f90517g5);
    }

    protected void c2(com.google.android.exoplayer2.mediacodec.k codec, int index, long presentationTimeUs) {
        p0.a("skipVideoBuffer");
        codec.f(index, false);
        p0.c();
        this.S4.f4406f++;
    }

    protected void d2(int droppedBufferCount) {
        com.google.android.exoplayer2.decoder.d dVar = this.S4;
        dVar.f4407g += droppedBufferCount;
        this.f90527q5 += droppedBufferCount;
        int i11 = this.f90528r5 + droppedBufferCount;
        this.f90528r5 = i11;
        dVar.f4408h = Math.max(i11, dVar.f4408h);
        int i12 = this.f90512b5;
        if (i12 <= 0 || this.f90527q5 < i12) {
            return;
        }
        J1();
    }

    protected void e2(long processingOffsetUs) {
        this.S4.a(processingOffsetUs);
        this.f90532v5 += processingOffsetUs;
        this.f90533w5++;
    }

    @Override // com.google.android.exoplayer2.m1, com.google.android.exoplayer2.n1
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.m1
    public boolean isReady() {
        DummySurface dummySurface;
        if (super.isReady() && (this.f90521k5 || (((dummySurface = this.f90518h5) != null && this.f90517g5 == dummySurface) || r0() == null || this.C5))) {
            this.f90525o5 = -9223372036854775807L;
            return true;
        }
        if (this.f90525o5 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f90525o5) {
            return true;
        }
        this.f90525o5 = -9223372036854775807L;
        return false;
    }

    @Override // com.google.android.exoplayer2.g, com.google.android.exoplayer2.j1.b
    public void j(int messageType, @Nullable Object message) throws ExoPlaybackException {
        if (messageType == 1) {
            W1(message);
            return;
        }
        if (messageType == 4) {
            this.f90520j5 = ((Integer) message).intValue();
            com.google.android.exoplayer2.mediacodec.k kVarR0 = r0();
            if (kVarR0 != null) {
                kVarR0.a(this.f90520j5);
                return;
            }
            return;
        }
        if (messageType == 6) {
            this.F5 = (i) message;
            return;
        }
        if (messageType != 102) {
            super.j(messageType, message);
            return;
        }
        int iIntValue = ((Integer) message).intValue();
        if (this.D5 != iIntValue) {
            this.D5 = iIntValue;
            if (this.C5) {
                Z0();
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean k1(com.google.android.exoplayer2.mediacodec.l codecInfo) {
        return this.f90517g5 != null || b2(codecInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected int m1(com.google.android.exoplayer2.mediacodec.n mediaCodecSelector, Format format) throws MediaCodecUtil.DecoderQueryException {
        int i11 = 0;
        if (!com.google.android.exoplayer2.util.w.q(format.f4038q)) {
            return n1.u(0);
        }
        boolean z11 = format.f4041v != null;
        List<com.google.android.exoplayer2.mediacodec.l> listD1 = D1(mediaCodecSelector, format, z11, false);
        if (z11 && listD1.isEmpty()) {
            listD1 = D1(mediaCodecSelector, format, false, false);
        }
        if (listD1.isEmpty()) {
            return n1.u(1);
        }
        if (!MediaCodecRenderer.n1(format)) {
            return n1.u(2);
        }
        com.google.android.exoplayer2.mediacodec.l lVar = listD1.get(0);
        boolean zM = lVar.m(format);
        int i12 = lVar.o(format) ? 16 : 8;
        if (zM) {
            List<com.google.android.exoplayer2.mediacodec.l> listD12 = D1(mediaCodecSelector, format, z11, true);
            if (!listD12.isEmpty()) {
                com.google.android.exoplayer2.mediacodec.l lVar2 = listD12.get(0);
                if (lVar2.m(format) && lVar2.o(format)) {
                    i11 = 32;
                }
            }
        }
        return n1.l(zM ? 4 : 3, i12, i11);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean t0() {
        return this.C5 && s0.f6669a < 23;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected float u0(float targetPlaybackSpeed, Format format, Format[] streamFormats) {
        float fMax = -1.0f;
        for (Format format2 : streamFormats) {
            float f11 = format2.f4045z;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * targetPlaybackSpeed;
    }

    protected boolean v1(String name) {
        if (name.startsWith("OMX.google")) {
            return false;
        }
        synchronized (f.class) {
            if (!H5) {
                I5 = z1();
                H5 = true;
            }
        }
        return I5;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected List<com.google.android.exoplayer2.mediacodec.l> w0(com.google.android.exoplayer2.mediacodec.n mediaCodecSelector, Format format, boolean requiresSecureDecoder) throws MediaCodecUtil.DecoderQueryException {
        return D1(mediaCodecSelector, format, requiresSecureDecoder, this.C5);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.m1
    public void y(float currentPlaybackSpeed, float targetPlaybackSpeed) throws ExoPlaybackException {
        super.y(currentPlaybackSpeed, targetPlaybackSpeed);
        this.Y4.k(currentPlaybackSpeed);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @TargetApi(17)
    protected k.a y0(com.google.android.exoplayer2.mediacodec.l codecInfo, Format format, @Nullable MediaCrypto crypto, float codecOperatingRate) {
        DummySurface dummySurface = this.f90518h5;
        if (dummySurface != null && dummySurface.f6735a != codecInfo.f4870g) {
            dummySurface.release();
            this.f90518h5 = null;
        }
        String str = codecInfo.f4866c;
        a aVarC1 = C1(codecInfo, format, F());
        this.f90514d5 = aVarC1;
        MediaFormat mediaFormatF1 = F1(format, str, aVarC1, codecOperatingRate, this.f90513c5, this.C5 ? this.D5 : 0);
        if (this.f90517g5 == null) {
            if (!b2(codecInfo)) {
                throw new IllegalStateException();
            }
            if (this.f90518h5 == null) {
                this.f90518h5 = DummySurface.c(this.X4, codecInfo.f4870g);
            }
            this.f90517g5 = this.f90518h5;
        }
        return new k.a(codecInfo, mediaFormatF1, format, this.f90517g5, crypto, 0);
    }

    protected void y1(com.google.android.exoplayer2.mediacodec.k codec, int index, long presentationTimeUs) {
        p0.a("dropVideoBuffer");
        codec.f(index, false);
        p0.c();
        d2(1);
    }

    public f(Context context, k.b codecAdapterFactory, com.google.android.exoplayer2.mediacodec.n mediaCodecSelector, long allowedJoiningTimeMs, boolean enableDecoderFallback, @Nullable Handler eventHandler, @Nullable x eventListener, int maxDroppedFramesToNotify) {
        super(2, codecAdapterFactory, mediaCodecSelector, enableDecoderFallback, 30.0f);
        this.f90511a5 = allowedJoiningTimeMs;
        this.f90512b5 = maxDroppedFramesToNotify;
        Context applicationContext = context.getApplicationContext();
        this.X4 = applicationContext;
        this.Y4 = new l(applicationContext);
        this.Z4 = new x.a(eventHandler, eventListener);
        this.f90513c5 = x1();
        this.f90525o5 = -9223372036854775807L;
        this.f90534x5 = -1;
        this.f90535y5 = -1;
        this.A5 = -1.0f;
        this.f90520j5 = 1;
        this.D5 = 0;
        u1();
    }
}
