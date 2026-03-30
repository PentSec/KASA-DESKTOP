package qq;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterCommissionedStatusResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterSetupInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterStartCommissionResult;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: MatterSetupCodeViewModelDelegate.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\t\u001a\u00020\u0002H&J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH&R\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R$\u0010\u0019\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00160\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00160\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R$\u0010\u001d\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00160\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001e"}, d2 = {"Lqq/h;", "", "Lpf0/j;", "f", "", "restart", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterStartCommissionResult;", "i", "d", "", "fabricIndex", "m", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterSetupInfo;", "a", "()Landroidx/lifecycle/LiveData;", "matterSetupInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterCommissionedStatusResult;", "c", "commissionedStatusResultLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "k", "()Landroidx/lifecycle/MutableLiveData;", "setupInfoRequestEvent", "e", "getCommissionedStatusRequestEvent", "j", "startCommissionRequestEvent", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface h {
    LiveData<MatterSetupInfo> a();

    LiveData<MatterCommissionedStatusResult> c();

    void d();

    MutableLiveData<p20.a<Integer>> e();

    void f();

    q<MatterStartCommissionResult> i(boolean restart);

    MutableLiveData<p20.a<Integer>> j();

    MutableLiveData<p20.a<Integer>> k();

    void m(int i11);
}
