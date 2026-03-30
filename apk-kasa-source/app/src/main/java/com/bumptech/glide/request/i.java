package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* JADX INFO: compiled from: ThumbnailRequestCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements RequestCoordinator, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final RequestCoordinator f3202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile d f3204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile d f3205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("requestLock")
    private RequestCoordinator.RequestState f3206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("requestLock")
    private RequestCoordinator.RequestState f3207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("requestLock")
    private boolean f3208g;

    public i(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f3206e = requestState;
        this.f3207f = requestState;
        this.f3203b = obj;
        this.f3202a = requestCoordinator;
    }

    @GuardedBy("requestLock")
    private boolean j() {
        RequestCoordinator requestCoordinator = this.f3202a;
        return requestCoordinator == null || requestCoordinator.i(this);
    }

    @GuardedBy("requestLock")
    private boolean k() {
        RequestCoordinator requestCoordinator = this.f3202a;
        return requestCoordinator == null || requestCoordinator.c(this);
    }

    @GuardedBy("requestLock")
    private boolean l() {
        RequestCoordinator requestCoordinator = this.f3202a;
        return requestCoordinator == null || requestCoordinator.d(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.d
    public boolean a() {
        boolean z11;
        synchronized (this.f3203b) {
            z11 = this.f3205d.a() || this.f3204c.a();
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void b(d dVar) {
        synchronized (this.f3203b) {
            if (dVar.equals(this.f3205d)) {
                this.f3207f = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.f3206e = RequestCoordinator.RequestState.SUCCESS;
            RequestCoordinator requestCoordinator = this.f3202a;
            if (requestCoordinator != null) {
                requestCoordinator.b(this);
            }
            if (!this.f3207f.isComplete()) {
                this.f3205d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean c(d dVar) {
        boolean z11;
        synchronized (this.f3203b) {
            z11 = k() && dVar.equals(this.f3204c) && !a();
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f3203b) {
            this.f3208g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f3206e = requestState;
            this.f3207f = requestState;
            this.f3205d.clear();
            this.f3204c.clear();
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean d(d dVar) {
        boolean z11;
        synchronized (this.f3203b) {
            z11 = l() && (dVar.equals(this.f3204c) || this.f3206e != RequestCoordinator.RequestState.SUCCESS);
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public boolean e() {
        boolean z11;
        synchronized (this.f3203b) {
            z11 = this.f3206e == RequestCoordinator.RequestState.CLEARED;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public boolean f(d dVar) {
        if (!(dVar instanceof i)) {
            return false;
        }
        i iVar = (i) dVar;
        if (this.f3204c == null) {
            if (iVar.f3204c != null) {
                return false;
            }
        } else if (!this.f3204c.f(iVar.f3204c)) {
            return false;
        }
        if (this.f3205d == null) {
            if (iVar.f3205d != null) {
                return false;
            }
        } else if (!this.f3205d.f(iVar.f3205d)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void g(d dVar) {
        synchronized (this.f3203b) {
            if (!dVar.equals(this.f3204c)) {
                this.f3207f = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.f3206e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.f3202a;
            if (requestCoordinator != null) {
                requestCoordinator.g(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f3203b) {
            RequestCoordinator requestCoordinator = this.f3202a;
            root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
        }
        return root;
    }

    @Override // com.bumptech.glide.request.d
    public void h() {
        synchronized (this.f3203b) {
            this.f3208g = true;
            try {
                if (this.f3206e != RequestCoordinator.RequestState.SUCCESS) {
                    RequestCoordinator.RequestState requestState = this.f3207f;
                    RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState != requestState2) {
                        this.f3207f = requestState2;
                        this.f3205d.h();
                    }
                }
                if (this.f3208g) {
                    RequestCoordinator.RequestState requestState3 = this.f3206e;
                    RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState3 != requestState4) {
                        this.f3206e = requestState4;
                        this.f3204c.h();
                    }
                }
            } finally {
                this.f3208g = false;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean i(d dVar) {
        boolean z11;
        synchronized (this.f3203b) {
            z11 = j() && dVar.equals(this.f3204c) && this.f3206e != RequestCoordinator.RequestState.PAUSED;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public boolean isComplete() {
        boolean z11;
        synchronized (this.f3203b) {
            z11 = this.f3206e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f3203b) {
            z11 = this.f3206e == RequestCoordinator.RequestState.RUNNING;
        }
        return z11;
    }

    public void m(d dVar, d dVar2) {
        this.f3204c = dVar;
        this.f3205d = dVar2;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.f3203b) {
            if (!this.f3207f.isComplete()) {
                this.f3207f = RequestCoordinator.RequestState.PAUSED;
                this.f3205d.pause();
            }
            if (!this.f3206e.isComplete()) {
                this.f3206e = RequestCoordinator.RequestState.PAUSED;
                this.f3204c.pause();
            }
        }
    }
}
