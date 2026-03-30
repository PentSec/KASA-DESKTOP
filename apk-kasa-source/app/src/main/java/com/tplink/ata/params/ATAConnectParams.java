package com.tplink.ata.params;

import com.tplink.ata.common.ATAMethodType;
import com.tplink.ata.common.ATATransferType;

/* JADX INFO: loaded from: classes3.dex */
public class ATAConnectParams extends ATABaseParams {
    private ATATransferType type;

    public ATAConnectParams() {
        this.type = ATATransferType.TMP;
    }

    public ATATransferType getType() {
        return this.type;
    }

    public void setType(ATATransferType aTATransferType) {
        this.type = aTATransferType;
    }

    public ATAConnectParams(String str) {
        this(str, ATATransferType.TMP);
    }

    public ATAConnectParams(String str, ATATransferType aTATransferType) {
        super(str, ATAMethodType.CONNECT);
        ATATransferType aTATransferType2 = ATATransferType.P2P;
        this.type = aTATransferType;
    }
}
