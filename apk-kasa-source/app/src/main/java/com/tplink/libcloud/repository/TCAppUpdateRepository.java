package com.tplink.libcloud.repository;

import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.update.result.AppVersionResult;
import com.tplink.cloud.bean.webservice.params.ServiceStatusInfoParams;
import df0.l;
import java.util.Comparator;
import m7.k;

/* JADX INFO: loaded from: classes6.dex */
public class TCAppUpdateRepository extends s7.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<AppVersionResult> f65492h = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m7.b f65493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f65494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<AppVersionResult> f65495g;

    class a implements Comparator<AppVersionResult> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AppVersionResult appVersionResult, AppVersionResult appVersionResult2) {
            return appVersionResult2.getVersionCode() - appVersionResult.getVersionCode();
        }
    }

    class b implements l<CloudResult<Void>, Boolean> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(CloudResult<Void> cloudResult) throws Exception {
            return Boolean.valueOf(cloudResult != null && cloudResult.getErrorCode() == 0);
        }
    }

    public TCAppUpdateRepository(n7.b bVar) {
        super(bVar);
        this.f65495g = new MutableLiveData<>();
        this.f65493e = (m7.b) bVar.i().w1(m7.b.class);
        this.f65494f = (k) bVar.i().w1(k.class);
    }

    public ze0.a e(ServiceStatusInfoParams serviceStatusInfoParams) {
        return this.f65494f.b(this.f88749b.h(), serviceStatusInfoParams).R0(jf0.a.c()).i0(new b()).b0();
    }
}
