package x60;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import df0.g;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ze0.q;

/* JADX INFO: compiled from: ImageFetcher.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements com.bumptech.glide.load.data.d<InputStream>, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f92498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InputStream f92499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d.a<? super InputStream> f92500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f92501d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ExecutorService f92502e = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.b f92503f;

    public b(d imageInfo) {
        this.f92498a = imageInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(byte[] data) throws Exception {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(data);
        this.f92499b = byteArrayInputStream;
        d.a<? super InputStream> aVar = this.f92500c;
        if (aVar != null) {
            aVar.b(byteArrayInputStream);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void a() {
        try {
            InputStream inputStream = this.f92499b;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        io.reactivex.disposables.b bVar = this.f92503f;
        if (bVar != null) {
            bVar.dispose();
        }
        ExecutorService executorService = this.f92502e;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    @Override // x60.c
    public void b(byte[] image) {
        if (image != null) {
            io.reactivex.disposables.b bVar = this.f92503f;
            if (bVar != null) {
                bVar.dispose();
            }
            this.f92503f = q.h0(image).o0(jf0.a.b(this.f92502e)).M0(new g() { // from class: x60.a
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f92497a.f((byte[]) obj);
                }
            });
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f92501d = true;
        v60.a.b().a(this.f92498a);
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public DataSource d() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(@NonNull Priority priority, @NonNull d.a<? super InputStream> callback) {
        this.f92500c = callback;
        if (this.f92501d) {
            callback.b(null);
        } else {
            v60.a.b().d(this.f92498a, this);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }
}
