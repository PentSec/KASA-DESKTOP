package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SilenceSkippingAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f4226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f4227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final short f4228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4229l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f4230m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f4231n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f4232o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4233p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f4234q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4235r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f4236s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f4237t;

    public n0() {
        this(150000L, 20000L, (short) 1024);
    }

    private int l(long durationUs) {
        return (int) ((durationUs * ((long) this.f4335b.f4087a)) / 1000000);
    }

    private int m(ByteBuffer buffer) {
        int iLimit = buffer.limit();
        do {
            iLimit -= 2;
            if (iLimit < buffer.position()) {
                return buffer.position();
            }
        } while (Math.abs((int) buffer.getShort(iLimit)) <= this.f4228k);
        int i11 = this.f4229l;
        return ((iLimit / i11) * i11) + i11;
    }

    private int n(ByteBuffer buffer) {
        for (int iPosition = buffer.position(); iPosition < buffer.limit(); iPosition += 2) {
            if (Math.abs((int) buffer.getShort(iPosition)) > this.f4228k) {
                int i11 = this.f4229l;
                return i11 * (iPosition / i11);
            }
        }
        return buffer.limit();
    }

    private void p(ByteBuffer data) {
        int iRemaining = data.remaining();
        k(iRemaining).put(data).flip();
        if (iRemaining > 0) {
            this.f4236s = true;
        }
    }

    private void q(byte[] data, int length) {
        k(length).put(data, 0, length).flip();
        if (length > 0) {
            this.f4236s = true;
        }
    }

    private void r(ByteBuffer inputBuffer) {
        int iLimit = inputBuffer.limit();
        int iN = n(inputBuffer);
        int iPosition = iN - inputBuffer.position();
        byte[] bArr = this.f4231n;
        int length = bArr.length;
        int i11 = this.f4234q;
        int i12 = length - i11;
        if (iN < iLimit && iPosition < i12) {
            q(bArr, i11);
            this.f4234q = 0;
            this.f4233p = 0;
            return;
        }
        int iMin = Math.min(iPosition, i12);
        inputBuffer.limit(inputBuffer.position() + iMin);
        inputBuffer.get(this.f4231n, this.f4234q, iMin);
        int i13 = this.f4234q + iMin;
        this.f4234q = i13;
        byte[] bArr2 = this.f4231n;
        if (i13 == bArr2.length) {
            if (this.f4236s) {
                q(bArr2, this.f4235r);
                this.f4237t += (long) ((this.f4234q - (this.f4235r * 2)) / this.f4229l);
            } else {
                this.f4237t += (long) ((i13 - this.f4235r) / this.f4229l);
            }
            v(inputBuffer, this.f4231n, this.f4234q);
            this.f4234q = 0;
            this.f4233p = 2;
        }
        inputBuffer.limit(iLimit);
    }

    private void s(ByteBuffer inputBuffer) {
        int iLimit = inputBuffer.limit();
        inputBuffer.limit(Math.min(iLimit, inputBuffer.position() + this.f4231n.length));
        int iM = m(inputBuffer);
        if (iM == inputBuffer.position()) {
            this.f4233p = 1;
        } else {
            inputBuffer.limit(iM);
            p(inputBuffer);
        }
        inputBuffer.limit(iLimit);
    }

    private void t(ByteBuffer inputBuffer) {
        int iLimit = inputBuffer.limit();
        int iN = n(inputBuffer);
        inputBuffer.limit(iN);
        this.f4237t += (long) (inputBuffer.remaining() / this.f4229l);
        v(inputBuffer, this.f4232o, this.f4235r);
        if (iN < iLimit) {
            q(this.f4232o, this.f4235r);
            this.f4233p = 0;
            inputBuffer.limit(iLimit);
        }
    }

    private void v(ByteBuffer input, byte[] buffer, int size) {
        int iMin = Math.min(input.remaining(), this.f4235r);
        int i11 = this.f4235r - iMin;
        System.arraycopy(buffer, size - i11, this.f4232o, 0, i11);
        input.position(input.limit() - iMin);
        input.get(this.f4232o, i11, iMin);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer inputBuffer) {
        while (inputBuffer.hasRemaining() && !f()) {
            int i11 = this.f4233p;
            if (i11 == 0) {
                s(inputBuffer);
            } else if (i11 == 1) {
                r(inputBuffer);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException();
                }
                t(inputBuffer);
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.w
    public AudioProcessor.a g(AudioProcessor.a inputAudioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (inputAudioFormat.f4089c == 2) {
            return this.f4230m ? inputAudioFormat : AudioProcessor.a.f4086e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(inputAudioFormat);
    }

    @Override // com.google.android.exoplayer2.audio.w
    protected void h() {
        if (this.f4230m) {
            this.f4229l = this.f4335b.f4090d;
            int iL = l(this.f4226i) * this.f4229l;
            if (this.f4231n.length != iL) {
                this.f4231n = new byte[iL];
            }
            int iL2 = l(this.f4227j) * this.f4229l;
            this.f4235r = iL2;
            if (this.f4232o.length != iL2) {
                this.f4232o = new byte[iL2];
            }
        }
        this.f4233p = 0;
        this.f4237t = 0L;
        this.f4234q = 0;
        this.f4236s = false;
    }

    @Override // com.google.android.exoplayer2.audio.w
    protected void i() {
        int i11 = this.f4234q;
        if (i11 > 0) {
            q(this.f4231n, i11);
        }
        if (this.f4236s) {
            return;
        }
        this.f4237t += (long) (this.f4235r / this.f4229l);
    }

    @Override // com.google.android.exoplayer2.audio.w, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f4230m;
    }

    @Override // com.google.android.exoplayer2.audio.w
    protected void j() {
        this.f4230m = false;
        this.f4235r = 0;
        byte[] bArr = s0.f6674f;
        this.f4231n = bArr;
        this.f4232o = bArr;
    }

    public long o() {
        return this.f4237t;
    }

    public void u(boolean enabled) {
        this.f4230m = enabled;
    }

    public n0(long minimumSilenceDurationUs, long paddingSilenceUs, short silenceThresholdLevel) {
        com.google.android.exoplayer2.util.a.a(paddingSilenceUs <= minimumSilenceDurationUs);
        this.f4226i = minimumSilenceDurationUs;
        this.f4227j = paddingSilenceUs;
        this.f4228k = silenceThresholdLevel;
        byte[] bArr = s0.f6674f;
        this.f4231n = bArr;
        this.f4232o = bArr;
    }
}
