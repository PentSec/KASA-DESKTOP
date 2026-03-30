package com.tplink.iot.kasadevices.onboarding.subg.view.pairing;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.cloud.bean.thing.common.SubThingSetupInfo;
import com.tplink.iot.cloud.bean.thing.result.SubThingScanListResult;
import com.tplink.iot.databinding.FragmentKasaSubgSearchingDeviceBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110SubGNoFoundFragment;
import com.tplink.iot.view.quicksetup.base.RemodelOnboardingLoadingUIResourceResolver;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSearchingDeviceViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtapocameranetwork.model.camerahub.ChildBasicInfo;
import com.tplink.libtapocameranetwork.model.camerahub.ScanChildDeviceList;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import java.util.Iterator;
import java.util.List;
import uo.y;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSubGSearchingDeviceFragment extends KasaSubGBaseFragment<FragmentKasaSubgSearchingDeviceBinding, SubGSearchingDeviceViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f44659e = new Handler();

    class a implements Observer<p20.a<zy.n<SubThingScanListResult>>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<zy.n<SubThingScanListResult>> aVar) {
            zy.n<SubThingScanListResult> nVarA = aVar.a();
            if (nVarA == null) {
                return;
            }
            SubThingScanListResult subThingScanListResultA = nVarA.a();
            if (nVarA.b() != 0 || subThingScanListResultA == null) {
                if (nVarA.b() == -1011) {
                    KasaSubGSearchingDeviceFragment.this.Ze();
                    return;
                } else {
                    qb0.a.f("subg", "go to SubGNoFoundFragment 1111111111----请求失败");
                    KasaSubGSearchingDeviceFragment.this.ve();
                    return;
                }
            }
            List<SubThingSetupInfo> childDeviceList = subThingScanListResultA.getChildDeviceList();
            String scanStatus = subThingScanListResultA.getScanStatus();
            if (childDeviceList != null && !childDeviceList.isEmpty()) {
                qb0.a.f("subg", "list has value");
                KasaSubGSearchingDeviceFragment.this.Ve(childDeviceList, scanStatus);
            } else if (TextUtils.equals(SubThingScanListResult.ScanStatus.STATUS_SCANNING, scanStatus)) {
                qb0.a.f("subg", "scanning, 继续扫描");
                KasaSubGSearchingDeviceFragment.this.me();
            } else {
                qb0.a.f("subg", "go to SubGNoFoundFragment 11111---idle");
                KasaSubGSearchingDeviceFragment.this.ve();
            }
        }
    }

    class b implements Observer<p20.a<zy.n<ScanChildDeviceList>>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<zy.n<ScanChildDeviceList>> aVar) {
            zy.n<ScanChildDeviceList> nVarA = aVar.a();
            if (nVarA == null) {
                return;
            }
            ScanChildDeviceList scanChildDeviceListA = nVarA.a();
            if (nVarA.b() == 0 && scanChildDeviceListA != null) {
                KasaSubGSearchingDeviceFragment.this.xe(scanChildDeviceListA);
            } else {
                qb0.a.f("subg", "go to SubGNoFoundFragment 1111111111----请求失败");
                KasaSubGSearchingDeviceFragment.this.ve();
            }
        }
    }

    class c implements Observer<p20.a<Boolean>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            Boolean boolA = aVar.a();
            if (boolA == null) {
                return;
            }
            if (!boolA.booleanValue()) {
                KasaSubGSearchingDeviceFragment.this.ve();
            } else {
                KasaSubGSearchingDeviceFragment.this.Le();
                KasaSubGSearchingDeviceFragment.this.le();
            }
        }
    }

    class d implements Observer<p20.a<zy.n<InheritInfoResult>>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<zy.n<InheritInfoResult>> aVar) {
            if (aVar == null) {
                return;
            }
            zy.n<InheritInfoResult> nVarA = aVar.a();
            if (!(nVarA != null && nVarA.b() == 0)) {
                KasaSubGSearchingDeviceFragment.this.Yc();
                return;
            }
            InheritInfoResult inheritInfoResultA = nVarA.a();
            if (inheritInfoResultA != null && inheritInfoResultA.isInheritStatus()) {
                KasaSubGSearchingDeviceFragment.this.pe();
            } else {
                KasaSubGSearchingDeviceFragment.this.Yc();
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((KasaSubGBaseFragment) KasaSubGSearchingDeviceFragment.this).f44597d.R0(((KasaSubGBaseFragment) KasaSubGSearchingDeviceFragment.this).f44597d.v0());
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((KasaSubGBaseFragment) KasaSubGSearchingDeviceFragment.this).f44597d.j0();
        }
    }

    private void De() {
        this.f44597d.W0().observe(getViewLifecycleOwner(), new a());
        this.f44597d.Q0().observe(getViewLifecycleOwner(), new b());
        this.f44597d.Y.observe(getViewLifecycleOwner(), new c());
        this.f44597d.C0().observe(getViewLifecycleOwner(), new d());
    }

    private boolean Fe(SubDeviceModel subDeviceModel, String str) {
        SubDeviceModel subDeviceModel2 = SubDeviceModel.SWITCH_S210;
        if (subDeviceModel == subDeviceModel2 || subDeviceModel == SubDeviceModel.SWITCH_S220) {
            return subDeviceModel2.value().equalsIgnoreCase(str) || SubDeviceModel.SWITCH_S220.value().equalsIgnoreCase(str);
        }
        SubDeviceModel subDeviceModel3 = SubDeviceModel.TRV_E100;
        return (subDeviceModel == subDeviceModel3 || subDeviceModel == SubDeviceModel.TRV_KE100 || subDeviceModel == SubDeviceModel.TRV_KE110) ? subDeviceModel3.value().equalsIgnoreCase(str) || SubDeviceModel.TRV_KE100.value().equalsIgnoreCase(str) || SubDeviceModel.TRV_KE110.value().equalsIgnoreCase(str) : subDeviceModel.value().equalsIgnoreCase(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ke(View view) {
        Vc(KasaSubGHubListFragment.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ve(List<SubThingSetupInfo> list, String str) {
        SubThingSetupInfo next;
        Iterator<SubThingSetupInfo> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Fe(this.f44597d.J0(), next.getDeviceModel())) {
                    break;
                }
            }
        }
        if (next != null) {
            this.f44597d.r2(next.getDeviceId());
            this.f44597d.q2(next);
            this.f44597d.s2(next.getDeviceModel(), false);
            ne();
            return;
        }
        if (SubThingScanListResult.ScanStatus.STATUS_SCANNING.equals(str)) {
            qb0.a.f("subg", "scanning, 发现的设备列表中无机型：" + this.f44597d.J0().value() + ", 继续扫描");
            me();
            return;
        }
        qb0.a.f("subg", "scanning, 发现的设备列表中无机型：" + this.f44597d.J0().value() + ", ---idle 失败");
        ve();
    }

    private void Ye() {
        ((FragmentKasaSubgSearchingDeviceBinding) this.f44594a).f33212f.setAnimation(RemodelOnboardingLoadingUIResourceResolver.a());
        ((FragmentKasaSubgSearchingDeviceBinding) this.f44594a).f33212f.o(true);
        ((FragmentKasaSubgSearchingDeviceBinding) this.f44594a).f33212f.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ze() {
        v.n(requireContext(), new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.q
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f44690a.Ke(view);
            }
        }, false);
    }

    private void ff() {
        SubGViewModel subGViewModel = this.f44597d;
        subGViewModel.g2(subGViewModel.v0());
    }

    private void initView() {
        ((FragmentKasaSubgSearchingDeviceBinding) this.f44594a).d(this);
        ((FragmentKasaSubgSearchingDeviceBinding) this.f44594a).f33211e.setText(getString(R.string.subg_qs_connect_to_hub));
        ((FragmentKasaSubgSearchingDeviceBinding) this.f44594a).f33210d.setText(getString(R.string.wifi_setup_connecting_to_device_text));
        ((FragmentKasaSubgSearchingDeviceBinding) this.f44594a).f33207a.setImageAsset(this.f44597d.Y0().l());
        ((FragmentKasaSubgSearchingDeviceBinding) this.f44594a).f33208b.setImageAsset(this.f44597d.Y0().p());
        Ye();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le() {
        if (this.f44597d.e1()) {
            this.f44597d.z0();
        } else {
            Yc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me() {
        this.f44659e.postDelayed(new e(), 3000L);
    }

    private void ne() {
        this.f44659e.postDelayed(new f(), 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pe() {
        Vc(KasaSubGSelectInheritInfoFragment.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ve() {
        if (this.f44597d.J0() == SubDeviceModel.TRV_KE110) {
            Vc(KasaKE110SubGNoFoundFragment.class);
        } else {
            Vc(KasaSubGNoFoundFragment.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xe(@NonNull ScanChildDeviceList scanChildDeviceList) {
        if (!"idle".equals(scanChildDeviceList.getScanStatus())) {
            me();
            return;
        }
        if (scanChildDeviceList.getError() != 0) {
            ve();
            return;
        }
        List<ChildBasicInfo> childDeviceList = scanChildDeviceList.getChildDeviceList();
        if (childDeviceList == null || childDeviceList.isEmpty()) {
            ve();
            return;
        }
        ChildBasicInfo childBasicInfo = childDeviceList.get(0);
        this.f44597d.r2(childBasicInfo.getDeviceId());
        this.f44597d.p2(childBasicInfo);
        Le();
        le();
    }

    public void Le() {
        this.f44597d.m0();
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_subg_searching_device;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close && isAdded()) {
            this.f44597d.z2(20001);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Handler handler = this.f44659e;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView();
        this.f44596c.Le();
        this.f44597d.e2();
        ff();
        De();
        y.Q(this.f44597d.J0().value());
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: re, reason: merged with bridge method [inline-methods] */
    public SubGSearchingDeviceViewModel gd() {
        return (SubGSearchingDeviceViewModel) ViewModelProviders.of(this).get(SubGSearchingDeviceViewModel.class);
    }
}
