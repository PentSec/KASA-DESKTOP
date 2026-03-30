package n20;

import com.tplink.libtapocameranetwork.model.DailyPlaybackItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PlaybackDailyRecord.java */
/* JADX INFO: loaded from: classes6.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<DailyPlaybackItem> f83155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f83156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f83158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f83159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f83160f;

    public u() {
        this.f83155a = new ArrayList();
        this.f83156b = false;
        this.f83157c = 0;
        this.f83158d = 0;
    }

    public long a() {
        return this.f83160f;
    }

    public int b() {
        return this.f83159e;
    }

    public int c() {
        return this.f83157c;
    }

    public int d() {
        return this.f83158d;
    }

    public List<DailyPlaybackItem> e() {
        return this.f83155a;
    }

    public boolean f() {
        return this.f83156b;
    }

    public u(List<DailyPlaybackItem> list, boolean z11, int i11, int i12, int i13, long j11) {
        this.f83155a = list;
        this.f83156b = z11;
        this.f83157c = i11;
        this.f83158d = i12;
        this.f83159e = i13;
        this.f83160f = j11;
    }
}
