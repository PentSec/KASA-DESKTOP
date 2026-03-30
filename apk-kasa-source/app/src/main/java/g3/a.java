package g3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.upstream.j;

/* JADX INFO: compiled from: DefaultHlsPlaylistParserFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {
    @Override // g3.e
    public j.a<d> a(com.google.android.exoplayer2.source.hls.playlist.c masterPlaylist, @Nullable com.google.android.exoplayer2.source.hls.playlist.d previousMediaPlaylist) {
        return new HlsPlaylistParser(masterPlaylist, previousMediaPlaylist);
    }

    @Override // g3.e
    public j.a<d> b() {
        return new HlsPlaylistParser();
    }
}
