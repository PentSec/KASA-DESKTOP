package com.tplink.iot.base;

import android.content.Intent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.viewmodel.common.LocationViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseLocationFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LocationViewModel f24833c;

    class a implements Observer<Integer> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            if (num != null && num.intValue() == 0) {
                f0.j();
                BaseLocationFragment.this.Yc();
            } else if (num == null || num.intValue() != 30) {
                f0.j();
                f0.A(BaseLocationFragment.this.getActivity(), R.string.operation_failed_try_again);
            } else {
                f0.j();
                f0.F(BaseLocationFragment.this.getActivity(), R.string.get_location_info_failed_tips);
            }
        }
    }

    class b implements TPMaterialDialogV2.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BaseLocationFragment.this.Wc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wc() {
        if (m00.a.a(getActivity())) {
            Zc();
        } else {
            startActivityForResult(new Intent(getActivity(), (Class<?>) LocationPrepareActivity.class), 300);
        }
    }

    private void Zc() {
        f0.w(getActivity());
        this.f24833c.q();
    }

    private void jd() {
        new TPMaterialDialogV2.Builder(getContext()).j(getString(R.string.set_sunrise_sunset_limit_same_network_tips)).setCancelable(false).c(false).l(R.string.action_no, R.color.common_iot_light_black, null).o(R.string.action_yes, R.color.common_iot_main_blue, new b()).g(8, 8).create().show();
    }

    private void kd() {
        LocationViewModel locationViewModel = this.f24833c;
        if (locationViewModel != null) {
            locationViewModel.r().observe(this, new a());
        }
    }

    public void Vc(String str) {
        if (this.f24833c == null) {
            this.f24833c = (LocationViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, str)).get(LocationViewModel.class);
            kd();
        }
        if (gd(str)) {
            Yc();
        } else {
            jd();
        }
    }

    public abstract void Yc();

    public LocalIoTBaseDevice cd(String str) {
        return b30.a.a(TPIoTClientManager.M1(str));
    }

    public boolean gd(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        LocalIoTBaseDevice localIoTBaseDeviceCd = cd(str);
        if (localIoTBaseDeviceCd != null) {
            qb0.a.b("hasSetLocationInfo: " + localIoTBaseDeviceCd.getNickname() + SSLClient.WHITE_SPACE + localIoTBaseDeviceCd.isHasSetLocationInfo());
        } else {
            qb0.a.b("hasSetLocationInfo: null device false");
        }
        return localIoTBaseDeviceCd != null && localIoTBaseDeviceCd.isHasSetLocationInfo();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 300 && m00.a.a(getActivity())) {
            Zc();
        }
        super.onActivityResult(i11, i12, intent);
    }
}
