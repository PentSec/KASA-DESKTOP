package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.FragmentSubGSetupNameBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSetupNameViewModel;
import com.tplink.kasa_android.R;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SubGSetupNameFragment extends SubGBaseFragment<FragmentSubGSetupNameBinding, SubGSetupNameViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f56600e;

    private void Gd() {
        this.f56518d.A.set(((FragmentSubGSetupNameBinding) this.f56515a).f35347b.getText().toString());
        List<RoomInfo> listG0 = this.f56518d.G0();
        if (listG0 == null || listG0.isEmpty()) {
            uo.y.m(this.f56518d);
            this.f56517c.Od("SubGSetupLocationCustomFragment.TAG", null);
        } else {
            uo.y.m(this.f56518d);
            this.f56517c.Od("SubGSetupLocationSelectFragment.TAG", null);
        }
    }

    private void Ld() {
        ((FragmentSubGSetupNameBinding) this.f56515a).f35347b.f(new a());
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public SubGSetupNameViewModel cd() {
        return (SubGSetupNameViewModel) ViewModelProviders.of(this).get(SubGSetupNameViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_setup_name;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_bottom) {
            return;
        }
        Gd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f56517c.Le();
        this.f56518d.d2();
        Ld();
        uo.y.o(this.f56518d);
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(SubGSetupNameFragment.this.f56600e.length() - 1, SubGSetupNameFragment.this.f56600e.length());
                ((FragmentSubGSetupNameBinding) SubGSetupNameFragment.this.f56515a).f35347b.setText(editable);
                ((FragmentSubGSetupNameBinding) SubGSetupNameFragment.this.f56515a).f35347b.setSelection(editable.length());
            }
            ((FragmentSubGSetupNameBinding) SubGSetupNameFragment.this.f56515a).f35346a.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            SubGSetupNameFragment.this.f56600e = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
