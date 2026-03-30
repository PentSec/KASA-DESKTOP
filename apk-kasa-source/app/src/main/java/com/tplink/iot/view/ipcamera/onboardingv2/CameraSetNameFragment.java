package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.FragmentCameraV2NameBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraSetNameViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSetNameFragment extends OnBoardingFragment<FragmentCameraV2NameBinding, CameraSetNameViewModel> {
    /* JADX INFO: Access modifiers changed from: private */
    public void Zc(CharSequence charSequence) {
        boolean zO = ((CameraSetNameViewModel) this.f52015b).o(charSequence.toString());
        ((CameraSetNameViewModel) this.f52015b).f59013a.set(zO);
        if (zO) {
            ((FragmentCameraV2NameBinding) this.f52014a).f32135b.setErrorText((CharSequence) null);
        } else {
            ((FragmentCameraV2NameBinding) this.f52014a).f32135b.setErrorText(cd());
        }
    }

    private String cd() {
        return getString(R.string.common_characters_limit, 1, 32);
    }

    private void jd() {
        this.f52017d.L0();
        if (!this.f52017d.F1()) {
            this.f52016c.Od("CameraSetLocationFragment.TAG", null);
            return;
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        List<RoomInfo> rooms = tPIoTClientManager.i1() != null ? tPIoTClientManager.i1().getRooms() : null;
        if (rooms == null || rooms.isEmpty()) {
            this.f52016c.Od("CameraRoomCustomFragment.TAG", null);
        } else {
            this.f52016c.Od("CameraRoomSelectFragment.TAG", null);
        }
    }

    private void kd() {
        ((FragmentCameraV2NameBinding) this.f52014a).f32135b.setErrorText(cd());
        ((FragmentCameraV2NameBinding) this.f52014a).f32135b.getEditText().addTextChangedListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(View view) {
        this.f52017d.m3(20001);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: gd, reason: merged with bridge method [inline-methods] */
    public CameraSetNameViewModel Tc() {
        return (CameraSetNameViewModel) ViewModelProviders.of(this).get(CameraSetNameViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_name;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_bottom) {
            return;
        }
        jd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52016c.Le();
        ((FragmentCameraV2NameBinding) this.f52014a).f32137d.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52060a.pd(view2);
            }
        });
        this.f52017d.P2();
        kd();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            CameraSetNameFragment.this.Zc(charSequence);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
