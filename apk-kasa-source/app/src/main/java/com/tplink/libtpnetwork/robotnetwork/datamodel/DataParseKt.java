package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataParse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"safeCast", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Response;", "R", "", FirebaseAnalytics.Param.METHOD, "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Method;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class DataParseKt {
    public static final <R> Response<R> safeCast(Response<? extends Object> response, Method method) {
        j.h(response, "<this>");
        j.h(method, "method");
        if (j.c(method.getValue(), response.getMethod())) {
            return (Response<R>) response.repack(response.getResult());
        }
        return null;
    }
}
