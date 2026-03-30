package com.tplink.libtapoiotnetwork.transport.remote.MultiRequest;

import androidx.annotation.Keep;
import com.tplink.libtapoiotnetwork.TPIoTRequest;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class MultiRequestBean {
    private List<TPIoTRequest> requests;

    public List<TPIoTRequest> getRequests() {
        return this.requests;
    }

    public void setRequests(List<TPIoTRequest> list) {
        this.requests = list;
    }
}
