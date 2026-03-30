package f3;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: BaseMediaChunkIterator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f75629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f75630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f75631d;

    public a(long fromIndex, long toIndex) {
        this.f75629b = fromIndex;
        this.f75630c = toIndex;
        f();
    }

    protected final void c() {
        long j11 = this.f75631d;
        if (j11 < this.f75629b || j11 > this.f75630c) {
            throw new NoSuchElementException();
        }
    }

    protected final long d() {
        return this.f75631d;
    }

    public boolean e() {
        return this.f75631d > this.f75630c;
    }

    public void f() {
        this.f75631d = this.f75629b - 1;
    }

    @Override // f3.e
    public boolean next() {
        this.f75631d++;
        return !e();
    }
}
