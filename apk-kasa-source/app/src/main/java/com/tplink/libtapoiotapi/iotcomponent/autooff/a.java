package com.tplink.libtapoiotapi.iotcomponent.autooff;

import androidx.lifecycle.LiveData;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffStatusV2;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: AutoOffComponentProxy.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\nH&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006H\u0016R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/autooff/a;", "", "", "ver", "", "f", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "v", "config", "Lze0/a;", "t", "k", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffStatusV2;", "r", "Landroidx/lifecycle/LiveData;", "s", "()Landroidx/lifecycle/LiveData;", "autoOffConfigLiveData", "i", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "cachedAutoOffConfig", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a {

    /* JADX INFO: renamed from: com.tplink.libtapoiotapi.iotcomponent.autooff.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoOffComponentProxy.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C0408a {
        public static q<AutoOffStatusV2> a(a aVar) {
            q<AutoOffStatusV2> qVarK = q.K();
            kotlin.jvm.internal.j.g(qVarK, "empty()");
            return qVarK;
        }
    }

    boolean f(int ver);

    AutoOffConfig i();

    ze0.a k();

    q<AutoOffStatusV2> r();

    LiveData<AutoOffConfig> s();

    ze0.a t(AutoOffConfig config);

    q<AutoOffConfig> v();
}
