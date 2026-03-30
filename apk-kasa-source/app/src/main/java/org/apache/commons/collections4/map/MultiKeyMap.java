package org.apache.commons.collections4.map;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.collections4.keyvalue.MultiKey;
import org.apache.commons.collections4.map.a;
import zg0.p;

/* JADX INFO: loaded from: classes8.dex */
public class MultiKeyMap<K, V> extends d<MultiKey<? extends K>, V> implements Serializable, Cloneable {
    private static final long serialVersionUID = -1788199231038721040L;

    public MultiKeyMap() {
        this(new HashedMap());
    }

    public static <K, V> MultiKeyMap<K, V> multiKeyMap(a<MultiKey<? extends K>, V> aVar) {
        if (aVar == null) {
            throw new NullPointerException("Map must not be null");
        }
        if (aVar.size() <= 0) {
            return new MultiKeyMap<>(aVar);
        }
        throw new IllegalArgumentException("Map must be empty");
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.map = (Map) objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.map);
    }

    protected void checkKey(MultiKey<?> multiKey) {
        if (multiKey == null) {
            throw new NullPointerException("Key must not be null");
        }
    }

    public boolean containsKey(Object obj, Object obj2) {
        int iHash = hash(obj, obj2);
        for (a.c<K, V> cVar = decorated().data[decorated().hashIndex(iHash, decorated().data.length)]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, obj, obj2)) {
                return true;
            }
        }
        return false;
    }

    public V get(Object obj, Object obj2) {
        int iHash = hash(obj, obj2);
        for (a.c<K, V> cVar = decorated().data[decorated().hashIndex(iHash, decorated().data.length)]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, obj, obj2)) {
                return cVar.getValue();
            }
        }
        return null;
    }

    protected int hash(Object obj, Object obj2) {
        int iHashCode = obj != null ? 0 ^ obj.hashCode() : 0;
        if (obj2 != null) {
            iHashCode ^= obj2.hashCode();
        }
        int i11 = iHashCode + (~(iHashCode << 9));
        int i12 = (i11 >>> 14) ^ i11;
        int i13 = i12 + (i12 << 4);
        return i13 ^ (i13 >>> 10);
    }

    protected boolean isEqualKey(a.c<MultiKey<? extends K>, V> cVar, Object obj, Object obj2) {
        MultiKey<? extends K> key = cVar.getKey();
        if (key.size() != 2) {
            return false;
        }
        if (obj == key.getKey(0) || (obj != null && obj.equals(key.getKey(0)))) {
            return obj2 == key.getKey(1) || (obj2 != null && obj2.equals(key.getKey(1)));
        }
        return false;
    }

    @Override // org.apache.commons.collections4.map.b, zg0.j
    public p<MultiKey<? extends K>, V> mapIterator() {
        return decorated().mapIterator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public void putAll(Map<? extends MultiKey<? extends K>, ? extends V> map) {
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            checkKey((MultiKey) it.next());
        }
        super.putAll(map);
    }

    public boolean removeAll(Object obj) {
        p<MultiKey<? extends K>, V> pVarMapIterator = mapIterator();
        boolean z11 = false;
        while (pVarMapIterator.hasNext()) {
            MultiKey<? extends K> next = pVarMapIterator.next();
            if (next.size() >= 1) {
                if (obj == null) {
                    if (next.getKey(0) == null) {
                        pVarMapIterator.remove();
                        z11 = true;
                    }
                } else if (obj.equals(next.getKey(0))) {
                    pVarMapIterator.remove();
                    z11 = true;
                }
            }
        }
        return z11;
    }

    public V removeMultiKey(Object obj, Object obj2) {
        int iHash = hash(obj, obj2);
        int iHashIndex = decorated().hashIndex(iHash, decorated().data.length);
        a.c<K, V> cVar = null;
        for (a.c<K, V> cVar2 = decorated().data[iHashIndex]; cVar2 != null; cVar2 = cVar2.f84439a) {
            if (cVar2.f84440b == iHash && isEqualKey(cVar2, obj, obj2)) {
                V value = cVar2.getValue();
                decorated().removeMapping(cVar2, iHashIndex, cVar);
                return value;
            }
            cVar = cVar2;
        }
        return null;
    }

    protected MultiKeyMap(a<MultiKey<? extends K>, V> aVar) {
        super(aVar);
        this.map = aVar;
    }

    public MultiKeyMap<K, V> clone() {
        try {
            return (MultiKeyMap) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.map.d
    public a<MultiKey<? extends K>, V> decorated() {
        return (a) super.decorated();
    }

    public V put(K k11, K k12, V v11) {
        int iHash = hash(k11, k12);
        int iHashIndex = decorated().hashIndex(iHash, decorated().data.length);
        for (a.c<K, V> cVar = decorated().data[iHashIndex]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, k11, k12)) {
                V value = cVar.getValue();
                decorated().updateEntry(cVar, v11);
                return value;
            }
        }
        decorated().addMapping(iHashIndex, iHash, new MultiKey<>(k11, k12), v11);
        return null;
    }

    protected int hash(Object obj, Object obj2, Object obj3) {
        int iHashCode = obj != null ? 0 ^ obj.hashCode() : 0;
        if (obj2 != null) {
            iHashCode ^= obj2.hashCode();
        }
        if (obj3 != null) {
            iHashCode ^= obj3.hashCode();
        }
        int i11 = iHashCode + (~(iHashCode << 9));
        int i12 = (i11 >>> 14) ^ i11;
        int i13 = i12 + (i12 << 4);
        return i13 ^ (i13 >>> 10);
    }

    public boolean containsKey(Object obj, Object obj2, Object obj3) {
        int iHash = hash(obj, obj2, obj3);
        for (a.c<K, V> cVar = decorated().data[decorated().hashIndex(iHash, decorated().data.length)]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, obj, obj2, obj3)) {
                return true;
            }
        }
        return false;
    }

    protected boolean isEqualKey(a.c<MultiKey<? extends K>, V> cVar, Object obj, Object obj2, Object obj3) {
        MultiKey<? extends K> key = cVar.getKey();
        if (key.size() != 3) {
            return false;
        }
        if (obj != key.getKey(0) && (obj == null || !obj.equals(key.getKey(0)))) {
            return false;
        }
        if (obj2 == key.getKey(1) || (obj2 != null && obj2.equals(key.getKey(1)))) {
            return obj3 == key.getKey(2) || (obj3 != null && obj3.equals(key.getKey(2)));
        }
        return false;
    }

    public V get(Object obj, Object obj2, Object obj3) {
        int iHash = hash(obj, obj2, obj3);
        for (a.c<K, V> cVar = decorated().data[decorated().hashIndex(iHash, decorated().data.length)]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, obj, obj2, obj3)) {
                return cVar.getValue();
            }
        }
        return null;
    }

    protected int hash(Object obj, Object obj2, Object obj3, Object obj4) {
        int iHashCode = obj != null ? 0 ^ obj.hashCode() : 0;
        if (obj2 != null) {
            iHashCode ^= obj2.hashCode();
        }
        if (obj3 != null) {
            iHashCode ^= obj3.hashCode();
        }
        if (obj4 != null) {
            iHashCode ^= obj4.hashCode();
        }
        int i11 = iHashCode + (~(iHashCode << 9));
        int i12 = (i11 >>> 14) ^ i11;
        int i13 = i12 + (i12 << 4);
        return i13 ^ (i13 >>> 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x002f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean removeAll(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            zg0.p r0 = r6.mapIterator()
            r1 = 0
            r2 = r1
        L6:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L45
            java.lang.Object r3 = r0.next()
            org.apache.commons.collections4.keyvalue.MultiKey r3 = (org.apache.commons.collections4.keyvalue.MultiKey) r3
            int r4 = r3.size()
            r5 = 2
            if (r4 < r5) goto L6
            if (r7 != 0) goto L22
            java.lang.Object r4 = r3.getKey(r1)
            if (r4 != 0) goto L6
            goto L2c
        L22:
            java.lang.Object r4 = r3.getKey(r1)
            boolean r4 = r7.equals(r4)
            if (r4 == 0) goto L6
        L2c:
            r4 = 1
            if (r8 != 0) goto L36
            java.lang.Object r3 = r3.getKey(r4)
            if (r3 != 0) goto L6
            goto L40
        L36:
            java.lang.Object r3 = r3.getKey(r4)
            boolean r3 = r8.equals(r3)
            if (r3 == 0) goto L6
        L40:
            r0.remove()
            r2 = r4
            goto L6
        L45:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections4.map.MultiKeyMap.removeAll(java.lang.Object, java.lang.Object):boolean");
    }

    public V removeMultiKey(Object obj, Object obj2, Object obj3) {
        int iHash = hash(obj, obj2, obj3);
        int iHashIndex = decorated().hashIndex(iHash, decorated().data.length);
        a.c<K, V> cVar = null;
        for (a.c<K, V> cVar2 = decorated().data[iHashIndex]; cVar2 != null; cVar2 = cVar2.f84439a) {
            if (cVar2.f84440b == iHash && isEqualKey(cVar2, obj, obj2, obj3)) {
                V value = cVar2.getValue();
                decorated().removeMapping(cVar2, iHashIndex, cVar);
                return value;
            }
            cVar = cVar2;
        }
        return null;
    }

    public boolean containsKey(Object obj, Object obj2, Object obj3, Object obj4) {
        int iHash = hash(obj, obj2, obj3, obj4);
        for (a.c<K, V> cVar = decorated().data[decorated().hashIndex(iHash, decorated().data.length)]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, obj, obj2, obj3, obj4)) {
                return true;
            }
        }
        return false;
    }

    protected int hash(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iHashCode = obj != null ? 0 ^ obj.hashCode() : 0;
        if (obj2 != null) {
            iHashCode ^= obj2.hashCode();
        }
        if (obj3 != null) {
            iHashCode ^= obj3.hashCode();
        }
        if (obj4 != null) {
            iHashCode ^= obj4.hashCode();
        }
        if (obj5 != null) {
            iHashCode ^= obj5.hashCode();
        }
        int i11 = iHashCode + (~(iHashCode << 9));
        int i12 = (i11 >>> 14) ^ i11;
        int i13 = i12 + (i12 << 4);
        return i13 ^ (i13 >>> 10);
    }

    protected boolean isEqualKey(a.c<MultiKey<? extends K>, V> cVar, Object obj, Object obj2, Object obj3, Object obj4) {
        MultiKey<? extends K> key = cVar.getKey();
        if (key.size() != 4) {
            return false;
        }
        if (obj != key.getKey(0) && (obj == null || !obj.equals(key.getKey(0)))) {
            return false;
        }
        if (obj2 != key.getKey(1) && (obj2 == null || !obj2.equals(key.getKey(1)))) {
            return false;
        }
        if (obj3 == key.getKey(2) || (obj3 != null && obj3.equals(key.getKey(2)))) {
            return obj4 == key.getKey(3) || (obj4 != null && obj4.equals(key.getKey(3)));
        }
        return false;
    }

    public V put(K k11, K k12, K k13, V v11) {
        int iHash = hash(k11, k12, k13);
        int iHashIndex = decorated().hashIndex(iHash, decorated().data.length);
        for (a.c<K, V> cVar = decorated().data[iHashIndex]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, k11, k12, k13)) {
                V value = cVar.getValue();
                decorated().updateEntry(cVar, v11);
                return value;
            }
        }
        decorated().addMapping(iHashIndex, iHash, new MultiKey<>(k11, k12, k13), v11);
        return null;
    }

    public V get(Object obj, Object obj2, Object obj3, Object obj4) {
        int iHash = hash(obj, obj2, obj3, obj4);
        for (a.c<K, V> cVar = decorated().data[decorated().hashIndex(iHash, decorated().data.length)]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, obj, obj2, obj3, obj4)) {
                return cVar.getValue();
            }
        }
        return null;
    }

    public boolean containsKey(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iHash = hash(obj, obj2, obj3, obj4, obj5);
        for (a.c<K, V> cVar = decorated().data[decorated().hashIndex(iHash, decorated().data.length)]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, obj, obj2, obj3, obj4, obj5)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x002f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean removeAll(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            r6 = this;
            zg0.p r0 = r6.mapIterator()
            r1 = 0
            r2 = r1
        L6:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L59
            java.lang.Object r3 = r0.next()
            org.apache.commons.collections4.keyvalue.MultiKey r3 = (org.apache.commons.collections4.keyvalue.MultiKey) r3
            int r4 = r3.size()
            r5 = 3
            if (r4 < r5) goto L6
            if (r7 != 0) goto L22
            java.lang.Object r4 = r3.getKey(r1)
            if (r4 != 0) goto L6
            goto L2c
        L22:
            java.lang.Object r4 = r3.getKey(r1)
            boolean r4 = r7.equals(r4)
            if (r4 == 0) goto L6
        L2c:
            r4 = 1
            if (r8 != 0) goto L36
            java.lang.Object r5 = r3.getKey(r4)
            if (r5 != 0) goto L6
            goto L40
        L36:
            java.lang.Object r5 = r3.getKey(r4)
            boolean r5 = r8.equals(r5)
            if (r5 == 0) goto L6
        L40:
            r5 = 2
            if (r9 != 0) goto L4a
            java.lang.Object r3 = r3.getKey(r5)
            if (r3 != 0) goto L6
            goto L54
        L4a:
            java.lang.Object r3 = r3.getKey(r5)
            boolean r3 = r9.equals(r3)
            if (r3 == 0) goto L6
        L54:
            r0.remove()
            r2 = r4
            goto L6
        L59:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections4.map.MultiKeyMap.removeAll(java.lang.Object, java.lang.Object, java.lang.Object):boolean");
    }

    public V removeMultiKey(Object obj, Object obj2, Object obj3, Object obj4) {
        int iHash = hash(obj, obj2, obj3, obj4);
        int iHashIndex = decorated().hashIndex(iHash, decorated().data.length);
        a.c<K, V> cVar = null;
        for (a.c<K, V> cVar2 = decorated().data[iHashIndex]; cVar2 != null; cVar2 = cVar2.f84439a) {
            if (cVar2.f84440b == iHash && isEqualKey(cVar2, obj, obj2, obj3, obj4)) {
                V value = cVar2.getValue();
                decorated().removeMapping(cVar2, iHashIndex, cVar);
                return value;
            }
            cVar = cVar2;
        }
        return null;
    }

    public V get(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iHash = hash(obj, obj2, obj3, obj4, obj5);
        for (a.c<K, V> cVar = decorated().data[decorated().hashIndex(iHash, decorated().data.length)]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, obj, obj2, obj3, obj4, obj5)) {
                return cVar.getValue();
            }
        }
        return null;
    }

    protected boolean isEqualKey(a.c<MultiKey<? extends K>, V> cVar, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        MultiKey<? extends K> key = cVar.getKey();
        if (key.size() != 5) {
            return false;
        }
        if (obj != key.getKey(0) && (obj == null || !obj.equals(key.getKey(0)))) {
            return false;
        }
        if (obj2 != key.getKey(1) && (obj2 == null || !obj2.equals(key.getKey(1)))) {
            return false;
        }
        if (obj3 != key.getKey(2) && (obj3 == null || !obj3.equals(key.getKey(2)))) {
            return false;
        }
        if (obj4 == key.getKey(3) || (obj4 != null && obj4.equals(key.getKey(3)))) {
            return obj5 == key.getKey(4) || (obj5 != null && obj5.equals(key.getKey(4)));
        }
        return false;
    }

    public V put(K k11, K k12, K k13, K k14, V v11) {
        int iHash = hash(k11, k12, k13, k14);
        int iHashIndex = decorated().hashIndex(iHash, decorated().data.length);
        for (a.c<K, V> cVar = decorated().data[iHashIndex]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, k11, k12, k13, k14)) {
                V value = cVar.getValue();
                decorated().updateEntry(cVar, v11);
                return value;
            }
        }
        decorated().addMapping(iHashIndex, iHash, new MultiKey<>(k11, k12, k13, k14), v11);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x002f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean removeAll(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9, java.lang.Object r10) {
        /*
            r6 = this;
            zg0.p r0 = r6.mapIterator()
            r1 = 0
            r2 = r1
        L6:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L6d
            java.lang.Object r3 = r0.next()
            org.apache.commons.collections4.keyvalue.MultiKey r3 = (org.apache.commons.collections4.keyvalue.MultiKey) r3
            int r4 = r3.size()
            r5 = 4
            if (r4 < r5) goto L6
            if (r7 != 0) goto L22
            java.lang.Object r4 = r3.getKey(r1)
            if (r4 != 0) goto L6
            goto L2c
        L22:
            java.lang.Object r4 = r3.getKey(r1)
            boolean r4 = r7.equals(r4)
            if (r4 == 0) goto L6
        L2c:
            r4 = 1
            if (r8 != 0) goto L36
            java.lang.Object r5 = r3.getKey(r4)
            if (r5 != 0) goto L6
            goto L40
        L36:
            java.lang.Object r5 = r3.getKey(r4)
            boolean r5 = r8.equals(r5)
            if (r5 == 0) goto L6
        L40:
            r5 = 2
            if (r9 != 0) goto L4a
            java.lang.Object r5 = r3.getKey(r5)
            if (r5 != 0) goto L6
            goto L54
        L4a:
            java.lang.Object r5 = r3.getKey(r5)
            boolean r5 = r9.equals(r5)
            if (r5 == 0) goto L6
        L54:
            r5 = 3
            if (r10 != 0) goto L5e
            java.lang.Object r3 = r3.getKey(r5)
            if (r3 != 0) goto L6
            goto L68
        L5e:
            java.lang.Object r3 = r3.getKey(r5)
            boolean r3 = r10.equals(r3)
            if (r3 == 0) goto L6
        L68:
            r0.remove()
            r2 = r4
            goto L6
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.collections4.map.MultiKeyMap.removeAll(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):boolean");
    }

    public V removeMultiKey(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iHash = hash(obj, obj2, obj3, obj4, obj5);
        int iHashIndex = decorated().hashIndex(iHash, decorated().data.length);
        a.c<K, V> cVar = null;
        for (a.c<K, V> cVar2 = decorated().data[iHashIndex]; cVar2 != null; cVar2 = cVar2.f84439a) {
            if (cVar2.f84440b == iHash && isEqualKey(cVar2, obj, obj2, obj3, obj4, obj5)) {
                V value = cVar2.getValue();
                decorated().removeMapping(cVar2, iHashIndex, cVar);
                return value;
            }
            cVar = cVar2;
        }
        return null;
    }

    public V put(K k11, K k12, K k13, K k14, K k15, V v11) {
        int iHash = hash(k11, k12, k13, k14, k15);
        int iHashIndex = decorated().hashIndex(iHash, decorated().data.length);
        for (a.c<K, V> cVar = decorated().data[iHashIndex]; cVar != null; cVar = cVar.f84439a) {
            if (cVar.f84440b == iHash && isEqualKey(cVar, k11, k12, k13, k14, k15)) {
                V value = cVar.getValue();
                decorated().updateEntry(cVar, v11);
                return value;
            }
        }
        decorated().addMapping(iHashIndex, iHash, new MultiKey<>(k11, k12, k13, k14, k15), v11);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.commons.collections4.map.d, java.util.Map
    public V put(MultiKey<? extends K> multiKey, V v11) {
        checkKey(multiKey);
        return (V) super.put(multiKey, v11);
    }
}
