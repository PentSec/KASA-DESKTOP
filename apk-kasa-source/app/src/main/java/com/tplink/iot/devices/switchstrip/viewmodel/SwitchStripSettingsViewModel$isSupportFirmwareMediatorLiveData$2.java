package com.tplink.iot.devices.switchstrip.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.iot.z;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SwitchStripSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class SwitchStripSettingsViewModel$isSupportFirmwareMediatorLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Boolean>> {
    final /* synthetic */ SwitchStripSettingsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SwitchStripSettingsViewModel$isSupportFirmwareMediatorLiveData$2(SwitchStripSettingsViewModel switchStripSettingsViewModel) {
        super(0);
        this.this$0 = switchStripSettingsViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<Boolean> invoke() {
        final MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        LiveData liveDataH0 = this.this$0.H0();
        final SwitchStripSettingsViewModel switchStripSettingsViewModel = this.this$0;
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripSettingsViewModel$isSupportFirmwareMediatorLiveData$2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
                if (switchStripSettingsViewModel.getStartPosition() != -1) {
                    List<? extends BaseALIoTDevice> list2 = list;
                    if (list2 == null || list2.isEmpty()) {
                        return;
                    }
                    for (BaseALIoTDevice baseALIoTDevice : list) {
                        if (z.k(baseALIoTDevice, switchStripSettingsViewModel.getStartPosition())) {
                            Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
                            LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
                            mediatorLiveData.postValue(Boolean.valueOf(localIoTBaseDevice != null ? localIoTBaseDevice.isSupportFirmware() : false));
                            return;
                        }
                    }
                }
            }
        };
        mediatorLiveData.addSource(liveDataH0, new Observer() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripSettingsViewModel$isSupportFirmwareMediatorLiveData$2.c(lVar, obj);
            }
        });
        LiveData liveDataJ = this.this$0.J();
        final SwitchStripSettingsViewModel switchStripSettingsViewModel2 = this.this$0;
        final yf0.l<BaseALIoTDevice, pf0.j> lVar2 = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripSettingsViewModel$isSupportFirmwareMediatorLiveData$2.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                if (switchStripSettingsViewModel2.getStartPosition() == -1) {
                    Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
                    LocalIoTBaseDevice localIoTBaseDevice = localIoTDevice instanceof LocalIoTBaseDevice ? (LocalIoTBaseDevice) localIoTDevice : null;
                    mediatorLiveData.postValue(Boolean.valueOf(localIoTBaseDevice != null ? localIoTBaseDevice.isSupportFirmware() : false));
                }
            }
        };
        mediatorLiveData.addSource(liveDataJ, new Observer() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripSettingsViewModel$isSupportFirmwareMediatorLiveData$2.d(lVar2, obj);
            }
        });
        return mediatorLiveData;
    }
}
