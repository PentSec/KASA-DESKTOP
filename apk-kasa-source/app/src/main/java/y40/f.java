package y40;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Pair;
import android.view.Surface;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MP3Decoder.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaCodec f93082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaCodec.BufferInfo f93083b = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f93086e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f93084c = 8192;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f93085d = 0;

    private boolean b(int sampleRate, int bitRate, int channelCount) {
        try {
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MediaMimeType.AUDIO_MPEG, sampleRate, channelCount);
            mediaFormatCreateAudioFormat.setInteger(FFmpegMediaMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, bitRate);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", this.f93084c);
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(MediaMimeType.AUDIO_MPEG);
            this.f93082a = mediaCodecCreateDecoderByType;
            mediaCodecCreateDecoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 0);
            this.f93082a.start();
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public Pair<byte[], Long> a(byte[] data, long ptsUs) {
        byte[] bArr = null;
        if (data == null) {
            return null;
        }
        long j11 = 0;
        if (this.f93085d == 0) {
            this.f93085d = ptsUs;
        }
        int iDequeueInputBuffer = this.f93082a.dequeueInputBuffer(0L);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer inputBuffer = this.f93082a.getInputBuffer(iDequeueInputBuffer);
            if (inputBuffer != null) {
                inputBuffer.clear();
                inputBuffer.put(data);
            }
            this.f93082a.queueInputBuffer(iDequeueInputBuffer, 0, data.length, ptsUs - this.f93085d, 0);
        }
        int iDequeueOutputBuffer = this.f93082a.dequeueOutputBuffer(this.f93083b, 50L);
        if (iDequeueOutputBuffer >= 0) {
            ByteBuffer outputBuffer = this.f93082a.getOutputBuffer(iDequeueOutputBuffer);
            outputBuffer.position(this.f93083b.offset);
            MediaCodec.BufferInfo bufferInfo = this.f93083b;
            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
            int i11 = this.f93083b.size;
            bArr = new byte[i11];
            outputBuffer.get(bArr, 0, i11);
            j11 = this.f93085d + this.f93083b.presentationTimeUs;
            this.f93082a.releaseOutputBuffer(iDequeueOutputBuffer, false);
        }
        return new Pair<>(bArr, Long.valueOf(j11));
    }

    public boolean c(int sampleRate, int bitRate, int channelCount) {
        boolean zB = b(sampleRate, bitRate, channelCount);
        this.f93086e = zB;
        return zB;
    }
}
