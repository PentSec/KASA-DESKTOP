package com.tplink.iot.musicphonerhythm.views;

import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.musicphonerhythm.adapter.MusicRhythmModeSetRvAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhymePowerModeSettingDialog extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f46806o = "com.tplink.iot.musicphonerhythm.views.MusicRhymePowerModeSettingDialog";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RecyclerView f46807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SeekBar f46808e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f46810g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f46812k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f46809f = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f46811i = 0;

    class a implements MusicRhythmModeSetRvAdapter.b {
        a() {
        }

        @Override // com.tplink.iot.musicphonerhythm.adapter.MusicRhythmModeSetRvAdapter.b
        public void c(View view, int i11) {
            qb0.a.d(MusicRhymePowerModeSettingDialog.f46806o, "POSITION=" + i11);
            MusicRhymePowerModeSettingDialog.this.f46812k = i11;
        }
    }

    public interface c {
        void F9(int i11, int i12);
    }

    public static MusicRhymePowerModeSettingDialog Vc(int i11, int i12) {
        MusicRhymePowerModeSettingDialog musicRhymePowerModeSettingDialog = new MusicRhymePowerModeSettingDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("POWER_MODE_START_POINT", i11);
        bundle.putInt("POWER_MODE_SENSITIVITY", i12);
        musicRhymePowerModeSettingDialog.setArguments(bundle);
        return musicRhymePowerModeSettingDialog;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f46811i = arguments.getInt("POWER_MODE_START_POINT");
            this.f46812k = arguments.getInt("POWER_MODE_SENSITIVITY");
        }
        setCancelable(false);
        view.findViewById(R.id.iv_close).setOnClickListener(this);
        view.findViewById(R.id.tv_save).setOnClickListener(this);
        this.f46807d = (RecyclerView) view.findViewById(R.id.sensitivity_recycleView);
        ArrayList arrayList = new ArrayList();
        arrayList.add("1");
        arrayList.add(ExifInterface.GPS_MEASUREMENT_2D);
        arrayList.add(ExifInterface.GPS_MEASUREMENT_3D);
        arrayList.add("4");
        arrayList.add("5");
        this.f46807d.setAdapter(new MusicRhythmModeSetRvAdapter(view.getContext(), arrayList, this.f46812k, new a()));
        SeekBar seekBar = (SeekBar) view.findViewById(R.id.music_rhythm_powermode_seekbar);
        this.f46808e = seekBar;
        seekBar.setProgress(this.f46811i);
        this.f46808e.setOnSeekBarChangeListener(new b());
    }

    public void Wc(c cVar) {
        this.f46810g = cVar;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_music_rhythm_power_mode_setting_sheet;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.iv_close) {
            Pc();
        } else {
            if (id2 != R.id.tv_save) {
                return;
            }
            this.f46810g.F9(this.f46809f, this.f46812k);
            Pc();
        }
    }

    class b implements SeekBar.OnSeekBarChangeListener {
        b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            qb0.a.d("powerMode progress=", "" + i11);
            MusicRhymePowerModeSettingDialog.this.f46809f = i11;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
