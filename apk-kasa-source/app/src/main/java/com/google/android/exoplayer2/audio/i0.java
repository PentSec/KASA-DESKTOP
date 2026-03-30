package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: FloatResamplingAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
final class i0 extends w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f4190i = Float.floatToIntBits(Float.NaN);

    i0() {
    }

    private static void l(int pcm32BitInt, ByteBuffer buffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) pcm32BitInt) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f4190i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        buffer.putInt(iFloatToIntBits);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer inputBuffer) {
        ByteBuffer byteBufferK;
        int iPosition = inputBuffer.position();
        int iLimit = inputBuffer.limit();
        int i11 = iLimit - iPosition;
        int i12 = this.f4335b.f4089c;
        if (i12 == 536870912) {
            byteBufferK = k((i11 / 3) * 4);
            while (iPosition < iLimit) {
                l(((inputBuffer.get(iPosition) & 255) << 8) | ((inputBuffer.get(iPosition + 1) & 255) << 16) | ((inputBuffer.get(iPosition + 2) & 255) << 24), byteBufferK);
                iPosition += 3;
            }
        } else {
            if (i12 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferK = k(i11);
            while (iPosition < iLimit) {
                l((inputBuffer.get(iPosition) & 255) | ((inputBuffer.get(iPosition + 1) & 255) << 8) | ((inputBuffer.get(iPosition + 2) & 255) << 16) | ((inputBuffer.get(iPosition + 3) & 255) << 24), byteBufferK);
                iPosition += 4;
            }
        }
        inputBuffer.position(inputBuffer.limit());
        byteBufferK.flip();
    }

    @Override // com.google.android.exoplayer2.audio.w
    public AudioProcessor.a g(AudioProcessor.a inputAudioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int i11 = inputAudioFormat.f4089c;
        if (s0.l0(i11)) {
            return i11 != 4 ? new AudioProcessor.a(inputAudioFormat.f4087a, inputAudioFormat.f4088b, 4) : AudioProcessor.a.f4086e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(inputAudioFormat);
    }
}
