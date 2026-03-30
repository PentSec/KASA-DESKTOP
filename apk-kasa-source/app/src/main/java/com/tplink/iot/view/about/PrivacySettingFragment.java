package com.tplink.iot.view.about;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.about.PrivacySettingFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import df0.g;
import kt.d;

/* JADX INFO: loaded from: classes5.dex */
public class PrivacySettingFragment extends Fragment {

    @BindView
    TextView mJoinUserExperienceDescTv;

    @BindView
    TPSwitchCompat mJoinUserExperienceSwitch;

    class a implements TPSwitchCompat.a {
        a() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                PrivacySettingFragment.this.Uc(z11);
            }
        }
    }

    class b implements w0.i {
        b() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            PrivacySettingFragment.this.Vc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void Uc(final boolean z11) {
        kt.c.o(z11).o(new g() { // from class: tu.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90208a.Wc((io.reactivex.disposables.b) obj);
            }
        }).E(new df0.a() { // from class: tu.d
            @Override // df0.a
            public final void run() throws Exception {
                PrivacySettingFragment.Yc(z11);
            }
        }, new g() { // from class: tu.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90210a.Zc(z11, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vc() {
        Intent intent = new Intent(getActivity(), (Class<?>) AboutWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.check_experience_improvement_sub_str));
        intent.putExtra("url", d.h());
        startActivity(intent);
        getActivity().overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wc(io.reactivex.disposables.b bVar) throws Exception {
        f0.w(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Yc(boolean z11) throws Exception {
        kt.c.k(z11);
        if (z11) {
            kt.c.e();
        } else {
            kt.c.d();
        }
        f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(boolean z11, Throwable th2) throws Exception {
        this.mJoinUserExperienceSwitch.setChecked(!z11);
        f0.C(getActivity(), getString(R.string.common_operation_failed));
    }

    private void initView() {
        this.mJoinUserExperienceSwitch.setChecked(kt.c.g());
        this.mJoinUserExperienceSwitch.setOnSwitchCheckedChangeListener(new a());
        w0.j(this.mJoinUserExperienceDescTv, getString(R.string.join_user_experience_description, getString(R.string.join_user_experience_description_sub_str)), getString(R.string.join_user_experience_description_sub_str), getResources().getColor(R.color.common_iot_main_blue), new b());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_privacy_setting, viewGroup, false);
        ButterKnife.b(this, viewInflate);
        initView();
        return viewInflate;
    }
}
