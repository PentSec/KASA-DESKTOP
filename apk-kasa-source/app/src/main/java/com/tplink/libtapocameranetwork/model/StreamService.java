package com.tplink.libtapocameranetwork.model;

import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/StreamService;", "", RtspHeaders.Values.PORT, "", "(Ljava/lang/Integer;)V", "getPort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/StreamService;", "equals", "", "other", "hashCode", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class StreamService {
    private final Integer port;

    public StreamService(Integer num) {
        this.port = num;
    }

    public static /* synthetic */ StreamService copy$default(StreamService streamService, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = streamService.port;
        }
        return streamService.copy(num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getPort() {
        return this.port;
    }

    public final StreamService copy(Integer port) {
        return new StreamService(port);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StreamService) && j.c(this.port, ((StreamService) other).port);
    }

    public final Integer getPort() {
        return this.port;
    }

    public int hashCode() {
        Integer num = this.port;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        return "StreamService(port=" + this.port + ')';
    }
}
