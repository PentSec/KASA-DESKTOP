package com.google.android.exoplayer2.util;

import androidx.annotation.GuardedBy;
import com.tplinkra.iot.devices.lock.AbstractLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CopyOnWriteMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public final class h<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f6604a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private final Map<E, Integer> f6605b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private Set<E> f6606c = Collections.emptySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy(AbstractLock.MODULE)
    private List<E> f6607d = Collections.emptyList();

    public void a(E element) {
        synchronized (this.f6604a) {
            ArrayList arrayList = new ArrayList(this.f6607d);
            arrayList.add(element);
            this.f6607d = Collections.unmodifiableList(arrayList);
            Integer num = this.f6605b.get(element);
            if (num == null) {
                HashSet hashSet = new HashSet(this.f6606c);
                hashSet.add(element);
                this.f6606c = Collections.unmodifiableSet(hashSet);
            }
            this.f6605b.put(element, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        }
    }

    public void b(E element) {
        synchronized (this.f6604a) {
            Integer num = this.f6605b.get(element);
            if (num == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f6607d);
            arrayList.remove(element);
            this.f6607d = Collections.unmodifiableList(arrayList);
            if (num.intValue() == 1) {
                this.f6605b.remove(element);
                HashSet hashSet = new HashSet(this.f6606c);
                hashSet.remove(element);
                this.f6606c = Collections.unmodifiableSet(hashSet);
            } else {
                this.f6605b.put(element, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    public int count(E element) {
        int iIntValue;
        synchronized (this.f6604a) {
            iIntValue = this.f6605b.containsKey(element) ? this.f6605b.get(element).intValue() : 0;
        }
        return iIntValue;
    }

    public Set<E> elementSet() {
        Set<E> set;
        synchronized (this.f6604a) {
            set = this.f6606c;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f6604a) {
            it = this.f6607d.iterator();
        }
        return it;
    }
}
