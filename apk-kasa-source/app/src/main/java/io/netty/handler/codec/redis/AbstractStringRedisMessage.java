package io.netty.handler.codec.redis;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractStringRedisMessage implements a {
    private final String content;

    AbstractStringRedisMessage(String str) {
        this.content = (String) ObjectUtil.checkNotNull(str, FirebaseAnalytics.Param.CONTENT);
    }

    public final String content() {
        return this.content;
    }

    public String toString() {
        return StringUtil.simpleClassName(this) + "[content=" + this.content + ']';
    }
}
