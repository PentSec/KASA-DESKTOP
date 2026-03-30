package com.tplink.hellotp.features.activitycenterold.setting.settinglist;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.TriggeredStateContainerView;
import com.tplink.hellotp.util.r;
import java.util.List;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SettingListAdapter extends RecyclerView.Adapter<e> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f12057c = "SettingListAdapter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<ca.b> f12058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ca.a f12059b;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f12060a;

        a(int i11) {
            this.f12060a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SettingListAdapter.this.f12059b != null) {
                SettingListAdapter.this.f12059b.Oa(SettingListAdapter.this.p().get(this.f12060a));
            }
        }
    }

    class b implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f12062a;

        b(int i11) {
            this.f12062a = i11;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (SettingListAdapter.this.f12059b == null) {
                return true;
            }
            SettingListAdapter.this.f12059b.h1(SettingListAdapter.this.p().get(this.f12062a), this.f12062a);
            return true;
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SettingListAdapter.this.f12059b != null) {
                SettingListAdapter.this.f12059b.mc();
            }
        }
    }

    class d implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f12065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12066b;

        d(e eVar, int i11) {
            this.f12065a = eVar;
            this.f12066b = i11;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (SettingListAdapter.this.f12059b != null) {
                this.f12065a.f12072e.b();
                SettingListAdapter.this.f12059b.p1((ca.b) SettingListAdapter.this.f12058a.get(this.f12066b), this.f12066b, z11);
            }
        }
    }

    class e extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f12068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f12069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f12070c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TriggeredStateContainerView f12071d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private SwitchWithProgressView f12072e;

        public e(View view) {
            super(view);
            this.f12068a = (TextView) view.findViewById(i.tv_name);
            this.f12069b = (TextView) view.findViewById(i.tv_time);
            this.f12070c = (ImageView) view.findViewById(i.iv_icon);
            this.f12072e = (SwitchWithProgressView) view.findViewById(i.enable_switch);
            this.f12071d = (TriggeredStateContainerView) view.findViewById(i.triggered_container_view);
        }
    }

    public SettingListAdapter(List<ca.b> list, ca.a aVar) {
        this.f12058a = list;
        this.f12059b = aVar;
    }

    private void s(e eVar, int i11) {
        eVar.f12072e.setOnCheckedChangeListener(new d(eVar, i11));
    }

    private void t(e eVar, int i11) {
        if (getItemViewType(i11) == ca.c.f1865a) {
            s(eVar, i11);
        }
        if (getItemViewType(i11) == ca.c.f1866b) {
            eVar.itemView.setOnClickListener(new a(i11));
            eVar.itemView.setOnLongClickListener(new b(i11));
            s(eVar, i11);
        }
        if (getItemViewType(i11) == ca.c.f1867c) {
            eVar.itemView.setOnClickListener(new c());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f12058a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return ca.c.a(this.f12058a.get(i11).e());
    }

    public void o(int i11) {
        try {
            this.f12058a.remove(i11);
            notifyItemRemoved(i11);
            notifyItemRangeChanged(i11, this.f12058a.size());
        } catch (Exception e11) {
            r.b(f12057c, Log.getStackTraceString(e11));
        }
    }

    public List<ca.b> p() {
        return this.f12058a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i11) {
        ca.b bVar = this.f12058a.get(i11);
        if (eVar.f12070c != null) {
            eVar.f12070c.setImageDrawable(bVar.c());
        }
        if (eVar.f12071d != null) {
            eVar.f12071d.setActivated(true);
        }
        if (eVar.f12068a != null) {
            eVar.f12068a.setText(bVar.d());
        }
        if (eVar.f12069b != null) {
            eVar.f12069b.setText(bVar.a());
        }
        if (eVar.f12072e != null) {
            eVar.f12072e.setEnableState(bVar.b(), true);
        }
        t(eVar, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public e onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new e(LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false));
    }

    public void u(List<ca.b> list) {
        this.f12058a = list;
    }

    public void v(int i11, ca.b bVar) {
        try {
            this.f12058a.set(i11, bVar);
            notifyDataSetChanged();
        } catch (Exception e11) {
            r.b(f12057c, Log.getStackTraceString(e11));
        }
    }
}
