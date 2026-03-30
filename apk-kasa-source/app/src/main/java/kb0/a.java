package kb0;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* JADX INFO: compiled from: AudioTrackG711Impl.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AudioTrack f80727a;

    public a(int sampleRate, int encodingBit) {
        this.f80727a = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(encodingBit).setSampleRate(sampleRate).setChannelMask(4).build()).setTransferMode(1).setBufferSizeInBytes(AudioTrack.getMinBufferSize(sampleRate, 4, encodingBit) * 10).build();
    }

    public void a() {
        AudioTrack audioTrack = this.f80727a;
        if (audioTrack != null) {
            try {
                audioTrack.pause();
                this.f80727a.flush();
                this.f80727a.release();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f80727a = null;
        }
    }

    public void b() {
        AudioTrack audioTrack = this.f80727a;
        if (audioTrack != null) {
            audioTrack.setVolume(0.0f);
        }
    }

    public void c(byte[] g711) {
        if (g711 == null || g711.length == 0 || this.f80727a == null) {
            return;
        }
        byte[] bArrA = y40.e.a(g711, g711.length);
        this.f80727a.write(bArrA, 0, bArrA.length);
    }

    public void d() {
        AudioTrack audioTrack = this.f80727a;
        if (audioTrack != null) {
            audioTrack.play();
        }
    }
}
