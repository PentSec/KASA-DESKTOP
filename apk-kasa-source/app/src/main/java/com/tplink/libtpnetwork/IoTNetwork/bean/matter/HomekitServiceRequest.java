package com.tplink.libtpnetwork.IoTNetwork.bean.matter;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: HomekitModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/HomekitServiceRequest;", ExifInterface.GPS_DIRECTION_TRUE, "", FirebaseAnalytics.Param.METHOD, "", "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "getMethod", "()Ljava/lang/String;", "getParams", "()Ljava/lang/Object;", "Ljava/lang/Object;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HomekitServiceRequest<T> {
    private final String method;
    private final T params;

    public HomekitServiceRequest(String method, T t11) {
        j.h(method, "method");
        this.method = method;
        this.params = t11;
    }

    public final String getMethod() {
        return this.method;
    }

    public final T getParams() {
        return this.params;
    }
}
