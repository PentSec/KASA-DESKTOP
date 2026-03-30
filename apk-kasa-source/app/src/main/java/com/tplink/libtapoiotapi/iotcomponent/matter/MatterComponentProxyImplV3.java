package com.tplink.libtapoiotapi.iotcomponent.matter;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterCommissionedStatusResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterSetupInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterStartCommissionResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.RemoveFabricParams;
import kotlin.Metadata;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: MatterComponentProxyImplV3.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u0016B\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0096\u0001J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003H\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00158\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017¨\u0006 "}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/matter/MatterComponentProxyImplV3;", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/AbstractMatterComponentProxyImpl;", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterSetupInfo;", "l", "", "ver", "", "f", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterStartCommissionResult;", "n", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterCommissionedStatusResult;", "d", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/RemoveFabricParams;", "params", "Lze0/a;", "w", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "mCommissionedStatusResultLiveData", "Landroidx/lifecycle/LiveData;", "a", "()Landroidx/lifecycle/LiveData;", "matterSetupInfoLiveData", "c", "commissionedStatusResultLiveData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "e", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MatterComponentProxyImplV3 extends AbstractMatterComponentProxyImpl implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ MatterComponentProxyImplV2 f66861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<MatterCommissionedStatusResult> mCommissionedStatusResultLiveData;

    /* JADX INFO: renamed from: com.tplink.libtapoiotapi.iotcomponent.matter.MatterComponentProxyImplV3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MatterComponentProxyImplV3.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/matter/MatterComponentProxyImplV3$a;", "", "", "ver", "", "a", "<init>", "()V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final boolean a(int ver) {
            return ver == 3;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatterComponentProxyImplV3(ThingContext thingContext) {
        super(thingContext);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.f66861c = new MatterComponentProxyImplV2(thingContext);
        this.mCommissionedStatusResultLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public LiveData<MatterSetupInfo> a() {
        return this.f66861c.a();
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public LiveData<MatterCommissionedStatusResult> c() {
        return this.mCommissionedStatusResultLiveData;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public q<MatterCommissionedStatusResult> d() {
        q qVarI = AbstractMatterComponentProxyImpl.I(this, "get_commissioned_status", null, MatterCommissionedStatusResult.class, false, 8, null);
        final l<MatterCommissionedStatusResult, pf0.j> lVar = new l<MatterCommissionedStatusResult, pf0.j>() { // from class: com.tplink.libtapoiotapi.iotcomponent.matter.MatterComponentProxyImplV3$getCommissionedStatus$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(MatterCommissionedStatusResult matterCommissionedStatusResult) {
                invoke2(matterCommissionedStatusResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MatterCommissionedStatusResult matterCommissionedStatusResult) {
                this.this$0.mCommissionedStatusResultLiveData.postValue(matterCommissionedStatusResult);
            }
        };
        q<MatterCommissionedStatusResult> qVarG = qVarI.G(new df0.g() { // from class: com.tplink.libtapoiotapi.iotcomponent.matter.i
            @Override // df0.g
            public final void accept(Object obj) {
                MatterComponentProxyImplV3.P(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "override fun getCommissi…Value(it)\n        }\n    }");
        return qVarG;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public boolean f(int ver) {
        return INSTANCE.a(ver);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public q<MatterSetupInfo> l() {
        return this.f66861c.l();
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public q<MatterStartCommissionResult> n() {
        return AbstractMatterComponentProxyImpl.I(this, "start_commission", null, MatterStartCommissionResult.class, false, 8, null);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public ze0.a w(RemoveFabricParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.a aVarB0 = AbstractMatterComponentProxyImpl.I(this, "remove_bind_fabric", params, Boolean.class, false, 8, null).b0();
        kotlin.jvm.internal.j.g(aVarB0, "postRequestByLocalOrClou…       ).ignoreElements()");
        return aVarB0;
    }
}
