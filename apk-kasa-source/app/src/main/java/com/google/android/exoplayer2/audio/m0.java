package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ResamplingAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
final class m0 extends w {
    m0() {
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer inputBuffer) {
        int iPosition = inputBuffer.position();
        int iLimit = inputBuffer.limit();
        int i11 = iLimit - iPosition;
        int i12 = this.f4335b.f4089c;
        if (i12 == 3) {
            i11 *= 2;
        } else if (i12 == 4) {
            i11 /= 2;
        } else if (i12 != 268435456) {
            if (i12 != 536870912) {
                if (i12 != 805306368) {
                    throw new IllegalStateException();
                }
                i11 /= 2;
            } else {
                i11 /= 3;
                i11 *= 2;
            }
        }
        ByteBuffer byteBufferK = k(i11);
        int i13 = this.f4335b.f4089c;
        if (i13 == 3) {
            while (iPosition < iLimit) {
                byteBufferK.put((byte) 0);
                byteBufferK.put((byte) ((inputBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i13 == 4) {
            while (iPosition < iLimit) {
                short sP = (short) (s0.p(inputBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferK.put((byte) (sP & 255));
                byteBufferK.put((byte) ((sP >> 8) & 255));
                iPosition += 4;
            }
        } else if (i13 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferK.put(inputBuffer.get(iPosition + 1));
                byteBufferK.put(inputBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i13 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferK.put(inputBuffer.get(iPosition + 1));
                byteBufferK.put(inputBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else {
            if (i13 != 805306368) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferK.put(inputBuffer.get(iPosition + 2));
                byteBufferK.put(inputBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        }
        inputBuffer.position(inputBuffer.limit());
        byteBufferK.flip();
    }

    @Override // com.google.android.exoplayer2.audio.w
    public AudioProcessor.a g(AudioProcessor.a inputAudioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int i11 = inputAudioFormat.f4089c;
        if (i11 == 3 || i11 == 2 || i11 == 268435456 || i11 == 536870912 || i11 == 805306368 || i11 == 4) {
            return i11 != 2 ? new AudioProcessor.a(inputAudioFormat.f4087a, inputAudioFormat.f4088b, 2) : AudioProcessor.a.f4086e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(inputAudioFormat);
    }
}
