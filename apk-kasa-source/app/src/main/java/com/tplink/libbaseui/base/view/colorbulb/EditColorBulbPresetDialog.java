package com.tplink.libbaseui.base.view.colorbulb;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPresetEditWrapView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import rz.f;
import rz.g;

/* JADX INFO: loaded from: classes6.dex */
public class EditColorBulbPresetDialog extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f64333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f64334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f64335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorPresetEditWrapView f64336g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f64337i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f64339o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f64340p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private LightStateBean f64343s;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f64338k = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f64341q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f64342r = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f64344v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f64345w = true;

    class a implements ColorPresetEditWrapView.b {
        a() {
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorPresetEditWrapView.b
        public void a(LightStateBean lightStateBean) {
            if (EditColorBulbPresetDialog.this.f64337i != null) {
                EditColorBulbPresetDialog.this.f64337i.s9(lightStateBean);
            }
        }
    }

    public interface b {
        void U0(int i11, LightStateBean lightStateBean);

        void a2(LightStateBean lightStateBean);

        void s9(LightStateBean lightStateBean);
    }

    public static EditColorBulbPresetDialog Uc(LightStateBean lightStateBean, String str, int i11, int i12) {
        EditColorBulbPresetDialog editColorBulbPresetDialog = new EditColorBulbPresetDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("tag_edit_preset_info", lightStateBean);
        bundle.putString("tag_dialog_title", str);
        bundle.putInt("TAG_MIN_COLOR_TEMP_VALUE", i11);
        bundle.putInt("TAG_MAX_COLOR_TEMP_VALUE", i12);
        editColorBulbPresetDialog.setArguments(bundle);
        return editColorBulbPresetDialog;
    }

    public static EditColorBulbPresetDialog Vc(LightStateBean lightStateBean, String str, boolean z11) {
        EditColorBulbPresetDialog editColorBulbPresetDialog = new EditColorBulbPresetDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("tag_edit_preset_info", lightStateBean);
        bundle.putString("tag_dialog_title", str);
        bundle.putBoolean("tag_show_color_temperature", z11);
        editColorBulbPresetDialog.setArguments(bundle);
        return editColorBulbPresetDialog;
    }

    public static EditColorBulbPresetDialog Wc(boolean z11, int i11, LightStateBean lightStateBean) {
        EditColorBulbPresetDialog editColorBulbPresetDialog = new EditColorBulbPresetDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("tag_is_edit_mode", z11);
        bundle.putInt("tag_edit_preset_index", i11);
        bundle.putSerializable("tag_edit_preset_info", lightStateBean);
        editColorBulbPresetDialog.setArguments(bundle);
        return editColorBulbPresetDialog;
    }

    public static EditColorBulbPresetDialog Yc(boolean z11, int i11, LightStateBean lightStateBean, boolean z12, int i12, int i13) {
        EditColorBulbPresetDialog editColorBulbPresetDialog = new EditColorBulbPresetDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("tag_is_edit_mode", z11);
        bundle.putInt("tag_edit_preset_index", i11);
        bundle.putSerializable("tag_edit_preset_info", lightStateBean);
        bundle.putBoolean("TAG_NEED_HIDE_TITLE_SELECTOR_VIEW", z12);
        bundle.putInt("TAG_MIN_COLOR_TEMP_VALUE", i12);
        bundle.putInt("TAG_MAX_COLOR_TEMP_VALUE", i13);
        editColorBulbPresetDialog.setArguments(bundle);
        return editColorBulbPresetDialog;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        int i11;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f64338k = arguments.getBoolean("tag_is_edit_mode", false);
            this.f64343s = (LightStateBean) arguments.getSerializable("tag_edit_preset_info");
            this.f64339o = arguments.getString("tag_dialog_title");
            if (this.f64338k) {
                this.f64340p = arguments.getInt("tag_edit_preset_index", 0);
            }
            this.f64344v = arguments.getBoolean("TAG_NEED_HIDE_TITLE_SELECTOR_VIEW", false);
            if (arguments.containsKey("TAG_MIN_COLOR_TEMP_VALUE") && arguments.containsKey("TAG_MAX_COLOR_TEMP_VALUE")) {
                this.f64341q = arguments.getInt("TAG_MIN_COLOR_TEMP_VALUE", -1);
                this.f64342r = arguments.getInt("TAG_MAX_COLOR_TEMP_VALUE", -1);
            }
            if (arguments.containsKey("tag_show_color_temperature")) {
                this.f64345w = arguments.getBoolean("tag_show_color_temperature");
            }
        }
        this.f64333d = view.findViewById(f.ll_layout);
        this.f64336g = (ColorPresetEditWrapView) view.findViewById(f.color_preset_view);
        this.f64334e = (ImageView) view.findViewById(f.iv_close);
        this.f64335f = (ImageView) view.findViewById(f.iv_save);
        TextView textView = (TextView) view.findViewById(f.tv_dialog_title);
        if (!TextUtils.isEmpty(this.f64339o)) {
            textView.setText(this.f64339o);
        }
        this.f64334e.setOnClickListener(this);
        this.f64335f.setOnClickListener(this);
        this.f64336g.setOnSampleLightStateChangeCallback(new a());
        LightStateBean lightStateBean = this.f64343s;
        if (lightStateBean != null) {
            this.f64336g.setLightStates(lightStateBean);
        }
        this.f64336g.setIsHideTitleSelectorView(this.f64344v);
        int i12 = this.f64341q;
        if (i12 != -1 && (i11 = this.f64342r) != -1) {
            this.f64336g.setColorTempRange(i12, i11);
        }
        if (this.f64345w) {
            return;
        }
        this.f64336g.h();
    }

    public void Zc(b bVar) {
        this.f64337i = bVar;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return g.dialog_edit_color_bulb_preset;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == f.iv_close) {
            dismiss();
            return;
        }
        if (id2 == f.iv_save) {
            if (this.f64337i != null) {
                LightStateBean lightState = this.f64336g.getLightState();
                if (this.f64338k) {
                    this.f64337i.U0(this.f64340p, lightState);
                } else {
                    this.f64337i.a2(lightState);
                }
            }
            dismiss();
        }
    }
}
