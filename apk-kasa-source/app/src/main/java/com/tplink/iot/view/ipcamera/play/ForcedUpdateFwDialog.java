package com.tplink.iot.view.ipcamera.play;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.DialogFragment;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class ForcedUpdateFwDialog extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Unbinder f52208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f52209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @StringRes
    private int f52211d = R.string.firmware_update_tip;

    @BindView
    TextView detail;

    @BindView
    TextView deviceName;

    @BindView
    TextView fwInfoTv;

    @BindView
    TextView laterTv;

    public interface a {
        void a();

        void b();

        void c();
    }

    public void Jc(String str) {
        if (str == null) {
            return;
        }
        this.f52210c = str.replace("\\n", "\n");
    }

    public void Lc(@StringRes int i11) {
        this.f52211d = i11;
    }

    public void Pc(a aVar) {
        this.f52209b = aVar;
    }

    @OnClick
    void detailClick() {
        dismiss();
        a aVar = this.f52209b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @OnClick
    void doUpdate() {
        dismiss();
        a aVar = this.f52209b;
        if (aVar != null) {
            aVar.c();
        }
    }

    @OnClick
    void doUpdateLater() {
        dismiss();
        a aVar = this.f52209b;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_forced_update_fw, viewGroup);
        getDialog().requestWindowFeature(1);
        this.f52208a = ButterKnife.b(this, viewInflate);
        this.fwInfoTv.setText(this.f52210c);
        this.deviceName.setText(this.f52211d);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f52208a.j();
        super.onDestroyView();
    }
}
