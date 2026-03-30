package io.netty.util;

/* JADX INFO: loaded from: classes7.dex */
public interface ReferenceCounted {
    int refCnt();

    boolean release();

    boolean release(int i11);

    ReferenceCounted retain();

    ReferenceCounted retain(int i11);

    ReferenceCounted touch();

    ReferenceCounted touch(Object obj);
}
