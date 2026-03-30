package yo;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.hls.playlist.c;
import com.google.android.exoplayer2.upstream.j;
import com.tplink.iot.Utils.hls.playlist.ExoHlsPlaylistParser;
import g3.d;
import g3.e;

/* JADX INFO: compiled from: ExoHlsPlaylistParserFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements e {
    @Override // g3.e
    public j.a<d> a(c cVar, @Nullable com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        return new ExoHlsPlaylistParser(cVar, dVar);
    }

    @Override // g3.e
    public j.a<d> b() {
        return new ExoHlsPlaylistParser();
    }
}
