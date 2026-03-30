package com.tplink.iot.kasadevices.kasatrv.view.bind;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.devices.iothub.exception.HubReachMaxLoadException;
import com.tplink.iot.kasadevices.kasatrv.view.dialog.BindTRVDevicesDialogFragment;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.KasaTrvKe110ViewModel;
import com.tplink.iot.kasadevices.onboarding.subg.view.KasaSubGOnBoardingActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGOnboardingEntry;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BindTRVListFragment extends BaseFragment implements View.OnClickListener, xs.a, BindTRVDevicesDialogFragment.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f43561q = "BindTRVListFragment";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f43562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RecyclerView f43563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f43564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f43565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPSwitchCompat f43566g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private KasaTrvKe110ViewModel f43567i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f43568k = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ws.g f43569o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private KasaKE110BindTRVBaseActivity f43570p;

    class a implements TPSwitchCompat.a {
        a() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                BindTRVListFragment.this.f43567i.X2(z11);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BindTRVListFragment.this.f43570p.finish();
        }
    }

    class c implements TPMaterialDialogV3.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ nt.g f43573a;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV3 f43575a;

            a(TPMaterialDialogV3 tPMaterialDialogV3) {
                this.f43575a = tPMaterialDialogV3;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f43575a.dismiss();
                c cVar = c.this;
                BindTRVListFragment.this.Bf(cVar.f43573a);
            }
        }

        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV3 f43577a;

            b(TPMaterialDialogV3 tPMaterialDialogV3) {
                this.f43577a = tPMaterialDialogV3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void b(nt.g gVar, View view) {
                BindTRVListFragment.this.jf(gVar);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f43577a.dismiss();
                c cVar = c.this;
                BindTRVListFragment bindTRVListFragment = BindTRVListFragment.this;
                final nt.g gVar = cVar.f43573a;
                bindTRVListFragment.Gd(new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.n
                    @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                    public final void onClick(View view2) {
                        this.f43637a.b(gVar, view2);
                    }
                }).show();
            }
        }

        c(nt.g gVar) {
            this.f43573a = gVar;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.c
        public void a(TPMaterialDialogV3 tPMaterialDialogV3, View view) {
            view.findViewById(R.id.btn_unbind).setVisibility(BindTRVListFragment.this.Ff(this.f43573a) ? 0 : 8);
            view.findViewById(R.id.btn_unbind).setOnClickListener(new a(tPMaterialDialogV3));
            view.findViewById(R.id.btn_unbind_remove).setOnClickListener(new b(tPMaterialDialogV3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bf(final nt.g gVar) {
        new TPMaterialDialogV3.Builder(requireContext()).i(getString(R.string.ke110_unbind_confirm_dialog)).k(R.string.button_cancel, R.color.common_iot_light_black, null).n(R.string.button_continue, R.color.common_iot_red, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.c
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                this.f43625a.Ve(gVar, view);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void De(io.reactivex.disposables.b bVar) throws Exception {
        f0.w(getActivity());
    }

    private void Ed() {
        f0.w(requireActivity());
        this.f43567i.D1(false, DeviceLoadInfo.LoadType.IOT).P(new df0.l() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f43635a.le((Boolean) obj);
            }
        }).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f43636a.me((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f43623a.je((Throwable) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ff(nt.g gVar) {
        BaseALIoTDevice baseALIoTDeviceG;
        if ((gVar instanceof LocalDeviceBean) && (baseALIoTDeviceG = ((LocalDeviceBean) gVar).g()) != null && (baseALIoTDeviceG.getLocalIoTDevice() instanceof IoTSubDevice)) {
            return (tr.a.f90185a.n((IoTSubDevice) baseALIoTDeviceG.getLocalIoTDevice()) || baseALIoTDeviceG.isDeviceOffLine()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TPLongMaterialDialogV2 Gd(@NonNull TPLongMaterialDialogV2.c cVar) {
        return new TPLongMaterialDialogV2.Builder(requireContext()).g(getString(R.string.remove_child_device_from_hub_tips)).i(R.string.common_cancel, R.color.common_iot_light_black, null).l(R.string.remove_device_from_group, R.color.common_iot_red, cVar).d(8, 8).setCancelable(false).c(false).create();
    }

    private void If(nt.g gVar) {
        BaseALIoTDevice baseALIoTDeviceG;
        if (!(gVar instanceof LocalDeviceBean) || (baseALIoTDeviceG = ((LocalDeviceBean) gVar).g()) == null) {
            return;
        }
        this.f43567i.y3(baseALIoTDeviceG);
    }

    private void Ld() {
        Lf(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Le(BaseALIoTDevice baseALIoTDevice, View view) {
        ff(baseALIoTDevice);
    }

    private void Lf(boolean z11) {
        if (z11) {
            this.f43569o.U(true);
            this.f43564e.setText(R.string.common_done);
            this.f43562c.setVisibility(8);
        } else {
            this.f43569o.U(false);
            this.f43564e.setText(R.string.common_edit);
            this.f43562c.setVisibility(8);
        }
    }

    private void Od() {
        Lf(false);
    }

    private void Sd(Throwable th2) {
        if (th2 instanceof HubReachMaxLoadException) {
            com.tplink.iot.Utils.iot.v.m(requireContext());
        } else {
            f0.A(requireActivity(), R.string.common_operation_failed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ve(nt.g gVar, View view) {
        If(gVar);
    }

    private void Wd(boolean z11) {
        if (z11) {
            KasaIoTFirmwareUpdateActivity.Kh(requireContext(), this.f43568k, true);
        } else {
            KasaSubGOnBoardingActivity.Dh(requireContext(), this.f43568k, DeviceRegistry.Energy.KE100, SubGOnboardingEntry.BIND_NEW_TRV, this.f43567i.getDeviceId());
        }
    }

    private void Ye() {
        this.f43567i.P1().o0(bf0.a.a()).H(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f43632a.De((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.i
            @Override // df0.g
            public final void accept(Object obj) {
                f0.j();
            }
        }).E(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.j
            @Override // df0.g
            public final void accept(Object obj) {
                f0.j();
            }
        }).L0();
    }

    private void Ze() {
        Ye();
        this.f43569o.K();
    }

    private void ce(@Nullable final BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        if (baseALIoTDevice.isOnline()) {
            com.tplink.iot.devicecommon.utils.a.a(requireActivity(), baseALIoTDevice);
        } else if (baseALIoTDevice.isDeviceOffLine()) {
            com.tplink.iot.viewmodel.home.m.v(requireActivity(), baseALIoTDevice.getDeviceId(), new KasaHomeOfflineDeviceActionSheet.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.k
                @Override // com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet.a
                public final void a() {
                    this.f43633a.ne(baseALIoTDevice);
                }
            }, null);
        }
    }

    private void de() {
        this.f43567i.S1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f43621a.pe((Boolean) obj);
            }
        });
        this.f43567i.Q1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f43629a.re((List) obj);
            }
        });
        this.f43567i.r2().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f43630a.ve((Integer) obj);
            }
        });
        this.f43567i.H2().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f43631a.xe((Integer) obj);
            }
        });
    }

    private void fe(View view) {
        StatusBarUtils.m(requireActivity(), R.color.kasa_common_background);
        this.f43562c = view.findViewById(R.id.view_home_diaplay);
        TextView textView = (TextView) view.findViewById(R.id.text_nav_action);
        this.f43564e = textView;
        textView.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
        this.f43564e.setOnClickListener(this);
        this.f43565f = view.findViewById(R.id.view_toast);
        view.findViewById(R.id.iv_toast_close).setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f43563d = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        com.tplink.iot.Utils.extension.z.m(this.f43563d);
        ws.g gVar = new ws.g(requireActivity(), requireActivity().getSupportFragmentManager(), true, true, false);
        this.f43569o = gVar;
        gVar.E(this.f43563d, false, true);
        this.f43569o.S(this);
        TPSwitchCompat tPSwitchCompat = (TPSwitchCompat) view.findViewById(R.id.switch_button);
        this.f43566g = tPSwitchCompat;
        tPSwitchCompat.setOnSwitchCheckedChangeListener(new a());
        Lf(false);
    }

    private void ff(@NonNull BaseALIoTDevice baseALIoTDevice) {
        this.f43567i.N2(Collections.singletonList(baseALIoTDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void je(Throwable th2) throws Exception {
        f0.j();
        Sd(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jf(nt.g gVar) {
        BaseALIoTDevice baseALIoTDeviceG;
        if (!(gVar instanceof LocalDeviceBean) || (baseALIoTDeviceG = ((LocalDeviceBean) gVar).g()) == null) {
            return;
        }
        ff(baseALIoTDeviceG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t le(Boolean bool) throws Exception {
        return bool.booleanValue() ? ze0.q.L(new HubReachMaxLoadException()) : this.f43567i.F1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void me(Boolean bool) throws Exception {
        f0.j();
        Wd(bool.booleanValue());
    }

    private void nf() {
        BindTRVDevicesDialogFragment bindTRVDevicesDialogFragmentA = BindTRVDevicesDialogFragment.INSTANCE.a(this.f43570p.mDeviceIdMD5, this.f43568k);
        bindTRVDevicesDialogFragmentA.show(requireActivity().getSupportFragmentManager(), BindTRVDevicesDialogFragment.f43789k);
        bindTRVDevicesDialogFragmentA.cd(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pe(Boolean bool) {
        this.f43566g.setChecked(Boolean.TRUE.equals(bool));
    }

    private void qf(nt.g gVar) {
        new TPMaterialDialogV3.Builder(requireContext()).d(R.layout.layout_unbind_remove_trv_dlg).f(new c(gVar)).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void re(List list) {
        if (list != null && !list.isEmpty()) {
            this.f43569o.Q(list);
            return;
        }
        this.f43569o.Q(new ArrayList());
        if (this.f43569o.G()) {
            this.f64105a.postDelayed(new b(), 2000L);
        }
    }

    private void tf() {
        this.f43565f.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ve(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == -1) {
                f0.A(requireActivity(), R.string.common_operation_failed);
                return;
            }
            if (iIntValue == 0) {
                f0.w(requireActivity());
            } else if (iIntValue != 1) {
                f0.j();
            } else {
                f0.P(requireActivity(), null);
                Ze();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: wf, reason: merged with bridge method [inline-methods] */
    public void ne(@NonNull final BaseALIoTDevice baseALIoTDevice) {
        Gd(new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.kasadevices.kasatrv.view.bind.d
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                this.f43627a.Le(baseALIoTDevice, view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xe(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == -1) {
                f0.A(requireActivity(), R.string.common_operation_failed);
                return;
            }
            if (iIntValue == 0) {
                f0.w(requireActivity());
            } else if (iIntValue != 1) {
                f0.j();
            } else {
                f0.P(requireActivity(), null);
                Ze();
            }
        }
    }

    @Override // xs.a
    public void E0(nt.g gVar) {
        qf(gVar);
    }

    @Override // xs.a
    public void N(nt.g gVar) {
        Ld();
    }

    @Override // xs.a
    public void W6(nt.g gVar) {
        if (gVar instanceof LocalDeviceBean) {
            ce(((LocalDeviceBean) gVar).g());
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.dialog.BindTRVDevicesDialogFragment.b
    public void gb() {
        if (this.f43567i.U1() >= 12) {
            tf();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("FROM_LIST", true);
        if (this.f43567i.C1()) {
            this.f43570p.Od(SelectTRVToBindFragment.INSTANCE.a(), bundle);
        } else {
            this.f43570p.Od(NoExistingTRVFragment.INSTANCE.a(), bundle);
        }
    }

    @Override // xs.a
    public void ia() {
        nf();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.dialog.BindTRVDevicesDialogFragment.b
    public void o6() {
        if (this.f43567i.U1() >= 12) {
            tf();
        } else {
            Ed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f43570p = (KasaKE110BindTRVBaseActivity) context;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (!this.f43569o.G()) {
            this.f43570p.finish();
            return true;
        }
        this.f43569o.U(false);
        Od();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.iv_toast_close) {
            if (id2 != R.id.text_nav_action) {
                return;
            }
            if (this.f43569o.G()) {
                Od();
            } else {
                Ld();
            }
        }
        this.f43565f.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_bind_trv_list, viewGroup, false);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (16908332 != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return false;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    @SuppressLint({"NotifyDataSetChanged"})
    public void onResume() {
        super.onResume();
        Ye();
        this.f43569o.K();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        KasaTrvKe110ViewModel kasaTrvKe110ViewModel = (KasaTrvKe110ViewModel) ViewModelProviders.of(this.f43570p, new IoTViewModelFactory(this, this.f43570p.mDeviceIdMD5)).get(KasaTrvKe110ViewModel.class);
        this.f43567i = kasaTrvKe110ViewModel;
        if (kasaTrvKe110ViewModel.getMParentDevice() != null && this.f43567i.getMParentDevice().getDeviceIdMD5() != null) {
            this.f43568k = this.f43567i.getMParentDevice().getDeviceIdMD5();
        }
        fe(view);
        de();
    }

    @Override // xs.a
    public void aa(nt.g gVar) {
    }

    @Override // xs.a
    public void k(int i11) {
    }

    @Override // xs.a
    public void S(int i11, int i12) {
    }
}
