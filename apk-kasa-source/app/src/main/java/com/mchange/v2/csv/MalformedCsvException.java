package com.mchange.v2.csv;

import com.mchange.lang.PotentiallySecondaryException;

/* JADX INFO: loaded from: classes3.dex */
public class MalformedCsvException extends PotentiallySecondaryException {
    public MalformedCsvException(String str, Throwable th2) {
        super(str, th2);
    }

    public MalformedCsvException(Throwable th2) {
        super(th2);
    }

    public MalformedCsvException(String str) {
        super(str);
    }

    public MalformedCsvException() {
    }
}
