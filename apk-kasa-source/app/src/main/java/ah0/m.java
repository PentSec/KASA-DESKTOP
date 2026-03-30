package ah0;

import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: compiled from: IteratorEnumeration.java */
/* JADX INFO: loaded from: classes8.dex */
public class m<E> implements Enumeration<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<? extends E> f460a;

    public m(Iterator<? extends E> it) {
        this.f460a = it;
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f460a.hasNext();
    }

    @Override // java.util.Enumeration
    public E nextElement() {
        return this.f460a.next();
    }
}
