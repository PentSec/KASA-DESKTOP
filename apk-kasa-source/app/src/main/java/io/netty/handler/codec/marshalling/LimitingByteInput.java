package io.netty.handler.codec.marshalling;

import java.io.IOException;
import org.jboss.marshalling.ByteInput;

/* JADX INFO: loaded from: classes7.dex */
class LimitingByteInput implements ByteInput {
    private static final TooBigObjectException EXCEPTION = new TooBigObjectException();
    private final ByteInput input;
    private final long limit;
    private long read;

    static final class TooBigObjectException extends IOException {
        private static final long serialVersionUID = 1;

        TooBigObjectException() {
        }
    }

    LimitingByteInput(ByteInput byteInput, long j11) {
        if (j11 <= 0) {
            throw new IllegalArgumentException("The limit MUST be > 0");
        }
        this.input = byteInput;
        this.limit = j11;
    }

    private int readable(int i11) {
        return (int) Math.min(i11, this.limit - this.read);
    }

    public int available() throws IOException {
        return readable(this.input.available());
    }

    public int read() throws IOException {
        if (readable(1) <= 0) {
            throw EXCEPTION;
        }
        int i11 = this.input.read();
        this.read++;
        return i11;
    }

    public long skip(long j11) throws IOException {
        int i11 = readable((int) j11);
        if (i11 <= 0) {
            throw EXCEPTION;
        }
        long jSkip = this.input.skip(i11);
        this.read += jSkip;
        return jSkip;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = readable(i12);
        if (i13 > 0) {
            int i14 = this.input.read(bArr, i11, i13);
            this.read += (long) i14;
            return i14;
        }
        throw EXCEPTION;
    }

    public void close() throws IOException {
    }
}
