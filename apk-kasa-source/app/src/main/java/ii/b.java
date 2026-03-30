package ii;

import android.media.MediaFormat;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpmediakitutility.DecoderProperty;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.MediaDataFormat;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: FormatConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaFormat f78306a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f78308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f78309d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f78307b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DecoderProperty f78310e = new DecoderProperty();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i f78311f = new i();

    private boolean b(List<byte[]> list) {
        byte[] bArr = null;
        byte[] bArr2 = null;
        for (byte[] bArr3 : list) {
            byte b11 = bArr3[4];
            if ((b11 & 31) == 7) {
                bArr = bArr3;
            } else if ((b11 & 31) == 8) {
                bArr2 = bArr3;
            }
        }
        if (bArr == null || bArr2 == null) {
            return false;
        }
        DecoderProperty.a aVar = new DecoderProperty.a();
        this.f78310e.a(bArr, aVar);
        int iB = aVar.b();
        int iA = aVar.a();
        this.f78309d = bArr;
        byte[] bArr4 = new byte[bArr.length + bArr2.length];
        this.f78308c = bArr4;
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        System.arraycopy(bArr2, 0, this.f78308c, bArr.length, bArr2.length);
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(MediaMimeType.VIDEO_AVC, iB, iA);
        this.f78306a = mediaFormatCreateVideoFormat;
        mediaFormatCreateVideoFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
        this.f78306a.setByteBuffer("csd-1", ByteBuffer.wrap(bArr2));
        this.f78306a.setInteger("color-format", 19);
        this.f78306a.setInteger("max-input-size", iB * iA);
        return true;
    }

    private boolean c(byte[] bArr) {
        return b(this.f78311f.b(bArr));
    }

    public static boolean g(MediaData mediaData) {
        if (mediaData != null && mediaData.getRawData() != null && mediaData.getRawData().length != 0 && mediaData.getRawData().length >= 5) {
            for (int i11 = 0; i11 < mediaData.getRawData().length - 4; i11++) {
                if (mediaData.getRawData()[i11] == 0 && mediaData.getRawData()[i11 + 1] == 0 && mediaData.getRawData()[i11 + 2] == 1 && (mediaData.getRawData()[i11 + 3] & 31) == 7) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h(MediaData mediaData) {
        return mediaData != null && MediaDataFormat.AUDIO_AAC == mediaData.getMediaDataFormat();
    }

    public static boolean j(MediaData mediaData) {
        return mediaData != null && MediaDataFormat.VIDEO_H264 == mediaData.getMediaDataFormat();
    }

    public void a(MediaData mediaData) {
        if (mediaData == null || mediaData.getRawData() == null || mediaData.getRawData().length == 0 || this.f78307b) {
            return;
        }
        this.f78307b = c(mediaData.getRawData());
    }

    public void d() {
        this.f78307b = false;
        this.f78306a = null;
    }

    public MediaFormat e() {
        if (this.f78307b) {
            return this.f78306a;
        }
        return null;
    }

    public byte[] f() {
        if (this.f78307b) {
            return this.f78309d;
        }
        return null;
    }

    public boolean i() {
        return this.f78307b;
    }
}
