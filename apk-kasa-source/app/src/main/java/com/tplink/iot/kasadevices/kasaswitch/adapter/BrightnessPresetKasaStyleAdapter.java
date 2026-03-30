package com.tplink.iot.kasadevices.kasaswitch.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.c1;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lp.s;

/* JADX INFO: loaded from: classes4.dex */
public class BrightnessPresetKasaStyleAdapter extends RecyclerView.Adapter implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f42800a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f42802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k f42803d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f42805f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Integer> f42801b = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f42804e = 0;

    public class ItemViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f42806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f42807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f42808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f42809d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ImageView f42810e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ImageView f42811f;

        public ItemViewHolder(View view) {
            super(view);
            this.f42806a = (TextView) view.findViewById(R.id.tv_preset_progress);
            this.f42807b = (ImageView) view.findViewById(R.id.icon_preset);
            this.f42808c = (TextView) view.findViewById(R.id.tv_preset_title);
            this.f42809d = (ImageView) view.findViewById(R.id.right_arrow);
            this.f42810e = (ImageView) view.findViewById(R.id.iv_shortcut_sort_point);
            this.f42811f = (ImageView) view.findViewById(R.id.icon_remove);
        }
    }

    class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ItemViewHolder f42813a;

        a(ItemViewHolder itemViewHolder) {
            this.f42813a = itemViewHolder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || BrightnessPresetKasaStyleAdapter.this.f42804e != 1 || BrightnessPresetKasaStyleAdapter.this.f42805f == null) {
                return false;
            }
            BrightnessPresetKasaStyleAdapter.this.f42805f.Z9(this.f42813a);
            return true;
        }
    }

    class b implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f42815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f42816b;

        b(Integer num, int i11) {
            this.f42815a = num;
            this.f42816b = i11;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BrightnessPresetKasaStyleAdapter.this.z(view, this.f42815a, this.f42816b);
            return true;
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f42818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f42819b;

        c(Integer num, int i11) {
            this.f42818a = num;
            this.f42819b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrightnessPresetKasaStyleAdapter.this.z(view, this.f42818a, this.f42819b);
        }
    }

    class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f42821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f42822b;

        d(Integer num, int i11) {
            this.f42821a = num;
            this.f42822b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BrightnessPresetKasaStyleAdapter.this.f42803d != null) {
                BrightnessPresetKasaStyleAdapter.this.f42803d.l5(this.f42821a, this.f42822b);
            }
        }
    }

    class e implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f42824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f42825b;

        e(Integer num, int i11) {
            this.f42824a = num;
            this.f42825b = i11;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BrightnessPresetKasaStyleAdapter.this.z(view, this.f42824a, this.f42825b);
            return true;
        }
    }

    class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f42827a;

        f(int i11) {
            this.f42827a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BrightnessPresetKasaStyleAdapter.this.f42803d != null) {
                BrightnessPresetKasaStyleAdapter.this.f42803d.sg(50, this.f42827a);
            }
        }
    }

    class g implements c1.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f42829a;

        g(int i11) {
            this.f42829a = i11;
        }

        @Override // com.tplink.iot.Utils.c1.d
        public void a(View view, int i11) {
            BrightnessPresetKasaStyleAdapter.this.f42801b.remove(this.f42829a);
            BrightnessPresetKasaStyleAdapter.this.notifyDataSetChanged();
            if (BrightnessPresetKasaStyleAdapter.this.f42802c != null) {
                BrightnessPresetKasaStyleAdapter.this.f42802c.y1(BrightnessPresetKasaStyleAdapter.this.f42801b.size());
            }
        }
    }

    class h extends RecyclerView.ViewHolder {
        public h(View view) {
            super(view);
        }
    }

    public interface i {
        void y1(int i11);
    }

    public interface j {
        void Z9(ItemViewHolder itemViewHolder);
    }

    public interface k {
        void l5(Integer num, int i11);

        void sg(Integer num, int i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(View view, Integer num, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f42800a.getString(R.string.common_delete).toUpperCase());
        c1 c1Var = new c1((Activity) this.f42800a, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(this.f42800a.getResources().getColor(R.color.color_FF2954));
        c1Var.g(new g(i11));
        c1Var.j(view);
    }

    @Override // lp.s
    public void S(int i11, int i12) {
        List<Integer> list = this.f42801b;
        if (list == null || list.size() <= 1 || i11 == i12 || i11 < 0 || i11 >= this.f42801b.size() || i12 < 0 || i12 >= this.f42801b.size()) {
            return;
        }
        Collections.swap(this.f42801b, i11, i12);
        notifyItemMoved(i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f42801b.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return i11 == getItemCount() + (-1) ? R.layout.item_layout_brightness_preset_add : R.layout.item_layout_brightness_preset;
    }

    @Override // lp.s
    public boolean i() {
        return this.f42804e == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f42800a = recyclerView.getContext();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"ClickableViewAccessibility"})
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i11) {
        if (this.f42804e != 1) {
            if (!(viewHolder instanceof ItemViewHolder)) {
                if (viewHolder instanceof h) {
                    viewHolder.itemView.setVisibility(this.f42801b.size() != 5 ? 0 : 8);
                    viewHolder.itemView.setOnClickListener(new f(i11));
                    return;
                }
                return;
            }
            ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
            Integer num = this.f42801b.get(i11);
            itemViewHolder.f42807b.setColorFilter(ds.a.o(num.intValue()));
            itemViewHolder.f42808c.setText(String.valueOf(i11 + 1));
            itemViewHolder.f42811f.setVisibility(8);
            itemViewHolder.f42806a.setText(String.format("%d%%", num));
            itemViewHolder.itemView.setOnClickListener(new d(num, i11));
            itemViewHolder.itemView.setOnLongClickListener(new e(num, i11));
            return;
        }
        if (!(viewHolder instanceof ItemViewHolder)) {
            if (viewHolder instanceof h) {
                viewHolder.itemView.setVisibility(8);
                return;
            }
            return;
        }
        ItemViewHolder itemViewHolder2 = (ItemViewHolder) viewHolder;
        Integer num2 = this.f42801b.get(i11);
        itemViewHolder2.f42807b.setColorFilter(ds.a.o(num2.intValue()));
        itemViewHolder2.f42808c.setText(String.valueOf(i11 + 1));
        itemViewHolder2.f42806a.setText(String.format("%d%%", num2));
        itemViewHolder2.f42810e.setVisibility(0);
        itemViewHolder2.f42809d.setVisibility(8);
        itemViewHolder2.f42811f.setVisibility(0);
        itemViewHolder2.f42810e.setOnTouchListener(new a(itemViewHolder2));
        itemViewHolder2.itemView.setOnLongClickListener(new b(num2, i11));
        itemViewHolder2.f42811f.setOnClickListener(new c(num2, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == R.layout.item_layout_brightness_preset ? new ItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_layout_brightness_preset, viewGroup, false)) : new h(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_layout_brightness_preset_add, viewGroup, false));
    }

    public List<Integer> s() {
        return this.f42801b;
    }

    public int t() {
        return this.f42804e;
    }

    public void u(List<Integer> list) {
        this.f42801b.clear();
        if (list != null && !list.isEmpty()) {
            this.f42801b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void v(int i11) {
        this.f42804e = i11;
        notifyDataSetChanged();
    }

    public void w(i iVar) {
        this.f42802c = iVar;
    }

    public void x(j jVar) {
        this.f42805f = jVar;
    }

    public void y(k kVar) {
        this.f42803d = kVar;
    }

    @Override // lp.s
    public void d(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // lp.s
    public void e(RecyclerView.ViewHolder viewHolder) {
    }
}
