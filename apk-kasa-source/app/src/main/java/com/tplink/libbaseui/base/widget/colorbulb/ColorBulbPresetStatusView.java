package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.libbaseui.base.utils.b;
import com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog;
import com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import java.util.ArrayList;
import java.util.List;
import rz.d;
import rz.f;
import rz.g;
import rz.i;

/* JADX INFO: loaded from: classes6.dex */
public class ColorBulbPresetStatusView extends LinearLayout implements View.OnClickListener, EditAutoDialog.a, EditColorBulbPresetDialog.b {
    private boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f64910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorPointView f64911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f64912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f64913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f64914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f64915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorPointView f64916g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f64917i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<LightStateBean> f64918k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<Integer> f64919o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LinearLayout.LayoutParams f64920p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private FragmentManager f64921q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private EditColorBulbPresetDialog f64922r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private EditAutoDialog f64923s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f64924v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private DesiredStatesBean f64925w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f64926x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private a f64927y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f64928z;

    public interface a {
        void W();

        void Y1();
    }

    public ColorBulbPresetStatusView(Context context) {
        this(context, null);
    }

    private void b() {
        this.f64916g.setSelectedStatus(false);
        int childCount = this.f64910a.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.f64910a.getChildAt(i11);
            if (childAt instanceof ColorPointView) {
                ((ColorPointView) childAt).setSelectedStatus(false);
            }
        }
    }

    private void c() {
        if (this.f64925w == null) {
            DesiredStatesBean desiredStatesBean = new DesiredStatesBean();
            this.f64925w = desiredStatesBean;
            desiredStatesBean.setBrightness(100);
            this.f64925w.setColorTemp(2700);
            this.f64925w.setOn(true);
        }
    }

    private boolean d(LightStateBean lightStateBean) {
        DesiredStatesBean desiredStatesBean = this.f64925w;
        return desiredStatesBean != null && lightStateBean != null && !desiredStatesBean.isAuto() && lightStateBean.getColorTemp() == this.f64925w.getColorTemp() && lightStateBean.getBrightness() == this.f64925w.getBrightness() && lightStateBean.getHue() == this.f64925w.getHue() && lightStateBean.getSaturation() == this.f64925w.getSaturation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        if (this.f64925w.isAuto()) {
            g();
        } else {
            h(new LightStateBean(this.f64925w.getHue(), this.f64925w.getSaturation(), this.f64925w.getColorTemp(), this.f64925w.getBrightness()));
        }
    }

    private void g() {
        FragmentManager fragmentManager = this.f64921q;
        if (fragmentManager == null || fragmentManager.findFragmentByTag("EditAutoDialog") != null) {
            return;
        }
        EditAutoDialog editAutoDialogTc = EditAutoDialog.Tc(this.f64924v);
        this.f64923s = editAutoDialogTc;
        editAutoDialogTc.show(this.f64921q, "EditAutoDialog");
        this.f64923s.Vc(this);
    }

    private void h(LightStateBean lightStateBean) {
        FragmentManager fragmentManager = this.f64921q;
        if (fragmentManager == null || fragmentManager.findFragmentByTag("EditColorBulbPresetDialog") != null) {
            return;
        }
        int[] iArrG = b.g(TPIoTClientManager.W0(this.f64928z));
        if (b.i(iArrG)) {
            this.f64922r = EditColorBulbPresetDialog.Uc(lightStateBean, getContext().getString(i.light_setting), iArrG[0], iArrG[1]);
        } else {
            this.f64922r = EditColorBulbPresetDialog.Vc(lightStateBean, getContext().getString(i.light_setting), this.A);
        }
        this.f64922r.Zc(this);
        this.f64922r.show(this.f64921q, "EditColorBulbPresetDialog");
    }

    private void j(DesiredStatesBean desiredStatesBean) {
        c();
        if (desiredStatesBean == null || !desiredStatesBean.isOn()) {
            return;
        }
        this.f64925w.setOn(true);
        this.f64925w.setColorTemp(desiredStatesBean.getColorTemp());
        this.f64925w.setHue(desiredStatesBean.getHue());
        this.f64925w.setSaturation(desiredStatesBean.getSaturation());
        this.f64925w.setBrightness(desiredStatesBean.getBrightness());
        this.f64925w.setAuto(desiredStatesBean.isAuto());
        this.f64925w.setAutoMode(desiredStatesBean.getAutoMode());
        a aVar = this.f64927y;
        if (aVar != null) {
            aVar.Y1();
        }
    }

    private void k(String str) {
        c();
        i(str);
        this.f64925w.setAuto(true);
        this.f64925w.setAutoMode(str);
        this.f64925w.setColorTemp(0);
        this.f64925w.setHue(0);
        this.f64925w.setSaturation(0);
        this.f64925w.setBrightness(0);
        a aVar = this.f64927y;
        if (aVar != null) {
            aVar.Y1();
        }
    }

    private void l(LightStateBean lightStateBean) {
        c();
        if (lightStateBean != null) {
            this.f64925w.setAuto(false);
            this.f64925w.setAutoMode(null);
            this.f64925w.setColorTemp(lightStateBean.getColorTemp());
            this.f64925w.setHue(lightStateBean.getHue());
            this.f64925w.setSaturation(lightStateBean.getSaturation());
            this.f64925w.setBrightness(lightStateBean.getBrightness());
            a aVar = this.f64927y;
            if (aVar != null) {
                aVar.Y1();
            }
        }
    }

    private void m() {
        int iJ;
        if (this.f64925w.isAuto()) {
            this.f64912c.setVisibility(0);
            this.f64915f.setVisibility(8);
            this.f64912c.setText(TextUtils.equals(this.f64924v, AutoLightBean.MODE_LIGHT_TRACK) ? i.light_track : i.light_compensate);
            return;
        }
        this.f64912c.setVisibility(8);
        this.f64915f.setVisibility(0);
        this.f64913d.setVisibility(0);
        if (this.f64925w.getColorTemp() == 0) {
            iJ = Color.HSVToColor(new float[]{(float) (((double) this.f64925w.getHue()) * 1.0d), (float) ((((double) this.f64925w.getSaturation()) * 1.0d) / 100.0d), 1.0f});
        } else if (CollectionUtils.isEmpty(this.f64919o)) {
            iJ = b.j(this.f64928z, this.f64925w.getColorTemp());
        } else {
            iJ = b.j(this.f64928z, this.f64925w.getColorTemp());
            for (int i11 = 0; i11 < this.f64918k.size(); i11++) {
                LightStateBean lightStateBean = this.f64918k.get(i11);
                if (this.f64925w.getHue() == lightStateBean.getHue() && this.f64925w.getBrightness() == lightStateBean.getBrightness() && this.f64925w.getSaturation() == lightStateBean.getSaturation() && this.f64925w.getColorTemp() == lightStateBean.getColorTemp()) {
                    iJ = this.f64919o.get(i11).intValue();
                }
            }
        }
        this.f64911b.setInnerCircleColor(iJ);
        String str = String.format("%d%%%s", Integer.valueOf(this.f64925w.getBrightness()), b.e(this.f64925w.getColorTemp()));
        if (n00.a.d(getContext())) {
            str = String.format("%d%%%s", Integer.valueOf(this.f64925w.getBrightness()), b.f(this.f64925w.getColorTemp()));
        }
        this.f64913d.setText(str);
    }

    private void setInnerDesiredStateForPreset(DesiredStatesBean desiredStatesBean) {
        b();
        if (desiredStatesBean.isAuto()) {
            this.f64916g.setSelectedStatus(true);
            i(desiredStatesBean.getAutoMode());
            return;
        }
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= this.f64918k.size()) {
                i11 = 0;
                break;
            }
            LightStateBean lightStateBean = this.f64918k.get(i11);
            if (desiredStatesBean.getColorTemp() == lightStateBean.getColorTemp() && desiredStatesBean.getHue() == lightStateBean.getHue() && desiredStatesBean.getSaturation() == lightStateBean.getSaturation() && desiredStatesBean.getBrightness() == lightStateBean.getBrightness()) {
                z11 = true;
                break;
            }
            i11++;
        }
        if (!z11 || i11 >= this.f64910a.getChildCount()) {
            return;
        }
        View childAt = this.f64910a.getChildAt(i11);
        if (childAt instanceof ColorPointView) {
            ((ColorPointView) childAt).setSelectedStatus(true);
        }
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog.b
    public void a2(LightStateBean lightStateBean) {
        l(lightStateBean);
        setInnerDesiredStateForPreset(this.f64925w);
        m();
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog.a
    public void c9(String str) {
        k(str);
        setInnerDesiredStateForPreset(this.f64925w);
        m();
    }

    public void f() {
        b();
        this.f64916g.setSelectedStatus(true);
        k(this.f64924v);
        m();
    }

    public DesiredStatesBean getDesireStates() {
        DesiredStatesBean desiredStatesBean = new DesiredStatesBean();
        if (this.f64925w.isAuto()) {
            desiredStatesBean.setAuto(true);
            desiredStatesBean.setAutoMode(this.f64924v);
        } else {
            c();
            DesiredStatesBean desiredStatesBean2 = this.f64925w;
            if (desiredStatesBean2 != null) {
                desiredStatesBean.setColorTemp(desiredStatesBean2.getColorTemp());
                desiredStatesBean.setHue(this.f64925w.getHue());
                desiredStatesBean.setSaturation(this.f64925w.getSaturation());
                desiredStatesBean.setBrightness(this.f64925w.getBrightness());
            }
        }
        desiredStatesBean.setOn(true);
        return desiredStatesBean;
    }

    public TextView getHeaderTextView() {
        return this.f64914e;
    }

    public void i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f64924v = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        int i11 = f.item_auto;
        if (id2 == i11) {
            a aVar = this.f64927y;
            if (aVar != null) {
                aVar.W();
                return;
            }
            return;
        }
        if (view instanceof ColorPointView) {
            b();
            ((ColorPointView) view).setSelectedStatus(true);
            if (view.getId() == i11) {
                k(this.f64924v);
                m();
                return;
            }
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (iIntValue < 0 || iIntValue >= this.f64918k.size()) {
                return;
            }
            l(this.f64918k.get(iIntValue));
            m();
        }
    }

    public void setAutoViewVisible(boolean z11) {
        this.f64916g.setVisibility(z11 ? 0 : 8);
    }

    public void setDesiredStates(DesiredStatesBean desiredStatesBean) {
        j(desiredStatesBean);
        setInnerDesiredStateForPreset(this.f64925w);
        m();
    }

    public void setDeviceIdMD5(String str) {
        this.f64928z = str;
    }

    public void setEnable(boolean z11) {
        if (this.f64926x != z11) {
            this.f64926x = z11;
            this.f64916g.setEnabled(z11);
            for (int i11 = 0; i11 < this.f64910a.getChildCount(); i11++) {
                View childAt = this.f64910a.getChildAt(i11);
                if (childAt instanceof ColorPointView) {
                    childAt.setEnabled(z11);
                }
            }
            this.f64917i.setEnabled(z11);
        }
    }

    public void setFragmentManager(FragmentManager fragmentManager) {
        this.f64921q = fragmentManager;
    }

    public void setOnPresetStatusListener(a aVar) {
        this.f64927y = aVar;
    }

    public void setPresetList(List<LightStateBean> list) {
        this.f64910a.removeAllViews();
        this.f64918k.clear();
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f64918k.addAll(list);
        boolean z11 = false;
        for (int i11 = 0; i11 < list.size(); i11++) {
            LightStateBean lightStateBean = list.get(i11);
            ColorPointView colorPointView = new ColorPointView(getContext(), og0.b.a(getContext(), 48.0d), getResources().getColor(d.common_iot_main_blue), lightStateBean.getColorTemp() == 0 ? b.c(lightStateBean.getColorTemp(), lightStateBean.getHue(), lightStateBean.getSaturation()) : b.j(this.f64928z, lightStateBean.getColorTemp()));
            if (!z11 && d(lightStateBean)) {
                z11 = true;
                colorPointView.setSelectedStatus(true);
            }
            colorPointView.setOnClickListener(this);
            colorPointView.setTag(Integer.valueOf(i11));
            colorPointView.setEnabled(this.f64926x);
            this.f64920p.leftMargin = og0.b.a(getContext(), 10.0d);
            this.f64910a.addView(colorPointView, this.f64920p);
        }
    }

    public void setShowColorTemperature(boolean z11) {
        this.A = z11;
    }

    public ColorBulbPresetStatusView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorBulbPresetStatusView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64918k = new ArrayList();
        this.f64919o = new ArrayList();
        this.f64924v = AutoLightBean.MODE_LIGHT_TRACK;
        this.f64926x = true;
        this.f64928z = "";
        this.A = true;
        LayoutInflater.from(context).inflate(g.view_color_bulb_preset_status, (ViewGroup) this, true);
        this.f64916g = (ColorPointView) findViewById(f.item_auto);
        this.f64910a = (LinearLayout) findViewById(f.ll_presets);
        this.f64912c = (TextView) findViewById(f.tv_auto_mode);
        this.f64911b = (ColorPointView) findViewById(f.color_point_view);
        this.f64913d = (TextView) findViewById(f.tv_brightness);
        this.f64915f = findViewById(f.ll_bulb_status_info);
        this.f64917i = findViewById(f.rl_status);
        this.f64914e = (TextView) findViewById(f.tv_header);
        this.f64920p = new LinearLayout.LayoutParams(-2, -2);
        this.f64916g.setOnClickListener(this);
        c();
        this.f64917i.setOnClickListener(new View.OnClickListener() { // from class: s00.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f88527a.e(view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog.b
    public void s9(LightStateBean lightStateBean) {
    }

    public void setPresetList(List<LightStateBean> list, List<Integer> list2) {
        this.f64910a.removeAllViews();
        this.f64918k.clear();
        this.f64919o.clear();
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f64918k.addAll(list);
        this.f64919o.addAll(list2);
        boolean z11 = false;
        for (int i11 = 0; i11 < list.size(); i11++) {
            LightStateBean lightStateBean = list.get(i11);
            ColorPointView colorPointView = new ColorPointView(getContext(), og0.b.a(getContext(), 48.0d), getResources().getColor(d.common_iot_main_blue), list2.get(i11).intValue());
            if (!z11 && d(lightStateBean)) {
                z11 = true;
                colorPointView.setSelectedStatus(true);
            }
            colorPointView.setOnClickListener(this);
            colorPointView.setTag(Integer.valueOf(i11));
            colorPointView.setEnabled(this.f64926x);
            this.f64920p.leftMargin = og0.b.a(getContext(), 10.0d);
            this.f64910a.addView(colorPointView, this.f64920p);
        }
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog.b
    public void U0(int i11, LightStateBean lightStateBean) {
    }
}
