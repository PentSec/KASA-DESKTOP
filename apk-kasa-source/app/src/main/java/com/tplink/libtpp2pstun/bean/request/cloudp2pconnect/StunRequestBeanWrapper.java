package com.tplink.libtpp2pstun.bean.request.cloudp2pconnect;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StunRequestBeanWrapper {

    @c("request_p2p")
    private StunRequestBean bean;

    @c("p2p")
    private StunRequestBean c420Bean;

    public StunRequestBean getBean() {
        return this.bean;
    }

    public StunRequestBean getC420Bean() {
        return this.c420Bean;
    }

    public void setBean(StunRequestBean bean) {
        this.bean = bean;
    }

    public void setC420Bean(StunRequestBean c420Bean) {
        this.c420Bean = c420Bean;
    }
}
