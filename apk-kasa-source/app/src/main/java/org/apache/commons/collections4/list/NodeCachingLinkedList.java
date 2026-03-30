package org.apache.commons.collections4.list;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import org.apache.commons.collections4.list.a;

/* JADX INFO: loaded from: classes8.dex */
public class NodeCachingLinkedList<E> extends a<E> implements Serializable {
    private static final int DEFAULT_MAXIMUM_CACHE_SIZE = 20;
    private static final long serialVersionUID = 6897789178562232073L;
    private transient int cacheSize;
    private transient a.d<E> firstCachedNode;
    private int maximumCacheSize;

    public NodeCachingLinkedList() {
        this(20);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        doReadObject(objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        doWriteObject(objectOutputStream);
    }

    protected void addNodeToCache(a.d<E> dVar) {
        if (isCacheFull()) {
            return;
        }
        a.d<E> dVar2 = this.firstCachedNode;
        dVar.f84376a = null;
        dVar.f84377b = dVar2;
        dVar.b(null);
        this.firstCachedNode = dVar;
        this.cacheSize++;
    }

    @Override // org.apache.commons.collections4.list.a
    protected a.d<E> createNode(E e11) {
        a.d<E> nodeFromCache = getNodeFromCache();
        if (nodeFromCache == null) {
            return super.createNode(e11);
        }
        nodeFromCache.b(e11);
        return nodeFromCache;
    }

    protected int getMaximumCacheSize() {
        return this.maximumCacheSize;
    }

    protected a.d<E> getNodeFromCache() {
        int i11 = this.cacheSize;
        if (i11 == 0) {
            return null;
        }
        a.d<E> dVar = this.firstCachedNode;
        this.firstCachedNode = dVar.f84377b;
        dVar.f84377b = null;
        this.cacheSize = i11 - 1;
        return dVar;
    }

    protected boolean isCacheFull() {
        return this.cacheSize >= this.maximumCacheSize;
    }

    @Override // org.apache.commons.collections4.list.a
    protected void removeAllNodes() {
        int iMin = Math.min(this.size, this.maximumCacheSize - this.cacheSize);
        a.d<E> dVar = this.header.f84377b;
        int i11 = 0;
        while (i11 < iMin) {
            a.d<E> dVar2 = dVar.f84377b;
            addNodeToCache(dVar);
            i11++;
            dVar = dVar2;
        }
        super.removeAllNodes();
    }

    @Override // org.apache.commons.collections4.list.a
    protected void removeNode(a.d<E> dVar) {
        super.removeNode(dVar);
        addNodeToCache(dVar);
    }

    protected void setMaximumCacheSize(int i11) {
        this.maximumCacheSize = i11;
        shrinkCacheToMaximumSize();
    }

    protected void shrinkCacheToMaximumSize() {
        while (this.cacheSize > this.maximumCacheSize) {
            getNodeFromCache();
        }
    }

    public NodeCachingLinkedList(Collection<? extends E> collection) {
        super(collection);
        this.maximumCacheSize = 20;
    }

    public NodeCachingLinkedList(int i11) {
        this.maximumCacheSize = i11;
        init();
    }
}
