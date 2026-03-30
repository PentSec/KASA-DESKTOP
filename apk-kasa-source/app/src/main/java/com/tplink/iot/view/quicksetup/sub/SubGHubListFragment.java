package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.quicksetup.SubGSetupHubCandidateAdapter;
import com.tplink.iot.cloud.bean.thing.common.SubThingCategoryBean;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingSupportCategory;
import com.tplink.iot.databinding.FragmentSubGHubListBinding;
import com.tplink.iot.devices.iothub.exception.HubNeedUpgradeException;
import com.tplink.iot.devices.iothub.exception.HubReachMaxLoadException;
import com.tplink.iot.view.iotcommon.IoTFirmwareUpdateActivity;
import com.tplink.iot.view.ipcamera.setting.firmware.FirmwareUpdateNewIpcActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGHubListViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGPairingDeviceListViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SubGHubListFragment extends SubGBaseFragment<FragmentSubGHubListBinding, SubGHubListViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SubGSetupHubCandidateAdapter f56524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SubGSetupHubCandidateAdapter f56525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SubGPairingDeviceListViewModel f56526g;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean Bf(ot.b bVar, LatestFirmwareInfo latestFirmwareInfo) throws Exception {
        bVar.h(latestFirmwareInfo);
        return Boolean.valueOf(bVar.f());
    }

    private void De(@Nullable ot.b bVar) {
        if (bVar != null) {
            if (bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().isCameraHub()) {
                bVar.h(null);
                FirmwareUpdateNewIpcActivity.jh(requireActivity(), bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().getDeviceIdMD5(), false, true);
            } else {
                bVar.g(null);
                IoTFirmwareUpdateActivity.Kh(requireContext(), bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().getDeviceIdMD5(), true);
            }
        }
    }

    private void Fe(Throwable th2, ot.b bVar) {
        if (th2 instanceof HubReachMaxLoadException) {
            if (this.f56518d.M0() == DeviceLoadInfo.LoadType.CAMERA) {
                TSnackbar.B(this, R.string.hub_device_limit_reached, -1).O();
                return;
            } else {
                com.tplink.iot.Utils.iot.v.m(requireContext());
                return;
            }
        }
        if (th2 instanceof HubNeedUpgradeException) {
            De(bVar);
        } else {
            com.tplink.libbaseui.base.utils.f0.A(getActivity(), R.string.common_operation_failed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ff(View view, int i11) {
        me(i11);
    }

    private boolean If(@Nullable ot.b bVar) {
        if (bVar != null) {
            return bVar.f();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ke(@Nullable List<ot.b> list) {
        boolean z11;
        if (list == null || list.isEmpty()) {
            xe();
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
        this.f56524e.w(arrayList);
        this.f56525f.w(arrayList2);
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z11 = false;
                break;
            } else if (com.tplink.iot.Utils.iot.v.k(((ot.b) it2.next()).e(this.f56518d.M0()))) {
                break;
            }
        }
        ((FragmentSubGHubListBinding) this.f56515a).f35192g.setVisibility(z11 ? 0 : 8);
        ((FragmentSubGHubListBinding) this.f56515a).f35189d.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            xe();
        }
        Pf(z12);
    }

    private void Le() {
        ((SubGHubListViewModel) this.f56516b).C().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.quicksetup.sub.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f56740a.Ke((List) obj);
            }
        });
    }

    private void Lf() {
        new TPMaterialDialogV3.Builder(requireContext()).setMessage(R.string.subg_qs_hub_not_support_hint).n(R.string.common_ok, R.color.common_iot_main_blue, null).show();
    }

    private void Pf(boolean z11) {
        ((FragmentSubGHubListBinding) this.f56515a).f35186a.setVisibility(z11 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Ve(ot.b bVar, Boolean bool) throws Exception {
        return bool.booleanValue() ? ze0.q.L(new HubReachMaxLoadException()) : pe(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Ye(BaseALIoTDevice baseALIoTDevice, Boolean bool) throws Exception {
        return bool.booleanValue() ? ze0.q.L(new HubNeedUpgradeException()) : ((SubGHubListViewModel) this.f56516b).G(baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ze(ot.b bVar, ThingSupportCategory thingSupportCategory) throws Exception {
        com.tplink.libbaseui.base.utils.f0.j();
        le(thingSupportCategory, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ff(ot.b bVar, Throwable th2) throws Exception {
        com.tplink.libbaseui.base.utils.f0.j();
        Fe(th2, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t jf(ot.b bVar, Throwable th2) throws Exception {
        DeviceLoadInfo loadInfo = bVar.getCameraHubInfo() != null ? bVar.getCameraHubInfo().getLoadInfo() : null;
        return loadInfo != null ? ze0.q.h0(loadInfo) : ze0.q.L(th2);
    }

    private void le(ThingSupportCategory thingSupportCategory, ot.b bVar) {
        boolean z11;
        if (thingSupportCategory.getDeviceCategoryList() != null) {
            Iterator<SubThingCategoryBean> it = thingSupportCategory.getDeviceCategoryList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                } else if (it.next().getCategory().equalsIgnoreCase(this.f56518d.J0().getCategory())) {
                    z11 = true;
                    break;
                }
            }
            if (z11) {
                String deviceIdMD5 = bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().getDeviceIdMD5();
                this.f56518d.t2(deviceIdMD5);
                this.f56526g.B(deviceIdMD5);
                re();
                return;
            }
        }
        if (If(bVar)) {
            De(bVar);
        } else {
            Lf();
        }
    }

    private void me(int i11) {
        final ot.b bVarQ = this.f56524e.q(i11);
        final BaseALIoTDevice baseALIoTDevice = bVarQ != null ? bVarQ.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String() : null;
        if (baseALIoTDevice == null) {
            com.tplink.libbaseui.base.utils.f0.A(getActivity(), R.string.common_operation_failed);
        } else {
            com.tplink.libbaseui.base.utils.f0.w(getActivity());
            ne(bVarQ, this.f56518d.M0()).P(new df0.l() { // from class: com.tplink.iot.view.quicksetup.sub.m
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f56732a.Ve(bVarQ, (Boolean) obj);
                }
            }).P(new df0.l() { // from class: com.tplink.iot.view.quicksetup.sub.n
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f56734a.Ye(baseALIoTDevice, (Boolean) obj);
                }
            }).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.o
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f56736a.Ze(bVarQ, (ThingSupportCategory) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.p
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f56738a.ff(bVarQ, (Throwable) obj);
                }
            }).L0();
        }
    }

    private ze0.q<Boolean> ne(@NonNull final ot.b bVar, @NonNull final DeviceLoadInfo.LoadType loadType) {
        return bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().isCameraHub() ? ((SubGHubListViewModel) this.f56516b).z(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String()).G(new com.tplink.iot.kasadevices.onboarding.subg.view.pairing.o(bVar)).q0(new df0.l() { // from class: com.tplink.iot.view.quicksetup.sub.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGHubListFragment.jf(bVar, (Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.iot.view.quicksetup.sub.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f56752a.nf(bVar, loadType, (DeviceLoadInfo) obj);
            }
        }) : ((SubGHubListViewModel) this.f56516b).J(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String()).G(new com.tplink.iot.kasadevices.onboarding.subg.view.pairing.f(bVar)).q0(new df0.l() { // from class: com.tplink.iot.view.quicksetup.sub.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGHubListFragment.qf(bVar, (Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.iot.view.quicksetup.sub.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f56730a.tf(bVar, (LoadInfoBean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean nf(ot.b bVar, DeviceLoadInfo.LoadType loadType, DeviceLoadInfo deviceLoadInfo) throws Exception {
        return Boolean.valueOf(((SubGHubListViewModel) this.f56516b).u(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String(), deviceLoadInfo, loadType));
    }

    private ze0.q<Boolean> pe(@NonNull final ot.b bVar) {
        if (bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String().isCameraHub()) {
            return !((bVar.getCameraHubInfo() == null || bVar.getCameraHubInfo().getFirmware() == null) ? false : true) ? ((SubGHubListViewModel) this.f56516b).y(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String()).i0(new df0.l() { // from class: com.tplink.iot.view.quicksetup.sub.r
                @Override // df0.l
                public final Object apply(Object obj) {
                    return SubGHubListFragment.Bf(bVar, (LatestFirmwareInfo) obj);
                }
            }).t0(Boolean.FALSE) : ze0.q.h0(Boolean.valueOf(If(bVar)));
        }
        return !((bVar.getIotHubInfo() == null || bVar.getIotHubInfo().getFirmware() == null) ? false : true) ? ((SubGHubListViewModel) this.f56516b).I(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String()).i0(new df0.l() { // from class: com.tplink.iot.view.quicksetup.sub.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGHubListFragment.wf(bVar, (ThingFirmware) obj);
            }
        }).t0(Boolean.FALSE) : ze0.q.h0(Boolean.valueOf(If(bVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t qf(ot.b bVar, Throwable th2) throws Exception {
        LoadInfoBean loadInfo = bVar.getIotHubInfo() != null ? bVar.getIotHubInfo().getLoadInfo() : null;
        return loadInfo != null ? ze0.q.h0(loadInfo) : ze0.q.L(th2);
    }

    private void re() {
        if (this.f56518d.J0().isCamera()) {
            Rc(this.f56526g);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof SubGOnBoardingActivity) {
            ((SubGOnBoardingActivity) activity).kh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean tf(ot.b bVar, LoadInfoBean loadInfoBean) throws Exception {
        return Boolean.valueOf(((SubGHubListViewModel) this.f56516b).v(bVar.getCom.tplinkra.iot.devices.hub.AbstractHub.MODULE java.lang.String(), loadInfoBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean wf(ot.b bVar, ThingFirmware thingFirmware) throws Exception {
        bVar.g(thingFirmware);
        return Boolean.valueOf(bVar.f());
    }

    private void xe() {
        this.f56517c.Od("SubGHubEmptyFragment.TAG", null);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_hub_list;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.img_back) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        } else {
            if (id2 != R.id.item_add_hub) {
                return;
            }
            this.f56517c.Od("SubGAddNewHubFragment.TAG", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f56526g = (SubGPairingDeviceListViewModel) new ViewModelProvider(requireActivity()).get(SubGPairingDeviceListViewModel.class);
        ((FragmentSubGHubListBinding) this.f56515a).f35191f.setLayoutManager(new LinearLayoutManager(getActivity()));
        ((FragmentSubGHubListBinding) this.f56515a).f35190e.setLayoutManager(new LinearLayoutManager(getActivity()));
        DeviceLoadInfo.LoadType loadTypeM0 = this.f56518d.M0();
        this.f56524e = new SubGSetupHubCandidateAdapter(getActivity(), loadTypeM0);
        this.f56525f = new SubGSetupHubCandidateAdapter(getActivity(), loadTypeM0);
        ((FragmentSubGHubListBinding) this.f56515a).f35191f.setAdapter(this.f56524e);
        ((FragmentSubGHubListBinding) this.f56515a).f35190e.setAdapter(this.f56525f);
        this.f56524e.x(new qp.e() { // from class: com.tplink.iot.view.quicksetup.sub.j
            @Override // qp.e
            public final void c(View view2, int i11) {
                this.f56719a.Ff(view2, i11);
            }
        });
        Le();
        uo.y.S(this.f56518d.J0().value());
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: ve, reason: merged with bridge method [inline-methods] */
    public SubGHubListViewModel cd() {
        SubGHubListViewModel subGHubListViewModel = (SubGHubListViewModel) ViewModelProviders.of(this).get(SubGHubListViewModel.class);
        subGHubListViewModel.R(this.f56518d.J0());
        return subGHubListViewModel;
    }
}
