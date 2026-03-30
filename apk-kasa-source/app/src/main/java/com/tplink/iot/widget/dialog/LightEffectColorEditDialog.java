package com.tplink.iot.widget.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPresetEditWrapView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;

/* JADX INFO: loaded from: classes6.dex */
public class LightEffectColorEditDialog extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f63304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f63305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f63306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorPresetEditWrapView f63307g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f63308i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f63309k = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f63310o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LightStateBean f63311p;

    public interface a {
        void U0(int i11, LightStateBean lightStateBean);

        void a2(LightStateBean lightStateBean);

        void b2(int i11);
    }

    public static LightEffectColorEditDialog Tc(boolean z11, int i11, LightStateBean lightStateBean) {
        LightEffectColorEditDialog lightEffectColorEditDialog = new LightEffectColorEditDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("tag_is_edit_mode", z11);
        bundle.putInt("tag_edit_preset_index", i11);
        bundle.putSerializable("tag_edit_preset_info", lightStateBean);
        lightEffectColorEditDialog.setArguments(bundle);
        return lightEffectColorEditDialog;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f63309k = arguments.getBoolean("tag_is_edit_mode", false);
            this.f63311p = (LightStateBean) arguments.getSerializable("tag_edit_preset_info");
            if (this.f63309k) {
                this.f63310o = arguments.getInt("tag_edit_preset_index", 0);
            }
        }
        setCancelable(false);
        this.f63307g = (ColorPresetEditWrapView) view.findViewById(R.id.color_preset_view);
        this.f63304d = (ImageView) view.findViewById(R.id.iv_close);
        this.f63305e = (ImageView) view.findViewById(R.id.iv_save);
        this.f63306f = view.findViewById(R.id.btn_delete);
        TextView textView = (TextView) view.findViewById(R.id.tv_dialog_title);
        String string = getContext().getString(this.f63309k ? R.string.scene_edit_color : R.string.scene_add_color);
        if (!TextUtils.isEmpty(string)) {
            textView.setText(string);
        }
        this.f63304d.setOnClickListener(this);
        this.f63305e.setOnClickListener(this);
        this.f63306f.setOnClickListener(this);
        this.f63306f.setVisibility(this.f63310o < 2 ? 4 : 0);
        LightStateBean lightStateBean = this.f63311p;
        if (lightStateBean != null) {
            this.f63307g.setLightStates(lightStateBean);
        }
    }

    public void Uc(a aVar) {
        this.f63308i = aVar;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_light_effect_color_edit;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_delete) {
            a aVar = this.f63308i;
            if (aVar != null && this.f63309k) {
                aVar.b2(this.f63310o);
            }
            Pc();
            return;
        }
        if (id2 == R.id.iv_close) {
            Pc();
            return;
        }
        if (id2 != R.id.iv_save) {
            return;
        }
        if (this.f63308i != null) {
            LightStateBean lightState = this.f63307g.getLightState();
            if (this.f63309k) {
                this.f63308i.U0(this.f63310o, lightState);
            } else {
                this.f63308i.a2(lightState);
            }
        }
        Pc();
    }
}
