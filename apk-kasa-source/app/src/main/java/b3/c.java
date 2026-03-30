package b3;

import android.net.Uri;
import androidx.annotation.Nullable;
import b3.b;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.upstream.j;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: FilteringManifestParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class c<T extends b<T>> implements j.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j.a<? extends T> f998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final List<StreamKey> f999b;

    public c(j.a<? extends T> parser, @Nullable List<StreamKey> streamKeys) {
        this.f998a = parser;
        this.f999b = streamKeys;
    }

    @Override // com.google.android.exoplayer2.upstream.j.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T a(Uri uri, InputStream inputStream) throws IOException {
        T tA = this.f998a.a(uri, inputStream);
        List<StreamKey> list = this.f999b;
        return (list == null || list.isEmpty()) ? tA : (T) tA.a(this.f999b);
    }
}
