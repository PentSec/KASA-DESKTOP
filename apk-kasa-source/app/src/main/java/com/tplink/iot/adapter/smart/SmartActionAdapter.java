package com.tplink.iot.adapter.smart;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.model.smart.f;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import lp.s;

/* JADX INFO: loaded from: classes4.dex */
public class SmartActionAdapter extends RecyclerView.Adapter implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentActivity f24660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SmartActionViewModel f24661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Animation f24662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<SmartInfo> f24663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<com.tplink.iot.model.smart.b> f24664g;

    public class ActionHolder extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RelativeLayout f24665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f24666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TextView f24667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private TextView f24668e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private TextView f24669f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Button f24670g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private SwitchCompat f24671i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ImageView f24672k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private View f24673o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private ImageView f24674p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ImageView f24675q;

        ActionHolder(View view) {
            super(view);
            this.f24665b = (RelativeLayout) view.findViewById(R.id.rl_smart_action_item);
            this.f24666c = (ImageView) view.findViewById(R.id.iv_smart_action_image);
            this.f24667d = (TextView) view.findViewById(R.id.tv_smart_action_name);
            this.f24668e = (TextView) view.findViewById(R.id.iv_new_smart_info);
            this.f24669f = (TextView) view.findViewById(R.id.tv_smart_action_description);
            this.f24670g = (Button) view.findViewById(R.id.btn_smart_action_button);
            this.f24673o = view.findViewById(R.id.view_loading);
            this.f24674p = (ImageView) view.findViewById(R.id.iv_shortcut_loading);
            this.f24675q = (ImageView) view.findViewById(R.id.iv_shortcut_result);
            this.f24671i = (SwitchCompat) view.findViewById(R.id.switch_smart_action);
            this.f24672k = (ImageView) view.findViewById(R.id.iv_smart_action_sort);
        }

        private void A() {
            this.f24670g.setVisibility(8);
            this.f24673o.setVisibility(0);
            this.f24674p.clearAnimation();
            this.f24674p.setVisibility(8);
            this.f24675q.setVisibility(0);
            this.f24675q.postDelayed(new Runnable() { // from class: sp.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f89377a.x();
                }
            }, 1000L);
        }

        private void B() {
            this.f24670g.setVisibility(8);
            this.f24673o.setVisibility(0);
            this.f24675q.setVisibility(8);
            this.f24674p.setVisibility(0);
            this.f24674p.startAnimation(SmartActionAdapter.this.f24662e);
        }

        private void r(boolean z11) {
            this.f24670g.setVisibility(0);
            this.f24670g.setEnabled(z11);
            this.f24670g.setAlpha(z11 ? 1.0f : 0.4f);
            this.f24674p.clearAnimation();
            this.f24674p.setVisibility(8);
            this.f24675q.setVisibility(8);
            this.f24673o.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean s(ActionHolder actionHolder, View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            SmartActionAdapter.t(SmartActionAdapter.this);
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(int i11, View view) {
            SmartActionAdapter.r(SmartActionAdapter.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean u(int i11, View view) {
            SmartActionAdapter.this.v(view, i11);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(SmartInfo smartInfo, CompoundButton compoundButton, boolean z11) {
            SmartActionAdapter.r(SmartActionAdapter.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(com.tplink.iot.model.smart.c cVar, int i11, SmartInfo smartInfo, View view) {
            SmartActionAdapter.r(SmartActionAdapter.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x() {
            r(true);
        }

        private void y(com.tplink.iot.model.smart.c cVar) {
            final SmartInfo smartInfoC = cVar.c();
            this.f24671i.setEnabled(SmartActionAdapter.this.f24661d.v0(smartInfoC.getId()));
            this.f24671i.setOnCheckedChangeListener(null);
            if (!this.f24671i.isEnabled()) {
                this.f24671i.setChecked(false);
            } else {
                this.f24671i.setChecked(smartInfoC.isEnabled());
                this.f24671i.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: sp.e
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                        this.f89371a.v(smartInfoC, compoundButton, z11);
                    }
                });
            }
        }

        private void z(final com.tplink.iot.model.smart.c cVar, final int i11) {
            final SmartInfo smartInfoC = cVar.c();
            if (SmartActionAdapter.this.f24661d.v0(smartInfoC.getId())) {
                int iD = cVar.d();
                if (iD == 1) {
                    B();
                } else if (iD != 2) {
                    r(true);
                } else {
                    cVar.e(0);
                    A();
                }
            } else {
                r(false);
            }
            Button button = this.f24670g;
            button.setOnClickListener(!button.isEnabled() ? null : new View.OnClickListener() { // from class: sp.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f89373a.w(cVar, i11, smartInfoC, view);
                }
            });
        }

        @Override // com.tplink.iot.adapter.smart.SmartActionAdapter.a
        @SuppressLint({"ClickableViewAccessibility"})
        public void k(com.tplink.iot.model.smart.b bVar, int i11, a aVar) {
            com.tplink.iot.model.smart.c cVar = (com.tplink.iot.model.smart.c) bVar;
            SmartInfo smartInfoC = cVar.c();
            final ActionHolder actionHolder = (ActionHolder) aVar;
            this.f24667d.setText(smartInfoC.getName());
            this.f24669f.setText(SmartActionAdapter.this.f24661d.G(smartInfoC));
            String avatarUrl = smartInfoC.getAvatarUrl();
            boolean zIsManual = smartInfoC.getTriggerSetting().isManual();
            ArrayList arrayList = new ArrayList(Arrays.asList(zIsManual ? SmartRepository.G : SmartRepository.F));
            if (!arrayList.contains(avatarUrl)) {
                avatarUrl = zIsManual ? (String) arrayList.get(0) : h.j(smartInfoC);
            }
            if (zIsManual) {
                this.f24666c.setImageResource(h.p(avatarUrl));
            } else {
                this.f24666c.setImageResource(h.k(avatarUrl));
            }
            final int i12 = (i11 - ((SmartActionAdapter.this.f24663f == null || SmartActionAdapter.this.f24663f.isEmpty()) ? 0 : 1)) - (!zIsManual ? 1 : 0);
            this.f24672k.setVisibility(SmartActionAdapter.this.f24659b ? 0 : 8);
            if (SmartActionAdapter.this.f24659b) {
                this.f24670g.setVisibility(8);
                this.f24671i.setVisibility(8);
                this.f24672k.setOnTouchListener(new View.OnTouchListener() { // from class: sp.b
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return this.f89365a.s(actionHolder, view, motionEvent);
                    }
                });
                return;
            }
            this.f24668e.setVisibility(smartInfoC.getId().equals(r10.d.H0().f("new_smart_info", "")) ? 0 : 8);
            this.f24665b.setOnClickListener(new View.OnClickListener() { // from class: sp.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f89367a.t(i12, view);
                }
            });
            this.f24665b.setOnLongClickListener(new View.OnLongClickListener() { // from class: sp.d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return this.f89369a.u(i12, view);
                }
            });
            this.f24670g.setVisibility(zIsManual ? 0 : 8);
            if (zIsManual) {
                actionHolder.z(cVar, i11);
            }
            this.f24671i.setVisibility(zIsManual ? 8 : 0);
            if (zIsManual) {
                return;
            }
            actionHolder.y(cVar);
        }
    }

    public class HistoryHolder extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LinearLayout f24677b;

        HistoryHolder(View view) {
            super(view);
            this.f24677b = (LinearLayout) view.findViewById(R.id.ll_action_history_item);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(View view) {
            SmartActionAdapter.r(SmartActionAdapter.this);
        }

        @Override // com.tplink.iot.adapter.smart.SmartActionAdapter.a
        public void k(com.tplink.iot.model.smart.b bVar, int i11, a aVar) {
            this.f24677b.setOnClickListener(new View.OnClickListener() { // from class: sp.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f89378a.m(view);
                }
            });
        }
    }

    public class TitleHolder extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f24679b;

        TitleHolder(View view) {
            super(view);
            this.f24679b = (TextView) view.findViewById(R.id.tv_smart_list_type_name);
        }

        @Override // com.tplink.iot.adapter.smart.SmartActionAdapter.a
        public void k(com.tplink.iot.model.smart.b bVar, int i11, a aVar) {
            this.f24679b.setText(((f) bVar).c());
        }
    }

    private abstract class a extends RecyclerView.ViewHolder {
        a(View view) {
            super(view);
        }

        public abstract void k(com.tplink.iot.model.smart.b bVar, int i11, a aVar);
    }

    public interface b {
    }

    public interface c {
    }

    static /* synthetic */ b r(SmartActionAdapter smartActionAdapter) {
        smartActionAdapter.getClass();
        return null;
    }

    static /* synthetic */ c t(SmartActionAdapter smartActionAdapter) {
        smartActionAdapter.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(View view, final int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f24660c.getString(R.string.common_delete).toUpperCase());
        c1 c1Var = new c1(this.f24660c, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(this.f24660c.getResources().getColor(R.color.color_FF2954));
        c1Var.g(new c1.d() { // from class: sp.a
            @Override // com.tplink.iot.Utils.c1.d
            public final void a(View view2, int i12) {
                this.f89363a.u(i11, view2, i12);
            }
        });
        c1Var.j(view);
    }

    @Override // lp.s
    public void S(int i11, int i12) {
        List<com.tplink.iot.model.smart.b> list = this.f24664g;
        if (list == null || list.size() <= 1 || i11 == i12 || i11 < 0 || i11 >= this.f24664g.size() || i12 < 0 || i12 >= this.f24664g.size()) {
            return;
        }
        Collections.swap(this.f24664g, i11, i12);
        notifyItemMoved(i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.tplink.iot.model.smart.b> list = this.f24664g;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f24664g.get(i11).a();
    }

    @Override // lp.s
    /* JADX INFO: renamed from: i */
    public boolean getMSortable() {
        return this.f24658a == 1 && this.f24659b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        a aVar = (a) viewHolder;
        aVar.k(this.f24664g.get(i11), i11, aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 != 0 ? i11 != 1 ? new HistoryHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_smart_history, viewGroup, false)) : new ActionHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_smart_action_item, viewGroup, false)) : new TitleHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_smart_list_title, viewGroup, false));
    }

    @Override // lp.s
    public void d(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // lp.s
    public void e(RecyclerView.ViewHolder viewHolder) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i11, View view, int i12) {
    }
}
