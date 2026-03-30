package org.apache.commons.collections4.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import org.apache.commons.collections4.map.a;
import org.apache.commons.collections4.map.c;

/* JADX INFO: loaded from: classes8.dex */
public class LRUMap<K, V> extends c<K, V> implements Serializable, Cloneable {
    protected static final int DEFAULT_MAX_SIZE = 100;
    private static final long serialVersionUID = -612114643488955218L;
    private transient int maxSize;
    private boolean scanUntilRemovable;

    public LRUMap() {
        this(100, 0.75f, false);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        doReadObject(objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        doWriteObject(objectOutputStream);
    }

    @Override // org.apache.commons.collections4.map.a
    protected void addMapping(int i11, int i12, K k11, V v11) {
        boolean zRemoveLRU;
        if (!isFull()) {
            super.addMapping(i11, i12, k11, v11);
            return;
        }
        c.C0647c<K, V> c0647c = this.header.f84451f;
        if (this.scanUntilRemovable) {
            while (c0647c != this.header && c0647c != null) {
                if (removeLRU(c0647c)) {
                    zRemoveLRU = true;
                    break;
                }
                c0647c = c0647c.f84451f;
            }
            zRemoveLRU = false;
            if (c0647c == null) {
                throw new IllegalStateException("Entry.after=null, header.after" + this.header.f84451f + " header.before" + this.header.f84450e + " key=" + k11 + " value=" + v11 + " size=" + this.size + " maxSize=" + this.maxSize + " Please check that your keys are immutable, and that you have used synchronization properly. If so, then please report this to dev@commons.apache.org as a bug.");
            }
        } else {
            zRemoveLRU = removeLRU(c0647c);
        }
        c.C0647c<K, V> c0647c2 = c0647c;
        if (!zRemoveLRU) {
            super.addMapping(i11, i12, k11, v11);
            return;
        }
        if (c0647c2 != null) {
            reuseMapping(c0647c2, i11, i12, k11, v11);
            return;
        }
        throw new IllegalStateException("reuse=null, header.after=" + this.header.f84451f + " header.before" + this.header.f84450e + " key=" + k11 + " value=" + v11 + " size=" + this.size + " maxSize=" + this.maxSize + " Please check that your keys are immutable, and that you have used synchronization properly. If so, then please report this to dev@commons.apache.org as a bug.");
    }

    @Override // org.apache.commons.collections4.map.a
    protected void doReadObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.maxSize = objectInputStream.readInt();
        super.doReadObject(objectInputStream);
    }

    @Override // org.apache.commons.collections4.map.a
    protected void doWriteObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.maxSize);
        super.doWriteObject(objectOutputStream);
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        return get(obj, true);
    }

    public boolean isFull() {
        return this.size >= this.maxSize;
    }

    public boolean isScanUntilRemovable() {
        return this.scanUntilRemovable;
    }

    public int maxSize() {
        return this.maxSize;
    }

    protected void moveToMRU(c.C0647c<K, V> c0647c) {
        c.C0647c<K, V> c0647c2 = c0647c.f84451f;
        c.C0647c<K, V> c0647c3 = this.header;
        if (c0647c2 == c0647c3) {
            if (c0647c == c0647c3) {
                throw new IllegalStateException("Can't move header to MRU (please report this to dev@commons.apache.org)");
            }
            return;
        }
        this.modCount++;
        c.C0647c<K, V> c0647c4 = c0647c.f84450e;
        if (c0647c4 == null) {
            throw new IllegalStateException("Entry.before is null. Please check that your keys are immutable, and that you have used synchronization properly. If so, then please report this to dev@commons.apache.org as a bug.");
        }
        c0647c4.f84451f = c0647c2;
        c0647c.f84451f.f84450e = c0647c4;
        c0647c.f84451f = c0647c3;
        c0647c.f84450e = c0647c3.f84450e;
        c0647c3.f84450e.f84451f = c0647c;
        c0647c3.f84450e = c0647c;
    }

    protected boolean removeLRU(c.C0647c<K, V> c0647c) {
        return true;
    }

    protected void reuseMapping(c.C0647c<K, V> c0647c, int i11, int i12, K k11, V v11) {
        try {
            int iHashIndex = hashIndex(c0647c.f84440b, this.data.length);
            a.c<K, V> cVar = this.data[iHashIndex];
            a.c<K, V> cVar2 = null;
            while (cVar != c0647c && cVar != null) {
                cVar2 = cVar;
                cVar = cVar.f84439a;
            }
            if (cVar != null) {
                this.modCount++;
                removeEntry(c0647c, iHashIndex, cVar2);
                reuseEntry(c0647c, i11, i12, k11, v11);
                addEntry(c0647c, i11);
                return;
            }
            throw new IllegalStateException("Entry.next=null, data[removeIndex]=" + this.data[iHashIndex] + " previous=" + cVar2 + " key=" + k11 + " value=" + v11 + " size=" + this.size + " maxSize=" + this.maxSize + " Please check that your keys are immutable, and that you have used synchronization properly. If so, then please report this to dev@commons.apache.org as a bug.");
        } catch (NullPointerException unused) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NPE, entry=");
            sb2.append(c0647c);
            sb2.append(" entryIsHeader=");
            sb2.append(c0647c == this.header);
            sb2.append(" key=");
            sb2.append(k11);
            sb2.append(" value=");
            sb2.append(v11);
            sb2.append(" size=");
            sb2.append(this.size);
            sb2.append(" maxSize=");
            sb2.append(this.maxSize);
            sb2.append(" Please check that your keys are immutable, and that you have used synchronization properly. If so, then please report this to dev@commons.apache.org as a bug.");
            throw new IllegalStateException(sb2.toString());
        }
    }

    @Override // org.apache.commons.collections4.map.a
    protected void updateEntry(a.c<K, V> cVar, V v11) {
        moveToMRU((c.C0647c) cVar);
        cVar.setValue(v11);
    }

    public LRUMap(int i11) {
        this(i11, 0.75f);
    }

    public V get(Object obj, boolean z11) {
        c.C0647c<K, V> entry = getEntry(obj);
        if (entry == null) {
            return null;
        }
        if (z11) {
            moveToMRU(entry);
        }
        return entry.getValue();
    }

    public LRUMap(int i11, int i12) {
        this(i11, i12, 0.75f);
    }

    @Override // org.apache.commons.collections4.map.a, java.util.AbstractMap
    public LRUMap<K, V> clone() {
        return (LRUMap) super.clone();
    }

    public LRUMap(int i11, boolean z11) {
        this(i11, 0.75f, z11);
    }

    public LRUMap(int i11, float f11) {
        this(i11, f11, false);
    }

    public LRUMap(int i11, int i12, float f11) {
        this(i11, i12, f11, false);
    }

    public LRUMap(int i11, float f11, boolean z11) {
        this(i11, i11, f11, z11);
    }

    public LRUMap(int i11, int i12, float f11, boolean z11) {
        super(i12, f11);
        if (i11 < 1) {
            throw new IllegalArgumentException("LRUMap max size must be greater than 0");
        }
        if (i12 <= i11) {
            this.maxSize = i11;
            this.scanUntilRemovable = z11;
            return;
        }
        throw new IllegalArgumentException("LRUMap initial size must not be greather than max size");
    }

    public LRUMap(Map<? extends K, ? extends V> map) {
        this((Map) map, false);
    }

    public LRUMap(Map<? extends K, ? extends V> map, boolean z11) {
        this(map.size(), 0.75f, z11);
        putAll(map);
    }
}
