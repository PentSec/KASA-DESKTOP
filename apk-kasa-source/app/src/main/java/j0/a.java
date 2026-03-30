package j0;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import f0.l;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import r0.j;
import x.a;

/* JADX INFO: compiled from: ByteBufferGifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements y.f<ByteBuffer, GifDrawable> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0552a f79691f = new C0552a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f79692g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f79693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ImageHeaderParser> f79694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f79695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0552a f79696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j0.b f79697e;

    /* JADX INFO: renamed from: j0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    static class C0552a {
        C0552a() {
        }

        x.a a(a.InterfaceC0792a interfaceC0792a, x.c cVar, ByteBuffer byteBuffer, int i11) {
            return new x.e(interfaceC0792a, cVar, byteBuffer, i11);
        }
    }

    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<x.d> f79698a = j.f(0);

        b() {
        }

        synchronized x.d a(ByteBuffer byteBuffer) {
            x.d dVarPoll;
            dVarPoll = this.f79698a.poll();
            if (dVarPoll == null) {
                dVarPoll = new x.d();
            }
            return dVarPoll.p(byteBuffer);
        }

        synchronized void b(x.d dVar) {
            dVar.a();
            this.f79698a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, a0.d dVar, a0.b bVar) {
        this(context, list, dVar, bVar, f79692g, f79691f);
    }

    @Nullable
    private d c(ByteBuffer byteBuffer, int i11, int i12, x.d dVar, y.e eVar) {
        long jB = r0.e.b();
        try {
            x.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = eVar.c(g.f79703a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                x.a aVarA = this.f79696d.a(this.f79697e, cVarC, byteBuffer, e(cVarC, i11, i12));
                aVarA.a(config);
                aVarA.f();
                Bitmap bitmapE = aVarA.e();
                if (bitmapE == null) {
                    return null;
                }
                d dVar2 = new d(new GifDrawable(this.f79693a, aVarA, l.c(), i11, i12, bitmapE));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + r0.e.a(jB));
                }
                return dVar2;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + r0.e.a(jB));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + r0.e.a(jB));
            }
        }
    }

    private static int e(x.c cVar, int i11, int i12) {
        int iMin = Math.min(cVar.a() / i12, cVar.d() / i11);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i11 + "x" + i12 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // y.f
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d b(@NonNull ByteBuffer byteBuffer, int i11, int i12, @NonNull y.e eVar) {
        x.d dVarA = this.f79695c.a(byteBuffer);
        try {
            return c(byteBuffer, i11, i12, dVarA, eVar);
        } finally {
            this.f79695c.b(dVarA);
        }
    }

    @Override // y.f
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull y.e eVar) throws IOException {
        return !((Boolean) eVar.c(g.f79704b)).booleanValue() && com.bumptech.glide.load.a.f(this.f79694b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    @VisibleForTesting
    a(Context context, List<ImageHeaderParser> list, a0.d dVar, a0.b bVar, b bVar2, C0552a c0552a) {
        this.f79693a = context.getApplicationContext();
        this.f79694b = list;
        this.f79696d = c0552a;
        this.f79697e = new j0.b(dVar, bVar);
        this.f79695c = bVar2;
    }
}
