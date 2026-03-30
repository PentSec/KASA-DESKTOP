package com.tplinkra.iot.profile;

/* JADX INFO: loaded from: classes7.dex */
public class Profile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72963d;

    public void a(Profile profile) {
        if (profile == null) {
            return;
        }
        String str = profile.f72960a;
        if (str != null) {
            this.f72960a = str;
        }
        String str2 = profile.f72961b;
        if (str2 != null) {
            this.f72961b = str2;
        }
        String str3 = profile.f72962c;
        if (str3 != null) {
            this.f72962c = str3;
        }
        String str4 = profile.f72963d;
        if (str4 != null) {
            this.f72963d = str4;
        }
    }

    public String getCoverPhotoUrl() {
        return this.f72963d;
    }

    public String getFirstName() {
        return this.f72960a;
    }

    public String getLastName() {
        return this.f72961b;
    }

    public String getProfilePhotoUrl() {
        return this.f72962c;
    }

    public void setCoverPhotoUrl(String str) {
        this.f72963d = str;
    }

    public void setFirstName(String str) {
        this.f72960a = str;
    }

    public void setLastName(String str) {
        this.f72961b = str;
    }

    public void setProfilePhotoUrl(String str) {
        this.f72962c = str;
    }
}
