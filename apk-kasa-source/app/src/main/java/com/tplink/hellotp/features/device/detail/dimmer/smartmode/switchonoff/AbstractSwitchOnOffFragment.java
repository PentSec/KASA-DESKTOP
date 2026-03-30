package com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.SmartModeDataManager;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.devices.smartplug.impl.model.Routine;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractSwitchOnOffFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f13664f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Routine f13665g;

    protected abstract int getLayoutId();

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(getLayoutId(), viewGroup, false);
        td();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ud();
    }

    protected void td() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("EXTRA_ROUTINE_POSITION")) {
            getActivity().finish();
            return;
        }
        int i11 = arguments.getInt("EXTRA_ROUTINE_POSITION", -1);
        this.f13664f = i11;
        if (i11 != -1) {
            this.f13665g = SmartModeDataManager.INSTANCE.getRoutineByPosition(i11);
        }
        if (this.f13665g == null) {
            Log.d("AbstractSwitchOnOffFrag", "routine is null");
        }
    }

    protected abstract void ud();
}
