package com.tplink.libtpnetwork.IoTNetwork.bean.matter;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: HomekitModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/HomekitSetupInfo;", "", "setupCode", "", "setupPayload", "(Ljava/lang/String;Ljava/lang/String;)V", "getSetupCode", "()Ljava/lang/String;", "getSetupPayload", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HomekitSetupInfo {

    @c("setup_code")
    private final String setupCode;

    @c("setup_payload")
    private final String setupPayload;

    public HomekitSetupInfo(String str, String str2) {
        this.setupCode = str;
        this.setupPayload = str2;
    }

    public final String getSetupCode() {
        return this.setupCode;
    }

    public final String getSetupPayload() {
        return this.setupPayload;
    }
}
