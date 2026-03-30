package com.tplink.libtapocameranetwork.model;

import a30.g;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\bB-\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000e\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0011R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0011¨\u0006#"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AccountInfo;", "", "oldAccount", "Lcom/tplink/libtapocameranetwork/model/Account;", "newPassword", "", "(Lcom/tplink/libtapocameranetwork/model/Account;Ljava/lang/String;)V", Device.USERNAME, "(Ljava/lang/String;Ljava/lang/String;)V", MigrationParams.Trait.GROUP, "oldPassword", "passwordEncrypted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGroup", "()Ljava/lang/String;", "getNewPassword", "setNewPassword", "(Ljava/lang/String;)V", "getOldPassword", "setOldPassword", "getPasswordEncrypted", "getUsername", "setUsername", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AccountInfo {

    @z3.c("secname")
    private final String group;

    @z3.c("passwd")
    private String newPassword;

    @z3.c("old_passwd")
    private String oldPassword;

    @z3.c("ciphertext")
    private final String passwordEncrypted;
    private String username;

    public AccountInfo(String group, String username, String newPassword, String oldPassword, String passwordEncrypted) {
        j.h(group, "group");
        j.h(username, "username");
        j.h(newPassword, "newPassword");
        j.h(oldPassword, "oldPassword");
        j.h(passwordEncrypted, "passwordEncrypted");
        this.group = group;
        this.username = username;
        this.newPassword = newPassword;
        this.oldPassword = oldPassword;
        this.passwordEncrypted = passwordEncrypted;
    }

    public static /* synthetic */ AccountInfo copy$default(AccountInfo accountInfo, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = accountInfo.group;
        }
        if ((i11 & 2) != 0) {
            str2 = accountInfo.username;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = accountInfo.newPassword;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            str4 = accountInfo.oldPassword;
        }
        String str8 = str4;
        if ((i11 & 16) != 0) {
            str5 = accountInfo.passwordEncrypted;
        }
        return accountInfo.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNewPassword() {
        return this.newPassword;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOldPassword() {
        return this.oldPassword;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPasswordEncrypted() {
        return this.passwordEncrypted;
    }

    public final AccountInfo copy(String group, String username, String newPassword, String oldPassword, String passwordEncrypted) {
        j.h(group, "group");
        j.h(username, "username");
        j.h(newPassword, "newPassword");
        j.h(oldPassword, "oldPassword");
        j.h(passwordEncrypted, "passwordEncrypted");
        return new AccountInfo(group, username, newPassword, oldPassword, passwordEncrypted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountInfo)) {
            return false;
        }
        AccountInfo accountInfo = (AccountInfo) other;
        return j.c(this.group, accountInfo.group) && j.c(this.username, accountInfo.username) && j.c(this.newPassword, accountInfo.newPassword) && j.c(this.oldPassword, accountInfo.oldPassword) && j.c(this.passwordEncrypted, accountInfo.passwordEncrypted);
    }

    public final String getGroup() {
        return this.group;
    }

    public final String getNewPassword() {
        return this.newPassword;
    }

    public final String getOldPassword() {
        return this.oldPassword;
    }

    public final String getPasswordEncrypted() {
        return this.passwordEncrypted;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (((((((this.group.hashCode() * 31) + this.username.hashCode()) * 31) + this.newPassword.hashCode()) * 31) + this.oldPassword.hashCode()) * 31) + this.passwordEncrypted.hashCode();
    }

    public final void setNewPassword(String str) {
        j.h(str, "<set-?>");
        this.newPassword = str;
    }

    public final void setOldPassword(String str) {
        j.h(str, "<set-?>");
        this.oldPassword = str;
    }

    public final void setUsername(String str) {
        j.h(str, "<set-?>");
        this.username = str;
    }

    public String toString() {
        return "AccountInfo(group=" + this.group + ", username=" + this.username + ", newPassword=" + this.newPassword + ", oldPassword=" + this.oldPassword + ", passwordEncrypted=" + this.passwordEncrypted + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountInfo(Account oldAccount, String newPassword) {
        this("root", oldAccount.getUsername(), g.a(newPassword), oldAccount.getPassword(), g.d(g.a(newPassword)));
        j.h(oldAccount, "oldAccount");
        j.h(newPassword, "newPassword");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountInfo(String username, String newPassword) {
        this("third_account", username, g.a(newPassword), "", g.d(newPassword));
        j.h(username, "username");
        j.h(newPassword, "newPassword");
    }
}
