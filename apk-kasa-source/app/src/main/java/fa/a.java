package fa;

import com.tplinkra.common.utils.Utils;

/* JADX INFO: compiled from: AppInformationItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f75912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f75913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f75914c = Utils.H("System_info_");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f75915d = Utils.H("Event_id");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f75916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f75917f;

    public a(String str, long j11) {
        this.f75912a = str;
        this.f75913b = j11;
    }

    public String a() {
        return this.f75912a;
    }

    @Override // fa.b
    public void b(boolean z11) {
        this.f75916e = z11;
    }

    @Override // fa.b
    public boolean c() {
        return this.f75916e;
    }

    @Override // fa.b
    public boolean d() {
        return this.f75917f;
    }

    @Override // fa.b
    public void e(boolean z11) {
        this.f75917f = z11;
    }

    @Override // fa.b
    public String f() {
        return this.f75915d;
    }

    @Override // fa.b
    public String g() {
        return this.f75914c;
    }

    @Override // fa.b
    public long getTimestamp() {
        return this.f75913b;
    }
}
