package com.tplink.iot.viewmodel.ipcamera.setting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.DialogFragment;
import com.tplink.iot.databinding.FragmentRecordTypeDialogBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class RecordTypeDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f60281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f60282b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f60283c = false;

    public interface a {
        void Cd(int i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        if (i11 == R.id.item_time) {
            this.f60282b = 1;
        } else {
            this.f60282b = 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (!(context instanceof a)) {
            throw new IllegalStateException("Calling page must implement OnSelectedCallback interface");
        }
        this.f60281a = (a) context;
    }

    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.cancel_btn) {
            dismiss();
        } else {
            if (id2 != R.id.ok_btn) {
                return;
            }
            this.f60281a.Cd(this.f60282b);
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        FragmentRecordTypeDialogBinding fragmentRecordTypeDialogBinding = (FragmentRecordTypeDialogBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_record_type_dialog, viewGroup, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f60283c = arguments.getBoolean("isBatCam", false);
        }
        if (this.f60283c) {
            fragmentRecordTypeDialogBinding.f33896d.setVisibility(8);
            fragmentRecordTypeDialogBinding.f33899g.setVisibility(8);
            fragmentRecordTypeDialogBinding.f33900i.check(R.id.item_motion);
            this.f60282b = 2;
        }
        fragmentRecordTypeDialogBinding.e(new View.OnClickListener() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ff
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f60985a.onClick(view);
            }
        });
        fragmentRecordTypeDialogBinding.d(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.gf
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                this.f61142a.onCheckedChanged(radioGroup, i11);
            }
        });
        return fragmentRecordTypeDialogBinding.getRoot();
    }
}
