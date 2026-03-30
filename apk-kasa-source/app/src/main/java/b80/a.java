package b80;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MP4Muxer.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaMuxer f1086b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1085a = getClass().getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1087c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1088d = -1;

    public a(String outPath) {
        try {
            this.f1086b = new MediaMuxer(outPath, 0);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    private void f(ByteBuffer outputBuffer, MediaCodec.BufferInfo bufferInfo, int track) {
        if ((bufferInfo.flags & 2) != 0) {
            bufferInfo.size = 0;
            return;
        }
        if (bufferInfo.size != 0) {
            outputBuffer.position(bufferInfo.offset);
            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
            this.f1086b.writeSampleData(track, outputBuffer, bufferInfo);
            Log.d(this.f1085a, String.format("send [%d] [" + bufferInfo.size + "] with timestamp:[%d] to muxer", Integer.valueOf(track), Long.valueOf(bufferInfo.presentationTimeUs)));
            if ((bufferInfo.flags & 4) != 0) {
                Log.i(this.f1085a, "BUFFER_FLAG_END_OF_STREAM received");
            }
        }
    }

    public void a(MediaFormat mediaFormat) {
        if (this.f1088d != -1) {
            throw new RuntimeException("already add audio tracks");
        }
        this.f1088d = this.f1086b.addTrack(mediaFormat);
    }

    public void b(MediaFormat mediaFormat) {
        if (this.f1087c != -1) {
            throw new RuntimeException("already add video tracks");
        }
        this.f1087c = this.f1086b.addTrack(mediaFormat);
    }

    public void c() {
        this.f1086b.start();
    }

    public synchronized void d() {
        if (this.f1086b != null && (this.f1087c != -1 || this.f1088d != -1)) {
            Log.i(this.f1085a, String.format("muxer is started. now it will be stoped.", new Object[0]));
            try {
                this.f1086b.stop();
                this.f1086b.release();
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
            }
        }
    }

    public synchronized void e(ByteBuffer outputBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i11 = this.f1088d;
        if (i11 == -1) {
            Log.i(this.f1085a, String.format("pumpStream [%s] but muxer is not start.ignore..", "audio"));
        } else {
            f(outputBuffer, bufferInfo, i11);
        }
    }

    public synchronized void g(ByteBuffer outputBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i11 = this.f1087c;
        if (i11 == -1) {
            Log.i(this.f1085a, String.format("pumpStream [%s] but muxer is not start.ignore..", "video"));
        } else {
            f(outputBuffer, bufferInfo, i11);
        }
    }
}
