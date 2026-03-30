package com.tplink.iot.adapter.home;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.o;
import com.tplink.iot.model.home.DeviceInfoHolder;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nt.g;

/* JADX INFO: loaded from: classes4.dex */
public class HomeMainAdapter extends RecyclerView.Adapter implements DeviceInfoHolder.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f24225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<g> f24226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, g> f24227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f24228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Animation f24229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private lp.a f24230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemTouchHelper f24231g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24232i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f24233k;

    public HomeMainAdapter(Context context) {
        this(context, true);
    }

    private void q(List<g> list, int i11, int i12) {
        if (list == null || list.size() < 2 || i11 == i12 || i11 < 0 || i11 >= list.size() || i12 < 0 || i12 >= list.size()) {
            return;
        }
        list.add(i12, list.remove(i11));
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void L0(g gVar) {
        lp.a aVar = this.f24230f;
        if (aVar != null) {
            aVar.L0(gVar);
        }
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void N(g gVar) {
        lp.a aVar = this.f24230f;
        if (aVar != null) {
            aVar.N(gVar);
        }
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void X() {
        lp.a aVar = this.f24230f;
        if (aVar != null) {
            aVar.k(this.f24227c.size());
        }
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public boolean Y() {
        return this.f24225a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<g> list = this.f24226b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i11) {
        if (i11 < 0 || i11 >= this.f24226b.size()) {
            return 0L;
        }
        if (TextUtils.isEmpty(this.f24226b.get(i11).d())) {
            return 0L;
        }
        return r4.hashCode();
    }

    public void m(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f24227c.remove(ac0.a.h(it.next()));
        }
        notifyDataSetChanged();
    }

    public List<g> n() {
        return this.f24226b;
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void n1(int i11, g gVar, boolean z11) {
        lp.a aVar = this.f24230f;
        if (aVar != null) {
            aVar.n1(i11, gVar, z11);
        }
    }

    public List<g> o() {
        return new ArrayList(this.f24227c.values());
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void o1(g gVar) {
        this.f24227c.remove(gVar.e());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        ((DeviceInfoHolder) viewHolder).G(this.f24226b.get(i11), i11, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new DeviceInfoHolder(this.f24228d, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_device_info, viewGroup, false), this.f24229e, this.f24232i, this.f24233k);
    }

    public boolean p() {
        return o.b(this.f24226b);
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public boolean p1(g gVar) {
        return this.f24227c.containsValue(gVar);
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void q1(boolean z11, @Nullable RecyclerView.ViewHolder viewHolder) {
        ItemTouchHelper itemTouchHelper;
        if (!z11 || (itemTouchHelper = this.f24231g) == null || viewHolder == null) {
            return;
        }
        itemTouchHelper.startDrag(viewHolder);
    }

    public void r() {
        notifyDataSetChanged();
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void r1(boolean z11) {
        this.f24225a = z11;
        if (!z11) {
            this.f24227c.clear();
        }
        notifyDataSetChanged();
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void s1(g gVar) {
        lp.a aVar = this.f24230f;
        if (aVar != null) {
            aVar.E0(gVar);
        }
    }

    public boolean t(int i11, int i12) {
        q(this.f24226b, i11, i12);
        notifyItemMoved(i11, i12);
        lp.a aVar = this.f24230f;
        if (aVar == null) {
            return true;
        }
        aVar.S(i11, i12);
        return true;
    }

    @Override // com.tplink.iot.model.home.DeviceInfoHolder.i
    public void t1(g gVar) {
        this.f24227c.put(gVar.e(), gVar);
    }

    public void u(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (String str : list) {
            for (g gVar : this.f24226b) {
                if (gVar.e().equals(ac0.a.h(str))) {
                    t1(gVar);
                }
            }
        }
        notifyDataSetChanged();
    }

    public void v(List<g> list) {
        if (this.f24226b == null) {
            this.f24226b = new ArrayList();
        }
        this.f24226b.clear();
        if (list != null && !list.isEmpty()) {
            this.f24226b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void w(List<g> list) {
        if (this.f24226b == null) {
            this.f24226b = new ArrayList();
        }
        this.f24226b.clear();
        this.f24226b.addAll(list);
        this.f24227c.clear();
        notifyDataSetChanged();
    }

    public void x(lp.a aVar) {
        this.f24230f = aVar;
    }

    public void y(ItemTouchHelper itemTouchHelper) {
        this.f24231g = itemTouchHelper;
    }

    public HomeMainAdapter(Context context, boolean z11) {
        this(context, z11, true);
    }

    public HomeMainAdapter(Context context, boolean z11, boolean z12) {
        this.f24225a = false;
        this.f24227c = new HashMap();
        this.f24232i = true;
        this.f24233k = true;
        this.f24228d = context;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.anim_common_roate);
        this.f24229e = animationLoadAnimation;
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        this.f24232i = z11;
        this.f24233k = z12;
    }

    public void s(int i11) {
    }
}
