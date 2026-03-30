package com.tplink.libtpnetwork.IoTNetwork.repository;

import androidx.annotation.NonNull;
import com.tplink.iot.cloud.bean.regioncode.params.RegionCodeParams;
import com.tplink.iot.cloud.bean.regioncode.result.ModifyRegionResult;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class RegionCodeRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private yp.l f70449j;

    class a implements df0.l<String, t<ModifyRegionResult>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RegionCodeParams f70450a;

        a(RegionCodeParams regionCodeParams) {
            this.f70450a = regionCodeParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<ModifyRegionResult> apply(@NonNull String str) {
            return RegionCodeRepository.this.f70449j.P0(str, this.f70450a);
        }
    }

    public RegionCodeRepository(zp.a aVar) {
        super(aVar);
        this.f70449j = (yp.l) aVar.p().w1(yp.l.class);
    }

    public ze0.q<ModifyRegionResult> g(String str) {
        return e().P(new a(new RegionCodeParams(str)));
    }
}
