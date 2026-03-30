package org.apache.commons.compress.compressors.pack200;

import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;

/* JADX INFO: compiled from: TempFileCachingStreamBridge.java */
/* JADX INFO: loaded from: classes8.dex */
class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f84569b;

    c() throws IOException {
        File fileCreateTempFile = File.createTempFile("commons-compress", "packtemp");
        this.f84569b = fileCreateTempFile;
        fileCreateTempFile.deleteOnExit();
        ((FilterOutputStream) this).out = Files.newOutputStream(fileCreateTempFile.toPath(), new OpenOption[0]);
    }
}
