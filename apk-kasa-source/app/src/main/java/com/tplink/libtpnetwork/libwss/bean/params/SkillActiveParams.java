package com.tplink.libtpnetwork.libwss.bean.params;

import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class SkillActiveParams {

    @c("amznAuthCode")
    private String amazonAuthCode;

    @c("code")
    private String code;

    @c("error")
    private String error;

    @c("scope")
    private String scope;

    @c(DefaultStatesBean.KEY_STATE)
    private String state;

    public String getAmazonAuthCode() {
        return this.amazonAuthCode;
    }

    public String getCode() {
        return this.code;
    }

    public String getError() {
        return this.error;
    }

    public String getScope() {
        return this.scope;
    }

    public String getState() {
        return this.state;
    }

    public void setAmazonAuthCode(String str) {
        this.amazonAuthCode = str;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setError(String str) {
        this.error = str;
    }

    public void setScope(String str) {
        this.scope = str;
    }

    public void setState(String str) {
        this.state = str;
    }
}
