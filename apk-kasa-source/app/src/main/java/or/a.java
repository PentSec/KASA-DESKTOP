package or;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature;
import com.tplink.libtapoiotapi.repository.child.SwitchRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ze0.q;

/* JADX INFO: compiled from: SwitchFirmwareErrorStatusFeatureHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\n¨\u0006\u000e"}, d2 = {"Lor/a;", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature$b;", "Lze0/q;", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "b", "Lcom/tplink/libtapoiotapi/repository/child/SwitchRepository;", "a", "Lcom/tplink/libtapoiotapi/repository/child/SwitchRepository;", "mSwitchRepository", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "checkedFirmwareDownloadStateLiveData", "<init>", "(Lcom/tplink/libtapoiotapi/repository/child/SwitchRepository;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements FirmwareErrorStatusFeature.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SwitchRepository mSwitchRepository;

    public a(SwitchRepository mSwitchRepository) {
        j.h(mSwitchRepository, "mSwitchRepository");
        this.mSwitchRepository = mSwitchRepository;
    }

    @Override // com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature.b
    public LiveData<FirmwareDownloadState> a() {
        MutableLiveData<FirmwareDownloadState> mutableLiveDataA1 = this.mSwitchRepository.A1();
        j.g(mutableLiveDataA1, "mSwitchRepository.checke…wareDownloadStateLiveData");
        return mutableLiveDataA1;
    }

    @Override // com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature.b
    public q<FirmwareDownloadState> b() {
        q<FirmwareDownloadState> qVarCheckFirmwareDownloadState = this.mSwitchRepository.checkFirmwareDownloadState();
        j.g(qVarCheckFirmwareDownloadState, "mSwitchRepository.checkFirmwareDownloadState()");
        return qVarCheckFirmwareDownloadState;
    }
}
