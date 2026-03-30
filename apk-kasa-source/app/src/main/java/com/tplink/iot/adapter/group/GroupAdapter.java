package com.tplink.iot.adapter.group;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GroupAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f24175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<GroupInfo> f24176b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f24177c;

    public interface a {
        void a(View view, GroupInfo groupInfo);
    }

    private class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        RippleCardView f24178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f24180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f24181d;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ GroupInfo f24183a;

            a(GroupInfo groupInfo) {
                this.f24183a = groupInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (GroupAdapter.this.f24177c != null) {
                    GroupAdapter.this.f24177c.a(view, this.f24183a);
                }
            }
        }

        b(View view) {
            super(view);
            this.f24178a = (RippleCardView) view.findViewById(R.id.cv_home_item_card);
            this.f24179b = (TextView) view.findViewById(R.id.tv_device_name);
            this.f24180c = (TextView) view.findViewById(R.id.tv_home_location);
            this.f24181d = (ImageView) view.findViewById(R.id.iv_home_plug_icon);
        }

        public void k(GroupInfo groupInfo, int i11) {
            this.f24179b.setText(t.d(GroupAdapter.this.f24175a, groupInfo.getName()));
            if (m.i()) {
                t.i(groupInfo, this.f24181d);
            } else {
                this.f24181d.setImageDrawable(new GroupIconDrawable(GroupAdapter.this.f24175a, new GroupBean(groupInfo)));
            }
            this.f24180c.setText(t.a(groupInfo));
            RippleCardView rippleCardView = this.f24178a;
            if (rippleCardView != null) {
                rippleCardView.setCardElevation(j.a(GroupAdapter.this.f24175a, 2.0f));
                this.f24178a.setCardBackgroundColor(GroupAdapter.this.f24175a.getResources().getColor(R.color.white));
            }
            this.f24179b.setTextColor(GroupAdapter.this.f24175a.getResources().getColor(R.color.color_333333));
            this.f24180c.setTextColor(GroupAdapter.this.f24175a.getResources().getColor(R.color.color_home_location_off));
            this.f24179b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.itemView.setOnClickListener(new a(groupInfo));
        }
    }

    public GroupAdapter(Activity activity) {
        this.f24175a = activity;
    }

    private int o() {
        return m.i() ? R.layout.item_device_group_info_layout_kasaui : R.layout.item_device_group_info_layout;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<GroupInfo> list = this.f24176b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        ((b) viewHolder).k(this.f24176b.get(i11), i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f24175a).inflate(o(), viewGroup, false));
    }

    public void p(List<GroupInfo> list) {
        this.f24176b.clear();
        if (list != null) {
            this.f24176b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void q(a aVar) {
        this.f24177c = aVar;
    }
}
