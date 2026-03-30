package com.tplink.libbaseui.base.view.colorbulb;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import rz.e;
import rz.f;
import rz.g;
import rz.h;

/* JADX INFO: loaded from: classes6.dex */
public class EditAutoDialog extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f64327d = AutoLightBean.MODE_LIGHT_COMPENSATE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f64328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f64329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f64330g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f64331i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f64332k;

    public interface a {
        void c9(String str);
    }

    public static EditAutoDialog Tc(String str) {
        EditAutoDialog editAutoDialog = new EditAutoDialog();
        Bundle bundle = new Bundle();
        bundle.putString("light_mode", str);
        editAutoDialog.setArguments(bundle);
        return editAutoDialog;
    }

    private void Uc() {
        a aVar = this.f64332k;
        if (aVar != null) {
            aVar.c9(this.f64327d);
        }
        Pc();
    }

    private void Wc() {
        if (AutoLightBean.MODE_LIGHT_COMPENSATE.equals(this.f64327d)) {
            this.f64330g.setBackground(getResources().getDrawable(e.bg_item_light_auto_selected));
            this.f64328e.setImageResource(h.light_compensate);
            this.f64331i.setBackground(getResources().getDrawable(e.bg_item_light_auto));
            this.f64329f.setImageResource(h.light_track_selected);
            return;
        }
        this.f64330g.setBackground(getResources().getDrawable(e.bg_item_light_auto));
        this.f64328e.setImageResource(h.light_compensate_selected);
        this.f64331i.setBackground(getResources().getDrawable(e.bg_item_light_auto_selected));
        this.f64329f.setImageResource(h.light_track);
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f64327d = arguments.getString("light_mode", AutoLightBean.MODE_LIGHT_COMPENSATE);
        }
        this.f64330g = view.findViewById(f.ll_light_compensate);
        this.f64331i = view.findViewById(f.ll_light_track);
        this.f64328e = (ImageView) view.findViewById(f.iv_light_compensate);
        this.f64329f = (ImageView) view.findViewById(f.iv_light_track);
        this.f64330g.setOnClickListener(this);
        this.f64331i.setOnClickListener(this);
        view.findViewById(f.iv_close).setOnClickListener(this);
        Wc();
    }

    public void Vc(a aVar) {
        this.f64332k = aVar;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return g.dialog_edit_bulb_auto;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == f.ll_light_compensate) {
            this.f64327d = AutoLightBean.MODE_LIGHT_COMPENSATE;
            Wc();
            Uc();
        } else if (id2 == f.ll_light_track) {
            this.f64327d = AutoLightBean.MODE_LIGHT_TRACK;
            Wc();
            Uc();
        } else if (id2 == f.iv_close) {
            Pc();
        }
    }
}
