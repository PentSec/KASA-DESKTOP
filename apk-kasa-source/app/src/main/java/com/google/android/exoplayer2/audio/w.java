package com.google.android.exoplayer2.audio;

import androidx.annotation.CallSuper;
import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: BaseAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class w implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected AudioProcessor.a f4335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AudioProcessor.a f4336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f4337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f4338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f4339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f4340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4341h;

    public w() {
        ByteBuffer byteBuffer = AudioProcessor.f4085a;
        this.f4339f = byteBuffer;
        this.f4340g = byteBuffer;
        AudioProcessor.a aVar = AudioProcessor.a.f4086e;
        this.f4337d = aVar;
        this.f4338e = aVar;
        this.f4335b = aVar;
        this.f4336c = aVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void b() {
        this.f4341h = true;
        i();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    @CallSuper
    public boolean c() {
        return this.f4341h && this.f4340g == AudioProcessor.f4085a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    @CallSuper
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.f4340g;
        this.f4340g = AudioProcessor.f4085a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final AudioProcessor.a e(AudioProcessor.a inputAudioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        this.f4337d = inputAudioFormat;
        this.f4338e = g(inputAudioFormat);
        return isActive() ? this.f4338e : AudioProcessor.a.f4086e;
    }

    protected final boolean f() {
        return this.f4340g.hasRemaining();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void flush() {
        this.f4340g = AudioProcessor.f4085a;
        this.f4341h = false;
        this.f4335b = this.f4337d;
        this.f4336c = this.f4338e;
        h();
    }

    protected abstract AudioProcessor.a g(AudioProcessor.a inputAudioFormat) throws AudioProcessor.UnhandledAudioFormatException;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f4338e != AudioProcessor.a.f4086e;
    }

    protected final ByteBuffer k(int count) {
        if (this.f4339f.capacity() < count) {
            this.f4339f = ByteBuffer.allocateDirect(count).order(ByteOrder.nativeOrder());
        } else {
            this.f4339f.clear();
        }
        ByteBuffer byteBuffer = this.f4339f;
        this.f4340g = byteBuffer;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f4339f = AudioProcessor.f4085a;
        AudioProcessor.a aVar = AudioProcessor.a.f4086e;
        this.f4337d = aVar;
        this.f4338e = aVar;
        this.f4335b = aVar;
        this.f4336c = aVar;
        j();
    }

    protected void h() {
    }

    protected void i() {
    }

    protected void j() {
    }
}
