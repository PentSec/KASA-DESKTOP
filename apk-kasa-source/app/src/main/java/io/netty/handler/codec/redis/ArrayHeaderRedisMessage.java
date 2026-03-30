package io.netty.handler.codec.redis;

import io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public class ArrayHeaderRedisMessage implements a {
    private final long length;

    public ArrayHeaderRedisMessage(long j11) {
        if (j11 >= -1) {
            this.length = j11;
            return;
        }
        throw new RedisCodecException("length: " + j11 + " (expected: >= -1)");
    }

    public boolean isNull() {
        return this.length == -1;
    }

    public final long length() {
        return this.length;
    }

    public String toString() {
        return StringUtil.simpleClassName(this) + "[length=" + this.length + ']';
    }
}
