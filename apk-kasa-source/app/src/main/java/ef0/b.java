package ef0;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: ListCompositeDisposable.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements io.reactivex.disposables.b, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<io.reactivex.disposables.b> f75171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f75172b;

    @Override // ef0.a
    public boolean a(io.reactivex.disposables.b bVar) {
        if (!b(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // ef0.a
    public boolean b(io.reactivex.disposables.b bVar) {
        ff0.a.e(bVar, "Disposable item is null");
        if (this.f75172b) {
            return false;
        }
        synchronized (this) {
            if (this.f75172b) {
                return false;
            }
            List<io.reactivex.disposables.b> list = this.f75171a;
            if (list != null && list.remove(bVar)) {
                return true;
            }
            return false;
        }
    }

    @Override // ef0.a
    public boolean c(io.reactivex.disposables.b bVar) {
        ff0.a.e(bVar, "d is null");
        if (!this.f75172b) {
            synchronized (this) {
                if (!this.f75172b) {
                    List linkedList = this.f75171a;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.f75171a = linkedList;
                    }
                    linkedList.add(bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    void d(List<io.reactivex.disposables.b> list) {
        if (list == null) {
            return;
        }
        Iterator<io.reactivex.disposables.b> it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().dispose();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th2);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.e((Throwable) arrayList.get(0));
        }
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.f75172b) {
            return;
        }
        synchronized (this) {
            if (this.f75172b) {
                return;
            }
            this.f75172b = true;
            List<io.reactivex.disposables.b> list = this.f75171a;
            this.f75171a = null;
            d(list);
        }
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f75172b;
    }
}
