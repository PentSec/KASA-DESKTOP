package org.simpleframework.xml.stream;

import java.io.InputStream;
import java.io.Reader;
import javax.xml.stream.c;
import javax.xml.stream.d;

/* JADX INFO: loaded from: classes8.dex */
class StreamProvider implements Provider {
    private final d factory = d.c();

    @Override // org.simpleframework.xml.stream.Provider
    public EventReader provide(InputStream inputStream) throws Exception {
        this.factory.a(inputStream);
        return provide((c) null);
    }

    @Override // org.simpleframework.xml.stream.Provider
    public EventReader provide(Reader reader) throws Exception {
        this.factory.b(reader);
        return provide((c) null);
    }

    private EventReader provide(c cVar) throws Exception {
        return new StreamReader(cVar);
    }
}
