package com.tplink.libtapocameranetwork.model;

import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/P2PSharePwd;", "", Device.USERNAME, "", "sharepwd", "(Ljava/lang/String;Ljava/lang/String;)V", "getSharepwd", "()Ljava/lang/String;", "getUsername", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class P2PSharePwd {
    private final String sharepwd;
    private final String username;

    public P2PSharePwd(String str, String sharepwd) {
        j.h(sharepwd, "sharepwd");
        this.username = str;
        this.sharepwd = sharepwd;
    }

    public static /* synthetic */ P2PSharePwd copy$default(P2PSharePwd p2PSharePwd, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = p2PSharePwd.username;
        }
        if ((i11 & 2) != 0) {
            str2 = p2PSharePwd.sharepwd;
        }
        return p2PSharePwd.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSharepwd() {
        return this.sharepwd;
    }

    public final P2PSharePwd copy(String username, String sharepwd) {
        j.h(sharepwd, "sharepwd");
        return new P2PSharePwd(username, sharepwd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof P2PSharePwd)) {
            return false;
        }
        P2PSharePwd p2PSharePwd = (P2PSharePwd) other;
        return j.c(this.username, p2PSharePwd.username) && j.c(this.sharepwd, p2PSharePwd.sharepwd);
    }

    public final String getSharepwd() {
        return this.sharepwd;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.username;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.sharepwd.hashCode();
    }

    public String toString() {
        return "P2PSharePwd(username=" + this.username + ", sharepwd=" + this.sharepwd + ')';
    }
}
