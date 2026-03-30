package io.reactivex.disposables;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.g;
import java.util.ArrayList;

/* JADX INFO: compiled from: CompositeDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements b, ef0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    g<b> f78855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f78856b;

    @Override // ef0.a
    public boolean a(b bVar) {
        if (!b(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // ef0.a
    public boolean b(b bVar) {
        ff0.a.e(bVar, "disposables is null");
        if (this.f78856b) {
            return false;
        }
        synchronized (this) {
            if (this.f78856b) {
                return false;
            }
            g<b> gVar = this.f78855a;
            if (gVar != null && gVar.e(bVar)) {
                return true;
            }
            return false;
        }
    }

    @Override // ef0.a
    public boolean c(b bVar) {
        ff0.a.e(bVar, "disposable is null");
        if (!this.f78856b) {
            synchronized (this) {
                if (!this.f78856b) {
                    g<b> gVar = this.f78855a;
                    if (gVar == null) {
                        gVar = new g<>();
                        this.f78855a = gVar;
                    }
                    gVar.a(bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    public boolean d(b... bVarArr) {
        ff0.a.e(bVarArr, "disposables is null");
        if (!this.f78856b) {
            synchronized (this) {
                if (!this.f78856b) {
                    g<b> gVar = this.f78855a;
                    if (gVar == null) {
                        gVar = new g<>(bVarArr.length + 1);
                        this.f78855a = gVar;
                    }
                    for (b bVar : bVarArr) {
                        ff0.a.e(bVar, "A Disposable in the disposables array is null");
                        gVar.a(bVar);
                    }
                    return true;
                }
            }
        }
        for (b bVar2 : bVarArr) {
            bVar2.dispose();
        }
        return false;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.f78856b) {
            return;
        }
        synchronized (this) {
            if (this.f78856b) {
                return;
            }
            this.f78856b = true;
            g<b> gVar = this.f78855a;
            this.f78855a = null;
            f(gVar);
        }
    }

    public void e() {
        if (this.f78856b) {
            return;
        }
        synchronized (this) {
            if (this.f78856b) {
                return;
            }
            g<b> gVar = this.f78855a;
            this.f78855a = null;
            f(gVar);
        }
    }

    void f(g<b> gVar) {
        if (gVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : gVar.b()) {
            if (obj instanceof b) {
                try {
                    ((b) obj).dispose();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.e((Throwable) arrayList.get(0));
        }
    }

    public int g() {
        if (this.f78856b) {
            return 0;
        }
        synchronized (this) {
            if (this.f78856b) {
                return 0;
            }
            g<b> gVar = this.f78855a;
            return gVar != null ? gVar.g() : 0;
        }
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f78856b;
    }
}
