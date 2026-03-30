package h7;

import androidx.annotation.NonNull;
import androidx.collection.ArraySet;
import g7.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: TaskSortUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<c> f77057a = new ArrayList();

    private static int a(List<c> list, List<Class<? extends c>> list2, Class<? extends c> cls) {
        int iIndexOf = list2.indexOf(cls);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (cls.getSimpleName().equals(list.get(i11).getClass().getSimpleName())) {
                return i11;
            }
        }
        return iIndexOf;
    }

    @NonNull
    private static List<c> b(List<c> list, Set<Integer> set, List<Integer> list2) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator<Integer> it = list2.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (set.contains(Integer.valueOf(iIntValue))) {
                arrayList2.add(list.get(iIntValue));
            } else {
                c cVar = list.get(iIntValue);
                if (cVar.e()) {
                    arrayList4.add(cVar);
                } else {
                    arrayList3.add(cVar);
                }
            }
        }
        List<c> list3 = f77057a;
        list3.addAll(arrayList2);
        list3.addAll(arrayList4);
        arrayList.addAll(list3);
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    public static synchronized List<c> c(List<c> list, List<Class<? extends c>> list2) {
        List<c> listB;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArraySet arraySet = new ArraySet();
        a aVar = new a(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            c cVar = list.get(i11);
            if (!cVar.b() && cVar.a() != null && cVar.a().size() != 0) {
                for (Class<? extends c> cls : cVar.a()) {
                    int iA = a(list, list2, cls);
                    if (iA < 0) {
                        throw new IllegalStateException(cVar.getClass().getSimpleName() + " depends on " + cls.getSimpleName() + " can not be found in task list ");
                    }
                    arraySet.add(Integer.valueOf(iA));
                    aVar.a(iA, i11);
                }
            }
        }
        listB = b(list, arraySet, aVar.b());
        i7.a.b("TaskSortUtils", "task analyse cost makeTime " + (System.currentTimeMillis() - jCurrentTimeMillis));
        d(listB);
        return listB;
    }

    private static void d(List<c> list) {
        i7.a.b("TaskSortUtils", "printAllTaskName. Total task size: " + list.size());
        Iterator<c> it = list.iterator();
        while (it.hasNext()) {
            i7.a.b("TaskSortUtils", "  " + it.next().getClass().getSimpleName());
        }
    }
}
