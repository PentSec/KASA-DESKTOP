package com.tplink.iot.kasadevices.onboarding.subg.view.pairing;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.cloud.bean.thing.common.SubThingCategoryBean;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingSupportCategory;
import com.tplink.iot.databinding.FragmentKasaSubgHubListBinding;
import com.tplink.iot.devices.iothub.exception.HubNeedUpgradeException;
import com.tplink.iot.devices.iothub.exception.HubReachMaxLoadException;
import com.tplink.iot.kasadevices.onboarding.subg.adapter.KasaSubGSetupHubCandidateAdapter;
import com.tplink.iot.kasadevices.onboarding.subg.view.KasaSubGOnBoardingActivity;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.view.ipcamera.setting.firmware.FirmwareUpdateNewIpcActivity;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGHubListViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGPairingDeviceListViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import uo.y;
import ze0.t;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSubGHubListFragment extends KasaSubGBaseFragment<FragmentKasaSubgHubListBinding, SubGHubListViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private KasaSubGSetupHubCandidateAdapter f44655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private KasaSubGSetupHubCandidateAdapter f44656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SubGPairingDeviceListViewModel f44657g;

    private void De() {
        ((SubGHubListViewModel) this.f44595b).C().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f44676a.xe((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t Fe(ot.b bVar, Boolean bool) throws Exception {
        return bool.booleanValue() ? ze0.q.L(new HubReachMaxLoadException()) : le(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t Ke(BaseALIoTDevice baseALIoTDevice, Boolean bool) throws Exception {
        return bool.booleanValue() ? ze0.q.L(new HubNeedUpgradeException()) : ((SubGHubListViewModel) this.f44595b).G(baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Le(ot.b bVar, ThingSupportCategory thingSupportCategory) throws Exception {
        f0.j();
        de(thingSupportCategory, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ve(ot.b bVar, Throwable th2) throws Exception {
        f0.j();
        ve(th2, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean Ye(ot.b bVar, DeviceLoadInfo deviceLoadInfo) throws Exception {
        return Boolean.valueOf(((SubGHubListViewModel) this.f44595b).u(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String(), deviceLoadInfo, DeviceLoadInfo.LoadType.IOT));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean Ze(ot.b bVar, LoadInfoBean loadInfoBean) throws Exception {
        return Boolean.valueOf(((SubGHubListViewModel) this.f44595b).v(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String(), loadInfoBean));
    }

    private void de(ThingSupportCategory thingSupportCategory, ot.b bVar) {
        boolean z11;
        if (thingSupportCategory.getDeviceCategoryList() != null) {
            Iterator<SubThingCategoryBean> it = thingSupportCategory.getDeviceCategoryList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                } else if (it.next().getCategory().equalsIgnoreCase(this.f44597d.J0().getCategory())) {
                    z11 = true;
                    break;
                }
            }
            if (z11) {
                String deviceIdMD5 = bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().getDeviceIdMD5();
                this.f44597d.t2(deviceIdMD5);
                this.f44657g.B(deviceIdMD5);
                me();
                return;
            }
        }
        if (qf(bVar)) {
            re(bVar);
        } else {
            tf();
        }
    }

    private void fe(int i11) {
        final ot.b bVarP = this.f44655e.p(i11);
        final BaseALIoTDevice baseALIoTDevice = bVarP != null ? bVarP.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String() : null;
        if (baseALIoTDevice == null) {
            f0.A(getActivity(), R.string.common_operation_failed);
        } else {
            f0.w(getActivity());
            je(bVarP).P(new df0.l() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.i
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f44677a.Fe(bVarP, (Boolean) obj);
                }
            }).P(new df0.l() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.j
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f44679a.Ke(baseALIoTDevice, (Boolean) obj);
                }
            }).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.k
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f44681a.Le(bVarP, (ThingSupportCategory) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.l
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f44683a.Ve(bVarP, (Throwable) obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean ff(ot.b bVar, LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        bVar.h(latestFirmwareInfo);
        return Boolean.valueOf(bVar.f());
    }

    private ze0.q<Boolean> je(@NonNull final ot.b bVar) {
        return bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().isCameraHub() ? ((SubGHubListViewModel) this.f44595b).z(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String()).G(new o(bVar)).i0(new df0.l() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f44688a.Ye(bVar, (DeviceLoadInfo) obj);
            }
        }) : ((SubGHubListViewModel) this.f44595b).J(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String()).G(new f(bVar)).i0(new df0.l() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f44674a.Ze(bVar, (LoadInfoBean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean jf(ot.b bVar, ThingFirmware thingFirmware) throws Exception {
        bVar.g(thingFirmware);
        return Boolean.valueOf(bVar.f());
    }

    private ze0.q<Boolean> le(@NonNull final ot.b bVar) {
        if (bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().isCameraHub()) {
            return !((bVar.getCameraHubInfo() == null || bVar.getCameraHubInfo().getFirmware() == null) ? false : true) ? ((SubGHubListViewModel) this.f44595b).y(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String()).i0(new df0.l() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.m
                @Override // df0.l
                public final Object apply(Object obj) {
                    return KasaSubGHubListFragment.ff(bVar, (LatestFirmwareInfo) obj);
                }
            }) : ze0.q.h0(Boolean.valueOf(qf(bVar)));
        }
        return !((bVar.getIotHubInfo() == null || bVar.getIotHubInfo().getFirmware() == null) ? false : true) ? ((SubGHubListViewModel) this.f44595b).I(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String()).i0(new df0.l() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaSubGHubListFragment.jf(bVar, (ThingFirmware) obj);
            }
        }).t0(Boolean.FALSE) : ze0.q.h0(Boolean.valueOf(qf(bVar)));
    }

    private void me() {
        if (this.f44597d.J0().isCamera()) {
            Rc(this.f44657g);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof KasaSubGOnBoardingActivity) {
            ((KasaSubGOnBoardingActivity) activity).th();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nf(View view, int i11) {
        fe(i11);
    }

    private void pe() {
        Vc(KasaSubGHubEmptyFragment.class);
    }

    private boolean qf(@Nullable ot.b bVar) {
        if (bVar != null) {
            return bVar.f();
        }
        return false;
    }

    private void re(@Nullable ot.b bVar) {
        if (bVar != null) {
            if (bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().isCameraHub()) {
                bVar.h(null);
                FirmwareUpdateNewIpcActivity.ih(requireActivity(), bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().getDeviceIdMD5(), false);
            } else {
                bVar.g(null);
                KasaIoTFirmwareUpdateActivity.Kh(requireContext(), bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().getDeviceIdMD5(), true);
            }
        }
    }

    private void tf() {
        new TPMaterialDialogV3.Builder(requireContext()).setMessage(R.string.subg_qs_hub_not_support_hint).n(R.string.common_ok, R.color.common_iot_main_blue, null).show();
    }

    private void ve(Throwable th2, ot.b bVar) {
        if (th2 instanceof HubReachMaxLoadException) {
            v.m(requireContext());
        } else if (th2 instanceof HubNeedUpgradeException) {
            re(bVar);
        } else {
            f0.A(getActivity(), R.string.common_operation_failed);
        }
    }

    private void wf(boolean z11) {
        ((FragmentKasaSubgHubListBinding) this.f44594a).f33128a.setVisibility(z11 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xe(@Nullable List<ot.b> list) {
        boolean z11;
        if (list == null || list.isEmpty()) {
            pe();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<ot.b> it = list.iterator();
        boolean z12 = false;
        while (true) {
            z11 = true;
            if (!it.hasNext()) {
                break;
            }
            ot.b next = it.next();
            if (next.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().isUserRoleTypeDevice()) {
                z12 = true;
            } else if (next.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().isOnline()) {
                arrayList.add(next);
            } else {
                arrayList2.add(next);
            }
        }
        this.f44655e.t(arrayList);
        this.f44656f.t(arrayList2);
        if (this.f44597d.J0() == SubDeviceModel.TRV_KE110) {
            ((FragmentKasaSubgHubListBinding) this.f44594a).f33135i.setVisibility(0);
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z11 = false;
                break;
            } else if (v.k(((ot.b) it2.next()).e(DeviceLoadInfo.LoadType.IOT))) {
                break;
            }
        }
        ((FragmentKasaSubgHubListBinding) this.f44594a).f33134g.setVisibility(z11 ? 0 : 8);
        ((FragmentKasaSubgHubListBinding) this.f44594a).f33130c.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            pe();
        }
        wf(z12);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_subg_hub_list;
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: ne, reason: merged with bridge method [inline-methods] */
    public SubGHubListViewModel gd() {
        SubGHubListViewModel subGHubListViewModel = (SubGHubListViewModel) ViewModelProviders.of(this).get(SubGHubListViewModel.class);
        subGHubListViewModel.R(this.f44597d.J0());
        return subGHubListViewModel;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.image_nav_back) {
            return;
        }
        this.f44597d.z2(TDPDefine.TDP_SERVER_PORT);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f44657g = (SubGPairingDeviceListViewModel) new ViewModelProvider(requireActivity()).get(SubGPairingDeviceListViewModel.class);
        ((FragmentKasaSubgHubListBinding) this.f44594a).f33132e.setLayoutManager(new LinearLayoutManager(getActivity()));
        ((FragmentKasaSubgHubListBinding) this.f44594a).f33131d.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f44655e = new KasaSubGSetupHubCandidateAdapter(getActivity());
        this.f44656f = new KasaSubGSetupHubCandidateAdapter(getActivity());
        ((FragmentKasaSubgHubListBinding) this.f44594a).f33132e.setAdapter(this.f44655e);
        ((FragmentKasaSubgHubListBinding) this.f44594a).f33131d.setAdapter(this.f44656f);
        this.f44655e.u(new qp.e() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.e
            @Override // qp.e
            public final void c(View view2, int i11) {
                this.f44672a.nf(view2, i11);
            }
        });
        De();
        y.S(this.f44597d.J0().value());
    }
}
