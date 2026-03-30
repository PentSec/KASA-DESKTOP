package androidx.room;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.InvalidationTracker;
import df0.a;
import df0.l;
import io.reactivex.BackpressureStrategy;
import io.reactivex.disposables.c;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import ze0.a0;
import ze0.h;
import ze0.i;
import ze0.j;
import ze0.m;
import ze0.o;
import ze0.q;
import ze0.r;
import ze0.s;
import ze0.w;
import ze0.x;
import ze0.y;

/* JADX INFO: loaded from: classes.dex */
public class RxRoom {
    public static final Object NOTHING = new Object();

    @Deprecated
    public RxRoom() {
    }

    public static h<Object> createFlowable(final RoomDatabase roomDatabase, final String... strArr) {
        return h.e(new j<Object>() { // from class: androidx.room.RxRoom.1
            @Override // ze0.j
            public void subscribe(final i<Object> iVar) throws Exception {
                final InvalidationTracker.Observer observer = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.RxRoom.1.1
                    @Override // androidx.room.InvalidationTracker.Observer
                    public void onInvalidated(@NonNull Set<String> set) {
                        if (iVar.isCancelled()) {
                            return;
                        }
                        iVar.onNext(RxRoom.NOTHING);
                    }
                };
                if (!iVar.isCancelled()) {
                    roomDatabase.getInvalidationTracker().addObserver(observer);
                    iVar.setDisposable(c.c(new a() { // from class: androidx.room.RxRoom.1.2
                        @Override // df0.a
                        public void run() throws Exception {
                            roomDatabase.getInvalidationTracker().removeObserver(observer);
                        }
                    }));
                }
                if (iVar.isCancelled()) {
                    return;
                }
                iVar.onNext(RxRoom.NOTHING);
            }
        }, BackpressureStrategy.LATEST);
    }

    public static q<Object> createObservable(final RoomDatabase roomDatabase, final String... strArr) {
        return q.o(new s<Object>() { // from class: androidx.room.RxRoom.3
            @Override // ze0.s
            public void subscribe(final r<Object> rVar) throws Exception {
                final InvalidationTracker.Observer observer = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.RxRoom.3.1
                    @Override // androidx.room.InvalidationTracker.Observer
                    public void onInvalidated(@NonNull Set<String> set) {
                        rVar.onNext(RxRoom.NOTHING);
                    }
                };
                roomDatabase.getInvalidationTracker().addObserver(observer);
                rVar.setDisposable(c.c(new a() { // from class: androidx.room.RxRoom.3.2
                    @Override // df0.a
                    public void run() throws Exception {
                        roomDatabase.getInvalidationTracker().removeObserver(observer);
                    }
                }));
                rVar.onNext(RxRoom.NOTHING);
            }
        });
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static <T> x<T> createSingle(final Callable<T> callable) {
        return x.f(new a0<T>() { // from class: androidx.room.RxRoom.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // ze0.a0
            public void subscribe(y<T> yVar) throws Exception {
                try {
                    yVar.onSuccess(callable.call());
                } catch (EmptyResultSetException e11) {
                    yVar.tryOnError(e11);
                }
            }
        });
    }

    private static Executor getExecutor(RoomDatabase roomDatabase, boolean z11) {
        return z11 ? roomDatabase.getTransactionExecutor() : roomDatabase.getQueryExecutor();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static <T> h<T> createFlowable(RoomDatabase roomDatabase, String[] strArr, Callable<T> callable) {
        return createFlowable(roomDatabase, false, strArr, callable);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static <T> q<T> createObservable(RoomDatabase roomDatabase, String[] strArr, Callable<T> callable) {
        return createObservable(roomDatabase, false, strArr, callable);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static <T> h<T> createFlowable(RoomDatabase roomDatabase, boolean z11, String[] strArr, Callable<T> callable) {
        w wVarB = jf0.a.b(getExecutor(roomDatabase, z11));
        final m mVarH = m.h(callable);
        return (h<T>) createFlowable(roomDatabase, strArr).J(wVarB).M(wVarB).v(wVarB).r(new l<Object, o<T>>() { // from class: androidx.room.RxRoom.2
            @Override // df0.l
            public o<T> apply(Object obj) throws Exception {
                return mVarH;
            }
        });
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static <T> q<T> createObservable(RoomDatabase roomDatabase, boolean z11, String[] strArr, Callable<T> callable) {
        w wVarB = jf0.a.b(getExecutor(roomDatabase, z11));
        final m mVarH = m.h(callable);
        return (q<T>) createObservable(roomDatabase, strArr).R0(wVarB).k1(wVarB).o0(wVarB).W(new l<Object, o<T>>() { // from class: androidx.room.RxRoom.4
            @Override // df0.l
            public o<T> apply(Object obj) throws Exception {
                return mVarH;
            }
        });
    }
}
