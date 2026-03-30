package com.tplinkra.iot.profile;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.common.exceptions.AssertionException;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Account;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class Address {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f72945i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f72946j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f72947k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f72948l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f72949m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f72950n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f72951o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f72952p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AddressType f72953q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Date f72954r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Date f72955s;

    public enum AddressType {
        BUSINESS,
        RESIDENTIAL
    }

    public boolean equals(Object obj) {
        try {
            Address address = (Address) obj;
            Utils.h(getName(), address.getName(), AppMeasurementSdk.ConditionalUserProperty.NAME);
            Utils.h(getFirstName(), address.getFirstName(), Account.FIRST_NAME);
            Utils.h(getLastName(), address.getLastName(), Account.LAST_NAME);
            Utils.h(getNickName(), address.getNickName(), "nickName");
            Utils.h(getEmail(), address.getEmail(), "email");
            Utils.h(getLine1(), address.getLine1(), "line1");
            Utils.h(getLine2(), address.getLine2(), "line2");
            Utils.h(getCity(), address.getCity(), "city");
            Utils.h(getState(), address.getState(), DefaultStatesBean.KEY_STATE);
            Utils.h(getCountry(), address.getCountry(), AuthenticationConstants.FACET_COUNTRY);
            Utils.h(getPostalCode(), address.getPostalCode(), "postalCode");
            Utils.h(getPhone(), address.getPhone(), "phone");
            Utils.h(getVatNumber(), address.getVatNumber(), "vatNumber");
            Utils.h(getSecurityCode(), address.getSecurityCode(), "securityCode");
            return true;
        } catch (AssertionException unused) {
            return false;
        }
    }

    public String getCity() {
        return this.f72946j;
    }

    public String getCompany() {
        return this.f72943g;
    }

    public String getCountry() {
        return this.f72948l;
    }

    public Date getCreatedOn() {
        return this.f72954r;
    }

    public String getEmail() {
        return this.f72942f;
    }

    public String getFirstName() {
        return this.f72939c;
    }

    public String getId() {
        return this.f72937a;
    }

    public String getLastName() {
        return this.f72940d;
    }

    public String getLine1() {
        return this.f72944h;
    }

    public String getLine2() {
        return this.f72945i;
    }

    public String getName() {
        return this.f72938b;
    }

    public String getNickName() {
        return this.f72941e;
    }

    public String getPhone() {
        return this.f72950n;
    }

    public String getPostalCode() {
        return this.f72949m;
    }

    public String getSecurityCode() {
        return this.f72952p;
    }

    public String getState() {
        return this.f72947k;
    }

    public AddressType getType() {
        return this.f72953q;
    }

    public Date getUpdatedOn() {
        return this.f72955s;
    }

    public String getVatNumber() {
        return this.f72951o;
    }

    public void setCity(String str) {
        this.f72946j = str;
    }

    public void setCompany(String str) {
        this.f72943g = str;
    }

    public void setCountry(String str) {
        this.f72948l = str;
    }

    public void setCreatedOn(Date date) {
        this.f72954r = date;
    }

    public void setEmail(String str) {
        this.f72942f = str;
    }

    public void setFirstName(String str) {
        this.f72939c = str;
    }

    public void setId(String str) {
        this.f72937a = str;
    }

    public void setLastName(String str) {
        this.f72940d = str;
    }

    public void setLine1(String str) {
        this.f72944h = str;
    }

    public void setLine2(String str) {
        this.f72945i = str;
    }

    public void setName(String str) {
        this.f72938b = str;
    }

    public void setNickName(String str) {
        this.f72941e = str;
    }

    public void setPhone(String str) {
        this.f72950n = str;
    }

    public void setPostalCode(String str) {
        this.f72949m = str;
    }

    public void setSecurityCode(String str) {
        this.f72952p = str;
    }

    public void setState(String str) {
        this.f72947k = str;
    }

    public void setType(AddressType addressType) {
        this.f72953q = addressType;
    }

    public void setUpdatedOn(Date date) {
        this.f72955s = date;
    }

    public void setVatNumber(String str) {
        this.f72951o = str;
    }
}
