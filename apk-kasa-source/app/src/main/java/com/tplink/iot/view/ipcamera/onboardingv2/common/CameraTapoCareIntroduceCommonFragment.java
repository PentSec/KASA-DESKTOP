package com.tplink.iot.view.ipcamera.onboardingv2.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.Utils.iot.d;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.FragmentCameraV2IntroduceTapoCareBinding;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.ipcamera.onboardingv2.tapocareintroduce.TapoCareIntroduceItemFragment;
import com.tplink.iot.view.ipcamera.onboardingv2.tapocareintroduce.TapoCareIntroduceVP2Adapter;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraTapoCareIntroduceViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.r;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import df0.g;
import java.util.ArrayList;
import java.util.List;
import uo.z;
import vv.f;
import ze0.q;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CameraTapoCareIntroduceCommonFragment extends Fragment implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected FragmentCameraV2IntroduceTapoCareBinding f52034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected CameraTapoCareIntroduceViewModel f52035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected h2 f52036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f52037d = 0;

    class a extends ViewPager2.OnPageChangeCallback {
        a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            CameraTapoCareIntroduceCommonFragment.this.f52034a.f32061g.c(i11);
        }
    }

    class b implements g<Pair<DeviceCloudProductV2, List<OrderInfo>>> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Pair<DeviceCloudProductV2, List<OrderInfo>> pair) throws Exception {
            if (pair != null) {
                CameraTapoCareIntroduceCommonFragment.this.f52035b.u(pair);
            }
        }
    }

    private List<String> Yc(DeviceModel deviceModel) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("cloud_storage");
        if (!jd(deviceModel)) {
            arrayList.add("ai_detection");
        }
        arrayList.add("rich_notification");
        arrayList.add("cloud_video_classify");
        return arrayList;
    }

    private List<TapoCareIntroduceItemFragment> Zc(DeviceModel deviceModel) {
        ArrayList arrayList = new ArrayList();
        List<String> listYc = Yc(deviceModel);
        for (int i11 = 0; i11 < listYc.size(); i11++) {
            TapoCareIntroduceItemFragment tapoCareIntroduceItemFragment = new TapoCareIntroduceItemFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
            bundle.putInt("title_tag_index", i11);
            bundle.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, listYc.get(i11));
            tapoCareIntroduceItemFragment.setArguments(bundle);
            arrayList.add(tapoCareIntroduceItemFragment);
        }
        return arrayList;
    }

    private boolean jd(DeviceModel deviceModel) {
        return deviceModel == DeviceModel.CAMERA_C420 || deviceModel == DeviceModel.CAMERA_C225 || deviceModel == DeviceModel.CAMERA_C400 || deviceModel == DeviceModel.CAMERA_DOORBELL_D230 || deviceModel == DeviceModel.CAMERA_C720;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(String str) {
        TSnackbar.C(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(Boolean bool) {
        if (bool.booleanValue()) {
            this.f52035b.C(getActivity());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(Boolean bool) {
        if (bool.booleanValue()) {
            gd();
        }
    }

    @NonNull
    protected abstract q<Pair<DeviceCloudProductV2, List<OrderInfo>>> Rc();

    protected abstract TDPCameraDevice Tc();

    @NonNull
    protected abstract DeviceModel Uc();

    @NonNull
    protected abstract String Vc();

    @NonNull
    protected abstract String Wc();

    protected abstract Pair<DeviceCloudProductV2, List<OrderInfo>> cd();

    protected abstract void gd();

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        if (i11 == 1347) {
            gd();
            r.a().b();
        } else {
            if (i11 == 1345) {
                z.x(Tc(), cd());
            }
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (getActivity() instanceof h2) {
            this.f52036c = (h2) getActivity();
        }
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_exit /* 2131362434 */:
                z.A(Tc(), cd());
                if (!this.f52035b.f59020g.get()) {
                    gd();
                } else {
                    d.i(getActivity(), new c());
                }
                break;
            case R.id.btn_install_compare_plan /* 2131362459 */:
                this.f52035b.s(getActivity(), Vc());
                break;
            case R.id.btn_install_start_trial /* 2131362462 */:
                z.B(Tc(), cd());
                this.f52035b.J(Vc(), Wc());
                break;
            case R.id.start_or_add_plan /* 2131368244 */:
                if (!this.f52035b.f59022k.get()) {
                    z.z(Tc(), cd());
                    this.f52035b.B(getActivity(), Vc());
                } else {
                    z.y(Tc(), cd());
                    this.f52035b.A(getActivity(), Vc());
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f52034a = (FragmentCameraV2IntroduceTapoCareBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_camera_v2_introduce_tapo_care, viewGroup, false);
        CameraTapoCareIntroduceViewModel cameraTapoCareIntroduceViewModel = (CameraTapoCareIntroduceViewModel) new ViewModelProvider(this).get(CameraTapoCareIntroduceViewModel.class);
        this.f52035b = cameraTapoCareIntroduceViewModel;
        this.f52034a.setVariable(BR.viewModel, cameraTapoCareIntroduceViewModel);
        this.f52034a.setVariable(BR.presenter, this);
        return this.f52034a.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        z.M(Tc(), cd(), (System.currentTimeMillis() - this.f52037d) / 1000);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"CheckResult"})
    public void onResume() {
        super.onResume();
        Rc().M0(new b());
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"ClickableViewAccessibility"})
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52037d = System.currentTimeMillis();
        z.L(Tc(), cd());
        this.f52036c.Le();
        this.f52034a.f32057c.setOnClickListener(this);
        this.f52034a.f32057c.setText(String.format(getString(R.string.tapo_care_trial_button_words), "30"));
        this.f52034a.f32055a.setOnClickListener(this);
        this.f52034a.f32072y.setText(String.format(getString(R.string.tapo_care_question_1), "30"));
        this.f52034a.f32066q.setText(String.format(getString(R.string.tapo_care_answer_1), "30"));
        this.f52034a.f32067r.setText(String.format(getString(R.string.tapo_care_answer_2), "30"));
        this.f52034a.f32070w.setText(String.format(getString(R.string.tapo_care_answer_5), "30"));
        this.f52034a.f32071x.setText(String.format(getString(R.string.tapo_care_answer_6), "30"));
        this.f52035b.E(Vc());
        this.f52035b.f59016c.observe(getViewLifecycleOwner(), new Observer() { // from class: zv.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f94008a.kd((String) obj);
            }
        });
        this.f52035b.f59017d.observe(getViewLifecycleOwner(), new Observer() { // from class: zv.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f94009a.pd((Boolean) obj);
            }
        });
        this.f52035b.f59018e.observe(getViewLifecycleOwner(), new Observer() { // from class: zv.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f94010a.qd((Boolean) obj);
            }
        });
        List<TapoCareIntroduceItemFragment> listZc = Zc(Uc());
        this.f52034a.f32061g.setDotsNum(listZc.size());
        this.f52034a.f32058d.setAdapter(new TapoCareIntroduceVP2Adapter(getChildFragmentManager(), getLifecycle(), listZc));
        View childAt = this.f52034a.f32058d.getChildAt(0);
        if (childAt != null && (childAt instanceof RecyclerView)) {
            childAt.setOverScrollMode(2);
        }
        this.f52034a.f32058d.registerOnPageChangeCallback(new a());
    }

    class c implements d.k {
        c() {
        }

        @Override // com.tplink.iot.Utils.iot.d.k
        public void a() {
            CameraTapoCareIntroduceCommonFragment.this.gd();
        }

        @Override // com.tplink.iot.Utils.iot.d.k
        public void b() {
        }
    }
}
