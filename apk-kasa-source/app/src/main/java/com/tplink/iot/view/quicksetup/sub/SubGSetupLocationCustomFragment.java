package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentSubGSetupLocationCustomBinding;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSetupLocationSelectViewModel;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class SubGSetupLocationCustomFragment extends SubGBaseFragment<FragmentSubGSetupLocationCustomBinding, SubGSetupLocationSelectViewModel> implements FlowTagLayout.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f56596e;

    private ArrayList<String> Ed() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            if (enumDeviceNicknameType != EnumDeviceNicknameType.CUSTOM) {
                arrayList.add(EnumDeviceNicknameType.fromType(enumDeviceNicknameType));
            }
        }
        return arrayList;
    }

    private void Ld() {
        ((FragmentSubGSetupLocationCustomBinding) this.f56515a).f35311a.h();
        this.f56518d.B.set(((FragmentSubGSetupLocationCustomBinding) this.f56515a).f35312b.getText().toString());
        this.f56517c.Od("SubGSetupAvatarFragment.TAG", null);
    }

    private void Od(View view) {
        ((FragmentSubGSetupLocationCustomBinding) this.f56515a).f35311a.setEnabled(false);
        ((FragmentSubGSetupLocationCustomBinding) this.f56515a).f35312b.f(new a());
        ((FragmentSubGSetupLocationCustomBinding) this.f56515a).f35312b.m();
        ((FragmentSubGSetupLocationCustomBinding) this.f56515a).f35313c.setFlowTagLayout(Ed(), this);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public SubGSetupLocationSelectViewModel cd() {
        return (SubGSetupLocationSelectViewModel) ViewModelProviders.of(this).get(SubGSetupLocationSelectViewModel.class);
    }

    @Override // com.tplink.iot.widget.FlowTagLayout.c
    public void gc(String str) {
        com.tplink.iot.Utils.iot.q.q(((FragmentSubGSetupLocationCustomBinding) this.f56515a).f35312b, str);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_setup_location_custom;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            Ld();
        } else {
            if (id2 != R.id.img_back) {
                return;
            }
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Od(view);
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(SubGSetupLocationCustomFragment.this.f56596e.length() - 1, SubGSetupLocationCustomFragment.this.f56596e.length());
                ((FragmentSubGSetupLocationCustomBinding) SubGSetupLocationCustomFragment.this.f56515a).f35312b.setText(editable);
                ((FragmentSubGSetupLocationCustomBinding) SubGSetupLocationCustomFragment.this.f56515a).f35312b.setSelection(editable.length());
            }
            ((FragmentSubGSetupLocationCustomBinding) SubGSetupLocationCustomFragment.this.f56515a).f35311a.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            SubGSetupLocationCustomFragment.this.f56596e = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
