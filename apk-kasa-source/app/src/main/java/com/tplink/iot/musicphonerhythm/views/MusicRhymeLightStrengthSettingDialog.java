package com.tplink.iot.musicphonerhythm.views;

import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhymeLightStrengthSettingDialog extends MusicRhymeBaseSheetDialog implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f46800f = "com.tplink.iot.musicphonerhythm.views.MusicRhymeLightStrengthSettingDialog";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f46801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f46802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SeekBar f46803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f46804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f46805e;

    public interface a {
        void D2(int i11);
    }

    public static MusicRhymeLightStrengthSettingDialog Pc(int i11) {
        MusicRhymeLightStrengthSettingDialog musicRhymeLightStrengthSettingDialog = new MusicRhymeLightStrengthSettingDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("light_percent", i11);
        musicRhymeLightStrengthSettingDialog.setArguments(bundle);
        return musicRhymeLightStrengthSettingDialog;
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeBaseSheetDialog
    protected void Jc(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f46805e = arguments.getInt("light_percent");
        }
        setCancelable(false);
        view.findViewById(R.id.tv_close).setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(R.id.tv_save);
        this.f46801a = textView;
        textView.setOnClickListener(this);
        this.f46801a.setClickable(false);
        this.f46802b = (TextView) view.findViewById(R.id.tv_color_temp_value);
        this.f46802b.setText(String.format("%d%%", Integer.valueOf(this.f46805e)));
        this.f46803c = (SeekBar) view.findViewById(R.id.music_rhythm_light_percent_bar);
        if (n00.a.d(getContext())) {
            this.f46803c.setRotation(90.0f);
        }
        this.f46803c.setOnSeekBarChangeListener(this);
        this.f46803c.setProgress(this.f46805e);
    }

    public void Rc(a aVar) {
        this.f46804d = aVar;
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeBaseSheetDialog
    protected int getLayoutId() {
        return R.layout.dialog_music_rhythm_light_strength_sheet;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tv_close) {
            Lc();
        } else {
            if (id2 != R.id.tv_save) {
                return;
            }
            this.f46804d.D2(this.f46805e);
            Lc();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        qb0.a.d(f46800f, "onBrightnessChange: " + i11);
        if (i11 < 1) {
            this.f46803c.setProgress(1);
            i11 = 1;
        }
        if (i11 > 100) {
            i11 = 100;
        }
        this.f46805e = i11;
        String str = String.format("%d%%", Integer.valueOf(i11));
        if (z11) {
            this.f46802b.setText(str);
            this.f46801a.setClickable(true);
            this.f46801a.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
