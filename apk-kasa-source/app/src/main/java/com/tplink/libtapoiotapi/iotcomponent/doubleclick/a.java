package com.tplink.libtapoiotapi.iotcomponent.doubleclick;

import androidx.lifecycle.LiveData;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: DoubleClickComponentProxy.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/a;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DoubleClickInfoBean;", "info", "Lze0/a;", "m", "Lze0/q;", "o", "Landroidx/lifecycle/LiveData;", "p", "()Landroidx/lifecycle/LiveData;", "doubleClickInfoLiveData", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a {
    ze0.a m(DoubleClickInfoBean info);

    q<DoubleClickInfoBean> o();

    LiveData<DoubleClickInfoBean> p();
}
