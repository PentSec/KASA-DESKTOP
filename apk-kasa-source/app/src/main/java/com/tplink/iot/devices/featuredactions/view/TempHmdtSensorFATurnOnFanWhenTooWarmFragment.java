package com.tplink.iot.devices.featuredactions.view;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment;
import com.tplink.iot.devices.featuredactions.viewmodel.TempHmdtSensorFeaturedActionViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import yq.FeaturedActionIntro;

/* JADX INFO: compiled from: TempHmdtSensorFeaturedActionFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0016J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H\u0016R\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/TempHmdtSensorFATurnOnFanWhenTooWarmFragment;", "Lcom/tplink/iot/devices/featuredactions/view/base/SimpleFeaturedActionFragment;", "Lcom/tplink/iot/devices/featuredactions/viewmodel/TempHmdtSensorFeaturedActionViewModel;", "jf", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "selectedDevices", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "me", "(Ljava/util/List;)[Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "device", "", "td", "Lcom/tplink/libtpnetwork/enumerate/EnumIoTCategory;", "Gd", "Lyq/e;", "Ze", "()Lyq/e;", "intro", "", "Cd", "()Ljava/lang/String;", "description", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHmdtSensorFATurnOnFanWhenTooWarmFragment extends SimpleFeaturedActionFragment<TempHmdtSensorFeaturedActionViewModel> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f39964w = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment, com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public String Cd() {
        String string;
        boolean zC;
        StringBuilder sb2;
        BaseALIoTDevice mALIoTDevice = ((TempHmdtSensorFeaturedActionViewModel) Dd()).getMALIoTDevice();
        if (mALIoTDevice != null) {
            if (mALIoTDevice.isTapoSensor()) {
                Object localIoTDevice = mALIoTDevice.getLocalIoTDevice();
                j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
                zC = j.c(((IoTSubDevice) localIoTDevice).getTempUnit(), EnumTemperatureUnit.CELSIUS.getValue());
            } else {
                zC = false;
            }
            int descriptionId = getIntro().getDescriptionId();
            Object[] objArr = new Object[1];
            if (zC) {
                sb2 = new StringBuilder();
                sb2.append(((TempHmdtSensorFeaturedActionViewModel) Dd()).getDEFAULT_CELSIUS_TEMPERATURE());
                sb2.append((char) 8451);
            } else {
                sb2 = new StringBuilder();
                sb2.append(((TempHmdtSensorFeaturedActionViewModel) Dd()).getDEFAULT_FAHRENHEIT_TEMPERATURE());
                sb2.append((char) 8457);
            }
            objArr[0] = sb2.toString();
            string = getString(descriptionId, objArr);
        } else {
            string = null;
        }
        if (string != null) {
            return string;
        }
        int descriptionId2 = getIntro().getDescriptionId();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(((TempHmdtSensorFeaturedActionViewModel) Dd()).getDEFAULT_CELSIUS_TEMPERATURE());
        sb3.append((char) 8451);
        String string2 = getString(descriptionId2, sb3.toString());
        j.g(string2, "getString(intro.descript…T_CELSIUS_TEMPERATURE}℃\")");
        return string2;
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public List<EnumIoTCategory> Gd() {
        return r.l(EnumIoTCategory.PLUG, EnumIoTCategory.PLUG_POWER_STRIP_SUB_PLUG);
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment
    /* JADX INFO: renamed from: Ze */
    public FeaturedActionIntro getIntro() {
        return e.f40011a.a();
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.SimpleFeaturedActionFragment, com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39964w.clear();
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    /* JADX INFO: renamed from: jf, reason: merged with bridge method [inline-methods] */
    public TempHmdtSensorFeaturedActionViewModel Sd() {
        String mDeviceIdMD5 = getMDeviceIdMD5();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        j.g(fragmentActivityRequireActivity, "requireActivity()");
        return (TempHmdtSensorFeaturedActionViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(requireActivity(), mDeviceIdMD5)).get(TempHmdtSensorFeaturedActionViewModel.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public SmartInfo[] me(List<? extends BaseALIoTDevice> selectedDevices) {
        j.h(selectedDevices, "selectedDevices");
        return new SmartInfo[]{((TempHmdtSensorFeaturedActionViewModel) Dd()).e0(ff(), selectedDevices)};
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
        if (((TempHmdtSensorFeaturedActionViewModel) Dd()).R(device) == null) {
            return false;
        }
        return device.isSupportIoTCloud();
    }
}
