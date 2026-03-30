package com.tplink.hellotp.features.setup.installguide;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideViewModel;
import com.tplink.hellotp.features.setup.installguide.installguideitems.DeviceInstallItemResolver;
import com.tplink.hellotp.model.DeviceType;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MS100AndCS100InstallGuideFragment extends InstallGuideFragment {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f20669s = MS100AndCS100InstallGuideFragment.class.getSimpleName() + "_EXTRA_DEVICE_MODEL";

    private void Ed() {
        String strGd = Gd();
        List<BaseInstallGuideViewModel> listN = TextUtils.isEmpty(strGd) ? DeviceInstallItemResolver.n(this.f20650p) : DeviceInstallItemResolver.p(this.f20650p, strGd);
        if (listN != null) {
            this.f20637f.setAdapter(Cd(getActivity(), listN));
            if (this.f20638g) {
                this.f20637f.setCurrentItem(listN.size() - 1);
            }
        }
    }

    private String Gd() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return "";
        }
        String str = f20669s;
        return !arguments.containsKey(str) ? "" : arguments.getString(str);
    }

    public static MS100AndCS100InstallGuideFragment Ld(DeviceType deviceType, String str) {
        MS100AndCS100InstallGuideFragment mS100AndCS100InstallGuideFragment = new MS100AndCS100InstallGuideFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("InstallGuideFragment_deviceType", deviceType);
        bundle.putString(f20669s, str);
        mS100AndCS100InstallGuideFragment.setArguments(bundle);
        return mS100AndCS100InstallGuideFragment;
    }

    @Override // com.tplink.hellotp.features.setup.installguide.InstallGuideFragment, com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        Ed();
        return viewOnCreateView;
    }
}
