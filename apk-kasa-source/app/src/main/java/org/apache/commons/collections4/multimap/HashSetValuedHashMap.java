package org.apache.commons.collections4.multimap;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import zg0.s;

/* JADX INFO: loaded from: classes8.dex */
public class HashSetValuedHashMap<K, V> extends c<K, V> implements Serializable {
    private static final int DEFAULT_INITIAL_MAP_CAPACITY = 16;
    private static final int DEFAULT_INITIAL_SET_CAPACITY = 3;
    private static final long serialVersionUID = 20151118;
    private final int initialSetCapacity;

    public HashSetValuedHashMap() {
        this(16, 3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        setMap(new HashMap());
        doReadObject(objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        doWriteObject(objectOutputStream);
    }

    public HashSetValuedHashMap(int i11) {
        this(16, i11);
    }

    public HashSetValuedHashMap(int i11, int i12) {
        super(new HashMap(i11));
        this.initialSetCapacity = i12;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.collections4.multimap.c, org.apache.commons.collections4.multimap.b
    public HashSet<V> createCollection() {
        return new HashSet<>(this.initialSetCapacity);
    }

    public HashSetValuedHashMap(s<? extends K, ? extends V> sVar) {
        this(sVar.size(), 3);
        super.putAll(sVar);
    }

    public HashSetValuedHashMap(Map<? extends K, ? extends V> map) {
        this(map.size(), 3);
        super.putAll(map);
    }
}
