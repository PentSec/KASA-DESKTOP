package r0;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: compiled from: ExceptionPassthroughInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("POOL")
    private static final Queue<c> f87413c = j.f(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f87414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f87415b;

    c() {
    }

    @NonNull
    public static c b(@NonNull InputStream inputStream) {
        c cVarPoll;
        Queue<c> queue = f87413c;
        synchronized (queue) {
            cVarPoll = queue.poll();
        }
        if (cVarPoll == null) {
            cVarPoll = new c();
        }
        cVarPoll.c(inputStream);
        return cVarPoll;
    }

    @Nullable
    public IOException a() {
        return this.f87415b;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f87414a.available();
    }

    void c(@NonNull InputStream inputStream) {
        this.f87414a = inputStream;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f87414a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i11) {
        this.f87414a.mark(i11);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f87414a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f87414a.read();
        } catch (IOException e11) {
            this.f87415b = e11;
            throw e11;
        }
    }

    public void release() {
        this.f87415b = null;
        this.f87414a = null;
        Queue<c> queue = f87413c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f87414a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        try {
            return this.f87414a.skip(j11);
        } catch (IOException e11) {
            this.f87415b = e11;
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f87414a.read(bArr);
        } catch (IOException e11) {
            this.f87415b = e11;
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        try {
            return this.f87414a.read(bArr, i11, i12);
        } catch (IOException e11) {
            this.f87415b = e11;
            throw e11;
        }
    }
}
