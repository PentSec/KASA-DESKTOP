package gf0;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ScalarCallable.java */
/* JADX INFO: loaded from: classes.dex */
public interface g<T> extends Callable<T> {
    @Override // java.util.concurrent.Callable
    T call();
}
