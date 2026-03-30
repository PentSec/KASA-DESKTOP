package com.tplink.iot.devices.featuredactions.view;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment;
import com.tplink.iot.devices.featuredactions.viewmodel.ContactSensorFeaturedActionViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import yq.FeaturedActionIntro;

/* JADX INFO: compiled from: ContactSensorFeaturedActionFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H\u0016R\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/ContactSensorFALightWayWhenArrivingHomeFragment;", "Lcom/tplink/iot/devices/featuredactions/view/base/SimpleFeaturedActionFragment;", "Lcom/tplink/iot/devices/featuredactions/viewmodel/ContactSensorFeaturedActionViewModel;", "jf", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "selectedDevices", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "me", "(Ljava/util/List;)[Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "device", "", "td", "Lcom/tplink/libtpnetwork/enumerate/EnumIoTCategory;", "Gd", "Lyq/e;", "w", "Lyq/e;", "Ze", "()Lyq/e;", "intro", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ContactSensorFALightWayWhenArrivingHomeFragment extends SimpleFeaturedActionFragment<ContactSensorFeaturedActionViewModel> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f39936x = new LinkedHashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final FeaturedActionIntro intro = b.f39979a.b();

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public List<EnumIoTCategory> Gd() {
        return r.l(EnumIoTCategory.LIGHT, EnumIoTCategory.LIGHT_STRIP, EnumIoTCategory.PLUG_POWER_STRIP_SUB_BULB, EnumIoTCategory.PLUG, EnumIoTCategory.PLUG_POWER_STRIP_SUB_PLUG, EnumIoTCategory.SUBG_PLUGSWITCH_SWITCH, EnumIoTCategory.SWITCH, EnumIoTCategory.KASA_SWITCH_STRIP_SUB_DIMMER);
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment
    /* JADX INFO: renamed from: Ze, reason: from getter */
    public FeaturedActionIntro getIntro() {
        return this.intro;
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment, com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39936x.clear();
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    /* JADX INFO: renamed from: jf, reason: merged with bridge method [inline-methods] */
    public ContactSensorFeaturedActionViewModel Sd() {
        String mDeviceIdMD5 = getMDeviceIdMD5();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        j.g(fragmentActivityRequireActivity, "requireActivity()");
        return (ContactSensorFeaturedActionViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(requireActivity(), mDeviceIdMD5)).get(ContactSensorFeaturedActionViewModel.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public SmartInfo[] me(List<? extends BaseALIoTDevice> selectedDevices) {
        j.h(selectedDevices, "selectedDevices");
        return new SmartInfo[]{((ContactSensorFeaturedActionViewModel) Dd()).f0(ff(), selectedDevices)};
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment, com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public boolean td(BaseALIoTDevice device) {
        j.h(device, "device");
        ThingModel thingModelR = ((ContactSensorFeaturedActionViewModel) Dd()).R(device);
        return thingModelR != null && device.isSupportIoTCloud() && Le(thingModelR, "on");
    }
}
