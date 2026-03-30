package com.tplink.iot.kasadevices.onboarding.subg.view.quicksetup;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.databinding.LayoutKasaOnboardingQsLocationCustomBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSetupLocationSelectViewModel;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSubGQsLocationCustomFragment extends KasaSubGBaseFragment<LayoutKasaOnboardingQsLocationCustomBinding, SubGSetupLocationSelectViewModel> implements FlowTagLayout.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f44695e;

    private ArrayList<String> Ld() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            if (enumDeviceNicknameType != EnumDeviceNicknameType.CUSTOM) {
                arrayList.add(EnumDeviceNicknameType.fromType(enumDeviceNicknameType));
            }
        }
        return arrayList;
    }

    private void Sd() {
        this.f44597d.B.set(((LayoutKasaOnboardingQsLocationCustomBinding) this.f44594a).f37380c.getText().toString());
        Vc(KasaSubGQsAvatarFragment.class);
    }

    private void initView() {
        ((LayoutKasaOnboardingQsLocationCustomBinding) this.f44594a).d(this);
        ((LayoutKasaOnboardingQsLocationCustomBinding) this.f44594a).f37379b.setEnabled(false);
        ((LayoutKasaOnboardingQsLocationCustomBinding) this.f44594a).f37380c.f(new a());
        ((LayoutKasaOnboardingQsLocationCustomBinding) this.f44594a).f37380c.m();
        ((LayoutKasaOnboardingQsLocationCustomBinding) this.f44594a).f37381d.setFlowTagLayout(Ld(), this);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public SubGSetupLocationSelectViewModel gd() {
        return (SubGSetupLocationSelectViewModel) ViewModelProviders.of(this).get(SubGSetupLocationSelectViewModel.class);
    }

    @Override // com.tplink.iot.widget.FlowTagLayout.c
    public void gc(String str) {
        q.q(((LayoutKasaOnboardingQsLocationCustomBinding) this.f44594a).f37380c, str);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.layout_kasa_onboarding_qs_location_custom;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.button_with_progress) {
            Sd();
        } else {
            if (id2 != R.id.image_nav_back) {
                return;
            }
            this.f44597d.z2(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(KasaSubGQsLocationCustomFragment.this.f44695e.length() - 1, KasaSubGQsLocationCustomFragment.this.f44695e.length());
                ((LayoutKasaOnboardingQsLocationCustomBinding) ((KasaSubGBaseFragment) KasaSubGQsLocationCustomFragment.this).f44594a).f37380c.setText(editable);
                ((LayoutKasaOnboardingQsLocationCustomBinding) ((KasaSubGBaseFragment) KasaSubGQsLocationCustomFragment.this).f44594a).f37380c.setSelection(editable.length());
            }
            ((LayoutKasaOnboardingQsLocationCustomBinding) ((KasaSubGBaseFragment) KasaSubGQsLocationCustomFragment.this).f44594a).f37379b.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            KasaSubGQsLocationCustomFragment.this.f44695e = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
