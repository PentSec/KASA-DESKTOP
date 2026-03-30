package com.tplink.libtapocameranetwork.model;

import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/LoginResult;", "", MigrationParams.Trait.GROUP, "", "token", "(Ljava/lang/String;Ljava/lang/String;)V", "getGroup", "()Ljava/lang/String;", "getToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LoginResult {

    @z3.c("user_group")
    private final String group;

    @z3.c("stok")
    private final String token;

    public LoginResult(String str, String token) {
        j.h(token, "token");
        this.group = str;
        this.token = token;
    }

    public static /* synthetic */ LoginResult copy$default(LoginResult loginResult, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = loginResult.group;
        }
        if ((i11 & 2) != 0) {
            str2 = loginResult.token;
        }
        return loginResult.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public final LoginResult copy(String group, String token) {
        j.h(token, "token");
        return new LoginResult(group, token);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginResult)) {
            return false;
        }
        LoginResult loginResult = (LoginResult) other;
        return j.c(this.group, loginResult.group) && j.c(this.token, loginResult.token);
    }

    public final String getGroup() {
        return this.group;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.group;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.token.hashCode();
    }

    public String toString() {
        return "LoginResult(group=" + this.group + ", token=" + this.token + ')';
    }
}
