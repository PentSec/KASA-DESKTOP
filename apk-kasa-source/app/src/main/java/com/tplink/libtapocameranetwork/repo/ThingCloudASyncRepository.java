package com.tplink.libtapocameranetwork.repo;

import bq.u;
import com.google.gson.h;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.bean.thing.result.ThingServiceSyncResult;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.cloud.mqtt.MqttRepository;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import df0.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import s7.b;
import yp.c;
import yp.p;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class ThingCloudASyncRepository extends AbstractIoTCloudRepository implements u {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p f66799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f66800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MqttRepository f66801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Map<String, io.reactivex.subjects.c<h>> f66802m;

    class a implements l<ThingServiceSyncResult, h> {
        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h apply(ThingServiceSyncResult thingServiceSyncResult) throws Exception {
            return thingServiceSyncResult.getOutputParams();
        }
    }

    public ThingCloudASyncRepository(zp.a aVar) {
        super(aVar);
        this.f66802m = new ConcurrentHashMap();
        this.f66799j = aVar.p();
        this.f66800k = aVar.p();
        this.f66801l = (MqttRepository) b.a(aVar, MqttRepository.class);
    }

    @Override // bq.u
    public void c(AsyncResult asyncResult) {
        qb0.a.f("Cloud Log", "Arrived=" + xc0.b.i(asyncResult));
        io.reactivex.subjects.c<h> cVarRemove = this.f66802m.remove(asyncResult.getRequestId());
        if (cVarRemove == null) {
            cVarRemove = io.reactivex.subjects.a.x1();
            this.f66802m.put(asyncResult.getRequestId(), cVarRemove);
        }
        if (asyncResult.getCode() != 0) {
            cVarRemove.onError(new IoTCloudException(asyncResult.getCode(), asyncResult.getMessage(), asyncResult.getData()));
        } else {
            cVarRemove.onNext(asyncResult.getData());
            cVarRemove.onComplete();
        }
    }

    @Override // p7.a
    protected void d() {
        super.d();
        this.f66802m.clear();
    }

    public q<h> f(String str, String str2, ThingServiceParams thingServiceParams) {
        return this.f66799j.l(str, str2, thingServiceParams).R0(jf0.a.c()).i0(new a()).R0(jf0.a.c());
    }
}
