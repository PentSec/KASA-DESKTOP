package com.tplink.iot.view.quicksetup.plug.powerstrip;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.databinding.ActivityQsBulbLocationCustomBinding;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class PowerStripCustomLocationFragment extends com.tplink.iot.view.quicksetup.plug.powerstrip.b<ActivityQsBulbLocationCustomBinding> implements FlowTagLayout.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f56438g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Button f56439i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PowerStripCustomLocationFragment powerStripCustomLocationFragment = PowerStripCustomLocationFragment.this;
            powerStripCustomLocationFragment.f56476c.H(((ActivityQsBulbLocationCustomBinding) powerStripCustomLocationFragment.f56477d).f28900a.getText().toString());
            h2 h2Var = PowerStripCustomLocationFragment.this.f56478e;
            if (h2Var instanceof PowerStripQuickSetupBleActivity) {
                ((PowerStripQuickSetupBleActivity) h2Var).yh();
            } else if (h2Var instanceof PowerStripQuickSetupActivity) {
                ((PowerStripQuickSetupActivity) h2Var).mh();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PowerStripCustomLocationFragment.this.requireActivity().getSupportFragmentManager().popBackStack();
        }
    }

    private ArrayList<String> Yc() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            if (enumDeviceNicknameType != EnumDeviceNicknameType.CUSTOM) {
                arrayList.add(EnumDeviceNicknameType.fromType(enumDeviceNicknameType));
            }
        }
        return arrayList;
    }

    private void initView() {
        Button button = (Button) ((ActivityQsBulbLocationCustomBinding) this.f56477d).getRoot().findViewById(R.id.btn_bottom);
        this.f56439i = button;
        button.setText(getString(R.string.common_next));
        this.f56439i.setEnabled(false);
        this.f56439i.setOnClickListener(new a());
        ((ActivityQsBulbLocationCustomBinding) this.f56477d).f28902c.setOnClickListener(new b());
        ((ActivityQsBulbLocationCustomBinding) this.f56477d).f28900a.f(new c());
        ((ActivityQsBulbLocationCustomBinding) this.f56477d).f28900a.m();
        ((ActivityQsBulbLocationCustomBinding) this.f56477d).f28901b.setFlowTagLayout(Yc(), this);
    }

    @Override // com.tplink.iot.widget.FlowTagLayout.c
    public void gc(String str) {
        q.q(((ActivityQsBulbLocationCustomBinding) this.f56477d).f28900a, str);
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b
    int getLayoutId() {
        return R.layout.activity_qs_bulb_location_custom;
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
        initView();
        super.onViewCreated(view, bundle);
    }

    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(PowerStripCustomLocationFragment.this.f56438g.length() - 1, PowerStripCustomLocationFragment.this.f56438g.length());
                ((ActivityQsBulbLocationCustomBinding) PowerStripCustomLocationFragment.this.f56477d).f28900a.setText(editable);
                ((ActivityQsBulbLocationCustomBinding) PowerStripCustomLocationFragment.this.f56477d).f28900a.setSelection(editable.length());
            }
            PowerStripCustomLocationFragment.this.f56439i.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            PowerStripCustomLocationFragment.this.f56438g = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
