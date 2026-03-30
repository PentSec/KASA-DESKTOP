package com.tplink.libtapoiotapi.repository.child;

import androidx.lifecycle.LiveData;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ThingEventLogRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R(\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R(\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R$\u0010%\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006*"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/child/ThingEventLogRepository;", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/b;", "", "dirName", "Lpf0/j;", "Q", "l", "Lze0/a;", "b", "c", "", "dayInSeconds", "o", "g", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/ThingEventLogRepositoryImpl;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/ThingEventLogRepositoryImpl;", "mThingEventLogRepositoryImpl", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "Landroidx/lifecycle/LiveData;", "k", "()Landroidx/lifecycle/LiveData;", "eventLogListLiveData", "", "getCanLoadMoreLogLiveData", "canLoadMoreLogLiveData", "d", "O", "detailEventLogListLiveData", "value", "P", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "fetchType", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ThingEventLogRepository extends ThingBaseRepository implements com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ThingEventLogRepositoryImpl mThingEventLogRepositoryImpl;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<ThingEventLog>> eventLogListLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> canLoadMoreLogLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<ThingEventLog>> detailEventLogListLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThingEventLogRepository(ThingContext thingContext) {
        super(thingContext);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        ThingCloudRepository mThingCloudRepository = this.mThingCloudRepository;
        kotlin.jvm.internal.j.g(mThingCloudRepository, "mThingCloudRepository");
        ThingEventLogRepositoryImpl thingEventLogRepositoryImpl = new ThingEventLogRepositoryImpl(thingContext, mThingCloudRepository);
        this.mThingEventLogRepositoryImpl = thingEventLogRepositoryImpl;
        this.eventLogListLiveData = thingEventLogRepositoryImpl.k();
        this.canLoadMoreLogLiveData = thingEventLogRepositoryImpl.r();
        this.detailEventLogListLiveData = thingEventLogRepositoryImpl.s();
    }

    public LiveData<List<ThingEventLog>> O() {
        return this.detailEventLogListLiveData;
    }

    public String P() {
        return this.mThingEventLogRepositoryImpl.getFetchType();
    }

    public final void Q(String dirName) {
        kotlin.jvm.internal.j.h(dirName, "dirName");
        this.mThingEventLogRepositoryImpl.N(dirName);
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a b() {
        return this.mThingEventLogRepositoryImpl.b();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a c() {
        return this.mThingEventLogRepositoryImpl.c();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a g() {
        return this.mThingEventLogRepositoryImpl.g();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public LiveData<List<ThingEventLog>> k() {
        return this.eventLogListLiveData;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public void l() {
        this.mThingEventLogRepositoryImpl.l();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a o(long dayInSeconds) {
        return this.mThingEventLogRepositoryImpl.o(dayInSeconds);
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public void p(String value) {
        kotlin.jvm.internal.j.h(value, "value");
        this.mThingEventLogRepositoryImpl.p(value);
    }
}
