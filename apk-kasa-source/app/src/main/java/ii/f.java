package ii;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.ParcelFileDescriptor;
import androidx.annotation.RequiresApi;
import com.tplink.hellotp.util.r;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MP4Muxer.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaMuxer f78341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ParcelFileDescriptor f78342c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f78340a = getClass().getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f78343d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f78344e = -1;

    public f(String str) {
        try {
            this.f78341b = new MediaMuxer(str, 0);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    private void g(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i11) {
        if ((bufferInfo.flags & 2) != 0) {
            bufferInfo.size = 0;
            return;
        }
        if (bufferInfo.size != 0) {
            byteBuffer.position(bufferInfo.offset);
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            this.f78341b.writeSampleData(i11, byteBuffer, bufferInfo);
            r.a(this.f78340a, String.format("send [%d] [" + bufferInfo.size + "] with timestamp:[%d] to muxer", Integer.valueOf(i11), Long.valueOf(bufferInfo.presentationTimeUs)));
            if ((bufferInfo.flags & 4) != 0) {
                r.e(this.f78340a, "BUFFER_FLAG_END_OF_STREAM received");
            }
        }
    }

    public void a(MediaFormat mediaFormat) {
        if (this.f78344e != -1) {
            throw new RuntimeException("already add audio tracks");
        }
        this.f78344e = this.f78341b.addTrack(mediaFormat);
    }

    public void b(MediaFormat mediaFormat) {
        if (this.f78343d != -1) {
            throw new RuntimeException("already add video tracks");
        }
        this.f78343d = this.f78341b.addTrack(mediaFormat);
    }

    public boolean c() {
        return this.f78341b == null;
    }

    public void d() {
        this.f78341b.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void e() {
        /*
            r2 = this;
            monitor-enter(r2)
            android.media.MediaMuxer r0 = r2.f78341b     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L24
            int r0 = r2.f78343d     // Catch: java.lang.Throwable -> L32
            r1 = -1
            if (r0 != r1) goto Le
            int r0 = r2.f78344e     // Catch: java.lang.Throwable -> L32
            if (r0 == r1) goto L24
        Le:
            java.lang.String r0 = r2.f78340a     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = "muxer is started. now it will be stoped."
            com.tplink.hellotp.util.r.e(r0, r1)     // Catch: java.lang.Throwable -> L32
            android.media.MediaMuxer r0 = r2.f78341b     // Catch: java.lang.IllegalStateException -> L20 java.lang.Throwable -> L32
            r0.stop()     // Catch: java.lang.IllegalStateException -> L20 java.lang.Throwable -> L32
            android.media.MediaMuxer r0 = r2.f78341b     // Catch: java.lang.IllegalStateException -> L20 java.lang.Throwable -> L32
            r0.release()     // Catch: java.lang.IllegalStateException -> L20 java.lang.Throwable -> L32
            goto L24
        L20:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L32
        L24:
            android.os.ParcelFileDescriptor r0 = r2.f78342c     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L30
            r0.close()     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L32
            goto L30
        L2c:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L32
        L30:
            monitor-exit(r2)
            return
        L32:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ii.f.e():void");
    }

    public synchronized void f(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i11 = this.f78344e;
        if (i11 == -1) {
            r.e(this.f78340a, String.format("pumpStream [%s] but muxer is not start.ignore..", "audio"));
        } else {
            g(byteBuffer, bufferInfo, i11);
        }
    }

    public synchronized void h(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i11 = this.f78343d;
        if (i11 == -1) {
            r.e(this.f78340a, String.format("pumpStream [%s] but muxer is not start.ignore..", "video"));
        } else {
            g(byteBuffer, bufferInfo, i11);
        }
    }

    @RequiresApi(api = 26)
    public f(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            this.f78342c = parcelFileDescriptor;
            this.f78341b = new MediaMuxer(this.f78342c.getFileDescriptor(), 0);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }
}
