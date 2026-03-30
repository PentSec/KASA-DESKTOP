package com.tplink.libtpp2pstun.bean.request.cloudstunisready;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CheckStunBeanWrapper {

    @c("is_p2p_ready")
    private CheckStunBean bean;

    @c("p2p")
    private CheckStunBean c420Bean;

    public CheckStunBean getBean() {
        return this.bean;
    }

    public CheckStunBean getC420Bean() {
        return this.c420Bean;
    }

    public void setBean(CheckStunBean bean) {
        this.bean = bean;
    }

    public void setC420Bean(CheckStunBean c420Bean) {
        this.c420Bean = c420Bean;
    }
}
