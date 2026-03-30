package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.util.CharsetUtil;

/* JADX INFO: loaded from: classes7.dex */
final class DnsCodecUtil {
    private DnsCodecUtil() {
    }

    static String decodeDomainName(ByteBuf byteBuf) {
        int iWriterIndex = byteBuf.writerIndex();
        int i11 = byteBuf.readableBytes();
        if (i11 == 0) {
            return ".";
        }
        StringBuilder sb2 = new StringBuilder(i11 << 1);
        int i12 = -1;
        int i13 = 0;
        while (byteBuf.isReadable()) {
            short unsignedByte = byteBuf.readUnsignedByte();
            if (!((unsignedByte & 192) == 192)) {
                if (unsignedByte == 0) {
                    break;
                }
                if (!byteBuf.isReadable(unsignedByte)) {
                    throw new CorruptedFrameException("truncated label in a name");
                }
                sb2.append(byteBuf.toString(byteBuf.readerIndex(), unsignedByte, CharsetUtil.UTF_8));
                sb2.append('.');
                byteBuf.skipBytes(unsignedByte);
            } else {
                if (i12 == -1) {
                    i12 = byteBuf.readerIndex() + 1;
                }
                if (!byteBuf.isReadable()) {
                    throw new CorruptedFrameException("truncated pointer in a name");
                }
                int unsignedByte2 = ((unsignedByte & 63) << 8) | byteBuf.readUnsignedByte();
                if (unsignedByte2 >= iWriterIndex) {
                    throw new CorruptedFrameException("name has an out-of-range pointer");
                }
                byteBuf.readerIndex(unsignedByte2);
                i13 += 2;
                if (i13 >= iWriterIndex) {
                    throw new CorruptedFrameException("name contains a loop.");
                }
            }
        }
        if (i12 != -1) {
            byteBuf.readerIndex(i12);
        }
        if (sb2.length() == 0) {
            return ".";
        }
        if (sb2.charAt(sb2.length() - 1) != '.') {
            sb2.append('.');
        }
        return sb2.toString();
    }

    static ByteBuf decompressDomainName(ByteBuf byteBuf) {
        String strDecodeDomainName = decodeDomainName(byteBuf);
        ByteBuf byteBufBuffer = byteBuf.alloc().buffer(strDecodeDomainName.length() << 1);
        encodeDomainName(strDecodeDomainName, byteBufBuffer);
        return byteBufBuffer;
    }

    static void encodeDomainName(String str, ByteBuf byteBuf) {
        if (".".equals(str)) {
            byteBuf.writeByte(0);
            return;
        }
        for (String str2 : str.split("\\.")) {
            int length = str2.length();
            if (length == 0) {
                break;
            }
            byteBuf.writeByte(length);
            ByteBufUtil.writeAscii(byteBuf, str2);
        }
        byteBuf.writeByte(0);
    }
}
