package com.tplink.iot.view.smart.actionsetup.taskdevice;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.smart.taskdevice.DeviceControlBaseViewModel;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;

/* JADX INFO: compiled from: DeviceControlBaseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u0012\u0010\r\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H$J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u001b\u0010\u0016\u001a\u00020\u00118TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u0004\u0018\u00010\u001e8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "Lpf0/j;", "rd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "qd", "gd", "", "onBackPressed", "Lcom/tplink/iot/viewmodel/smart/taskdevice/DeviceControlBaseViewModel;", "i", "Lpf0/f;", "jd", "()Lcom/tplink/iot/viewmodel/smart/taskdevice/DeviceControlBaseViewModel;", "mBaseViewModel", "k", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "kd", "()Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "setMCachedThingAction", "(Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;)V", "mCachedThingAction", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlContainerFragment;", "pd", "()Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlContainerFragment;", "mContainerFragment", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class DeviceControlBaseFragment<VDB extends ViewDataBinding> extends IoTMVVMBaseFragment<VDB> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private SmartThingAction mCachedThingAction;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f57430o = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mBaseViewModel = kotlin.b.b(new yf0.a<DeviceControlBaseViewModel>(this) { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment$mBaseViewModel$2
        final /* synthetic */ DeviceControlBaseFragment<VDB> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final DeviceControlBaseViewModel invoke() {
            DeviceControlBaseFragment<VDB> deviceControlBaseFragment = this.this$0;
            return (DeviceControlBaseViewModel) ((AndroidViewModel) new ViewModelProvider(deviceControlBaseFragment, new TPBaseDeviceViewModelFactory(deviceControlBaseFragment, deviceControlBaseFragment.getMDeviceIdMD5())).get(DeviceControlBaseViewModel.class));
        }
    });

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57430o.clear();
    }

    public abstract void gd(SmartThingAction smartThingAction);

    protected DeviceControlBaseViewModel jd() {
        return (DeviceControlBaseViewModel) this.mBaseViewModel.getValue();
    }

    /* JADX INFO: renamed from: kd, reason: from getter */
    protected final SmartThingAction getMCachedThingAction() {
        return this.mCachedThingAction;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        qd(this.mCachedThingAction);
    }

    protected final DeviceControlContainerFragment pd() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof DeviceControlContainerFragment) {
            return (DeviceControlContainerFragment) parentFragment;
        }
        return null;
    }

    protected abstract void qd(SmartThingAction smartThingAction);

    public final void rd(SmartThingAction smartThingAction) {
        this.mCachedThingAction = smartThingAction;
    }
}
