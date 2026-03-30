package com.tplink.libtpp2pstun.bean.response.cloudstun;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StunRespBeanWrapper {

    @c("is_p2p_ready")
    private StunRespBean isReady;

    @c("request_p2p")
    private StunRespBean requestP2p;

    public StunRespBean getIsReady() {
        return this.isReady;
    }

    public StunRespBean getRequestP2p() {
        return this.requestP2p;
    }

    public void setIsReady(StunRespBean isReady) {
        this.isReady = isReady;
    }

    public void setRequestP2p(StunRespBean requestP2p) {
        this.requestP2p = requestP2p;
    }
}
