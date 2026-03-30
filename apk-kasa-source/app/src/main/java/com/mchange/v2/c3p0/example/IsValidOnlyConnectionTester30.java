package com.mchange.v2.c3p0.example;

import com.mchange.v2.c3p0.util.IsValidOnlyConnectionTester;

/* JADX INFO: loaded from: classes3.dex */
public final class IsValidOnlyConnectionTester30 extends IsValidOnlyConnectionTester {
    @Override // com.mchange.v2.c3p0.util.IsValidOnlyConnectionTester
    protected int getIsValidTimeout() {
        return 30;
    }
}
