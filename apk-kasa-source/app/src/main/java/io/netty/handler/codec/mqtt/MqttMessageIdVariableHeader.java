package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class MqttMessageIdVariableHeader {
    private final int messageId;

    private MqttMessageIdVariableHeader(int i11) {
        this.messageId = i11;
    }

    public static MqttMessageIdVariableHeader from(int i11) {
        if (i11 >= 1 && i11 <= 65535) {
            return new MqttMessageIdVariableHeader(i11);
        }
        throw new IllegalArgumentException("messageId: " + i11 + " (expected: 1 ~ 65535)");
    }

    public int messageId() {
        return this.messageId;
    }

    public String toString() {
        return StringUtil.simpleClassName(this) + "[messageId=" + this.messageId + ']';
    }
}
