package com.tplink.iot.widget.colorbulb;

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
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentManager;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.b;
import com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog;
import com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPointView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SmartColorBulbPresetStatusView extends LinearLayout implements View.OnClickListener, EditAutoDialog.a, EditColorBulbPresetDialog.b {
    private int A;
    private String B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f63279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorPointView f63280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f63281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f63282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f63283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorPointView f63284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f63285g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<LightStateBean> f63286i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LinearLayout.LayoutParams f63287k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private FragmentManager f63288o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private EditColorBulbPresetDialog f63289p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private EditAutoDialog f63290q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f63291r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List<String> f63292s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DesiredStatesBean f63293v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f63294w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f63295x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f63296y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f63297z;

    public interface a {
        void W();

        void Y1();
    }

    public SmartColorBulbPresetStatusView(Context context) {
        this(context, null);
    }

    private void b() {
        this.f63284f.setSelectedStatus(false);
        int childCount = this.f63279a.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.f63279a.getChildAt(i11);
            if (childAt instanceof ColorPointView) {
                ((ColorPointView) childAt).setSelectedStatus(false);
            }
        }
    }

    private void c() {
        if (this.f63293v == null) {
            DesiredStatesBean desiredStatesBean = new DesiredStatesBean();
            this.f63293v = desiredStatesBean;
            desiredStatesBean.setBrightness(100);
            this.f63293v.setColorTemp(2700);
            this.f63293v.setOn(true);
        }
    }

    private boolean d(LightStateBean lightStateBean) {
        DesiredStatesBean desiredStatesBean = this.f63293v;
        return desiredStatesBean != null && lightStateBean != null && !desiredStatesBean.isAuto() && lightStateBean.getColorTemp() == this.f63293v.getColorTemp() && lightStateBean.getBrightness() == this.f63293v.getBrightness() && lightStateBean.getHue() == this.f63293v.getHue() && lightStateBean.getSaturation() == this.f63293v.getSaturation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        if (!this.f63293v.isAuto()) {
            h(new LightStateBean(this.f63293v.getHue(), this.f63293v.getSaturation(), this.f63293v.getColorTemp(), this.f63293v.getBrightness()));
        } else if (this.f63296y) {
            g();
        }
    }

    private void g() {
        FragmentManager fragmentManager = this.f63288o;
        if (fragmentManager == null || fragmentManager.findFragmentByTag("EditAutoDialog") != null) {
            return;
        }
        EditAutoDialog editAutoDialogTc = EditAutoDialog.Tc(this.f63291r);
        this.f63290q = editAutoDialogTc;
        editAutoDialogTc.show(this.f63288o, "EditAutoDialog");
        this.f63290q.Vc(this);
    }

    @StringRes
    private int getAutoModeTextId() {
        return TextUtils.equals(this.f63291r, AutoLightBean.MODE_LIGHT_TRACK) ? R.string.light_track : TextUtils.equals(this.f63291r, AutoLightBean.MODE_LIGHT_COMPENSATE) ? R.string.light_compensate : TextUtils.equals(this.f63291r, "circadian") ? R.string.bulb_circadian_mode : R.string.light_track;
    }

    private void h(LightStateBean lightStateBean) {
        FragmentManager fragmentManager = this.f63288o;
        if (fragmentManager == null || fragmentManager.findFragmentByTag("EditColorBulbPresetDialog") != null) {
            return;
        }
        EditColorBulbPresetDialog editColorBulbPresetDialogUc = EditColorBulbPresetDialog.Uc(lightStateBean, getContext().getString(R.string.light_setting), this.f63297z, this.A);
        this.f63289p = editColorBulbPresetDialogUc;
        editColorBulbPresetDialogUc.Zc(this);
        this.f63289p.show(this.f63288o, "EditColorBulbPresetDialog");
    }

    private void j(DesiredStatesBean desiredStatesBean) {
        c();
        if (desiredStatesBean == null || !desiredStatesBean.isOn()) {
            return;
        }
        this.f63293v.setOn(true);
        this.f63293v.setColorTemp(desiredStatesBean.getColorTemp());
        this.f63293v.setHue(desiredStatesBean.getHue());
        this.f63293v.setSaturation(desiredStatesBean.getSaturation());
        this.f63293v.setBrightness(desiredStatesBean.getBrightness());
        this.f63293v.setAuto(desiredStatesBean.isAuto());
        this.f63293v.setAutoMode(desiredStatesBean.getAutoMode());
        a aVar = this.f63295x;
        if (aVar != null) {
            aVar.Y1();
        }
    }

    private void k(String str) {
        c();
        i(str);
        this.f63293v.setAuto(true);
        this.f63293v.setAutoMode(str);
        this.f63293v.setColorTemp(0);
        this.f63293v.setHue(0);
        this.f63293v.setSaturation(0);
        this.f63293v.setBrightness(0);
        a aVar = this.f63295x;
        if (aVar != null) {
            aVar.Y1();
        }
    }

    private void l(LightStateBean lightStateBean) {
        c();
        if (lightStateBean != null) {
            this.f63293v.setAuto(false);
            this.f63293v.setAutoMode(null);
            this.f63293v.setColorTemp(lightStateBean.getColorTemp());
            this.f63293v.setHue(lightStateBean.getHue());
            this.f63293v.setSaturation(lightStateBean.getSaturation());
            this.f63293v.setBrightness(lightStateBean.getBrightness());
            a aVar = this.f63295x;
            if (aVar != null) {
                aVar.Y1();
            }
        }
    }

    private void m() {
        if (this.f63293v.isAuto()) {
            this.f63281c.setVisibility(0);
            this.f63283e.setVisibility(8);
            this.f63281c.setText(getAutoModeTextId());
            return;
        }
        this.f63281c.setVisibility(8);
        this.f63283e.setVisibility(0);
        this.f63282d.setVisibility(0);
        this.f63280b.setInnerCircleColor(this.f63293v.getColorTemp() == 0 ? Color.HSVToColor(new float[]{(float) (((double) this.f63293v.getHue()) * 1.0d), (float) ((((double) this.f63293v.getSaturation()) * 1.0d) / 100.0d), 1.0f}) : -1);
        this.f63282d.setText(this.f63293v.getBrightness() + "%" + b.e(this.f63293v.getColorTemp()));
    }

    private void setInnerDesiredStateForPreset(DesiredStatesBean desiredStatesBean) {
        b();
        if (desiredStatesBean.isAuto()) {
            this.f63284f.setSelectedStatus(true);
            i(desiredStatesBean.getAutoMode());
            return;
        }
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= this.f63286i.size()) {
                i11 = 0;
                break;
            }
            LightStateBean lightStateBean = this.f63286i.get(i11);
            if (desiredStatesBean.getColorTemp() == lightStateBean.getColorTemp() && desiredStatesBean.getHue() == lightStateBean.getHue() && desiredStatesBean.getSaturation() == lightStateBean.getSaturation() && desiredStatesBean.getBrightness() == lightStateBean.getBrightness()) {
                z11 = true;
                break;
            }
            i11++;
        }
        if (!z11 || i11 >= this.f63279a.getChildCount()) {
            return;
        }
        View childAt = this.f63279a.getChildAt(i11);
        if (childAt instanceof ColorPointView) {
            ((ColorPointView) childAt).setSelectedStatus(true);
        }
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog.b
    public void a2(LightStateBean lightStateBean) {
        l(lightStateBean);
        setInnerDesiredStateForPreset(this.f63293v);
        m();
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog.a
    public void c9(String str) {
        k(str);
        setInnerDesiredStateForPreset(this.f63293v);
        m();
    }

    public void f() {
        b();
        this.f63284f.setSelectedStatus(true);
        if (!this.f63296y) {
            this.f63291r = this.f63292s.get(0);
        }
        k(this.f63291r);
        m();
    }

    public DesiredStatesBean getDesireStates() {
        DesiredStatesBean desiredStatesBean = new DesiredStatesBean();
        if (this.f63293v.isAuto()) {
            desiredStatesBean.setAuto(true);
            desiredStatesBean.setAutoMode(this.f63291r);
        } else {
            c();
            DesiredStatesBean desiredStatesBean2 = this.f63293v;
            if (desiredStatesBean2 != null) {
                desiredStatesBean.setColorTemp(desiredStatesBean2.getColorTemp());
                desiredStatesBean.setHue(this.f63293v.getHue());
                desiredStatesBean.setSaturation(this.f63293v.getSaturation());
                desiredStatesBean.setBrightness(this.f63293v.getBrightness());
            }
        }
        desiredStatesBean.setOn(true);
        return desiredStatesBean;
    }

    public void i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f63291r = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.item_auto) {
            a aVar = this.f63295x;
            if (aVar != null) {
                aVar.W();
                return;
            }
            return;
        }
        if (view instanceof ColorPointView) {
            b();
            ((ColorPointView) view).setSelectedStatus(true);
            if (view.getId() == R.id.item_auto) {
                k(this.f63291r);
                m();
                return;
            }
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (iIntValue < 0 || iIntValue >= this.f63286i.size()) {
                return;
            }
            l(this.f63286i.get(iIntValue));
            m();
        }
    }

    public void setAutoViewVisible(boolean z11) {
        this.f63284f.setVisibility(z11 ? 0 : 8);
    }

    public void setCanEditAuto(boolean z11) {
        this.f63296y = z11;
    }

    public void setColorTempRange(@Nullable int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        if (iArr.length != 1) {
            setColorTempRange(iArr[0], iArr[1]);
        } else {
            int i11 = iArr[0];
            setColorTempRange(i11, i11);
        }
    }

    public void setDesiredStates(DesiredStatesBean desiredStatesBean) {
        j(desiredStatesBean);
        setInnerDesiredStateForPreset(this.f63293v);
        m();
    }

    public void setDeviceIdMD5(String str) {
        this.B = str;
    }

    public void setEnable(boolean z11) {
        if (this.f63294w != z11) {
            this.f63294w = z11;
            this.f63284f.setEnabled(z11);
            for (int i11 = 0; i11 < this.f63279a.getChildCount(); i11++) {
                View childAt = this.f63279a.getChildAt(i11);
                if (childAt instanceof ColorPointView) {
                    childAt.setEnabled(z11);
                }
            }
            this.f63285g.setEnabled(z11);
        }
    }

    public void setFragmentManager(FragmentManager fragmentManager) {
        this.f63288o = fragmentManager;
    }

    public void setOnPresetStatusListener(a aVar) {
        this.f63295x = aVar;
    }

    public void setPresetList(List<LightStateBean> list) {
        this.f63279a.removeAllViews();
        this.f63286i.clear();
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f63286i.addAll(list);
        boolean z11 = false;
        for (int i11 = 0; i11 < list.size(); i11++) {
            LightStateBean lightStateBean = list.get(i11);
            ColorPointView colorPointView = new ColorPointView(getContext(), og0.b.a(getContext(), 48.0d), getResources().getColor(R.color.common_iot_main_blue), b.c(lightStateBean.getColorTemp(), lightStateBean.getHue(), lightStateBean.getSaturation()));
            if (!z11 && d(lightStateBean)) {
                z11 = true;
                colorPointView.setSelectedStatus(true);
            }
            colorPointView.setOnClickListener(this);
            colorPointView.setTag(Integer.valueOf(i11));
            colorPointView.setEnabled(this.f63294w);
            this.f63287k.leftMargin = og0.b.a(getContext(), 10.0d);
            this.f63279a.addView(colorPointView, this.f63287k);
        }
    }

    public void setSupportAutoModes(@Nullable List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f63292s.clear();
        this.f63292s.addAll(list);
    }

    public SmartColorBulbPresetStatusView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartColorBulbPresetStatusView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f63286i = new ArrayList();
        this.f63291r = "";
        this.f63292s = new ArrayList(Arrays.asList(AutoLightBean.MODE_LIGHT_TRACK, AutoLightBean.MODE_LIGHT_COMPENSATE));
        this.f63294w = true;
        this.f63296y = false;
        this.f63297z = -1;
        this.A = -1;
        this.B = "";
        LayoutInflater.from(context).inflate(R.layout.view_smart_color_bulb_preset_status, (ViewGroup) this, true);
        this.f63284f = (ColorPointView) findViewById(R.id.item_auto);
        this.f63279a = (LinearLayout) findViewById(R.id.ll_presets);
        this.f63281c = (TextView) findViewById(R.id.tv_auto_mode);
        this.f63280b = (ColorPointView) findViewById(R.id.color_point_view);
        this.f63282d = (TextView) findViewById(R.id.tv_brightness);
        this.f63283e = findViewById(R.id.ll_bulb_status_info);
        this.f63285g = findViewById(R.id.rl_status);
        this.f63287k = new LinearLayout.LayoutParams(-2, -2);
        this.f63284f.setOnClickListener(this);
        c();
        this.f63285g.setOnClickListener(new View.OnClickListener() { // from class: jz.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80347a.e(view);
            }
        });
    }

    public void setColorTempRange(int i11, int i12) {
        this.f63297z = i11;
        this.A = i12;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog.b
    public void s9(LightStateBean lightStateBean) {
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog.b
    public void U0(int i11, LightStateBean lightStateBean) {
    }
}
