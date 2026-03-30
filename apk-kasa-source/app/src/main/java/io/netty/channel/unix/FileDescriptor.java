package io.netty.channel.unix;

import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import io.netty.util.internal.ObjectUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
public class FileDescriptor {
    private static final int STATE_ALL_MASK = 7;
    private static final int STATE_CLOSED_MASK = 1;
    private static final int STATE_INPUT_SHUTDOWN_MASK = 2;
    private static final int STATE_OUTPUT_SHUTDOWN_MASK = 4;
    private static final AtomicIntegerFieldUpdater<FileDescriptor> stateUpdater = AtomicIntegerFieldUpdater.newUpdater(FileDescriptor.class, DefaultStatesBean.KEY_STATE);

    /* JADX INFO: renamed from: fd, reason: collision with root package name */
    final int f78722fd;
    volatile int state;

    public FileDescriptor(int i11) {
        ObjectUtil.checkPositiveOrZero(i11, "fd");
        this.f78722fd = i11;
    }

    private static native int close(int i11);

    public static FileDescriptor from(String str) throws IOException {
        int iOpen = open((String) ObjectUtil.checkNotNull(str, "path"));
        if (iOpen >= 0) {
            return new FileDescriptor(iOpen);
        }
        throw Errors.newIOException("open", iOpen);
    }

    static int inputShutdown(int i11) {
        return i11 | 2;
    }

    static boolean isClosed(int i11) {
        return (i11 & 1) != 0;
    }

    static boolean isInputShutdown(int i11) {
        return (i11 & 2) != 0;
    }

    static boolean isOutputShutdown(int i11) {
        return (i11 & 4) != 0;
    }

    private static native long newPipe();

    private static native int open(String str);

    static int outputShutdown(int i11) {
        return i11 | 4;
    }

    public static FileDescriptor[] pipe() throws IOException {
        long jNewPipe = newPipe();
        if (jNewPipe >= 0) {
            return new FileDescriptor[]{new FileDescriptor((int) (jNewPipe >>> 32)), new FileDescriptor((int) jNewPipe)};
        }
        throw Errors.newIOException("newPipe", (int) jNewPipe);
    }

    private static native int read(int i11, ByteBuffer byteBuffer, int i12, int i13);

    private static native int readAddress(int i11, long j11, int i12, int i13);

    private static native int write(int i11, ByteBuffer byteBuffer, int i12, int i13);

    private static native int writeAddress(int i11, long j11, int i12, int i13);

    private static native long writev(int i11, ByteBuffer[] byteBufferArr, int i12, int i13, long j11);

    private static native long writevAddresses(int i11, long j11, int i12);

    final boolean casState(int i11, int i12) {
        return stateUpdater.compareAndSet(this, i11, i12);
    }

    public void close() throws IOException {
        int i11;
        do {
            i11 = this.state;
            if (isClosed(i11)) {
                return;
            }
        } while (!casState(i11, i11 | 7));
        int iClose = close(this.f78722fd);
        if (iClose < 0) {
            throw Errors.newIOException("close", iClose);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FileDescriptor) && this.f78722fd == ((FileDescriptor) obj).f78722fd;
    }

    public int hashCode() {
        return this.f78722fd;
    }

    public final int intValue() {
        return this.f78722fd;
    }

    public boolean isOpen() {
        return !isClosed(this.state);
    }

    public final int read(ByteBuffer byteBuffer, int i11, int i12) throws IOException {
        int i13 = read(this.f78722fd, byteBuffer, i11, i12);
        if (i13 > 0) {
            return i13;
        }
        if (i13 == 0) {
            return -1;
        }
        return Errors.ioResult("read", i13);
    }

    public final int readAddress(long j11, int i11, int i12) throws IOException {
        int address = readAddress(this.f78722fd, j11, i11, i12);
        if (address > 0) {
            return address;
        }
        if (address == 0) {
            return -1;
        }
        return Errors.ioResult("readAddress", address);
    }

    public String toString() {
        return "FileDescriptor{fd=" + this.f78722fd + '}';
    }

    public final int write(ByteBuffer byteBuffer, int i11, int i12) throws IOException {
        int iWrite = write(this.f78722fd, byteBuffer, i11, i12);
        return iWrite >= 0 ? iWrite : Errors.ioResult("write", iWrite);
    }

    public final int writeAddress(long j11, int i11, int i12) throws IOException {
        int iWriteAddress = writeAddress(this.f78722fd, j11, i11, i12);
        return iWriteAddress >= 0 ? iWriteAddress : Errors.ioResult("writeAddress", iWriteAddress);
    }

    public final long writev(ByteBuffer[] byteBufferArr, int i11, int i12, long j11) throws IOException {
        long jWritev = writev(this.f78722fd, byteBufferArr, i11, Math.min(Limits.IOV_MAX, i12), j11);
        return jWritev >= 0 ? jWritev : Errors.ioResult("writev", (int) jWritev);
    }

    public final long writevAddresses(long j11, int i11) throws IOException {
        long jWritevAddresses = writevAddresses(this.f78722fd, j11, i11);
        return jWritevAddresses >= 0 ? jWritevAddresses : Errors.ioResult("writevAddresses", (int) jWritevAddresses);
    }

    public static FileDescriptor from(File file) throws IOException {
        return from(((File) ObjectUtil.checkNotNull(file, "file")).getPath());
    }
}
