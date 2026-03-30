package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2RoomCustomBinding;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraRoomCustomViewModel;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class CameraRoomCustomFragment extends OnBoardingFragment<FragmentCameraV2RoomCustomBinding, CameraRoomCustomViewModel> implements FlowTagLayout.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f51953e;

    private ArrayList<String> cd() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            if (enumDeviceNicknameType != EnumDeviceNicknameType.CUSTOM) {
                arrayList.add(EnumDeviceNicknameType.fromType(enumDeviceNicknameType));
            }
        }
        return arrayList;
    }

    private void jd() {
        if (this.f52017d.w1()) {
            this.f52016c.Od("CameraHubSetAvatarFragment", null);
        } else {
            this.f52016c.Od("CameraSetLocationFragment.TAG", null);
        }
    }

    private void kd() {
        ((FragmentCameraV2RoomCustomBinding) this.f52014a).f32216e.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52120a.pd(view);
            }
        });
        ((FragmentCameraV2RoomCustomBinding) this.f52014a).f32215d.setText(R.string.common_next);
        ((FragmentCameraV2RoomCustomBinding) this.f52014a).f32213b.f(new a());
        ((FragmentCameraV2RoomCustomBinding) this.f52014a).f32213b.m();
        VDB vdb = this.f52014a;
        ((FragmentCameraV2RoomCustomBinding) vdb).f32213b.setText(((FragmentCameraV2RoomCustomBinding) vdb).f32213b.getText().toString());
        ((FragmentCameraV2RoomCustomBinding) this.f52014a).f32214c.setFlowTagLayout(cd(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    @Override // com.tplink.iot.widget.FlowTagLayout.c
    public void gc(String str) {
        com.tplink.iot.Utils.iot.q.q(((FragmentCameraV2RoomCustomBinding) this.f52014a).f32213b, str);
        com.tplink.iot.view.quicksetup.base.j.O(getActivity());
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: gd, reason: merged with bridge method [inline-methods] */
    public CameraRoomCustomViewModel Tc() {
        return (CameraRoomCustomViewModel) ViewModelProviders.of(this).get(CameraRoomCustomViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_room_custom;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.next_btn) {
            return;
        }
        this.f52017d.f58980r4 = ((FragmentCameraV2RoomCustomBinding) this.f52014a).f32213b.getText().toString();
        jd();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        com.tplink.iot.view.quicksetup.base.j.O(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        kd();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(CameraRoomCustomFragment.this.f51953e.length() - 1, CameraRoomCustomFragment.this.f51953e.length());
                ((FragmentCameraV2RoomCustomBinding) CameraRoomCustomFragment.this.f52014a).f32213b.setText(editable);
                ((FragmentCameraV2RoomCustomBinding) CameraRoomCustomFragment.this.f52014a).f32213b.setSelection(editable.length());
            }
            ((FragmentCameraV2RoomCustomBinding) CameraRoomCustomFragment.this.f52014a).f32215d.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            CameraRoomCustomFragment.this.f51953e = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
