package com.tplink.iot.view.quicksetup.plug.powerstrip;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.LayoutPowerStripFinishSetupBinding;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QsFirmwareViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class PowerStripFinishSetupFragment extends b<LayoutPowerStripFinishSetupBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private QsFirmwareViewModel f56445g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PowerStripFinishSetupFragment.this.requireActivity().finish();
        }
    }

    @Override // com.tplink.iot.view.quicksetup.plug.powerstrip.b
    int getLayoutId() {
        return R.layout.layout_power_strip_finish_setup;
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
        this.f56445g = (QsFirmwareViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f56476c.u())).get(QsFirmwareViewModel.class);
        ((LayoutPowerStripFinishSetupBinding) this.f56477d).f37726a.setOnClickListener(new a());
    }
}
