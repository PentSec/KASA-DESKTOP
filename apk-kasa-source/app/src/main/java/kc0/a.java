package kc0;

import android.media.MediaFormat;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpmediakitutility.DecoderProperty;
import java.nio.ByteBuffer;
import java.util.List;
import x40.g;

/* JADX INFO: compiled from: VideoFormatConfig.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaFormat f80766a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f80768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f80769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f80770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f80771f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f80767b = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DecoderProperty f80772g = new DecoderProperty();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g f80773h = new g();

    private boolean b(List<byte[]> nalUnitList) {
        byte[] bArr = null;
        byte[] bArr2 = null;
        for (byte[] bArr3 : nalUnitList) {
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
        this.f80772g.a(bArr, aVar);
        this.f80770e = aVar.b();
        this.f80771f = aVar.a();
        this.f80769d = bArr;
        byte[] bArr4 = new byte[bArr.length + bArr2.length];
        this.f80768c = bArr4;
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        System.arraycopy(bArr2, 0, this.f80768c, bArr.length, bArr2.length);
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(MediaMimeType.VIDEO_AVC, this.f80770e, this.f80771f);
        this.f80766a = mediaFormatCreateVideoFormat;
        mediaFormatCreateVideoFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
        this.f80766a.setByteBuffer("csd-1", ByteBuffer.wrap(bArr2));
        this.f80766a.setInteger("color-format", 19);
        this.f80766a.setInteger("max-input-size", this.f80770e * this.f80771f);
        return true;
    }

    private boolean c(byte[] rawData) {
        return b(this.f80773h.b(rawData));
    }

    private boolean d(List<byte[]> nalUnitList) {
        byte[] bArr = null;
        byte[] bArr2 = null;
        byte[] bArr3 = null;
        for (byte[] bArr4 : nalUnitList) {
            byte b11 = bArr4[4];
            if (((b11 & 126) >> 1) == 32) {
                bArr = bArr4;
            } else if (((b11 & 126) >> 1) == 33) {
                bArr2 = bArr4;
            } else if (((b11 & 126) >> 1) == 34) {
                bArr3 = bArr4;
            }
        }
        if (bArr == null || bArr2 == null || bArr3 == null) {
            return false;
        }
        DecoderProperty.a aVar = new DecoderProperty.a();
        this.f80772g.b(bArr2, aVar);
        this.f80770e = aVar.b();
        this.f80771f = aVar.a();
        this.f80769d = bArr2;
        byte[] bArr5 = new byte[bArr.length + bArr2.length + bArr3.length];
        this.f80768c = bArr5;
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        System.arraycopy(bArr2, 0, this.f80768c, bArr.length, bArr2.length);
        System.arraycopy(bArr3, 0, this.f80768c, bArr.length + bArr2.length, bArr3.length);
        MediaFormat mediaFormat = new MediaFormat();
        this.f80766a = mediaFormat;
        mediaFormat.setString("mime", MediaMimeType.VIDEO_HEVC);
        this.f80766a.setInteger("width", this.f80770e);
        this.f80766a.setInteger("height", this.f80771f);
        this.f80766a.setByteBuffer("csd-0", ByteBuffer.wrap(this.f80768c));
        this.f80766a.setInteger("color-format", 19);
        this.f80766a.setInteger("max-input-size", this.f80770e * this.f80771f);
        return true;
    }

    private boolean e(byte[] rawData) {
        return d(this.f80773h.b(rawData));
    }

    public void a(String mimeType, byte[] raw) {
        if (raw == null || raw.length == 0 || this.f80767b) {
            return;
        }
        if (MediaMimeType.VIDEO_AVC.equals(mimeType)) {
            this.f80767b = c(raw);
        } else {
            this.f80767b = e(raw);
        }
    }

    public void f() {
        this.f80767b = false;
        this.f80766a = null;
    }

    public byte[] g() {
        if (this.f80767b) {
            return this.f80768c;
        }
        return null;
    }

    public int h() {
        if (this.f80767b) {
            return this.f80771f;
        }
        return -1;
    }

    public MediaFormat i() {
        if (this.f80767b) {
            return this.f80766a;
        }
        return null;
    }

    public byte[] j() {
        if (this.f80767b) {
            return this.f80769d;
        }
        return null;
    }

    public int k() {
        if (this.f80767b) {
            return this.f80770e;
        }
        return -1;
    }

    public boolean l() {
        return this.f80767b;
    }
}
