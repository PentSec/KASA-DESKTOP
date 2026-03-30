package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: Collections2.java */
/* JADX INFO: loaded from: classes2.dex */
public final class m {
    static boolean a(Collection<?> self, Collection<?> c11) {
        Iterator<?> it = c11.iterator();
        while (it.hasNext()) {
            if (!self.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    static StringBuilder b(int size) {
        l.b(size, "size");
        return new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
    }

    static boolean c(Collection<?> collection, Object object) {
        com.google.common.base.l.r(collection);
        try {
            return collection.contains(object);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static boolean d(Collection<?> collection, Object object) {
        com.google.common.base.l.r(collection);
        try {
            return collection.remove(object);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static String e(final Collection<?> collection) {
        StringBuilder sbB = b(collection.size());
        sbB.append('[');
        boolean z11 = true;
        for (Object obj : collection) {
            if (!z11) {
                sbB.append(", ");
            }
            if (obj == collection) {
                sbB.append("(this Collection)");
            } else {
                sbB.append(obj);
            }
            z11 = false;
        }
        sbB.append(']');
        return sbB.toString();
    }
}
