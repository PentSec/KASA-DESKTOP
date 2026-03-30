package g3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.upstream.j;
import java.util.List;

/* JADX INFO: compiled from: FilteringHlsPlaylistParserFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f76316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<StreamKey> f76317b;

    public c(e hlsPlaylistParserFactory, List<StreamKey> streamKeys) {
        this.f76316a = hlsPlaylistParserFactory;
        this.f76317b = streamKeys;
    }

    @Override // g3.e
    public j.a<d> a(com.google.android.exoplayer2.source.hls.playlist.c masterPlaylist, @Nullable com.google.android.exoplayer2.source.hls.playlist.d previousMediaPlaylist) {
        return new b3.c(this.f76316a.a(masterPlaylist, previousMediaPlaylist), this.f76317b);
    }

    @Override // g3.e
    public j.a<d> b() {
        return new b3.c(this.f76316a.b(), this.f76317b);
    }
}
