package s3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: compiled from: DefaultAllocator.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f88631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f88632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final byte[] f88633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a[] f88634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f88635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f88636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f88637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a[] f88638h;

    public j(boolean trimOnReset, int individualAllocationSize) {
        this(trimOnReset, individualAllocationSize, 0);
    }

    @Override // s3.b
    public synchronized void a(a allocation) {
        a[] aVarArr = this.f88634d;
        aVarArr[0] = allocation;
        d(aVarArr);
    }

    @Override // s3.b
    public synchronized void b() {
        int i11 = 0;
        int iMax = Math.max(0, s0.l(this.f88635e, this.f88632b) - this.f88636f);
        int i12 = this.f88637g;
        if (iMax >= i12) {
            return;
        }
        if (this.f88633c != null) {
            int i13 = i12 - 1;
            while (i11 <= i13) {
                a aVar = (a) com.google.android.exoplayer2.util.a.e(this.f88638h[i11]);
                if (aVar.f88607a == this.f88633c) {
                    i11++;
                } else {
                    a aVar2 = (a) com.google.android.exoplayer2.util.a.e(this.f88638h[i13]);
                    if (aVar2.f88607a != this.f88633c) {
                        i13--;
                    } else {
                        a[] aVarArr = this.f88638h;
                        aVarArr[i11] = aVar2;
                        aVarArr[i13] = aVar;
                        i13--;
                        i11++;
                    }
                }
            }
            iMax = Math.max(iMax, i11);
            if (iMax >= this.f88637g) {
                return;
            }
        }
        Arrays.fill(this.f88638h, iMax, this.f88637g, (Object) null);
        this.f88637g = iMax;
    }

    @Override // s3.b
    public synchronized a c() {
        a aVar;
        this.f88636f++;
        int i11 = this.f88637g;
        if (i11 > 0) {
            a[] aVarArr = this.f88638h;
            int i12 = i11 - 1;
            this.f88637g = i12;
            aVar = (a) com.google.android.exoplayer2.util.a.e(aVarArr[i12]);
            this.f88638h[this.f88637g] = null;
        } else {
            aVar = new a(new byte[this.f88632b], 0);
        }
        return aVar;
    }

    @Override // s3.b
    public synchronized void d(a[] allocations) {
        int i11 = this.f88637g;
        int length = allocations.length + i11;
        a[] aVarArr = this.f88638h;
        if (length >= aVarArr.length) {
            this.f88638h = (a[]) Arrays.copyOf(aVarArr, Math.max(aVarArr.length * 2, i11 + allocations.length));
        }
        for (a aVar : allocations) {
            a[] aVarArr2 = this.f88638h;
            int i12 = this.f88637g;
            this.f88637g = i12 + 1;
            aVarArr2[i12] = aVar;
        }
        this.f88636f -= allocations.length;
        notifyAll();
    }

    @Override // s3.b
    public int e() {
        return this.f88632b;
    }

    public synchronized int f() {
        return this.f88636f * this.f88632b;
    }

    public synchronized void g() {
        if (this.f88631a) {
            h(0);
        }
    }

    public synchronized void h(int targetBufferSize) {
        boolean z11 = targetBufferSize < this.f88635e;
        this.f88635e = targetBufferSize;
        if (z11) {
            b();
        }
    }

    public j(boolean trimOnReset, int individualAllocationSize, int initialAllocationCount) {
        com.google.android.exoplayer2.util.a.a(individualAllocationSize > 0);
        com.google.android.exoplayer2.util.a.a(initialAllocationCount >= 0);
        this.f88631a = trimOnReset;
        this.f88632b = individualAllocationSize;
        this.f88637g = initialAllocationCount;
        this.f88638h = new a[initialAllocationCount + 100];
        if (initialAllocationCount > 0) {
            this.f88633c = new byte[initialAllocationCount * individualAllocationSize];
            for (int i11 = 0; i11 < initialAllocationCount; i11++) {
                this.f88638h[i11] = new a(this.f88633c, i11 * individualAllocationSize);
            }
        } else {
            this.f88633c = null;
        }
        this.f88634d = new a[1];
    }
}
