package com.mchange.v1.util;

import com.mchange.util.AssertException;

/* JADX INFO: compiled from: DebugUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static void a(boolean z11) {
        if (!z11) {
            throw new AssertException();
        }
    }

    public static void b(boolean z11, String str) {
        if (!z11) {
            throw new AssertException(str);
        }
    }
}
