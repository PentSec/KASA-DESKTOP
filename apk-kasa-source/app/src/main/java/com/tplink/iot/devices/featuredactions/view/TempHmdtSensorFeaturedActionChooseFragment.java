package com.tplink.iot.devices.featuredactions.view;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.FragmentKt;
import com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment;
import com.tplink.iot.devices.featuredactions.viewmodel.TempHmdtSensorFeaturedActionViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import yq.FeaturedActionChooseItem;

/* JADX INFO: compiled from: TempHmdtSensorFeaturedActionFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016R\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/TempHmdtSensorFeaturedActionChooseFragment;", "Lcom/tplink/iot/devices/featuredactions/view/base/AbstractFeaturedActionChooseFragment;", "", "Lyq/b;", "jd", "item", "Lpf0/j;", "U7", "Lcom/tplink/iot/devices/featuredactions/viewmodel/TempHmdtSensorFeaturedActionViewModel;", "r", "Lpf0/f;", "ud", "()Lcom/tplink/iot/devices/featuredactions/viewmodel/TempHmdtSensorFeaturedActionViewModel;", "mDeviceViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHmdtSensorFeaturedActionChooseFragment extends AbstractFeaturedActionChooseFragment {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f39967s = new LinkedHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mDeviceViewModel = kotlin.b.b(new yf0.a<TempHmdtSensorFeaturedActionViewModel>() { // from class: com.tplink.iot.devices.featuredactions.view.TempHmdtSensorFeaturedActionChooseFragment$mDeviceViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TempHmdtSensorFeaturedActionViewModel invoke() {
            TempHmdtSensorFeaturedActionChooseFragment tempHmdtSensorFeaturedActionChooseFragment = this.this$0;
            String mDeviceIdMD5 = tempHmdtSensorFeaturedActionChooseFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = tempHmdtSensorFeaturedActionChooseFragment.requireActivity();
            j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (TempHmdtSensorFeaturedActionViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(tempHmdtSensorFeaturedActionChooseFragment.requireActivity(), mDeviceIdMD5)).get(TempHmdtSensorFeaturedActionViewModel.class));
        }
    });

    private final TempHmdtSensorFeaturedActionViewModel ud() {
        return (TempHmdtSensorFeaturedActionViewModel) this.mDeviceViewModel.getValue();
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment, xq.e
    public void U7(FeaturedActionChooseItem item) {
        j.h(item, "item");
        super.U7(item);
        String id2 = item.getId();
        if (j.c(id2, "FA_TurnOnFanWhenTooWarm")) {
            FragmentKt.findNavController(this).navigate(R.id.action_tempHmdtSensorFeaturedActionChooseFragment_to_tempHmdtSensorFATurnOnFanWhenTooWarmFragment, pd());
        } else if (j.c(id2, "FA_TurnOnHumidifierWhenTooDry")) {
            FragmentKt.findNavController(this).navigate(R.id.action_tempHmdtSensorFeaturedActionChooseFragment_to_tempHmdtSensotFATurnOnHumidifierWhenTooDryFragment, pd());
        }
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39967s.clear();
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment
    public List<FeaturedActionChooseItem> jd() {
        if (ud().j0()) {
            e eVar = e.f40011a;
            return r.l(gd(eVar.a()), gd(eVar.c()));
        }
        e eVar2 = e.f40011a;
        return r.l(gd(eVar2.b()), gd(eVar2.d()));
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionChooseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
