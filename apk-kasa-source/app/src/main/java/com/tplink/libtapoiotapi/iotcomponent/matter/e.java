package com.tplink.libtapoiotapi.iotcomponent.matter;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterCommissionedStatusResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterSetupInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterStartCommissionResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.RemoveFabricParams;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: MatterComponentProxy.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "", "", "ver", "", "f", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterSetupInfo;", "l", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterStartCommissionResult;", "n", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterCommissionedStatusResult;", "d", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/RemoveFabricParams;", "params", "Lze0/a;", "w", "Landroidx/lifecycle/LiveData;", "a", "()Landroidx/lifecycle/LiveData;", "matterSetupInfoLiveData", "c", "commissionedStatusResultLiveData", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f66868a;

    /* JADX INFO: renamed from: com.tplink.libtapoiotapi.iotcomponent.matter.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MatterComponentProxy.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/matter/e$a;", "", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumIoTComponent;", "b", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumIoTComponent;", "a", "()Lcom/tplink/libtapoiotnetwork/enumerate/EnumIoTComponent;", "component", "<init>", "()V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f66868a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final EnumIoTComponent component = EnumIoTComponent.MATTER;

        private Companion() {
        }

        public final EnumIoTComponent a() {
            return component;
        }
    }

    /* JADX INFO: compiled from: MatterComponentProxy.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        public static q<MatterCommissionedStatusResult> a(e eVar) {
            q<MatterCommissionedStatusResult> qVarK = q.K();
            kotlin.jvm.internal.j.g(qVarK, "empty()");
            return qVarK;
        }

        public static LiveData<MatterCommissionedStatusResult> b(e eVar) {
            return new MutableLiveData();
        }

        public static ze0.a c(e eVar, RemoveFabricParams params) {
            kotlin.jvm.internal.j.h(params, "params");
            ze0.a aVarE = ze0.a.e();
            kotlin.jvm.internal.j.g(aVarE, "complete()");
            return aVarE;
        }

        public static q<MatterStartCommissionResult> d(e eVar) {
            q<MatterStartCommissionResult> qVarK = q.K();
            kotlin.jvm.internal.j.g(qVarK, "empty()");
            return qVarK;
        }
    }

    LiveData<MatterSetupInfo> a();

    LiveData<MatterCommissionedStatusResult> c();

    q<MatterCommissionedStatusResult> d();

    boolean f(int ver);

    q<MatterSetupInfo> l();

    q<MatterStartCommissionResult> n();

    ze0.a w(RemoveFabricParams params);
}
