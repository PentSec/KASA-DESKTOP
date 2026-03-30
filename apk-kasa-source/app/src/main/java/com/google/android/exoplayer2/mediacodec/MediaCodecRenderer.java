package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.CallSuper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.z;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.c;
import com.google.android.exoplayer2.mediacodec.k;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.n0;
import com.google.android.exoplayer2.util.p0;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediaCodecRenderer extends com.google.android.exoplayer2.g {
    private static final byte[] W4 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.REPLACEQ, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, BinaryMemcacheOpcodes.FLUSHQ, -96, 0, 47, -65, BinaryMemcacheOpcodes.TOUCH, 49, -61, 39, 93, 120};
    private final i A;
    private boolean A4;
    private final n0<Format> B;
    private boolean B4;
    private int C4;
    private int D4;
    private int E4;
    private boolean F4;
    private boolean G4;
    private final ArrayList<Long> H;
    private boolean H4;
    private final MediaCodec.BufferInfo I;
    private long I4;
    private long J4;
    private boolean K4;
    private final long[] L;
    private boolean L4;
    private final long[] M;
    private boolean M1;
    private boolean M4;
    private boolean N4;
    private boolean O4;
    private final long[] P;
    private boolean P4;

    @Nullable
    private Format Q;
    private boolean Q4;

    @Nullable
    private ExoPlaybackException R4;
    protected com.google.android.exoplayer2.decoder.d S4;
    private long T4;
    private long U4;
    private float V1;
    private boolean V2;
    private int V4;

    @Nullable
    private Format W;

    @Nullable
    private DrmSession X;

    @Nullable
    private DrmSession Y;

    @Nullable
    private MediaCrypto Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private long f4761b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @Nullable
    private ArrayDeque<l> f4762b2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private float f4763i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @Nullable
    private DecoderInitializationException f4764i2;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f4765m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private boolean f4766n4;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private boolean f4767o4;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f4768p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private float f4769p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @Nullable
    private l f4770p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private boolean f4771p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private boolean f4772p4;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private boolean f4773q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final k.b f4774r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    @Nullable
    private j f4775r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final n f4776s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private long f4777s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private int f4778t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private int f4779u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f4780v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Nullable
    private k f4781v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private int f4782v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private boolean f4783v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    @Nullable
    private ByteBuffer f4784v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final float f4785w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private boolean f4786w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final DecoderInputBuffer f4787x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @Nullable
    private Format f4788x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f4789x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private boolean f4790x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final DecoderInputBuffer f4791y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @Nullable
    private MediaFormat f4792y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f4793y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private boolean f4794y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final DecoderInputBuffer f4795z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private boolean f4796z4;

    public MediaCodecRenderer(int trackType, k.b codecAdapterFactory, n mediaCodecSelector, boolean enableDecoderFallback, float assumedMinimumCodecOperatingRate) {
        super(trackType);
        this.f4774r = codecAdapterFactory;
        this.f4776s = (n) com.google.android.exoplayer2.util.a.e(mediaCodecSelector);
        this.f4780v = enableDecoderFallback;
        this.f4785w = assumedMinimumCodecOperatingRate;
        this.f4787x = DecoderInputBuffer.k();
        this.f4791y = new DecoderInputBuffer(0);
        this.f4795z = new DecoderInputBuffer(2);
        i iVar = new i();
        this.A = iVar;
        this.B = new n0<>();
        this.H = new ArrayList<>();
        this.I = new MediaCodec.BufferInfo();
        this.f4763i1 = 1.0f;
        this.f4769p1 = 1.0f;
        this.f4761b1 = -9223372036854775807L;
        this.L = new long[10];
        this.M = new long[10];
        this.P = new long[10];
        this.T4 = -9223372036854775807L;
        this.U4 = -9223372036854775807L;
        iVar.g(0);
        iVar.f4383b.order(ByteOrder.nativeOrder());
        this.V1 = -1.0f;
        this.f4782v2 = 0;
        this.C4 = 0;
        this.f4778t4 = -1;
        this.f4779u4 = -1;
        this.f4777s4 = -9223372036854775807L;
        this.I4 = -9223372036854775807L;
        this.J4 = -9223372036854775807L;
        this.D4 = 0;
        this.E4 = 0;
    }

    private boolean C0() {
        return this.f4779u4 >= 0;
    }

    private void D0(Format format) {
        d0();
        String str = format.f4038q;
        if (MediaMimeType.AUDIO_AAC.equals(str) || MediaMimeType.AUDIO_MPEG.equals(str) || "audio/opus".equals(str)) {
            this.A.v(32);
        } else {
            this.A.v(1);
        }
        this.f4794y4 = true;
    }

    private void E0(l codecInfo, MediaCrypto crypto) throws Exception {
        String str = codecInfo.f4864a;
        int i11 = s0.f6669a;
        float fU0 = i11 < 23 ? -1.0f : u0(this.f4769p1, this.Q, F());
        float f11 = fU0 > this.f4785w ? fU0 : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strValueOf = String.valueOf(str);
        p0.a(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
        k.a aVarY0 = y0(codecInfo, this.Q, crypto, f11);
        k kVarA = (!this.O4 || i11 < 23) ? this.f4774r.a(aVarY0) : new c.b(f(), this.P4, this.Q4).a(aVarY0);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        this.f4781v1 = kVarA;
        this.f4770p2 = codecInfo;
        this.V1 = f11;
        this.f4788x1 = this.Q;
        this.f4782v2 = T(str);
        this.f4789x2 = U(str, this.f4788x1);
        this.f4793y2 = Z(str);
        this.V2 = b0(str);
        this.f4771p3 = W(str);
        this.f4783v3 = X(str);
        this.f4765m4 = V(str);
        this.f4766n4 = a0(str, this.f4788x1);
        this.f4773q4 = Y(codecInfo) || t0();
        if (kVarA.b()) {
            this.B4 = true;
            this.C4 = 1;
            this.f4767o4 = this.f4782v2 != 0;
        }
        if ("c2.android.mp3.decoder".equals(codecInfo.f4864a)) {
            this.f4775r4 = new j();
        }
        if (getState() == 2) {
            this.f4777s4 = SystemClock.elapsedRealtime() + 1000;
        }
        this.S4.f4401a++;
        N0(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
    }

    private boolean F0(long presentationTimeUs) {
        int size = this.H.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.H.get(i11).longValue() == presentationTimeUs) {
                this.H.remove(i11);
                return true;
            }
        }
        return false;
    }

    private static boolean G0(IllegalStateException error) {
        if (s0.f6669a >= 21 && H0(error)) {
            return true;
        }
        StackTraceElement[] stackTrace = error.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    @RequiresApi(21)
    private static boolean H0(IllegalStateException error) {
        return error instanceof MediaCodec.CodecException;
    }

    @RequiresApi(21)
    private static boolean I0(IllegalStateException error) {
        if (error instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) error).isRecoverable();
        }
        return false;
    }

    private void K0(MediaCrypto crypto, boolean mediaCryptoRequiresSecureDecoder) throws DecoderInitializationException {
        if (this.f4762b2 == null) {
            try {
                List<l> listQ0 = q0(mediaCryptoRequiresSecureDecoder);
                ArrayDeque<l> arrayDeque = new ArrayDeque<>();
                this.f4762b2 = arrayDeque;
                if (this.f4780v) {
                    arrayDeque.addAll(listQ0);
                } else if (!listQ0.isEmpty()) {
                    this.f4762b2.add(listQ0.get(0));
                }
                this.f4764i2 = null;
            } catch (MediaCodecUtil.DecoderQueryException e11) {
                throw new DecoderInitializationException(this.Q, e11, mediaCryptoRequiresSecureDecoder, -49998);
            }
        }
        if (this.f4762b2.isEmpty()) {
            throw new DecoderInitializationException(this.Q, (Throwable) null, mediaCryptoRequiresSecureDecoder, -49999);
        }
        while (this.f4781v1 == null) {
            l lVarPeekFirst = this.f4762b2.peekFirst();
            if (!k1(lVarPeekFirst)) {
                return;
            }
            try {
                E0(lVarPeekFirst, crypto);
            } catch (Exception e12) {
                String strValueOf = String.valueOf(lVarPeekFirst);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 30);
                sb2.append("Failed to initialize decoder: ");
                sb2.append(strValueOf);
                com.google.android.exoplayer2.util.s.i("MediaCodecRenderer", sb2.toString(), e12);
                this.f4762b2.removeFirst();
                DecoderInitializationException decoderInitializationException = new DecoderInitializationException(this.Q, e12, mediaCryptoRequiresSecureDecoder, lVarPeekFirst);
                M0(decoderInitializationException);
                if (this.f4764i2 == null) {
                    this.f4764i2 = decoderInitializationException;
                } else {
                    this.f4764i2 = this.f4764i2.copyWithFallbackException(decoderInitializationException);
                }
                if (this.f4762b2.isEmpty()) {
                    throw this.f4764i2;
                }
            }
        }
        this.f4762b2 = null;
    }

    private boolean L0(z sessionMediaCrypto, Format format) {
        if (sessionMediaCrypto.f4565c) {
            return false;
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(sessionMediaCrypto.f4563a, sessionMediaCrypto.f4564b);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(format.f4038q);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    private void Q() throws ExoPlaybackException {
        com.google.android.exoplayer2.util.a.g(!this.K4);
        u0 u0VarD = D();
        this.f4795z.clear();
        do {
            this.f4795z.clear();
            int iO = O(u0VarD, this.f4795z, 0);
            if (iO == -5) {
                P0(u0VarD);
                return;
            }
            if (iO != -4) {
                if (iO != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else {
                if (this.f4795z.isEndOfStream()) {
                    this.K4 = true;
                    return;
                }
                if (this.M4) {
                    Format format = (Format) com.google.android.exoplayer2.util.a.e(this.Q);
                    this.W = format;
                    Q0(format, null);
                    this.M4 = false;
                }
                this.f4795z.h();
            }
        } while (this.A.n(this.f4795z));
        this.f4796z4 = true;
    }

    private boolean R(long positionUs, long elapsedRealtimeUs) throws ExoPlaybackException {
        boolean z11;
        com.google.android.exoplayer2.util.a.g(!this.L4);
        if (this.A.u()) {
            i iVar = this.A;
            if (!V0(positionUs, elapsedRealtimeUs, null, iVar.f4383b, this.f4779u4, 0, iVar.t(), this.A.q(), this.A.isDecodeOnly(), this.A.isEndOfStream(), this.W)) {
                return false;
            }
            R0(this.A.r());
            this.A.clear();
            z11 = false;
        } else {
            z11 = false;
        }
        if (this.K4) {
            this.L4 = true;
            return z11;
        }
        if (this.f4796z4) {
            com.google.android.exoplayer2.util.a.g(this.A.n(this.f4795z));
            this.f4796z4 = z11;
        }
        if (this.A4) {
            if (this.A.u()) {
                return true;
            }
            d0();
            this.A4 = z11;
            J0();
            if (!this.f4794y4) {
                return z11;
            }
        }
        Q();
        if (this.A.u()) {
            this.A.h();
        }
        if (this.A.u() || this.K4 || this.A4) {
            return true;
        }
        return z11;
    }

    private int T(String name) {
        int i11 = s0.f6669a;
        if (i11 <= 25 && "OMX.Exynos.avc.dec.secure".equals(name)) {
            String str = s0.f6672d;
            if (str.startsWith("SM-T585") || str.startsWith("SM-A510") || str.startsWith("SM-A520") || str.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i11 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(name) && !"OMX.Nvidia.h264.decode.secure".equals(name)) {
            return 0;
        }
        String str2 = s0.f6670b;
        return ("flounder".equals(str2) || "flounder_lte".equals(str2) || "grouper".equals(str2) || "tilapia".equals(str2)) ? 1 : 0;
    }

    private static boolean U(String name, Format format) {
        return s0.f6669a < 21 && format.f4040s.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(name);
    }

    @TargetApi(23)
    private void U0() throws ExoPlaybackException {
        int i11 = this.E4;
        if (i11 == 1) {
            n0();
            return;
        }
        if (i11 == 2) {
            n0();
            p1();
        } else if (i11 == 3) {
            Y0();
        } else {
            this.L4 = true;
            a1();
        }
    }

    private static boolean V(String codecName) {
        if (s0.f6669a < 21 && "OMX.SEC.mp3.dec".equals(codecName) && "samsung".equals(s0.f6671c)) {
            String str = s0.f6670b;
            if (str.startsWith("baffin") || str.startsWith("grand") || str.startsWith("fortuna") || str.startsWith("gprimelte") || str.startsWith("j2y18lte") || str.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    private static boolean W(String name) {
        int i11 = s0.f6669a;
        if (i11 > 23 || !"OMX.google.vorbis.decoder".equals(name)) {
            if (i11 <= 19) {
                String str = s0.f6670b;
                if (("hb2000".equals(str) || "stvm8".equals(str)) && ("OMX.amlogic.avc.decoder.awesome".equals(name) || "OMX.amlogic.avc.decoder.awesome.secure".equals(name))) {
                }
            }
            return false;
        }
        return true;
    }

    private void W0() {
        this.H4 = true;
        MediaFormat mediaFormatH = this.f4781v1.h();
        if (this.f4782v2 != 0 && mediaFormatH.getInteger("width") == 32 && mediaFormatH.getInteger("height") == 32) {
            this.f4772p4 = true;
            return;
        }
        if (this.f4766n4) {
            mediaFormatH.setInteger("channel-count", 1);
        }
        this.f4792y1 = mediaFormatH;
        this.M1 = true;
    }

    private static boolean X(String name) {
        return s0.f6669a == 21 && "OMX.google.aac.decoder".equals(name);
    }

    private boolean X0(int readFlags) throws ExoPlaybackException {
        u0 u0VarD = D();
        this.f4787x.clear();
        int iO = O(u0VarD, this.f4787x, readFlags | 4);
        if (iO == -5) {
            P0(u0VarD);
            return true;
        }
        if (iO != -4 || !this.f4787x.isEndOfStream()) {
            return false;
        }
        this.K4 = true;
        U0();
        return false;
    }

    private static boolean Y(l codecInfo) {
        String str = codecInfo.f4864a;
        int i11 = s0.f6669a;
        return (i11 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i11 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i11 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(s0.f6671c) && "AFTS".equals(s0.f6672d) && codecInfo.f4870g));
    }

    private void Y0() throws ExoPlaybackException {
        Z0();
        J0();
    }

    private static boolean Z(String name) {
        int i11 = s0.f6669a;
        return i11 < 18 || (i11 == 18 && ("OMX.SEC.avc.dec".equals(name) || "OMX.SEC.avc.dec.secure".equals(name))) || (i11 == 19 && s0.f6672d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(name) || "OMX.Exynos.avc.dec.secure".equals(name)));
    }

    private static boolean a0(String name, Format format) {
        return s0.f6669a <= 18 && format.M == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(name);
    }

    private static boolean b0(String name) {
        return s0.f6669a == 29 && "c2.android.aac.decoder".equals(name);
    }

    private void d0() {
        this.A4 = false;
        this.A.clear();
        this.f4795z.clear();
        this.f4796z4 = false;
        this.f4794y4 = false;
    }

    private void d1() {
        this.f4778t4 = -1;
        this.f4791y.f4383b = null;
    }

    private boolean e0() {
        if (this.F4) {
            this.D4 = 1;
            if (this.f4793y2 || this.f4771p3) {
                this.E4 = 3;
                return false;
            }
            this.E4 = 1;
        }
        return true;
    }

    private void e1() {
        this.f4779u4 = -1;
        this.f4784v4 = null;
    }

    private void f0() throws ExoPlaybackException {
        if (!this.F4) {
            Y0();
        } else {
            this.D4 = 1;
            this.E4 = 3;
        }
    }

    private void f1(@Nullable DrmSession session) {
        DrmSession.d(this.X, session);
        this.X = session;
    }

    @TargetApi(23)
    private boolean g0() throws ExoPlaybackException {
        if (this.F4) {
            this.D4 = 1;
            if (this.f4793y2 || this.f4771p3) {
                this.E4 = 3;
                return false;
            }
            this.E4 = 2;
        } else {
            p1();
        }
        return true;
    }

    private boolean h0(long positionUs, long elapsedRealtimeUs) throws ExoPlaybackException {
        boolean z11;
        boolean zV0;
        int iE;
        if (!C0()) {
            if (this.f4783v3 && this.G4) {
                try {
                    iE = this.f4781v1.e(this.I);
                } catch (IllegalStateException unused) {
                    U0();
                    if (this.L4) {
                        Z0();
                    }
                    return false;
                }
            } else {
                iE = this.f4781v1.e(this.I);
            }
            if (iE < 0) {
                if (iE == -2) {
                    W0();
                    return true;
                }
                if (this.f4773q4 && (this.K4 || this.D4 == 2)) {
                    U0();
                }
                return false;
            }
            if (this.f4772p4) {
                this.f4772p4 = false;
                this.f4781v1.f(iE, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.I;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                U0();
                return false;
            }
            this.f4779u4 = iE;
            ByteBuffer byteBufferN = this.f4781v1.n(iE);
            this.f4784v4 = byteBufferN;
            if (byteBufferN != null) {
                byteBufferN.position(this.I.offset);
                ByteBuffer byteBuffer = this.f4784v4;
                MediaCodec.BufferInfo bufferInfo2 = this.I;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f4765m4) {
                MediaCodec.BufferInfo bufferInfo3 = this.I;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                    long j11 = this.I4;
                    if (j11 != -9223372036854775807L) {
                        bufferInfo3.presentationTimeUs = j11;
                    }
                }
            }
            this.f4786w4 = F0(this.I.presentationTimeUs);
            long j12 = this.J4;
            long j13 = this.I.presentationTimeUs;
            this.f4790x4 = j12 == j13;
            q1(j13);
        }
        if (this.f4783v3 && this.G4) {
            try {
                k kVar = this.f4781v1;
                ByteBuffer byteBuffer2 = this.f4784v4;
                int i11 = this.f4779u4;
                MediaCodec.BufferInfo bufferInfo4 = this.I;
                z11 = false;
                try {
                    zV0 = V0(positionUs, elapsedRealtimeUs, kVar, byteBuffer2, i11, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f4786w4, this.f4790x4, this.W);
                } catch (IllegalStateException unused2) {
                    U0();
                    if (this.L4) {
                        Z0();
                    }
                    return z11;
                }
            } catch (IllegalStateException unused3) {
                z11 = false;
            }
        } else {
            z11 = false;
            k kVar2 = this.f4781v1;
            ByteBuffer byteBuffer3 = this.f4784v4;
            int i12 = this.f4779u4;
            MediaCodec.BufferInfo bufferInfo5 = this.I;
            zV0 = V0(positionUs, elapsedRealtimeUs, kVar2, byteBuffer3, i12, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f4786w4, this.f4790x4, this.W);
        }
        if (zV0) {
            R0(this.I.presentationTimeUs);
            boolean z12 = (this.I.flags & 4) != 0 ? true : z11;
            e1();
            if (!z12) {
                return true;
            }
            U0();
        }
        return z11;
    }

    private boolean i0(l codecInfo, Format newFormat, @Nullable DrmSession oldSession, @Nullable DrmSession newSession) throws ExoPlaybackException {
        z zVarX0;
        if (oldSession == newSession) {
            return false;
        }
        if (newSession == null || oldSession == null || s0.f6669a < 23) {
            return true;
        }
        UUID uuid = com.google.android.exoplayer2.i.f4679e;
        if (uuid.equals(oldSession.g()) || uuid.equals(newSession.g()) || (zVarX0 = x0(newSession)) == null) {
            return true;
        }
        return !codecInfo.f4870g && L0(zVarX0, newFormat);
    }

    private void i1(@Nullable DrmSession session) {
        DrmSession.d(this.Y, session);
        this.Y = session;
    }

    private boolean j1(long renderStartTimeMs) {
        return this.f4761b1 == -9223372036854775807L || SystemClock.elapsedRealtime() - renderStartTimeMs < this.f4761b1;
    }

    private boolean m0() throws ExoPlaybackException {
        k kVar = this.f4781v1;
        if (kVar == null || this.D4 == 2 || this.K4) {
            return false;
        }
        if (this.f4778t4 < 0) {
            int iM = kVar.m();
            this.f4778t4 = iM;
            if (iM < 0) {
                return false;
            }
            this.f4791y.f4383b = this.f4781v1.j(iM);
            this.f4791y.clear();
        }
        if (this.D4 == 1) {
            if (!this.f4773q4) {
                this.G4 = true;
                this.f4781v1.l(this.f4778t4, 0, 0, 0L, 4);
                d1();
            }
            this.D4 = 2;
            return false;
        }
        if (this.f4767o4) {
            this.f4767o4 = false;
            ByteBuffer byteBuffer = this.f4791y.f4383b;
            byte[] bArr = W4;
            byteBuffer.put(bArr);
            this.f4781v1.l(this.f4778t4, 0, bArr.length, 0L, 0);
            d1();
            this.F4 = true;
            return true;
        }
        if (this.C4 == 1) {
            for (int i11 = 0; i11 < this.f4788x1.f4040s.size(); i11++) {
                this.f4791y.f4383b.put(this.f4788x1.f4040s.get(i11));
            }
            this.C4 = 2;
        }
        int iPosition = this.f4791y.f4383b.position();
        u0 u0VarD = D();
        try {
            int iO = O(u0VarD, this.f4791y, 0);
            if (h()) {
                this.J4 = this.I4;
            }
            if (iO == -3) {
                return false;
            }
            if (iO == -5) {
                if (this.C4 == 2) {
                    this.f4791y.clear();
                    this.C4 = 1;
                }
                P0(u0VarD);
                return true;
            }
            if (this.f4791y.isEndOfStream()) {
                if (this.C4 == 2) {
                    this.f4791y.clear();
                    this.C4 = 1;
                }
                this.K4 = true;
                if (!this.F4) {
                    U0();
                    return false;
                }
                try {
                    if (!this.f4773q4) {
                        this.G4 = true;
                        this.f4781v1.l(this.f4778t4, 0, 0, 0L, 4);
                        d1();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e11) {
                    throw A(e11, this.Q, com.google.android.exoplayer2.i.b(e11.getErrorCode()));
                }
            }
            if (!this.F4 && !this.f4791y.isKeyFrame()) {
                this.f4791y.clear();
                if (this.C4 == 2) {
                    this.C4 = 1;
                }
                return true;
            }
            boolean zI = this.f4791y.i();
            if (zI) {
                this.f4791y.f4382a.b(iPosition);
            }
            if (this.f4789x2 && !zI) {
                com.google.android.exoplayer2.util.x.b(this.f4791y.f4383b);
                if (this.f4791y.f4383b.position() == 0) {
                    return true;
                }
                this.f4789x2 = false;
            }
            DecoderInputBuffer decoderInputBuffer = this.f4791y;
            long jC = decoderInputBuffer.f4385d;
            j jVar = this.f4775r4;
            if (jVar != null) {
                jC = jVar.c(this.Q, decoderInputBuffer);
            }
            long j11 = jC;
            if (this.f4791y.isDecodeOnly()) {
                this.H.add(Long.valueOf(j11));
            }
            if (this.M4) {
                this.B.a(j11, this.Q);
                this.M4 = false;
            }
            if (this.f4775r4 != null) {
                this.I4 = Math.max(this.I4, this.f4791y.f4385d);
            } else {
                this.I4 = Math.max(this.I4, j11);
            }
            this.f4791y.h();
            if (this.f4791y.hasSupplementalData()) {
                B0(this.f4791y);
            }
            T0(this.f4791y);
            try {
                if (zI) {
                    this.f4781v1.g(this.f4778t4, 0, this.f4791y.f4382a, j11, 0);
                } else {
                    this.f4781v1.l(this.f4778t4, 0, this.f4791y.f4383b.limit(), j11, 0);
                }
                d1();
                this.F4 = true;
                this.C4 = 0;
                this.S4.f4403c++;
                return true;
            } catch (MediaCodec.CryptoException e12) {
                throw A(e12, this.Q, com.google.android.exoplayer2.i.b(e12.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e13) {
            M0(e13);
            X0(0);
            n0();
            return true;
        }
    }

    private void n0() {
        try {
            this.f4781v1.flush();
        } finally {
            b1();
        }
    }

    protected static boolean n1(Format format) {
        Class<? extends com.google.android.exoplayer2.drm.x> cls = format.Z;
        return cls == null || z.class.equals(cls);
    }

    private boolean o1(Format format) throws ExoPlaybackException {
        if (s0.f6669a >= 23 && this.f4781v1 != null && this.E4 != 3 && getState() != 0) {
            float fU0 = u0(this.f4769p1, format, F());
            float f11 = this.V1;
            if (f11 == fU0) {
                return true;
            }
            if (fU0 == -1.0f) {
                f0();
                return false;
            }
            if (f11 == -1.0f && fU0 <= this.f4785w) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fU0);
            this.f4781v1.c(bundle);
            this.V1 = fU0;
        }
        return true;
    }

    @RequiresApi(23)
    private void p1() throws ExoPlaybackException {
        try {
            this.Z.setMediaDrmSession(x0(this.Y).f4564b);
            f1(this.Y);
            this.D4 = 0;
            this.E4 = 0;
        } catch (MediaCryptoException e11) {
            throw A(e11, this.Q, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
        }
    }

    private List<l> q0(boolean mediaCryptoRequiresSecureDecoder) throws MediaCodecUtil.DecoderQueryException {
        List<l> listW0 = w0(this.f4776s, this.Q, mediaCryptoRequiresSecureDecoder);
        if (listW0.isEmpty() && mediaCryptoRequiresSecureDecoder) {
            listW0 = w0(this.f4776s, this.Q, false);
            if (!listW0.isEmpty()) {
                String str = this.Q.f4038q;
                String strValueOf = String.valueOf(listW0);
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 99 + strValueOf.length());
                sb2.append("Drm session requires secure decoder for ");
                sb2.append(str);
                sb2.append(", but no secure decoder available. Trying to proceed with ");
                sb2.append(strValueOf);
                sb2.append(".");
                com.google.android.exoplayer2.util.s.h("MediaCodecRenderer", sb2.toString());
            }
        }
        return listW0;
    }

    @Nullable
    private z x0(DrmSession drmSession) throws ExoPlaybackException {
        com.google.android.exoplayer2.drm.x xVarH = drmSession.h();
        if (xVarH == null || (xVarH instanceof z)) {
            return (z) xVarH;
        }
        String strValueOf = String.valueOf(xVarH);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 42);
        sb2.append("Expecting FrameworkMediaCrypto but found: ");
        sb2.append(strValueOf);
        throw A(new IllegalArgumentException(sb2.toString()), this.Q, PlaybackException.ERROR_CODE_DRM_SCHEME_UNSUPPORTED);
    }

    protected float A0() {
        return this.f4763i1;
    }

    @Override // com.google.android.exoplayer2.g
    protected void H() {
        this.Q = null;
        this.T4 = -9223372036854775807L;
        this.U4 = -9223372036854775807L;
        this.V4 = 0;
        p0();
    }

    @Override // com.google.android.exoplayer2.g
    protected void I(boolean joining, boolean mayRenderStartOfStream) throws ExoPlaybackException {
        this.S4 = new com.google.android.exoplayer2.decoder.d();
    }

    @Override // com.google.android.exoplayer2.g
    protected void J(long positionUs, boolean joining) throws ExoPlaybackException {
        this.K4 = false;
        this.L4 = false;
        this.N4 = false;
        if (this.f4794y4) {
            this.A.clear();
            this.f4795z.clear();
            this.f4796z4 = false;
        } else {
            o0();
        }
        if (this.B.l() > 0) {
            this.M4 = true;
        }
        this.B.c();
        int i11 = this.V4;
        if (i11 != 0) {
            this.U4 = this.M[i11 - 1];
            this.T4 = this.L[i11 - 1];
            this.V4 = 0;
        }
    }

    protected final void J0() throws ExoPlaybackException {
        Format format;
        if (this.f4781v1 != null || this.f4794y4 || (format = this.Q) == null) {
            return;
        }
        if (this.Y == null && l1(format)) {
            D0(this.Q);
            return;
        }
        f1(this.Y);
        String str = this.Q.f4038q;
        DrmSession drmSession = this.X;
        if (drmSession != null) {
            if (this.Z == null) {
                z zVarX0 = x0(drmSession);
                if (zVarX0 != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(zVarX0.f4563a, zVarX0.f4564b);
                        this.Z = mediaCrypto;
                        this.f4768p0 = !zVarX0.f4565c && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e11) {
                        throw A(e11, this.Q, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
                    }
                } else if (this.X.a() == null) {
                    return;
                }
            }
            if (z.f4562d) {
                int state = this.X.getState();
                if (state == 1) {
                    DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) com.google.android.exoplayer2.util.a.e(this.X.a());
                    throw A(drmSessionException, this.Q, drmSessionException.errorCode);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            K0(this.Z, this.f4768p0);
        } catch (DecoderInitializationException e12) {
            throw A(e12, this.Q, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);
        }
    }

    @Override // com.google.android.exoplayer2.g
    protected void K() {
        try {
            d0();
            Z0();
        } finally {
            i1(null);
        }
    }

    protected abstract void M0(Exception codecError);

    @Override // com.google.android.exoplayer2.g
    protected void N(Format[] formats, long startPositionUs, long offsetUs) throws ExoPlaybackException {
        if (this.U4 == -9223372036854775807L) {
            com.google.android.exoplayer2.util.a.g(this.T4 == -9223372036854775807L);
            this.T4 = startPositionUs;
            this.U4 = offsetUs;
            return;
        }
        int i11 = this.V4;
        long[] jArr = this.M;
        if (i11 == jArr.length) {
            long j11 = jArr[i11 - 1];
            StringBuilder sb2 = new StringBuilder(65);
            sb2.append("Too many stream changes, so dropping offset: ");
            sb2.append(j11);
            com.google.android.exoplayer2.util.s.h("MediaCodecRenderer", sb2.toString());
        } else {
            this.V4 = i11 + 1;
        }
        long[] jArr2 = this.L;
        int i12 = this.V4;
        jArr2[i12 - 1] = startPositionUs;
        this.M[i12 - 1] = offsetUs;
        this.P[i12 - 1] = this.I4;
    }

    protected abstract void N0(String name, long initializedTimestampMs, long initializationDurationMs);

    protected abstract void O0(String name);

    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    @androidx.annotation.Nullable
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.google.android.exoplayer2.decoder.e P0(com.google.android.exoplayer2.u0 r12) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.P0(com.google.android.exoplayer2.u0):com.google.android.exoplayer2.decoder.e");
    }

    protected abstract void Q0(Format format, @Nullable MediaFormat mediaFormat) throws ExoPlaybackException;

    @CallSuper
    protected void R0(long presentationTimeUs) {
        while (true) {
            int i11 = this.V4;
            if (i11 == 0 || presentationTimeUs < this.P[0]) {
                return;
            }
            long[] jArr = this.L;
            this.T4 = jArr[0];
            this.U4 = this.M[0];
            int i12 = i11 - 1;
            this.V4 = i12;
            System.arraycopy(jArr, 1, jArr, 0, i12);
            long[] jArr2 = this.M;
            System.arraycopy(jArr2, 1, jArr2, 0, this.V4);
            long[] jArr3 = this.P;
            System.arraycopy(jArr3, 1, jArr3, 0, this.V4);
            S0();
        }
    }

    protected abstract com.google.android.exoplayer2.decoder.e S(l codecInfo, Format oldFormat, Format newFormat);

    protected abstract void T0(DecoderInputBuffer buffer) throws ExoPlaybackException;

    protected abstract boolean V0(long positionUs, long elapsedRealtimeUs, @Nullable k codec, @Nullable ByteBuffer buffer, int bufferIndex, int bufferFlags, int sampleCount, long bufferPresentationTimeUs, boolean isDecodeOnlyBuffer, boolean isLastBuffer, Format format) throws ExoPlaybackException;

    protected void Z0() {
        try {
            k kVar = this.f4781v1;
            if (kVar != null) {
                kVar.release();
                this.S4.f4402b++;
                O0(this.f4770p2.f4864a);
            }
            this.f4781v1 = null;
            try {
                MediaCrypto mediaCrypto = this.Z;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th2) {
            this.f4781v1 = null;
            try {
                MediaCrypto mediaCrypto2 = this.Z;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th2;
            } finally {
            }
        }
    }

    @Override // com.google.android.exoplayer2.n1
    public final int a(Format format) throws ExoPlaybackException {
        try {
            return m1(this.f4776s, format);
        } catch (MediaCodecUtil.DecoderQueryException e11) {
            throw A(e11, format, PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED);
        }
    }

    @CallSuper
    protected void b1() {
        d1();
        e1();
        this.f4777s4 = -9223372036854775807L;
        this.G4 = false;
        this.F4 = false;
        this.f4767o4 = false;
        this.f4772p4 = false;
        this.f4786w4 = false;
        this.f4790x4 = false;
        this.H.clear();
        this.I4 = -9223372036854775807L;
        this.J4 = -9223372036854775807L;
        j jVar = this.f4775r4;
        if (jVar != null) {
            jVar.b();
        }
        this.D4 = 0;
        this.E4 = 0;
        this.C4 = this.B4 ? 1 : 0;
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean c() {
        return this.L4;
    }

    protected MediaCodecDecoderException c0(Throwable cause, @Nullable l codecInfo) {
        return new MediaCodecDecoderException(cause, codecInfo);
    }

    @CallSuper
    protected void c1() {
        b1();
        this.R4 = null;
        this.f4775r4 = null;
        this.f4762b2 = null;
        this.f4770p2 = null;
        this.f4788x1 = null;
        this.f4792y1 = null;
        this.M1 = false;
        this.H4 = false;
        this.V1 = -1.0f;
        this.f4782v2 = 0;
        this.f4789x2 = false;
        this.f4793y2 = false;
        this.V2 = false;
        this.f4771p3 = false;
        this.f4783v3 = false;
        this.f4765m4 = false;
        this.f4766n4 = false;
        this.f4773q4 = false;
        this.B4 = false;
        this.C4 = 0;
        this.f4768p0 = false;
    }

    protected final void g1() {
        this.N4 = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void h1(ExoPlaybackException exception) {
        this.R4 = exception;
    }

    @Override // com.google.android.exoplayer2.m1
    public boolean isReady() {
        return this.Q != null && (G() || C0() || (this.f4777s4 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f4777s4));
    }

    public void j0(boolean enabled) {
        this.O4 = enabled;
    }

    public void k0(boolean enabled) {
        this.P4 = enabled;
    }

    protected boolean k1(l codecInfo) {
        return true;
    }

    public void l0(boolean enabled) {
        this.Q4 = enabled;
    }

    protected boolean l1(Format format) {
        return false;
    }

    @Override // com.google.android.exoplayer2.m1
    public void m(long positionUs, long elapsedRealtimeUs) throws ExoPlaybackException {
        boolean z11 = false;
        if (this.N4) {
            this.N4 = false;
            U0();
        }
        ExoPlaybackException exoPlaybackException = this.R4;
        if (exoPlaybackException != null) {
            this.R4 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.L4) {
                a1();
                return;
            }
            if (this.Q != null || X0(2)) {
                J0();
                if (this.f4794y4) {
                    p0.a("bypassRender");
                    while (R(positionUs, elapsedRealtimeUs)) {
                    }
                    p0.c();
                } else if (this.f4781v1 != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    p0.a("drainAndFeed");
                    while (h0(positionUs, elapsedRealtimeUs) && j1(jElapsedRealtime)) {
                    }
                    while (m0() && j1(jElapsedRealtime)) {
                    }
                    p0.c();
                } else {
                    this.S4.f4404d += P(positionUs);
                    X0(1);
                }
                this.S4.c();
            }
        } catch (IllegalStateException e11) {
            if (!G0(e11)) {
                throw e11;
            }
            M0(e11);
            if (s0.f6669a >= 21 && I0(e11)) {
                z11 = true;
            }
            if (z11) {
                Z0();
            }
            throw B(c0(e11, s0()), this.Q, z11, PlaybackException.ERROR_CODE_DECODING_FAILED);
        }
    }

    protected abstract int m1(n mediaCodecSelector, Format format) throws MediaCodecUtil.DecoderQueryException;

    protected final boolean o0() throws ExoPlaybackException {
        boolean zP0 = p0();
        if (zP0) {
            J0();
        }
        return zP0;
    }

    protected boolean p0() {
        if (this.f4781v1 == null) {
            return false;
        }
        if (this.E4 == 3 || this.f4793y2 || ((this.V2 && !this.H4) || (this.f4771p3 && this.G4))) {
            Z0();
            return true;
        }
        n0();
        return false;
    }

    protected final void q1(long presentationTimeUs) throws ExoPlaybackException {
        boolean z11;
        Format formatJ = this.B.j(presentationTimeUs);
        if (formatJ == null && this.M1) {
            formatJ = this.B.i();
        }
        if (formatJ != null) {
            this.W = formatJ;
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 || (this.M1 && this.W != null)) {
            Q0(this.W, this.f4792y1);
            this.M1 = false;
        }
    }

    @Nullable
    protected final k r0() {
        return this.f4781v1;
    }

    @Nullable
    protected final l s0() {
        return this.f4770p2;
    }

    protected boolean t0() {
        return false;
    }

    protected abstract float u0(float targetPlaybackSpeed, Format format, Format[] streamFormats);

    @Nullable
    protected final MediaFormat v0() {
        return this.f4792y1;
    }

    protected abstract List<l> w0(n mediaCodecSelector, Format format, boolean requiresSecureDecoder) throws MediaCodecUtil.DecoderQueryException;

    @Override // com.google.android.exoplayer2.m1
    public void y(float currentPlaybackSpeed, float targetPlaybackSpeed) throws ExoPlaybackException {
        this.f4763i1 = currentPlaybackSpeed;
        this.f4769p1 = targetPlaybackSpeed;
        o1(this.f4788x1);
    }

    @Nullable
    protected abstract k.a y0(l codecInfo, Format format, @Nullable MediaCrypto crypto, float codecOperatingRate);

    @Override // com.google.android.exoplayer2.g, com.google.android.exoplayer2.n1
    public final int z() {
        return 8;
    }

    protected final long z0() {
        return this.U4;
    }

    public static class DecoderInitializationException extends Exception {
        private static final int CUSTOM_ERROR_CODE_BASE = -50000;
        private static final int DECODER_QUERY_ERROR = -49998;
        private static final int NO_SUITABLE_DECODER_ERROR = -49999;

        @Nullable
        public final l codecInfo;

        @Nullable
        public final String diagnosticInfo;

        @Nullable
        public final DecoderInitializationException fallbackDecoderInitializationException;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(Format format, @Nullable Throwable cause, boolean secureDecoderRequired, int errorCode) {
            String strValueOf = String.valueOf(format);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
            sb2.append("Decoder init failed: [");
            sb2.append(errorCode);
            sb2.append("], ");
            sb2.append(strValueOf);
            this(sb2.toString(), cause, format.f4038q, secureDecoderRequired, null, buildCustomDiagnosticInfo(errorCode), null);
        }

        private static String buildCustomDiagnosticInfo(int errorCode) {
            String str = errorCode < 0 ? "neg_" : "";
            int iAbs = Math.abs(errorCode);
            StringBuilder sb2 = new StringBuilder(str.length() + 71);
            sb2.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
            sb2.append(str);
            sb2.append(iAbs);
            return sb2.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @CheckResult
        public DecoderInitializationException copyWithFallbackException(DecoderInitializationException fallbackException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, fallbackException);
        }

        @Nullable
        @RequiresApi(21)
        private static String getDiagnosticInfoV21(@Nullable Throwable cause) {
            if (cause instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) cause).getDiagnosticInfo();
            }
            return null;
        }

        public DecoderInitializationException(Format format, @Nullable Throwable cause, boolean secureDecoderRequired, l mediaCodecInfo) {
            String str = mediaCodecInfo.f4864a;
            String strValueOf = String.valueOf(format);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 23 + strValueOf.length());
            sb2.append("Decoder init failed: ");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(strValueOf);
            this(sb2.toString(), cause, format.f4038q, secureDecoderRequired, mediaCodecInfo, s0.f6669a >= 21 ? getDiagnosticInfoV21(cause) : null, null);
        }

        private DecoderInitializationException(String message, @Nullable Throwable cause, String mimeType, boolean secureDecoderRequired, @Nullable l mediaCodecInfo, @Nullable String diagnosticInfo, @Nullable DecoderInitializationException fallbackDecoderInitializationException) {
            super(message, cause);
            this.mimeType = mimeType;
            this.secureDecoderRequired = secureDecoderRequired;
            this.codecInfo = mediaCodecInfo;
            this.diagnosticInfo = diagnosticInfo;
            this.fallbackDecoderInitializationException = fallbackDecoderInitializationException;
        }
    }

    @Override // com.google.android.exoplayer2.g
    protected void L() {
    }

    @Override // com.google.android.exoplayer2.g
    protected void M() {
    }

    protected void S0() {
    }

    protected void a1() throws ExoPlaybackException {
    }

    protected void B0(DecoderInputBuffer buffer) throws ExoPlaybackException {
    }
}
