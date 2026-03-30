package com.tplink.iot.musicphonerhythm.views;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.musicphonerhythm.adapter.MusicRhythmModeSetRvAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhymeFlowingBeamSettingDialog extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f46788g = "com.tplink.iot.musicphonerhythm.views.MusicRhymeFlowingBeamSettingDialog";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RecyclerView f46789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f46790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f46791f = 2;

    class a implements MusicRhythmModeSetRvAdapter.b {
        a() {
        }

        @Override // com.tplink.iot.musicphonerhythm.adapter.MusicRhythmModeSetRvAdapter.b
        public void c(View view, int i11) {
            qb0.a.d(MusicRhymeFlowingBeamSettingDialog.f46788g, "POSITION=" + i11);
            MusicRhymeFlowingBeamSettingDialog.this.f46791f = i11;
        }
    }

    public interface b {
        void Da(int i11);
    }

    public static MusicRhymeFlowingBeamSettingDialog Uc(int i11) {
        MusicRhymeFlowingBeamSettingDialog musicRhymeFlowingBeamSettingDialog = new MusicRhymeFlowingBeamSettingDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("FLOWING_BEAN_SPEED_GAP", i11);
        musicRhymeFlowingBeamSettingDialog.setArguments(bundle);
        return musicRhymeFlowingBeamSettingDialog;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f46791f = arguments.getInt("FLOWING_BEAN_SPEED_GAP");
        }
        setCancelable(false);
        view.findViewById(R.id.iv_close).setOnClickListener(this);
        view.findViewById(R.id.tv_save).setOnClickListener(this);
        this.f46789d = (RecyclerView) view.findViewById(R.id.speed_recycleView);
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R.string.music_rhythm_very_slow));
        arrayList.add(getString(R.string.anim_speed_slow));
        arrayList.add(getString(R.string.mode_sound_sensitive_normal));
        arrayList.add(getString(R.string.anim_speed_fast));
        arrayList.add(getString(R.string.music_rhythm_very_fast));
        this.f46789d.setAdapter(new MusicRhythmModeSetRvAdapter(view.getContext(), arrayList, this.f46791f, new a()));
    }

    public void Vc(b bVar) {
        this.f46790e = bVar;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_music_rhythm_flowing_beam_mode_setting_sheet;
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
            this.f46790e.Da(this.f46791f);
            Pc();
        }
    }
}
