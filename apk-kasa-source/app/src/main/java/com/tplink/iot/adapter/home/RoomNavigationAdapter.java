package com.tplink.iot.adapter.home;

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
import com.tplink.iot.adapter.home.RoomNavigationAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import lp.s;

/* JADX INFO: loaded from: classes4.dex */
public class RoomNavigationAdapter extends RecyclerView.Adapter<ItemViewHolder> implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f24322c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f24324e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24320a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<nt.a> f24321b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24323d = -1;

    public class ItemViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f24327c;

        public ItemViewHolder(View view) {
            super(view);
            this.f24325a = (TextView) view.findViewById(R.id.tv_room_name);
            this.f24326b = (TextView) view.findViewById(R.id.tv_room_numbers);
            this.f24327c = (ImageView) view.findViewById(R.id.right_icon);
        }
    }

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nt.a f24330b;

        a(int i11, nt.a aVar) {
            this.f24329a = i11;
            this.f24330b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RoomNavigationAdapter.this.f24320a != 0 || RoomNavigationAdapter.this.f24324e == null) {
                return;
            }
            RoomNavigationAdapter.this.f24324e.Z7(this.f24329a, this.f24330b);
        }
    }

    class b implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ItemViewHolder f24332a;

        b(ItemViewHolder itemViewHolder) {
            this.f24332a = itemViewHolder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || RoomNavigationAdapter.this.f24320a != 1 || RoomNavigationAdapter.this.f24324e == null) {
                return false;
            }
            RoomNavigationAdapter.this.f24324e.Wd(this.f24332a);
            return true;
        }
    }

    public interface c {
        void Wd(ItemViewHolder itemViewHolder);

        void Z7(int i11, nt.a aVar);
    }

    public RoomNavigationAdapter(Activity activity) {
        this.f24322c = activity;
    }

    private static String p(Context context, int i11) {
        if (i11 <= 0) {
            return context.getResources().getString(R.string.no_device);
        }
        if (i11 == 1) {
            return context.getResources().getString(R.string.smart_device, i11 + "");
        }
        return context.getResources().getString(R.string.smart_devices, i11 + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(ItemViewHolder itemViewHolder) {
        itemViewHolder.itemView.setFocusable(true);
        itemViewHolder.itemView.setFocusableInTouchMode(true);
        itemViewHolder.itemView.requestFocus();
    }

    @Override // lp.s
    public void S(int i11, int i12) {
        List<nt.a> list = this.f24321b;
        if (list == null || list.size() <= 1 || i11 == i12 || i11 < 0 || i11 >= this.f24321b.size() || i12 < 0 || i12 >= this.f24321b.size()) {
            return;
        }
        Collections.swap(this.f24321b, i11, i12);
        notifyItemMoved(i11, i12);
    }

    @Override // lp.s
    public void d(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder != null) {
            int adapterPosition = viewHolder.getAdapterPosition() + 1;
            this.f24323d = viewHolder.getAdapterPosition();
            viewHolder.itemView.announceForAccessibility(this.f24322c.getString(R.string.talkback_move_end_position, String.valueOf(adapterPosition)));
        }
        if (u.a(this.f24322c)) {
            notifyDataSetChanged();
        }
    }

    @Override // lp.s
    public void e(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder != null) {
            viewHolder.itemView.announceForAccessibility(this.f24322c.getString(R.string.talkback_move_start_position, String.valueOf(viewHolder.getAdapterPosition() + 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<nt.a> list = this.f24321b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // lp.s
    public boolean i() {
        return this.f24320a == 1;
    }

    public List<String> q() {
        ArrayList arrayList = new ArrayList();
        Iterator<nt.a> it = this.f24321b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c());
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull final ItemViewHolder itemViewHolder, int i11) {
        nt.a aVar = this.f24321b.get(i11);
        itemViewHolder.f24325a.setText(aVar.a());
        itemViewHolder.f24326b.setText(p(this.f24322c, aVar.b()));
        itemViewHolder.itemView.setContentDescription(this.f24322c.getString(R.string.talkback_device_type_reorder, String.format("%s, %s", itemViewHolder.f24325a.getText().toString(), itemViewHolder.f24326b.getText().toString())) + this.f24322c.getString(R.string.talkback_in_list_position, String.valueOf(i11 + 1), String.valueOf(this.f24321b.size())));
        if (i11 == this.f24323d) {
            itemViewHolder.itemView.post(new Runnable() { // from class: lp.t
                @Override // java.lang.Runnable
                public final void run() {
                    RoomNavigationAdapter.r(itemViewHolder);
                }
            });
        }
        if (this.f24320a == 0) {
            itemViewHolder.f24327c.setImageResource(2131233035);
            itemViewHolder.f24327c.setVisibility(4);
        } else {
            itemViewHolder.f24327c.setImageResource(R.mipmap.icon_sort_drag_handle);
            itemViewHolder.f24327c.setVisibility(0);
        }
        itemViewHolder.itemView.setOnClickListener(new a(i11, aVar));
        itemViewHolder.f24327c.setOnTouchListener(new b(itemViewHolder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_home_room_navigation_layout, viewGroup, false));
    }

    public void u(List<nt.a> list) {
        this.f24321b.clear();
        if (list != null && !list.isEmpty()) {
            this.f24321b.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void v(int i11) {
        this.f24320a = i11;
        notifyDataSetChanged();
    }

    public void w(c cVar) {
        this.f24324e = cVar;
    }
}
