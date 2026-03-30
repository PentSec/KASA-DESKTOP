package com.tplink.iot.adapter.group;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.Utils.j;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.widget.GroupIconDrawable;
import com.tplink.iot.widget.RippleCardView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class EditGroupAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<GroupInfo> f24161b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, GroupInfo> f24162c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f24163d;

    public interface a {
        void k(int i11);
    }

    private class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f24164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f24167d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TPCheckboxCompat f24168e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        RippleCardView f24169f;

        class a implements TPCheckboxCompat.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ GroupInfo f24171a;

            a(GroupInfo groupInfo) {
                this.f24171a = groupInfo;
            }

            @Override // com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat.a
            public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                if (z12) {
                    if (z11) {
                        EditGroupAdapter.this.f24162c.put(this.f24171a.getId(), this.f24171a);
                    } else {
                        EditGroupAdapter.this.f24162c.remove(this.f24171a.getId());
                    }
                }
                if (EditGroupAdapter.this.f24163d != null) {
                    EditGroupAdapter.this.f24163d.k(EditGroupAdapter.this.f24162c.size());
                }
            }
        }

        /* JADX INFO: renamed from: com.tplink.iot.adapter.group.EditGroupAdapter$b$b, reason: collision with other inner class name */
        class ViewOnClickListenerC0365b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ GroupInfo f24173a;

            ViewOnClickListenerC0365b(GroupInfo groupInfo) {
                this.f24173a = groupInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.f24168e.setChecked(!r3.isChecked());
                if (b.this.f24168e.isChecked()) {
                    EditGroupAdapter.this.f24162c.put(this.f24173a.getId(), this.f24173a);
                } else {
                    EditGroupAdapter.this.f24162c.remove(this.f24173a.getId());
                }
                if (EditGroupAdapter.this.f24163d != null) {
                    EditGroupAdapter.this.f24163d.k(EditGroupAdapter.this.f24162c.size());
                }
            }
        }

        b(View view) {
            super(view);
            this.f24164a = view;
            this.f24165b = (TextView) view.findViewById(R.id.tv_device_name);
            this.f24166c = (TextView) view.findViewById(R.id.tv_home_location);
            this.f24167d = (ImageView) view.findViewById(R.id.iv_home_plug_icon);
            this.f24168e = (TPCheckboxCompat) view.findViewById(R.id.cb_home_item);
            this.f24169f = (RippleCardView) view.findViewById(R.id.cv_home_item_card);
        }

        public void k(GroupInfo groupInfo, int i11) {
            this.f24165b.setText(t.d(EditGroupAdapter.this.f24160a, groupInfo.getName()));
            if (m.i()) {
                t.i(groupInfo, this.f24167d);
                this.f24168e.setCompoundDrawablesRelativeWithIntrinsicBounds(EditGroupAdapter.this.f24160a.getResources().getDrawable(R.drawable.common_rb_bg), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                this.f24167d.setImageDrawable(new GroupIconDrawable(EditGroupAdapter.this.f24160a, new GroupBean(groupInfo)));
                this.f24168e.setCompoundDrawablesRelativeWithIntrinsicBounds(EditGroupAdapter.this.f24160a.getResources().getDrawable(R.drawable.selector_home_long_click_off), (Drawable) null, (Drawable) null, (Drawable) null);
                this.f24165b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, EditGroupAdapter.this.f24160a.getResources().getDrawable(2131233035), (Drawable) null);
            }
            this.f24166c.setText(t.a(groupInfo));
            RippleCardView rippleCardView = this.f24169f;
            if (rippleCardView != null) {
                rippleCardView.setCardElevation(j.a(EditGroupAdapter.this.f24160a, 2.0f));
                this.f24169f.setCardBackgroundColor(EditGroupAdapter.this.f24160a.getResources().getColor(R.color.white));
            }
            this.f24165b.setTextColor(EditGroupAdapter.this.f24160a.getResources().getColor(R.color.color_333333));
            this.f24166c.setTextColor(EditGroupAdapter.this.f24160a.getResources().getColor(R.color.color_home_location_off));
            this.f24168e.setOnCheckedChangeListener(new a(groupInfo));
            this.f24168e.setChecked(EditGroupAdapter.this.f24162c.containsKey(groupInfo.getId()));
            this.f24164a.setOnClickListener(new ViewOnClickListenerC0365b(groupInfo));
        }
    }

    public EditGroupAdapter(Activity activity) {
        this.f24160a = activity;
    }

    private int p() {
        return m.i() ? R.layout.item_edit_group_kasaui : R.layout.item_edit_group;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<GroupInfo> list = this.f24161b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        ((b) viewHolder).k(this.f24161b.get(i11), i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(p(), viewGroup, false));
    }

    public List<GroupInfo> q() {
        return new ArrayList(this.f24162c.values());
    }

    public void r(List<GroupInfo> list) {
        this.f24161b.clear();
        if (list != null) {
            this.f24161b.addAll(list);
        }
        this.f24162c.clear();
        notifyDataSetChanged();
    }

    public void s(a aVar) {
        this.f24163d = aVar;
    }
}
