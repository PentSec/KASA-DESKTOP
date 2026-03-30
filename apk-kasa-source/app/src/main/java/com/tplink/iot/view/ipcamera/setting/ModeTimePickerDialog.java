package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.tplink.iot.widget.CustomTimePicker;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class ModeTimePickerDialog extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f53471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f53472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f53473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Unbinder f53474d;

    @BindView
    TextView startOrEndTv;

    @BindView
    CustomTimePicker timePicker;

    protected View Jc(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.dialog_time_picker, viewGroup);
    }

    protected void initView() {
        this.startOrEndTv.setText(this.f53471a);
        this.timePicker.setCurrentHour(this.f53472b);
        this.timePicker.setCurrentMinute(this.f53473c);
    }

    @OnClick
    public void onCancelClick() {
        dismiss();
    }

    @OnClick
    public void onConfirmClick() {
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        getDialog().requestWindowFeature(1);
        return Jc(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f53474d.j();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f53474d = ButterKnife.b(this, view);
        Lc();
        initView();
    }

    protected void Lc() {
    }
}
