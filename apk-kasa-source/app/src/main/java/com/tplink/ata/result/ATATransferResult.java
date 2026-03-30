package com.tplink.ata.result;

import com.tplink.ata.common.ByteArrayBase64TypeAdapter;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes3.dex */
public class ATATransferResult extends ATABaseResult {

    @b(ByteArrayBase64TypeAdapter.class)
    @c("raw_data")
    private byte[] rawData;

    /* JADX INFO: renamed from: sn, reason: collision with root package name */
    private long f10514sn;

    public byte[] getRawData() {
        return this.rawData;
    }

    public long getSn() {
        return this.f10514sn;
    }

    public void setRawData(byte[] bArr) {
        this.rawData = bArr;
    }

    public void setSn(long j11) {
        this.f10514sn = j11;
    }
}
