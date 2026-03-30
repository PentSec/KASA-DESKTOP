package com.tplink.libiotcloud.bean.subscribe;

import android.text.TextUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class PostPushInfoCache implements Serializable {
    private String appVersion;
    private String deviecToken;
    private String locale;
    private String loginToken;
    private long timestamp;

    public PostPushInfoCache() {
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getDeviecToken() {
        return this.deviecToken;
    }

    public String getLocale() {
        return this.locale;
    }

    public String getLoginToken() {
        return this.loginToken;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public boolean isInfoChanged(String str, String str2, String str3, String str4, long j11) {
        return (TextUtils.equals(this.loginToken, str) && TextUtils.equals(this.deviecToken, str2) && TextUtils.equals(this.locale, str3) && TextUtils.equals(this.appVersion, str4) && Math.abs(j11 - this.timestamp) <= 86400000) ? false : true;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setDeviecToken(String str) {
        this.deviecToken = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setLoginToken(String str) {
        this.loginToken = str;
    }

    public void setTimestamp(long j11) {
        this.timestamp = j11;
    }

    public void updatePostPushInfo(String str, String str2, String str3, String str4, long j11) {
        this.loginToken = str;
        this.deviecToken = str2;
        this.locale = str3;
        this.appVersion = str4;
        this.timestamp = j11;
    }

    public PostPushInfoCache(String str, String str2, String str3, String str4, long j11) {
        this.loginToken = str;
        this.deviecToken = str2;
        this.locale = str3;
        this.appVersion = str4;
        this.timestamp = j11;
    }
}
