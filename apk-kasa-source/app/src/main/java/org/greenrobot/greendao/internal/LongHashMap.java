package org.greenrobot.greendao.internal;

import java.util.Arrays;
import org.greenrobot.greendao.DaoLog;

/* JADX INFO: loaded from: classes8.dex */
public final class LongHashMap<T> {
    private int capacity;
    private int size;
    private Entry<T>[] table;
    private int threshold;

    static final class Entry<T> {
        final long key;
        Entry<T> next;
        T value;

        Entry(long j11, T t11, Entry<T> entry) {
            this.key = j11;
            this.value = t11;
            this.next = entry;
        }
    }

    public LongHashMap() {
        this(16);
    }

    public void clear() {
        this.size = 0;
        Arrays.fill(this.table, (Object) null);
    }

    public boolean containsKey(long j11) {
        for (Entry<T> entry = this.table[((((int) (j11 >>> 32)) ^ ((int) j11)) & Integer.MAX_VALUE) % this.capacity]; entry != null; entry = entry.next) {
            if (entry.key == j11) {
                return true;
            }
        }
        return false;
    }

    public T get(long j11) {
        for (Entry<T> entry = this.table[((((int) (j11 >>> 32)) ^ ((int) j11)) & Integer.MAX_VALUE) % this.capacity]; entry != null; entry = entry.next) {
            if (entry.key == j11) {
                return entry.value;
            }
        }
        return null;
    }

    public void logStats() {
        int i11 = 0;
        for (Entry<T> entry : this.table) {
            while (entry != null) {
                entry = entry.next;
                if (entry != null) {
                    i11++;
                }
            }
        }
        DaoLog.d("load: " + (this.size / this.capacity) + ", size: " + this.size + ", capa: " + this.capacity + ", collisions: " + i11 + ", collision ratio: " + (i11 / this.size));
    }

    public T put(long j11, T t11) {
        int i11 = ((((int) (j11 >>> 32)) ^ ((int) j11)) & Integer.MAX_VALUE) % this.capacity;
        Entry<T> entry = this.table[i11];
        for (Entry<T> entry2 = entry; entry2 != null; entry2 = entry2.next) {
            if (entry2.key == j11) {
                T t12 = entry2.value;
                entry2.value = t11;
                return t12;
            }
        }
        this.table[i11] = new Entry<>(j11, t11, entry);
        int i12 = this.size + 1;
        this.size = i12;
        if (i12 <= this.threshold) {
            return null;
        }
        setCapacity(this.capacity * 2);
        return null;
    }

    public T remove(long j11) {
        int i11 = ((((int) (j11 >>> 32)) ^ ((int) j11)) & Integer.MAX_VALUE) % this.capacity;
        Entry<T> entry = this.table[i11];
        Entry<T> entry2 = null;
        while (entry != null) {
            Entry<T> entry3 = entry.next;
            if (entry.key == j11) {
                if (entry2 == null) {
                    this.table[i11] = entry3;
                } else {
                    entry2.next = entry3;
                }
                this.size--;
                return entry.value;
            }
            entry2 = entry;
            entry = entry3;
        }
        return null;
    }

    public void reserveRoom(int i11) {
        setCapacity((i11 * 5) / 3);
    }

    public void setCapacity(int i11) {
        Entry<T>[] entryArr = new Entry[i11];
        int length = this.table.length;
        for (int i12 = 0; i12 < length; i12++) {
            Entry<T> entry = this.table[i12];
            while (entry != null) {
                long j11 = entry.key;
                int i13 = ((((int) j11) ^ ((int) (j11 >>> 32))) & Integer.MAX_VALUE) % i11;
                Entry<T> entry2 = entry.next;
                entry.next = entryArr[i13];
                entryArr[i13] = entry;
                entry = entry2;
            }
        }
        this.table = entryArr;
        this.capacity = i11;
        this.threshold = (i11 * 4) / 3;
    }

    public int size() {
        return this.size;
    }

    public LongHashMap(int i11) {
        this.capacity = i11;
        this.threshold = (i11 * 4) / 3;
        this.table = new Entry[i11];
    }
}
