package com.tplink.iot.view.ipcamera.play.doorbell;

import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentDoorbellTalkBinding;
import com.tplink.iot.viewmodel.ipcamera.play.DoorbellViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.List;
import org.apache.commons.lang.b;
import pub.devrel.easypermissions.AppSettingsDialog;
import pub.devrel.easypermissions.EasyPermissions;
import vv.f;

/* JADX INFO: loaded from: classes5.dex */
public class DoorbellTalkFragment extends BaseFragment implements f, EasyPermissions.PermissionCallbacks {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DoorbellViewModel f52539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FragmentDoorbellTalkBinding f52540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f52541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ContentObserver f52542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AudioManager f52543g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private QuickRespDialogFragment f52544i;

    class a extends ContentObserver {
        a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z11) {
            super.onChange(z11);
            DoorbellTalkFragment.this.gd();
        }
    }

    private void Wc() {
        AudioManager audioManager = this.f52543g;
        if (audioManager != null) {
            this.f52539c.g0(audioManager.getStreamMaxVolume(3), this.f52543g.getStreamVolume(3));
        }
    }

    private boolean Yc() {
        return EasyPermissions.a(requireContext(), "android.permission.RECORD_AUDIO");
    }

    private void Zc() {
        AudioManager audioManager = (AudioManager) getActivity().getSystemService("audio");
        this.f52543g = audioManager;
        audioManager.setMode(0);
        this.f52543g.setSpeakerphoneOn(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cd(Boolean bool) {
        if (b.d(bool) && !this.f52539c.N() && Yc()) {
            this.f52539c.W();
            Wc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd() {
        AudioManager audioManager = this.f52543g;
        if (audioManager != null) {
            int streamVolume = audioManager.getStreamVolume(3);
            this.f52539c.g0(this.f52543g.getStreamMaxVolume(3), streamVolume);
        }
    }

    private void kd() {
        EasyPermissions.h(this, getString(R.string.permission_mic_requested), 0, "android.permission.RECORD_AUDIO");
    }

    private void pd() {
        int[] iArr = new int[2];
        this.f52541e.getLocationInWindow(iArr);
        if (this.f52544i == null) {
            this.f52544i = new QuickRespDialogFragment();
        }
        this.f52544i.kd(iArr[1]);
        this.f52544i.show(getParentFragmentManager(), "QuickRespDialogFragment.Doorbell");
    }

    private void rd() {
        if (this.f52542f != null) {
            requireContext().getContentResolver().unregisterContentObserver(this.f52542f);
        }
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void hg(int i11, List<String> list) {
        if (i11 == 0) {
            this.f52539c.W();
            Wc();
        }
    }

    public void jd() {
        this.f52542f = new a(new Handler());
        requireContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.f52542f);
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.answer_button /* 2131362114 */:
                if (!Yc()) {
                    kd();
                } else {
                    this.f52539c.W();
                    Wc();
                }
                break;
            case R.id.call_button /* 2131362789 */:
            case R.id.end_button /* 2131363870 */:
                this.f52539c.f59093p0.postValue(new p20.a<>(Boolean.TRUE));
                break;
            case R.id.microphone_button /* 2131366482 */:
                if (this.f52539c.N()) {
                    if (this.f52539c.f59098v.get()) {
                        this.f52540d.f32714s.setMessage(R.string.doorbell_mic_enabled);
                    } else {
                        this.f52540d.f32714s.setMessage(R.string.doorbell_mic_disabled);
                    }
                    this.f52540d.f32714s.h(3000);
                }
                this.f52539c.V();
                break;
            case R.id.quick_resp_button /* 2131367257 */:
                pd();
                break;
            case R.id.speaker_button /* 2131368174 */:
                if (this.f52539c.B.get()) {
                    if (this.f52539c.f59097s.get()) {
                        this.f52540d.f32714s.setMessage(R.string.doorbell_speaker_enabled);
                    } else {
                        this.f52540d.f32714s.setMessage(R.string.doorbell_speaker_disabled);
                    }
                    this.f52540d.f32714s.h(3000);
                }
                this.f52539c.U();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f52540d = (FragmentDoorbellTalkBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_doorbell_talk, viewGroup, false);
        Zc();
        DoorbellViewModel doorbellViewModel = (DoorbellViewModel) ViewModelProviders.of(requireActivity()).get(DoorbellViewModel.class);
        this.f52539c = doorbellViewModel;
        this.f52540d.e(doorbellViewModel);
        this.f52540d.d(this);
        this.f52541e = this.f52540d.getRoot();
        this.f52539c.f59102x1.observe(getViewLifecycleOwner(), new Observer() { // from class: aw.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f873a.cd((Boolean) obj);
            }
        });
        return this.f52541e;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        rd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        EasyPermissions.d(i11, strArr, iArr, this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        jd();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f52539c.J();
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void pa(int i11, List<String> list) {
        new AppSettingsDialog.b(this).d(R.string.permission_setting_ask_again).c(R.string.action_yes).b(R.string.action_no).e(i11 == 0 ? 1 : -1).a().d();
    }

    public void qd() {
        this.f52539c.J();
    }
}
