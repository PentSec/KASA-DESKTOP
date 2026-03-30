package com.tplink.iot.view.quicksetup.plug.powerstrip;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.quicksetup.RoomLocationAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.ActivityQsPlugLocationSelectBinding;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import java.util.List;
import qp.e;

/* JADX INFO: loaded from: classes5.dex */
public class PowerStripSetupLocationFragment extends com.tplink.iot.view.quicksetup.plug.powerstrip.b<ActivityQsPlugLocationSelectBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<RoomInfo> f56466g;

    class a implements e {
        a() {
        }

        @Override // qp.e
        public void c(View view, int i11) {
            if (PowerStripSetupLocationFragment.this.f56466g == null || PowerStripSetupLocationFragment.this.f56466g.isEmpty()) {
                return;
            }
            if (i11 < PowerStripSetupLocationFragment.this.f56466g.size()) {
                PowerStripSetupLocationFragment powerStripSetupLocationFragment = PowerStripSetupLocationFragment.this;
                powerStripSetupLocationFragment.f56476c.H(((RoomInfo) powerStripSetupLocationFragment.f56466g.get(i11)).getName());
            } else if (i11 == PowerStripSetupLocationFragment.this.f56466g.size()) {
                PowerStripSetupLocationFragment.this.f56478e.Od("PowerStripCustomLocationFragment", null);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PowerStripSetupLocationFragment.this.requireActivity().getSupportFragmentManager().popBackStack();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h2 h2Var = PowerStripSetupLocationFragment.this.f56478e;
            if (h2Var instanceof PowerStripQuickSetupBleActivity) {
                ((PowerStripQuickSetupBleActivity) h2Var).yh();
            } else if (h2Var instanceof PowerStripQuickSetupActivity) {
                ((PowerStripQuickSetupActivity) h2Var).mh();
            }
        }
    }

    private void initView() {
        boolean z11;
        List<RoomInfo> listR = this.f56476c.r();
        this.f56466g = listR;
        int i11 = 0;
        if (listR != null && !listR.isEmpty()) {
            String strW = this.f56476c.w();
            int i12 = 0;
            while (true) {
                if (i12 >= this.f56466g.size()) {
                    z11 = false;
                    i12 = 0;
                    break;
                } else {
                    if (this.f56466g.get(i12).getName().equals(strW)) {
                        z11 = true;
                        break;
                    }
                    i12++;
                }
            }
            if (!z11) {
                this.f56476c.H(this.f56466g.get(0).getName());
            }
            i11 = i12;
        }
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(requireActivity(), this.f56466g, i11);
        roomLocationAdapter.q(new a());
        ((ActivityQsPlugLocationSelectBinding) this.f56477d).f28930b.setAdapter(roomLocationAdapter);
        ((ActivityQsPlugLocationSelectBinding) this.f56477d).f28930b.setLayoutManager(new LinearLayoutManager(requireActivity()));
        ((ActivityQsPlugLocationSelectBinding) this.f56477d).f28931c.setOnClickListener(new b());
        ((ActivityQsPlugLocationSelectBinding) this.f56477d).f28929a.setOnClickListener(new c());
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b
    int getLayoutId() {
        return R.layout.activity_qs_plug_location_select;
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ void onAttach(@NonNull Context context) {
        super.onAttach(context);
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b, androidx.fragment.app.Fragment
    @Nullable
    public /* bridge */ /* synthetic */ View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView();
    }
}
