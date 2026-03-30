package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003JU\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006 "}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CameraServerContext;", "", "isLocalOnline", "", "isRemoteOnline", "id", "", "mac", "url", "model", "token", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "()Z", "getMac", "getModel", "getToken", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CameraServerContext {
    private final String id;
    private final boolean isLocalOnline;
    private final boolean isRemoteOnline;
    private final String mac;
    private final String model;
    private final String token;
    private final String url;

    public CameraServerContext(boolean z11, boolean z12, String id2, String mac, String str, String str2, String str3) {
        j.h(id2, "id");
        j.h(mac, "mac");
        this.isLocalOnline = z11;
        this.isRemoteOnline = z12;
        this.id = id2;
        this.mac = mac;
        this.url = str;
        this.model = str2;
        this.token = str3;
    }

    public static /* synthetic */ CameraServerContext copy$default(CameraServerContext cameraServerContext, boolean z11, boolean z12, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = cameraServerContext.isLocalOnline;
        }
        if ((i11 & 2) != 0) {
            z12 = cameraServerContext.isRemoteOnline;
        }
        boolean z13 = z12;
        if ((i11 & 4) != 0) {
            str = cameraServerContext.id;
        }
        String str6 = str;
        if ((i11 & 8) != 0) {
            str2 = cameraServerContext.mac;
        }
        String str7 = str2;
        if ((i11 & 16) != 0) {
            str3 = cameraServerContext.url;
        }
        String str8 = str3;
        if ((i11 & 32) != 0) {
            str4 = cameraServerContext.model;
        }
        String str9 = str4;
        if ((i11 & 64) != 0) {
            str5 = cameraServerContext.token;
        }
        return cameraServerContext.copy(z11, z13, str6, str7, str8, str9, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLocalOnline() {
        return this.isLocalOnline;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRemoteOnline() {
        return this.isRemoteOnline;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public final CameraServerContext copy(boolean isLocalOnline, boolean isRemoteOnline, String id2, String mac, String url, String model, String token) {
        j.h(id2, "id");
        j.h(mac, "mac");
        return new CameraServerContext(isLocalOnline, isRemoteOnline, id2, mac, url, model, token);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraServerContext)) {
            return false;
        }
        CameraServerContext cameraServerContext = (CameraServerContext) other;
        return this.isLocalOnline == cameraServerContext.isLocalOnline && this.isRemoteOnline == cameraServerContext.isRemoteOnline && j.c(this.id, cameraServerContext.id) && j.c(this.mac, cameraServerContext.mac) && j.c(this.url, cameraServerContext.url) && j.c(this.model, cameraServerContext.model) && j.c(this.token, cameraServerContext.token);
    }

    public final String getId() {
        return this.id;
    }

    public final String getMac() {
        return this.mac;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUrl() {
        return this.url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    public int hashCode() {
        boolean z11 = this.isLocalOnline;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        boolean z12 = this.isRemoteOnline;
        int iHashCode = (((((i11 + (z12 ? 1 : z12)) * 31) + this.id.hashCode()) * 31) + this.mac.hashCode()) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.model;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.token;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isLocalOnline() {
        return this.isLocalOnline;
    }

    public final boolean isRemoteOnline() {
        return this.isRemoteOnline;
    }

    public String toString() {
        return "CameraServerContext(isLocalOnline=" + this.isLocalOnline + ", isRemoteOnline=" + this.isRemoteOnline + ", id=" + this.id + ", mac=" + this.mac + ", url=" + this.url + ", model=" + this.model + ", token=" + this.token + ')';
    }
}
