package com.tplink.iot.devices.featuredactions.view;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment;
import com.tplink.iot.devices.featuredactions.viewmodel.HubFeaturedActionViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import yq.FeaturedActionIntro;

/* JADX INFO: compiled from: HubFeaturedActionFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H\u0016R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/HubFAPersonDetectionAlarmFragment;", "Lcom/tplink/iot/devices/featuredactions/view/base/SimpleFeaturedActionFragment;", "Lcom/tplink/iot/devices/featuredactions/viewmodel/HubFeaturedActionViewModel;", "jf", "Lpf0/j;", "Vc", "onResume", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "selectedDevices", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "me", "(Ljava/util/List;)[Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "device", "", "td", "Lcom/tplink/libtpnetwork/enumerate/EnumIoTCategory;", "Gd", "Lyq/e;", "w", "Lyq/e;", "Ze", "()Lyq/e;", "intro", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubFAPersonDetectionAlarmFragment extends SimpleFeaturedActionFragment<HubFeaturedActionViewModel> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f39951x = new LinkedHashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final FeaturedActionIntro intro = c.f40000a.d();

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public List<EnumIoTCategory> Gd() {
        return r.l(EnumIoTCategory.CAMERA, EnumIoTCategory.TAPODOORBELL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Vc() {
        ((HubFeaturedActionViewModel) Dd()).n0();
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment
    /* JADX INFO: renamed from: Ze, reason: from getter */
    public FeaturedActionIntro getIntro() {
        return this.intro;
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment, com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39951x.clear();
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    /* JADX INFO: renamed from: jf, reason: merged with bridge method [inline-methods] */
    public HubFeaturedActionViewModel Sd() {
        String mDeviceIdMD5 = getMDeviceIdMD5();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        j.g(fragmentActivityRequireActivity, "requireActivity()");
        return (HubFeaturedActionViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new TPBaseDeviceViewModelFactory(requireActivity(), mDeviceIdMD5)).get(HubFeaturedActionViewModel.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public SmartInfo[] me(List<? extends BaseALIoTDevice> selectedDevices) {
        j.h(selectedDevices, "selectedDevices");
        return new SmartInfo[]{((HubFeaturedActionViewModel) Dd()).i0(ff(), selectedDevices)};
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment, com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((HubFeaturedActionViewModel) Dd()).l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public boolean td(BaseALIoTDevice device) {
        j.h(device, "device");
        ThingModel thingModelR = ((HubFeaturedActionViewModel) Dd()).R(device);
        return thingModelR != null && device.isSupportIoTCloud() && Ke(thingModelR, NotificationMsgBean.MsgType.PERSON_DETECTED);
    }
}
