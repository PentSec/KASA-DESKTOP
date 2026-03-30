package com.tplink.hellotp.features.devicesettings.smartbulb_old;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.common.l;
import com.tplink.hellotp.model.LightPreferredState;
import com.tplink.hellotp.model.LightState;
import com.tplink.hellotp.model.SmartBulb;
import com.tplink.hellotp.ui.BulbPreferredStateView;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SBSelectDefaultStateActivity extends AbstractMvpActivity<h, g> implements AdapterView.OnItemClickListener, h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f17142k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SmartBulb f17143o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private zd0.c f17144p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ListView f17145q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f17146r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f17147s;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SBSelectDefaultStateActivity.this.finish();
        }
    }

    private class b extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f17149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LayoutInflater f17150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<LightPreferredStateUI> f17151c = new ArrayList();

        public b(Context context, LightState lightState) {
            if (SBSelectDefaultStateActivity.this.f17143o.isSupportCircadianMode()) {
                LightPreferredStateUI lightPreferredStateUI = SBSelectDefaultStateActivity.this.new LightPreferredStateUI();
                lightPreferredStateUI.mode = "circadian";
                lightPreferredStateUI.isCheck = lightState.isDefaultBehaviorCircadian();
                this.f17151c.add(lightPreferredStateUI);
            }
            LightPreferredStateUI lightPreferredStateUI2 = SBSelectDefaultStateActivity.this.new LightPreferredStateUI();
            lightPreferredStateUI2.mode = LightState.MODE_LAST_STATUS;
            lightPreferredStateUI2.isCheck = lightState.isDefaultBehaviorLastStatus();
            this.f17151c.add(lightPreferredStateUI2);
            Iterator<LightPreferredState> it = SBSelectDefaultStateActivity.this.f17143o.getLightPreferredState().iterator();
            while (it.hasNext()) {
                this.f17151c.add(SBSelectDefaultStateActivity.this.new LightPreferredStateUI(it.next(), lightState));
            }
            this.f17149a = context;
            this.f17150b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LightPreferredStateUI getItem(int i11) {
            return this.f17151c.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f17151c.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            View viewInflate;
            c cVar;
            if (view == null) {
                cVar = new c();
                viewInflate = this.f17150b.inflate(j.item_smartbulb_default_state, viewGroup, false);
                cVar.f17153a = (ImageView) viewInflate.findViewById(u7.i.item_smartbulb_default_state_circadian_icon);
                cVar.f17154b = (ImageView) viewInflate.findViewById(u7.i.item_smartbulb_default_state_laststate_icon);
                cVar.f17155c = (BulbPreferredStateView) viewInflate.findViewById(u7.i.item_smartbulb_default_state_preset_icon);
                cVar.f17156d = (ImageView) viewInflate.findViewById(u7.i.item_smartbulb_default_state_check);
                cVar.f17157e = (TextView) viewInflate.findViewById(u7.i.item_smartbulb_default_state_name);
                cVar.f17158f = (TextView) viewInflate.findViewById(u7.i.item_smartbulb_default_state_desc);
                viewInflate.setTag(cVar);
            } else {
                viewInflate = view;
                cVar = (c) view.getTag();
            }
            LightPreferredStateUI item = getItem(i11);
            if (item.isCircadian()) {
                cVar.f17153a.setVisibility(0);
                cVar.f17154b.setVisibility(4);
                cVar.f17155c.setVisibility(4);
                cVar.f17157e.setText(SBSelectDefaultStateActivity.this.getString(p.bulb_circadian_mode));
                cVar.f17158f.setText(SBSelectDefaultStateActivity.this.getString(p.bulb_circadian_mode_message));
            } else if (item.isLastStatus()) {
                cVar.f17153a.setVisibility(4);
                cVar.f17154b.setVisibility(0);
                cVar.f17155c.setVisibility(4);
                cVar.f17157e.setText(SBSelectDefaultStateActivity.this.getString(p.bulb_last_on_state));
                cVar.f17158f.setText(SBSelectDefaultStateActivity.this.getString(p.bulb_last_on_state_message));
            } else {
                cVar.f17153a.setVisibility(4);
                cVar.f17154b.setVisibility(4);
                cVar.f17155c.setVisibility(0);
                cVar.f17155c.setColor(ae.a.f(SBSelectDefaultStateActivity.this.f17143o.getDeviceContext(), item));
                cVar.f17155c.setIsDrawNumber(false);
                cVar.f17157e.setText(item.getDisplayName(this.f17149a) + SSLClient.WHITE_SPACE + item.getBrightness() + "%");
                cVar.f17158f.setText(item.getIndexName(this.f17149a));
            }
            cVar.f17156d.setVisibility(item.isCheck ? 0 : 4);
            return viewInflate;
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ImageView f17153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ImageView f17154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public BulbPreferredStateView f17155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ImageView f17156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public TextView f17157e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public TextView f17158f;

        c() {
        }
    }

    private void vh(String str, int i11) {
        getPresenter().Q3(this.f17142k, str, Integer.valueOf(i11));
    }

    private void wh(int i11) {
        l.b(this, getString(i11));
    }

    public static void xh(Activity activity, boolean z11) {
        Intent intent = new Intent(activity, (Class<?>) SBSelectDefaultStateActivity.class);
        intent.putExtra("LBSelectDefaultStateActivity.EXTRA_IS_HARD_DEFAULT_BEHAVIOR", z11);
        activity.startActivityForResult(intent, 1);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb_old.h
    public void K6() {
        wh(p.lb_get_default_state_fail);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb_old.h
    public void Z0() {
        fh("LBEditPresetActivity.TAG_PROGRESS_FRAGMENT");
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb_old.h
    public void cc(boolean z11) {
        LightPreferredStateUI item = this.f17146r.getItem(this.f17147s);
        getPresenter().K1(z11, new LightState(item.index, item.mode, item.on_off, item.getHue(), item.getSaturation(), item.getBrightness(), item.getColorTemp()));
        finish();
    }

    public void initView() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(p.bulb_default_states_title);
        }
        findViewById(u7.i.back_exit).setOnClickListener(new a());
        this.f17145q = (ListView) findViewById(u7.i.activity_lb_select_default_state_listview);
        b bVar = new b(this, this.f17142k ? this.f17143o.getLightDefaultBehaviorPower() : this.f17143o.getLightDefaultBehaviorApp());
        this.f17146r = bVar;
        this.f17145q.setAdapter((ListAdapter) bVar);
        this.f17145q.setOnItemClickListener(this);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_lb_select_default_state);
        zd0.c cVarI = zd0.c.i();
        this.f17144p = cVarI;
        this.f17143o = (SmartBulb) cVarI.b();
        this.f17142k = getIntent().getExtras().getBoolean("LBSelectDefaultStateActivity.EXTRA_IS_HARD_DEFAULT_BEHAVIOR");
        initView();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        fh("LBEditPresetActivity.TAG_PROGRESS_FRAGMENT");
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
        this.f17147s = i11;
        LightPreferredStateUI item = this.f17146r.getItem(i11);
        vh(item.mode, item.index);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb_old.h
    public void t() {
        nh(getString(p.toast_waiting), "LBEditPresetActivity.TAG_PROGRESS_FRAGMENT");
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: uh, reason: merged with bridge method [inline-methods] */
    public g i1() {
        return new i(this.f10589a);
    }

    private class LightPreferredStateUI extends LightPreferredState {
        public boolean isCheck;
        public String mode;
        public int on_off;

        public LightPreferredStateUI() {
            this.mode = LightState.MODE_UNKOWN;
            this.on_off = -1;
            this.isCheck = false;
            this.hue = -1;
            this.saturation = -1;
            this.brightness = -1;
            this.colorTemp = -1;
        }

        public boolean isCircadian() {
            return this.mode.equalsIgnoreCase("circadian");
        }

        public boolean isLastStatus() {
            return this.mode.equalsIgnoreCase(LightState.MODE_LAST_STATUS);
        }

        public boolean isPreset() {
            return this.mode.equalsIgnoreCase(LightState.MODE_CUSTOMIZE_PRESET);
        }

        public LightPreferredStateUI(LightPreferredState lightPreferredState, LightState lightState) {
            super(lightPreferredState.index, lightPreferredState.getHue(), lightPreferredState.getSaturation(), lightPreferredState.getBrightness(), lightPreferredState.getColorTemp());
            this.mode = LightState.MODE_CUSTOMIZE_PRESET;
            if (lightState.isDefaultBehaviorPreset()) {
                this.isCheck = lightPreferredState.isEqualToDefaultBehavior(lightState);
            } else {
                this.isCheck = false;
            }
        }
    }
}
