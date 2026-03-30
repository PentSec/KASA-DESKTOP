package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* JADX INFO: compiled from: ErrorRequestCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements RequestCoordinator, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final RequestCoordinator f3186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile d f3187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile d f3188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("requestLock")
    private RequestCoordinator.RequestState f3189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("requestLock")
    private RequestCoordinator.RequestState f3190f;

    public b(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f3189e = requestState;
        this.f3190f = requestState;
        this.f3185a = obj;
        this.f3186b = requestCoordinator;
    }

    @GuardedBy("requestLock")
    private boolean j(d dVar) {
        return dVar.equals(this.f3187c) || (this.f3189e == RequestCoordinator.RequestState.FAILED && dVar.equals(this.f3188d));
    }

    @GuardedBy("requestLock")
    private boolean k() {
        RequestCoordinator requestCoordinator = this.f3186b;
        return requestCoordinator == null || requestCoordinator.i(this);
    }

    @GuardedBy("requestLock")
    private boolean l() {
        RequestCoordinator requestCoordinator = this.f3186b;
        return requestCoordinator == null || requestCoordinator.c(this);
    }

    @GuardedBy("requestLock")
    private boolean m() {
        RequestCoordinator requestCoordinator = this.f3186b;
        return requestCoordinator == null || requestCoordinator.d(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.d
    public boolean a() {
        boolean z11;
        synchronized (this.f3185a) {
            z11 = this.f3187c.a() || this.f3188d.a();
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void b(d dVar) {
        synchronized (this.f3185a) {
            if (dVar.equals(this.f3187c)) {
                this.f3189e = RequestCoordinator.RequestState.SUCCESS;
            } else if (dVar.equals(this.f3188d)) {
                this.f3190f = RequestCoordinator.RequestState.SUCCESS;
            }
            RequestCoordinator requestCoordinator = this.f3186b;
            if (requestCoordinator != null) {
                requestCoordinator.b(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean c(d dVar) {
        boolean z11;
        synchronized (this.f3185a) {
            z11 = l() && j(dVar);
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f3185a) {
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f3189e = requestState;
            this.f3187c.clear();
            if (this.f3190f != requestState) {
                this.f3190f = requestState;
                this.f3188d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean d(d dVar) {
        boolean z11;
        synchronized (this.f3185a) {
            z11 = m() && j(dVar);
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public boolean e() {
        boolean z11;
        synchronized (this.f3185a) {
            RequestCoordinator.RequestState requestState = this.f3189e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
            z11 = requestState == requestState2 && this.f3190f == requestState2;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public boolean f(d dVar) {
        if (!(dVar instanceof b)) {
            return false;
        }
        b bVar = (b) dVar;
        return this.f3187c.f(bVar.f3187c) && this.f3188d.f(bVar.f3188d);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void g(d dVar) {
        synchronized (this.f3185a) {
            if (dVar.equals(this.f3188d)) {
                this.f3190f = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f3186b;
                if (requestCoordinator != null) {
                    requestCoordinator.g(this);
                }
                return;
            }
            this.f3189e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator.RequestState requestState = this.f3190f;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f3190f = requestState2;
                this.f3188d.h();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f3185a) {
            RequestCoordinator requestCoordinator = this.f3186b;
            root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
        }
        return root;
    }

    @Override // com.bumptech.glide.request.d
    public void h() {
        synchronized (this.f3185a) {
            RequestCoordinator.RequestState requestState = this.f3189e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f3189e = requestState2;
                this.f3187c.h();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean i(d dVar) {
        boolean z11;
        synchronized (this.f3185a) {
            z11 = k() && j(dVar);
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public boolean isComplete() {
        boolean z11;
        synchronized (this.f3185a) {
            RequestCoordinator.RequestState requestState = this.f3189e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
            z11 = requestState == requestState2 || this.f3190f == requestState2;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f3185a) {
            RequestCoordinator.RequestState requestState = this.f3189e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            z11 = requestState == requestState2 || this.f3190f == requestState2;
        }
        return z11;
    }

    public void n(d dVar, d dVar2) {
        this.f3187c = dVar;
        this.f3188d = dVar2;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.f3185a) {
            RequestCoordinator.RequestState requestState = this.f3189e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState == requestState2) {
                this.f3189e = RequestCoordinator.RequestState.PAUSED;
                this.f3187c.pause();
            }
            if (this.f3190f == requestState2) {
                this.f3190f = RequestCoordinator.RequestState.PAUSED;
                this.f3188d.pause();
            }
        }
    }
}
