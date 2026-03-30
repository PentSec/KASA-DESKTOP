package zg0;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import org.apache.commons.collections4.set.UnmodifiableSortedSet;

/* JADX INFO: compiled from: SetUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SortedSet f93839a = UnmodifiableSortedSet.unmodifiableSortedSet(new TreeSet());

    public static <T> Set<T> a(Set<T> set) {
        return set == null ? Collections.emptySet() : set;
    }

    public static <T> int b(Collection<T> collection) {
        int iHashCode = 0;
        if (collection == null) {
            return 0;
        }
        for (T t11 : collection) {
            if (t11 != null) {
                iHashCode += t11.hashCode();
            }
        }
        return iHashCode;
    }

    public static boolean c(Collection<?> collection, Collection<?> collection2) {
        if (collection == collection2) {
            return true;
        }
        if (collection == null || collection2 == null || collection.size() != collection2.size()) {
            return false;
        }
        return collection.containsAll(collection2);
    }
}
