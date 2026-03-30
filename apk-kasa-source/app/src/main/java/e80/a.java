package e80;

import androidx.lifecycle.LiveData;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: SwitchDelayOffRepositoryDelegate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H&R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Le80/a;", "", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "j", "info", "Lze0/a;", "d", "Landroidx/lifecycle/LiveData;", "a", "()Landroidx/lifecycle/LiveData;", "delayOffInfoLiveData", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "f", "subgCheckedFwDownloadStateLiveData", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a {
    LiveData<DelayActionInfoBean> a();

    ze0.a d(DelayActionInfoBean info);

    LiveData<FirmwareDownloadState> f();

    q<DelayActionInfoBean> j();
}
