package io.netty.handler.stream;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: loaded from: classes7.dex */
public class ChunkedNioFile implements ChunkedInput<ByteBuf> {
    private final int chunkSize;
    private final long endOffset;

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private final FileChannel f78760in;
    private long offset;
    private final long startOffset;

    public ChunkedNioFile(File file) throws IOException {
        this(new RandomAccessFile(file, "r").getChannel());
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public void close() throws Exception {
        this.f78760in.close();
    }

    public long currentOffset() {
        return this.offset;
    }

    public long endOffset() {
        return this.endOffset;
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public boolean isEndOfInput() throws Exception {
        return this.offset >= this.endOffset || !this.f78760in.isOpen();
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public long length() {
        return this.endOffset - this.startOffset;
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public long progress() {
        return this.offset - this.startOffset;
    }

    public long startOffset() {
        return this.startOffset;
    }

    public ChunkedNioFile(File file, int i11) throws IOException {
        this(new RandomAccessFile(file, "r").getChannel(), i11);
    }

    public ChunkedNioFile(FileChannel fileChannel) throws IOException {
        this(fileChannel, 8192);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.stream.ChunkedInput
    @Deprecated
    public ByteBuf readChunk(ChannelHandlerContext channelHandlerContext) throws Exception {
        return readChunk(channelHandlerContext.alloc());
    }

    public ChunkedNioFile(FileChannel fileChannel, int i11) throws IOException {
        this(fileChannel, 0L, fileChannel.size(), i11);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.stream.ChunkedInput
    public ByteBuf readChunk(ByteBufAllocator byteBufAllocator) throws Exception {
        long j11 = this.offset;
        long j12 = this.endOffset;
        if (j11 >= j12) {
            return null;
        }
        int iMin = (int) Math.min(this.chunkSize, j12 - j11);
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(iMin);
        int i11 = 0;
        do {
            try {
                int iWriteBytes = byteBufBuffer.writeBytes(this.f78760in, ((long) i11) + j11, iMin - i11);
                if (iWriteBytes < 0) {
                    break;
                }
                i11 += iWriteBytes;
            } catch (Throwable th2) {
                byteBufBuffer.release();
                throw th2;
            }
        } while (i11 != iMin);
        this.offset += (long) i11;
        return byteBufBuffer;
    }

    public ChunkedNioFile(FileChannel fileChannel, long j11, long j12, int i11) throws IOException {
        ObjectUtil.checkNotNull(fileChannel, "in");
        ObjectUtil.checkPositiveOrZero(j11, "offset");
        ObjectUtil.checkPositiveOrZero(j12, Name.LENGTH);
        ObjectUtil.checkPositive(i11, "chunkSize");
        if (fileChannel.isOpen()) {
            this.f78760in = fileChannel;
            this.chunkSize = i11;
            this.startOffset = j11;
            this.offset = j11;
            this.endOffset = j11 + j12;
            return;
        }
        throw new ClosedChannelException();
    }
}
