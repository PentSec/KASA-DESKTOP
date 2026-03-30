package org.joda.time.format;

import java.io.IOException;
import java.io.Writer;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: DateTimePrinterInternalPrinter.java */
/* JADX INFO: loaded from: classes8.dex */
class g implements m {
    private g(f fVar) {
    }

    static m a(f fVar) {
        if (fVar == null) {
            return null;
        }
        return new g(fVar);
    }

    @Override // org.joda.time.format.m
    public int estimatePrintedLength() {
        throw null;
    }

    @Override // org.joda.time.format.m
    public void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException {
        if (appendable instanceof StringBuffer) {
            throw null;
        }
        if (appendable instanceof Writer) {
            throw null;
        }
        new StringBuffer(estimatePrintedLength());
        throw null;
    }

    @Override // org.joda.time.format.m
    public void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException {
        if (!(appendable instanceof StringBuffer)) {
            if (appendable instanceof Writer) {
                throw null;
            }
            new StringBuffer(estimatePrintedLength());
            throw null;
        }
        throw null;
    }
}
