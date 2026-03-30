package com.tplink.iot.view.ipcamera.play;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.tplink.iot.databinding.FragmentCloudTerraceControlBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.widget.CloudTerraceControlPanel;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class CloudTerraceControlFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    VideoPlayViewModel f52147c;

    @BindView
    CloudTerraceControlPanel controlPanel;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    CloudTerracePresetViewModel f52148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    CloudTerraceControlViewModel f52149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    FragmentCloudTerraceControlBinding f52150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    View f52151g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ViewGroup f52152i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Unbinder f52153k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private io.reactivex.disposables.a f52154o = new io.reactivex.disposables.a();

    class a implements CloudTerraceControlPanel.c {
        a() {
        }

        @Override // com.tplink.libbaseui.base.widget.CloudTerraceControlPanel.c
        public void Y0() {
            if (CloudTerraceControlFragment.this.f52149e.f0()) {
                return;
            }
            CloudTerraceControlFragment cloudTerraceControlFragment = CloudTerraceControlFragment.this;
            cloudTerraceControlFragment.yd(cloudTerraceControlFragment.controlPanel);
        }

        @Override // com.tplink.libbaseui.base.widget.CloudTerraceControlPanel.c
        public void Z1() {
            CloudTerraceControlFragment.this.f52149e.I0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(CameraComponent cameraComponent) throws Exception {
        if (cameraComponent.hasComponent(ComponentType.PTZ)) {
            return;
        }
        this.f52147c.g0("VideoPlay.VideoControlPanelFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(String str) {
        this.f52149e.E0(str);
        if (!TextUtils.isEmpty(str) && g80.d.g(str)) {
            this.f52154o.c(((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).V1().R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.j
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f52655a.kd((CameraComponent) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(p20.a aVar) {
        if (aVar == null || aVar.b()) {
            return;
        }
        String str = (String) aVar.a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TSnackbar.C(this, str, 3000).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean rd(View view, MotionEvent motionEvent) {
        if (!g80.i.j(this.f52149e.f59054v)) {
            return false;
        }
        this.f52149e.f59054v.setValue(Boolean.FALSE);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sd(int i11) {
        this.f52149e.B0(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean td(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            LiveMediaAPI.disableRelayTimer();
        } else if (action == 1 || action == 3) {
            LiveMediaAPI.enableRelayTimer();
        }
        return true;
    }

    private void ud(boolean z11) {
        if (z11) {
            uo.f.k(this.f52147c.f59442r);
        } else {
            uo.f.l(this.f52147c.f59442r);
        }
    }

    @OnClick
    public void cruiseHorizontal() {
        if (g80.i.j(this.f52149e.f59058z)) {
            ud(false);
            this.f52149e.R();
        } else {
            ud(true);
            this.f52149e.Q(false);
        }
    }

    @OnClick
    public void cruiseVertical() {
        if (g80.i.j(this.f52149e.f59057y)) {
            ud(false);
            this.f52149e.R();
        } else {
            ud(true);
            this.f52149e.Q(true);
        }
    }

    protected void gd() {
        FragmentActivity activity = getActivity();
        Fragment parentFragment = getParentFragment();
        if (activity != null) {
            this.f52147c = (VideoPlayViewModel) ViewModelProviders.of(activity).get(VideoPlayViewModel.class);
            CloudTerraceControlViewModel cloudTerraceControlViewModel = (CloudTerraceControlViewModel) ViewModelProviders.of(activity).get(CloudTerraceControlViewModel.class);
            this.f52149e = cloudTerraceControlViewModel;
            cloudTerraceControlViewModel.F0(activity);
        }
        if (parentFragment != null) {
            this.f52148d = (CloudTerracePresetViewModel) ViewModelProviders.of(parentFragment).get(CloudTerracePresetViewModel.class);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    protected void initView() {
        FragmentCloudTerraceControlBinding fragmentCloudTerraceControlBinding = this.f52150f;
        if (fragmentCloudTerraceControlBinding != null) {
            fragmentCloudTerraceControlBinding.setLifecycleOwner(this);
            this.f52150f.d(this.f52149e);
            FragmentCloudTerraceControlBinding fragmentCloudTerraceControlBinding2 = this.f52150f;
            boolean z11 = false;
            if (getArguments() != null && getArguments().getBoolean("cloud_terrace_feature_visible", false)) {
                z11 = true;
            }
            fragmentCloudTerraceControlBinding2.e(Boolean.valueOf(z11));
            this.f52150f.f32420a.setOnTouchListener(new View.OnTouchListener() { // from class: com.tplink.iot.view.ipcamera.play.i
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f52646a.rd(view, motionEvent);
                }
            });
        }
        this.controlPanel.setOnLongPressListener(new a());
    }

    public void jd() {
        this.f52147c.f59444s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52566a.pd((String) obj);
            }
        });
        this.f52149e.B.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52625a.qd((p20.a) obj);
            }
        });
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        ((MultiLiveVideoViewModel) ViewModelProviders.of(activity).get(MultiLiveVideoViewModel.class)).b0(this.f52149e.A);
    }

    @OnClick
    public void markPosition() {
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this.f52148d;
        if (cloudTerracePresetViewModel != null) {
            cloudTerracePresetViewModel.c0().setValue(new p20.a<>(Boolean.TRUE));
        }
    }

    @OnClick
    public void move(CloudTerraceControlPanel cloudTerraceControlPanel) {
        if (g80.i.j(this.f52149e.f59054v)) {
            this.f52149e.f59054v.setValue(Boolean.FALSE);
        }
        final int clickedArea = cloudTerraceControlPanel.getClickedArea();
        if (clickedArea == -1) {
            return;
        }
        this.f52149e.S(false, new Runnable() { // from class: com.tplink.iot.view.ipcamera.play.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f52554a.sd(clickedArea);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f52152i = viewGroup;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_cloud_terrace_control, viewGroup, false);
        this.f52151g = viewInflate;
        this.f52153k = ButterKnife.b(this, viewInflate);
        this.f52150f = (FragmentCloudTerraceControlBinding) DataBindingUtil.bind(this.f52151g);
        gd();
        initView();
        jd();
        return this.f52151g;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f52153k.j();
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        ((MultiLiveVideoViewModel) ViewModelProviders.of(activity).get(MultiLiveVideoViewModel.class)).Z0(this.f52149e.A);
        this.f52149e.f59054v.setValue(Boolean.FALSE);
        this.f52154o.e();
        super.onDestroyView();
    }

    @OnClick
    @SuppressLint({"ClickableViewAccessibility"})
    public void openSensitivityPanel() {
        CloudTerraceSensitivityDialogFragment cloudTerraceSensitivityDialogFragmentZc = CloudTerraceSensitivityDialogFragment.Zc();
        cloudTerraceSensitivityDialogFragmentZc.Tc(this.f52150f.f32426g, 0, 0);
        cloudTerraceSensitivityDialogFragmentZc.gd(this.f52149e);
        cloudTerraceSensitivityDialogFragmentZc.cd(new View.OnTouchListener() { // from class: com.tplink.iot.view.ipcamera.play.h
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return CloudTerraceControlFragment.td(view, motionEvent);
            }
        });
        cloudTerraceSensitivityDialogFragmentZc.show(getChildFragmentManager(), CloudTerraceSensitivityDialogFragment.f52195g);
    }

    public void yd(CloudTerraceControlPanel cloudTerraceControlPanel) {
        if (g80.i.j(this.f52149e.f59054v)) {
            this.f52149e.f59054v.setValue(Boolean.FALSE);
        }
        int clickedArea = cloudTerraceControlPanel.getClickedArea();
        if (clickedArea == -1) {
            return;
        }
        this.f52149e.D0(clickedArea);
    }
}
