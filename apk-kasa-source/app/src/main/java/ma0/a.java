package ma0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CircularArray.java */
/* JADX INFO: loaded from: classes6.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f82631a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f82632b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f82633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final List<T> f82634d;

    public a(int size) {
        this.f82633c = size;
        this.f82634d = new ArrayList(size);
    }

    public void a(T entry) {
        if (this.f82631a >= this.f82633c) {
            this.f82631a = 0;
            this.f82632b = true;
        }
        int size = this.f82634d.size();
        int i11 = this.f82631a;
        if (size > i11) {
            this.f82634d.remove(i11);
        }
        this.f82634d.add(this.f82631a, entry);
        this.f82631a++;
    }

    public String toString() {
        return this.f82634d.toString();
    }
}
