package com.tplink.libtapoiotapi.iotcomponent.doubleclick;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: DoubleClickComponentProxyImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/DoubleClickComponentProxyImpl;", "Ld30/a;", "Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/a;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DoubleClickInfoBean;", "info", "Lpf0/j;", "M", "Lze0/a;", "m", "Lze0/q;", "o", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DoubleClickInfoBean;", "mDoubleClickInfo", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "mDoubleClickInfoLiveData", "Landroidx/lifecycle/LiveData;", "e", "Landroidx/lifecycle/LiveData;", "p", "()Landroidx/lifecycle/LiveData;", "doubleClickInfoLiveData", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DoubleClickComponentProxyImpl extends d30.a implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private DoubleClickInfoBean mDoubleClickInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<DoubleClickInfoBean> mDoubleClickInfoLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<DoubleClickInfoBean> doubleClickInfoLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleClickComponentProxyImpl(ThingContext thingContext) {
        super(thingContext);
        j.h(thingContext, "thingContext");
        MutableLiveData<DoubleClickInfoBean> mutableLiveData = new MutableLiveData<>();
        this.mDoubleClickInfoLiveData = mutableLiveData;
        this.doubleClickInfoLiveData = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t K(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(DoubleClickInfoBean doubleClickInfoBean) {
        this.mDoubleClickInfo = doubleClickInfoBean;
        this.mDoubleClickInfoLiveData.postValue(doubleClickInfoBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t N(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(DoubleClickComponentProxyImpl this$0, DoubleClickInfoBean info) {
        j.h(this$0, "this$0");
        j.h(info, "$info");
        this$0.M(info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.doubleclick.a
    public ze0.a m(final DoubleClickInfoBean info) {
        j.h(info, "info");
        DoubleClickInfoBean doubleClickInfoBean = this.mDoubleClickInfo;
        final DoubleClickInfoBean doubleClickInfoBeanCopy$default = doubleClickInfoBean != null ? DoubleClickInfoBean.copy$default(doubleClickInfoBean, false, null, 3, null) : null;
        q qVarB = B("set_double_click_info", info, Boolean.class);
        final DoubleClickComponentProxyImpl$setDoubleClickInfo$1 doubleClickComponentProxyImpl$setDoubleClickInfo$1 = new DoubleClickComponentProxyImpl$setDoubleClickInfo$1(this, info);
        ze0.a aVarL = qVarB.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.doubleclick.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return DoubleClickComponentProxyImpl.N(doubleClickComponentProxyImpl$setDoubleClickInfo$1, obj);
            }
        }).b0().l(new df0.a() { // from class: com.tplink.libtapoiotapi.iotcomponent.doubleclick.f
            @Override // df0.a
            public final void run() {
                DoubleClickComponentProxyImpl.O(this.f66834a, info);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotapi.iotcomponent.doubleclick.DoubleClickComponentProxyImpl$setDoubleClickInfo$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                DoubleClickInfoBean doubleClickInfoBean2 = doubleClickInfoBeanCopy$default;
                if (doubleClickInfoBean2 != null) {
                    this.M(doubleClickInfoBean2);
                }
            }
        };
        ze0.a aVarM = aVarL.m(new df0.g() { // from class: com.tplink.libtapoiotapi.iotcomponent.doubleclick.g
            @Override // df0.g
            public final void accept(Object obj) {
                DoubleClickComponentProxyImpl.P(lVar, obj);
            }
        });
        j.g(aVarM, "override fun setDoubleCl…Info)\n            }\n    }");
        return aVarM;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.doubleclick.a
    public q<DoubleClickInfoBean> o() {
        q qVarA = A("get_double_click_info", DoubleClickInfoBean.class);
        final DoubleClickComponentProxyImpl$getDoubleClickInfo$1 doubleClickComponentProxyImpl$getDoubleClickInfo$1 = new DoubleClickComponentProxyImpl$getDoubleClickInfo$1(this);
        q qVarQ0 = qVarA.q0(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.doubleclick.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return DoubleClickComponentProxyImpl.K(doubleClickComponentProxyImpl$getDoubleClickInfo$1, obj);
            }
        });
        final l<DoubleClickInfoBean, pf0.j> lVar = new l<DoubleClickInfoBean, pf0.j>() { // from class: com.tplink.libtapoiotapi.iotcomponent.doubleclick.DoubleClickComponentProxyImpl$getDoubleClickInfo$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DoubleClickInfoBean doubleClickInfoBean) {
                invoke2(doubleClickInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DoubleClickInfoBean it) {
                DoubleClickComponentProxyImpl doubleClickComponentProxyImpl = this.this$0;
                j.g(it, "it");
                doubleClickComponentProxyImpl.M(it);
            }
        };
        q<DoubleClickInfoBean> qVarG = qVarQ0.G(new df0.g() { // from class: com.tplink.libtapoiotapi.iotcomponent.doubleclick.d
            @Override // df0.g
            public final void accept(Object obj) {
                DoubleClickComponentProxyImpl.L(lVar, obj);
            }
        });
        j.g(qVarG, "override fun getDoubleCl…o(it)\n            }\n    }");
        return qVarG;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.doubleclick.a
    public LiveData<DoubleClickInfoBean> p() {
        return this.doubleClickInfoLiveData;
    }
}
