package com.mchange.v3.filecache;

import i6.c;
import i6.g;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.net.URL;
import x5.a;
import x5.b;

/* JADX INFO: loaded from: classes3.dex */
public enum URLFetchers {
    DEFAULT { // from class: com.mchange.v3.filecache.URLFetchers.1
        @Override // com.mchange.v3.filecache.URLFetchers
        public InputStream openStream(URL url, g gVar) throws IOException {
            return url.openStream();
        }
    },
    BUFFERED_WGET { // from class: com.mchange.v3.filecache.URLFetchers.2
        @Override // com.mchange.v3.filecache.URLFetchers
        public InputStream openStream(URL url, g gVar) throws Throwable {
            BufferedInputStream bufferedInputStream;
            BufferedReader bufferedReader;
            Process processStart = new ProcessBuilder("wget", "-O", "-", url.toString()).start();
            BufferedReader bufferedReader2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(processStart.getInputStream(), 1048576);
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1048576);
                while (true) {
                    int i11 = bufferedInputStream.read();
                    if (i11 < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(i11);
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                a.a(bufferedInputStream);
                if (gVar.f(c.f77862g)) {
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(processStart.getErrorStream()), 1048576);
                        try {
                            StringWriter stringWriter = new StringWriter(1048576);
                            while (true) {
                                int i12 = bufferedReader3.read();
                                if (i12 < 0) {
                                    break;
                                }
                                stringWriter.write(i12);
                            }
                            gVar.h(c.f77862g, "wget error stream for '" + url + "':\n " + stringWriter.toString());
                            b.a(bufferedReader3);
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedReader2 = bufferedReader3;
                            b.a(bufferedReader2);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                try {
                    int iWaitFor = processStart.waitFor();
                    if (iWaitFor == 0) {
                        return byteArrayInputStream;
                    }
                    throw new IOException("wget process terminated abnormally [return code: " + iWaitFor + "]");
                } catch (InterruptedException e11) {
                    c cVar = c.f77862g;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "InterruptedException while waiting for wget to complete.", e11);
                    }
                    throw new IOException("Interrupted while waiting for wget to complete: " + e11);
                }
            } catch (Throwable th5) {
                th = th5;
                a.a(bufferedInputStream);
                if (gVar.f(c.f77862g)) {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(processStart.getErrorStream()), 1048576);
                    } catch (Throwable th6) {
                        th = th6;
                    }
                    try {
                        StringWriter stringWriter2 = new StringWriter(1048576);
                        while (true) {
                            int i13 = bufferedReader.read();
                            if (i13 < 0) {
                                break;
                            }
                            stringWriter2.write(i13);
                        }
                        gVar.h(c.f77862g, "wget error stream for '" + url + "':\n " + stringWriter2.toString());
                        b.a(bufferedReader);
                    } catch (Throwable th7) {
                        th = th7;
                        bufferedReader2 = bufferedReader;
                        b.a(bufferedReader2);
                        throw th;
                    }
                }
                try {
                    int iWaitFor2 = processStart.waitFor();
                    if (iWaitFor2 == 0) {
                        throw th;
                    }
                    throw new IOException("wget process terminated abnormally [return code: " + iWaitFor2 + "]");
                } catch (InterruptedException e12) {
                    c cVar2 = c.f77862g;
                    if (gVar.f(cVar2)) {
                        gVar.i(cVar2, "InterruptedException while waiting for wget to complete.", e12);
                    }
                    throw new IOException("Interrupted while waiting for wget to complete: " + e12);
                }
            }
        }
    };

    public abstract /* synthetic */ InputStream openStream(URL url, g gVar) throws IOException;
}
