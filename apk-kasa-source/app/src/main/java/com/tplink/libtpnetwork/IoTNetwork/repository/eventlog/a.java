package com.tplink.libtpnetwork.IoTNetwork.repository.eventlog;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: EmptyThingEventLogRepositoryImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016R\"\u0010\u0012\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00140\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/a;", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/b;", "Lpf0/j;", "l", "Lze0/a;", "b", "c", "", "dayInSeconds", "o", "g", "", "a", "Ljava/lang/String;", "getFetchType", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "fetchType", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "k", "()Landroidx/lifecycle/LiveData;", "eventLogListLiveData", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String fetchType = "normal";

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a b() {
        ze0.a aVarE = ze0.a.e();
        j.g(aVarE, "complete()");
        return aVarE;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a c() {
        ze0.a aVarE = ze0.a.e();
        j.g(aVarE, "complete()");
        return aVarE;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a g() {
        ze0.a aVarE = ze0.a.e();
        j.g(aVarE, "complete()");
        return aVarE;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public LiveData<List<ThingEventLog>> k() {
        return new MutableLiveData();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public ze0.a o(long dayInSeconds) {
        ze0.a aVarE = ze0.a.e();
        j.g(aVarE, "complete()");
        return aVarE;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public void p(String str) {
        j.h(str, "<set-?>");
        this.fetchType = str;
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b
    public void l() {
    }
}
