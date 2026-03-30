package b00;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: M3U8.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f945b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f949f;

    public void a(b bVar) {
        this.f945b.add(bVar);
    }

    public String b() {
        return this.f944a;
    }

    public List<b> c() {
        return this.f945b;
    }

    public void d(String str) {
        this.f944a = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nbasepath: " + this.f944a);
        Iterator<b> it = this.f945b.iterator();
        while (it.hasNext()) {
            sb2.append("\nts_file_name = " + it.next());
        }
        sb2.append("\nstartTime = " + this.f946c);
        sb2.append("\nendTime = " + this.f947d);
        sb2.append("\nstartDownloadTime = " + this.f948e);
        sb2.append("\nendDownloadTime = " + this.f949f);
        return sb2.toString();
    }
}
