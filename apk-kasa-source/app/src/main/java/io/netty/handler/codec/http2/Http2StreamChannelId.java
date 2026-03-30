package io.netty.handler.codec.http2;

import io.netty.channel.ChannelId;

/* JADX INFO: loaded from: classes7.dex */
final class Http2StreamChannelId implements ChannelId {
    private static final long serialVersionUID = -6642338822166867585L;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f78740id;
    private final ChannelId parentId;

    Http2StreamChannelId(ChannelId channelId, int i11) {
        this.parentId = channelId;
        this.f78740id = i11;
    }

    @Override // io.netty.channel.ChannelId
    public String asLongText() {
        return this.parentId.asLongText() + '/' + this.f78740id;
    }

    @Override // io.netty.channel.ChannelId
    public String asShortText() {
        return this.parentId.asShortText() + '/' + this.f78740id;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Http2StreamChannelId)) {
            return false;
        }
        Http2StreamChannelId http2StreamChannelId = (Http2StreamChannelId) obj;
        return this.f78740id == http2StreamChannelId.f78740id && this.parentId.equals(http2StreamChannelId.parentId);
    }

    public int hashCode() {
        return (this.f78740id * 31) + this.parentId.hashCode();
    }

    public String toString() {
        return asShortText();
    }

    @Override // java.lang.Comparable
    public int compareTo(ChannelId channelId) {
        if (!(channelId instanceof Http2StreamChannelId)) {
            return this.parentId.compareTo(channelId);
        }
        Http2StreamChannelId http2StreamChannelId = (Http2StreamChannelId) channelId;
        int iCompareTo = this.parentId.compareTo(http2StreamChannelId.parentId);
        return iCompareTo == 0 ? this.f78740id - http2StreamChannelId.f78740id : iCompareTo;
    }
}
