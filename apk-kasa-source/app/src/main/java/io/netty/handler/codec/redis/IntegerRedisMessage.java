package io.netty.handler.codec.redis;

import io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class IntegerRedisMessage implements a {
    private final long value;

    public IntegerRedisMessage(long j11) {
        this.value = j11;
    }

    public String toString() {
        return StringUtil.simpleClassName(this) + "[value=" + this.value + ']';
    }

    public long value() {
        return this.value;
    }
}
