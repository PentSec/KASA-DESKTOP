package io.netty.handler.codec.redis;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public enum RedisMessageType {
    INLINE_COMMAND(null, true),
    SIMPLE_STRING((byte) 43, true),
    ERROR((byte) 45, true),
    INTEGER(Byte.valueOf(HttpConstants.COLON), true),
    BULK_STRING(Byte.valueOf(BinaryMemcacheOpcodes.GATKQ), false),
    ARRAY_HEADER((byte) 42, false);

    private final boolean inline;
    private final Byte value;

    RedisMessageType(Byte b11, boolean z11) {
        this.value = b11;
        this.inline = z11;
    }

    public static RedisMessageType readFrom(ByteBuf byteBuf, boolean z11) {
        int i11 = byteBuf.readerIndex();
        RedisMessageType redisMessageTypeValueOf = valueOf(byteBuf.readByte());
        if (redisMessageTypeValueOf == INLINE_COMMAND) {
            if (!z11) {
                throw new RedisCodecException("Decoding of inline commands is disabled");
            }
            byteBuf.readerIndex(i11);
        }
        return redisMessageTypeValueOf;
    }

    public boolean isInline() {
        return this.inline;
    }

    public int length() {
        return this.value != null ? 1 : 0;
    }

    public void writeTo(ByteBuf byteBuf) {
        Byte b11 = this.value;
        if (b11 == null) {
            return;
        }
        byteBuf.writeByte(b11.byteValue());
    }

    private static RedisMessageType valueOf(byte b11) {
        return b11 != 36 ? b11 != 45 ? b11 != 58 ? b11 != 42 ? b11 != 43 ? INLINE_COMMAND : SIMPLE_STRING : ARRAY_HEADER : INTEGER : ERROR : BULK_STRING;
    }
}
