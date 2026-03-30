package com.tplink.iot.view.quicksetup.plug.powerstrip;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.databinding.ActivityQsBulbNameInputBinding;
import com.tplink.kasa_android.R;
import com.tplink.libutility.enumerate.EnumDeviceType;

/* JADX INFO: loaded from: classes5.dex */
public class PowerStripSetupNameFragment extends com.tplink.iot.view.quicksetup.plug.powerstrip.b<ActivityQsBulbNameInputBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56470g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PowerStripSetupNameFragment.this.requireActivity().getSupportFragmentManager().popBackStack();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PowerStripSetupNameFragment.this.f56476c.v().get(PowerStripSetupNameFragment.this.f56470g).j(((ActivityQsBulbNameInputBinding) PowerStripSetupNameFragment.this.f56477d).f28909a.getText().toString());
            PowerStripSetupNameFragment.this.f56478e.Od("PowerStripSetupAvatarFragment", null);
        }
    }

    private void initView() {
        this.f56470g = this.f56476c.q();
        ((ActivityQsBulbNameInputBinding) this.f56477d).f28913e.setText(EnumDeviceType.fromType(this.f56476c.v().get(this.f56470g).h()) == EnumDeviceType.TAPO_BULB ? getString(R.string.name_night_light) : (EnumDeviceType.fromType(this.f56476c.v().get(this.f56470g).h()) == EnumDeviceType.TAPO_PLUG || EnumDeviceType.fromType(this.f56476c.v().get(this.f56470g).h()) == EnumDeviceType.TAPO_REMODEL_KASA_PLUG) ? getString(R.string.name_smart_plug_x, Integer.valueOf(this.f56470g + 1)) : getString(R.string.quicksetup_plug_name_device));
        ((ActivityQsBulbNameInputBinding) this.f56477d).f28909a.setText(this.f56476c.v().get(this.f56470g).e());
        ((ActivityQsBulbNameInputBinding) this.f56477d).f28910b.setVisibility(0);
        ((ActivityQsBulbNameInputBinding) this.f56477d).f28910b.setOnClickListener(new a());
        Button button = (Button) ((ActivityQsBulbNameInputBinding) this.f56477d).getRoot().findViewById(R.id.btn_bottom);
        button.setText(getText(R.string.common_next));
        button.setOnClickListener(new b());
        ((ActivityQsBulbNameInputBinding) this.f56477d).f28909a.f(new c(button));
        q.a(((ActivityQsBulbNameInputBinding) this.f56477d).f28909a, 64);
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b
    int getLayoutId() {
        return R.layout.activity_qs_bulb_name_input;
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

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f56470g = this.f56476c.q();
        ((ActivityQsBulbNameInputBinding) this.f56477d).f28909a.setText(this.f56476c.v().get(this.f56470g).e());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView();
    }

    class c implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Button f56473a;

        c(Button button) {
            this.f56473a = button;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.f56473a.setEnabled(editable.length() != 0);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
