package com.tplink.iot.view.quicksetup.sub.kasa;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.cloud.bean.thing.common.SubThingSetupInfo;
import com.tplink.iot.cloud.bean.thing.result.SubThingScanListResult;
import com.tplink.iot.databinding.FragmentKasaSubgSearchingDeviceBinding;
import com.tplink.iot.view.quicksetup.base.RemodelOnboardingLoadingUIResourceResolver;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGPairingDeviceListViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSearchingDeviceViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtapocameranetwork.model.camerahub.ChildBasicInfo;
import com.tplink.libtapocameranetwork.model.camerahub.ScanChildDeviceList;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import java.util.Iterator;
import java.util.List;
import uo.s;
import uo.y;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class SubGSearchingDeviceKasaFragment extends SubGBaseFragment<FragmentKasaSubgSearchingDeviceBinding, SubGSearchingDeviceViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f56723e = new Handler();

    class a implements Observer<p20.a<n<SubThingScanListResult>>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<n<SubThingScanListResult>> aVar) {
            n<SubThingScanListResult> nVarA = aVar.a();
            if (nVarA == null) {
                return;
            }
            SubThingScanListResult subThingScanListResultA = nVarA.a();
            if (nVarA.b() != 0 || subThingScanListResultA == null) {
                if (nVarA.b() == -1011) {
                    SubGSearchingDeviceKasaFragment.this.nf();
                    return;
                } else {
                    qb0.a.f("subg", "go to SubGNoFoundFragment 1111111111----请求失败");
                    SubGSearchingDeviceKasaFragment.this.De();
                    return;
                }
            }
            List<SubThingSetupInfo> childDeviceList = subThingScanListResultA.getChildDeviceList();
            String scanStatus = subThingScanListResultA.getScanStatus();
            if (childDeviceList != null && !childDeviceList.isEmpty()) {
                qb0.a.f("subg", "list has value");
                SubGSearchingDeviceKasaFragment.this.ff(childDeviceList, scanStatus);
            } else if (TextUtils.equals(SubThingScanListResult.ScanStatus.STATUS_SCANNING, scanStatus)) {
                qb0.a.f("subg", "scanning, 继续扫描");
                SubGSearchingDeviceKasaFragment.this.pe();
            } else {
                qb0.a.f("subg", "go to SubGNoFoundFragment 11111---idle");
                SubGSearchingDeviceKasaFragment.this.De();
            }
        }
    }

    class b implements Observer<p20.a<n<ScanChildDeviceList>>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<n<ScanChildDeviceList>> aVar) {
            n<ScanChildDeviceList> nVarA = aVar.a();
            if (nVarA == null) {
                return;
            }
            ScanChildDeviceList scanChildDeviceListA = nVarA.a();
            if (nVarA.b() == 0 && scanChildDeviceListA != null) {
                SubGSearchingDeviceKasaFragment.this.Fe(scanChildDeviceListA);
            } else {
                qb0.a.f("subg", "go to SubGNoFoundFragment 1111111111----请求失败");
                SubGSearchingDeviceKasaFragment.this.De();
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
                SubGSearchingDeviceKasaFragment.this.De();
            } else {
                SubGSearchingDeviceKasaFragment.this.Ze();
                SubGSearchingDeviceKasaFragment.this.ne();
            }
        }
    }

    class d implements Observer<p20.a<n<InheritInfoResult>>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<n<InheritInfoResult>> aVar) {
            if (aVar == null) {
                return;
            }
            n<InheritInfoResult> nVarA = aVar.a();
            if (!(nVarA != null && nVarA.b() == 0)) {
                SubGSearchingDeviceKasaFragment.this.Wc();
                return;
            }
            InheritInfoResult inheritInfoResultA = nVarA.a();
            if (inheritInfoResultA != null && inheritInfoResultA.isInheritStatus()) {
                SubGSearchingDeviceKasaFragment.this.ve();
            } else {
                SubGSearchingDeviceKasaFragment.this.Wc();
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((SubGBaseFragment) SubGSearchingDeviceKasaFragment.this).f56518d.R0(((SubGBaseFragment) SubGSearchingDeviceKasaFragment.this).f56518d.v0());
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((SubGBaseFragment) SubGSearchingDeviceKasaFragment.this).f56518d.j0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void De() {
        this.f56517c.Od("SubGNoFoundFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fe(@NonNull ScanChildDeviceList scanChildDeviceList) {
        if (!"idle".equals(scanChildDeviceList.getScanStatus())) {
            pe();
            return;
        }
        if (scanChildDeviceList.getError() != 0) {
            De();
            return;
        }
        List<ChildBasicInfo> childDeviceList = scanChildDeviceList.getChildDeviceList();
        if (childDeviceList == null || childDeviceList.isEmpty()) {
            De();
            return;
        }
        ChildBasicInfo childBasicInfo = childDeviceList.get(0);
        this.f56518d.r2(childBasicInfo.getDeviceId());
        this.f56518d.p2(childBasicInfo);
        this.f56518d.s2(childBasicInfo.getModel(), true);
        Ze();
        ne();
    }

    private void Ke() {
        this.f56518d.W0().observe(getViewLifecycleOwner(), new a());
        this.f56518d.Q0().observe(getViewLifecycleOwner(), new b());
        this.f56518d.Y.observe(getViewLifecycleOwner(), new c());
        this.f56518d.C0().observe(getViewLifecycleOwner(), new d());
    }

    private boolean Le(@NonNull SubDeviceModel subDeviceModel, @NonNull SubThingSetupInfo subThingSetupInfo) {
        return subDeviceModel.getEnumIoTCategory().value().equalsIgnoreCase(subThingSetupInfo.getCategory()) || subDeviceModel.value().equalsIgnoreCase(subThingSetupInfo.getDeviceModel()) || Ve(subDeviceModel, subThingSetupInfo);
    }

    @Deprecated
    private boolean Ve(@NonNull SubDeviceModel subDeviceModel, @NonNull SubThingSetupInfo subThingSetupInfo) {
        String deviceModel = subThingSetupInfo.getDeviceModel();
        SubDeviceModel subDeviceModel2 = SubDeviceModel.SWITCH_S210;
        if (subDeviceModel == subDeviceModel2 || subDeviceModel == SubDeviceModel.SWITCH_S220) {
            return subDeviceModel2.value().equalsIgnoreCase(deviceModel) || SubDeviceModel.SWITCH_S220.value().equalsIgnoreCase(deviceModel);
        }
        SubDeviceModel subDeviceModel3 = SubDeviceModel.BUTTON_S200B;
        if (subDeviceModel == subDeviceModel3 || subDeviceModel == SubDeviceModel.BUTTON_S200D) {
            return subDeviceModel3.value().equalsIgnoreCase(deviceModel) || SubDeviceModel.BUTTON_S200D.value().equalsIgnoreCase(deviceModel);
        }
        SubDeviceModel subDeviceModel4 = SubDeviceModel.SENSOR_T310;
        if (subDeviceModel == subDeviceModel4 || subDeviceModel == SubDeviceModel.SENSOR_T315) {
            return subDeviceModel4.value().equalsIgnoreCase(deviceModel) || SubDeviceModel.SENSOR_T315.value().equalsIgnoreCase(deviceModel);
        }
        SubDeviceModel subDeviceModel5 = SubDeviceModel.TRV_E100;
        return (subDeviceModel == subDeviceModel5 || subDeviceModel == SubDeviceModel.TRV_KE100 || subDeviceModel == SubDeviceModel.TRV_KE110) ? subDeviceModel5.value().equalsIgnoreCase(deviceModel) || SubDeviceModel.TRV_KE100.value().equalsIgnoreCase(deviceModel) || SubDeviceModel.TRV_KE110.value().equalsIgnoreCase(deviceModel) : subDeviceModel.value().equalsIgnoreCase(deviceModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ye(View view) {
        this.f56517c.Od("SubGHubListFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ff(List<SubThingSetupInfo> list, String str) {
        SubThingSetupInfo next;
        Iterator<SubThingSetupInfo> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Le(this.f56518d.J0(), next)) {
                    break;
                }
            }
        }
        if (next != null) {
            this.f56518d.r2(next.getDeviceId());
            this.f56518d.q2(next);
            this.f56518d.s2(next.getDeviceModel(), false);
            re();
            return;
        }
        if (SubThingScanListResult.ScanStatus.STATUS_SCANNING.equals(str)) {
            qb0.a.f("subg", "scanning, 发现的设备列表中无机型：" + this.f56518d.J0().value() + ", 继续扫描");
            pe();
            return;
        }
        qb0.a.f("subg", "scanning, 发现的设备列表中无机型：" + this.f56518d.J0().value() + ", ---idle 失败");
        De();
    }

    private void initView() {
        ((FragmentKasaSubgSearchingDeviceBinding) this.f56515a).d(this);
        ((FragmentKasaSubgSearchingDeviceBinding) this.f56515a).f33211e.setText(getString(R.string.subg_qs_connect_to_hub));
        ((FragmentKasaSubgSearchingDeviceBinding) this.f56515a).f33210d.setText(getString(R.string.wifi_setup_connecting_to_device_text));
        ((FragmentKasaSubgSearchingDeviceBinding) this.f56515a).f33207a.setImageAsset(this.f56518d.Y0().l());
        ((FragmentKasaSubgSearchingDeviceBinding) this.f56515a).f33208b.setImageAsset(this.f56518d.Y0().p());
        jf();
    }

    private void jf() {
        ((FragmentKasaSubgSearchingDeviceBinding) this.f56515a).f33212f.setAnimation(RemodelOnboardingLoadingUIResourceResolver.a());
        ((FragmentKasaSubgSearchingDeviceBinding) this.f56515a).f33212f.o(true);
        ((FragmentKasaSubgSearchingDeviceBinding) this.f56515a).f33212f.q();
    }

    private void me() {
        if (this.f56518d.J0().isCamera()) {
            SubGViewModel subGViewModel = this.f56518d;
            if (subGViewModel.f61973g && subGViewModel.f61972f != null) {
                ((SubGPairingDeviceListViewModel) new ViewModelProvider(requireActivity()).get(SubGPairingDeviceListViewModel.class)).s(this.f56518d.f61972f).C();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ne() {
        if (this.f56518d.e1()) {
            this.f56518d.z0();
        } else {
            Wc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nf() {
        v.n(requireContext(), new TPMaterialDialogV2.d() { // from class: tx.a
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f90255a.Ye(view);
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pe() {
        this.f56723e.postDelayed(new e(), 3000L);
    }

    private void qf() {
        SubGViewModel subGViewModel = this.f56518d;
        subGViewModel.g2(subGViewModel.v0());
    }

    private void re() {
        this.f56723e.postDelayed(new f(), 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ve() {
        this.f56517c.Od("SubGSelectInheritInfoFragment.TAG", null);
    }

    public void Ze() {
        s.g(this.f56518d.K0().getDeviceType(), this.f56518d.J0().value());
        this.f56518d.m0();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_subg_searching_device;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close && isAdded()) {
            this.f56518d.z2(20001);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Handler handler = this.f56723e;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView();
        this.f56517c.Le();
        this.f56518d.e2();
        me();
        qf();
        Ke();
        y.Q(this.f56518d.J0().value());
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: xe, reason: merged with bridge method [inline-methods] */
    public SubGSearchingDeviceViewModel cd() {
        return (SubGSearchingDeviceViewModel) ViewModelProviders.of(this).get(SubGSearchingDeviceViewModel.class);
    }
}
