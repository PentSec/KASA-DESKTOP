package com.tplink.cloud.context;

import ac0.b;
import android.text.TextUtils;
import android.util.Pair;
import com.tplink.cloud.bean.account.RegisterType;
import com.tplink.cloud.define.EnumAccountStatus;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class TCAccountBean implements Serializable {
    private static final String VIRTUAL_EMAIL_POSTFIX = "@tplink.id";
    private String accountId;
    private EnumAccountStatus accountStatus;
    private final Map<String, Pair<String, Long>> appServerMap;
    private String appServerUrl;
    private String avatarUrl;
    private String cloudUserName;
    private String countryCode;
    private String email;
    private String nickName;
    private String password;
    private String phone;
    private String refreshToken;
    private String regTime;
    private String registerType;
    private int riskDetected;
    private String token;
    private String userName;

    public TCAccountBean() {
        this.accountStatus = EnumAccountStatus.ACCOUNT_STATUS_UNREGISTERED;
        this.riskDetected = 0;
        this.appServerMap = new HashMap();
    }

    public String getAccountId() {
        return this.accountId;
    }

    public EnumAccountStatus getAccountStatus() {
        return this.accountStatus;
    }

    public Map<String, Pair<String, Long>> getAppServerMap() {
        return this.appServerMap;
    }

    public String getAppServerUrl() {
        return this.appServerUrl;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getDisplayUserName() {
        String nickName = getNickName();
        if (TextUtils.isEmpty(nickName)) {
            nickName = getUserName();
        }
        if (TextUtils.isEmpty(nickName)) {
            nickName = b.b(getEmail());
        }
        if (TextUtils.isEmpty(nickName)) {
            nickName = b.b(getCloudUserName());
        }
        return TextUtils.isEmpty(nickName) ? getCloudUserName() : nickName;
    }

    public String getEmail() {
        return this.email;
    }

    public String getLocalUserName() {
        if (!TextUtils.isEmpty(this.registerType)) {
            if (RegisterType.EMAIL.equals(this.registerType)) {
                if (!TextUtils.isEmpty(this.email)) {
                    return this.email;
                }
            } else if (RegisterType.MOBILE.equals(this.registerType) && !TextUtils.isEmpty(this.phone)) {
                if (!TextUtils.isEmpty(this.userName) && this.userName.contains("@")) {
                    return this.userName;
                }
                return this.phone + VIRTUAL_EMAIL_POSTFIX;
            }
        }
        if (TextUtils.isEmpty(this.phone)) {
            return !TextUtils.isEmpty(this.email) ? this.email : this.cloudUserName;
        }
        if (!TextUtils.isEmpty(this.userName) && this.userName.contains("@")) {
            return this.userName;
        }
        return this.phone + VIRTUAL_EMAIL_POSTFIX;
    }

    public String getNickName() {
        return this.nickName;
    }

    public String getPassword() {
        return this.password;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public String getRegTime() {
        return this.regTime;
    }

    public String getRegisterType() {
        return this.registerType;
    }

    public int getRiskDetected() {
        return this.riskDetected;
    }

    public String getToken() {
        return this.token;
    }

    public String getUserName() {
        return this.userName;
    }

    public boolean isAccountInfoFullValid() {
        return (TextUtils.isEmpty(this.cloudUserName) || TextUtils.isEmpty(this.token) || TextUtils.isEmpty(this.password)) ? false : true;
    }

    public boolean isAccountInfoValid() {
        return (TextUtils.isEmpty(this.cloudUserName) || (TextUtils.isEmpty(this.token) && TextUtils.isEmpty(this.password))) ? false : true;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAccountStatus(EnumAccountStatus enumAccountStatus) {
        this.accountStatus = enumAccountStatus;
    }

    public void setAppServerMap(Map<String, Pair<String, Long>> map) {
        this.appServerMap.putAll(map);
    }

    public void setAppServerUrl(String str) {
        this.appServerUrl = str;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public void setRegTime(String str) {
        this.regTime = str;
    }

    public void setRegisterType(String str) {
        this.registerType = str;
    }

    public void setRiskDetected(int i11) {
        this.riskDetected = i11;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void updateAppServerMap(String str, Pair<String, Long> pair) {
        this.appServerMap.put(str, pair);
    }

    public TCAccountBean(String str, String str2) {
        this.accountStatus = EnumAccountStatus.ACCOUNT_STATUS_UNREGISTERED;
        this.riskDetected = 0;
        this.appServerMap = new HashMap();
        this.cloudUserName = str;
        this.password = str2;
    }

    public TCAccountBean(String str, String str2, String str3) {
        this.accountStatus = EnumAccountStatus.ACCOUNT_STATUS_UNREGISTERED;
        this.riskDetected = 0;
        this.appServerMap = new HashMap();
        this.cloudUserName = str;
        this.password = str2;
        this.phone = str3;
    }

    public TCAccountBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, EnumAccountStatus enumAccountStatus, String str9, String str10, String str11) {
        this.accountStatus = EnumAccountStatus.ACCOUNT_STATUS_UNREGISTERED;
        this.riskDetected = 0;
        this.appServerMap = new HashMap();
        this.accountId = str;
        this.email = str2;
        this.cloudUserName = str3;
        this.phone = str4;
        this.userName = str5;
        this.password = str6;
        this.nickName = str7;
        this.regTime = str8;
        this.accountStatus = enumAccountStatus;
        this.token = str9;
        this.refreshToken = str10;
        this.avatarUrl = str11;
    }

    public TCAccountBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, EnumAccountStatus enumAccountStatus, String str9, String str10, String str11, String str12, String str13, Map<String, Pair<String, Long>> map) {
        this.accountStatus = EnumAccountStatus.ACCOUNT_STATUS_UNREGISTERED;
        this.riskDetected = 0;
        HashMap map2 = new HashMap();
        this.appServerMap = map2;
        this.accountId = str;
        this.email = str2;
        this.cloudUserName = str3;
        this.phone = str4;
        this.userName = str5;
        this.password = str6;
        this.nickName = str7;
        this.regTime = str8;
        this.accountStatus = enumAccountStatus;
        this.token = str9;
        this.refreshToken = str10;
        this.avatarUrl = str11;
        this.countryCode = str12;
        this.appServerUrl = str13;
        map2.putAll(map);
    }
}
