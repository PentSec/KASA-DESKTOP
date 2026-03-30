package com.tplink.iot.debug.device;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDebugModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/debug/device/HomeKitInfo;", "", "mfiTokenUuid", "", "mfiTokenToken", "mfiSetupId", "mfiSetupCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMfiSetupCode", "()Ljava/lang/String;", "setMfiSetupCode", "(Ljava/lang/String;)V", "getMfiSetupId", "setMfiSetupId", "getMfiTokenToken", "setMfiTokenToken", "getMfiTokenUuid", "setMfiTokenUuid", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HomeKitInfo {

    @z3.c("mfi_setup_code")
    private String mfiSetupCode;

    @z3.c("mfi_setup_id")
    private String mfiSetupId;

    @z3.c("mfi_token_token")
    private String mfiTokenToken;

    @z3.c("mfi_token_uuid")
    private String mfiTokenUuid;

    public HomeKitInfo(String mfiTokenUuid, String mfiTokenToken, String mfiSetupId, String mfiSetupCode) {
        kotlin.jvm.internal.j.h(mfiTokenUuid, "mfiTokenUuid");
        kotlin.jvm.internal.j.h(mfiTokenToken, "mfiTokenToken");
        kotlin.jvm.internal.j.h(mfiSetupId, "mfiSetupId");
        kotlin.jvm.internal.j.h(mfiSetupCode, "mfiSetupCode");
        this.mfiTokenUuid = mfiTokenUuid;
        this.mfiTokenToken = mfiTokenToken;
        this.mfiSetupId = mfiSetupId;
        this.mfiSetupCode = mfiSetupCode;
    }

    public static /* synthetic */ HomeKitInfo copy$default(HomeKitInfo homeKitInfo, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = homeKitInfo.mfiTokenUuid;
        }
        if ((i11 & 2) != 0) {
            str2 = homeKitInfo.mfiTokenToken;
        }
        if ((i11 & 4) != 0) {
            str3 = homeKitInfo.mfiSetupId;
        }
        if ((i11 & 8) != 0) {
            str4 = homeKitInfo.mfiSetupCode;
        }
        return homeKitInfo.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMfiTokenUuid() {
        return this.mfiTokenUuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMfiTokenToken() {
        return this.mfiTokenToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMfiSetupId() {
        return this.mfiSetupId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMfiSetupCode() {
        return this.mfiSetupCode;
    }

    public final HomeKitInfo copy(String mfiTokenUuid, String mfiTokenToken, String mfiSetupId, String mfiSetupCode) {
        kotlin.jvm.internal.j.h(mfiTokenUuid, "mfiTokenUuid");
        kotlin.jvm.internal.j.h(mfiTokenToken, "mfiTokenToken");
        kotlin.jvm.internal.j.h(mfiSetupId, "mfiSetupId");
        kotlin.jvm.internal.j.h(mfiSetupCode, "mfiSetupCode");
        return new HomeKitInfo(mfiTokenUuid, mfiTokenToken, mfiSetupId, mfiSetupCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeKitInfo)) {
            return false;
        }
        HomeKitInfo homeKitInfo = (HomeKitInfo) other;
        return kotlin.jvm.internal.j.c(this.mfiTokenUuid, homeKitInfo.mfiTokenUuid) && kotlin.jvm.internal.j.c(this.mfiTokenToken, homeKitInfo.mfiTokenToken) && kotlin.jvm.internal.j.c(this.mfiSetupId, homeKitInfo.mfiSetupId) && kotlin.jvm.internal.j.c(this.mfiSetupCode, homeKitInfo.mfiSetupCode);
    }

    public final String getMfiSetupCode() {
        return this.mfiSetupCode;
    }

    public final String getMfiSetupId() {
        return this.mfiSetupId;
    }

    public final String getMfiTokenToken() {
        return this.mfiTokenToken;
    }

    public final String getMfiTokenUuid() {
        return this.mfiTokenUuid;
    }

    public int hashCode() {
        return (((((this.mfiTokenUuid.hashCode() * 31) + this.mfiTokenToken.hashCode()) * 31) + this.mfiSetupId.hashCode()) * 31) + this.mfiSetupCode.hashCode();
    }

    public final void setMfiSetupCode(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.mfiSetupCode = str;
    }

    public final void setMfiSetupId(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.mfiSetupId = str;
    }

    public final void setMfiTokenToken(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.mfiTokenToken = str;
    }

    public final void setMfiTokenUuid(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.mfiTokenUuid = str;
    }

    public String toString() {
        return "HomeKitInfo(mfiTokenUuid=" + this.mfiTokenUuid + ", mfiTokenToken=" + this.mfiTokenToken + ", mfiSetupId=" + this.mfiSetupId + ", mfiSetupCode=" + this.mfiSetupCode + ')';
    }
}
