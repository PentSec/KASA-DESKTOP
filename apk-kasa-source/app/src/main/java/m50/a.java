package m50;

import com.tplink.libtpcommonstream.stream.control.common.CommonPayload;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlNotification;

/* JADX INFO: compiled from: StreamControlCallback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    void a(CommonPayload commonPayload);

    void b(String deviceIdMD5, StreamControlNotification<Object> notification);

    int c();
}
