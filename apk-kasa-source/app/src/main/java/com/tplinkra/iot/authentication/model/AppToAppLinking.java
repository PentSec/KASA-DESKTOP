package com.tplinkra.iot.authentication.model;

/* JADX INFO: loaded from: classes7.dex */
public class AppToAppLinking {

    /* JADX INFO: renamed from: android, reason: collision with root package name */
    private AndroidAppToAppLinking f72722android;
    private IOSAppToAppLinking ios;

    public static final class Builder {

        /* JADX INFO: renamed from: android, reason: collision with root package name */
        private AndroidAppToAppLinking f72723android;
        private IOSAppToAppLinking ios;

        public Builder android(AndroidAppToAppLinking androidAppToAppLinking) {
            this.f72723android = androidAppToAppLinking;
            return this;
        }

        public AppToAppLinking build() {
            AppToAppLinking appToAppLinking = new AppToAppLinking();
            appToAppLinking.ios = this.ios;
            appToAppLinking.f72722android = this.f72723android;
            return appToAppLinking;
        }

        public Builder ios(IOSAppToAppLinking iOSAppToAppLinking) {
            this.ios = iOSAppToAppLinking;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public AndroidAppToAppLinking getAndroid() {
        return this.f72722android;
    }

    public IOSAppToAppLinking getIos() {
        return this.ios;
    }

    public void setAndroid(AndroidAppToAppLinking androidAppToAppLinking) {
        this.f72722android = androidAppToAppLinking;
    }

    public void setIos(IOSAppToAppLinking iOSAppToAppLinking) {
        this.ios = iOSAppToAppLinking;
    }
}
