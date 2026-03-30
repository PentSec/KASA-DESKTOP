package com.tplink.libtapocameranetwork.model;

import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Account;", "", Device.USERNAME, "", "password", "hashed", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getHashed", "()Z", "getPassword", "()Ljava/lang/String;", "getUsername", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Account {

    @z3.a(deserialize = false, serialize = false)
    private final boolean hashed;
    private final String password;
    private final String username;

    public Account(String username, String password, boolean z11) {
        j.h(username, "username");
        j.h(password, "password");
        this.username = username;
        this.password = password;
        this.hashed = z11;
    }

    public static /* synthetic */ Account copy$default(Account account, String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = account.username;
        }
        if ((i11 & 2) != 0) {
            str2 = account.password;
        }
        if ((i11 & 4) != 0) {
            z11 = account.hashed;
        }
        return account.copy(str, str2, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHashed() {
        return this.hashed;
    }

    public final Account copy(String username, String password, boolean hashed) {
        j.h(username, "username");
        j.h(password, "password");
        return new Account(username, password, hashed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Account)) {
            return false;
        }
        Account account = (Account) other;
        return j.c(this.username, account.username) && j.c(this.password, account.password) && this.hashed == account.hashed;
    }

    public final boolean getHashed() {
        return this.hashed;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getUsername() {
        return this.username;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((this.username.hashCode() * 31) + this.password.hashCode()) * 31;
        boolean z11 = this.hashed;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public String toString() {
        return "Account(username=" + this.username + ", password=" + this.password + ", hashed=" + this.hashed + ')';
    }
}
