package org.joda.time.format;

/* JADX INFO: compiled from: InternalParserDateTimeParser.java */
/* JADX INFO: loaded from: classes8.dex */
class l implements c, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f85728a;

    private l(k kVar) {
        this.f85728a = kVar;
    }

    static c b(k kVar) {
        if (kVar instanceof e) {
            return ((e) kVar).a();
        }
        if (kVar instanceof c) {
            return (c) kVar;
        }
        if (kVar == null) {
            return null;
        }
        return new l(kVar);
    }

    @Override // org.joda.time.format.c
    public int a(d dVar, String str, int i11) {
        return this.f85728a.parseInto(dVar, str, i11);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            return this.f85728a.equals(((l) obj).f85728a);
        }
        return false;
    }

    @Override // org.joda.time.format.c, org.joda.time.format.k
    public int estimateParsedLength() {
        return this.f85728a.estimateParsedLength();
    }

    @Override // org.joda.time.format.k
    public int parseInto(d dVar, CharSequence charSequence, int i11) {
        return this.f85728a.parseInto(dVar, charSequence, i11);
    }
}
