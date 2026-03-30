package com.tplink.iot.Utils.extension;

import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DelegateUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/AndroidViewModel;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = BR.robotSetupViewModel)
public final class DelegateUtilsKt$iotViewModels$1 extends Lambda implements yf0.a<ViewModelStore> {
    final /* synthetic */ FragmentActivity $this_iotViewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DelegateUtilsKt$iotViewModels$1(FragmentActivity fragmentActivity) {
        super(0);
        this.$this_iotViewModels = fragmentActivity;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final ViewModelStore invoke() {
        ViewModelStore viewModelStore = this.$this_iotViewModels.getViewModelStore();
        kotlin.jvm.internal.j.g(viewModelStore, "viewModelStore");
        return viewModelStore;
    }
}
