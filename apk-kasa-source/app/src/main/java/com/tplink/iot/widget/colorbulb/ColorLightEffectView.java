package com.tplink.iot.widget.colorbulb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.widget.ColorLightEffectAdapter;
import com.tplink.iot.widget.dialog.LightEffectColorEditDialog;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ColorLightEffectView extends LinearLayout implements ColorLightEffectAdapter.c, LightEffectColorEditDialog.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerView f63258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<LightStateBean> f63259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorLightEffectAdapter f63260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FragmentManager f63261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LightEffectColorEditDialog f63262e;

    public ColorLightEffectView(Context context) {
        this(context, null);
    }

    private void b(boolean z11, int i11, LightStateBean lightStateBean) {
        if (this.f63261d != null) {
            LightEffectColorEditDialog lightEffectColorEditDialog = this.f63262e;
            if (lightEffectColorEditDialog == null || !lightEffectColorEditDialog.isVisible()) {
                LightEffectColorEditDialog lightEffectColorEditDialogTc = LightEffectColorEditDialog.Tc(!z11, i11, lightStateBean);
                this.f63262e = lightEffectColorEditDialogTc;
                lightEffectColorEditDialogTc.Uc(this);
                this.f63262e.show(this.f63261d, (String) null);
            }
        }
    }

    @Override // com.tplink.iot.widget.dialog.LightEffectColorEditDialog.a
    public void U0(int i11, LightStateBean lightStateBean) {
        if (i11 < this.f63259b.size()) {
            LightStateBean lightStateBean2 = this.f63259b.get(i11);
            lightStateBean2.setColorTemp(lightStateBean.getColorTemp());
            lightStateBean2.setHue(lightStateBean.getHue());
            lightStateBean2.setSaturation(lightStateBean.getSaturation());
            this.f63260c.notifyDataSetChanged();
        }
    }

    @Override // com.tplink.iot.adapter.widget.ColorLightEffectAdapter.c
    public void a(int i11, boolean z11) {
        if (z11) {
            b(true, 0, null);
        } else {
            b(false, i11, this.f63259b.get(i11));
        }
    }

    @Override // com.tplink.iot.widget.dialog.LightEffectColorEditDialog.a
    public void a2(LightStateBean lightStateBean) {
        this.f63259b.add(lightStateBean);
        this.f63260c.notifyDataSetChanged();
    }

    @Override // com.tplink.iot.widget.dialog.LightEffectColorEditDialog.a
    public void b2(int i11) {
        if (i11 < this.f63259b.size()) {
            this.f63259b.remove(i11);
            this.f63260c.notifyDataSetChanged();
        }
    }

    public List<LightStateBean> getColorStatusList() {
        return this.f63259b;
    }

    public void setFragmentManager(FragmentManager fragmentManager) {
        this.f63261d = fragmentManager;
    }

    public void setLightEffectList(List<LightStateBean> list) {
        if (list != null) {
            this.f63259b.clear();
            this.f63259b.addAll(list);
            this.f63260c.notifyDataSetChanged();
        }
    }

    public ColorLightEffectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorLightEffectView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63259b = new ArrayList();
        LayoutInflater.from(context).inflate(R.layout.view_color_light_effect_view, (ViewGroup) this, true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.f63258a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        ColorLightEffectAdapter colorLightEffectAdapter = new ColorLightEffectAdapter(context, this.f63259b);
        this.f63260c = colorLightEffectAdapter;
        colorLightEffectAdapter.p(this);
        this.f63258a.setAdapter(this.f63260c);
    }
}
