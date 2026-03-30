package com.tplink.iot.Utils.extension;

import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DelegateUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/tplink/iot/viewmodel/iotplug/factory/IoTViewModelFactory;", "VM", "Landroidx/lifecycle/AndroidViewModel;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = BR.robotSetupViewModel)
public final class DelegateUtilsKt$activityIoTViewModels$factory$1 extends Lambda implements yf0.a<IoTViewModelFactory> {
    final /* synthetic */ String $deviceIdMD5;
    final /* synthetic */ Fragment $this_activityIoTViewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DelegateUtilsKt$activityIoTViewModels$factory$1(Fragment fragment, String str) {
        super(0);
        this.$this_activityIoTViewModels = fragment;
        this.$deviceIdMD5 = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final IoTViewModelFactory invoke() {
        return new IoTViewModelFactory(this.$this_activityIoTViewModels.requireActivity(), this.$deviceIdMD5);
    }
}
