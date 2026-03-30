package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ChannelMappingAudioProcessor.java */
/* JADX INFO: loaded from: classes.dex */
final class x extends w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private int[] f4342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private int[] f4343j;

    x() {
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer inputBuffer) {
        int[] iArr = (int[]) com.google.android.exoplayer2.util.a.e(this.f4343j);
        int iPosition = inputBuffer.position();
        int iLimit = inputBuffer.limit();
        ByteBuffer byteBufferK = k(((iLimit - iPosition) / this.f4335b.f4090d) * this.f4336c.f4090d);
        while (iPosition < iLimit) {
            for (int i11 : iArr) {
                byteBufferK.putShort(inputBuffer.getShort((i11 * 2) + iPosition));
            }
            iPosition += this.f4335b.f4090d;
        }
        inputBuffer.position(iLimit);
        byteBufferK.flip();
    }

    @Override // com.google.android.exoplayer2.audio.w
    public AudioProcessor.a g(AudioProcessor.a inputAudioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f4342i;
        if (iArr == null) {
            return AudioProcessor.a.f4086e;
        }
        if (inputAudioFormat.f4089c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(inputAudioFormat);
        }
        boolean z11 = inputAudioFormat.f4088b != iArr.length;
        int i11 = 0;
        while (i11 < iArr.length) {
            int i12 = iArr[i11];
            if (i12 >= inputAudioFormat.f4088b) {
                throw new AudioProcessor.UnhandledAudioFormatException(inputAudioFormat);
            }
            z11 |= i12 != i11;
            i11++;
        }
        return z11 ? new AudioProcessor.a(inputAudioFormat.f4087a, iArr.length, 2) : AudioProcessor.a.f4086e;
    }

    @Override // com.google.android.exoplayer2.audio.w
    protected void h() {
        this.f4343j = this.f4342i;
    }

    @Override // com.google.android.exoplayer2.audio.w
    protected void j() {
        this.f4343j = null;
        this.f4342i = null;
    }

    public void l(@Nullable int[] outputChannels) {
        this.f4342i = outputChannels;
    }
}
