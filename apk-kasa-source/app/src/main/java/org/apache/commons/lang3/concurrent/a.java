package org.apache.commons.lang3.concurrent;

import org.apache.commons.lang3.f;

/* JADX INFO: compiled from: ConcurrentUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {
    static Throwable a(Throwable th2) {
        f.b((th2 == null || (th2 instanceof RuntimeException) || (th2 instanceof Error)) ? false : true, "Not a checked exception: " + th2, new Object[0]);
        return th2;
    }
}
