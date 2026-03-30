package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: SpreadBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Object> f81171a;

    public o(int i11) {
        this.f81171a = new ArrayList<>(i11);
    }

    public void a(Object obj) {
        this.f81171a.add(obj);
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f81171a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f81171a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f81171a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f81171a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f81171a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public int c() {
        return this.f81171a.size();
    }

    public Object[] d(Object[] objArr) {
        return this.f81171a.toArray(objArr);
    }
}
