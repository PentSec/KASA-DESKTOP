package com.tplink.libtapoiotapi.iotcomponent.matter;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapoiotapi.iotcomponent.matter.e;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterCommissionedStatusResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterSetupInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterStartCommissionResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.RemoveFabricParams;
import kotlin.Metadata;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: MatterComponentProxyImplV2.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u000fB\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016R\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/matter/MatterComponentProxyImplV2;", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/AbstractMatterComponentProxyImpl;", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "", "ver", "", "f", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterSetupInfo;", "l", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "mMatterSetupInfoLiveData", "Landroidx/lifecycle/LiveData;", "a", "()Landroidx/lifecycle/LiveData;", "matterSetupInfoLiveData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "d", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MatterComponentProxyImplV2 extends AbstractMatterComponentProxyImpl implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<MatterSetupInfo> mMatterSetupInfoLiveData;

    /* JADX INFO: renamed from: com.tplink.libtapoiotapi.iotcomponent.matter.MatterComponentProxyImplV2$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MatterComponentProxyImplV2.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/matter/MatterComponentProxyImplV2$a;", "", "", "ver", "", "a", "<init>", "()V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final boolean a(int ver) {
            return ver == 2;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatterComponentProxyImplV2(ThingContext thingContext) {
        super(thingContext);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.mMatterSetupInfoLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public LiveData<MatterSetupInfo> a() {
        return this.mMatterSetupInfoLiveData;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public LiveData<MatterCommissionedStatusResult> c() {
        return e.b.b(this);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public q<MatterCommissionedStatusResult> d() {
        return e.b.a(this);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public boolean f(int ver) {
        return INSTANCE.a(ver);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public q<MatterSetupInfo> l() {
        q qVarI = AbstractMatterComponentProxyImpl.I(this, "get_matter_setup_info", null, MatterSetupInfo.class, false, 8, null);
        final l<MatterSetupInfo, pf0.j> lVar = new l<MatterSetupInfo, pf0.j>() { // from class: com.tplink.libtapoiotapi.iotcomponent.matter.MatterComponentProxyImplV2$getMatterSetupInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(MatterSetupInfo matterSetupInfo) {
                invoke2(matterSetupInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MatterSetupInfo matterSetupInfo) {
                this.this$0.mMatterSetupInfoLiveData.postValue(matterSetupInfo);
            }
        };
        q<MatterSetupInfo> qVarG = qVarI.G(new df0.g() { // from class: com.tplink.libtapoiotapi.iotcomponent.matter.h
            @Override // df0.g
            public final void accept(Object obj) {
                MatterComponentProxyImplV2.P(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "override fun getMatterSe…Value(it)\n        }\n    }");
        return qVarG;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public q<MatterStartCommissionResult> n() {
        return e.b.d(this);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.matter.e
    public ze0.a w(RemoveFabricParams removeFabricParams) {
        return e.b.c(this, removeFabricParams);
    }
}
