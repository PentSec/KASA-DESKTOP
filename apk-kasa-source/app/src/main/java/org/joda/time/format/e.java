package org.joda.time.format;

/* JADX INFO: compiled from: DateTimeParserInternalParser.java */
/* JADX INFO: loaded from: classes8.dex */
class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f85692a;

    private e(c cVar) {
        this.f85692a = cVar;
    }

    static k b(c cVar) {
        if (cVar instanceof l) {
            return (k) cVar;
        }
        if (cVar == null) {
            return null;
        }
        return new e(cVar);
    }

    c a() {
        return this.f85692a;
    }

    @Override // org.joda.time.format.k
    public int estimateParsedLength() {
        return this.f85692a.estimateParsedLength();
    }

    @Override // org.joda.time.format.k
    public int parseInto(d dVar, CharSequence charSequence, int i11) {
        return this.f85692a.a(dVar, charSequence.toString(), i11);
    }
}
