package org.simpleframework.xml.util;

import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.simpleframework.xml.util.Match;

/* JADX INFO: loaded from: classes8.dex */
public class Resolver<M extends Match> extends AbstractSet<M> {
    protected final Resolver<M>.Stack stack = new Stack();
    protected final Resolver<M>.Cache cache = new Cache();

    private class Cache extends LimitedCache<List<M>> {
        public Cache() {
            super(1024);
        }
    }

    private class Stack extends LinkedList<M> {

        private class Sequence implements Iterator<M> {
            private int cursor;

            public Sequence() {
                this.cursor = Stack.this.size();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.cursor > 0;
            }

            @Override // java.util.Iterator
            public void remove() {
                Stack.this.purge(this.cursor);
            }

            @Override // java.util.Iterator
            public M next() {
                if (!hasNext()) {
                    return null;
                }
                Stack stack = Stack.this;
                int i11 = this.cursor - 1;
                this.cursor = i11;
                return (M) stack.get(i11);
            }
        }

        private Stack() {
        }

        public void purge(int i11) {
            Resolver.this.cache.clear();
            remove(i11);
        }

        public Iterator<M> sequence() {
            return new Sequence();
        }

        @Override // java.util.LinkedList, java.util.Deque
        public void push(M m11) {
            Resolver.this.cache.clear();
            addFirst(m11);
        }
    }

    private boolean match(char[] cArr, char[] cArr2) {
        return match(cArr, 0, cArr2, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.cache.clear();
        this.stack.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<M> iterator() {
        return this.stack.sequence();
    }

    public boolean remove(M m11) {
        this.cache.clear();
        return this.stack.remove(m11);
    }

    public M resolve(String str) {
        List<M> listResolveAll = (List) this.cache.get(str);
        if (listResolveAll == null) {
            listResolveAll = resolveAll(str);
        }
        if (listResolveAll.isEmpty()) {
            return null;
        }
        return listResolveAll.get(0);
    }

    public List<M> resolveAll(String str) {
        List<M> list = (List) this.cache.get(str);
        if (list != null) {
            return list;
        }
        char[] charArray = str.toCharArray();
        if (charArray == null) {
            return null;
        }
        return resolveAll(str, charArray);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.stack.size();
    }

    private boolean match(char[] cArr, int i11, char[] cArr2, int i12) {
        while (i12 < cArr2.length && i11 < cArr.length) {
            if (cArr2[i12] == '*') {
                do {
                    char c11 = cArr2[i12];
                    if (c11 == '*') {
                        i12++;
                    } else {
                        if (c11 == '?' && (i12 = i12 + 1) >= cArr2.length) {
                            return true;
                        }
                        while (i11 < cArr.length) {
                            char c12 = cArr[i11];
                            char c13 = cArr2[i12];
                            if (c12 == c13 || c13 == '?') {
                                if (cArr2[i12 - 1] == '?') {
                                    break;
                                }
                                if (match(cArr, i11, cArr2, i12)) {
                                    return true;
                                }
                            }
                            i11++;
                        }
                        if (cArr.length == i11) {
                            return false;
                        }
                    }
                } while (i12 < cArr2.length);
                return true;
            }
            int i13 = i11 + 1;
            int i14 = i12 + 1;
            if (cArr[i11] != cArr2[i12] && cArr2[i14 - 1] != '?') {
                return false;
            }
            i11 = i13;
            i12 = i14;
        }
        if (cArr2.length == i12) {
            return cArr.length == i11;
        }
        while (cArr2[i12] == '*') {
            i12++;
            if (i12 >= cArr2.length) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(M m11) {
        this.stack.push((Match) m11);
        return true;
    }

    private List<M> resolveAll(String str, char[] cArr) {
        ArrayList arrayList = new ArrayList();
        for (M m11 : this.stack) {
            if (match(cArr, m11.getPattern().toCharArray())) {
                this.cache.put(str, arrayList);
                arrayList.add(m11);
            }
        }
        return arrayList;
    }
}
