package org.apache.commons.io.filefilter;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FileFilterUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f84573a = d(a(b(), c("CVS")));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f84574b = d(a(b(), c(".svn")));

    public static c a(c... cVarArr) {
        return new AndFileFilter(f(cVarArr));
    }

    public static c b() {
        return DirectoryFileFilter.DIRECTORY;
    }

    public static c c(String str) {
        return new NameFileFilter(str);
    }

    public static c d(c cVar) {
        return new NotFileFilter(cVar);
    }

    public static c e(c... cVarArr) {
        return new OrFileFilter(f(cVarArr));
    }

    public static List<c> f(c... cVarArr) {
        if (cVarArr == null) {
            throw new IllegalArgumentException("The filters must not be null");
        }
        ArrayList arrayList = new ArrayList(cVarArr.length);
        for (int i11 = 0; i11 < cVarArr.length; i11++) {
            c cVar = cVarArr[i11];
            if (cVar == null) {
                throw new IllegalArgumentException("The filter[" + i11 + "] is null");
            }
            arrayList.add(cVar);
        }
        return arrayList;
    }
}
