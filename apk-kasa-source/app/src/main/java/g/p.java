package g;

import androidx.annotation.Nullable;
import java.util.Collections;

/* JADX INFO: compiled from: ValueCallbackKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public class p<K, A> extends a<K, A> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o.b<A> f76261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final A f76262j;

    public p(o.c<A> cVar) {
        this(cVar, null);
    }

    @Override // g.a
    float c() {
        return 1.0f;
    }

    @Override // g.a
    public A h() {
        o.c<A> cVar = this.f76220e;
        A a11 = this.f76262j;
        return cVar.b(0.0f, 0.0f, a11, a11, f(), f(), f());
    }

    @Override // g.a
    A i(o.a<K> aVar, float f11) {
        return h();
    }

    @Override // g.a
    public void j() {
        if (this.f76220e != null) {
            super.j();
        }
    }

    @Override // g.a
    public void l(float f11) {
        this.f76219d = f11;
    }

    public p(o.c<A> cVar, @Nullable A a11) {
        super(Collections.emptyList());
        this.f76261i = new o.b<>();
        m(cVar);
        this.f76262j = a11;
    }
}
