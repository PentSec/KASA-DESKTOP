package com.tplink.tdp.bean;

import com.tplink.tdp.tlv.adapter.IPAdapter;
import he0.a;
import vb0.b;

/* JADX INFO: loaded from: classes6.dex */
public class TDPTLVDevice$CompatSubnetMaskAdapter extends IPAdapter {
    @Override // com.tplink.tdp.tlv.adapter.IPAdapter, com.tplink.tdp.tlv.adapter.c
    /* JADX INFO: renamed from: b */
    public String a(a aVar) {
        String str;
        String strA = super.a(aVar);
        if (strA == null || b.d(strA)) {
            return strA;
        }
        String[] strArrSplit = strA.split("\\.");
        if (strArrSplit.length == 4) {
            str = strArrSplit[3] + "." + strArrSplit[2] + "." + strArrSplit[1] + "." + strArrSplit[0];
        } else {
            str = "";
        }
        return b.d(str) ? str : strA;
    }
}
