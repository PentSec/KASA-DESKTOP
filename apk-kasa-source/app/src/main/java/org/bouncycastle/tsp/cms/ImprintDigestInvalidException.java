package org.bouncycastle.tsp.cms;

import org.bouncycastle.tsp.a;

/* JADX INFO: loaded from: classes8.dex */
public class ImprintDigestInvalidException extends Exception {
    private a token;

    public ImprintDigestInvalidException(String str, a aVar) {
        super(str);
    }

    public a getTimeStampToken() {
        return null;
    }
}
