package com.tplink.iot.musicphonerhythm.views;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhymeFreqSensitivitySettingDialog extends MusicRhymeBaseSheetDialog {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f46793g = "com.tplink.iot.musicphonerhythm.views.MusicRhymeFreqSensitivitySettingDialog";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f46794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f46795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f46796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f46797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f46798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f46799f;

    public interface a {
        void O5(int i11);
    }

    public static MusicRhymeFreqSensitivitySettingDialog Pc(int i11) {
        MusicRhymeFreqSensitivitySettingDialog musicRhymeFreqSensitivitySettingDialog = new MusicRhymeFreqSensitivitySettingDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("freq_sensitivity", i11);
        musicRhymeFreqSensitivitySettingDialog.setArguments(bundle);
        return musicRhymeFreqSensitivitySettingDialog;
    }

    private void Rc(int i11) {
        this.f46795b.setVisibility(4);
        this.f46796c.setVisibility(4);
        this.f46797d.setVisibility(4);
        if (i11 == 1) {
            this.f46795b.setVisibility(0);
        } else if (i11 == 2) {
            this.f46796c.setVisibility(0);
        } else if (i11 == 3) {
            this.f46797d.setVisibility(0);
        }
        this.f46799f = i11;
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeBaseSheetDialog
    protected void Jc(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f46799f = arguments.getInt("freq_sensitivity");
        }
        setCancelable(false);
        view.findViewById(R.id.tv_close).setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(R.id.tv_save);
        this.f46794a = textView;
        textView.setOnClickListener(this);
        this.f46794a.setClickable(false);
        view.findViewById(R.id.tv_freq_low).setOnClickListener(this);
        this.f46795b = (ImageView) view.findViewById(R.id.iv_freq_low_check);
        view.findViewById(R.id.tv_freq_medium).setOnClickListener(this);
        this.f46796c = (ImageView) view.findViewById(R.id.iv_freq_medium_check);
        view.findViewById(R.id.tv_freq_high).setOnClickListener(this);
        this.f46797d = (ImageView) view.findViewById(R.id.iv_freq_high_check);
        Rc(this.f46799f);
    }

    public void Tc(a aVar) {
        this.f46798e = aVar;
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeBaseSheetDialog
    protected int getLayoutId() {
        return R.layout.dialog_music_rhythm_freq_sensitivity_sheet;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tv_close) {
            Lc();
        }
        if (id2 == R.id.tv_save) {
            this.f46798e.O5(this.f46799f);
            Lc();
            return;
        }
        switch (id2) {
            case R.id.tv_freq_high /* 2131369320 */:
                Rc(3);
                this.f46794a.setClickable(true);
                this.f46794a.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
                break;
            case R.id.tv_freq_low /* 2131369321 */:
                Rc(1);
                this.f46794a.setClickable(true);
                this.f46794a.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
                break;
            case R.id.tv_freq_medium /* 2131369322 */:
                Rc(2);
                this.f46794a.setClickable(true);
                this.f46794a.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
                break;
        }
    }
}
