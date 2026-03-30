package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: compiled from: CompactHashing.java */
/* JADX INFO: loaded from: classes2.dex */
final class n {
    static Object a(int buckets) {
        if (buckets >= 2 && buckets <= 1073741824 && Integer.highestOneBit(buckets) == buckets) {
            return buckets <= 256 ? new byte[buckets] : buckets <= 65536 ? new short[buckets] : new int[buckets];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + buckets);
    }

    static int b(int value, int mask) {
        return value & (~mask);
    }

    static int c(int entry, int mask) {
        return entry & mask;
    }

    static int d(int prefix, int suffix, int mask) {
        return (prefix & (~mask)) | (suffix & mask);
    }

    static int e(int mask) {
        return (mask < 32 ? 4 : 2) * (mask + 1);
    }

    static int f(Object key, Object value, int mask, Object table, int[] entries, Object[] keys, Object[] values) {
        int i11;
        int i12;
        int iD = c0.d(key);
        int i13 = iD & mask;
        int iH = h(table, i13);
        if (iH == 0) {
            return -1;
        }
        int iB = b(iD, mask);
        int i14 = -1;
        while (true) {
            i11 = iH - 1;
            i12 = entries[i11];
            if (b(i12, mask) == iB && com.google.common.base.i.a(key, keys[i11]) && (values == null || com.google.common.base.i.a(value, values[i11]))) {
                break;
            }
            int iC = c(i12, mask);
            if (iC == 0) {
                return -1;
            }
            i14 = i11;
            iH = iC;
        }
        int iC2 = c(i12, mask);
        if (i14 == -1) {
            i(table, i13, iC2);
        } else {
            entries[i14] = d(entries[i14], iC2, mask);
        }
        return i11;
    }

    static void g(Object table) {
        if (table instanceof byte[]) {
            Arrays.fill((byte[]) table, (byte) 0);
        } else if (table instanceof short[]) {
            Arrays.fill((short[]) table, (short) 0);
        } else {
            Arrays.fill((int[]) table, 0);
        }
    }

    static int h(Object table, int index) {
        return table instanceof byte[] ? ((byte[]) table)[index] & 255 : table instanceof short[] ? ((short[]) table)[index] & 65535 : ((int[]) table)[index];
    }

    static void i(Object table, int index, int entry) {
        if (table instanceof byte[]) {
            ((byte[]) table)[index] = (byte) entry;
        } else if (table instanceof short[]) {
            ((short[]) table)[index] = (short) entry;
        } else {
            ((int[]) table)[index] = entry;
        }
    }

    static int j(int expectedSize) {
        return Math.max(4, c0.a(expectedSize + 1, 1.0d));
    }
}
