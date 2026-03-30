package com.tplink.libtpnetwork.robotnetwork.datamodel;

import a30.g;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Account;", "", Device.USERNAME, "", "password", "(Ljava/lang/String;Ljava/lang/String;)V", "encryptType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEncryptType", "()Ljava/lang/String;", "getPassword", "getUsername", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Account {

    @c("encrypt_type")
    private final String encryptType;
    private final String password;
    private final String username;

    public Account(String username, String password, String str) {
        j.h(username, "username");
        j.h(password, "password");
        this.username = username;
        this.password = password;
        this.encryptType = str;
    }

    public static /* synthetic */ Account copy$default(Account account, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = account.username;
        }
        if ((i11 & 2) != 0) {
            str2 = account.password;
        }
        if ((i11 & 4) != 0) {
            str3 = account.encryptType;
        }
        return account.copy(str, str2, str3);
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
    public final String getEncryptType() {
        return this.encryptType;
    }

    public final Account copy(String username, String password, String encryptType) {
        j.h(username, "username");
        j.h(password, "password");
        return new Account(username, password, encryptType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Account)) {
            return false;
        }
        Account account = (Account) other;
        return j.c(this.username, account.username) && j.c(this.password, account.password) && j.c(this.encryptType, account.encryptType);
    }

    public final String getEncryptType() {
        return this.encryptType;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int iHashCode = ((this.username.hashCode() * 31) + this.password.hashCode()) * 31;
        String str = this.encryptType;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "Account(username=" + this.username + ", password=" + this.password + ", encryptType=" + this.encryptType + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Account(String username, String password) {
        this(username, g.a(password), null);
        j.h(username, "username");
        j.h(password, "password");
    }
}
