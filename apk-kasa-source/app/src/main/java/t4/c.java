package t4;

import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import df0.g;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayList;
import java.util.List;
import u4.b;
import ze0.q;

/* JADX INFO: compiled from: MviBasePresenter.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c<V extends u4.b, VS> implements t4.d<V, VS> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.disposables.a f89900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.disposables.b f89901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.b f89902f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d<V, VS> f89904h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f89898b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<c<V, VS>.b<?>> f89899c = new ArrayList(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f89903g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.reactivex.subjects.a<VS> f89897a = io.reactivex.subjects.a.x1();

    /* JADX INFO: compiled from: MviBasePresenter.java */
    class a implements g<VS> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u4.b f89905a;

        a(u4.b bVar) {
            this.f89905a = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // df0.g
        public void accept(VS vs2) throws Exception {
            c.this.f89904h.a(this.f89905a, vs2);
        }
    }

    /* JADX INFO: compiled from: MviBasePresenter.java */
    private class b<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.subjects.c<I> f89907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0733c<V, I> f89908b;

        public b(io.reactivex.subjects.c<I> cVar, InterfaceC0733c<V, I> interfaceC0733c) {
            this.f89907a = cVar;
            this.f89908b = interfaceC0733c;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: t4.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MviBasePresenter.java */
    public interface InterfaceC0733c<V extends u4.b, I> {
        @NonNull
        q<I> a(@NonNull V v11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: MviBasePresenter.java */
    public interface d<V extends u4.b, VS> {
        void a(@NonNull V v11, @NonNull VS vs2);
    }

    public c() {
        h();
    }

    @MainThread
    private <I> q<I> d(@NonNull V v11, @NonNull c<V, VS>.b<?> bVar) {
        if (v11 == null) {
            throw new NullPointerException("View is null. This is a Mosby internal bug. Please file an issue at https://github.com/sockeqwe/mosby/issues");
        }
        if (bVar == null) {
            throw new NullPointerException("IntentRelayBinderPair is null. This is a Mosby internal bug. Please file an issue at https://github.com/sockeqwe/mosby/issues");
        }
        io.reactivex.subjects.c cVar = ((b) bVar).f89907a;
        if (cVar == null) {
            throw new NullPointerException("IntentRelay from binderPair is null. This is a Mosby internal bug. Please file an issue at https://github.com/sockeqwe/mosby/issues");
        }
        InterfaceC0733c interfaceC0733c = ((b) bVar).f89908b;
        if (interfaceC0733c == null) {
            throw new NullPointerException(InterfaceC0733c.class.getSimpleName() + " is null. This is a Mosby internal bug. Please file an issue at https://github.com/sockeqwe/mosby/issues");
        }
        q<I> qVarA = interfaceC0733c.a(v11);
        if (qVarA != null) {
            if (this.f89900d == null) {
                this.f89900d = new io.reactivex.disposables.a();
            }
            this.f89900d.c((io.reactivex.disposables.b) qVarA.S0(new t4.a(cVar)));
            return cVar;
        }
        throw new NullPointerException("Intent Observable returned from Binder " + interfaceC0733c + " is null");
    }

    private void h() {
        this.f89903g = true;
        this.f89899c.clear();
        this.f89898b = false;
    }

    @MainThread
    private void j(@NonNull V v11) {
        if (v11 == null) {
            throw new NullPointerException("View is null");
        }
        if (this.f89904h != null) {
            this.f89901e = this.f89897a.M0(new a(v11));
            return;
        }
        throw new NullPointerException(d.class.getSimpleName() + " is null. This is a Mosby internal bug. Please file an issue at https://github.com/sockeqwe/mosby/issues");
    }

    @Override // u4.a
    @CallSuper
    public void a(@NonNull V v11) {
        if (this.f89903g) {
            e();
        }
        if (this.f89904h != null) {
            j(v11);
        }
        int size = this.f89899c.size();
        for (int i11 = 0; i11 < size; i11++) {
            d(v11, this.f89899c.get(i11));
        }
        this.f89903g = false;
    }

    @Override // u4.a
    @CallSuper
    public void b() {
        f(true);
        io.reactivex.disposables.b bVar = this.f89901e;
        if (bVar != null) {
            bVar.dispose();
            this.f89901e = null;
        }
        io.reactivex.disposables.a aVar = this.f89900d;
        if (aVar != null) {
            aVar.dispose();
            this.f89900d = null;
        }
    }

    @Override // u4.a
    @CallSuper
    public void destroy() {
        f(false);
        io.reactivex.disposables.b bVar = this.f89902f;
        if (bVar != null) {
            bVar.dispose();
        }
        k();
        h();
    }

    @MainThread
    protected abstract void e();

    @MainThread
    protected <I> q<I> g(InterfaceC0733c<V, I> interfaceC0733c) {
        UnicastSubject unicastSubjectW1 = UnicastSubject.w1();
        this.f89899c.add(new b<>(unicastSubjectW1, interfaceC0733c));
        return unicastSubjectW1;
    }

    @MainThread
    protected void i(@NonNull q<VS> qVar, @NonNull d<V, VS> dVar) {
        if (this.f89898b) {
            throw new IllegalStateException("subscribeViewState() method is only allowed to be called once");
        }
        this.f89898b = true;
        if (qVar == null) {
            throw new NullPointerException("ViewState Observable is null");
        }
        if (dVar == null) {
            throw new NullPointerException("ViewStateBinder is null");
        }
        this.f89904h = dVar;
        this.f89902f = (io.reactivex.disposables.b) qVar.S0(new t4.b(this.f89897a));
    }

    protected void k() {
    }

    @CallSuper
    @Deprecated
    public void f(boolean z11) {
    }
}
