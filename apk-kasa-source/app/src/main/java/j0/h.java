package j0;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: StreamGifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements y.f<InputStream, GifDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f79705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y.f<ByteBuffer, GifDrawable> f79706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0.b f79707c;

    public h(List<ImageHeaderParser> list, y.f<ByteBuffer, GifDrawable> fVar, a0.b bVar) {
        this.f79705a = list;
        this.f79706b = fVar;
        this.f79707c = bVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (IOException e11) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e11);
            return null;
        }
    }

    @Override // y.f
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public s<GifDrawable> b(@NonNull InputStream inputStream, int i11, int i12, @NonNull y.e eVar) throws IOException {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f79706b.b(ByteBuffer.wrap(bArrE), i11, i12, eVar);
    }

    @Override // y.f
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull InputStream inputStream, @NonNull y.e eVar) throws IOException {
        return !((Boolean) eVar.c(g.f79704b)).booleanValue() && com.bumptech.glide.load.a.e(this.f79705a, inputStream, this.f79707c) == ImageHeaderParser.ImageType.GIF;
    }
}
