package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.ObjectUtil;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractMemoryHttpData extends AbstractHttpData {
    private ByteBuf byteBuf;
    private int chunkPosition;

    protected AbstractMemoryHttpData(String str, Charset charset, long j11) {
        super(str, charset, j11);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void addContent(ByteBuf byteBuf, boolean z11) throws IOException {
        if (byteBuf != null) {
            long j11 = byteBuf.readableBytes();
            checkSize(this.size + j11);
            long j12 = this.definedSize;
            if (j12 > 0 && j12 < this.size + j11) {
                throw new IOException("Out of size: " + (this.size + j11) + " > " + this.definedSize);
            }
            this.size += j11;
            ByteBuf byteBuf2 = this.byteBuf;
            if (byteBuf2 == null) {
                this.byteBuf = byteBuf;
            } else if (byteBuf2 instanceof CompositeByteBuf) {
                ((CompositeByteBuf) byteBuf2).addComponent(true, byteBuf);
            } else {
                CompositeByteBuf compositeByteBufCompositeBuffer = Unpooled.compositeBuffer(Integer.MAX_VALUE);
                compositeByteBufCompositeBuffer.addComponents(true, this.byteBuf, byteBuf);
                this.byteBuf = compositeByteBufCompositeBuffer;
            }
        }
        if (z11) {
            setCompleted();
        } else {
            ObjectUtil.checkNotNull(byteBuf, "buffer");
        }
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void delete() {
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf != null) {
            byteBuf.release();
            this.byteBuf = null;
        }
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public byte[] get() {
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf == null) {
            return Unpooled.EMPTY_BUFFER.array();
        }
        byte[] bArr = new byte[byteBuf.readableBytes()];
        ByteBuf byteBuf2 = this.byteBuf;
        byteBuf2.getBytes(byteBuf2.readerIndex(), bArr);
        return bArr;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public ByteBuf getByteBuf() {
        return this.byteBuf;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public ByteBuf getChunk(int i11) throws IOException {
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf == null || i11 == 0 || byteBuf.readableBytes() == 0) {
            this.chunkPosition = 0;
            return Unpooled.EMPTY_BUFFER;
        }
        int i12 = this.byteBuf.readableBytes();
        int i13 = this.chunkPosition;
        int i14 = i12 - i13;
        if (i14 == 0) {
            this.chunkPosition = 0;
            return Unpooled.EMPTY_BUFFER;
        }
        if (i14 < i11) {
            i11 = i14;
        }
        ByteBuf byteBufRetainedSlice = this.byteBuf.retainedSlice(i13, i11);
        this.chunkPosition += i11;
        return byteBufRetainedSlice;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public File getFile() throws IOException {
        throw new IOException("Not represented by a file");
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public String getString() {
        return getString(HttpConstants.DEFAULT_CHARSET);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public boolean isInMemory() {
        return true;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public boolean renameTo(File file) throws IOException {
        int iWrite;
        ObjectUtil.checkNotNull(file, "dest");
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf == null) {
            if (file.createNewFile()) {
                return true;
            }
            throw new IOException("file exists already: " + file);
        }
        int i11 = byteBuf.readableBytes();
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                if (this.byteBuf.nioBufferCount() == 1) {
                    ByteBuffer byteBufferNioBuffer = this.byteBuf.nioBuffer();
                    iWrite = 0;
                    while (iWrite < i11) {
                        iWrite += channel.write(byteBufferNioBuffer);
                    }
                } else {
                    ByteBuffer[] byteBufferArrNioBuffers = this.byteBuf.nioBuffers();
                    iWrite = 0;
                    while (iWrite < i11) {
                        iWrite = (int) (((long) iWrite) + channel.write(byteBufferArrNioBuffers));
                    }
                }
                channel.force(false);
                return iWrite == i11;
            } finally {
                channel.close();
            }
        } finally {
            randomAccessFile.close();
        }
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(ByteBuf byteBuf) throws IOException {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        long j11 = byteBuf.readableBytes();
        checkSize(j11);
        long j12 = this.definedSize;
        if (j12 > 0 && j12 < j11) {
            throw new IOException("Out of size: " + j11 + " > " + this.definedSize);
        }
        ByteBuf byteBuf2 = this.byteBuf;
        if (byteBuf2 != null) {
            byteBuf2.release();
        }
        this.byteBuf = byteBuf;
        this.size = j11;
        setCompleted();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public String getString(Charset charset) {
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf == null) {
            return "";
        }
        if (charset == null) {
            charset = HttpConstants.DEFAULT_CHARSET;
        }
        return byteBuf.toString(charset);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public HttpData touch() {
        return touch((Object) null);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.ReferenceCounted
    public HttpData touch(Object obj) {
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf != null) {
            byteBuf.touch(obj);
        }
        return this;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(InputStream inputStream) throws IOException {
        ObjectUtil.checkNotNull(inputStream, "inputStream");
        byte[] bArr = new byte[16384];
        ByteBuf byteBufBuffer = Unpooled.buffer();
        try {
            int i11 = inputStream.read(bArr);
            int i12 = 0;
            while (i11 > 0) {
                byteBufBuffer.writeBytes(bArr, 0, i11);
                i12 += i11;
                checkSize(i12);
                i11 = inputStream.read(bArr);
            }
            long j11 = i12;
            this.size = j11;
            long j12 = this.definedSize;
            if (j12 > 0 && j12 < j11) {
                byteBufBuffer.release();
                throw new IOException("Out of size: " + this.size + " > " + this.definedSize);
            }
            ByteBuf byteBuf = this.byteBuf;
            if (byteBuf != null) {
                byteBuf.release();
            }
            this.byteBuf = byteBufBuffer;
            setCompleted();
        } catch (IOException e11) {
            byteBufBuffer.release();
            throw e11;
        }
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(File file) throws IOException {
        ObjectUtil.checkNotNull(file, "file");
        long length = file.length();
        if (length <= 2147483647L) {
            checkSize(length);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[(int) length]);
                    for (int i11 = 0; i11 < length; i11 += channel.read(byteBufferWrap)) {
                    }
                    randomAccessFile.close();
                    byteBufferWrap.flip();
                    ByteBuf byteBuf = this.byteBuf;
                    if (byteBuf != null) {
                        byteBuf.release();
                    }
                    this.byteBuf = Unpooled.wrappedBuffer(Integer.MAX_VALUE, byteBufferWrap);
                    this.size = length;
                    setCompleted();
                    return;
                } finally {
                    channel.close();
                }
            } catch (Throwable th2) {
                randomAccessFile.close();
                throw th2;
            }
        }
        throw new IllegalArgumentException("File too big to be loaded in memory");
    }
}
