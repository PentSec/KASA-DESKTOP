package n20;

import com.tplink.libtapocameranetwork.model.DetectionList;
import com.tplink.libtapocameranetwork.model.SnapshotPlaybackItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PlaybackSnapshotRecord.java */
/* JADX INFO: loaded from: classes6.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DetectionList f83161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f83162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f83164d;

    public v() {
        this.f83161a = new DetectionList(Boolean.FALSE, new ArrayList());
        this.f83162b = false;
    }

    public DetectionList a() {
        return this.f83161a;
    }

    public long b() {
        return this.f83164d;
    }

    public int c() {
        return this.f83163c;
    }

    public boolean d() {
        return this.f83162b;
    }

    public v(List<SnapshotPlaybackItem> list, boolean z11, boolean z12, int i11, long j11) {
        this.f83161a = new DetectionList(Boolean.valueOf(z11), list);
        this.f83162b = z12;
        this.f83163c = i11;
        this.f83164d = j11;
    }
}
