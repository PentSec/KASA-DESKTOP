package com.tplink.iot.musicphonerhythm.views;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhymeFirstShowGuideDialog extends MusicRhymeBaseSheetDialog {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f46785c = "com.tplink.iot.musicphonerhythm.views.MusicRhymeFirstShowGuideDialog";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f46786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f46787b;

    public static MusicRhymeFirstShowGuideDialog Pc() {
        return new MusicRhymeFirstShowGuideDialog();
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeBaseSheetDialog
    protected void Jc(View view) {
        setCancelable(false);
        this.f46786a = (ImageView) view.findViewById(R.id.iv_close);
        this.f46787b = (TextView) view.findViewById(R.id.btn_bottom);
        this.f46786a.setOnClickListener(this);
        this.f46787b.setOnClickListener(this);
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeBaseSheetDialog
    protected int getLayoutId() {
        return R.layout.dialog_music_rhyme_first_show_sheet;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom || id2 == R.id.iv_close) {
            Lc();
        }
    }
}
