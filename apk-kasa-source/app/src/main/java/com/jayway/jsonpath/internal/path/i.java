package com.jayway.jsonpath.internal.path;

import com.jayway.jsonpath.Option;
import com.jayway.jsonpath.PathNotFoundException;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: WildcardPathToken.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends c {
    i() {
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public void b(String str, x4.f fVar, Object obj, d5.c cVar) {
        if (cVar.e().g(obj)) {
            Iterator<String> it = cVar.e().c(obj).iterator();
            while (it.hasNext()) {
                e(str, obj, cVar, Arrays.asList(it.next()));
            }
        } else if (cVar.e().j(obj)) {
            for (int i11 = 0; i11 < cVar.e().k(obj); i11++) {
                try {
                    d(i11, str, obj, cVar);
                } catch (PathNotFoundException e11) {
                    if (cVar.f().contains(Option.REQUIRE_PROPERTIES)) {
                        throw e11;
                    }
                }
            }
        }
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public String c() {
        return "[*]";
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public boolean j() {
        return false;
    }
}
