package s3;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: PriorityDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class o implements com.google.android.exoplayer2.upstream.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f88670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityTaskManager f88671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f88672c;

    public o(com.google.android.exoplayer2.upstream.a upstream, PriorityTaskManager priorityTaskManager, int priority) {
        this.f88670a = (com.google.android.exoplayer2.upstream.a) com.google.android.exoplayer2.util.a.e(upstream);
        this.f88671b = (PriorityTaskManager) com.google.android.exoplayer2.util.a.e(priorityTaskManager);
        this.f88672c = priority;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(com.google.android.exoplayer2.upstream.b dataSpec) throws IOException {
        this.f88671b.b(this.f88672c);
        return this.f88670a.a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Map<String, List<String>> b() {
        return this.f88670a.b();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws IOException {
        this.f88670a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void f(r transferListener) {
        com.google.android.exoplayer2.util.a.e(transferListener);
        this.f88670a.f(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        return this.f88670a.getUri();
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws IOException {
        this.f88671b.b(this.f88672c);
        return this.f88670a.read(buffer, offset, length);
    }
}
