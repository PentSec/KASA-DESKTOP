package fi;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.MediaDataFormat;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MediaUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f76038a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f76039b = 0;

    public static AudioTrack a(MediaData mediaData) {
        byte[] rawData;
        if (mediaData == null || (rawData = mediaData.getRawData()) == null) {
            return null;
        }
        byte b11 = rawData[2];
        return g(((rawData[3] & 255) >>> 6) | ((b11 & 1) << 2), ((b11 & 255) >>> 2) & 15);
    }

    private static MediaFormat b(int i11, int i12, int i13) {
        byte[] bArr = {(byte) (((i11 + 1) << 3) | (i12 >>> 1)), (byte) ((i12 << 7) | (i13 << 3))};
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", MediaMimeType.AUDIO_AAC);
        mediaFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
        mediaFormat.setInteger("sample-rate", f76038a[i12]);
        mediaFormat.setInteger("channel-count", i13);
        return mediaFormat;
    }

    public static MediaFormat c(MediaData mediaData) {
        byte[] rawData;
        if (mediaData == null || (rawData = mediaData.getRawData()) == null) {
            return null;
        }
        byte b11 = rawData[2];
        return b((b11 & 255) >>> 6, ((b11 & 255) >>> 2) & 15, ((rawData[3] & 255) >>> 6) | ((b11 & 1) << 2));
    }

    public static int d() {
        if (f76039b == 0) {
            if (j7.b.b() == null) {
                return 256;
            }
            f76039b = j(((AudioManager) j7.b.b().getApplicationContext().getSystemService("audio")).getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER"));
        }
        int i11 = f76039b;
        if (i11 > 0) {
            return i11;
        }
        return 256;
    }

    private static MediaFormat e(MediaDataFormat mediaDataFormat, int i11, int i12) {
        MediaFormat mediaFormat = new MediaFormat();
        if (MediaDataFormat.AUDIO_G711A == mediaDataFormat) {
            mediaFormat.setString("mime", MediaMimeType.AUDIO_G711_ALAW);
        } else if (MediaDataFormat.AUDIO_G711U == mediaDataFormat) {
            mediaFormat.setString("mime", MediaMimeType.AUDIO_G711_MLAW);
        }
        mediaFormat.setInteger("sample-rate", f76038a[i11]);
        mediaFormat.setInteger("channel-count", i12);
        return mediaFormat;
    }

    public static MediaFormat f(MediaData mediaData) {
        if (mediaData == null) {
            return null;
        }
        return e(mediaData.getMediaDataFormat(), 11, 2);
    }

    private static AudioTrack g(int i11, int i12) {
        int i13 = (i11 != 1 && i11 == 2) ? 12 : 4;
        int[] iArr = f76038a;
        int minBufferSize = AudioTrack.getMinBufferSize(iArr[i12], i13, 2);
        int iD = d();
        return new AudioTrack(3, iArr[i12], i13, 2, (((minBufferSize / iD) / 2) + 1) * iD * 2 * 4, 1);
    }

    private static AudioTrack h(int i11, int i12, int i13) {
        int[] iArr = f76038a;
        int minBufferSize = AudioTrack.getMinBufferSize(iArr[i11], i12, i13);
        int iD = d();
        return new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(i13).setSampleRate(iArr[i11]).setChannelMask(i12).build()).setTransferMode(1).setBufferSizeInBytes((((minBufferSize / iD) / 2) + 1) * iD * 2 * 4).build();
    }

    public static AudioTrack i(MediaData mediaData) {
        return h(11, 4, 2);
    }

    private static int j(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    private static MediaFormat k(TPStreamingContext tPStreamingContext) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", MediaMimeType.VIDEO_AVC);
        VideoResolution resolution = tPStreamingContext.getResolution();
        if (resolution == null) {
            resolution = VideoResolution.RESOLUTION_720P;
        }
        mediaFormat.setInteger("width", resolution.getWidth());
        mediaFormat.setInteger("height", resolution.getHeight());
        return mediaFormat;
    }

    public static MediaFormat l(TPStreamingContext tPStreamingContext, MediaData mediaData) {
        byte[] rawData;
        int i11;
        if (mediaData == null || (rawData = mediaData.getRawData()) == null || !n(rawData)) {
            return null;
        }
        int i12 = 5;
        while (true) {
            if (i12 >= rawData.length - 4) {
                i11 = -1;
                i12 = 0;
                break;
            }
            if (m(rawData, i12)) {
                i11 = i12;
                break;
            }
            i12++;
        }
        byte[] bArr = new byte[i12];
        System.arraycopy(rawData, 0, bArr, 0, i12);
        byte[] bArr2 = new byte[8];
        System.arraycopy(rawData, i11, bArr2, 0, 8);
        MediaFormat mediaFormatK = k(tPStreamingContext);
        mediaFormatK.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
        mediaFormatK.setByteBuffer("csd-1", ByteBuffer.wrap(bArr2));
        return mediaFormatK;
    }

    private static boolean m(byte[] bArr, int i11) {
        return bArr[i11] == 0 && bArr[i11 + 1] == 0 && bArr[i11 + 2] == 0 && bArr[i11 + 3] == 1 && (bArr[i11 + 4] & 31) == 8;
    }

    private static boolean n(byte[] bArr) {
        return bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 1 && (bArr[4] & 31) == 7;
    }
}
