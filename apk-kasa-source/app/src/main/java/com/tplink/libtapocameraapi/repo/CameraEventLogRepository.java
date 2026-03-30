package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.LiveData;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameraapi.repo.base.CameraThingBaseRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraEventLogRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR(\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R(\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R$\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/CameraEventLogRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraThingBaseRepository;", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/b;", "Lpf0/j;", "l", "Lze0/a;", "b", "c", "", "dayInSeconds", "o", "g", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/ThingEventLogRepositoryImpl;", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/ThingEventLogRepositoryImpl;", "mThingEventLogRepositoryImpl", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "h", "Landroidx/lifecycle/LiveData;", "k", "()Landroidx/lifecycle/LiveData;", "eventLogListLiveData", "", "i", "getCanLoadMoreLogLiveData", "canLoadMoreLogLiveData", "j", "getDetailEventLogListLiveData", "detailEventLogListLiveData", "", "value", "getFetchType", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "fetchType", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "cameraDeviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraEventLogRepository extends CameraThingBaseRepository implements com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ThingEventLogRepositoryImpl mThingEventLogRepositoryImpl;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<ThingEventLog>> eventLogListLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> canLoadMoreLogLiveData;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<ThingEventLog>> detailEventLogListLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraEventLogRepository(TPCameraDeviceContext cameraDeviceContext) {
        super(cameraDeviceContext);
        kotlin.jvm.internal.j.h(cameraDeviceContext, "cameraDeviceContext");
        ThingCloudRepository mThingCloudRepository = this.f66223b;
        kotlin.jvm.internal.j.g(mThingCloudRepository, "mThingCloudRepository");
        ThingEventLogRepositoryImpl thingEventLogRepositoryImpl = new ThingEventLogRepositoryImpl(cameraDeviceContext, mThingCloudRepository);
        this.mThingEventLogRepositoryImpl = thingEventLogRepositoryImpl;
        this.eventLogListLiveData = thingEventLogRepositoryImpl.k();
        this.canLoadMoreLogLiveData = thingEventLogRepositoryImpl.r();
        this.detailEventLogListLiveData = thingEventLogRepositoryImpl.s();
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
