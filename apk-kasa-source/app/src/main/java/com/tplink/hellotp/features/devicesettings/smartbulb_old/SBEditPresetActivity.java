package com.tplink.hellotp.features.devicesettings.smartbulb_old;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.hellotp.model.LightPreferredState;
import com.tplink.hellotp.model.SmartBulb;
import com.tplink.hellotp.ui.BulbPreferredStateView;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.List;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SBEditPresetActivity extends AbstractMvpActivity<e, d> implements e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f17125k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SmartBulb f17126o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private zd0.c f17127p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ListView f17128q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f17129r;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SBEditPresetActivity.this.finish();
        }
    }

    private class b extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<LightPreferredState> f17131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f17132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private LayoutInflater f17133c;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ LightPreferredState f17135a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f17136b;

            a(LightPreferredState lightPreferredState, int i11) {
                this.f17135a = lightPreferredState;
                this.f17136b = i11;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SBEditPresetActivity sBEditPresetActivity = SBEditPresetActivity.this;
                SBChooseLightStatePresetActivity.xh(sBEditPresetActivity, sBEditPresetActivity.f17125k, this.f17135a, SBEditPresetActivity.this.f17126o.getColorCapacity(), this.f17136b);
            }
        }

        public b(Context context, List<LightPreferredState> list) {
            this.f17131a = list;
            this.f17132b = context;
            this.f17133c = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LightPreferredState getItem(int i11) {
            return this.f17131a.get(i11);
        }

        public void b(List<LightPreferredState> list) {
            this.f17131a = list;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f17131a.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = new c();
                View viewInflate = this.f17133c.inflate(j.item_smartbulb_preset, viewGroup, false);
                cVar.f17138a = (BulbPreferredStateView) viewInflate.findViewById(u7.i.item_smartbulb_preset_icon);
                cVar.f17139b = viewInflate.findViewById(u7.i.preset_layout);
                cVar.f17140c = (TextView) viewInflate.findViewById(u7.i.item_smartbulb_preset_name);
                cVar.f17141d = (TextView) viewInflate.findViewById(u7.i.item_smartbulb_preset_index);
                viewInflate.setTag(cVar);
                view = viewInflate;
            }
            c cVar2 = (c) view.getTag();
            LightPreferredState item = getItem(i11);
            cVar2.f17138a.setColor(ae.a.f(SBEditPresetActivity.this.f17126o.getDeviceContext(), item));
            cVar2.f17138a.setIsDrawNumber(false);
            cVar2.f17140c.setText(item.getDisplayName(this.f17132b) + SSLClient.WHITE_SPACE + item.getBrightness() + "%");
            cVar2.f17141d.setText(item.getIndexName(this.f17132b));
            cVar2.f17139b.setOnClickListener(new a(item, i11));
            return view;
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BulbPreferredStateView f17138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public View f17139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TextView f17140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public TextView f17141d;

        c() {
        }
    }

    public void initView() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().show();
            getSupportActionBar().setTitle(p.device_settings_light_presets);
        }
        findViewById(u7.i.back_exit).setOnClickListener(new a());
        this.f17128q = (ListView) findViewById(u7.i.activity_lb_edit_preset_listview);
        b bVar = new b(this, this.f17126o.getLightPreferredState());
        this.f17129r = bVar;
        this.f17128q.setAdapter((ListAdapter) bVar);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_lb_edit_preset);
        zd0.c cVarI = zd0.c.i();
        this.f17127p = cVarI;
        this.f17126o = (SmartBulb) cVarI.b();
        if (getIntent().getExtras() != null) {
            this.f17125k = getIntent().getExtras().getString("EXTRA_KEY_DEVICE_ID");
        }
        initView();
        getPresenter().k4();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        SmartBulb smartBulb = (SmartBulb) this.f17127p.b();
        this.f17126o = smartBulb;
        x9(smartBulb.getLightPreferredState());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: vh, reason: merged with bridge method [inline-methods] */
    public d i1() {
        return new f(this.f10589a);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb_old.e
    public void x9(List<LightPreferredState> list) {
        this.f17129r.b(list);
        this.f17129r.notifyDataSetChanged();
    }
}
