package com.tplink.libtpnetwork.IoTNetwork.repository.eventlog;

import androidx.lifecycle.LiveData;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IThingEventLogRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0006\u001a\u00020\u0004H&J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u0004H&R\"\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0016\u001a\u00020\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/b;", "", "Lpf0/j;", "l", "Lze0/a;", "b", "c", "", "dayInSeconds", "o", "g", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "k", "()Landroidx/lifecycle/LiveData;", "eventLogListLiveData", "", "getFetchType", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "fetchType", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b {
    ze0.a b();

    ze0.a c();

    ze0.a g();

    LiveData<List<ThingEventLog>> k();

    void l();

    ze0.a o(long dayInSeconds);

    void p(String str);
}
