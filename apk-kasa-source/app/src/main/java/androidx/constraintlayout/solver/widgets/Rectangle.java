package androidx.constraintlayout.solver.widgets;

/* JADX INFO: loaded from: classes.dex */
public class Rectangle {
    public int height;
    public int width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f692x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f693y;

    public boolean contains(int i11, int i12) {
        int i13;
        int i14 = this.f692x;
        return i11 >= i14 && i11 < i14 + this.width && i12 >= (i13 = this.f693y) && i12 < i13 + this.height;
    }

    public int getCenterX() {
        return (this.f692x + this.width) / 2;
    }

    public int getCenterY() {
        return (this.f693y + this.height) / 2;
    }

    void grow(int i11, int i12) {
        this.f692x -= i11;
        this.f693y -= i12;
        this.width += i11 * 2;
        this.height += i12 * 2;
    }

    boolean intersects(Rectangle rectangle) {
        int i11;
        int i12;
        int i13 = this.f692x;
        int i14 = rectangle.f692x;
        return i13 >= i14 && i13 < i14 + rectangle.width && (i11 = this.f693y) >= (i12 = rectangle.f693y) && i11 < i12 + rectangle.height;
    }

    public void setBounds(int i11, int i12, int i13, int i14) {
        this.f692x = i11;
        this.f693y = i12;
        this.width = i13;
        this.height = i14;
    }
}
