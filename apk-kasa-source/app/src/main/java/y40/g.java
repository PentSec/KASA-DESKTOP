package y40;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SyncMP3Decoder.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaCodec f93087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaCodec.BufferInfo f93088b = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f93089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f93090d;

    public g(int bufferSize) {
        this.f93089c = bufferSize;
    }

    private boolean c(int sampleRate, int bitRate, int channelCount) {
        try {
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MediaMimeType.AUDIO_MPEG, sampleRate, channelCount);
            mediaFormatCreateAudioFormat.setInteger(FFmpegMediaMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, bitRate);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", this.f93089c);
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(MediaMimeType.AUDIO_MPEG);
            this.f93087a = mediaCodecCreateDecoderByType;
            mediaCodecCreateDecoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 0);
            this.f93087a.start();
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    private void d() {
        MediaCodec mediaCodec = this.f93087a;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.f93087a.release();
                this.f93087a = null;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public byte[] a(byte[] data) {
        if (data == null) {
            return null;
        }
        int iDequeueInputBuffer = this.f93087a.dequeueInputBuffer(0L);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer inputBuffer = this.f93087a.getInputBuffer(iDequeueInputBuffer);
            if (inputBuffer != null) {
                inputBuffer.clear();
                inputBuffer.put(data);
            }
            this.f93087a.queueInputBuffer(iDequeueInputBuffer, 0, data.length, System.nanoTime(), 0);
        }
        int iDequeueOutputBuffer = this.f93087a.dequeueOutputBuffer(this.f93088b, 50L);
        if (iDequeueOutputBuffer <= 0) {
            return null;
        }
        ByteBuffer outputBuffer = this.f93087a.getOutputBuffer(iDequeueOutputBuffer);
        outputBuffer.position(this.f93088b.offset);
        MediaCodec.BufferInfo bufferInfo = this.f93088b;
        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
        int i11 = this.f93088b.size;
        byte[] bArr = new byte[i11];
        outputBuffer.get(bArr, 0, i11);
        this.f93087a.releaseOutputBuffer(iDequeueOutputBuffer, false);
        return bArr;
    }

    public boolean b() {
        return this.f93090d;
    }

    public boolean e(int sampleRate, int bitRate, int channelCount) {
        boolean zC = c(sampleRate, bitRate, channelCount);
        this.f93090d = zC;
        return zC;
    }

    public void f() {
        d();
    }
}
