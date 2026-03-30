package com.tplink.iot.view.ipcamera.onboardingv2.tapocareintroduce;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.musicphonerhythm.views.MusicRhymeBaseSheetDialog;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraAIDetectionExplainDialog extends MusicRhymeBaseSheetDialog {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f52097d = "com.tplink.iot.view.ipcamera.onboardingv2.tapocareintroduce.CameraAIDetectionExplainDialog";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f52098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f52099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f52100c;

    public static CameraAIDetectionExplainDialog Pc() {
        return new CameraAIDetectionExplainDialog();
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeBaseSheetDialog
    protected void Jc(View view) {
        setCancelable(true);
        this.f52098a = (ImageView) view.findViewById(R.id.iv_close);
        this.f52099b = (TextView) view.findViewById(R.id.btn_bottom);
        this.f52098a.setOnClickListener(this);
        this.f52099b.setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(R.id.person_detection_explain);
        this.f52100c = textView;
        textView.setText(String.format("%s:%s", view.getContext().getString(R.string.tapo_care_person_detection), view.getContext().getString(R.string.camera_resolution_include_3mp2k_4mp2k_qhd)));
        view.findViewById(R.id.tv_5).setVisibility(8);
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeBaseSheetDialog
    protected int getLayoutId() {
        return R.layout.dialog_camera_ai_detection_sheet;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom || id2 == R.id.iv_close) {
            Lc();
        }
    }
}
