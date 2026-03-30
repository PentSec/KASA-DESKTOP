package io.netty.handler.codec.http2;

import io.netty.util.collection.CharObjectHashMap;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class Http2Settings extends CharObjectHashMap<Long> {
    private static final int DEFAULT_CAPACITY = 13;
    private static final Long FALSE = 0L;
    private static final Long TRUE = 1L;

    public Http2Settings() {
        this(13);
    }

    public static Http2Settings defaultSettings() {
        return new Http2Settings().maxHeaderListSize(8192L);
    }

    private static void verifyStandardSetting(int i11, Long l11) {
        ObjectUtil.checkNotNull(l11, "value");
        switch (i11) {
            case 1:
                if (l11.longValue() < 0 || l11.longValue() > 4294967295L) {
                    throw new IllegalArgumentException("Setting HEADER_TABLE_SIZE is invalid: " + l11);
                }
                return;
            case 2:
                if (l11.longValue() == 0 || l11.longValue() == 1) {
                    return;
                }
                throw new IllegalArgumentException("Setting ENABLE_PUSH is invalid: " + l11);
            case 3:
                if (l11.longValue() < 0 || l11.longValue() > 4294967295L) {
                    throw new IllegalArgumentException("Setting MAX_CONCURRENT_STREAMS is invalid: " + l11);
                }
                return;
            case 4:
                if (l11.longValue() < 0 || l11.longValue() > 2147483647L) {
                    throw new IllegalArgumentException("Setting INITIAL_WINDOW_SIZE is invalid: " + l11);
                }
                return;
            case 5:
                if (Http2CodecUtil.isMaxFrameSizeValid(l11.intValue())) {
                    return;
                }
                throw new IllegalArgumentException("Setting MAX_FRAME_SIZE is invalid: " + l11);
            case 6:
                if (l11.longValue() < 0 || l11.longValue() > 4294967295L) {
                    throw new IllegalArgumentException("Setting MAX_HEADER_LIST_SIZE is invalid: " + l11);
                }
                return;
            default:
                return;
        }
    }

    public Http2Settings copyFrom(Http2Settings http2Settings) {
        clear();
        putAll(http2Settings);
        return this;
    }

    public Integer getIntValue(char c11) {
        Long l11 = get(c11);
        if (l11 == null) {
            return null;
        }
        return Integer.valueOf(l11.intValue());
    }

    public Long headerTableSize() {
        return get((char) 1);
    }

    public Integer initialWindowSize() {
        return getIntValue((char) 4);
    }

    @Override // io.netty.util.collection.CharObjectHashMap
    protected String keyToString(char c11) {
        switch (c11) {
            case 1:
                return "HEADER_TABLE_SIZE";
            case 2:
                return "ENABLE_PUSH";
            case 3:
                return "MAX_CONCURRENT_STREAMS";
            case 4:
                return "INITIAL_WINDOW_SIZE";
            case 5:
                return "MAX_FRAME_SIZE";
            case 6:
                return "MAX_HEADER_LIST_SIZE";
            default:
                return super.keyToString(c11);
        }
    }

    public Long maxConcurrentStreams() {
        return get((char) 3);
    }

    public Integer maxFrameSize() {
        return getIntValue((char) 5);
    }

    public Long maxHeaderListSize() {
        return get((char) 6);
    }

    public Boolean pushEnabled() {
        Long l11 = get((char) 2);
        if (l11 == null) {
            return null;
        }
        return Boolean.valueOf(TRUE.equals(l11));
    }

    public Http2Settings(int i11, float f11) {
        super(i11, f11);
    }

    public Http2Settings headerTableSize(long j11) {
        put((char) 1, Long.valueOf(j11));
        return this;
    }

    public Http2Settings initialWindowSize(int i11) {
        put((char) 4, Long.valueOf(i11));
        return this;
    }

    public Http2Settings maxConcurrentStreams(long j11) {
        put((char) 3, Long.valueOf(j11));
        return this;
    }

    public Http2Settings maxFrameSize(int i11) {
        put((char) 5, Long.valueOf(i11));
        return this;
    }

    public Http2Settings maxHeaderListSize(long j11) {
        put((char) 6, Long.valueOf(j11));
        return this;
    }

    @Override // io.netty.util.collection.CharObjectHashMap, io.netty.util.collection.CharObjectMap
    public Long put(char c11, Long l11) {
        verifyStandardSetting(c11, l11);
        return (Long) super.put(c11, l11);
    }

    public Http2Settings(int i11) {
        super(i11);
    }

    public Http2Settings pushEnabled(boolean z11) {
        put((char) 2, z11 ? TRUE : FALSE);
        return this;
    }
}
