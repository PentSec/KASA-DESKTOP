package com.tplink.iot.musicphonerhythm.views;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmGlobalConfigBean;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhymeColorSettingDialog extends MusicRhymeBaseSheetDialog implements TPCircleColorView.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f46773p = "com.tplink.iot.musicphonerhythm.views.MusicRhymeColorSettingDialog";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f46774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CheckBox f46775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPCircleColorView f46776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f46777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f46778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f46779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FrameLayout f46780g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f46781i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f46782k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f46783o = 0;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            MusicRhymeColorSettingDialog.this.f46774a.setClickable(true);
            MusicRhymeColorSettingDialog.this.f46774a.setTextColor(MusicRhymeColorSettingDialog.this.getResources().getColor(R.color.common_iot_main_blue));
            if (z11) {
                MusicRhymeColorSettingDialog.this.f46776c.setVisibility(0);
                MusicRhymeColorSettingDialog.this.f46780g.setVisibility(8);
                MusicRhymeColorSettingDialog.this.f46781i = true;
            } else {
                MusicRhymeColorSettingDialog.this.f46776c.setVisibility(8);
                MusicRhymeColorSettingDialog.this.f46780g.setVisibility(0);
                MusicRhymeColorSettingDialog.this.f46781i = false;
                MusicRhymeColorSettingDialog.this.f46778e = 0;
            }
        }
    }

    public interface b {
        void B3(int i11);
    }

    public static MusicRhymeColorSettingDialog Wc(MusicRhythmGlobalConfigBean musicRhythmGlobalConfigBean) {
        MusicRhymeColorSettingDialog musicRhymeColorSettingDialog = new MusicRhymeColorSettingDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("single_color_mode", musicRhythmGlobalConfigBean.isSingleColorEnable());
        bundle.putInt("single_color_user_hue", musicRhythmGlobalConfigBean.getHue());
        bundle.putInt("single_color_user_sat", musicRhythmGlobalConfigBean.getSaturation());
        musicRhymeColorSettingDialog.setArguments(bundle);
        return musicRhymeColorSettingDialog;
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeBaseSheetDialog
    protected void Jc(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f46781i = arguments.getBoolean("single_color_mode");
            this.f46782k = arguments.getInt("single_color_user_hue");
            this.f46783o = arguments.getInt("single_color_user_sat");
        }
        setCancelable(false);
        view.findViewById(R.id.tv_close).setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(R.id.tv_save);
        this.f46774a = textView;
        textView.setOnClickListener(this);
        this.f46774a.setClickable(false);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.iv_selector);
        this.f46775b = checkBox;
        checkBox.setChecked(this.f46781i);
        TPCircleColorView tPCircleColorView = (TPCircleColorView) view.findViewById(R.id.color_picker_view);
        this.f46776c = tPCircleColorView;
        tPCircleColorView.setOnColorListener(this);
        this.f46780g = (FrameLayout) view.findViewById(R.id.color_picker_view_disable);
        this.f46776c.setSelectedStatus(true);
        int iA = com.tplink.libbaseui.base.utils.b.a(this.f46782k, this.f46783o);
        this.f46776c.setColor(16777215 & iA);
        if (this.f46781i) {
            this.f46776c.setVisibility(0);
            this.f46780g.setVisibility(8);
        } else {
            this.f46776c.setVisibility(8);
            this.f46780g.setVisibility(0);
        }
        this.f46779f = iA;
        this.f46775b.setOnCheckedChangeListener(new a());
    }

    public void Yc(b bVar) {
        this.f46777d = bVar;
    }

    @Override // com.tplink.iot.musicphonerhythm.views.MusicRhymeBaseSheetDialog
    protected int getLayoutId() {
        return R.layout.dialog_music_rhythm_color_picker_sheet;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tv_close) {
            Lc();
            return;
        }
        if (id2 != R.id.tv_save) {
            return;
        }
        if (this.f46781i) {
            this.f46778e = this.f46779f;
        } else {
            this.f46778e = 0;
        }
        this.f46777d.B3(this.f46778e);
        Lc();
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView.b
    public void u5(int i11, boolean z11) {
        qb0.a.d(f46773p, "updateColor color=" + i11);
        if (z11) {
            int i12 = i11 | ViewCompat.MEASURED_STATE_MASK;
            this.f46774a.setClickable(true);
            this.f46774a.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
            this.f46779f = i12;
        }
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView.b
    public void H8(int i11) {
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView.b
    public void o3() {
    }
}
