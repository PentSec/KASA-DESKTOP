package com.google.android.exoplayer2.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: AtomicFile.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f6579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f6580b;

    /* JADX INFO: compiled from: AtomicFile.java */
    private static final class a extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileOutputStream f6581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6582b = false;

        public a(File file) throws FileNotFoundException {
            this.f6581a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f6582b) {
                return;
            }
            this.f6582b = true;
            flush();
            try {
                this.f6581a.getFD().sync();
            } catch (IOException e11) {
                s.i("AtomicFile", "Failed to sync file descriptor:", e11);
            }
            this.f6581a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f6581a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int b11) throws IOException {
            this.f6581a.write(b11);
        }

        @Override // java.io.OutputStream
        public void write(byte[] b11) throws IOException {
            this.f6581a.write(b11);
        }

        @Override // java.io.OutputStream
        public void write(byte[] b11, int off, int len) throws IOException {
            this.f6581a.write(b11, off, len);
        }
    }

    public b(File baseName) {
        this.f6579a = baseName;
        this.f6580b = new File(String.valueOf(baseName.getPath()).concat(".bak"));
    }

    private void e() {
        if (this.f6580b.exists()) {
            this.f6579a.delete();
            this.f6580b.renameTo(this.f6579a);
        }
    }

    public void a() {
        this.f6579a.delete();
        this.f6580b.delete();
    }

    public void b(OutputStream str) throws IOException {
        str.close();
        this.f6580b.delete();
    }

    public boolean c() {
        return this.f6579a.exists() || this.f6580b.exists();
    }

    public InputStream d() throws FileNotFoundException {
        e();
        return new FileInputStream(this.f6579a);
    }

    public OutputStream f() throws IOException {
        if (this.f6579a.exists()) {
            if (this.f6580b.exists()) {
                this.f6579a.delete();
            } else if (!this.f6579a.renameTo(this.f6580b)) {
                String strValueOf = String.valueOf(this.f6579a);
                String strValueOf2 = String.valueOf(this.f6580b);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 37 + strValueOf2.length());
                sb2.append("Couldn't rename file ");
                sb2.append(strValueOf);
                sb2.append(" to backup file ");
                sb2.append(strValueOf2);
                s.h("AtomicFile", sb2.toString());
            }
        }
        try {
            return new a(this.f6579a);
        } catch (FileNotFoundException e11) {
            File parentFile = this.f6579a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                String strValueOf3 = String.valueOf(this.f6579a);
                StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 16);
                sb3.append("Couldn't create ");
                sb3.append(strValueOf3);
                throw new IOException(sb3.toString(), e11);
            }
            try {
                return new a(this.f6579a);
            } catch (FileNotFoundException e12) {
                String strValueOf4 = String.valueOf(this.f6579a);
                StringBuilder sb4 = new StringBuilder(strValueOf4.length() + 16);
                sb4.append("Couldn't create ");
                sb4.append(strValueOf4);
                throw new IOException(sb4.toString(), e12);
            }
        }
    }
}
