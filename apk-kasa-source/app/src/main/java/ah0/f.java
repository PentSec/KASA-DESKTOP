package ah0;

import java.util.Iterator;
import zg0.y;

/* JADX INFO: compiled from: EmptyIterator.java */
/* JADX INFO: loaded from: classes8.dex */
public class f<E> extends a<E> implements y<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Iterator f446b;

    static {
        f fVar = new f();
        f445a = fVar;
        f446b = fVar;
    }

    protected f() {
    }

    public static <E> Iterator<E> a() {
        return f446b;
    }

    public static <E> y<E> b() {
        return f445a;
    }

    @Override // ah0.a
    public /* bridge */ /* synthetic */ boolean hasNext() {
        return super.hasNext();
    }

    @Override // ah0.a
    public /* bridge */ /* synthetic */ Object next() {
        return super.next();
    }

    @Override // ah0.a
    public /* bridge */ /* synthetic */ void remove() {
        super.remove();
    }
}
