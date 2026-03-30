package r6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AndroidRuntimeException;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import r6.a;

/* JADX INFO: compiled from: ValueAnimator.java */
/* JADX INFO: loaded from: classes3.dex */
public class k extends r6.a {
    private static ThreadLocal<f> B = new ThreadLocal<>();
    private static final ThreadLocal<ArrayList<k>> H = new a();
    private static final ThreadLocal<ArrayList<k>> I = new b();
    private static final ThreadLocal<ArrayList<k>> L = new c();
    private static final ThreadLocal<ArrayList<k>> M = new d();
    private static final ThreadLocal<ArrayList<k>> P = new e();
    private static final Interpolator Q = new AccelerateDecelerateInterpolator();
    private static final j W = new r6.d();
    private static final j X = new r6.b();
    private static long Y = 10;
    HashMap<String, i> A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f87713b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f87719i;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    i[] f87730z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f87714c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f87715d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f87716e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f87717f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f87718g = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f87720k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f87721o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f87722p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f87723q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f87724r = 300;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f87725s = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f87726v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f87727w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Interpolator f87728x = Q;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ArrayList<g> f87729y = null;

    /* JADX INFO: compiled from: ValueAnimator.java */
    static class a extends ThreadLocal<ArrayList<k>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<k> initialValue() {
            return new ArrayList<>();
        }
    }

    /* JADX INFO: compiled from: ValueAnimator.java */
    static class b extends ThreadLocal<ArrayList<k>> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<k> initialValue() {
            return new ArrayList<>();
        }
    }

    /* JADX INFO: compiled from: ValueAnimator.java */
    static class c extends ThreadLocal<ArrayList<k>> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<k> initialValue() {
            return new ArrayList<>();
        }
    }

    /* JADX INFO: compiled from: ValueAnimator.java */
    static class d extends ThreadLocal<ArrayList<k>> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<k> initialValue() {
            return new ArrayList<>();
        }
    }

    /* JADX INFO: compiled from: ValueAnimator.java */
    static class e extends ThreadLocal<ArrayList<k>> {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<k> initialValue() {
            return new ArrayList<>();
        }
    }

    /* JADX INFO: compiled from: ValueAnimator.java */
    private static class f extends Handler {
        private f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z11;
            ArrayList arrayList = (ArrayList) k.H.get();
            ArrayList arrayList2 = (ArrayList) k.L.get();
            int i11 = message.what;
            if (i11 == 0) {
                ArrayList arrayList3 = (ArrayList) k.I.get();
                z11 = arrayList.size() <= 0 && arrayList2.size() <= 0;
                while (arrayList3.size() > 0) {
                    ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                    arrayList3.clear();
                    int size = arrayList4.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        k kVar = (k) arrayList4.get(i12);
                        if (kVar.f87725s == 0) {
                            kVar.Q();
                        } else {
                            arrayList2.add(kVar);
                        }
                    }
                }
            } else if (i11 != 1) {
                return;
            } else {
                z11 = true;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            ArrayList arrayList5 = (ArrayList) k.P.get();
            ArrayList arrayList6 = (ArrayList) k.M.get();
            int size2 = arrayList2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                k kVar2 = (k) arrayList2.get(i13);
                if (kVar2.z(jCurrentAnimationTimeMillis)) {
                    arrayList5.add(kVar2);
                }
            }
            int size3 = arrayList5.size();
            if (size3 > 0) {
                for (int i14 = 0; i14 < size3; i14++) {
                    k kVar3 = (k) arrayList5.get(i14);
                    kVar3.Q();
                    kVar3.f87721o = true;
                    arrayList2.remove(kVar3);
                }
                arrayList5.clear();
            }
            int size4 = arrayList.size();
            int i15 = 0;
            while (i15 < size4) {
                k kVar4 = (k) arrayList.get(i15);
                if (kVar4.x(jCurrentAnimationTimeMillis)) {
                    arrayList6.add(kVar4);
                }
                if (arrayList.size() == size4) {
                    i15++;
                } else {
                    size4--;
                    arrayList6.remove(kVar4);
                }
            }
            if (arrayList6.size() > 0) {
                for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                    ((k) arrayList6.get(i16)).A();
                }
                arrayList6.clear();
            }
            if (z11) {
                if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                sendEmptyMessageDelayed(1, Math.max(0L, k.Y - (AnimationUtils.currentAnimationTimeMillis() - jCurrentAnimationTimeMillis)));
            }
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ValueAnimator.java */
    public interface g {
        void e(k kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        ArrayList<a.InterfaceC0699a> arrayList;
        H.get().remove(this);
        I.get().remove(this);
        L.get().remove(this);
        this.f87720k = 0;
        if (this.f87721o && (arrayList = this.f87661a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((a.InterfaceC0699a) arrayList2.get(i11)).c(this);
            }
        }
        this.f87721o = false;
        this.f87722p = false;
    }

    public static k F(float... fArr) {
        k kVar = new k();
        kVar.J(fArr);
        return kVar;
    }

    private void P(boolean z11) {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        this.f87715d = z11;
        this.f87716e = 0;
        this.f87720k = 0;
        this.f87722p = true;
        this.f87718g = false;
        I.get().add(this);
        if (this.f87725s == 0) {
            G(C());
            this.f87720k = 0;
            this.f87721o = true;
            ArrayList<a.InterfaceC0699a> arrayList = this.f87661a;
            if (arrayList != null) {
                ArrayList arrayList2 = (ArrayList) arrayList.clone();
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((a.InterfaceC0699a) arrayList2.get(i11)).b(this);
                }
            }
        }
        f fVar = B.get();
        if (fVar == null) {
            fVar = new f(null);
            B.set(fVar);
        }
        fVar.sendEmptyMessage(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        ArrayList<a.InterfaceC0699a> arrayList;
        D();
        H.get().add(this);
        if (this.f87725s <= 0 || (arrayList = this.f87661a) == null) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) arrayList.clone();
        int size = arrayList2.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((a.InterfaceC0699a) arrayList2.get(i11)).b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean z(long j11) {
        if (!this.f87718g) {
            this.f87718g = true;
            this.f87719i = j11;
            return false;
        }
        long j12 = j11 - this.f87719i;
        long j13 = this.f87725s;
        if (j12 <= j13) {
            return false;
        }
        this.f87713b = j11 - (j12 - j13);
        this.f87720k = 1;
        return true;
    }

    public float B() {
        return this.f87717f;
    }

    public long C() {
        if (!this.f87723q || this.f87720k == 0) {
            return 0L;
        }
        return AnimationUtils.currentAnimationTimeMillis() - this.f87713b;
    }

    void D() {
        if (this.f87723q) {
            return;
        }
        int length = this.f87730z.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f87730z[i11].k();
        }
        this.f87723q = true;
    }

    public boolean E() {
        return this.f87720k == 1 || this.f87721o;
    }

    public void G(long j11) {
        D();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.f87720k != 1) {
            this.f87714c = j11;
            this.f87720k = 2;
        }
        this.f87713b = jCurrentAnimationTimeMillis - j11;
        x(jCurrentAnimationTimeMillis);
    }

    public k H(long j11) {
        if (j11 >= 0) {
            this.f87724r = j11;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j11);
    }

    public void J(float... fArr) {
        if (fArr == null || fArr.length == 0) {
            return;
        }
        i[] iVarArr = this.f87730z;
        if (iVarArr == null || iVarArr.length == 0) {
            N(i.m("", fArr));
        } else {
            iVarArr[0].r(fArr);
        }
        this.f87723q = false;
    }

    public void K(Interpolator interpolator) {
        if (interpolator != null) {
            this.f87728x = interpolator;
        } else {
            this.f87728x = new LinearInterpolator();
        }
    }

    public void L(int i11) {
        this.f87726v = i11;
    }

    public void M(long j11) {
        this.f87725s = j11;
    }

    public void N(i... iVarArr) {
        int length = iVarArr.length;
        this.f87730z = iVarArr;
        this.A = new HashMap<>(length);
        for (i iVar : iVarArr) {
            this.A.put(iVar.j(), iVar);
        }
        this.f87723q = false;
    }

    public void O() {
        P(false);
    }

    @Override // r6.a
    public void cancel() {
        ArrayList<a.InterfaceC0699a> arrayList;
        if (this.f87720k != 0 || I.get().contains(this) || L.get().contains(this)) {
            if (this.f87721o && (arrayList = this.f87661a) != null) {
                Iterator it = ((ArrayList) arrayList.clone()).iterator();
                while (it.hasNext()) {
                    ((a.InterfaceC0699a) it.next()).a(this);
                }
            }
            A();
        }
    }

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.f87730z != null) {
            for (int i11 = 0; i11 < this.f87730z.length; i11++) {
                str = str + "\n    " + this.f87730z[i11].toString();
            }
        }
        return str;
    }

    public void v(g gVar) {
        if (this.f87729y == null) {
            this.f87729y = new ArrayList<>();
        }
        this.f87729y.add(gVar);
    }

    void w(float f11) {
        float interpolation = this.f87728x.getInterpolation(f11);
        this.f87717f = interpolation;
        int length = this.f87730z.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f87730z[i11].d(interpolation);
        }
        ArrayList<g> arrayList = this.f87729y;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                this.f87729y.get(i12).e(this);
            }
        }
    }

    boolean x(long j11) {
        boolean z11 = true;
        if (this.f87720k == 0) {
            this.f87720k = 1;
            long j12 = this.f87714c;
            if (j12 < 0) {
                this.f87713b = j11;
            } else {
                this.f87713b = j11 - j12;
                this.f87714c = -1L;
            }
        }
        int i11 = this.f87720k;
        if (i11 != 1 && i11 != 2) {
            return false;
        }
        long j13 = this.f87724r;
        float fMin = j13 > 0 ? (j11 - this.f87713b) / j13 : 1.0f;
        if (fMin >= 1.0f) {
            int i12 = this.f87716e;
            int i13 = this.f87726v;
            if (i12 < i13 || i13 == -1) {
                ArrayList<a.InterfaceC0699a> arrayList = this.f87661a;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        this.f87661a.get(i14).d(this);
                    }
                }
                if (this.f87727w == 2) {
                    this.f87715d = !this.f87715d;
                }
                this.f87716e += (int) fMin;
                fMin %= 1.0f;
                this.f87713b += this.f87724r;
                z11 = false;
            } else {
                fMin = Math.min(fMin, 1.0f);
            }
        } else {
            z11 = false;
        }
        if (this.f87715d) {
            fMin = 1.0f - fMin;
        }
        w(fMin);
        return z11;
    }

    @Override // r6.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public k clone() {
        k kVar = (k) super.clone();
        ArrayList<g> arrayList = this.f87729y;
        if (arrayList != null) {
            kVar.f87729y = new ArrayList<>();
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                kVar.f87729y.add(arrayList.get(i11));
            }
        }
        kVar.f87714c = -1L;
        kVar.f87715d = false;
        kVar.f87716e = 0;
        kVar.f87723q = false;
        kVar.f87720k = 0;
        kVar.f87718g = false;
        i[] iVarArr = this.f87730z;
        if (iVarArr != null) {
            int length = iVarArr.length;
            kVar.f87730z = new i[length];
            kVar.A = new HashMap<>(length);
            for (int i12 = 0; i12 < length; i12++) {
                i iVarE = iVarArr[i12].e();
                kVar.f87730z[i12] = iVarE;
                kVar.A.put(iVarE.j(), iVarE);
            }
        }
        return kVar;
    }
}
