package org.joda.time.format;

import java.io.IOException;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: InternalPrinter.java */
/* JADX INFO: loaded from: classes8.dex */
interface m {
    int estimatePrintedLength();

    void printTo(Appendable appendable, long j11, org.joda.time.a aVar, int i11, DateTimeZone dateTimeZone, Locale locale) throws IOException;

    void printTo(Appendable appendable, org.joda.time.k kVar, Locale locale) throws IOException;
}
