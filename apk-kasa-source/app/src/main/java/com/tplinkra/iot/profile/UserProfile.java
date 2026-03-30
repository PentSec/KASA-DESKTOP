package com.tplinkra.iot.profile;

import com.tplinkra.common.attributes.AttributesDefinition;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.pii.PII;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.authentication.impl.GetAccountInfoResponse;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.security.Credentials;
import com.tplinkra.security.TokenType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang.a;

/* JADX INFO: loaded from: classes7.dex */
public final class UserProfile implements Serializable {
    public static final transient String SEPARATOR = "#";
    private static final SDKLogger logger = SDKLogger.v(UserProfile.class);
    private static final long serialVersionUID = 8548224112387592663L;
    private transient GetAccountInfoResponse accountInfo;

    @PII
    private String accountToken;
    private List<String> additionalEmails;
    private String appServerUrl;
    private boolean authenticated;
    private String clientId;

    @PII
    private String clientSecret;
    private String countryCode;
    private transient Credentials credentials;
    private String dcid;
    private String deviceId;

    @PII
    private String email;
    private String environment;
    private String externalEmail;
    private String externalId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72970id;
    private String locale;
    private ExternalNetwork network;
    private String region;
    private boolean thirdParty;
    private String title;
    private TokenType tokenType;
    private String uid;
    private Set<String> whitelistRoles;
    private Integer whitelistStatus;
    private Map<String, Object> attributes = new HashMap();
    private List<String> roles = new ArrayList();
    private List<String> permissions = new ArrayList();

    private List<String> getRoles() {
        return Collections.unmodifiableList(this.roles);
    }

    private boolean isTokenType(TokenType... tokenTypeArr) {
        TokenType tokenType = getTokenType();
        if (tokenType == null) {
            return false;
        }
        return a.a(tokenTypeArr, tokenType);
    }

    public void addAdditionalEmail(String str) {
        String strV0 = Utils.v0(str);
        if (Utils.h0(strV0)) {
            return;
        }
        if (this.additionalEmails == null) {
            this.additionalEmails = new ArrayList();
        }
        this.additionalEmails.add(strV0);
    }

    public void addAttribute(String str, Object obj) {
        if (obj != null) {
            AttributesDefinition attributesDefinition = getAttributesDefinition();
            if (attributesDefinition == null) {
                this.attributes.put(str, obj);
                return;
            }
            Object objConvert = attributesDefinition.convert(str, obj);
            if (objConvert != null) {
                this.attributes.put(str, objConvert);
            }
        }
    }

    public void addAttributes(Map<String, Object> map) {
        for (String str : map.keySet()) {
            addAttribute(str, map.get(str));
        }
    }

    public void addPermission(String str) {
        this.permissions.add(str);
    }

    public void addPermissions(Set<String> set) {
        if (set == null) {
            return;
        }
        this.permissions.addAll(set);
    }

    public void addRole(String str) {
        if (this.roles.contains(str)) {
            return;
        }
        this.roles.add(str);
    }

    public void addRoles(Set<String> set) {
        if (set == null) {
            return;
        }
        this.roles.addAll(set);
    }

    public void build(Long l11, Map<String, Object> map) {
        setId(l11);
        addAttributes(map);
    }

    public GetAccountInfoResponse getAccountInfo() {
        return this.accountInfo;
    }

    public String getAccountToken() {
        return this.accountToken;
    }

    public List<String> getAdditionalEmails() {
        return this.additionalEmails;
    }

    public String getAppServerUrl() {
        return this.appServerUrl;
    }

    public Object getAttribute(String str) {
        return this.attributes.get(str);
    }

    public Map<String, Object> getAttributes() {
        return Collections.unmodifiableMap(this.attributes);
    }

    protected AttributesDefinition getAttributesDefinition() {
        return null;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getClientSecret() {
        return this.clientSecret;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public Credentials getCredentials() {
        return this.credentials;
    }

    public String getDcid() {
        return this.dcid;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getEmail() {
        return this.email;
    }

    public String getEnvironment() {
        return this.environment;
    }

    public String getExternalEmail() {
        return this.externalEmail;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public Long getId() {
        return this.f72970id;
    }

    public String getLocale() {
        return this.locale;
    }

    public ExternalNetwork getNetwork() {
        return this.network;
    }

    public List<String> getPermissions() {
        return Collections.unmodifiableList(this.permissions);
    }

    public String getRegion() {
        return this.region;
    }

    public String getRoleForCustomer() {
        if (isCustomer()) {
            return "customer";
        }
        return null;
    }

    public String getRoleForDevice() {
        if (isDevice()) {
            return "device";
        }
        if (isAnonymousDevice()) {
            return "anonymous-device";
        }
        return null;
    }

    public String getRoleForIAM() {
        if (isAdmin()) {
            return "admin";
        }
        if (isAdminConsoleUser()) {
            return "admin-console-user";
        }
        return null;
    }

    public String getTitle() {
        return this.title;
    }

    public TokenType getTokenType() {
        Credentials credentials = this.credentials;
        if (credentials == null) {
            return null;
        }
        return credentials.getTokenType();
    }

    public String getTypedId() {
        return UserProfile.class.getSimpleName() + "#" + this.f72970id;
    }

    public String getUid() {
        return this.uid;
    }

    public Set<String> getWhitelistRoles() {
        return this.whitelistRoles;
    }

    public Integer getWhitelistStatus() {
        return this.whitelistStatus;
    }

    public boolean isAccountToken() {
        return isTokenType(TokenType.AppServerToken);
    }

    public boolean isAdmin() {
        List<String> roles = getRoles();
        return roles.contains("admin") || roles.contains("user");
    }

    public boolean isAdminConsoleUser() {
        return getRoles().contains("admin-console-user");
    }

    public boolean isAnonymousDevice() {
        if (isAuthenticated()) {
            return this.roles.contains("anonymous-device");
        }
        return false;
    }

    public boolean isAnyAdmin() {
        if (isAuthenticated()) {
            return isAdmin() || isAdminConsoleUser();
        }
        return false;
    }

    public boolean isAnyAdminToken() {
        return isTokenType(TokenType.AdminIotToken, TokenType.AdminJwtToken);
    }

    public boolean isAnyDevice() {
        if (isAuthenticated()) {
            return !Utils.h0(this.deviceId);
        }
        return false;
    }

    public boolean isAuthenticated() {
        return this.authenticated;
    }

    public boolean isCustomer() {
        if (isAuthenticated()) {
            return this.roles.contains("customer");
        }
        return false;
    }

    public boolean isDevice() {
        if (isAuthenticated()) {
            return this.roles.contains("device");
        }
        return false;
    }

    public boolean isDeviceToken() {
        return isTokenType(TokenType.DeviceIotToken, TokenType.DeviceJwtToken);
    }

    public boolean isThirdParty() {
        return this.thirdParty;
    }

    public void setAccountInfo(GetAccountInfoResponse getAccountInfoResponse) {
        this.accountInfo = getAccountInfoResponse;
    }

    public void setAccountToken(String str) {
        this.accountToken = str;
    }

    public void setAdditionalEmails(List<String> list) {
        this.additionalEmails = list;
    }

    public void setAppServerUrl(String str) {
        this.appServerUrl = str;
    }

    public void setAuthenticated(boolean z11) {
        this.authenticated = z11;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setClientSecret(String str) {
        this.clientSecret = str;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setCredentials(Credentials credentials) {
        this.credentials = credentials;
    }

    public void setDcid(String str) {
        this.dcid = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEmail(String str) {
        this.email = Utils.v0(str);
    }

    public void setEnvironment(String str) {
        this.environment = str;
    }

    public void setExternalEmail(String str) {
        this.externalEmail = str;
    }

    public void setExternalId(String str) {
        this.externalId = str;
    }

    public void setId(Long l11) {
        this.f72970id = l11;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setNetwork(ExternalNetwork externalNetwork) {
        this.network = externalNetwork;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setThirdParty(boolean z11) {
        this.thirdParty = z11;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setWhitelistRoles(Set<String> set) {
        this.whitelistRoles = set;
    }

    public void setWhitelistStatus(Integer num) {
        this.whitelistStatus = num;
    }

    public String toString() {
        return Utils.C0(UserProfile.class, "id", this.f72970id, "attributes", this.attributes, AuthenticationConstants.FACET_ROLES, this.roles, "permissions", this.permissions);
    }

    public <T> T getAttribute(String str, Class<T> cls) {
        T t11 = (T) getAttribute(str);
        if (t11 == null) {
            return null;
        }
        if (cls.isAssignableFrom(t11.getClass())) {
            return t11;
        }
        throw new ClassCastException("Attribute [" + str + " is of type " + t11.getClass() + " when we were expecting " + cls);
    }
}
