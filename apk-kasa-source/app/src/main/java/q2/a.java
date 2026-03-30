package q2;

import com.google.android.exoplayer2.audio.k0;

/* JADX INFO: compiled from: ConstantBitrateSeeker.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends k2.d implements g {
    public a(long inputLength, long firstFramePosition, k0.a mpegAudioHeader) {
        super(inputLength, firstFramePosition, mpegAudioHeader.f4218f, mpegAudioHeader.f4215c);
    }

    @Override // q2.g
    public long g() {
        return -1L;
    }

    @Override // q2.g
    public long h(long position) {
        return b(position);
    }
}
