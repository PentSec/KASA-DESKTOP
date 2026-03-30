package com.tplink.libtapoiotapi.repository;

import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.IoTBaseRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IoTComponentProxyRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0017\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001a\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/IoTBaseRepository;", "Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/a;", "a", "Lpf0/f;", "u", "()Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/a;", "doubleClickComponentProxy", "Lcom/tplink/libtapoiotapi/iotcomponent/autooff/a;", "b", "Lcom/tplink/libtapoiotapi/iotcomponent/autooff/a;", "mAutoOffComponentProxy", "Lcom/tplink/libtapoiotapi/iotcomponent/lightautocontrol/a;", "c", "s", "()Lcom/tplink/libtapoiotapi/iotcomponent/lightautocontrol/a;", "autoLightControlComponentProxy", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "d", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "mMatterComponentProxy", "t", "()Lcom/tplink/libtapoiotapi/iotcomponent/autooff/a;", "autoOffComponentProxy", "v", "()Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "matterComponentProxy", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class IoTComponentProxyRepository extends IoTBaseRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f doubleClickComponentProxy;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private com.tplink.libtapoiotapi.iotcomponent.autooff.a mAutoOffComponentProxy;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f autoLightControlComponentProxy;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private com.tplink.libtapoiotapi.iotcomponent.matter.e mMatterComponentProxy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IoTComponentProxyRepository(ThingContext thingContext) {
        super(thingContext);
        j.h(thingContext, "thingContext");
        this.doubleClickComponentProxy = kotlin.b.b(new yf0.a<com.tplink.libtapoiotapi.iotcomponent.doubleclick.a>() { // from class: com.tplink.libtapoiotapi.repository.IoTComponentProxyRepository$doubleClickComponentProxy$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final com.tplink.libtapoiotapi.iotcomponent.doubleclick.a invoke() {
                com.tplink.libtapoiotapi.iotcomponent.doubleclick.b bVar = com.tplink.libtapoiotapi.iotcomponent.doubleclick.b.f66830a;
                TPBaseDeviceContext mThingContext = ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext;
                j.g(mThingContext, "mThingContext");
                return bVar.a((ThingContext) mThingContext);
            }
        });
        this.mAutoOffComponentProxy = com.tplink.libtapoiotapi.iotcomponent.autooff.b.f66816a.a(thingContext);
        this.autoLightControlComponentProxy = kotlin.b.b(new yf0.a<com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a>() { // from class: com.tplink.libtapoiotapi.repository.IoTComponentProxyRepository$autoLightControlComponentProxy$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a invoke() {
                com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.b bVar = com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.b.f66845a;
                TPBaseDeviceContext mThingContext = ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext;
                j.g(mThingContext, "mThingContext");
                return bVar.a((ThingContext) mThingContext);
            }
        });
        this.mMatterComponentProxy = com.tplink.libtapoiotapi.iotcomponent.matter.f.f66870a.a(thingContext);
    }

    public final com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a s() {
        return (com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.a) this.autoLightControlComponentProxy.getValue();
    }

    public final com.tplink.libtapoiotapi.iotcomponent.autooff.a t() {
        com.tplink.libtapoiotapi.iotcomponent.autooff.b bVar = com.tplink.libtapoiotapi.iotcomponent.autooff.b.f66816a;
        if (this.mAutoOffComponentProxy.f(bVar.b((ThingContext) this.mThingContext))) {
            return this.mAutoOffComponentProxy;
        }
        T mThingContext = this.mThingContext;
        j.g(mThingContext, "mThingContext");
        com.tplink.libtapoiotapi.iotcomponent.autooff.a aVarA = bVar.a((ThingContext) mThingContext);
        this.mAutoOffComponentProxy = aVarA;
        return aVarA;
    }

    public final com.tplink.libtapoiotapi.iotcomponent.doubleclick.a u() {
        return (com.tplink.libtapoiotapi.iotcomponent.doubleclick.a) this.doubleClickComponentProxy.getValue();
    }

    public final com.tplink.libtapoiotapi.iotcomponent.matter.e v() {
        if (this.mMatterComponentProxy.f(d30.b.f74377a.a((ThingContext) this.mThingContext, com.tplink.libtapoiotapi.iotcomponent.matter.e.INSTANCE.a()))) {
            return this.mMatterComponentProxy;
        }
        com.tplink.libtapoiotapi.iotcomponent.matter.f fVar = com.tplink.libtapoiotapi.iotcomponent.matter.f.f66870a;
        T mThingContext = this.mThingContext;
        j.g(mThingContext, "mThingContext");
        com.tplink.libtapoiotapi.iotcomponent.matter.e eVarA = fVar.a((ThingContext) mThingContext);
        this.mMatterComponentProxy = eVarA;
        return eVarA;
    }
}
