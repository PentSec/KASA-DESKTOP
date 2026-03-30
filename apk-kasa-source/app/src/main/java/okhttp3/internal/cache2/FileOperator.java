package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.Buffer;

/* JADX INFO: loaded from: classes8.dex */
final class FileOperator {
    private final FileChannel fileChannel;

    FileOperator(FileChannel fileChannel) {
        this.fileChannel = fileChannel;
    }

    public void read(long j11, Buffer buffer, long j12) throws IOException {
        if (j12 < 0) {
            throw new IndexOutOfBoundsException();
        }
        while (j12 > 0) {
            long jTransferTo = this.fileChannel.transferTo(j11, j12, buffer);
            j11 += jTransferTo;
            j12 -= jTransferTo;
        }
    }

    public void write(long j11, Buffer buffer, long j12) throws IOException {
        if (j12 < 0 || j12 > buffer.size()) {
            throw new IndexOutOfBoundsException();
        }
        while (j12 > 0) {
            long jTransferFrom = this.fileChannel.transferFrom(buffer, j11, j12);
            j11 += jTransferFrom;
            j12 -= jTransferFrom;
        }
    }
}
