package com.tplink.iot.kasadevices.onboarding.subg.view.quicksetup;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.LayoutKasaOnboardingQsNicknameBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSetupNameViewModel;
import com.tplink.kasa_android.R;
import java.util.List;
import uo.y;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSubGQsNicknameFragment extends KasaSubGBaseFragment<LayoutKasaOnboardingQsNicknameBinding, SubGSetupNameViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f44699e;

    private void Od() {
        Editable text = ((LayoutKasaOnboardingQsNicknameBinding) this.f44594a).f37406e.getText();
        this.f44597d.A.set(text != null ? text.toString() : null);
        List<RoomInfo> listG0 = this.f44597d.G0();
        if (listG0 == null || listG0.isEmpty()) {
            Vc(KasaSubGQsLocationCustomFragment.class);
            y.m(this.f44597d);
        } else {
            Vc(KasaSubGQsLocationSelectFragment.class);
            y.m(this.f44597d);
        }
    }

    private void Sd() {
        ((LayoutKasaOnboardingQsNicknameBinding) this.f44594a).f37406e.addTextChangedListener(new a());
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public SubGSetupNameViewModel gd() {
        return (SubGSetupNameViewModel) ViewModelProviders.of(this).get(SubGSetupNameViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.layout_kasa_onboarding_qs_nickname;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.button_with_progress) {
            return;
        }
        Od();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f44596c.Le();
        ((LayoutKasaOnboardingQsNicknameBinding) this.f44594a).d(this);
        ((LayoutKasaOnboardingQsNicknameBinding) this.f44594a).f37403b.setButtonText(getString(R.string.common_next));
        Sd();
        this.f44597d.d2();
        ((LayoutKasaOnboardingQsNicknameBinding) this.f44594a).f37406e.setText(this.f44597d.A.get());
        y.o(this.f44597d);
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(KasaSubGQsNicknameFragment.this.f44699e.length() - 1, KasaSubGQsNicknameFragment.this.f44699e.length());
                ((LayoutKasaOnboardingQsNicknameBinding) ((KasaSubGBaseFragment) KasaSubGQsNicknameFragment.this).f44594a).f37406e.setText(editable);
                ((LayoutKasaOnboardingQsNicknameBinding) ((KasaSubGBaseFragment) KasaSubGQsNicknameFragment.this).f44594a).f37406e.setSelection(editable.length());
            }
            ((LayoutKasaOnboardingQsNicknameBinding) ((KasaSubGBaseFragment) KasaSubGQsNicknameFragment.this).f44594a).f37403b.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            KasaSubGQsNicknameFragment.this.f44699e = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
