package com.tplink.iot.view.ipcamera.onboardingv2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentCameraV2WifiListBinding;
import com.tplink.iot.view.ipcamera.onboardingv2.CameraWifiListAdapter;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraWifiListViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.Wifi;

/* JADX INFO: loaded from: classes5.dex */
public class CameraWifiListFragment extends OnBoardingFragment<FragmentCameraV2WifiListBinding, CameraWifiListViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CameraWifiListAdapter f51976e;

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            uo.g.G(CameraWifiListFragment.this.f52017d.R0());
            CameraWifiListFragment.this.f52016c.Od("CameraCannotFindFragment.TAG", null);
        }
    }

    class b extends LinearLayoutManager {
        b(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                super.onLayoutChildren(recycler, state);
            } catch (IndexOutOfBoundsException e11) {
                e11.printStackTrace();
            }
        }
    }

    private void cd() {
        if (this.f52017d.f58971p.get()) {
            this.f52016c.Od("CameraWiredConnectApFragment.TAG", null);
        } else {
            this.f52016c.Od("CameraConnectApFragment.TAG", null);
        }
    }

    private void initView() {
        ((FragmentCameraV2WifiListBinding) this.f52014a).f32337k.setText(this.f52017d.f58971p.get() ? R.string.camera_onboarding_wired_choose_wifi_tips_v2 : R.string.quicksetup_list_choose_network_tip_v2);
    }

    private void jd() {
        this.f51976e = new CameraWifiListAdapter(new CameraWifiListAdapter.a() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.l1
            @Override // com.tplink.iot.view.ipcamera.onboardingv2.CameraWifiListAdapter.a
            public final void a(Wifi wifi) {
                this.f52071a.kd(wifi);
            }
        });
        ((FragmentCameraV2WifiListBinding) this.f52014a).f32332d.setLayoutManager(new b(getActivity()));
        ((FragmentCameraV2WifiListBinding) this.f52014a).f32332d.setAdapter(this.f51976e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(Wifi wifi) {
        if (wifi == null) {
            this.f52016c.Od("CameraManualInputPwdFragment.TAG", null);
            return;
        }
        if (wifi.getAuth() == 0) {
            rd(wifi);
            uo.g.O(this.f52017d.R0(), wifi);
        } else {
            this.f52017d.Y2(wifi);
            this.f52017d.I0(wifi);
            this.f52016c.Od("CameraInputPwdFragment.TAG", null);
            uo.g.O(this.f52017d.R0(), wifi);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(View view) {
        this.f52017d.m3(20001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(Wifi wifi) {
        this.f52017d.f58954a.set(wifi.getSsid());
        this.f52017d.f58955b.set("");
        this.f52017d.Y2(wifi);
        cd();
    }

    private void rd(final Wifi wifi) {
        if (isAdded()) {
            new UniversalDialog.a().r(getString(R.string.quicksetup_ap_password_key_none)).v(getString(R.string.common_continue)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.n1
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f52077a.qd(wifi);
                }
            }).m().show(getChildFragmentManager(), "");
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: gd, reason: merged with bridge method [inline-methods] */
    public CameraWifiListViewModel Tc() {
        return (CameraWifiListViewModel) ViewModelProviders.of(this).get(CameraWifiListViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_wifi_list;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_bottom) {
            if (id2 == R.id.btn_other) {
                this.f52016c.Od("CameraManualInputPwdFragment.TAG", null);
                return;
            } else if (id2 != R.id.tv_rescan_wifi) {
                return;
            }
        }
        if (!this.f52017d.f58971p.get()) {
            this.f52016c.Od("CameraRescanWifiFragment.TAG", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("rescan_op", "rescan");
        this.f52016c.Od("CameraWiredCompleteFragment.TAG", bundle);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        jd();
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52016c.Le();
        ((FragmentCameraV2WifiListBinding) this.f52014a).f32333e.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52074a.pd(view2);
            }
        });
        com.tplink.iot.Utils.w0.o(((FragmentCameraV2WifiListBinding) this.f52014a).f32335g, getString(R.string.quicksetup_ap_can_not_find_wifi), ContextCompat.getColor(requireContext(), R.color.common_iot_purple), new a());
        initView();
    }
}
