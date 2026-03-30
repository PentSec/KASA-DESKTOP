package org.greenrobot.greendao.query;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.query.AbstractQuery;

/* JADX INFO: loaded from: classes8.dex */
abstract class AbstractQueryData<T, Q extends AbstractQuery<T>> {
    final AbstractDao<T, ?> dao;
    final String[] initialValues;
    final Map<Long, WeakReference<Q>> queriesForThreads = new HashMap();
    final String sql;

    AbstractQueryData(AbstractDao<T, ?> abstractDao, String str, String[] strArr) {
        this.dao = abstractDao;
        this.sql = str;
        this.initialValues = strArr;
    }

    protected abstract Q createQuery();

    Q forCurrentThread(Q q11) {
        if (Thread.currentThread() != q11.ownerThread) {
            return (Q) forCurrentThread();
        }
        String[] strArr = this.initialValues;
        System.arraycopy(strArr, 0, q11.parameters, 0, strArr.length);
        return q11;
    }

    void gc() {
        synchronized (this.queriesForThreads) {
            Iterator<Map.Entry<Long, WeakReference<Q>>> it = this.queriesForThreads.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().get() == null) {
                    it.remove();
                }
            }
        }
    }

    Q forCurrentThread() {
        Q q11;
        long id2 = Thread.currentThread().getId();
        synchronized (this.queriesForThreads) {
            WeakReference<Q> weakReference = this.queriesForThreads.get(Long.valueOf(id2));
            q11 = weakReference != null ? weakReference.get() : null;
            if (q11 == null) {
                gc();
                q11 = (Q) createQuery();
                this.queriesForThreads.put(Long.valueOf(id2), new WeakReference<>(q11));
            } else {
                String[] strArr = this.initialValues;
                System.arraycopy(strArr, 0, q11.parameters, 0, strArr.length);
            }
        }
        return q11;
    }
}
