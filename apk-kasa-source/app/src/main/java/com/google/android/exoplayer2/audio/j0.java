package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.s;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.k;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class j0 extends MediaCodecRenderer implements com.google.android.exoplayer2.util.u {
    private final Context X4;
    private final s.a Y4;
    private final AudioSink Z4;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    private int f4194a5;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    private boolean f4195b5;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    @Nullable
    private Format f4196c5;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    private long f4197d5;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    private boolean f4198e5;

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    private boolean f4199f5;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    private boolean f4200g5;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    private boolean f4201h5;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    @Nullable
    private m1.a f4202i5;

    /* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
    private final class b implements AudioSink.a {
        private b() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void a(boolean skipSilenceEnabled) {
            j0.this.Y4.C(skipSilenceEnabled);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void b(long playoutStartSystemTimeMs) {
            j0.this.Y4.B(playoutStartSystemTimeMs);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void c(int bufferSize, long bufferSizeMs, long elapsedSinceLastFeedMs) {
            j0.this.Y4.D(bufferSize, bufferSizeMs, elapsedSinceLastFeedMs);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void d(Exception audioSinkError) {
            com.google.android.exoplayer2.util.s.d("MediaCodecAudioRenderer", "Audio sink error", audioSinkError);
            j0.this.Y4.l(audioSinkError);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void e(long bufferEmptyingDeadlineMs) {
            if (j0.this.f4202i5 != null) {
                j0.this.f4202i5.b(bufferEmptyingDeadlineMs);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void f() {
            j0.this.y1();
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void g() {
            if (j0.this.f4202i5 != null) {
                j0.this.f4202i5.a();
            }
        }
    }

    public j0(Context context, com.google.android.exoplayer2.mediacodec.n mediaCodecSelector, boolean enableDecoderFallback, @Nullable Handler eventHandler, @Nullable s eventListener, AudioSink audioSink) {
        this(context, k.b.f4863a, mediaCodecSelector, enableDecoderFallback, eventHandler, eventListener, audioSink);
    }

    private static boolean t1(String codecName) {
        if (s0.f6669a < 24 && "OMX.SEC.aac.dec".equals(codecName) && "samsung".equals(s0.f6671c)) {
            String str = s0.f6670b;
            if (str.startsWith("zeroflte") || str.startsWith("herolte") || str.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    private static boolean u1() {
        if (s0.f6669a == 23) {
            String str = s0.f6672d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    private int v1(com.google.android.exoplayer2.mediacodec.l codecInfo, Format format) {
        int i11;
        if (!"OMX.google.raw.decoder".equals(codecInfo.f4864a) || (i11 = s0.f6669a) >= 24 || (i11 == 23 && s0.p0(this.X4))) {
            return format.f4039r;
        }
        return -1;
    }

    private void z1() {
        long jP = this.Z4.p(c());
        if (jP != Long.MIN_VALUE) {
            if (!this.f4199f5) {
                jP = Math.max(this.f4197d5, jP);
            }
            this.f4197d5 = jP;
            this.f4199f5 = false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    protected void H() {
        this.f4200g5 = true;
        try {
            this.Z4.flush();
            try {
                super.H();
            } finally {
            }
        } catch (Throwable th2) {
            try {
                super.H();
                throw th2;
            } finally {
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    protected void I(boolean joining, boolean mayRenderStartOfStream) throws ExoPlaybackException {
        super.I(joining, mayRenderStartOfStream);
        this.Y4.p(this.S4);
        if (C().f5035a) {
            this.Z4.h();
        } else {
            this.Z4.b();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    protected void J(long positionUs, boolean joining) throws ExoPlaybackException {
        super.J(positionUs, joining);
        if (this.f4201h5) {
            this.Z4.g();
        } else {
            this.Z4.flush();
        }
        this.f4197d5 = positionUs;
        this.f4198e5 = true;
        this.f4199f5 = true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    protected void K() {
        try {
            super.K();
        } finally {
            if (this.f4200g5) {
                this.f4200g5 = false;
                this.Z4.reset();
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    protected void L() {
        super.L();
        this.Z4.play();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.g
    protected void M() {
        z1();
        this.Z4.pause();
        super.M();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void M0(Exception codecError) {
        com.google.android.exoplayer2.util.s.d("MediaCodecAudioRenderer", "Audio codec error", codecError);
        this.Y4.k(codecError);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void N0(String name, long initializedTimestampMs, long initializationDurationMs) {
        this.Y4.m(name, initializedTimestampMs, initializationDurationMs);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void O0(String name) {
        this.Y4.n(name);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @Nullable
    protected com.google.android.exoplayer2.decoder.e P0(u0 formatHolder) throws ExoPlaybackException {
        com.google.android.exoplayer2.decoder.e eVarP0 = super.P0(formatHolder);
        this.Y4.q(formatHolder.f5972b, eVarP0);
        return eVarP0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void Q0(Format format, @Nullable MediaFormat mediaFormat) throws ExoPlaybackException {
        int i11;
        Format format2 = this.f4196c5;
        int[] iArr = null;
        if (format2 != null) {
            format = format2;
        } else if (r0() != null) {
            Format formatE = new Format.b().e0(MediaMimeType.AUDIO_RAW).Y(MediaMimeType.AUDIO_RAW.equals(format.f4038q) ? format.Q : (s0.f6669a < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? s0.V(mediaFormat.getInteger("v-bits-per-sample")) : MediaMimeType.AUDIO_RAW.equals(format.f4038q) ? format.Q : 2 : mediaFormat.getInteger("pcm-encoding")).M(format.W).N(format.X).H(mediaFormat.getInteger("channel-count")).f0(mediaFormat.getInteger("sample-rate")).E();
            if (this.f4195b5 && formatE.M == 6 && (i11 = format.M) < 6) {
                iArr = new int[i11];
                for (int i12 = 0; i12 < format.M; i12++) {
                    iArr[i12] = i12;
                }
            }
            format = formatE;
        }
        try {
            this.Z4.s(format, 0, iArr);
        } catch (AudioSink.ConfigurationException e11) {
            throw A(e11, e11.format, PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected com.google.android.exoplayer2.decoder.e S(com.google.android.exoplayer2.mediacodec.l codecInfo, Format oldFormat, Format newFormat) {
        com.google.android.exoplayer2.decoder.e eVarE = codecInfo.e(oldFormat, newFormat);
        int i11 = eVarE.f4416e;
        if (v1(codecInfo, newFormat) > this.f4194a5) {
            i11 |= 64;
        }
        int i12 = i11;
        return new com.google.android.exoplayer2.decoder.e(codecInfo.f4864a, oldFormat, newFormat, i12 != 0 ? 0 : eVarE.f4415d, i12);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void S0() {
        super.S0();
        this.Z4.q();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void T0(DecoderInputBuffer buffer) {
        if (!this.f4198e5 || buffer.isDecodeOnly()) {
            return;
        }
        if (Math.abs(buffer.f4385d - this.f4197d5) > 500000) {
            this.f4197d5 = buffer.f4385d;
        }
        this.f4198e5 = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean V0(long positionUs, long elapsedRealtimeUs, @Nullable com.google.android.exoplayer2.mediacodec.k codec, @Nullable ByteBuffer buffer, int bufferIndex, int bufferFlags, int sampleCount, long bufferPresentationTimeUs, boolean isDecodeOnlyBuffer, boolean isLastBuffer, Format format) throws ExoPlaybackException {
        com.google.android.exoplayer2.util.a.e(buffer);
        if (this.f4196c5 != null && (bufferFlags & 2) != 0) {
            ((com.google.android.exoplayer2.mediacodec.k) com.google.android.exoplayer2.util.a.e(codec)).f(bufferIndex, false);
            return true;
        }
        if (isDecodeOnlyBuffer) {
            if (codec != null) {
                codec.f(bufferIndex, false);
            }
            this.S4.f4406f += sampleCount;
            this.Z4.q();
            return true;
        }
        try {
            if (!this.Z4.k(buffer, bufferPresentationTimeUs, sampleCount)) {
                return false;
            }
            if (codec != null) {
                codec.f(bufferIndex, false);
            }
            this.S4.f4405e += sampleCount;
            return true;
        } catch (AudioSink.InitializationException e11) {
            throw B(e11, e11.format, e11.isRecoverable, PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED);
        } catch (AudioSink.WriteException e12) {
            throw B(e12, format, e12.isRecoverable, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void a1() throws ExoPlaybackException {
        try {
            this.Z4.o();
        } catch (AudioSink.WriteException e11) {
            throw B(e11, e11.format, e11.isRecoverable, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.m1
    public boolean c() {
        return super.c() && this.Z4.c();
    }

    @Override // com.google.android.exoplayer2.util.u
    public void d(h1 playbackParameters) {
        this.Z4.d(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.util.u
    public h1 e() {
        return this.Z4.e();
    }

    @Override // com.google.android.exoplayer2.util.u
    public long g() {
        if (getState() == 2) {
            z1();
        }
        return this.f4197d5;
    }

    @Override // com.google.android.exoplayer2.m1, com.google.android.exoplayer2.n1
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.m1
    public boolean isReady() {
        return this.Z4.i() || super.isReady();
    }

    @Override // com.google.android.exoplayer2.g, com.google.android.exoplayer2.j1.b
    public void j(int messageType, @Nullable Object message) throws ExoPlaybackException {
        if (messageType == 2) {
            this.Z4.r(((Float) message).floatValue());
        }
        if (messageType == 3) {
            this.Z4.f((e) message);
            return;
        }
        if (messageType == 5) {
            this.Z4.n((v) message);
            return;
        }
        switch (messageType) {
            case 101:
                this.Z4.t(((Boolean) message).booleanValue());
                break;
            case 102:
                this.Z4.j(((Integer) message).intValue());
                break;
            case 103:
                this.f4202i5 = (m1.a) message;
                break;
            default:
                super.j(messageType, message);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean l1(Format format) {
        return this.Z4.a(format);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected int m1(com.google.android.exoplayer2.mediacodec.n mediaCodecSelector, Format format) throws MediaCodecUtil.DecoderQueryException {
        if (!com.google.android.exoplayer2.util.w.o(format.f4038q)) {
            return n1.u(0);
        }
        int i11 = s0.f6669a >= 21 ? 32 : 0;
        boolean z11 = format.Z != null;
        boolean zN1 = MediaCodecRenderer.n1(format);
        int i12 = 8;
        if (zN1 && this.Z4.a(format) && (!z11 || MediaCodecUtil.u() != null)) {
            return n1.l(4, 8, i11);
        }
        if (MediaMimeType.AUDIO_RAW.equals(format.f4038q) && !this.Z4.a(format)) {
            return n1.u(1);
        }
        if (!this.Z4.a(s0.W(2, format.M, format.P))) {
            return n1.u(1);
        }
        List<com.google.android.exoplayer2.mediacodec.l> listW0 = w0(mediaCodecSelector, format, false);
        if (listW0.isEmpty()) {
            return n1.u(1);
        }
        if (!zN1) {
            return n1.u(2);
        }
        com.google.android.exoplayer2.mediacodec.l lVar = listW0.get(0);
        boolean zM = lVar.m(format);
        if (zM && lVar.o(format)) {
            i12 = 16;
        }
        return n1.l(zM ? 4 : 3, i12, i11);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected float u0(float targetPlaybackSpeed, Format format, Format[] streamFormats) {
        int iMax = -1;
        for (Format format2 : streamFormats) {
            int i11 = format2.P;
            if (i11 != -1) {
                iMax = Math.max(iMax, i11);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return targetPlaybackSpeed * iMax;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected List<com.google.android.exoplayer2.mediacodec.l> w0(com.google.android.exoplayer2.mediacodec.n mediaCodecSelector, Format format, boolean requiresSecureDecoder) throws MediaCodecUtil.DecoderQueryException {
        com.google.android.exoplayer2.mediacodec.l lVarU;
        String str = format.f4038q;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.Z4.a(format) && (lVarU = MediaCodecUtil.u()) != null) {
            return Collections.singletonList(lVarU);
        }
        List<com.google.android.exoplayer2.mediacodec.l> listT = MediaCodecUtil.t(mediaCodecSelector.a(str, requiresSecureDecoder, false), format);
        if ("audio/eac3-joc".equals(str)) {
            ArrayList arrayList = new ArrayList(listT);
            arrayList.addAll(mediaCodecSelector.a("audio/eac3", requiresSecureDecoder, false));
            listT = arrayList;
        }
        return Collections.unmodifiableList(listT);
    }

    protected int w1(com.google.android.exoplayer2.mediacodec.l codecInfo, Format format, Format[] streamFormats) {
        int iV1 = v1(codecInfo, format);
        if (streamFormats.length == 1) {
            return iV1;
        }
        for (Format format2 : streamFormats) {
            if (codecInfo.e(format, format2).f4415d != 0) {
                iV1 = Math.max(iV1, v1(codecInfo, format2));
            }
        }
        return iV1;
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat x1(Format format, String codecMimeType, int codecMaxInputSize, float codecOperatingRate) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", codecMimeType);
        mediaFormat.setInteger("channel-count", format.M);
        mediaFormat.setInteger("sample-rate", format.P);
        com.google.android.exoplayer2.util.v.e(mediaFormat, format.f4040s);
        com.google.android.exoplayer2.util.v.d(mediaFormat, "max-input-size", codecMaxInputSize);
        int i11 = s0.f6669a;
        if (i11 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (codecOperatingRate != -1.0f && !u1()) {
                mediaFormat.setFloat("operating-rate", codecOperatingRate);
            }
        }
        if (i11 <= 28 && "audio/ac4".equals(format.f4038q)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i11 >= 24 && this.Z4.m(s0.W(4, format.M, format.P)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        return mediaFormat;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected k.a y0(com.google.android.exoplayer2.mediacodec.l codecInfo, Format format, @Nullable MediaCrypto crypto, float codecOperatingRate) {
        this.f4194a5 = w1(codecInfo, format, F());
        this.f4195b5 = t1(codecInfo.f4864a);
        MediaFormat mediaFormatX1 = x1(format, codecInfo.f4866c, this.f4194a5, codecOperatingRate);
        this.f4196c5 = MediaMimeType.AUDIO_RAW.equals(codecInfo.f4865b) && !MediaMimeType.AUDIO_RAW.equals(format.f4038q) ? format : null;
        return new k.a(codecInfo, mediaFormatX1, format, null, crypto, 0);
    }

    @CallSuper
    protected void y1() {
        this.f4199f5 = true;
    }

    public j0(Context context, k.b codecAdapterFactory, com.google.android.exoplayer2.mediacodec.n mediaCodecSelector, boolean enableDecoderFallback, @Nullable Handler eventHandler, @Nullable s eventListener, AudioSink audioSink) {
        super(1, codecAdapterFactory, mediaCodecSelector, enableDecoderFallback, 44100.0f);
        this.X4 = context.getApplicationContext();
        this.Z4 = audioSink;
        this.Y4 = new s.a(eventHandler, eventListener);
        audioSink.l(new b());
    }

    @Override // com.google.android.exoplayer2.g, com.google.android.exoplayer2.m1
    @Nullable
    public com.google.android.exoplayer2.util.u p() {
        return this;
    }
}
