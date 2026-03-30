package zl;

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
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: compiled from: RuleBuildingListAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends um.c<b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f93931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RadioButtonPlus f93932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f93933d;

    public a(List<b> list, Context context) {
        super(list);
        this.f93931b = context;
    }

    private void f(LinearLayout linearLayout, int i11, boolean z11) {
        if (i11 < 1 || !z11) {
            linearLayout.setAlpha(1.0f);
        } else {
            linearLayout.setAlpha(0.25f);
        }
    }

    public boolean b(int i11) {
        if (i11 > getCount() || i11 < 0) {
            return false;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if ((i13 == 2 && d()) || c(getItem(i13))) {
                i12++;
            }
        }
        return i12 == i11;
    }

    public boolean c(b bVar) {
        return (bVar.f() == null || bVar.e() == null || bVar.c() == null || bVar.a() == 0) ? false : true;
    }

    public boolean d() {
        RadioButtonPlus radioButtonPlus;
        if (c(getItem(0)) && c(getItem(1))) {
            return c(getItem(2)) || ((radioButtonPlus = this.f93932c) != null && radioButtonPlus.isChecked());
        }
        return false;
    }

    public void e(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f93933d = onCheckedChangeListener;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i11) {
        return getItem(i11).d() == RuleBuildingType.RULE_BUILDING_STEP_TIME_RANGE ? 1 : 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        int itemViewType = getItemViewType(i11);
        if (view == null) {
            LayoutInflater layoutInflater = (LayoutInflater) this.f93931b.getSystemService("layout_inflater");
            if (itemViewType == 1) {
                view = layoutInflater.inflate(j.view_rule_building_steps_radio_btn_item, viewGroup, false);
                this.f93932c = (RadioButtonPlus) view.findViewById(i.radio_always);
                new g(this.f93932c, (RadioButtonPlus) view.findViewById(i.radio_detail)).d(this.f93933d);
            } else {
                view = layoutInflater.inflate(j.view_rule_building_steps_item, viewGroup, false);
            }
        }
        ImageView imageView = (ImageView) view.findViewById(i.iv_number);
        TextViewPlus textViewPlus = (TextViewPlus) view.findViewById(i.tv_step_title);
        TextViewPlus textViewPlus2 = (TextViewPlus) view.findViewById(i.tv_empty_rule_description);
        imageView.setImageResource(getItem(i11).g());
        textViewPlus.setText(getItem(i11).h());
        if (c(getItem(i11))) {
            TriggeredStateContainerView triggeredStateContainerView = (TriggeredStateContainerView) view.findViewById(i.triggered_container_view);
            ImageView imageView2 = (ImageView) view.findViewById(i.iv_main_icon);
            ImageView imageView3 = (ImageView) view.findViewById(i.iv_edit);
            TextViewPlus textViewPlus3 = (TextViewPlus) view.findViewById(i.tv_rule_item_title);
            TextViewPlus textViewPlus4 = (TextViewPlus) view.findViewById(i.tv_rule_item_detail);
            if (itemViewType != 1) {
                triggeredStateContainerView.setVisibility(0);
                triggeredStateContainerView.setActivated(true);
                triggeredStateContainerView.setTriggered(true);
                imageView2.setVisibility(0);
                imageView2.setImageDrawable(getItem(i11).c());
                imageView3.setVisibility(0);
                imageView3.setImageResource(getItem(i11).a());
            }
            textViewPlus3.setVisibility(0);
            textViewPlus3.setText(getItem(i11).f());
            textViewPlus4.setVisibility(0);
            textViewPlus4.setText(getItem(i11).e());
            if (textViewPlus2 != null) {
                textViewPlus2.setVisibility(8);
            }
        } else if (itemViewType == 1) {
            ((TextView) view.findViewById(i.tv_rule_item_title)).setText(getItem(i11).b());
            ((TextView) view.findViewById(i.tv_rule_item_detail)).setText(this.f93931b.getResources().getString(p.notification_select_time_and_date));
        } else {
            textViewPlus2.setVisibility(0);
            textViewPlus2.setText(getItem(i11).b());
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i.layout_rule_item);
        boolean z11 = !b(i11);
        f(linearLayout, i11, z11);
        view.setEnabled(!z11);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }
}
