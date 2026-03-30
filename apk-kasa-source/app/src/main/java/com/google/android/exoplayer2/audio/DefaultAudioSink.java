package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.u;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static boolean f4091a0 = false;
    private long A;
    private long B;
    private long C;
    private int D;
    private boolean E;
    private boolean F;
    private long G;
    private float H;
    private AudioProcessor[] I;
    private ByteBuffer[] J;

    @Nullable
    private ByteBuffer K;
    private int L;

    @Nullable
    private ByteBuffer M;
    private byte[] N;
    private int O;
    private int P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private int U;
    private v V;
    private boolean W;
    private long X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final com.google.android.exoplayer2.audio.g f4092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f4093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f4095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q0 f4096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AudioProcessor[] f4097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AudioProcessor[] f4098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ConditionVariable f4099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u f4100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayDeque<e> f4101j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f4102k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f4103l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private h f4104m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final f<AudioSink.InitializationException> f4105n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final f<AudioSink.WriteException> f4106o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private AudioSink.a f4107p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private c f4108q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c f4109r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private AudioTrack f4110s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.google.android.exoplayer2.audio.e f4111t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    private e f4112u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private e f4113v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private h1 f4114w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private ByteBuffer f4115x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f4116y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f4117z;

    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        /* synthetic */ InvalidAudioTrackTimestampException(String str, a aVar) {
            this(str);
        }

        private InvalidAudioTrackTimestampException(String message) {
            super(message);
        }
    }

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AudioTrack f4118a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String name, final AudioTrack val$toRelease) {
            super(name);
            this.f4118a = val$toRelease;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f4118a.flush();
                this.f4118a.release();
            } finally {
                DefaultAudioSink.this.f4099h.open();
            }
        }
    }

    public interface b {
        AudioProcessor[] a();

        h1 b(h1 playbackParameters);

        long c();

        long d(long playoutDuration);

        boolean e(boolean skipSilenceEnabled);
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Format f4120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4123d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4124e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4125f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f4126g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f4127h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final AudioProcessor[] f4128i;

        public c(Format inputFormat, int inputPcmFrameSize, int outputMode, int outputPcmFrameSize, int outputSampleRate, int outputChannelConfig, int outputEncoding, int specifiedBufferSize, boolean enableAudioTrackPlaybackParams, AudioProcessor[] availableAudioProcessors) {
            this.f4120a = inputFormat;
            this.f4121b = inputPcmFrameSize;
            this.f4122c = outputMode;
            this.f4123d = outputPcmFrameSize;
            this.f4124e = outputSampleRate;
            this.f4125f = outputChannelConfig;
            this.f4126g = outputEncoding;
            this.f4128i = availableAudioProcessors;
            this.f4127h = c(specifiedBufferSize, enableAudioTrackPlaybackParams);
        }

        private int c(int specifiedBufferSize, boolean enableAudioTrackPlaybackParameters) {
            if (specifiedBufferSize != 0) {
                return specifiedBufferSize;
            }
            int i11 = this.f4122c;
            if (i11 == 0) {
                return m(enableAudioTrackPlaybackParameters ? 8.0f : 1.0f);
            }
            if (i11 == 1) {
                return l(50000000L);
            }
            if (i11 == 2) {
                return l(250000L);
            }
            throw new IllegalStateException();
        }

        private AudioTrack d(boolean tunneling, com.google.android.exoplayer2.audio.e audioAttributes, int audioSessionId) {
            int i11 = s0.f6669a;
            return i11 >= 29 ? f(tunneling, audioAttributes, audioSessionId) : i11 >= 21 ? e(tunneling, audioAttributes, audioSessionId) : g(audioAttributes, audioSessionId);
        }

        @RequiresApi(21)
        private AudioTrack e(boolean tunneling, com.google.android.exoplayer2.audio.e audioAttributes, int audioSessionId) {
            return new AudioTrack(j(audioAttributes, tunneling), DefaultAudioSink.J(this.f4124e, this.f4125f, this.f4126g), this.f4127h, 1, audioSessionId);
        }

        @RequiresApi(29)
        private AudioTrack f(boolean tunneling, com.google.android.exoplayer2.audio.e audioAttributes, int audioSessionId) {
            return new AudioTrack.Builder().setAudioAttributes(j(audioAttributes, tunneling)).setAudioFormat(DefaultAudioSink.J(this.f4124e, this.f4125f, this.f4126g)).setTransferMode(1).setBufferSizeInBytes(this.f4127h).setSessionId(audioSessionId).setOffloadedPlayback(this.f4122c == 1).build();
        }

        private AudioTrack g(com.google.android.exoplayer2.audio.e audioAttributes, int audioSessionId) {
            int iZ = s0.Z(audioAttributes.f4172c);
            return audioSessionId == 0 ? new AudioTrack(iZ, this.f4124e, this.f4125f, this.f4126g, this.f4127h, 1) : new AudioTrack(iZ, this.f4124e, this.f4125f, this.f4126g, this.f4127h, 1, audioSessionId);
        }

        @RequiresApi(21)
        private static AudioAttributes j(com.google.android.exoplayer2.audio.e audioAttributes, boolean tunneling) {
            return tunneling ? k() : audioAttributes.a();
        }

        @RequiresApi(21)
        private static AudioAttributes k() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        private int l(long bufferDurationUs) {
            int iP = DefaultAudioSink.P(this.f4126g);
            if (this.f4126g == 5) {
                iP *= 2;
            }
            return (int) ((bufferDurationUs * ((long) iP)) / 1000000);
        }

        private int m(float maxAudioTrackPlaybackSpeed) {
            int minBufferSize = AudioTrack.getMinBufferSize(this.f4124e, this.f4125f, this.f4126g);
            com.google.android.exoplayer2.util.a.g(minBufferSize != -2);
            int iQ = s0.q(minBufferSize * 4, ((int) h(250000L)) * this.f4123d, Math.max(minBufferSize, ((int) h(750000L)) * this.f4123d));
            return maxAudioTrackPlaybackSpeed != 1.0f ? Math.round(iQ * maxAudioTrackPlaybackSpeed) : iQ;
        }

        public AudioTrack a(boolean tunneling, com.google.android.exoplayer2.audio.e audioAttributes, int audioSessionId) throws AudioSink.InitializationException {
            try {
                AudioTrack audioTrackD = d(tunneling, audioAttributes, audioSessionId);
                int state = audioTrackD.getState();
                if (state == 1) {
                    return audioTrackD;
                }
                try {
                    audioTrackD.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f4124e, this.f4125f, this.f4127h, this.f4120a, o(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e11) {
                throw new AudioSink.InitializationException(0, this.f4124e, this.f4125f, this.f4127h, this.f4120a, o(), e11);
            }
        }

        public boolean b(c audioTrackConfiguration) {
            return audioTrackConfiguration.f4122c == this.f4122c && audioTrackConfiguration.f4126g == this.f4126g && audioTrackConfiguration.f4124e == this.f4124e && audioTrackConfiguration.f4125f == this.f4125f && audioTrackConfiguration.f4123d == this.f4123d;
        }

        public long h(long durationUs) {
            return (durationUs * ((long) this.f4124e)) / 1000000;
        }

        public long i(long frameCount) {
            return (frameCount * 1000000) / ((long) this.f4124e);
        }

        public long n(long frameCount) {
            return (frameCount * 1000000) / ((long) this.f4120a.P);
        }

        public boolean o() {
            return this.f4122c == 1;
        }
    }

    public static class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioProcessor[] f4129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n0 f4130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p0 f4131c;

        public d(AudioProcessor... audioProcessors) {
            this(audioProcessors, new n0(), new p0());
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.b
        public AudioProcessor[] a() {
            return this.f4129a;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.b
        public h1 b(h1 playbackParameters) {
            this.f4131c.h(playbackParameters.f4672a);
            this.f4131c.g(playbackParameters.f4673b);
            return playbackParameters;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.b
        public long c() {
            return this.f4130b.o();
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.b
        public long d(long playoutDuration) {
            return this.f4131c.f(playoutDuration);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.b
        public boolean e(boolean skipSilenceEnabled) {
            this.f4130b.u(skipSilenceEnabled);
            return skipSilenceEnabled;
        }

        public d(AudioProcessor[] audioProcessors, n0 silenceSkippingAudioProcessor, p0 sonicAudioProcessor) {
            AudioProcessor[] audioProcessorArr = new AudioProcessor[audioProcessors.length + 2];
            this.f4129a = audioProcessorArr;
            System.arraycopy(audioProcessors, 0, audioProcessorArr, 0, audioProcessors.length);
            this.f4130b = silenceSkippingAudioProcessor;
            this.f4131c = sonicAudioProcessor;
            audioProcessorArr[audioProcessors.length] = silenceSkippingAudioProcessor;
            audioProcessorArr[audioProcessors.length + 1] = sonicAudioProcessor;
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h1 f4132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f4134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f4135d;

        /* synthetic */ e(h1 h1Var, boolean z11, long j11, long j12, a aVar) {
            this(h1Var, z11, j11, j12);
        }

        private e(h1 playbackParameters, boolean skipSilence, long mediaTimeUs, long audioTrackPositionUs) {
            this.f4132a = playbackParameters;
            this.f4133b = skipSilence;
            this.f4134c = mediaTimeUs;
            this.f4135d = audioTrackPositionUs;
        }
    }

    private static final class f<T extends Exception> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f4136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private T f4137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f4138c;

        public f(long throwDelayMs) {
            this.f4136a = throwDelayMs;
        }

        public void a() {
            this.f4137b = null;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public void b(T exception) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f4137b == null) {
                this.f4137b = exception;
                this.f4138c = this.f4136a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f4138c) {
                T t11 = this.f4137b;
                if (t11 != exception) {
                    t11.addSuppressed(exception);
                }
                T t12 = this.f4137b;
                a();
                throw t12;
            }
        }
    }

    private final class g implements u.a {
        private g() {
        }

        @Override // com.google.android.exoplayer2.audio.u.a
        public void a(long audioTimestampPositionFrames, long audioTimestampSystemTimeUs, long systemTimeUs, long playbackPositionUs) {
            long jS = DefaultAudioSink.this.S();
            long jT = DefaultAudioSink.this.T();
            StringBuilder sb2 = new StringBuilder(BR.settingEnabled);
            sb2.append("Spurious audio timestamp (frame position mismatch): ");
            sb2.append(audioTimestampPositionFrames);
            sb2.append(", ");
            sb2.append(audioTimestampSystemTimeUs);
            sb2.append(", ");
            sb2.append(systemTimeUs);
            sb2.append(", ");
            sb2.append(playbackPositionUs);
            sb2.append(", ");
            sb2.append(jS);
            sb2.append(", ");
            sb2.append(jT);
            String string = sb2.toString();
            if (DefaultAudioSink.f4091a0) {
                throw new InvalidAudioTrackTimestampException(string, null);
            }
            com.google.android.exoplayer2.util.s.h("DefaultAudioSink", string);
        }

        @Override // com.google.android.exoplayer2.audio.u.a
        public void b(long playoutStartSystemTimeMs) {
            if (DefaultAudioSink.this.f4107p != null) {
                DefaultAudioSink.this.f4107p.b(playoutStartSystemTimeMs);
            }
        }

        @Override // com.google.android.exoplayer2.audio.u.a
        public void c(long audioTimestampPositionFrames, long audioTimestampSystemTimeUs, long systemTimeUs, long playbackPositionUs) {
            long jS = DefaultAudioSink.this.S();
            long jT = DefaultAudioSink.this.T();
            StringBuilder sb2 = new StringBuilder(180);
            sb2.append("Spurious audio timestamp (system clock mismatch): ");
            sb2.append(audioTimestampPositionFrames);
            sb2.append(", ");
            sb2.append(audioTimestampSystemTimeUs);
            sb2.append(", ");
            sb2.append(systemTimeUs);
            sb2.append(", ");
            sb2.append(playbackPositionUs);
            sb2.append(", ");
            sb2.append(jS);
            sb2.append(", ");
            sb2.append(jT);
            String string = sb2.toString();
            if (DefaultAudioSink.f4091a0) {
                throw new InvalidAudioTrackTimestampException(string, null);
            }
            com.google.android.exoplayer2.util.s.h("DefaultAudioSink", string);
        }

        @Override // com.google.android.exoplayer2.audio.u.a
        public void d(int bufferSize, long bufferSizeMs) {
            if (DefaultAudioSink.this.f4107p != null) {
                DefaultAudioSink.this.f4107p.c(bufferSize, bufferSizeMs, SystemClock.elapsedRealtime() - DefaultAudioSink.this.X);
            }
        }

        @Override // com.google.android.exoplayer2.audio.u.a
        public void e(long latencyUs) {
            StringBuilder sb2 = new StringBuilder(61);
            sb2.append("Ignoring impossibly large audio latency: ");
            sb2.append(latencyUs);
            com.google.android.exoplayer2.util.s.h("DefaultAudioSink", sb2.toString());
        }

        /* synthetic */ g(DefaultAudioSink defaultAudioSink, a aVar) {
            this();
        }
    }

    @RequiresApi(29)
    private final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f4140a = new Handler();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTrack.StreamEventCallback f4141b;

        class a extends AudioTrack.StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ DefaultAudioSink f4143a;

            a(final DefaultAudioSink val$this$0) {
                this.f4143a = val$this$0;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack track, int size) {
                com.google.android.exoplayer2.util.a.g(track == DefaultAudioSink.this.f4110s);
                if (DefaultAudioSink.this.f4107p == null || !DefaultAudioSink.this.S) {
                    return;
                }
                DefaultAudioSink.this.f4107p.g();
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(@NonNull AudioTrack track) {
                com.google.android.exoplayer2.util.a.g(track == DefaultAudioSink.this.f4110s);
                if (DefaultAudioSink.this.f4107p == null || !DefaultAudioSink.this.S) {
                    return;
                }
                DefaultAudioSink.this.f4107p.g();
            }
        }

        public h() {
            this.f4141b = new a(DefaultAudioSink.this);
        }

        public void a(AudioTrack audioTrack) {
            final Handler handler = this.f4140a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new Executor() { // from class: com.google.android.exoplayer2.audio.g0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handler.post(runnable);
                }
            }, this.f4141b);
        }

        public void b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f4141b);
            this.f4140a.removeCallbacksAndMessages(null);
        }
    }

    public DefaultAudioSink(@Nullable com.google.android.exoplayer2.audio.g audioCapabilities, AudioProcessor[] audioProcessors) {
        this(audioCapabilities, audioProcessors, false);
    }

    private void D(long presentationTimeUs) {
        h1 h1VarB = l0() ? this.f4093b.b(K()) : h1.f4670d;
        boolean zE = l0() ? this.f4093b.e(R()) : false;
        this.f4101j.add(new e(h1VarB, zE, Math.max(0L, presentationTimeUs), this.f4109r.i(T()), null));
        k0();
        AudioSink.a aVar = this.f4107p;
        if (aVar != null) {
            aVar.a(zE);
        }
    }

    private long E(long positionUs) {
        while (!this.f4101j.isEmpty() && positionUs >= this.f4101j.getFirst().f4135d) {
            this.f4113v = this.f4101j.remove();
        }
        e eVar = this.f4113v;
        long j11 = positionUs - eVar.f4135d;
        if (eVar.f4132a.equals(h1.f4670d)) {
            return this.f4113v.f4134c + j11;
        }
        if (this.f4101j.isEmpty()) {
            return this.f4113v.f4134c + this.f4093b.d(j11);
        }
        e first = this.f4101j.getFirst();
        return first.f4134c - s0.T(first.f4135d - positionUs, this.f4113v.f4132a.f4672a);
    }

    private long F(long positionUs) {
        return positionUs + this.f4109r.i(this.f4093b.c());
    }

    private AudioTrack G() throws AudioSink.InitializationException {
        try {
            return ((c) com.google.android.exoplayer2.util.a.e(this.f4109r)).a(this.W, this.f4111t, this.U);
        } catch (AudioSink.InitializationException e11) {
            a0();
            AudioSink.a aVar = this.f4107p;
            if (aVar != null) {
                aVar.d(e11);
            }
            throw e11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean H() throws java.lang.Exception {
        /*
            r9 = this;
            int r0 = r9.P
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.P = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.P
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.I
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.b()
        L1f:
            r9.c0(r7)
            boolean r0 = r4.c()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.P
            int r0 = r0 + r1
            r9.P = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.M
            if (r0 == 0) goto L3b
            r9.o0(r0, r7)
            java.nio.ByteBuffer r0 = r9.M
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.P = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.H():boolean");
    }

    private void I() {
        int i11 = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.I;
            if (i11 >= audioProcessorArr.length) {
                return;
            }
            AudioProcessor audioProcessor = audioProcessorArr[i11];
            audioProcessor.flush();
            this.J[i11] = audioProcessor.d();
            i11++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(21)
    public static AudioFormat J(int sampleRate, int channelConfig, int encoding) {
        return new AudioFormat.Builder().setSampleRate(sampleRate).setChannelMask(channelConfig).setEncoding(encoding).build();
    }

    private h1 K() {
        return Q().f4132a;
    }

    private static int L(int channelCount) {
        int i11 = s0.f6669a;
        if (i11 <= 28) {
            if (channelCount == 7) {
                channelCount = 8;
            } else if (channelCount == 3 || channelCount == 4 || channelCount == 5) {
                channelCount = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(s0.f6670b) && channelCount == 1) {
            channelCount = 2;
        }
        return s0.E(channelCount);
    }

    @Nullable
    private static Pair<Integer, Integer> M(Format format, @Nullable com.google.android.exoplayer2.audio.g audioCapabilities) {
        if (audioCapabilities == null) {
            return null;
        }
        int iF = com.google.android.exoplayer2.util.w.f((String) com.google.android.exoplayer2.util.a.e(format.f4038q), format.f4034k);
        int iO = 6;
        if (!(iF == 5 || iF == 6 || iF == 18 || iF == 17 || iF == 7 || iF == 8 || iF == 14)) {
            return null;
        }
        if (iF == 18 && !audioCapabilities.f(18)) {
            iF = 6;
        } else if (iF == 8 && !audioCapabilities.f(8)) {
            iF = 7;
        }
        if (!audioCapabilities.f(iF)) {
            return null;
        }
        if (iF != 18) {
            iO = format.M;
            if (iO > audioCapabilities.e()) {
                return null;
            }
        } else if (s0.f6669a >= 29 && (iO = O(18, format.P)) == 0) {
            com.google.android.exoplayer2.util.s.h("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
            return null;
        }
        int iL = L(iO);
        if (iL == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iF), Integer.valueOf(iL));
    }

    private static int N(int encoding, ByteBuffer buffer) {
        switch (encoding) {
            case 5:
            case 6:
            case 18:
                return com.google.android.exoplayer2.audio.b.d(buffer);
            case 7:
            case 8:
                return h0.e(buffer);
            case 9:
                int iM = k0.m(s0.F(buffer, buffer.position()));
                if (iM != -1) {
                    return iM;
                }
                throw new IllegalArgumentException();
            case 10:
                return 1024;
            case 11:
            case 12:
                return 2048;
            case 13:
            default:
                StringBuilder sb2 = new StringBuilder(38);
                sb2.append("Unexpected audio encoding: ");
                sb2.append(encoding);
                throw new IllegalStateException(sb2.toString());
            case 14:
                int iA = com.google.android.exoplayer2.audio.b.a(buffer);
                if (iA == -1) {
                    return 0;
                }
                return com.google.android.exoplayer2.audio.b.h(buffer, iA) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return com.google.android.exoplayer2.audio.c.c(buffer);
        }
    }

    @RequiresApi(29)
    private static int O(int encoding, int sampleRate) {
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        for (int i11 = 8; i11 > 0; i11--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(encoding).setSampleRate(sampleRate).setChannelMask(s0.E(i11)).build(), audioAttributesBuild)) {
                return i11;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int P(int encoding) {
        switch (encoding) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
        }
    }

    private e Q() {
        e eVar = this.f4112u;
        return eVar != null ? eVar : !this.f4101j.isEmpty() ? this.f4101j.getLast() : this.f4113v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long S() {
        c cVar = this.f4109r;
        return cVar.f4122c == 0 ? this.f4117z / ((long) cVar.f4121b) : this.A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long T() {
        c cVar = this.f4109r;
        return cVar.f4122c == 0 ? this.B / ((long) cVar.f4123d) : this.C;
    }

    private void U() throws AudioSink.InitializationException {
        this.f4099h.block();
        AudioTrack audioTrackG = G();
        this.f4110s = audioTrackG;
        if (Y(audioTrackG)) {
            d0(this.f4110s);
            if (this.f4103l != 3) {
                AudioTrack audioTrack = this.f4110s;
                Format format = this.f4109r.f4120a;
                audioTrack.setOffloadDelayPadding(format.W, format.X);
            }
        }
        this.U = this.f4110s.getAudioSessionId();
        u uVar = this.f4100i;
        AudioTrack audioTrack2 = this.f4110s;
        c cVar = this.f4109r;
        uVar.t(audioTrack2, cVar.f4122c == 2, cVar.f4126g, cVar.f4123d, cVar.f4127h);
        h0();
        int i11 = this.V.f4333a;
        if (i11 != 0) {
            this.f4110s.attachAuxEffect(i11);
            this.f4110s.setAuxEffectSendLevel(this.V.f4334b);
        }
        this.F = true;
    }

    private static boolean V(int status) {
        return (s0.f6669a >= 24 && status == -6) || status == -32;
    }

    private boolean W() {
        return this.f4110s != null;
    }

    private static boolean X() {
        return s0.f6669a >= 30 && s0.f6672d.startsWith("Pixel");
    }

    private static boolean Y(AudioTrack audioTrack) {
        return s0.f6669a >= 29 && audioTrack.isOffloadedPlayback();
    }

    private static boolean Z(Format format, @Nullable com.google.android.exoplayer2.audio.g audioCapabilities) {
        return M(format, audioCapabilities) != null;
    }

    private void a0() {
        if (this.f4109r.o()) {
            this.Y = true;
        }
    }

    private void b0() {
        if (this.R) {
            return;
        }
        this.R = true;
        this.f4100i.h(T());
        this.f4110s.stop();
        this.f4116y = 0;
    }

    private void c0(long avSyncPresentationTimeUs) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.I.length;
        int i11 = length;
        while (i11 >= 0) {
            if (i11 > 0) {
                byteBuffer = this.J[i11 - 1];
            } else {
                byteBuffer = this.K;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f4085a;
                }
            }
            if (i11 == length) {
                o0(byteBuffer, avSyncPresentationTimeUs);
            } else {
                AudioProcessor audioProcessor = this.I[i11];
                if (i11 > this.P) {
                    audioProcessor.a(byteBuffer);
                }
                ByteBuffer byteBufferD = audioProcessor.d();
                this.J[i11] = byteBufferD;
                if (byteBufferD.hasRemaining()) {
                    i11++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i11--;
            }
        }
    }

    @RequiresApi(29)
    private void d0(AudioTrack audioTrack) {
        if (this.f4104m == null) {
            this.f4104m = new h();
        }
        this.f4104m.a(audioTrack);
    }

    private void e0() {
        this.f4117z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.Z = false;
        this.D = 0;
        this.f4113v = new e(K(), R(), 0L, 0L, null);
        this.G = 0L;
        this.f4112u = null;
        this.f4101j.clear();
        this.K = null;
        this.L = 0;
        this.M = null;
        this.R = false;
        this.Q = false;
        this.P = -1;
        this.f4115x = null;
        this.f4116y = 0;
        this.f4096e.m();
        I();
    }

    private void f0(h1 playbackParameters, boolean skipSilence) {
        e eVarQ = Q();
        if (playbackParameters.equals(eVarQ.f4132a) && skipSilence == eVarQ.f4133b) {
            return;
        }
        e eVar = new e(playbackParameters, skipSilence, -9223372036854775807L, -9223372036854775807L, null);
        if (W()) {
            this.f4112u = eVar;
        } else {
            this.f4113v = eVar;
        }
    }

    @RequiresApi(23)
    private void g0(h1 audioTrackPlaybackParameters) {
        if (W()) {
            try {
                this.f4110s.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(audioTrackPlaybackParameters.f4672a).setPitch(audioTrackPlaybackParameters.f4673b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e11) {
                com.google.android.exoplayer2.util.s.i("DefaultAudioSink", "Failed to set playback params", e11);
            }
            audioTrackPlaybackParameters = new h1(this.f4110s.getPlaybackParams().getSpeed(), this.f4110s.getPlaybackParams().getPitch());
            this.f4100i.u(audioTrackPlaybackParameters.f4672a);
        }
        this.f4114w = audioTrackPlaybackParameters;
    }

    private void h0() {
        if (W()) {
            if (s0.f6669a >= 21) {
                i0(this.f4110s, this.H);
            } else {
                j0(this.f4110s, this.H);
            }
        }
    }

    @RequiresApi(21)
    private static void i0(AudioTrack audioTrack, float volume) {
        audioTrack.setVolume(volume);
    }

    private static void j0(AudioTrack audioTrack, float volume) {
        audioTrack.setStereoVolume(volume, volume);
    }

    private void k0() {
        AudioProcessor[] audioProcessorArr = this.f4109r.f4128i;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : audioProcessorArr) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.I = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.J = new ByteBuffer[size];
        I();
    }

    private boolean l0() {
        return (this.W || !MediaMimeType.AUDIO_RAW.equals(this.f4109r.f4120a.f4038q) || m0(this.f4109r.f4120a.Q)) ? false : true;
    }

    private boolean m0(int pcmEncoding) {
        return this.f4094c && s0.l0(pcmEncoding);
    }

    private boolean n0(Format format, com.google.android.exoplayer2.audio.e audioAttributes) {
        int iF;
        int iE;
        if (s0.f6669a < 29 || this.f4103l == 0 || (iF = com.google.android.exoplayer2.util.w.f((String) com.google.android.exoplayer2.util.a.e(format.f4038q), format.f4034k)) == 0 || (iE = s0.E(format.M)) == 0 || !AudioManager.isOffloadedPlaybackSupported(J(format.P, iE, iF), audioAttributes.a())) {
            return false;
        }
        return ((format.W != 0 || format.X != 0) && (this.f4103l == 1) && !X()) ? false : true;
    }

    private void o0(ByteBuffer buffer, long avSyncPresentationTimeUs) throws Exception {
        int iP0;
        if (buffer.hasRemaining()) {
            ByteBuffer byteBuffer = this.M;
            if (byteBuffer != null) {
                com.google.android.exoplayer2.util.a.a(byteBuffer == buffer);
            } else {
                this.M = buffer;
                if (s0.f6669a < 21) {
                    int iRemaining = buffer.remaining();
                    byte[] bArr = this.N;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.N = new byte[iRemaining];
                    }
                    int iPosition = buffer.position();
                    buffer.get(this.N, 0, iRemaining);
                    buffer.position(iPosition);
                    this.O = 0;
                }
            }
            int iRemaining2 = buffer.remaining();
            if (s0.f6669a < 21) {
                int iC = this.f4100i.c(this.B);
                if (iC > 0) {
                    iP0 = this.f4110s.write(this.N, this.O, Math.min(iRemaining2, iC));
                    if (iP0 > 0) {
                        this.O += iP0;
                        buffer.position(buffer.position() + iP0);
                    }
                } else {
                    iP0 = 0;
                }
            } else if (this.W) {
                com.google.android.exoplayer2.util.a.g(avSyncPresentationTimeUs != -9223372036854775807L);
                iP0 = q0(this.f4110s, buffer, iRemaining2, avSyncPresentationTimeUs);
            } else {
                iP0 = p0(this.f4110s, buffer, iRemaining2);
            }
            this.X = SystemClock.elapsedRealtime();
            if (iP0 < 0) {
                boolean zV = V(iP0);
                if (zV) {
                    a0();
                }
                AudioSink.WriteException writeException = new AudioSink.WriteException(iP0, this.f4109r.f4120a, zV);
                AudioSink.a aVar = this.f4107p;
                if (aVar != null) {
                    aVar.d(writeException);
                }
                if (writeException.isRecoverable) {
                    throw writeException;
                }
                this.f4106o.b(writeException);
                return;
            }
            this.f4106o.a();
            if (Y(this.f4110s)) {
                long j11 = this.C;
                if (j11 > 0) {
                    this.Z = false;
                }
                if (this.S && this.f4107p != null && iP0 < iRemaining2 && !this.Z) {
                    this.f4107p.e(this.f4100i.e(j11));
                }
            }
            int i11 = this.f4109r.f4122c;
            if (i11 == 0) {
                this.B += (long) iP0;
            }
            if (iP0 == iRemaining2) {
                if (i11 != 0) {
                    com.google.android.exoplayer2.util.a.g(buffer == this.K);
                    this.C += (long) (this.D * this.L);
                }
                this.M = null;
            }
        }
    }

    @RequiresApi(21)
    private static int p0(AudioTrack audioTrack, ByteBuffer buffer, int size) {
        return audioTrack.write(buffer, size, 1);
    }

    @RequiresApi(21)
    private int q0(AudioTrack audioTrack, ByteBuffer buffer, int size, long presentationTimeUs) {
        if (s0.f6669a >= 26) {
            return audioTrack.write(buffer, size, 1, presentationTimeUs * 1000);
        }
        if (this.f4115x == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f4115x = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f4115x.putInt(1431633921);
        }
        if (this.f4116y == 0) {
            this.f4115x.putInt(4, size);
            this.f4115x.putLong(8, presentationTimeUs * 1000);
            this.f4115x.position(0);
            this.f4116y = size;
        }
        int iRemaining = this.f4115x.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f4115x, iRemaining, 1);
            if (iWrite < 0) {
                this.f4116y = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iP0 = p0(audioTrack, buffer, size);
        if (iP0 < 0) {
            this.f4116y = 0;
            return iP0;
        }
        this.f4116y -= iP0;
        return iP0;
    }

    public boolean R() {
        return Q().f4133b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean a(Format format) {
        return m(format) != 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void b() {
        if (this.W) {
            this.W = false;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean c() {
        return !W() || (this.Q && !i());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void d(h1 playbackParameters) {
        h1 h1Var = new h1(s0.p(playbackParameters.f4672a, 0.1f, 8.0f), s0.p(playbackParameters.f4673b, 0.1f, 8.0f));
        if (!this.f4102k || s0.f6669a < 23) {
            f0(h1Var, R());
        } else {
            g0(h1Var);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public h1 e() {
        return this.f4102k ? this.f4114w : K();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void f(com.google.android.exoplayer2.audio.e audioAttributes) {
        if (this.f4111t.equals(audioAttributes)) {
            return;
        }
        this.f4111t = audioAttributes;
        if (this.W) {
            return;
        }
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() {
        if (W()) {
            e0();
            if (this.f4100i.j()) {
                this.f4110s.pause();
            }
            if (Y(this.f4110s)) {
                ((h) com.google.android.exoplayer2.util.a.e(this.f4104m)).b(this.f4110s);
            }
            AudioTrack audioTrack = this.f4110s;
            this.f4110s = null;
            if (s0.f6669a < 21 && !this.T) {
                this.U = 0;
            }
            c cVar = this.f4108q;
            if (cVar != null) {
                this.f4109r = cVar;
                this.f4108q = null;
            }
            this.f4100i.r();
            this.f4099h.close();
            new a("ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
        this.f4106o.a();
        this.f4105n.a();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void g() {
        if (s0.f6669a < 25) {
            flush();
            return;
        }
        this.f4106o.a();
        this.f4105n.a();
        if (W()) {
            e0();
            if (this.f4100i.j()) {
                this.f4110s.pause();
            }
            this.f4110s.flush();
            this.f4100i.r();
            u uVar = this.f4100i;
            AudioTrack audioTrack = this.f4110s;
            c cVar = this.f4109r;
            uVar.t(audioTrack, cVar.f4122c == 2, cVar.f4126g, cVar.f4123d, cVar.f4127h);
            this.F = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void h() {
        com.google.android.exoplayer2.util.a.g(s0.f6669a >= 21);
        com.google.android.exoplayer2.util.a.g(this.T);
        if (this.W) {
            return;
        }
        this.W = true;
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean i() {
        return W() && this.f4100i.i(T());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void j(int audioSessionId) {
        if (this.U != audioSessionId) {
            this.U = audioSessionId;
            this.T = audioSessionId != 0;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean k(ByteBuffer buffer, long presentationTimeUs, int encodedAccessUnitCount) throws Exception {
        ByteBuffer byteBuffer = this.K;
        com.google.android.exoplayer2.util.a.a(byteBuffer == null || buffer == byteBuffer);
        if (this.f4108q != null) {
            if (!H()) {
                return false;
            }
            if (this.f4108q.b(this.f4109r)) {
                this.f4109r = this.f4108q;
                this.f4108q = null;
                if (Y(this.f4110s) && this.f4103l != 3) {
                    this.f4110s.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.f4110s;
                    Format format = this.f4109r.f4120a;
                    audioTrack.setOffloadDelayPadding(format.W, format.X);
                    this.Z = true;
                }
            } else {
                b0();
                if (i()) {
                    return false;
                }
                flush();
            }
            D(presentationTimeUs);
        }
        if (!W()) {
            try {
                U();
            } catch (AudioSink.InitializationException e11) {
                if (e11.isRecoverable) {
                    throw e11;
                }
                this.f4105n.b(e11);
                return false;
            }
        }
        this.f4105n.a();
        if (this.F) {
            this.G = Math.max(0L, presentationTimeUs);
            this.E = false;
            this.F = false;
            if (this.f4102k && s0.f6669a >= 23) {
                g0(this.f4114w);
            }
            D(presentationTimeUs);
            if (this.S) {
                play();
            }
        }
        if (!this.f4100i.l(T())) {
            return false;
        }
        if (this.K == null) {
            com.google.android.exoplayer2.util.a.a(buffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!buffer.hasRemaining()) {
                return true;
            }
            c cVar = this.f4109r;
            if (cVar.f4122c != 0 && this.D == 0) {
                int iN = N(cVar.f4126g, buffer);
                this.D = iN;
                if (iN == 0) {
                    return true;
                }
            }
            if (this.f4112u != null) {
                if (!H()) {
                    return false;
                }
                D(presentationTimeUs);
                this.f4112u = null;
            }
            long jN = this.G + this.f4109r.n(S() - this.f4096e.l());
            if (!this.E && Math.abs(jN - presentationTimeUs) > 200000) {
                this.f4107p.d(new AudioSink.UnexpectedDiscontinuityException(presentationTimeUs, jN));
                this.E = true;
            }
            if (this.E) {
                if (!H()) {
                    return false;
                }
                long j11 = presentationTimeUs - jN;
                this.G += j11;
                this.E = false;
                D(presentationTimeUs);
                AudioSink.a aVar = this.f4107p;
                if (aVar != null && j11 != 0) {
                    aVar.f();
                }
            }
            if (this.f4109r.f4122c == 0) {
                this.f4117z += (long) buffer.remaining();
            } else {
                this.A += (long) (this.D * encodedAccessUnitCount);
            }
            this.K = buffer;
            this.L = encodedAccessUnitCount;
        }
        c0(presentationTimeUs);
        if (!this.K.hasRemaining()) {
            this.K = null;
            this.L = 0;
            return true;
        }
        if (!this.f4100i.k(T())) {
            return false;
        }
        com.google.android.exoplayer2.util.s.h("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void l(AudioSink.a listener) {
        this.f4107p = listener;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public int m(Format format) {
        if (!MediaMimeType.AUDIO_RAW.equals(format.f4038q)) {
            return ((this.Y || !n0(format, this.f4111t)) && !Z(format, this.f4092a)) ? 0 : 2;
        }
        if (s0.m0(format.Q)) {
            int i11 = format.Q;
            return (i11 == 2 || (this.f4094c && i11 == 4)) ? 2 : 1;
        }
        int i12 = format.Q;
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("Invalid PCM encoding: ");
        sb2.append(i12);
        com.google.android.exoplayer2.util.s.h("DefaultAudioSink", sb2.toString());
        return 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void n(v auxEffectInfo) {
        if (this.V.equals(auxEffectInfo)) {
            return;
        }
        int i11 = auxEffectInfo.f4333a;
        float f11 = auxEffectInfo.f4334b;
        AudioTrack audioTrack = this.f4110s;
        if (audioTrack != null) {
            if (this.V.f4333a != i11) {
                audioTrack.attachAuxEffect(i11);
            }
            if (i11 != 0) {
                this.f4110s.setAuxEffectSendLevel(f11);
            }
        }
        this.V = auxEffectInfo;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void o() throws AudioSink.WriteException {
        if (!this.Q && W() && H()) {
            b0();
            this.Q = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long p(boolean sourceEnded) {
        if (!W() || this.F) {
            return Long.MIN_VALUE;
        }
        return F(E(Math.min(this.f4100i.d(sourceEnded), this.f4109r.i(T()))));
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.S = false;
        if (W() && this.f4100i.q()) {
            this.f4110s.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.S = true;
        if (W()) {
            this.f4100i.v();
            this.f4110s.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void q() {
        this.E = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void r(float volume) {
        if (this.H != volume) {
            this.H = volume;
            h0();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
        flush();
        for (AudioProcessor audioProcessor : this.f4097f) {
            audioProcessor.reset();
        }
        for (AudioProcessor audioProcessor2 : this.f4098g) {
            audioProcessor2.reset();
        }
        this.S = false;
        this.Y = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void s(Format inputFormat, int specifiedBufferSize, @Nullable int[] outputChannels) throws AudioSink.ConfigurationException {
        int iX;
        AudioProcessor[] audioProcessorArr;
        int iIntValue;
        int i11;
        int i12;
        int iIntValue2;
        int i13;
        int[] iArr;
        if (MediaMimeType.AUDIO_RAW.equals(inputFormat.f4038q)) {
            com.google.android.exoplayer2.util.a.a(s0.m0(inputFormat.Q));
            int iX2 = s0.X(inputFormat.Q, inputFormat.M);
            AudioProcessor[] audioProcessorArr2 = m0(inputFormat.Q) ? this.f4098g : this.f4097f;
            this.f4096e.n(inputFormat.W, inputFormat.X);
            if (s0.f6669a < 21 && inputFormat.M == 8 && outputChannels == null) {
                iArr = new int[6];
                for (int i14 = 0; i14 < 6; i14++) {
                    iArr[i14] = i14;
                }
            } else {
                iArr = outputChannels;
            }
            this.f4095d.l(iArr);
            AudioProcessor.a aVar = new AudioProcessor.a(inputFormat.P, inputFormat.M, inputFormat.Q);
            for (AudioProcessor audioProcessor : audioProcessorArr2) {
                try {
                    AudioProcessor.a aVarE = audioProcessor.e(aVar);
                    if (audioProcessor.isActive()) {
                        aVar = aVarE;
                    }
                } catch (AudioProcessor.UnhandledAudioFormatException e11) {
                    throw new AudioSink.ConfigurationException(e11, inputFormat);
                }
            }
            int i15 = aVar.f4089c;
            i11 = aVar.f4087a;
            iIntValue2 = s0.E(aVar.f4088b);
            audioProcessorArr = audioProcessorArr2;
            iIntValue = i15;
            i12 = iX2;
            iX = s0.X(i15, aVar.f4088b);
            i13 = 0;
        } else {
            AudioProcessor[] audioProcessorArr3 = new AudioProcessor[0];
            int i16 = inputFormat.P;
            iX = -1;
            if (n0(inputFormat, this.f4111t)) {
                audioProcessorArr = audioProcessorArr3;
                iIntValue = com.google.android.exoplayer2.util.w.f((String) com.google.android.exoplayer2.util.a.e(inputFormat.f4038q), inputFormat.f4034k);
                i13 = 1;
                iIntValue2 = s0.E(inputFormat.M);
                i11 = i16;
                i12 = -1;
            } else {
                Pair<Integer, Integer> pairM = M(inputFormat, this.f4092a);
                if (pairM == null) {
                    String strValueOf = String.valueOf(inputFormat);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 37);
                    sb2.append("Unable to configure passthrough for: ");
                    sb2.append(strValueOf);
                    throw new AudioSink.ConfigurationException(sb2.toString(), inputFormat);
                }
                audioProcessorArr = audioProcessorArr3;
                iIntValue = ((Integer) pairM.first).intValue();
                i11 = i16;
                i12 = -1;
                iIntValue2 = ((Integer) pairM.second).intValue();
                i13 = 2;
            }
        }
        if (iIntValue == 0) {
            String strValueOf2 = String.valueOf(inputFormat);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 48);
            sb3.append("Invalid output encoding (mode=");
            sb3.append(i13);
            sb3.append(") for: ");
            sb3.append(strValueOf2);
            throw new AudioSink.ConfigurationException(sb3.toString(), inputFormat);
        }
        if (iIntValue2 != 0) {
            this.Y = false;
            c cVar = new c(inputFormat, i12, i13, iX, i11, iIntValue2, iIntValue, specifiedBufferSize, this.f4102k, audioProcessorArr);
            if (W()) {
                this.f4108q = cVar;
                return;
            } else {
                this.f4109r = cVar;
                return;
            }
        }
        String strValueOf3 = String.valueOf(inputFormat);
        StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 54);
        sb4.append("Invalid output channel config (mode=");
        sb4.append(i13);
        sb4.append(") for: ");
        sb4.append(strValueOf3);
        throw new AudioSink.ConfigurationException(sb4.toString(), inputFormat);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void t(boolean skipSilenceEnabled) {
        f0(K(), skipSilenceEnabled);
    }

    public DefaultAudioSink(@Nullable com.google.android.exoplayer2.audio.g audioCapabilities, AudioProcessor[] audioProcessors, boolean enableFloatOutput) {
        this(audioCapabilities, new d(audioProcessors), enableFloatOutput, false, 0);
    }

    public DefaultAudioSink(@Nullable com.google.android.exoplayer2.audio.g audioCapabilities, b audioProcessorChain, boolean enableFloatOutput, boolean enableAudioTrackPlaybackParams, int offloadMode) {
        this.f4092a = audioCapabilities;
        this.f4093b = (b) com.google.android.exoplayer2.util.a.e(audioProcessorChain);
        int i11 = s0.f6669a;
        this.f4094c = i11 >= 21 && enableFloatOutput;
        this.f4102k = i11 >= 23 && enableAudioTrackPlaybackParams;
        this.f4103l = i11 >= 29 ? offloadMode : 0;
        this.f4099h = new ConditionVariable(true);
        this.f4100i = new u(new g(this, null));
        x xVar = new x();
        this.f4095d = xVar;
        q0 q0Var = new q0();
        this.f4096e = q0Var;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new m0(), xVar, q0Var);
        Collections.addAll(arrayList, audioProcessorChain.a());
        this.f4097f = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[0]);
        this.f4098g = new AudioProcessor[]{new i0()};
        this.H = 1.0f;
        this.f4111t = com.google.android.exoplayer2.audio.e.f4168f;
        this.U = 0;
        this.V = new v(0, 0.0f);
        h1 h1Var = h1.f4670d;
        this.f4113v = new e(h1Var, false, 0L, 0L, null);
        this.f4114w = h1Var;
        this.P = -1;
        this.I = new AudioProcessor[0];
        this.J = new ByteBuffer[0];
        this.f4101j = new ArrayDeque<>();
        this.f4105n = new f<>(100L);
        this.f4106o = new f<>(100L);
    }
}
