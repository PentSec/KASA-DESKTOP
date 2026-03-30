package com.tplink.libbaseui.base.widget.businessview;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.common.ThingUsageDetail;
import com.tplink.libbaseui.base.utils.f;
import com.tplink.libtpmediastatistics.SSLClient;
import rz.g;
import rz.i;
import rz.k;

/* JADX INFO: loaded from: classes6.dex */
public class ThingUsageView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f64822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RadioGroup f64823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RadioButton f64824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RadioButton f64825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RadioButton f64826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f64827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f64828g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f64829i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f64830k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f64831o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Context f64832p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ThingUsage f64833q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f64834r;

    class a implements RadioGroup.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i11) {
            if (ThingUsageView.this.f64834r) {
                return;
            }
            ThingUsageView thingUsageView = ThingUsageView.this;
            thingUsageView.n(thingUsageView.f64833q, i11);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ThingUsageView.this.f64834r) {
                ThingUsageView thingUsageView = ThingUsageView.this;
                thingUsageView.f64831o = thingUsageView.k(thingUsageView.f64833q);
                ThingUsageView thingUsageView2 = ThingUsageView.this;
                thingUsageView2.p(thingUsageView2.f64833q);
                return;
            }
            ThingUsageView thingUsageView3 = ThingUsageView.this;
            thingUsageView3.f64831o = thingUsageView3.l(thingUsageView3.f64833q);
            ThingUsageView thingUsageView4 = ThingUsageView.this;
            thingUsageView4.n(thingUsageView4.f64833q, ThingUsageView.this.f64823b.getCheckedRadioButtonId());
        }
    }

    public ThingUsageView(Context context) {
        this(context, null);
    }

    private SpannableString i(int i11) {
        String string = this.f64832p.getString(i.power_unit);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f.b(i11));
        sb2.append(this.f64831o ? "\n" : SSLClient.WHITE_SPACE);
        sb2.append(string);
        SpannableString spannableString = new SpannableString(sb2.toString());
        spannableString.setSpan(new RelativeSizeSpan(0.7f), spannableString.length() - string.length(), spannableString.length(), 17);
        return spannableString;
    }

    private SpannableString j(int i11) {
        String string = this.f64832p.getString(i.time_h);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f.d(i11));
        sb2.append(this.f64831o ? "\n" : SSLClient.WHITE_SPACE);
        sb2.append(string);
        SpannableString spannableString = new SpannableString(sb2.toString());
        spannableString.setSpan(new RelativeSizeSpan(0.7f), spannableString.length() - string.length(), spannableString.length(), 17);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k(ThingUsage thingUsage) {
        if (thingUsage == null || thingUsage.getTimeUsage() == null) {
            return false;
        }
        ThingUsageDetail timeUsage = thingUsage.getTimeUsage();
        int today = timeUsage.getToday();
        int past7 = timeUsage.getPast7();
        int past30 = timeUsage.getPast30();
        String string = this.f64832p.getString(i.time_h);
        int iMax = Math.max(Math.max(today, past7), past30);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f.d(iMax));
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(string);
        return ((int) this.f64827f.getPaint().measureText(sb2.toString())) > this.f64827f.getWidth() && this.f64827f.getWidth() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(ThingUsage thingUsage) {
        if (thingUsage == null || thingUsage.getTimeUsage() == null || thingUsage.getPowerUsage() == null || thingUsage.getSavedUsage() == null) {
            return false;
        }
        String str = f.d(Math.max(thingUsage.getTimeUsage().getToday(), thingUsage.getTimeUsage().getPast30())) + SSLClient.WHITE_SPACE + this.f64832p.getString(i.time_h);
        String string = this.f64832p.getString(i.power_unit);
        int iMax = Math.max(thingUsage.getPowerUsage().getToday(), thingUsage.getPowerUsage().getPast30());
        int iMax2 = Math.max(thingUsage.getSavedUsage().getToday(), thingUsage.getSavedUsage().getPast30());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f.b(Math.max(iMax, iMax2)));
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(string);
        return Math.max((int) this.f64827f.getPaint().measureText(str), (int) this.f64827f.getPaint().measureText(sb2.toString())) > this.f64827f.getWidth() && this.f64827f.getWidth() > 0;
    }

    private void m(int i11) {
        this.f64824c.setTextSize(2, 14.0f);
        this.f64825d.setTextSize(2, 14.0f);
        this.f64826e.setTextSize(2, 14.0f);
        (i11 == rz.f.rb_today ? this.f64824c : i11 == rz.f.rb_past_7days ? this.f64825d : this.f64826e).setTextSize(2, 15.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(ThingUsage thingUsage, int i11) {
        m(i11);
        if (thingUsage == null) {
            this.f64827f.setText("--");
            this.f64828g.setText("--");
            this.f64829i.setText("--");
            return;
        }
        if (thingUsage.getTimeUsage() != null) {
            if (i11 == rz.f.rb_today) {
                this.f64827f.setText(j(thingUsage.getTimeUsage().getToday()));
            } else if (i11 == rz.f.rb_past_7days) {
                this.f64827f.setText(j(thingUsage.getTimeUsage().getPast7()));
            } else if (i11 == rz.f.rb_past_30days) {
                this.f64827f.setText(j(thingUsage.getTimeUsage().getPast30()));
            }
        }
        if (thingUsage.getPowerUsage() != null) {
            if (i11 == rz.f.rb_today) {
                this.f64828g.setText(i(thingUsage.getPowerUsage().getToday()));
            } else if (i11 == rz.f.rb_past_7days) {
                this.f64828g.setText(i(thingUsage.getPowerUsage().getPast7()));
            } else if (i11 == rz.f.rb_past_30days) {
                this.f64828g.setText(i(thingUsage.getPowerUsage().getPast30()));
            }
        }
        if (thingUsage.getSavedUsage() != null) {
            if (i11 == rz.f.rb_today) {
                this.f64829i.setText(i(thingUsage.getSavedUsage().getToday()));
            } else if (i11 == rz.f.rb_past_7days) {
                this.f64829i.setText(i(thingUsage.getSavedUsage().getPast7()));
            } else if (i11 == rz.f.rb_past_30days) {
                this.f64829i.setText(i(thingUsage.getSavedUsage().getPast30()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(ThingUsage thingUsage) {
        ThingUsageDetail timeUsage = thingUsage != null ? thingUsage.getTimeUsage() : null;
        if (timeUsage != null) {
            this.f64827f.setText(j(timeUsage.getToday()));
            this.f64828g.setText(j(timeUsage.getPast7()));
            this.f64829i.setText(j(timeUsage.getPast30()));
        } else {
            this.f64827f.setText(j(0));
            this.f64828g.setText(j(0));
            this.f64829i.setText(j(0));
        }
    }

    public void o(ThingUsage thingUsage) {
        this.f64833q = thingUsage;
        this.f64827f.post(new b());
    }

    public ThingUsageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ThingUsageView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64831o = false;
        this.f64834r = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.ThingUsageView, i11, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.f64834r = typedArrayObtainStyledAttributes.getBoolean(k.ThingUsageView_isRuntimeType, false);
        }
        LayoutInflater.from(context).inflate(g.view_device_usage_layout, (ViewGroup) this, true);
        this.f64832p = context;
        this.f64822a = findViewById(rz.f.ll_days);
        this.f64823b = (RadioGroup) findViewById(rz.f.rg_days);
        this.f64824c = (RadioButton) findViewById(rz.f.rb_today);
        this.f64825d = (RadioButton) findViewById(rz.f.rb_past_7days);
        this.f64826e = (RadioButton) findViewById(rz.f.rb_past_30days);
        this.f64827f = (TextView) findViewById(rz.f.tv_runtime);
        this.f64828g = (TextView) findViewById(rz.f.tv_power);
        this.f64829i = (TextView) findViewById(rz.f.tv_saved);
        this.f64830k = findViewById(rz.f.ll_usage_type);
        if (this.f64834r) {
            this.f64823b.setVisibility(8);
            this.f64822a.setVisibility(0);
            this.f64830k.setVisibility(8);
        } else {
            this.f64823b.setVisibility(0);
            this.f64822a.setVisibility(8);
            this.f64830k.setVisibility(0);
        }
        this.f64823b.setOnCheckedChangeListener(new a());
    }
}
