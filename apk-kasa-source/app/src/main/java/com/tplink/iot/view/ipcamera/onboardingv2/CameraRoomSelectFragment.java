package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.quicksetup.RoomLocationAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.FragmentCameraV2RoomSelectBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraRoomSelectViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraRoomSelectFragment extends OnBoardingFragment<FragmentCameraV2RoomSelectBinding, CameraRoomSelectViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f51955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<RoomInfo> f51956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f51957g = 0;

    private void cd() {
        if (this.f52017d.w1()) {
            this.f52016c.Od("CameraHubSetAvatarFragment", null);
        } else {
            this.f52016c.Od("CameraSetLocationFragment.TAG", null);
        }
    }

    private void gd() {
        List<RoomInfo> list = this.f51956f;
        if (list == null || !ky.b.a(list.size())) {
            this.f52016c.Od("CameraRoomCustomFragment.TAG", null);
        } else {
            ky.b.b(getContext());
        }
    }

    private void jd() {
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        List<RoomInfo> rooms = tPIoTClientManager.i1() != null ? tPIoTClientManager.i1().getRooms() : null;
        this.f51956f = rooms;
        int i11 = 0;
        this.f51957g = 0;
        if (rooms == null || rooms.isEmpty()) {
            return;
        }
        String str = this.f52017d.f58980r4;
        if (!TextUtils.isEmpty(str)) {
            while (true) {
                if (i11 >= this.f51956f.size()) {
                    break;
                }
                if (str.equals(this.f51956f.get(i11).getName())) {
                    this.f51957g = i11;
                    break;
                }
                i11++;
            }
        }
        this.f51955e = this.f51956f.get(this.f51957g).getName();
    }

    private void kd() {
        ((FragmentCameraV2RoomSelectBinding) this.f52014a).f32230e.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52123a.pd(view);
            }
        });
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(getActivity(), this.f51956f, this.f51957g);
        ((FragmentCameraV2RoomSelectBinding) this.f52014a).f32227b.setLayoutManager(new LinearLayoutManager(getActivity()));
        ((FragmentCameraV2RoomSelectBinding) this.f52014a).f32227b.setAdapter(roomLocationAdapter);
        roomLocationAdapter.q(new qp.e() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.y0
            @Override // qp.e
            public final void c(View view, int i11) {
                this.f52126a.qd(view, i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(View view, int i11) {
        List<RoomInfo> list = this.f51956f;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (i11 < this.f51956f.size()) {
            this.f51957g = i11;
            this.f51955e = this.f51956f.get(i11).getName();
        } else if (i11 == this.f51956f.size()) {
            gd();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Zc, reason: merged with bridge method [inline-methods] */
    public CameraRoomSelectViewModel Tc() {
        return (CameraRoomSelectViewModel) ViewModelProviders.of(this).get(CameraRoomSelectViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_room_select;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.next_btn) {
            return;
        }
        this.f52017d.f58980r4 = this.f51955e;
        cd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        jd();
        kd();
    }
}
