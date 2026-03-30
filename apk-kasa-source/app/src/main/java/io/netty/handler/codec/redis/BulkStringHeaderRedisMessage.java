package io.netty.handler.codec.redis;

/* JADX INFO: loaded from: classes7.dex */
public class BulkStringHeaderRedisMessage implements a {
    private final int bulkStringLength;

    public BulkStringHeaderRedisMessage(int i11) {
        if (i11 > 0) {
            this.bulkStringLength = i11;
            return;
        }
        throw new RedisCodecException("bulkStringLength: " + i11 + " (expected: > 0)");
    }

    public final int bulkStringLength() {
        return this.bulkStringLength;
    }

    public boolean isNull() {
        return this.bulkStringLength == -1;
    }
}
