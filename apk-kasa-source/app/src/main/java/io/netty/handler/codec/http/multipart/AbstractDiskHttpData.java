package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractDiskHttpData extends AbstractHttpData {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) AbstractDiskHttpData.class);
    private File file;
    private FileChannel fileChannel;
    private boolean isRenamed;

    protected AbstractDiskHttpData(String str, Charset charset, long j11) {
        super(str, charset, j11);
    }

    private static byte[] readFrom(File file) throws IOException {
        long length = file.length();
        if (length > 2147483647L) {
            throw new IllegalArgumentException("File too big to be loaded in memory");
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        byte[] bArr = new byte[(int) length];
        try {
            FileChannel channel = randomAccessFile.getChannel();
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            for (int i11 = 0; i11 < length; i11 += channel.read(byteBufferWrap)) {
            }
            return bArr;
        } finally {
            randomAccessFile.close();
        }
    }

    private File tempFile() throws IOException {
        String postfix;
        String diskFilename = getDiskFilename();
        if (diskFilename != null) {
            postfix = '_' + diskFilename;
        } else {
            postfix = getPostfix();
        }
        File fileCreateTempFile = getBaseDirectory() == null ? File.createTempFile(getPrefix(), postfix) : File.createTempFile(getPrefix(), postfix, new File(getBaseDirectory()));
        if (deleteOnExit()) {
            fileCreateTempFile.deleteOnExit();
        }
        return fileCreateTempFile;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void addContent(ByteBuf byteBuf, boolean z11) throws IOException {
        if (byteBuf != null) {
            try {
                int i11 = byteBuf.readableBytes();
                long j11 = i11;
                checkSize(this.size + j11);
                long j12 = this.definedSize;
                if (j12 > 0 && j12 < this.size + j11) {
                    throw new IOException("Out of size: " + (this.size + j11) + " > " + this.definedSize);
                }
                if (this.file == null) {
                    this.file = tempFile();
                }
                if (this.fileChannel == null) {
                    this.fileChannel = new RandomAccessFile(this.file, "rw").getChannel();
                }
                int i12 = byteBuf.readerIndex();
                FileChannel fileChannel = this.fileChannel;
                byteBuf.getBytes(i12, fileChannel, fileChannel.position(), i11);
                this.size += j11;
                byteBuf.readerIndex(byteBuf.readerIndex() + 0);
            } finally {
                byteBuf.release();
            }
        }
        if (!z11) {
            ObjectUtil.checkNotNull(byteBuf, "buffer");
            return;
        }
        if (this.file == null) {
            this.file = tempFile();
        }
        if (this.fileChannel == null) {
            this.fileChannel = new RandomAccessFile(this.file, "rw").getChannel();
        }
        try {
            this.fileChannel.force(false);
            this.fileChannel.close();
            this.fileChannel = null;
            setCompleted();
        } catch (Throwable th2) {
            this.fileChannel.close();
            throw th2;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0012 -> B:15:0x0027). Please report as a decompilation issue!!! */
    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void delete() {
        FileChannel fileChannel = this.fileChannel;
        if (fileChannel != null) {
            try {
                try {
                    try {
                        fileChannel.force(false);
                        this.fileChannel.close();
                    } catch (Throwable th2) {
                        try {
                            this.fileChannel.close();
                        } catch (IOException e11) {
                            logger.warn("Failed to close a file.", (Throwable) e11);
                        }
                        throw th2;
                    }
                } catch (IOException e12) {
                    logger.warn("Failed to force.", (Throwable) e12);
                    this.fileChannel.close();
                }
            } catch (IOException e13) {
                logger.warn("Failed to close a file.", (Throwable) e13);
            }
            this.fileChannel = null;
        }
        if (this.isRenamed) {
            return;
        }
        File file = this.file;
        if (file != null && file.exists() && !this.file.delete()) {
            logger.warn("Failed to delete: {}", this.file);
        }
        this.file = null;
    }

    protected abstract boolean deleteOnExit();

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public byte[] get() throws IOException {
        File file = this.file;
        return file == null ? EmptyArrays.EMPTY_BYTES : readFrom(file);
    }

    protected abstract String getBaseDirectory();

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public ByteBuf getByteBuf() throws IOException {
        File file = this.file;
        return file == null ? Unpooled.EMPTY_BUFFER : Unpooled.wrappedBuffer(readFrom(file));
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public ByteBuf getChunk(int i11) throws IOException {
        if (this.file == null || i11 == 0) {
            return Unpooled.EMPTY_BUFFER;
        }
        if (this.fileChannel == null) {
            this.fileChannel = new RandomAccessFile(this.file, "r").getChannel();
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i11);
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            try {
                int i13 = this.fileChannel.read(byteBufferAllocate);
                if (i13 == -1) {
                    break;
                }
                i12 += i13;
            } finally {
                this.fileChannel.close();
                this.fileChannel = null;
            }
        }
        if (i12 == 0) {
            return Unpooled.EMPTY_BUFFER;
        }
        byteBufferAllocate.flip();
        ByteBuf byteBufWrappedBuffer = Unpooled.wrappedBuffer(byteBufferAllocate);
        byteBufWrappedBuffer.readerIndex(0);
        byteBufWrappedBuffer.writerIndex(i12);
        return byteBufWrappedBuffer;
    }

    protected abstract String getDiskFilename();

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public File getFile() throws IOException {
        return this.file;
    }

    protected abstract String getPostfix();

    protected abstract String getPrefix();

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public String getString() throws IOException {
        return getString(HttpConstants.DEFAULT_CHARSET);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public boolean isInMemory() {
        return false;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public boolean renameTo(File file) throws Throwable {
        Throwable th2;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        IOException iOException;
        ObjectUtil.checkNotNull(file, "dest");
        File file2 = this.file;
        if (file2 == null) {
            throw new IOException("No file defined so cannot be renamed");
        }
        if (file2.renameTo(file)) {
            this.file = file;
            this.isRenamed = true;
            return true;
        }
        IOException iOException2 = null;
        long jTransferTo = 0;
        try {
            randomAccessFile = new RandomAccessFile(this.file, "r");
            try {
                randomAccessFile2 = new RandomAccessFile(file, "rw");
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    FileChannel channel2 = randomAccessFile2.getChannel();
                    long j11 = 8196;
                    while (true) {
                        long j12 = this.size;
                        if (jTransferTo < j12) {
                            long j13 = j11 < j12 - jTransferTo ? j12 - jTransferTo : j11;
                            jTransferTo += channel.transferTo(jTransferTo, j13, channel2);
                            j11 = j13;
                        } else {
                            try {
                                break;
                            } catch (IOException e11) {
                                iOException2 = e11;
                            }
                        }
                    }
                    randomAccessFile.close();
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e12) {
                        iOException = e12;
                        if (iOException2 == null) {
                            iOException2 = iOException;
                        } else {
                            logger.warn("Multiple exceptions detected, the following will be suppressed {}", (Throwable) iOException);
                        }
                    }
                } catch (IOException e13) {
                    e = e13;
                    iOException2 = e;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e14) {
                            logger.warn("Multiple exceptions detected, the following will be suppressed {}", (Throwable) e14);
                        }
                    }
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.close();
                        } catch (IOException e15) {
                            iOException = e15;
                            logger.warn("Multiple exceptions detected, the following will be suppressed {}", (Throwable) iOException);
                        }
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e16) {
                            iOException2 = e16;
                        }
                    }
                    if (randomAccessFile2 == null) {
                        throw th2;
                    }
                    try {
                        randomAccessFile2.close();
                        throw th2;
                    } catch (IOException e17) {
                        if (iOException2 == null) {
                            throw th2;
                        }
                        logger.warn("Multiple exceptions detected, the following will be suppressed {}", (Throwable) e17);
                        throw th2;
                    }
                }
            } catch (IOException e18) {
                e = e18;
                randomAccessFile2 = null;
            } catch (Throwable th4) {
                th2 = th4;
                randomAccessFile2 = null;
            }
        } catch (IOException e19) {
            e = e19;
            randomAccessFile = null;
            randomAccessFile2 = null;
        } catch (Throwable th5) {
            th2 = th5;
            randomAccessFile = null;
            randomAccessFile2 = null;
        }
        if (iOException2 != null) {
            throw iOException2;
        }
        if (jTransferTo != this.size) {
            if (file.delete()) {
                return false;
            }
            logger.warn("Failed to delete: {}", file);
            return false;
        }
        if (!this.file.delete()) {
            logger.warn("Failed to delete: {}", this.file);
        }
        this.file = file;
        this.isRenamed = true;
        return true;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(ByteBuf byteBuf) throws IOException {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        try {
            long j11 = byteBuf.readableBytes();
            this.size = j11;
            checkSize(j11);
            long j12 = this.definedSize;
            if (j12 > 0 && j12 < this.size) {
                throw new IOException("Out of size: " + this.size + " > " + this.definedSize);
            }
            if (this.file == null) {
                this.file = tempFile();
            }
            if (byteBuf.readableBytes() == 0) {
                if (!this.file.createNewFile()) {
                    if (this.file.length() == 0) {
                        return;
                    }
                    if (!this.file.delete() || !this.file.createNewFile()) {
                        throw new IOException("file exists already: " + this.file);
                    }
                }
                return;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.file, "rw");
            try {
                randomAccessFile.setLength(0L);
                FileChannel channel = randomAccessFile.getChannel();
                ByteBuffer byteBufferNioBuffer = byteBuf.nioBuffer();
                int iWrite = 0;
                while (iWrite < this.size) {
                    iWrite += channel.write(byteBufferNioBuffer);
                }
                byteBuf.readerIndex(byteBuf.readerIndex() + iWrite);
                channel.force(false);
                randomAccessFile.close();
                setCompleted();
            } catch (Throwable th2) {
                randomAccessFile.close();
                throw th2;
            }
        } finally {
            byteBuf.release();
        }
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public HttpData touch() {
        return this;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public String getString(Charset charset) throws IOException {
        File file = this.file;
        return file == null ? "" : charset == null ? new String(readFrom(file), HttpConstants.DEFAULT_CHARSET.name()) : new String(readFrom(file), charset.name());
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.ReferenceCounted
    public HttpData touch(Object obj) {
        return this;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(File file) throws IOException {
        long length = file.length();
        checkSize(length);
        this.size = length;
        if (this.file != null) {
            delete();
        }
        this.file = file;
        this.isRenamed = true;
        setCompleted();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(InputStream inputStream) throws IOException {
        ObjectUtil.checkNotNull(inputStream, "inputStream");
        if (this.file != null) {
            delete();
        }
        this.file = tempFile();
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.file, "rw");
        try {
            randomAccessFile.setLength(0L);
            FileChannel channel = randomAccessFile.getChannel();
            byte[] bArr = new byte[16384];
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i11 = inputStream.read(bArr);
            int iWrite = 0;
            while (i11 > 0) {
                byteBufferWrap.position(i11).flip();
                iWrite += channel.write(byteBufferWrap);
                checkSize(iWrite);
                i11 = inputStream.read(bArr);
            }
            channel.force(false);
            randomAccessFile.close();
            long j11 = iWrite;
            this.size = j11;
            long j12 = this.definedSize;
            if (j12 > 0 && j12 < j11) {
                if (!this.file.delete()) {
                    logger.warn("Failed to delete: {}", this.file);
                }
                this.file = null;
                throw new IOException("Out of size: " + this.size + " > " + this.definedSize);
            }
            this.isRenamed = true;
            setCompleted();
        } catch (Throwable th2) {
            randomAccessFile.close();
            throw th2;
        }
    }
}
