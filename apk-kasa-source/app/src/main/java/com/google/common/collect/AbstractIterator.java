package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractIterator<T> extends g1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private State f7312a = State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f7313b;

    private enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7315a;

        static {
            int[] iArr = new int[State.values().length];
            f7315a = iArr;
            try {
                iArr[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7315a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    protected AbstractIterator() {
    }

    private boolean c() {
        this.f7312a = State.FAILED;
        this.f7313b = a();
        if (this.f7312a == State.DONE) {
            return false;
        }
        this.f7312a = State.READY;
        return true;
    }

    protected abstract T a();

    protected final T b() {
        this.f7312a = State.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        com.google.common.base.l.w(this.f7312a != State.FAILED);
        int i11 = a.f7315a[this.f7312a.ordinal()];
        if (i11 == 1) {
            return false;
        }
        if (i11 != 2) {
            return c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f7312a = State.NOT_READY;
        T t11 = (T) k0.a(this.f7313b);
        this.f7313b = null;
        return t11;
    }
}
