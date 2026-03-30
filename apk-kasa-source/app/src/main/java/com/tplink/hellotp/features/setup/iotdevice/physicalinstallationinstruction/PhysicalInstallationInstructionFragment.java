package com.tplink.hellotp.features.setup.iotdevice.physicalinstallationinstruction;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView;
import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideViewModel;
import com.tplink.hellotp.features.setup.installguide.installguideitems.DeviceInstallItemResolver;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.NonSwipeableViewPager;
import com.tplinkra.iot.devices.DeviceRegistry;
import dm.e;
import java.util.ArrayList;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class PhysicalInstallationInstructionFragment extends AbstractInstallGuideFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceType f20876i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f20877k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f20878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AbstractInstallGuideFragment.AbstractInstallGuidePagerAdapter f20879p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f20880q = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int currentItem = ((AbstractInstallGuideFragment) PhysicalInstallationInstructionFragment.this).f20637f.getCurrentItem();
            if (currentItem < PhysicalInstallationInstructionFragment.this.f20879p.getCount() - 1) {
                ((AbstractInstallGuideFragment) PhysicalInstallationInstructionFragment.this).f20637f.setCurrentItem(currentItem + 1, false);
            } else if (PhysicalInstallationInstructionFragment.this.f20878o != null) {
                PhysicalInstallationInstructionFragment.this.f20878o.a();
            }
        }
    }

    public interface b {
        void a();
    }

    private class c extends AbstractInstallGuideFragment.AbstractInstallGuidePagerAdapter {
        public c(Context context, List<BaseInstallGuideViewModel> list) {
            super(context, list);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            BaseInstallGuideViewModel baseInstallGuideViewModel = (BaseInstallGuideViewModel) this.f20640b.get(i11);
            ViewPager viewPager = (ViewPager) viewGroup;
            View viewInflate = ((LayoutInflater) this.f20639a.getSystemService("layout_inflater")).inflate(DeviceInstallItemResolver.q(baseInstallGuideViewModel), viewGroup, false);
            ((AbstractInstallItemView) viewInflate).a(baseInstallGuideViewModel);
            ((Button) viewInflate.findViewById(i.install_guide_next_button)).setOnClickListener(PhysicalInstallationInstructionFragment.this.f20880q);
            viewPager.addView(viewInflate);
            return viewInflate;
        }
    }

    private List<BaseInstallGuideViewModel> Od() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BaseInstallGuideViewModel(p.tp_contact_sensor_apply_adhesive_title, p.tp_contact_sensor_apply_adhesive_desc, p.button_next_uppercase, h.cs100_physical_installation_guide_1));
        arrayList.add(new BaseInstallGuideViewModel(p.tp_contact_sensor_affix_title, p.tp_contact_sensor_affix_desc, p.tp_ms_all_set, h.cs100_physical_installation_guide_2));
        return arrayList;
    }

    public static PhysicalInstallationInstructionFragment ce(DeviceType deviceType, String str, b bVar) {
        PhysicalInstallationInstructionFragment physicalInstallationInstructionFragment = new PhysicalInstallationInstructionFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("PhysicalInstallationInstructionFragment.EXTRA_DEVICE_TYPE", deviceType);
        bundle.putString("PhysicalInstallationInstructionFragment.EXTRA_DEVICE_MODEL", str);
        physicalInstallationInstructionFragment.setArguments(bundle);
        physicalInstallationInstructionFragment.fe(bVar);
        return physicalInstallationInstructionFragment;
    }

    private List<BaseInstallGuideViewModel> de() {
        ArrayList arrayList = new ArrayList();
        int i11 = p.tp_ms_tools_you_need;
        int i12 = p.tp_ms_tools_you_need_desc;
        int i13 = p.button_next_uppercase;
        arrayList.add(new BaseInstallGuideViewModel(i11, i12, i13, h.ms100_physical_installation_guide_1));
        arrayList.add(new BaseInstallGuideViewModel(p.tp_ms_secure_sensor_title, p.tp_ms_secure_sensor_desc, i13, h.ms100_physical_installation_guide_2));
        arrayList.add(new BaseInstallGuideViewModel(p.tp_ms_affix_sensor, p.tp_ms_affix_sensor_desc, p.tp_ms_all_set, h.ms100_physical_installation_guide_3));
        return arrayList;
    }

    private void je() {
        Sd();
        this.f20637f = (NonSwipeableViewPager) this.f21518b.findViewById(i.install_guide_view);
        this.f20637f.setAdapter(Wd(getActivity(), w0()));
    }

    protected void Sd() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey("PhysicalInstallationInstructionFragment.EXTRA_DEVICE_TYPE")) {
                this.f20876i = (DeviceType) arguments.getSerializable("PhysicalInstallationInstructionFragment.EXTRA_DEVICE_TYPE");
            }
            if (arguments.containsKey("PhysicalInstallationInstructionFragment.EXTRA_DEVICE_MODEL")) {
                this.f20877k = arguments.getString("PhysicalInstallationInstructionFragment.EXTRA_DEVICE_MODEL");
            }
        }
    }

    protected <T> AbstractInstallGuideFragment.AbstractInstallGuidePagerAdapter Wd(Context context, List<T> list) {
        c cVar = new c(context, list);
        this.f20879p = cVar;
        return cVar;
    }

    public void fe(b bVar) {
        this.f20878o = bVar;
    }

    @Override // com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_install_guide, viewGroup, false);
        je();
        return this.f21518b;
    }

    protected List<BaseInstallGuideViewModel> w0() {
        return e.a(this.f20876i, this.f20877k) ? DeviceRegistry.Sensor.CS100.equalsIgnoreCase(this.f20877k) ? Od() : de() : new ArrayList();
    }
}
