package io.reactivex.disposables;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;

/* JADX INFO: compiled from: Disposables.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public static b a() {
        return EmptyDisposable.INSTANCE;
    }

    public static b b() {
        return d(Functions.f78860b);
    }

    public static b c(df0.a aVar) {
        ff0.a.e(aVar, "run is null");
        return new ActionDisposable(aVar);
    }

    public static b d(Runnable runnable) {
        ff0.a.e(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }
}
