package com.tplink.libtapocameranetwork.model;

import a30.g;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"passwordDigest", "Lcom/tplink/libtapocameranetwork/model/Account;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 5, mv = {1, 7, 1}, xi = 48, xs = "com/tplink/libtapocameranetwork/model/Model")
final /* synthetic */ class Model__ModelKt {
    public static final Account passwordDigest(Account account) {
        j.h(account, "<this>");
        return account.getHashed() ? account : Account.copy$default(account, null, g.a(account.getPassword()), true, 1, null);
    }
}
