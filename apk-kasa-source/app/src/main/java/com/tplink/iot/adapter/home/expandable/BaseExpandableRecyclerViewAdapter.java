package com.tplink.iot.adapter.home.expandable;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter.BaseGroupViewHolder;
import com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseExpandableRecyclerViewAdapter<GroupBean extends f<ChildBean>, ChildBean, GroupViewHolder extends BaseGroupViewHolder, ChildViewHolder extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f24339d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<GroupBean> f24340a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g<GroupBean, ChildBean> f24341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24342c;

    public static abstract class BaseGroupViewHolder extends RecyclerView.ViewHolder {
        public BaseGroupViewHolder(View view) {
            super(view);
        }

        protected abstract void k(RecyclerView.Adapter adapter, boolean z11);
    }

    class a extends RecyclerView.AdapterDataObserver {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < BaseExpandableRecyclerViewAdapter.this.s(); i11++) {
                f fVarU = BaseExpandableRecyclerViewAdapter.this.u(i11);
                if (BaseExpandableRecyclerViewAdapter.this.f24340a.contains(fVarU)) {
                    arrayList.add(fVarU);
                }
            }
            BaseExpandableRecyclerViewAdapter.this.f24340a.clear();
            BaseExpandableRecyclerViewAdapter.this.f24340a.addAll(arrayList);
        }
    }

    class b implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f24344a;

        b(f fVar) {
            this.f24344a = fVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (BaseExpandableRecyclerViewAdapter.this.f24341b != null) {
                return BaseExpandableRecyclerViewAdapter.this.f24341b.l(this.f24344a);
            }
            return false;
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseGroupViewHolder f24346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f24347b;

        c(BaseGroupViewHolder baseGroupViewHolder, f fVar) {
            this.f24346a = baseGroupViewHolder;
            this.f24347b = fVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BaseExpandableRecyclerViewAdapter.this.f24341b != null) {
                BaseExpandableRecyclerViewAdapter.this.f24341b.k(view, this.f24346a.getAdapterPosition(), this.f24347b);
            }
        }
    }

    class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f24349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseGroupViewHolder f24350b;

        d(f fVar, BaseGroupViewHolder baseGroupViewHolder) {
            this.f24349a = fVar;
            this.f24350b = baseGroupViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zContains = BaseExpandableRecyclerViewAdapter.this.f24340a.contains(this.f24349a);
            if (BaseExpandableRecyclerViewAdapter.this.f24341b == null || !BaseExpandableRecyclerViewAdapter.this.f24341b.h(this.f24349a, zContains)) {
                int adapterPosition = this.f24350b.getAdapterPosition();
                this.f24350b.k(BaseExpandableRecyclerViewAdapter.this, !zContains);
                if (zContains) {
                    BaseExpandableRecyclerViewAdapter.this.f24340a.remove(this.f24349a);
                    BaseExpandableRecyclerViewAdapter.this.notifyItemRangeRemoved(adapterPosition + 1, this.f24349a.getChildCount());
                } else {
                    BaseExpandableRecyclerViewAdapter.this.f24340a.add(this.f24349a);
                    BaseExpandableRecyclerViewAdapter.this.notifyItemRangeInserted(adapterPosition + 1, this.f24349a.getChildCount());
                }
            }
        }
    }

    class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f24353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f24354c;

        e(int i11, f fVar, Object obj) {
            this.f24352a = i11;
            this.f24353b = fVar;
            this.f24354c = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BaseExpandableRecyclerViewAdapter.this.f24341b != null) {
                BaseExpandableRecyclerViewAdapter.this.f24341b.c(view, this.f24352a, this.f24353b, this.f24354c);
            }
        }
    }

    public interface f<ChildBean> {
        boolean a();

        ChildBean getChildAt(int i11);

        int getChildCount();
    }

    public interface g<GroupBean extends f, ChildBean> {
        void c(View view, int i11, GroupBean groupbean, ChildBean childbean);

        boolean h(GroupBean groupbean, boolean z11);

        void k(View view, int i11, GroupBean groupbean);

        boolean l(GroupBean groupbean);
    }

    public BaseExpandableRecyclerViewAdapter() {
        registerAdapterDataObserver(new a());
    }

    protected void A(GroupViewHolder groupviewholder, GroupBean groupbean, boolean z11, List<Object> list) {
        z(groupviewholder, groupbean, z11);
    }

    public abstract ChildViewHolder B(ViewGroup viewGroup, int i11);

    public abstract GroupViewHolder C(ViewGroup viewGroup, int i11);

    protected final int[] D(int i11) {
        int[] iArr = {-1, -1};
        int iS = s();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i12 >= iS) {
                break;
            }
            if (i13 == i11) {
                iArr[0] = i12;
                iArr[1] = -1;
                break;
            }
            f fVarU = u(i12);
            if (this.f24340a.contains(fVarU)) {
                int childCount = fVarU.getChildCount();
                int i14 = i11 - i13;
                if (childCount >= i14) {
                    iArr[0] = i12;
                    iArr[1] = i14 - 1;
                    break;
                }
                i13 += childCount;
            }
            i13++;
            i12++;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int iS = s();
        this.f24342c = false;
        for (GroupBean groupbean : this.f24340a) {
            if (t(groupbean) < 0) {
                Log.e("BaseExpandableRecyclerV", "invalid index in expandgroupList : " + groupbean);
            } else {
                iS += groupbean.getChildCount();
            }
        }
        return iS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i11) {
        int iR;
        int i12;
        if (this.f24342c) {
            return 1073741824;
        }
        int[] iArrD = D(i11);
        f fVarU = u(iArrD[0]);
        int i13 = iArrD[1];
        if (i13 < 0) {
            iR = v(fVarU);
            if ((iR & 2013265920) != 0) {
                throw new IllegalStateException(String.format(Locale.getDefault(), "GroupType [%d] conflits with MASK [%d]", Integer.valueOf(iR), 2013265920));
            }
            i12 = 268435456;
        } else {
            iR = r(fVarU, fVarU.getChildAt(i13));
            if ((iR & 2013265920) != 0) {
                throw new IllegalStateException(String.format(Locale.getDefault(), "ChildType [%d] conflits with MASK [%d]", Integer.valueOf(iR), 2013265920));
            }
            i12 = 134217728;
        }
        return iR | i12;
    }

    protected void o(ChildViewHolder childviewholder, GroupBean groupbean, ChildBean childbean, List<Object> list) {
        y(childviewholder, groupbean, childbean, list);
        childviewholder.itemView.setOnClickListener(new e(childviewholder.getAdapterPosition(), groupbean, childbean));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        onBindViewHolder(viewHolder, i11, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        int i12 = 2013265920 & i11;
        if (i12 == 134217728) {
            return B(viewGroup, i11 ^ 134217728);
        }
        if (i12 == 268435456) {
            return C(viewGroup, i11 ^ 268435456);
        }
        if (i12 == 536870912 || i12 == 1073741824) {
            throw null;
        }
        throw new IllegalStateException(String.format(Locale.getDefault(), "Illegal view type : viewType[%d]", Integer.valueOf(i11)));
    }

    protected void p(GroupViewHolder groupviewholder, GroupBean groupbean, List<Object> list) {
        if (list == null || list.size() == 0) {
            groupviewholder.itemView.setOnLongClickListener(new b(groupbean));
            if (groupbean.a()) {
                groupviewholder.itemView.setOnClickListener(new d(groupbean, groupviewholder));
            } else {
                groupviewholder.itemView.setOnClickListener(new c(groupviewholder, groupbean));
            }
            z(groupviewholder, groupbean, w(groupbean));
            return;
        }
        if (list.contains(f24339d)) {
            groupviewholder.k(this, w(groupbean));
            if (list.size() == 1) {
                return;
            }
        }
        A(groupviewholder, groupbean, w(groupbean), list);
    }

    public final int q(int i11) {
        int childCount = i11;
        for (GroupBean groupbean : this.f24340a) {
            if (t(groupbean) >= 0 && t(groupbean) < i11) {
                childCount += groupbean.getChildCount();
            }
        }
        return childCount;
    }

    protected int r(GroupBean groupbean, ChildBean childbean) {
        return 0;
    }

    public abstract int s();

    public final int t(@NonNull GroupBean groupbean) {
        for (int i11 = 0; i11 < s(); i11++) {
            if (groupbean.equals(u(i11))) {
                return i11;
            }
        }
        return -1;
    }

    public abstract GroupBean u(int i11);

    protected int v(GroupBean groupbean) {
        return 0;
    }

    public final boolean w(GroupBean groupbean) {
        return this.f24340a.contains(groupbean);
    }

    public abstract void x(ChildViewHolder childviewholder, GroupBean groupbean, ChildBean childbean);

    protected void y(ChildViewHolder childviewholder, GroupBean groupbean, ChildBean childbean, List<Object> list) {
        x(childviewholder, groupbean, childbean);
    }

    public abstract void z(GroupViewHolder groupviewholder, GroupBean groupbean, boolean z11);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11, List<Object> list) {
        int itemViewType = viewHolder.getItemViewType() & 2013265920;
        if (itemViewType == 134217728) {
            int[] iArrD = D(i11);
            f fVarU = u(iArrD[0]);
            o(viewHolder, fVarU, fVarU.getChildAt(iArrD[1]), list);
        } else if (itemViewType == 268435456) {
            p((BaseGroupViewHolder) viewHolder, u(D(i11)[0]), list);
        } else {
            if (itemViewType != 536870912 && itemViewType != 1073741824) {
                throw new IllegalStateException(String.format(Locale.getDefault(), "Illegal view type : position [%d] ,itemViewType[%d]", Integer.valueOf(i11), Integer.valueOf(viewHolder.getItemViewType())));
            }
            throw null;
        }
    }
}
