package com.tplink.hellotp.features.activitycenterold.list;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView;
import com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemView;
import com.tplink.hellotp.features.activitycenterold.list.items.noeventplaceholder.NoEventPlaceHolderItemView;
import com.tplink.hellotp.util.r;
import i9.e;
import java.util.ArrayList;
import java.util.List;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityListAdapter extends RecyclerView.Adapter<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<fa.b> f11521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i9.a f11522b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f11524d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11523c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f11525e = new ArrayList();

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ fa.b f11526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f11527b;

        a(fa.b bVar, c cVar) {
            this.f11526a = bVar;
            this.f11527b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ActivityListAdapter.this.f11523c) {
                this.f11526a.b(!r3.getIsSelected());
                ((AbstractEventNotificationItemView) this.f11527b.itemView).f();
                if (!this.f11526a.getIsSelected()) {
                    ActivityListAdapter.this.f11525e.remove(this.f11526a.getId());
                    if (ActivityListAdapter.this.f11524d != null) {
                        ActivityListAdapter.this.f11524d.P9(false, ActivityListAdapter.this.f11525e);
                        return;
                    }
                    return;
                }
                if (!ActivityListAdapter.this.f11525e.contains(this.f11526a.getId())) {
                    ActivityListAdapter.this.f11525e.add(this.f11526a.getId());
                }
                if (ActivityListAdapter.this.f11524d != null) {
                    ActivityListAdapter.this.f11524d.P9(ActivityListAdapter.this.y(), ActivityListAdapter.this.f11525e);
                }
            }
        }
    }

    class b implements CameraClipItemView.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f11529a;

        b(c cVar) {
            this.f11529a = cVar;
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.CameraClipItemView.k
        public void a(String str, String str2) {
            if (str == null) {
                return;
            }
            int adapterPosition = this.f11529a.getAdapterPosition();
            if (adapterPosition < ActivityListAdapter.this.getItemCount() && ((fa.b) ActivityListAdapter.this.f11521a.get(adapterPosition)).getId().equals(str)) {
                ActivityListAdapter.this.f11521a.remove(adapterPosition);
                ActivityListAdapter.this.notifyItemRemoved(adapterPosition);
                return;
            }
            for (int i11 = 0; i11 < ActivityListAdapter.this.f11521a.size(); i11++) {
                if (str.equals(((fa.b) ActivityListAdapter.this.f11521a.get(i11)).getId())) {
                    ActivityListAdapter.this.f11521a.remove(i11);
                    ActivityListAdapter.this.notifyItemRemoved(i11);
                    return;
                }
            }
        }
    }

    class c extends RecyclerView.ViewHolder {
        public c(View view) {
            super(view);
        }
    }

    public ActivityListAdapter(List<fa.b> list, i9.a aVar) {
        this.f11521a = list;
        this.f11522b = aVar;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private void B() {
        for (fa.b bVar : this.f11521a) {
            if (h9.b.g(bVar)) {
                bVar.b(true);
                if (!this.f11525e.contains(bVar.getId())) {
                    this.f11525e.add(bVar.getId());
                }
            }
        }
        e eVar = this.f11524d;
        if (eVar != null) {
            eVar.P9(true, this.f11525e);
        }
        notifyDataSetChanged();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private void q() {
        this.f11525e.clear();
        for (fa.b bVar : this.f11521a) {
            if (h9.b.g(bVar)) {
                bVar.b(false);
            }
        }
        e eVar = this.f11524d;
        if (eVar != null) {
            eVar.P9(false, this.f11525e);
        }
        notifyDataSetChanged();
    }

    private View x(ViewGroup viewGroup, int i11) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new c(x(viewGroup, i11));
    }

    public void C() {
        if (y()) {
            q();
        } else {
            B();
        }
    }

    public void D(List<fa.b> list) {
        e eVar;
        if (list != null) {
            if (this.f11523c) {
                for (fa.b bVar : list) {
                    bVar.e(true);
                    if (this.f11525e.contains(bVar.getId())) {
                        bVar.b(true);
                    }
                }
            }
            this.f11521a = list;
            if (!this.f11523c || (eVar = this.f11524d) == null) {
                return;
            }
            eVar.P9(y(), this.f11525e);
        }
    }

    public void E(e eVar) {
        this.f11524d = eVar;
    }

    public void F(boolean z11) {
        this.f11523c = z11;
        for (fa.b bVar : this.f11521a) {
            if (h9.b.g(bVar)) {
                bVar.e(this.f11523c);
            }
            if (!this.f11523c) {
                bVar.b(false);
            }
        }
        if (!this.f11523c) {
            this.f11525e.clear();
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f11521a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        try {
            return ActivityItemViewTypeResolver.a(this.f11521a.get(i11).getClass());
        } catch (IndexOutOfBoundsException e11) {
            r.c(ActivityListAdapter.class.getSimpleName(), "bind view failed, ", e11);
            return j.view_item_notificaion_no_event;
        }
    }

    public int r(String str) {
        for (int i11 = 0; i11 < this.f11521a.size(); i11++) {
            if (str.equals(this.f11521a.get(i11).getEventId())) {
                return i11;
            }
        }
        return -1;
    }

    public List<String> s() {
        ArrayList arrayList = new ArrayList();
        List<fa.b> list = this.f11521a;
        if (list != null) {
            for (fa.b bVar : list) {
                if (h9.b.g(bVar) && bVar.getIsSelected()) {
                    arrayList.add(bVar.getId());
                }
            }
        }
        return arrayList;
    }

    public List<fa.b> t() {
        return this.f11521a;
    }

    @Nullable
    public fa.b u() {
        if (this.f11521a.isEmpty()) {
            return null;
        }
        return this.f11521a.get(0);
    }

    @Nullable
    public fa.b v() {
        if (this.f11521a.isEmpty()) {
            return null;
        }
        return this.f11521a.get(r0.size() - 1);
    }

    public List<String> w() {
        return this.f11525e;
    }

    public boolean y() {
        List<fa.b> list = this.f11521a;
        if (list == null) {
            return false;
        }
        for (fa.b bVar : list) {
            if (h9.b.g(bVar) && !bVar.getIsSelected()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i11) {
        try {
            fa.b bVar = this.f11521a.get(i11);
            ((com.tplink.hellotp.features.activitycenterold.list.items.base.a) cVar.itemView).c(bVar);
            ((com.tplink.hellotp.features.activitycenterold.list.items.base.a) cVar.itemView).setDelegate(this.f11522b);
            View view = cVar.itemView;
            if (view instanceof NoEventPlaceHolderItemView) {
                return;
            }
            view.setOnClickListener(new a(bVar, cVar));
            View view2 = cVar.itemView;
            if (view2 instanceof CameraClipItemView) {
                ((CameraClipItemView) view2).setOnNotificationOperatedListener(new b(cVar));
            }
        } catch (ClassCastException | IndexOutOfBoundsException e11) {
            r.c(ActivityListAdapter.class.getSimpleName(), "bind view failed, ", e11);
        }
    }
}
