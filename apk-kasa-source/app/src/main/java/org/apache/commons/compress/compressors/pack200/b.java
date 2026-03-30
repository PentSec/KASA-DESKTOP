package org.apache.commons.compress.compressors.pack200;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: StreamBridge.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class b extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f84568a;

    protected b(OutputStream outputStream) {
        super(outputStream);
        this.f84568a = new Object();
    }

    protected b() {
        this(null);
    }
}
