package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class DetectConfigSuccessDialog extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f53320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f53321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53322c;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Lc(View view) {
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_detect_config_success, viewGroup, false);
        this.f53320a = (TextView) viewInflate.findViewById(R.id.mode_success_btn);
        TextView textView = (TextView) viewInflate.findViewById(R.id.mode_success_hint_tv);
        this.f53321b = textView;
        textView.setText(this.f53322c);
        this.f53320a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.c3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54157a.Lc(view);
            }
        });
        return viewInflate;
    }
}
