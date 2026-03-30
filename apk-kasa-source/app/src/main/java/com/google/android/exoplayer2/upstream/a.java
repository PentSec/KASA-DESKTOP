package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import s3.r;

/* JADX INFO: compiled from: DataSource.java */
/* JADX INFO: loaded from: classes.dex */
public interface a extends s3.f {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DataSource.java */
    public interface InterfaceC0085a {
        a a();
    }

    long a(b dataSpec) throws IOException;

    default Map<String, List<String>> b() {
        return Collections.emptyMap();
    }

    void close() throws IOException;

    void f(r transferListener);

    @Nullable
    Uri getUri();
}
