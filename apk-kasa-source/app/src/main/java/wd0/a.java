package wd0;

/* JADX INFO: compiled from: ArrayWheelAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
public class a<T> implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T[] f92075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f92076b;

    public a(T[] tArr, int i11) {
        this.f92075a = tArr;
        this.f92076b = i11;
    }

    @Override // wd0.d
    public int a() {
        return this.f92075a.length;
    }

    @Override // wd0.d
    public int b() {
        return this.f92076b;
    }

    @Override // wd0.d
    public String getItem(int i11) {
        if (i11 < 0) {
            return null;
        }
        T[] tArr = this.f92075a;
        if (i11 < tArr.length) {
            return tArr[i11].toString();
        }
        return null;
    }

    public a(T[] tArr) {
        this(tArr, -1);
    }
}
