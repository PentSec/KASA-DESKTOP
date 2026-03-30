package com.tplink.hellotp.features.activitycenterold.setting.builder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.ui.RadioButtonPlus;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.TriggeredStateContainerView;
import com.tplink.hellotp.ui.g;
import com.tplink.hellotp.util.r;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: compiled from: SettingBuildingListAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends um.c<zl.b> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f12029s = "e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f12030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f12031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RadioButtonPlus f12032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RadioButtonPlus f12033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f12034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RadioButtonPlus f12035g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RadioButtonPlus f12036i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f12037k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f12038o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f12039p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f12040q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f12041r;

    /* JADX INFO: compiled from: SettingBuildingListAdapter.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.f12033e.setChecked(true);
            e.this.f12032d.setChecked(false);
            if (e.this.f12039p != null) {
                e.this.f12039p.onClick(view);
            }
        }
    }

    public e(List<zl.b> list, Context context) {
        super(list);
        this.f12031c = null;
        this.f12034f = null;
        this.f12041r = new a();
        this.f12030b = context;
    }

    private void k(LinearLayout linearLayout, int i11, boolean z11) {
        if (i11 < 1 || !z11) {
            linearLayout.setAlpha(1.0f);
        } else {
            linearLayout.setAlpha(0.25f);
        }
    }

    public boolean e(zl.b bVar) {
        return (bVar.f() == null || bVar.e() == null || bVar.c() == null || bVar.a() == 0) ? false : true;
    }

    public boolean f() {
        r.a(f12029s, "is Always checked = " + this.f12032d.isChecked());
        if (e(getItem(0))) {
            return e(getItem(1)) || this.f12032d.isChecked();
        }
        return false;
    }

    public boolean g(int i11) {
        if (i11 > getCount() || i11 < 0) {
            return false;
        }
        if (i11 == 2 || i11 == 3) {
            return f();
        }
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (e(getItem(i13))) {
                i12++;
            }
        }
        return i12 == i11;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i11) {
        if (getItem(i11).d() == RuleBuildingType.RULE_BUILDING_STEP_TIME_RANGE) {
            return 1;
        }
        if (getItem(i11).d() == RuleBuildingType.RULE_BUILDING_STEP_NOTIFICATION_THROTTLE) {
            return 2;
        }
        return getItem(i11).d() == RuleBuildingType.RULE_BUILDING_STEP_NOTIFICATION_NAME ? 3 : 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        int itemViewType = getItemViewType(i11);
        if (view == null) {
            LayoutInflater layoutInflater = (LayoutInflater) this.f12030b.getSystemService("layout_inflater");
            if (itemViewType == 1) {
                view = layoutInflater.inflate(j.view_rule_building_steps_radio_btn_item, viewGroup, false);
                this.f12032d = (RadioButtonPlus) view.findViewById(i.radio_always);
                RadioButtonPlus radioButtonPlus = (RadioButtonPlus) view.findViewById(i.radio_detail);
                this.f12033e = radioButtonPlus;
                g gVar = new g(this.f12032d, radioButtonPlus);
                this.f12031c = gVar;
                gVar.d(this.f12037k);
            } else if (itemViewType == 2) {
                view = layoutInflater.inflate(j.view_rule_building_steps_radio_btn_item, viewGroup, false);
                this.f12035g = (RadioButtonPlus) view.findViewById(i.radio_always);
                this.f12036i = (RadioButtonPlus) view.findViewById(i.radio_detail);
                view.findViewById(i.tv_rule_item_detail).setVisibility(8);
                g gVar2 = new g(this.f12035g, this.f12036i);
                this.f12034f = gVar2;
                gVar2.d(this.f12038o);
            } else {
                view = itemViewType == 3 ? layoutInflater.inflate(j.view_rule_building_steps_notification_name_item, viewGroup, false) : layoutInflater.inflate(j.view_rule_building_steps_item, viewGroup, false);
            }
        }
        ImageView imageView = (ImageView) view.findViewById(i.iv_number);
        TextViewPlus textViewPlus = (TextViewPlus) view.findViewById(i.tv_step_title);
        TextViewPlus textViewPlus2 = (TextViewPlus) view.findViewById(i.tv_empty_rule_description);
        imageView.setImageResource(getItem(i11).g());
        textViewPlus.setText(getItem(i11).h());
        if (e(getItem(i11))) {
            TriggeredStateContainerView triggeredStateContainerView = (TriggeredStateContainerView) view.findViewById(i.triggered_container_view);
            ImageView imageView2 = (ImageView) view.findViewById(i.iv_main_icon);
            ImageView imageView3 = (ImageView) view.findViewById(i.iv_edit);
            TextViewPlus textViewPlus3 = (TextViewPlus) view.findViewById(i.tv_rule_item_title);
            TextViewPlus textViewPlus4 = (TextViewPlus) view.findViewById(i.tv_rule_item_detail);
            imageView3.setVisibility(0);
            imageView3.setImageResource(getItem(i11).a());
            textViewPlus3.setVisibility(0);
            textViewPlus3.setText(getItem(i11).f());
            textViewPlus4.setVisibility(0);
            textViewPlus4.setText(getItem(i11).e());
            if (triggeredStateContainerView != null) {
                triggeredStateContainerView.setVisibility(0);
                triggeredStateContainerView.setActivated(true);
            }
            if (imageView2 != null) {
                imageView2.setVisibility(0);
                imageView2.setImageDrawable(getItem(i11).c());
            }
            if (textViewPlus2 != null) {
                textViewPlus2.setVisibility(8);
            }
            if (itemViewType == 1) {
                int i12 = i.layout_rule_detail;
                if (view.findViewById(i12).getVisibility() == 8) {
                    view.findViewById(i12).setVisibility(0);
                    this.f12033e.setChecked(true);
                    this.f12031c.e(this.f12033e);
                }
                imageView3.setOnClickListener(this.f12041r);
            }
        } else if (itemViewType == 3) {
            ((TextView) view.findViewById(i.tv_notification_title)).setText(getItem(i11).f());
            view.findViewById(i.layout_notification_name).setOnClickListener(this.f12040q);
        } else if (itemViewType == 1) {
            this.f12032d.setText(this.f12030b.getResources().getString(p.notification_always));
            ((TextViewPlus) view.findViewById(i.tv_rule_item_title)).setText(getItem(i11).b());
            ((TextViewPlus) view.findViewById(i.tv_rule_item_detail)).setText(this.f12030b.getResources().getString(p.notification_select_time_and_date));
        } else if (itemViewType == 2) {
            this.f12035g.setText(p.notification_automatically_limit);
            ((TextViewPlus) view.findViewById(i.tv_rule_item_title)).setText(getItem(i11).b());
        } else {
            textViewPlus2.setVisibility(0);
            textViewPlus2.setText(getItem(i11).b());
        }
        if (itemViewType != 3) {
            if (getItem(i11).i()) {
                view.findViewById(i.layout_rule_detail).setVisibility(8);
                this.f12032d.setChecked(true);
                this.f12031c.e(this.f12032d);
            } else {
                view.findViewById(i.layout_rule_detail).setVisibility(0);
            }
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i.layout_rule_item);
        boolean z11 = !g(i11);
        r.a(f12029s, "position = " + i11 + " rowItemDetail = " + getItem(i11).e() + " is Row Empty = " + z11);
        k(linearLayout, i11, z11);
        view.setEnabled(z11 ^ true);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 4;
    }

    public void h() {
        this.f12033e.setChecked(true);
        this.f12031c.e(this.f12033e);
    }

    public void i(View.OnClickListener onClickListener) {
        this.f12040q = onClickListener;
    }

    public void j(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f12037k = onCheckedChangeListener;
    }

    public void l(View.OnClickListener onClickListener) {
        this.f12039p = onClickListener;
    }

    public void m() {
        this.f12036i.setChecked(true);
        this.f12034f.e(this.f12036i);
    }

    public void n(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f12038o = onCheckedChangeListener;
    }
}
