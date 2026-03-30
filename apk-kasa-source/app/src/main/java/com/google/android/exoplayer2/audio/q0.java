package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: TrimmingAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
final class q0 extends w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f4283i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4284j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4285k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4286l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f4287m = s0.f6674f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f4288n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f4289o;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer inputBuffer) {
        int iPosition = inputBuffer.position();
        int iLimit = inputBuffer.limit();
        int i11 = iLimit - iPosition;
        if (i11 == 0) {
            return;
        }
        int iMin = Math.min(i11, this.f4286l);
        this.f4289o += (long) (iMin / this.f4335b.f4090d);
        this.f4286l -= iMin;
        inputBuffer.position(iPosition + iMin);
        if (this.f4286l > 0) {
            return;
        }
        int i12 = i11 - iMin;
        int length = (this.f4288n + i12) - this.f4287m.length;
        ByteBuffer byteBufferK = k(length);
        int iQ = s0.q(length, 0, this.f4288n);
        byteBufferK.put(this.f4287m, 0, iQ);
        int iQ2 = s0.q(length - iQ, 0, i12);
        inputBuffer.limit(inputBuffer.position() + iQ2);
        byteBufferK.put(inputBuffer);
        inputBuffer.limit(iLimit);
        int i13 = i12 - iQ2;
        int i14 = this.f4288n - iQ;
        this.f4288n = i14;
        byte[] bArr = this.f4287m;
        System.arraycopy(bArr, iQ, bArr, 0, i14);
        inputBuffer.get(this.f4287m, this.f4288n, i13);
        this.f4288n += i13;
        byteBufferK.flip();
    }

    @Override // com.google.android.exoplayer2.audio.w, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean c() {
        return super.c() && this.f4288n == 0;
    }

    @Override // com.google.android.exoplayer2.audio.w, com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer d() {
        int i11;
        if (super.c() && (i11 = this.f4288n) > 0) {
            k(i11).put(this.f4287m, 0, this.f4288n).flip();
            this.f4288n = 0;
        }
        return super.d();
    }

    @Override // com.google.android.exoplayer2.audio.w
    public AudioProcessor.a g(AudioProcessor.a inputAudioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (inputAudioFormat.f4089c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(inputAudioFormat);
        }
        this.f4285k = true;
        return (this.f4283i == 0 && this.f4284j == 0) ? AudioProcessor.a.f4086e : inputAudioFormat;
    }

    @Override // com.google.android.exoplayer2.audio.w
    protected void h() {
        if (this.f4285k) {
            this.f4285k = false;
            int i11 = this.f4284j;
            int i12 = this.f4335b.f4090d;
            this.f4287m = new byte[i11 * i12];
            this.f4286l = this.f4283i * i12;
        }
        this.f4288n = 0;
    }

    @Override // com.google.android.exoplayer2.audio.w
    protected void i() {
        if (this.f4285k) {
            int i11 = this.f4288n;
            if (i11 > 0) {
                this.f4289o += (long) (i11 / this.f4335b.f4090d);
            }
            this.f4288n = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.w
    protected void j() {
        this.f4287m = s0.f6674f;
    }

    public long l() {
        return this.f4289o;
    }

    public void m() {
        this.f4289o = 0L;
    }

    public void n(int trimStartFrames, int trimEndFrames) {
        this.f4283i = trimStartFrames;
        this.f4284j = trimEndFrames;
    }
}
