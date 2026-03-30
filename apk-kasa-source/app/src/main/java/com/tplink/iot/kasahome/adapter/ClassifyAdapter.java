package com.tplink.iot.kasahome.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.util.e;
import com.tplink.iot.kasahome.adapter.ClassifyAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.u;
import com.tplink.libtpnetwork.enumerate.EnumClassifyType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import lp.s;

/* JADX INFO: loaded from: classes4.dex */
public class ClassifyAdapter extends RecyclerView.Adapter<ItemViewHolder> implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f45677b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f45679d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<EnumClassifyType> f45676a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45678c = -1;

    public class ItemViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f45680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f45681b;

        public ItemViewHolder(View view) {
            super(view);
            this.f45680a = (TextView) view.findViewById(R.id.tv_room_name);
            this.f45681b = (ImageView) view.findViewById(R.id.right_icon);
        }
    }

    class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ItemViewHolder f45683a;

        a(ItemViewHolder itemViewHolder) {
            this.f45683a = itemViewHolder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || ClassifyAdapter.this.f45679d == null) {
                return false;
            }
            ClassifyAdapter.this.f45679d.J6(this.f45683a);
            return true;
        }
    }

    public interface b {
        void J6(ItemViewHolder itemViewHolder);
    }

    public ClassifyAdapter(Context context) {
        this.f45677b = context;
    }

    private static int o(EnumClassifyType enumClassifyType) {
        return e.a(enumClassifyType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(ItemViewHolder itemViewHolder) {
        itemViewHolder.itemView.setFocusable(true);
        itemViewHolder.itemView.setFocusableInTouchMode(true);
        itemViewHolder.itemView.requestFocus();
    }

    @Override // lp.s
    public void S(int i11, int i12) {
        List<EnumClassifyType> list = this.f45676a;
        if (list == null || list.size() <= 1 || i11 == i12 || i11 < 0 || i11 >= this.f45676a.size() || i12 < 0 || i12 >= this.f45676a.size()) {
            return;
        }
        Collections.swap(this.f45676a, i11, i12);
        notifyItemMoved(i11, i12);
    }

    @Override // lp.s
    public void d(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder != null) {
            int adapterPosition = viewHolder.getAdapterPosition() + 1;
            this.f45678c = viewHolder.getAdapterPosition();
            viewHolder.itemView.announceForAccessibility(this.f45677b.getString(R.string.talkback_move_end_position, String.valueOf(adapterPosition)));
        }
        if (u.a(this.f45677b)) {
            notifyDataSetChanged();
        }
    }

    @Override // lp.s
    public void e(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder != null) {
            viewHolder.itemView.announceForAccessibility(this.f45677b.getString(R.string.talkback_move_start_position, String.valueOf(viewHolder.getAdapterPosition() + 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<EnumClassifyType> list = this.f45676a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // lp.s
    /* JADX INFO: renamed from: i */
    public boolean getMSortable() {
        return true;
    }

    public List<EnumClassifyType> p() {
        return new ArrayList(this.f45676a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull final ItemViewHolder itemViewHolder, int i11) {
        EnumClassifyType enumClassifyType = this.f45676a.get(i11);
        itemViewHolder.f45680a.setText(this.f45677b.getString(o(enumClassifyType)).toUpperCase(Locale.getDefault()));
        itemViewHolder.f45681b.setImageResource(2131233315);
        View view = itemViewHolder.itemView;
        StringBuilder sb2 = new StringBuilder();
        Context context = this.f45677b;
        sb2.append(context.getString(R.string.talkback_device_type_reorder, context.getString(o(enumClassifyType))));
        sb2.append(this.f45677b.getString(R.string.talkback_in_list_position, String.valueOf(i11 + 1), String.valueOf(this.f45676a.size())));
        view.setContentDescription(sb2.toString());
        if (i11 == this.f45678c) {
            itemViewHolder.itemView.post(new Runnable() { // from class: ws.a
                @Override // java.lang.Runnable
                public final void run() {
                    ClassifyAdapter.q(itemViewHolder);
                }
            });
        }
        itemViewHolder.f45681b.setOnTouchListener(new a(itemViewHolder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_home_room_navigation_layout, viewGroup, false));
    }

    public void t(List<EnumClassifyType> list) {
        this.f45676a.clear();
        if (list != null && !list.isEmpty()) {
            this.f45676a.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void u(b bVar) {
        this.f45679d = bVar;
    }
}
