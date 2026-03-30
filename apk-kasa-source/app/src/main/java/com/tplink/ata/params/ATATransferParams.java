package com.tplink.ata.params;

import com.tplink.ata.common.ATAMethodType;
import com.tplink.ata.common.ByteArrayBase64TypeAdapter;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes3.dex */
public class ATATransferParams extends ATABaseParams {

    @b(ByteArrayBase64TypeAdapter.class)
    @c("raw_data")
    private byte[] rawData;

    /* JADX INFO: renamed from: sn, reason: collision with root package name */
    private long f10513sn;

    public ATATransferParams() {
    }

    public byte[] getRawData() {
        return this.rawData;
    }

    public long getSn() {
        return this.f10513sn;
    }

    public void setRawData(byte[] bArr) {
        this.rawData = bArr;
    }

    public void setSn(long j11) {
        this.f10513sn = j11;
    }

    public ATATransferParams(String str, long j11, byte[] bArr) {
        super(str, ATAMethodType.TRANSFER);
        this.f10513sn = j11;
        this.rawData = bArr;
    }
}
