package com.tplink.iot.view.ipcamera.sound;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.Observable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCustomSoundEditBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapocameranetwork.model.QuickRespItem;
import com.tplink.libtapocameranetwork.model.UsrDefAudioFile;
import pub.devrel.easypermissions.EasyPermissions;

/* JADX INFO: loaded from: classes5.dex */
public class QuickRespEditFragment extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickRespItem f54870c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FragmentCustomSoundEditBinding f54871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f54872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f54873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f54874g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private QuickRespViewModel f54875i;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            String str = QuickRespEditFragment.this.f54875i.B.get();
            QuickRespEditFragment.this.f54875i.A.set(((!TextUtils.isEmpty(str) && QuickRespEditFragment.this.f54875i.l0(QuickRespEditFragment.this.f54874g, str)) || (!TextUtils.isEmpty(str) && QuickRespEditFragment.this.f54875i.P.get())) && !QuickRespEditFragment.this.f54875i.Q.get());
        }
    }

    class b extends Observable.OnPropertyChangedCallback {
        b() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            QuickRespEditFragment.this.f54875i.A.set((TextUtils.isEmpty(QuickRespEditFragment.this.f54875i.B.get()) || QuickRespEditFragment.this.f54875i.H.get()) ? false : true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(p20.a aVar) {
        if (org.apache.commons.lang.b.d((Boolean) aVar.a())) {
            this.f54871d.f32522c.b();
        } else {
            this.f54871d.f32522c.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cd(p20.a aVar) {
        if (org.apache.commons.lang.b.d((Boolean) aVar.a())) {
            f0.y(requireActivity(), getString(R.string.quick_response_saving));
        } else {
            f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd(p20.a aVar) {
        if (org.apache.commons.lang.b.d((Boolean) aVar.a())) {
            TSnackbar.C(this, getString(R.string.general_failed), -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ed(p20.a aVar) {
        if (org.apache.commons.lang.b.d((Boolean) aVar.a())) {
            TSnackbar.C(this, getString(R.string.alert_sound_custom_invalid), -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gd(p20.a aVar) {
        if (((UsrDefAudioFile) aVar.a()) == null) {
            TSnackbar.C(this, getString(R.string.general_failed), -1).O();
        } else {
            ((CustomSoundActivity) requireActivity()).onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ld(p20.a aVar) {
        if (aVar == null || !org.apache.commons.lang.b.d((Boolean) aVar.a())) {
            return;
        }
        ((CustomSoundActivity) requireActivity()).onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Od(p20.a aVar) {
        String str = (String) aVar.a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TSnackbar.C(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sd(View view) {
        if (td()) {
            fe();
            return;
        }
        CustomSoundActivity customSoundActivity = (CustomSoundActivity) getActivity();
        if (customSoundActivity != null) {
            customSoundActivity.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ce(View view) {
        this.f54875i.Z();
        CustomSoundActivity customSoundActivity = (CustomSoundActivity) getActivity();
        if (customSoundActivity != null) {
            customSoundActivity.onBackPressed();
        }
    }

    private void de() {
        EasyPermissions.h(this, getString(R.string.permission_mic_requested), 0, "android.permission.RECORD_AUDIO");
    }

    private void fe() {
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(getContext());
        final TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
        builder.j(getResources().getString(R.string.quick_response_leave_without_saving_changes)).l(R.string.common_cancel, R.color.common_text_blue_selector, new TPMaterialDialogV2.d() { // from class: nw.j
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                tPMaterialDialogV2Create.dismiss();
            }
        }).o(R.string.common_leave, R.color.common_text_red_selector, new TPMaterialDialogV2.d() { // from class: nw.k
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f83681a.ce(view);
            }
        }).g(8, 8).setCancelable(false).c(false).create();
        tPMaterialDialogV2Create.show();
    }

    private void initView() {
        this.f54871d.e(this.f54875i);
        this.f54871d.d(this);
        this.f54871d.f32527i.setNavigationOnClickListener(new View.OnClickListener() { // from class: nw.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f83672a.Sd(view);
            }
        });
        this.f54875i.j0(this.f54874g);
    }

    private boolean sd() {
        return EasyPermissions.a(requireContext(), "android.permission.RECORD_AUDIO");
    }

    private boolean td() {
        return this.f54875i.P.get() && !TextUtils.isEmpty(this.f54875i.B.get());
    }

    private void ud() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        String str = this.f54872e;
        if (str == null) {
            str = "";
        }
        QuickRespViewModel quickRespViewModel = (QuickRespViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(fragmentActivityRequireActivity, str)).get(QuickRespViewModel.class);
        this.f54875i = quickRespViewModel;
        quickRespViewModel.R0(this.f54873f);
        this.f54875i.h0();
    }

    private void yd() {
        this.f54875i.B.addOnPropertyChangedCallback(new a());
        this.f54875i.H.addOnPropertyChangedCallback(new b());
        this.f54875i.f59356k.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83673a.Ad((p20.a) obj);
            }
        });
        this.f54875i.f59354i.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83674a.Cd((p20.a) obj);
            }
        });
        this.f54875i.f59351e.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83675a.Dd((p20.a) obj);
            }
        });
        this.f54875i.f59353g.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83676a.Ed((p20.a) obj);
            }
        });
        this.f54875i.f59368z.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83677a.Gd((p20.a) obj);
            }
        });
        this.f54875i.f59358p.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83678a.Ld((p20.a) obj);
            }
        });
        this.f54875i.f59366x.observe(getViewLifecycleOwner(), new Observer() { // from class: nw.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83679a.Od((p20.a) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.action_save /* 2131361954 */:
                j.O(getActivity());
                if (!this.f54875i.S()) {
                    TSnackbar.C(this, getString(R.string.common_characters_limit, 1, 32), -1).O();
                } else {
                    this.f54875i.X0();
                    if (!this.f54873f) {
                        if (this.f54875i.U(this.f54874g.intValue())) {
                            TSnackbar.C(this, getString(R.string.alert_sound_custom_invalid), -1).O();
                        } else if (!this.f54875i.P.get()) {
                            this.f54875i.J0(this.f54874g.intValue());
                        } else {
                            QuickRespViewModel quickRespViewModel = this.f54875i;
                            quickRespViewModel.W0(quickRespViewModel.B.get(), this.f54874g.intValue());
                        }
                    } else if (!this.f54875i.T()) {
                        QuickRespViewModel quickRespViewModel2 = this.f54875i;
                        quickRespViewModel2.V0(quickRespViewModel2.B.get());
                    } else {
                        TSnackbar.C(this, getString(R.string.alert_sound_custom_invalid), -1).O();
                    }
                }
                break;
            case R.id.iv_record /* 2131365277 */:
                j.O(getActivity());
                this.f54875i.X0();
                this.f54875i.Z();
                this.f54875i.K0();
                this.f54875i.U0();
                break;
            case R.id.record_play_btn /* 2131367423 */:
                if (!this.f54875i.W.get()) {
                    this.f54875i.N0();
                } else {
                    this.f54875i.L0();
                }
                break;
            case R.id.talk_button /* 2131368450 */:
                j.O(getActivity());
                if (!sd()) {
                    de();
                } else if (!this.f54875i.Q.get()) {
                    this.f54875i.K0();
                    this.f54875i.U0();
                } else {
                    this.f54875i.Z0();
                }
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f54872e = arguments.getString("device_id_md5", "");
            this.f54873f = arguments.getBoolean("add_quick_resp", true);
            this.f54874g = Integer.valueOf(arguments.getInt("record_index"));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f54871d = (FragmentCustomSoundEditBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_custom_sound_edit, viewGroup, false);
        ud();
        initView();
        yd();
        return this.f54871d.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        f0.j();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        QuickRespViewModel quickRespViewModel = this.f54875i;
        if (quickRespViewModel != null) {
            quickRespViewModel.X0();
        }
    }
}
