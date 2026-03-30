package y40;

import android.media.MediaFormat;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AACDecoder.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f93068j = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350, 0, 0, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f93069e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f93070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f93071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f93072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f93073i;

    public a(int bufferSize) {
        this.f93073i = bufferSize;
    }

    private boolean g(byte[] rawData) {
        try {
            byte b11 = rawData[2];
            int i11 = ((b11 & 255) >>> 2) & 15;
            int i12 = ((rawData[3] & 255) >>> 6) | ((b11 & 1) << 2);
            this.f93070f = ByteBuffer.wrap(new byte[]{(byte) (((((b11 & 255) >>> 6) + 1) << 3) | (i11 >>> 1)), (byte) ((i11 << 7) | (i12 << 3))});
            this.f93071g = f93068j[i11];
            this.f93072h = i12;
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f93070f = null;
            this.f93071g = -1;
            this.f93072h = 0;
            return false;
        }
    }

    @Override // y40.c, y40.b
    public byte[] a(byte[] data, long pts) {
        if (!this.f93069e.get()) {
            this.f93069e.set(g(data));
            e();
        }
        if (!this.f93069e.get()) {
            return null;
        }
        if (data == null || data.length < 2 || data[0] != -1 || data[1] != -15) {
            return super.a(data, pts);
        }
        int length = data.length - 7;
        byte[] bArr = new byte[length];
        System.arraycopy(data, 7, bArr, 0, length);
        return super.a(bArr, pts);
    }

    @Override // y40.c
    protected MediaFormat b() {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", MediaMimeType.AUDIO_AAC);
        mediaFormat.setByteBuffer("csd-0", this.f93070f);
        mediaFormat.setInteger("sample-rate", this.f93071g);
        mediaFormat.setInteger("channel-count", this.f93072h);
        mediaFormat.setInteger("max-input-size", this.f93073i);
        return mediaFormat;
    }

    @Override // y40.c, y40.b
    public void destroy() {
        super.destroy();
        this.f93069e.set(false);
    }

    @Override // y40.c
    public boolean e() {
        if (this.f93069e.get()) {
            return super.e();
        }
        return true;
    }
}
