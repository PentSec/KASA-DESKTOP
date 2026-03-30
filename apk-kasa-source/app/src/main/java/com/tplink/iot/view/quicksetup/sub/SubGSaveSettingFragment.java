package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentSubGSaveSettingBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSaveSettingViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class SubGSaveSettingFragment extends SubGBaseFragment<FragmentSubGSaveSettingBinding, SubGSaveSettingViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f56567e = new Handler();

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            Boolean boolA = aVar.a();
            if (boolA == null) {
                return;
            }
            if (boolA.booleanValue()) {
                SubGSaveSettingFragment.this.f56517c.Od("SubGCompleteFragment.TAG", null);
                return;
            }
            SubGSaveSettingFragment.this.f56518d.L.set(SubGSaveSettingFragment.this.f56518d.L.get() + 1);
            SubGSaveSettingFragment.this.f56518d.X.setValue(new p20.a<>(Boolean.TRUE));
            SubGSaveSettingFragment.this.f56517c.Od("SubGSetupAvatarFragment.TAG", null);
        }
    }

    private void Cd() {
        ((FragmentSubGSaveSettingBinding) this.f56515a).f35266d.f();
    }

    private void Ed() {
        this.f56518d.Z.observe(this, new a());
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public SubGSaveSettingViewModel cd() {
        return (SubGSaveSettingViewModel) ViewModelProviders.of(this).get(SubGSaveSettingViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_save_setting;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close && isAdded()) {
            this.f56518d.z2(20001);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f56567e.removeCallbacksAndMessages(null);
        Cd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f56517c.Le();
        ((FragmentSubGSaveSettingBinding) this.f56515a).f35266d.e();
        Ed();
    }
}
