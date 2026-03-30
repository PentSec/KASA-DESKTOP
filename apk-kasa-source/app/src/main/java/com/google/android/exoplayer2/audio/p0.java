package com.google.android.exoplayer2.audio;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: compiled from: SonicAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f4267c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f4268d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f4269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AudioProcessor.a f4270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AudioProcessor.a f4271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioProcessor.a f4272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private o0 f4274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ByteBuffer f4275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ShortBuffer f4276l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f4277m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f4278n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f4279o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f4280p;

    public p0() {
        AudioProcessor.a aVar = AudioProcessor.a.f4086e;
        this.f4269e = aVar;
        this.f4270f = aVar;
        this.f4271g = aVar;
        this.f4272h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f4085a;
        this.f4275k = byteBuffer;
        this.f4276l = byteBuffer.asShortBuffer();
        this.f4277m = byteBuffer;
        this.f4266b = -1;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer inputBuffer) {
        if (inputBuffer.hasRemaining()) {
            o0 o0Var = (o0) com.google.android.exoplayer2.util.a.e(this.f4274j);
            ShortBuffer shortBufferAsShortBuffer = inputBuffer.asShortBuffer();
            int iRemaining = inputBuffer.remaining();
            this.f4278n += (long) iRemaining;
            o0Var.t(shortBufferAsShortBuffer);
            inputBuffer.position(inputBuffer.position() + iRemaining);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void b() {
        o0 o0Var = this.f4274j;
        if (o0Var != null) {
            o0Var.s();
        }
        this.f4280p = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean c() {
        o0 o0Var;
        return this.f4280p && ((o0Var = this.f4274j) == null || o0Var.k() == 0);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer d() {
        int iK;
        o0 o0Var = this.f4274j;
        if (o0Var != null && (iK = o0Var.k()) > 0) {
            if (this.f4275k.capacity() < iK) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iK).order(ByteOrder.nativeOrder());
                this.f4275k = byteBufferOrder;
                this.f4276l = byteBufferOrder.asShortBuffer();
            } else {
                this.f4275k.clear();
                this.f4276l.clear();
            }
            o0Var.j(this.f4276l);
            this.f4279o += (long) iK;
            this.f4275k.limit(iK);
            this.f4277m = this.f4275k;
        }
        ByteBuffer byteBuffer = this.f4277m;
        this.f4277m = AudioProcessor.f4085a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public AudioProcessor.a e(AudioProcessor.a inputAudioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (inputAudioFormat.f4089c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(inputAudioFormat);
        }
        int i11 = this.f4266b;
        if (i11 == -1) {
            i11 = inputAudioFormat.f4087a;
        }
        this.f4269e = inputAudioFormat;
        AudioProcessor.a aVar = new AudioProcessor.a(i11, inputAudioFormat.f4088b, 2);
        this.f4270f = aVar;
        this.f4273i = true;
        return aVar;
    }

    public long f(long playoutDuration) {
        if (this.f4279o < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            return (long) (((double) this.f4267c) * playoutDuration);
        }
        long jL = this.f4278n - ((long) ((o0) com.google.android.exoplayer2.util.a.e(this.f4274j)).l());
        int i11 = this.f4272h.f4087a;
        int i12 = this.f4271g.f4087a;
        return i11 == i12 ? s0.E0(playoutDuration, jL, this.f4279o) : s0.E0(playoutDuration, jL * ((long) i11), this.f4279o * ((long) i12));
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        if (isActive()) {
            AudioProcessor.a aVar = this.f4269e;
            this.f4271g = aVar;
            AudioProcessor.a aVar2 = this.f4270f;
            this.f4272h = aVar2;
            if (this.f4273i) {
                this.f4274j = new o0(aVar.f4087a, aVar.f4088b, this.f4267c, this.f4268d, aVar2.f4087a);
            } else {
                o0 o0Var = this.f4274j;
                if (o0Var != null) {
                    o0Var.i();
                }
            }
        }
        this.f4277m = AudioProcessor.f4085a;
        this.f4278n = 0L;
        this.f4279o = 0L;
        this.f4280p = false;
    }

    public void g(float pitch) {
        if (this.f4268d != pitch) {
            this.f4268d = pitch;
            this.f4273i = true;
        }
    }

    public void h(float speed) {
        if (this.f4267c != speed) {
            this.f4267c = speed;
            this.f4273i = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f4270f.f4087a != -1 && (Math.abs(this.f4267c - 1.0f) >= 1.0E-4f || Math.abs(this.f4268d - 1.0f) >= 1.0E-4f || this.f4270f.f4087a != this.f4269e.f4087a);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        this.f4267c = 1.0f;
        this.f4268d = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.f4086e;
        this.f4269e = aVar;
        this.f4270f = aVar;
        this.f4271g = aVar;
        this.f4272h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f4085a;
        this.f4275k = byteBuffer;
        this.f4276l = byteBuffer.asShortBuffer();
        this.f4277m = byteBuffer;
        this.f4266b = -1;
        this.f4273i = false;
        this.f4274j = null;
        this.f4278n = 0L;
        this.f4279o = 0L;
        this.f4280p = false;
    }
}
