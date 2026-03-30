package com.tplink.iot.Utils.extension;

import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DelegateUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/AndroidViewModel;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = BR.robotSetupViewModel)
public final class DelegateUtilsKt$activityIoTViewModels$1 extends Lambda implements yf0.a<ViewModelStore> {
    final /* synthetic */ Fragment $this_activityIoTViewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DelegateUtilsKt$activityIoTViewModels$1(Fragment fragment) {
        super(0);
        this.$this_activityIoTViewModels = fragment;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final ViewModelStore invoke() {
        ViewModelStore viewModelStore = this.$this_activityIoTViewModels.requireActivity().getViewModelStore();
        kotlin.jvm.internal.j.g(viewModelStore, "requireActivity().viewModelStore");
        return viewModelStore;
    }
}
