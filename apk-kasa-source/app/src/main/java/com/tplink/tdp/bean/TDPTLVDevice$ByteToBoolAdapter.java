package com.tplink.tdp.bean;

import com.tplink.tdp.tlv.adapter.c;
import he0.a;

/* JADX INFO: loaded from: classes6.dex */
public class TDPTLVDevice$ByteToBoolAdapter extends c<Boolean> {
    @Override // com.tplink.tdp.tlv.adapter.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean a(a aVar) {
        Byte bE = aVar.e();
        return Boolean.valueOf((bE == null || bE.byteValue() == 0) ? false : true);
    }
}
