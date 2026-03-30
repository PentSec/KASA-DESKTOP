package r6;

import android.view.View;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ObjectAnimator.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends k {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static final Map<String, s6.c> f87677i1;
    private Object Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private s6.c f87678b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private String f87679p0;

    static {
        HashMap map = new HashMap();
        f87677i1 = map;
        map.put(AppEnvironment.ALPHA, h.f87680a);
        map.put("pivotX", h.f87681b);
        map.put("pivotY", h.f87682c);
        map.put("translationX", h.f87683d);
        map.put("translationY", h.f87684e);
        map.put("rotation", h.f87685f);
        map.put("rotationX", h.f87686g);
        map.put("rotationY", h.f87687h);
        map.put("scaleX", h.f87688i);
        map.put("scaleY", h.f87689j);
        map.put("scrollX", h.f87690k);
        map.put("scrollY", h.f87691l);
        map.put("x", h.f87692m);
        map.put("y", h.f87693n);
    }

    public g() {
    }

    public static g T(Object obj, String str, float... fArr) {
        g gVar = new g(obj, str);
        gVar.J(fArr);
        return gVar;
    }

    @Override // r6.k
    void D() {
        if (this.f87723q) {
            return;
        }
        if (this.f87678b1 == null && u6.a.f90644x && (this.Z instanceof View)) {
            Map<String, s6.c> map = f87677i1;
            if (map.containsKey(this.f87679p0)) {
                V(map.get(this.f87679p0));
            }
        }
        int length = this.f87730z.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f87730z[i11].x(this.Z);
        }
        super.D();
    }

    @Override // r6.k
    public void J(float... fArr) {
        i[] iVarArr = this.f87730z;
        if (iVarArr != null && iVarArr.length != 0) {
            super.J(fArr);
            return;
        }
        s6.c cVar = this.f87678b1;
        if (cVar != null) {
            N(i.n(cVar, fArr));
        } else {
            N(i.m(this.f87679p0, fArr));
        }
    }

    @Override // r6.k
    public void O() {
        super.O();
    }

    @Override // r6.k
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public g clone() {
        return (g) super.clone();
    }

    @Override // r6.k
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public g H(long j11) {
        super.H(j11);
        return this;
    }

    public void V(s6.c cVar) {
        i[] iVarArr = this.f87730z;
        if (iVarArr != null) {
            i iVar = iVarArr[0];
            String strJ = iVar.j();
            iVar.s(cVar);
            this.A.remove(strJ);
            this.A.put(this.f87679p0, iVar);
        }
        if (this.f87678b1 != null) {
            this.f87679p0 = cVar.b();
        }
        this.f87678b1 = cVar;
        this.f87723q = false;
    }

    public void X(String str) {
        i[] iVarArr = this.f87730z;
        if (iVarArr != null) {
            i iVar = iVarArr[0];
            String strJ = iVar.j();
            iVar.u(str);
            this.A.remove(strJ);
            this.A.put(str, iVar);
        }
        this.f87679p0 = str;
        this.f87723q = false;
    }

    @Override // r6.k
    public String toString() {
        String str = "ObjectAnimator@" + Integer.toHexString(hashCode()) + ", target " + this.Z;
        if (this.f87730z != null) {
            for (int i11 = 0; i11 < this.f87730z.length; i11++) {
                str = str + "\n    " + this.f87730z[i11].toString();
            }
        }
        return str;
    }

    @Override // r6.k
    void w(float f11) {
        super.w(f11);
        int length = this.f87730z.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f87730z[i11].o(this.Z);
        }
    }

    private g(Object obj, String str) {
        this.Z = obj;
        X(str);
    }
}
