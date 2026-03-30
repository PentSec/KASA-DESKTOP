package y40;

import android.media.MediaCodec;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;

/* JADX INFO: compiled from: G711Decoder.java */
/* JADX INFO: loaded from: classes6.dex */
public class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f93078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaCodec.BufferInfo f93079b;

    public d() {
        this(MediaMimeType.AUDIO_G711_ALAW);
    }

    @Override // y40.b
    public byte[] a(byte[] data, long pts) {
        return MediaMimeType.AUDIO_G711_ALAW.equalsIgnoreCase(this.f93078a) ? e.a(data, data.length) : e.b(data, data.length);
    }

    public d(String mimeType) {
        this.f93079b = new MediaCodec.BufferInfo();
        this.f93078a = mimeType;
    }

    @Override // y40.b
    public void destroy() {
    }
}
