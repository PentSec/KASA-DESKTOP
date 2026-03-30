package com.tplinkra.iot.profile;

/* JADX INFO: loaded from: classes7.dex */
public class ProfileContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UserProfile f72964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private UserProfile f72965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private UserProfile f72966c;

    public static final class ProfileContextBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private UserProfile f72967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UserProfile f72968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private UserProfile f72969c;

        public ProfileContextBuilder a(UserProfile userProfile) {
            this.f72967a = userProfile;
            return this;
        }

        public ProfileContext b() {
            ProfileContext profileContext = new ProfileContext();
            profileContext.setAdmin(this.f72967a);
            profileContext.setClient(this.f72968b);
            profileContext.setCustomer(this.f72969c);
            return profileContext;
        }

        public ProfileContextBuilder c(UserProfile userProfile) {
            this.f72968b = userProfile;
            return this;
        }

        public ProfileContextBuilder d(UserProfile userProfile) {
            this.f72969c = userProfile;
            return this;
        }

        private ProfileContextBuilder() {
        }
    }

    public static ProfileContextBuilder a() {
        return new ProfileContextBuilder();
    }

    public UserProfile getAdmin() {
        return this.f72964a;
    }

    public UserProfile getClient() {
        return this.f72965b;
    }

    public UserProfile getCustomer() {
        return this.f72966c;
    }

    public void setAdmin(UserProfile userProfile) {
        this.f72964a = userProfile;
    }

    public void setClient(UserProfile userProfile) {
        this.f72965b = userProfile;
    }

    public void setCustomer(UserProfile userProfile) {
        this.f72966c = userProfile;
    }

    private ProfileContext() {
    }
}
