package com.tplink.smarthome;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tplink.common.l;
import com.tplink.hellotp.model.LightState;
import com.tplink.hellotp.model.SmartBulb;
import com.tplink.hellotp.ui.ButtonPlus;
import com.tplink.hellotp.ui.ColorGradientView;
import com.tplink.hellotp.ui.NumberSeekBar;
import com.tplink.hellotp.ui.WhiteGradientView;
import com.tplink.hellotp.ui.d;
import com.tplink.hellotp.util.r;
import u7.f;
import u7.i;
import u7.j;
import zd0.c;

/* JADX INFO: loaded from: classes6.dex */
public class LBChooseLightStateActivity extends BaseActivity implements ColorGradientView.b, WhiteGradientView.b {
    private static final String M = "com.tplink.smarthome.LBChooseLightStateActivity";
    private View A;
    private RelativeLayout B;
    private View H;
    private View I;
    private boolean L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected c f71715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f71716g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f71717i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SmartBulb.ColorCapacity f71718k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LightState f71719o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f71720p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ButtonPlus f71721q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ButtonPlus f71722r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private WhiteGradientView f71723s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorGradientView f71724v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f71725w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private NumberSeekBar f71726x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Button f71727y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f71728z;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f71729a;

        static {
            int[] iArr = new int[SmartBulb.ColorCapacity.values().length];
            f71729a = iArr;
            try {
                iArr[SmartBulb.ColorCapacity.COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71729a[SmartBulb.ColorCapacity.VARIABLE_TEMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71729a[SmartBulb.ColorCapacity.DIMMABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void oh(boolean z11) {
        this.f71722r.setSelected(z11);
        this.f71721q.setSelected(!z11);
        this.f71724v.setVisibility(z11 ? 0 : 4);
        this.f71723s.setVisibility(z11 ? 4 : 0);
    }

    @Override // com.tplink.hellotp.ui.WhiteGradientView.b
    public void Xb(WhiteGradientView whiteGradientView, int i11, boolean z11) {
        this.L = false;
        this.f71724v.setDrawColorPicker(false);
        this.f71723s.setDrawColorPicker(true);
    }

    @Override // com.tplink.smarthome.BaseActivity
    public void handleClick(View view) {
        int id2 = view.getId();
        if (id2 == i.back_exit) {
            finish();
            return;
        }
        if (id2 == i.lb_choose_light_state_color_save_btn) {
            l.b(this, "Not Suport yet");
        } else if (id2 == i.lb_choose_light_state_bar_white) {
            oh(false);
        } else if (id2 == i.lb_choose_light_state_bar_color) {
            oh(true);
        }
    }

    public void initView() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        findViewById(i.back_exit).setOnClickListener(this);
        this.f71728z = (TextView) findViewById(i.lb_choose_light_state_title);
        this.f71720p = findViewById(i.lb_choose_light_state_bar);
        this.f71721q = (ButtonPlus) findViewById(i.lb_choose_light_state_bar_white);
        this.f71722r = (ButtonPlus) findViewById(i.lb_choose_light_state_bar_color);
        this.f71723s = (WhiteGradientView) findViewById(i.lb_choose_light_state_color_panel_white);
        this.f71724v = (ColorGradientView) findViewById(i.lb_choose_light_state_color_panel_color);
        this.f71725w = findViewById(i.lb_choose_light_state_color_panel_seperate);
        this.f71726x = (NumberSeekBar) findViewById(i.lb_choose_light_state_brightness_bar);
        this.f71727y = (Button) findViewById(i.lb_choose_light_state_color_save_btn);
        this.A = findViewById(i.lb_choose_light_state_bg);
        this.B = (RelativeLayout) findViewById(i.lb_choose_light_state_brightness_bar_panel);
        this.H = findViewById(i.lb_choose_light_state_brightness_bar_panel_seperate_top);
        this.I = findViewById(i.lb_choose_light_state_brightness_bar_panel_seperate_bottom);
        this.f71728z.setText(this.f71716g);
        int i11 = a.f71729a[this.f71718k.ordinal()];
        if (i11 == 1) {
            this.f71720p.setVisibility(0);
            oh(this.f71719o.isInColorState());
            this.L = this.f71719o.isInColorState();
            this.f71723s.g(d.a(true));
            if (this.L) {
                this.f71724v.setDrawColorPicker(true);
                this.f71723s.setDrawColorPicker(false);
                this.f71724v.setCurrentHueSaturation(this.f71719o.getHue(), this.f71719o.getSaturation());
            } else {
                this.f71724v.setDrawColorPicker(false);
                this.f71723s.setDrawColorPicker(true);
                this.f71723s.setCurrentColorTemp(this.f71719o.getColorTemp());
            }
            this.f71725w.setVisibility(0);
            this.A.setBackgroundResource(f.white);
            this.H.setVisibility(8);
            this.I.setVisibility(8);
        } else if (i11 == 2) {
            this.f71720p.setVisibility(8);
            this.f71723s.g(d.a(false));
            this.f71724v.setVisibility(8);
            this.f71723s.setVisibility(0);
            this.f71723s.setCurrentColorTemp(this.f71719o.getColorTemp());
            this.f71725w.setVisibility(0);
            this.A.setBackgroundResource(f.white);
            this.H.setVisibility(8);
            this.I.setVisibility(8);
        } else if (i11 != 3) {
            r.a(M, "initView capacity = " + this.f71718k);
            l.b(this, "Internal Error");
            finish();
        } else {
            this.f71725w.setVisibility(8);
            this.f71720p.setVisibility(8);
            this.f71724v.setVisibility(8);
            this.f71723s.setVisibility(8);
            this.A.setBackgroundResource(f.off_white);
            this.B.setBackgroundResource(f.white);
            this.H.setVisibility(0);
            this.I.setVisibility(0);
        }
        this.f71721q.setOnClickListener(this);
        this.f71722r.setOnClickListener(this);
        this.f71724v.setOnColorChangedListener(this);
        this.f71723s.setOnColorChangedListener(this);
        this.f71726x.setNumber(this.f71719o.getBrightness());
        this.f71726x.setActivated(true);
        this.f71727y.setOnClickListener(this);
        this.f71727y.setText(this.f71717i);
    }

    @Override // com.tplink.hellotp.ui.ColorGradientView.b
    public void oa(ColorGradientView colorGradientView, int i11, int i12, int i13, boolean z11) {
        this.L = true;
        this.f71724v.setDrawColorPicker(true);
        this.f71723s.setDrawColorPicker(false);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_lb_choose_light_state);
        this.f71715f = c.i();
        Bundle extras = getIntent().getExtras();
        this.f71716g = extras.getString("LBChooseLightStateActivity.EXTRA_TITLE");
        this.f71717i = extras.getString("LBChooseLightStateActivity.EXTRA_SAVE_BTN_TITLE");
        this.f71718k = (SmartBulb.ColorCapacity) extras.get("LBChooseLightStateActivity.EXTRA_CAPACITY");
        this.f71719o = (LightState) extras.getSerializable("LBChooseLightStateActivity.EXTRA_LIGHTSTATE");
        initView();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        fh("LBEditPresetActivity.TAG_PROGRESS_FRAGMENT");
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    protected LightState ph() {
        int i11 = a.f71729a[this.f71718k.ordinal()];
        if (i11 == 1) {
            return this.L ? new LightState("normal", 1, this.f71724v.getCurrentHue(), this.f71724v.getCurrentSaturation(), this.f71726x.getNumber(), 0) : new LightState("normal", 1, 0, 0, this.f71726x.getNumber(), this.f71723s.getCurrentColorTemp());
        }
        if (i11 == 2) {
            return new LightState("normal", 1, this.f71719o.getHue(), this.f71719o.getSaturation(), this.f71726x.getNumber(), this.f71723s.getCurrentColorTemp());
        }
        if (i11 == 3) {
            return new LightState("normal", 1, this.f71719o.getHue(), this.f71719o.getSaturation(), this.f71726x.getNumber(), this.f71719o.getColorTemp());
        }
        r.a(M, "initView capacity = " + this.f71718k);
        l.b(this, "Internal Error");
        return null;
    }
}
