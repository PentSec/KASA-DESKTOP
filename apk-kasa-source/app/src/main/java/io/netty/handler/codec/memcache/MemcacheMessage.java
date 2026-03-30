package io.netty.handler.codec.memcache;

import io.netty.util.ReferenceCounted;

/* JADX INFO: loaded from: classes7.dex */
public interface MemcacheMessage extends a, ReferenceCounted {
    MemcacheMessage retain();

    MemcacheMessage retain(int i11);

    MemcacheMessage touch();

    MemcacheMessage touch(Object obj);
}
