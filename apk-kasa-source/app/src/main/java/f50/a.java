package f50;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import java.util.Arrays;
import v70.d;

/* JADX INFO: compiled from: AudioPlayer.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f75675g = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350, 0, 0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected AudioTrack f75676a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected byte[] f75678c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f75681f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f75677b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f75679d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected float f75680e = AudioTrack.getMaxVolume();

    public a(int frequencyIndex, int channelModel, int encodingBit) {
        int[] iArr = f75675g;
        int i11 = iArr[frequencyIndex];
        this.f75681f = i11;
        int minBufferSize = AudioTrack.getMinBufferSize(i11, channelModel, encodingBit);
        int iC = c();
        int i12 = (((minBufferSize / iC) / 2) + 1) * iC * 2;
        d.c("AudioTrack", "buffSize : " + i12 + " ,framesPerBurst:" + iC);
        this.f75676a = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(encodingBit).setSampleRate(iArr[frequencyIndex]).setChannelMask(channelModel).build()).setTransferMode(1).setBufferSizeInBytes(i12 * 5).build();
        g(this.f75680e);
    }

    public static int b(int sampleFrequency) {
        for (int length = f75675g.length - 1; length >= 0; length--) {
            if (f75675g[length] == sampleFrequency) {
                return length;
            }
        }
        return -1;
    }

    public static int c() {
        return o40.a.j();
    }

    private void g(float volume) {
        try {
            AudioTrack audioTrack = this.f75676a;
            if (audioTrack != null) {
                audioTrack.setVolume(volume * this.f75679d);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void a() {
        AudioTrack audioTrack = this.f75676a;
        if (audioTrack != null) {
            try {
                audioTrack.pause();
                this.f75676a.flush();
                this.f75676a.release();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f75676a = null;
        }
    }

    public float d() {
        return this.f75680e;
    }

    public void e(AudioFrame audioFrame) {
        if (!this.f75677b) {
            if (this.f75676a != null) {
                byte[] raw = audioFrame.getRaw();
                this.f75676a.write(raw, 0, raw.length);
                return;
            }
            return;
        }
        byte[] raw2 = audioFrame.getRaw();
        byte[] bArr = this.f75678c;
        if (bArr == null || bArr.length < raw2.length) {
            this.f75678c = new byte[raw2.length];
            Arrays.fill(raw2, (byte) 0);
        }
        AudioTrack audioTrack = this.f75676a;
        if (audioTrack != null) {
            audioTrack.write(this.f75678c, 0, raw2.length);
        }
    }

    public void f(boolean mute) {
        this.f75677b = mute;
    }

    public void h() {
        this.f75676a.play();
    }

    public void i(float volume) {
        this.f75680e = volume;
        g(volume);
    }
}
