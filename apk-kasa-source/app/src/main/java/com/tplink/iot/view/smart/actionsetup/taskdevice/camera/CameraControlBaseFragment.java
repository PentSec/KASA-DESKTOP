package com.tplink.iot.view.smart.actionsetup.taskdevice.camera;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.smart.taskdevice.camera.CameraControlViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import pf0.f;

/* JADX INFO: compiled from: CameraControlBaseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0005\u001a\u00020\u0004H\u0017R\u001b\u0010\u000b\u001a\u00020\u00068TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraControlBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlBaseFragment;", "Lpf0/j;", "initView", "Lcom/tplink/iot/viewmodel/smart/taskdevice/camera/CameraControlViewModel;", "p", "Lpf0/f;", "td", "()Lcom/tplink/iot/viewmodel/smart/taskdevice/camera/CameraControlViewModel;", "mBaseViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class CameraControlBaseFragment<VDB extends ViewDataBinding> extends DeviceControlBaseFragment<VDB> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f57447q = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f mBaseViewModel = kotlin.b.b(new yf0.a<CameraControlViewModel>(this) { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment$mBaseViewModel$2
        final /* synthetic */ CameraControlBaseFragment<VDB> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CameraControlViewModel invoke() {
            CameraControlBaseFragment<VDB> cameraControlBaseFragment = this.this$0;
            return (CameraControlViewModel) ((AndroidViewModel) new ViewModelProvider(cameraControlBaseFragment, new CameraViewModelFactory(cameraControlBaseFragment, cameraControlBaseFragment.getMDeviceIdMD5())).get(CameraControlViewModel.class));
        }
    });

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57447q.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    @CallSuper
    public void initView() {
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            deviceControlContainerFragmentPd.Wd(true);
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    protected CameraControlViewModel td() {
        return (CameraControlViewModel) this.mBaseViewModel.getValue();
    }
}
