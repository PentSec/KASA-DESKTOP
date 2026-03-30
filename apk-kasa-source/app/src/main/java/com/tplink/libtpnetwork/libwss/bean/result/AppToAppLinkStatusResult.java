package com.tplink.libtpnetwork.libwss.bean.result;

import com.tplink.cloud.bean.ota.AppPlatform;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppToAppLinkStatusResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\nH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtpnetwork/libwss/bean/result/AppToAppLinkStatusResult;", "", "()V", "appToAppLinking", "Lcom/tplink/libtpnetwork/libwss/bean/result/AppToAppLinkStatusResult$AppToAppLinking;", "getAppToAppLinking", "()Lcom/tplink/libtpnetwork/libwss/bean/result/AppToAppLinkStatusResult$AppToAppLinking;", "setAppToAppLinking", "(Lcom/tplink/libtpnetwork/libwss/bean/result/AppToAppLinkStatusResult$AppToAppLinking;)V", "authorizationUrl", "", "getAuthorizationUrl", "()Ljava/lang/String;", "setAuthorizationUrl", "(Ljava/lang/String;)V", "linkStatus", "", "getLinkStatus", "()Z", "setLinkStatus", "(Z)V", "toString", "AppToAppLinking", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AppToAppLinkStatusResult {
    private AppToAppLinking appToAppLinking;
    private String authorizationUrl;
    private boolean linkStatus;

    /* JADX INFO: compiled from: AppToAppLinkStatusResult.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Lcom/tplink/libtpnetwork/libwss/bean/result/AppToAppLinkStatusResult$AppToAppLinking;", "", "()V", AppPlatform.ANDROID, "Lcom/tplink/libtpnetwork/libwss/bean/result/AppToAppLinkStatusResult$AppToAppLinking$Platform;", "getAndroid", "()Lcom/tplink/libtpnetwork/libwss/bean/result/AppToAppLinkStatusResult$AppToAppLinking$Platform;", "setAndroid", "(Lcom/tplink/libtpnetwork/libwss/bean/result/AppToAppLinkStatusResult$AppToAppLinking$Platform;)V", AppPlatform.IOS, "getIos", "setIos", "Platform", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AppToAppLinking {
        private Platform android;
        private Platform ios;

        /* JADX INFO: compiled from: AppToAppLinkStatusResult.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/tplink/libtpnetwork/libwss/bean/result/AppToAppLinkStatusResult$AppToAppLinking$Platform;", "", "()V", "appToAppLinkingUrl", "", "getAppToAppLinkingUrl", "()Ljava/lang/String;", "setAppToAppLinkingUrl", "(Ljava/lang/String;)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Platform {
            private String appToAppLinkingUrl;

            public final String getAppToAppLinkingUrl() {
                return this.appToAppLinkingUrl;
            }

            public final void setAppToAppLinkingUrl(String str) {
                this.appToAppLinkingUrl = str;
            }
        }

        public final Platform getAndroid() {
            return this.android;
        }

        public final Platform getIos() {
            return this.ios;
        }

        public final void setAndroid(Platform platform) {
            this.android = platform;
        }

        public final void setIos(Platform platform) {
            this.ios = platform;
        }
    }

    public final AppToAppLinking getAppToAppLinking() {
        return this.appToAppLinking;
    }

    public final String getAuthorizationUrl() {
        return this.authorizationUrl;
    }

    public final boolean getLinkStatus() {
        return this.linkStatus;
    }

    public final void setAppToAppLinking(AppToAppLinking appToAppLinking) {
        this.appToAppLinking = appToAppLinking;
    }

    public final void setAuthorizationUrl(String str) {
        this.authorizationUrl = str;
    }

    public final void setLinkStatus(boolean z11) {
        this.linkStatus = z11;
    }

    public String toString() {
        return "AppToAppLinkStatusResult( linkStatus=" + this.linkStatus + ", authorizationUrl=" + this.authorizationUrl + ", appToAppLinking=" + this.appToAppLinking + " )";
    }
}
