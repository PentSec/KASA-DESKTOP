package com.tplink.hellotp.discovery;

import com.tplink.hellotp.model.BaseDevice;
import com.tplink.hellotp.model.RangeExtender;
import com.tplink.hellotp.model.rest.RestRangeExtender;
import com.tplink.hellotp.util.r;

/* JADX INFO: compiled from: REBroadcastDiscovery.java */
/* JADX INFO: loaded from: classes3.dex */
public class j extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f11269g;

    public j(zd0.c cVar, int i11, g gVar, h hVar) {
        super(cVar, i11, gVar, hVar);
        this.f11269g = getClass().getSimpleName();
        this.f11231d = 5353;
        this.f11232e = 3;
    }

    @Override // com.tplink.hellotp.discovery.a
    byte[] b() {
        return cn.f.f2112w;
    }

    @Override // com.tplink.hellotp.discovery.a
    public BaseDevice c(byte[] bArr, String str) {
        String str2 = new String(bArr);
        r.e(this.f11269g, "from :" + str + " msg length : " + str2.length());
        r.e(this.f11269g, str2);
        RestRangeExtender restRangeExtender = (RestRangeExtender) com.tplink.common.f.a(str2.replaceAll("\t|\n", ""), RestRangeExtender.class);
        if (restRangeExtender == null) {
            return null;
        }
        RangeExtender rangeExtender = new RangeExtender(restRangeExtender);
        rangeExtender.setLocalOnline(true);
        rangeExtender.setType("IOT.RANGEEXTENDER");
        rangeExtender.setMac(restRangeExtender.f21776d);
        rangeExtender.setModel(restRangeExtender.f21773a);
        rangeExtender.setIp(str);
        return rangeExtender;
    }
}
