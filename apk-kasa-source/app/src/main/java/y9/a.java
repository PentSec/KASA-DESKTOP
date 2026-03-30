package y9;

import com.tplinkra.common.utils.Utils;
import fa.b;

/* JADX INFO: compiled from: NoEventViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f93179b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f93178a = Utils.H("No_Event_ID");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f93180c = Utils.H("No_Event_Event_ID");

    public a(long j11) {
        this.f93179b = j11;
    }

    @Override // fa.b
    public boolean c() {
        return false;
    }

    @Override // fa.b
    public boolean d() {
        return false;
    }

    @Override // fa.b
    public String f() {
        return this.f93180c;
    }

    @Override // fa.b
    public String g() {
        return this.f93178a;
    }

    @Override // fa.b
    public long getTimestamp() {
        return this.f93179b;
    }

    @Override // fa.b
    public void b(boolean z11) {
    }

    @Override // fa.b
    public void e(boolean z11) {
    }
}
