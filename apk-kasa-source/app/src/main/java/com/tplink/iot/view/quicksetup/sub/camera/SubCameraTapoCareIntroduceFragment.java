package com.tplink.iot.view.quicksetup.sub.camera;

import android.util.Pair;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.cloud.bean.thing.common.SubThingSetupInfo;
import com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.camera.SubCameraTapoCareIntroduceViewModel;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtdp.bean.TDPCameraDevice;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ze0.q;

/* JADX INFO: compiled from: SubCameraTapoCareIntroduceFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0014J\b\u0010\u0004\u001a\u00020\u0002H\u0014J\b\u0010\u0006\u001a\u00020\u0005H\u0014J \u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\b0\u0007H\u0014J\b\u0010\u000e\u001a\u00020\rH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\u001c\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\bH\u0014R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camera/SubCameraTapoCareIntroduceFragment;", "Lcom/tplink/iot/view/ipcamera/onboardingv2/common/CameraTapoCareIntroduceCommonFragment;", "", "Vc", "Wc", "Lcom/tplink/libtapocameranetwork/bean/DeviceModel;", "Uc", "Lze0/q;", "Landroid/util/Pair;", "Lcom/tplink/libiotcloud/bean/cloudvideo/DeviceCloudProductV2;", "", "Lcom/tplink/iot/cloud/bean/cloudvideo/common/OrderInfo;", "Rc", "Lpf0/j;", "gd", "Lcom/tplink/libtdp/bean/TDPCameraDevice;", "Tc", "cd", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGViewModel;", "e", "Lpf0/f;", "sd", "()Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGViewModel;", "subGViewModel", "Lcom/tplink/iot/viewmodel/quicksetup/subg/camera/SubCameraTapoCareIntroduceViewModel;", "f", "rd", "()Lcom/tplink/iot/viewmodel/quicksetup/subg/camera/SubCameraTapoCareIntroduceViewModel;", "subCameraTapoCareIntroduceViewModel", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraTapoCareIntroduceFragment extends CameraTapoCareIntroduceCommonFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f56631g = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f subGViewModel = kotlin.b.b(new yf0.a<SubGViewModel>() { // from class: com.tplink.iot.view.quicksetup.sub.camera.SubCameraTapoCareIntroduceFragment$subGViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SubGViewModel invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (SubGViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SubGViewModel.class);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f subCameraTapoCareIntroduceViewModel = kotlin.b.b(new yf0.a<SubCameraTapoCareIntroduceViewModel>() { // from class: com.tplink.iot.view.quicksetup.sub.camera.SubCameraTapoCareIntroduceFragment$subCameraTapoCareIntroduceViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SubCameraTapoCareIntroduceViewModel invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (SubCameraTapoCareIntroduceViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SubCameraTapoCareIntroduceViewModel.class);
        }
    });

    private final SubCameraTapoCareIntroduceViewModel rd() {
        return (SubCameraTapoCareIntroduceViewModel) this.subCameraTapoCareIntroduceViewModel.getValue();
    }

    private final SubGViewModel sd() {
        return (SubGViewModel) this.subGViewModel.getValue();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    protected q<Pair<DeviceCloudProductV2, List<OrderInfo>>> Rc() {
        return rd().r(Vc(), Wc());
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    protected TDPCameraDevice Tc() {
        TDPCameraDevice tDPCameraDevice = new TDPCameraDevice();
        SubThingSetupInfo subThingSetupInfoD0 = sd().D0();
        tDPCameraDevice.setDeviceId(subThingSetupInfoD0 != null ? subThingSetupInfoD0.getDeviceId() : null);
        SubThingSetupInfo subThingSetupInfoD02 = sd().D0();
        tDPCameraDevice.setDeviceModel(subThingSetupInfoD02 != null ? subThingSetupInfoD02.getDeviceModel() : null);
        return tDPCameraDevice;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    protected DeviceModel Uc() {
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(sd().J0().value());
        j.g(deviceModelFromValue, "fromValue(subGViewModel.currentModel.value())");
        return deviceModelFromValue;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    protected String Vc() {
        String strE0 = sd().E0();
        return strE0 == null ? "" : strE0;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    protected String Wc() {
        String deviceType = sd().K0().getDeviceType();
        j.g(deviceType, "subGViewModel.deviceType.deviceType");
        return deviceType;
    }

    public void _$_clearFindViewByIdCache() {
        this.f56631g.clear();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    protected Pair<DeviceCloudProductV2, List<OrderInfo>> cd() {
        return rd().u();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    protected void gd() {
        this.f52036c.Od("SubCameraSdCardHintFragment.TAG", null);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
