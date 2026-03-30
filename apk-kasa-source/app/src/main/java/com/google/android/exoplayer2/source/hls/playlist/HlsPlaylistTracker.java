package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.hls.f;
import com.google.android.exoplayer2.source.l;
import com.google.android.exoplayer2.upstream.i;
import g3.e;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface HlsPlaylistTracker {

    public static final class PlaylistResetException extends IOException {
        public final Uri url;

        public PlaylistResetException(Uri url) {
            this.url = url;
        }
    }

    public static final class PlaylistStuckException extends IOException {
        public final Uri url;

        public PlaylistStuckException(Uri url) {
            this.url = url;
        }
    }

    public interface a {
        HlsPlaylistTracker a(f dataSourceFactory, i loadErrorHandlingPolicy, e playlistParserFactory);
    }

    public interface b {
        void k();

        boolean l(Uri url, i.c loadErrorInfo, boolean forceRetry);
    }

    public interface c {
        void f(d mediaPlaylist);
    }

    void a(b listener);

    long b();

    @Nullable
    com.google.android.exoplayer2.source.hls.playlist.c c();

    void d(Uri initialPlaylistUri, l.a eventDispatcher, c primaryPlaylistListener);

    void e(Uri url) throws IOException;

    void f(Uri url);

    void g(b listener);

    boolean h(Uri url);

    boolean i();

    boolean j(Uri playlistUrl, long exclusionDurationMs);

    void k() throws IOException;

    @Nullable
    d l(Uri url, boolean isForPlayback);

    void stop();
}
