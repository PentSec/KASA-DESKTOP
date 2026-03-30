package com.tplink.hellotp.features.setup.installguide;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tplink.hellotp.features.setup.installguide.InstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideViewModel;
import com.tplink.hellotp.features.setup.installguide.installguideitems.DeviceInstallItemResolver;
import java.util.List;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DoorLockInstallGuideFragment extends InstallGuideFragment {

    private class a extends InstallGuideFragment.InstallGuidePagerAdapter {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.setup.installguide.DoorLockInstallGuideFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0339a implements View.OnClickListener {
            ViewOnClickListenerC0339a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DoorLockInstallGuideFragment doorLockInstallGuideFragment = DoorLockInstallGuideFragment.this;
                if (doorLockInstallGuideFragment.f20649o != null) {
                    doorLockInstallGuideFragment.f20637f.setCurrentItem(2, false);
                }
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DoorLockInstallGuideFragment.this.f20637f.setCurrentItem(1, false);
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DoorLockInstallGuideFragment.this.f20637f.setCurrentItem(2, false);
            }
        }

        class d implements View.OnClickListener {
            d() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DoorLockInstallGuideFragment.this.f20649o.Dd();
            }
        }

        public a(Context context, List<BaseInstallGuideViewModel> list) {
            super(context, list);
        }

        @Override // com.tplink.hellotp.features.setup.installguide.InstallGuideFragment.InstallGuidePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            View view = (View) super.instantiateItem(viewGroup, i11);
            if (i11 == 0) {
                Button button = (Button) view.findViewById(i.sec_button);
                button.setVisibility(0);
                button.setText(p.smart_switch_install_guide_yes_i_have);
                button.setOnClickListener(new ViewOnClickListenerC0339a());
                ((Button) view.findViewById(i.install_guide_next_button)).setOnClickListener(new b());
            } else if (i11 == 1) {
                int i12 = i.install_guide_next_button;
                ((Button) view.findViewById(i12)).setText(p.install_lock_ready_button_text);
                ((Button) view.findViewById(i12)).setOnClickListener(new c());
            } else if (i11 == 2) {
                ((Button) view.findViewById(i.install_guide_next_button)).setOnClickListener(new d());
            }
            return view;
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.InstallGuideFragment
    protected <T> InstallGuideFragment.InstallGuidePagerAdapter Cd(Context context, List<T> list) {
        return new a(getActivity(), DeviceInstallItemResolver.n(this.f20650p));
    }

    @Override // com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment
    public boolean td() {
        if (this.f20637f.getCurrentItem() != 2) {
            return super.td();
        }
        this.f20637f.setCurrentItem(0, false);
        return true;
    }
}
