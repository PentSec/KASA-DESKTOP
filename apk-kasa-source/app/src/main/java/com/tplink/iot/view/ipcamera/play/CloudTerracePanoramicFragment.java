package com.tplink.iot.view.ipcamera.play;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.tplink.iot.databinding.FragmentPanoramaControlBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.play.PanoramaViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.iot.widget.panoramic.PanoramaLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;

/* JADX INFO: loaded from: classes5.dex */
public class CloudTerracePanoramicFragment extends BaseFragment implements vv.f, PanoramaLayout.b, PanoramaLayout.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentPanoramaControlBinding f52172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PanoramaViewModel f52173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VideoPlayViewModel f52174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f52175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.disposables.a f52176g = new io.reactivex.disposables.a();

    private void Ad() {
        new UniversalDialog.a().r(getString(R.string.panorama_disable_block_zone)).v(getString(R.string.common_continue)).t(getString(R.string.common_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.play.l
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f52673a.kd();
            }
        }).m().show(getParentFragmentManager(), "");
    }

    private void Cd() {
        int[] iArr = new int[2];
        this.f52175f.getLocationInWindow(iArr);
        PanoramicDialogFragment.Pc(this.f52173d, this.f52174e, iArr[1]).show(getParentFragmentManager(), "Panoramic.PanoramicDialogFragment");
    }

    private void Dd() {
        new UniversalDialog.a().r(getString(R.string.panorama_reset_warning)).x(getString(R.string.panorama_reset_title_text)).v(getString(R.string.common_continue)).t(getString(R.string.common_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.play.k
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f52664a.pd();
            }
        }).m().show(getParentFragmentManager(), "");
    }

    private void Ed(final String str, final int i11) {
        new UniversalDialog.a().r(getString(R.string.panorama_path_save_to_camera_memory_hint)).v(getString(R.string.action_yes)).t(getString(R.string.action_no)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.play.r
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f52715a.qd(str, i11);
            }
        }).m().show(getParentFragmentManager(), "");
    }

    private void Gd() {
        this.f52173d.C0(requireActivity());
        this.f52174e.f59444s.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52681a.sd((String) obj);
            }
        });
        this.f52173d.f59234o.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52689a.td((p20.a) obj);
            }
        });
        this.f52173d.f59235p.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52695a.ud((p20.a) obj);
            }
        });
        this.f52173d.f59233k.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.play.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52701a.yd((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd() {
        this.f52173d.v0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd() {
        this.f52173d.q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(String str, int i11) {
        this.f52173d.s0(str, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t rd(CameraComponent cameraComponent) throws Exception {
        return cameraComponent.hasComponent(ComponentType.BLOCK_ZONE) ? this.f52173d.Q() : ze0.q.h0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sd(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f52173d.R() != null && !this.f52173d.R().equalsIgnoreCase(str) && !g80.d.g(str)) {
            this.f52174e.g0("VideoPlay.VideoControlPanelFragment");
            return;
        }
        this.f52173d.t0(str);
        if (g80.d.g(str)) {
            this.f52176g.c(((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).V1().P(new df0.l() { // from class: com.tplink.iot.view.ipcamera.play.q
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f52707a.rd((CameraComponent) obj);
                }
            }).R0(jf0.a.c()).o0(bf0.a.a()).L0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void td(p20.a aVar) {
        n20.j jVar = (n20.j) aVar.a();
        if (jVar != null) {
            this.f52172c.f33682g.setImage(jVar.c(), jVar.d(), jVar.b());
            this.f52172c.f33682g.setOnRectFlingListener(this);
            this.f52172c.f33682g.setOnImageEventListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ud(p20.a aVar) {
        Object obj;
        Object obj2;
        Pair pair = (Pair) aVar.a();
        if (pair == null || (obj = pair.first) == null || (obj2 = pair.second) == null) {
            return;
        }
        Ed((String) obj, ((Integer) obj2).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(p20.a aVar) {
        String str = (String) aVar.a();
        if (str == null || str.isEmpty()) {
            return;
        }
        TSnackbar.y(requireActivity(), str, -1).O();
    }

    @Override // com.tplink.iot.widget.panoramic.PanoramaLayout.a
    public void Bc(int i11, int i12) {
        ViewGroup.LayoutParams layoutParams = this.f52172c.f33682g.getLayoutParams();
        layoutParams.height = i12;
        this.f52172c.f33682g.setLayoutParams(layoutParams);
    }

    @Override // com.tplink.iot.widget.panoramic.PanoramaLayout.b
    public void n4(int i11, int i12) {
        this.f52173d.F(i11, i12);
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.reset_panorama_button) {
            Dd();
        }
        if (id2 == R.id.save_panorama_button) {
            this.f52173d.f59241x.set(false);
            Cd();
            return;
        }
        switch (id2) {
            case R.id.panorama_180_btn /* 2131366863 */:
                this.f52173d.f59236q.set(180);
                break;
            case R.id.panorama_270_btn /* 2131366864 */:
                this.f52173d.f59236q.set(SubsamplingScaleImageView.ORIENTATION_270);
                break;
            case R.id.panorama_360_btn /* 2131366865 */:
                this.f52173d.f59236q.set(360);
                break;
            case R.id.panorama_action_btn /* 2131366866 */:
                if (!this.f52173d.f59242y.get()) {
                    this.f52173d.v0();
                } else {
                    Ad();
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f52172c = (FragmentPanoramaControlBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_panorama_control, viewGroup, false);
        this.f52174e = (VideoPlayViewModel) ViewModelProviders.of(requireActivity()).get(VideoPlayViewModel.class);
        PanoramaViewModel panoramaViewModel = (PanoramaViewModel) ViewModelProviders.of(this).get(PanoramaViewModel.class);
        this.f52173d = panoramaViewModel;
        panoramaViewModel.u0(this.f52174e);
        Gd();
        this.f52172c.e(this);
        this.f52172c.f(this.f52173d);
        this.f52172c.d(this.f52174e);
        View root = this.f52172c.getRoot();
        this.f52175f = root;
        return root;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f52176g.e();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f52173d.z0();
    }

    @Override // com.tplink.iot.widget.panoramic.PanoramaLayout.a
    public void onImageLoadError(Exception exc) {
    }
}
