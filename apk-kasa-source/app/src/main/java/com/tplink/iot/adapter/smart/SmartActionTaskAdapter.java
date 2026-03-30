package com.tplink.iot.adapter.smart;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.view.smart.utils.LocalSmartUtils;
import com.tplink.iot.view.smart.utils.g;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SmartActionTaskAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f24683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SmartActionViewModel f24684c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f24686e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<SmartInfo> f24682a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24685d = -1;

    public class ActionTaskHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View f24687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f24688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f24689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TextView f24690d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ImageView f24691e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ImageView f24692f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private TPRadioButton f24693g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private View f24694i;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f24696a;

            a(int i11) {
                this.f24696a = i11;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SmartActionTaskAdapter.this.r(this.f24696a);
                if (SmartActionTaskAdapter.this.f24686e != null) {
                    SmartActionTaskAdapter.this.f24686e.F2(this.f24696a);
                }
            }
        }

        ActionTaskHolder(View view) {
            super(view);
            this.f24687a = view.findViewById(R.id.rl_smart_settings);
            this.f24688b = (ImageView) view.findViewById(R.id.iv_item_icon);
            this.f24689c = (TextView) view.findViewById(R.id.item_title_hint);
            this.f24690d = (TextView) view.findViewById(R.id.item_info);
            this.f24691e = (ImageView) view.findViewById(R.id.iv_local_smart);
            this.f24692f = (ImageView) view.findViewById(R.id.iv_view_icon);
            this.f24693g = (TPRadioButton) view.findViewById(R.id.rb_select);
            this.f24694i = view.findViewById(R.id.bottom_divider);
            g.e(this.f24692f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(int i11, CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12 && z11) {
                SmartActionTaskAdapter.this.r(i11);
                if (SmartActionTaskAdapter.this.f24686e != null) {
                    SmartActionTaskAdapter.this.f24686e.F2(i11);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(int i11, View view) {
            if (SmartActionTaskAdapter.this.f24686e != null) {
                SmartActionTaskAdapter.this.f24686e.Ob(i11);
            }
        }

        public void n(SmartInfo smartInfo, final int i11) {
            this.f24689c.setText(smartInfo.getName());
            this.f24690d.setText(SmartActionTaskAdapter.this.f24684c.G(smartInfo));
            this.f24693g.setChecked(i11 == SmartActionTaskAdapter.this.f24685d);
            g.f(this.f24688b, smartInfo.getAvatarUrl(), smartInfo.getTriggerSetting().isManual());
            this.f24691e.setVisibility(LocalSmartUtils.b(smartInfo) ? 0 : 8);
            this.f24687a.setOnClickListener(new a(i11));
            this.f24693g.setOnCheckedChangeListener(new TPRadioButton.a() { // from class: sp.i
                @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
                public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                    this.f89379a.o(i11, compoundButton, z11, z12);
                }
            });
            this.f24692f.setOnClickListener(new View.OnClickListener() { // from class: sp.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f89381a.p(i11, view);
                }
            });
        }
    }

    public interface a {
        void F2(int i11);

        void Ob(int i11);
    }

    public SmartActionTaskAdapter(SmartActionViewModel smartActionViewModel) {
        this.f24684c = smartActionViewModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<SmartInfo> list = this.f24682a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        ActionTaskHolder actionTaskHolder = (ActionTaskHolder) viewHolder;
        actionTaskHolder.n(this.f24682a.get(i11), i11);
        if (i11 == 0) {
            if (this.f24682a.size() == 1) {
                com.tplink.libbaseui.base.utils.d.h(viewHolder.itemView);
            } else {
                com.tplink.libbaseui.base.utils.d.j(viewHolder.itemView);
            }
        } else if (i11 == this.f24682a.size() - 1) {
            com.tplink.libbaseui.base.utils.d.c(viewHolder.itemView);
        } else {
            com.tplink.libbaseui.base.utils.d.f(viewHolder.itemView);
        }
        actionTaskHolder.f24694i.setVisibility(i11 == this.f24682a.size() - 1 ? 8 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        this.f24683b = viewGroup.getContext();
        return new ActionTaskHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_item_automation, viewGroup, false));
    }

    public int p() {
        return this.f24685d;
    }

    @Nullable
    public SmartInfo q() {
        int i11 = this.f24685d;
        if (i11 < 0 || i11 >= this.f24682a.size()) {
            return null;
        }
        return this.f24682a.get(this.f24685d);
    }

    public void r(int i11) {
        if (i11 < 0 || i11 >= this.f24682a.size()) {
            return;
        }
        int i12 = this.f24685d;
        this.f24685d = i11;
        notifyItemChanged(i12);
        notifyItemChanged(this.f24685d);
    }

    public void s(a aVar) {
        this.f24686e = aVar;
    }

    public void t(List<SmartInfo> list) {
        int i11 = this.f24685d;
        String id2 = (i11 < 0 || i11 >= this.f24682a.size()) ? null : this.f24682a.get(this.f24685d).getId();
        this.f24682a.clear();
        this.f24682a.addAll(list);
        notifyDataSetChanged();
        int i12 = 0;
        if (!TextUtils.isEmpty(id2)) {
            int i13 = 0;
            while (true) {
                if (i13 >= list.size()) {
                    break;
                }
                if (TextUtils.equals(id2, list.get(i13).getId())) {
                    i12 = i13;
                    break;
                }
                i13++;
            }
        }
        r(i12);
    }
}
