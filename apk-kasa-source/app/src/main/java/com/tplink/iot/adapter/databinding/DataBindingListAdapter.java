package com.tplink.iot.adapter.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import gp.a;
import gp.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.q;

/* JADX INFO: compiled from: Adapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002(MB5\u0012\u0006\u0010*\u001a\u00020\u0007\u0012\u0006\u0010.\u001a\u00020+\u0012\b\b\u0002\u00100\u001a\u00020+\u0012\u0012\u00106\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c01\"\u00020\u001c¢\u0006\u0004\bK\u0010LJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J\u000e\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0003J\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0007H\u0016J&\u0010\u001e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u000e\u0010\"\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 J\u0010\u0010%\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010#J\u0010\u0010&\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010#J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016R\u0014\u0010*\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001f\u00106\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u0010)R\u0014\u0010:\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u0010)R\u0018\u0010=\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00070@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001e\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010ER\u001c\u0010G\u001a\b\u0012\u0002\b\u0003\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010ER\u0016\u0010H\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010)R\u0016\u0010I\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010-R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010J¨\u0006N"}, d2 = {"Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter$ViewHolder;", "Lpf0/j;", "t", "", "o", "", "position", "q", "p", "r", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "z", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "B", "s", "n", "Landroid/view/ViewGroup;", "parent", "viewType", "w", "getItemCount", "pos", "u", "", "", "payloads", "v", "getItemViewType", "Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;", "observer", "registerAdapterDataObserver", "Landroid/view/View;", "view", "y", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "x", "a", "I", "layoutId", "", "b", "[I", "variableIds", "c", "identifyIds", "", "d", "[Ljava/lang/Object;", "getVariable", "()[Ljava/lang/Object;", "variable", "e", "itemTypeFooterView", "f", "itemTypeHeaderView", "g", "Landroid/view/View;", "mFooterView", "i", "mHeaderView", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "headerViewNum", "Ljava/util/ArrayList;", "Ljava/util/ArrayList;", "localDataList", "externalDataList", "itemCount", "identifyIdsIndex", "Landroidx/lifecycle/LifecycleOwner;", "<init>", "(I[I[I[Ljava/lang/Object;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class DataBindingListAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f23802w = a.f76743f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static int f23803x = a.f76738a;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int layoutId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int[] variableIds;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int[] identifyIds;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Object[] variable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int itemTypeFooterView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int itemTypeHeaderView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private View mFooterView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private View mHeaderView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> headerViewNum;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private ArrayList<Object> localDataList;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private ArrayList<?> externalDataList;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int itemCount;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int[] identifyIdsIndex;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private LifecycleOwner lifecycleOwner;

    /* JADX INFO: compiled from: Adapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/databinding/ViewDataBinding;", "a", "Landroidx/databinding/ViewDataBinding;", "k", "()Landroidx/databinding/ViewDataBinding;", "dataBinding", "<init>", "(Landroidx/databinding/ViewDataBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ViewDataBinding dataBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ViewDataBinding dataBinding) {
            super(dataBinding.getRoot());
            j.h(dataBinding, "dataBinding");
            this.dataBinding = dataBinding;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ViewDataBinding getDataBinding() {
            return this.dataBinding;
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.adapter.databinding.DataBindingListAdapter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Adapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter$a;", "", "", "positionBRId", "I", "a", "()I", "setPositionBRId", "(I)V", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final int a() {
            return DataBindingListAdapter.f23803x;
        }

        private Companion() {
        }
    }

    public DataBindingListAdapter(int i11, int[] variableIds, int[] identifyIds, Object... variable) {
        j.h(variableIds, "variableIds");
        j.h(identifyIds, "identifyIds");
        j.h(variable, "variable");
        this.layoutId = i11;
        this.variableIds = variableIds;
        this.identifyIds = identifyIds;
        this.variable = variable;
        this.itemTypeFooterView = 2147483645;
        this.itemTypeHeaderView = 2147483644;
        this.headerViewNum = new MutableLiveData<>();
        this.localDataList = new ArrayList<>();
        ArrayList<?> arrayListE = r.e(Arrays.copyOf(variable, variable.length));
        this.externalDataList = arrayListE;
        j.e(arrayListE);
        g.f(arrayListE, this.localDataList);
        if (identifyIds.length == 0) {
            int length = variableIds.length;
            int[] iArr = new int[length];
            for (int i12 = 0; i12 < length; i12++) {
                iArr[i12] = i12;
            }
            this.identifyIdsIndex = iArr;
        } else {
            this.identifyIdsIndex = new int[identifyIds.length];
            int length2 = identifyIds.length;
            for (int i13 = 0; i13 < length2; i13++) {
                int[] iArr2 = this.identifyIdsIndex;
                int[] iArr3 = this.variableIds;
                int length3 = iArr3.length;
                int i14 = 0;
                while (true) {
                    if (i14 >= length3) {
                        i14 = -1;
                        break;
                    } else if (iArr3[i14] == this.identifyIds[i13]) {
                        break;
                    } else {
                        i14++;
                    }
                }
                iArr2[i13] = i14;
            }
        }
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: com.tplink.iot.adapter.databinding.DataBindingListAdapter.3
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                super.onChanged();
                DataBindingListAdapter.this.n();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i15, int i16) {
                super.onItemRangeChanged(i15, i16);
                DataBindingListAdapter.this.n();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int i15, int i16) {
                super.onItemRangeInserted(i15, i16);
                DataBindingListAdapter.this.n();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeMoved(int i15, int i16, int i17) {
                super.onItemRangeMoved(i15, i16, i17);
                DataBindingListAdapter.this.n();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int i15, int i16) {
                super.onItemRangeRemoved(i15, i16);
                DataBindingListAdapter.this.n();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i15, int i16, Object obj) {
                super.onItemRangeChanged(i15, i16, obj);
                DataBindingListAdapter.this.n();
            }
        });
        t();
    }

    private final boolean o() {
        return this.mFooterView != null;
    }

    private final boolean p() {
        return this.mHeaderView != null;
    }

    private final boolean q(int position) {
        return o() && position == getItemCount() - 1;
    }

    private final boolean r(int position) {
        return p() && position == 0;
    }

    private final void t() {
        this.itemCount = 0;
        for (int i11 : this.identifyIdsIndex) {
            int iD = g.d(this.localDataList.get(i11));
            if (iD > this.itemCount) {
                this.itemCount = iD;
            }
        }
    }

    private final void z(RecyclerView.ViewHolder viewHolder) {
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }

    public final void A(View view) {
        byte b11;
        View view2 = this.mHeaderView;
        if (view2 == null && view != null) {
            b11 = 1;
        } else if (view2 != null && view == null) {
            b11 = -1;
        } else if (view2 == null && view == null) {
            return;
        } else {
            b11 = 0;
        }
        this.mHeaderView = view;
        if (b11 == -1) {
            notifyItemRemoved(0);
        } else if (b11 != 1) {
            notifyItemChanged(0);
        } else {
            notifyItemInserted(0);
        }
        if (b11 == -1) {
            this.headerViewNum.setValue(0);
        } else {
            if (b11 != 1) {
                return;
            }
            this.headerViewNum.setValue(1);
        }
    }

    public final void B(LifecycleOwner lifecycleOwner) {
        j.h(lifecycleOwner, "lifecycleOwner");
        this.lifecycleOwner = lifecycleOwner;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        boolean zP = p();
        return (zP ? 1 : 0) + this.itemCount + (o() ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return r(position) ? this.itemTypeHeaderView : q(position) ? this.itemTypeFooterView : super.getItemViewType(position);
    }

    public final void n() {
        int iHashCode = this.localDataList.hashCode();
        ArrayList<?> arrayList = this.externalDataList;
        if (iHashCode != (arrayList != null ? arrayList.hashCode() : 0)) {
            ArrayList<?> arrayList2 = this.externalDataList;
            j.e(arrayList2);
            g.f(arrayList2, this.localDataList);
            t();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void registerAdapterDataObserver(RecyclerView.AdapterDataObserver observer) {
        j.h(observer, "observer");
        super.registerAdapterDataObserver(new DislocationNotifyObserver(observer, this.headerViewNum));
    }

    public final void s() {
        ArrayList<Object> arrayList = this.localDataList;
        ArrayList<?> arrayList2 = this.externalDataList;
        j.e(arrayList2);
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffCallBack(arrayList, arrayList2, this.identifyIdsIndex), true);
        j.g(diffResultCalculateDiff, "calculateDiff(\n         …           true\n        )");
        n();
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        j.h(holder, "holder");
        if (r(i11) || q(i11)) {
            return;
        }
        int i12 = i11 - (p() ? 1 : 0);
        if (f23803x != -1) {
            holder.getDataBinding().setVariable(f23803x, Integer.valueOf(i12));
        }
        int length = this.variableIds.length;
        for (int i13 = 0; i13 < length; i13++) {
            holder.getDataBinding().setVariable(this.variableIds[i13], g.c(this.localDataList.get(i13), i12));
        }
        holder.getDataBinding().executePendingBindings();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11, List<Object> payloads) {
        j.h(holder, "holder");
        j.h(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i11);
            return;
        }
        int i12 = i11 - (p() ? 1 : 0);
        Object obj = payloads.get(0);
        j.f(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<*, *>");
        Map mapD = q.d(obj);
        int length = this.variableIds.length;
        for (int i13 = 0; i13 < length; i13++) {
            if (j.c(mapD.get(Integer.valueOf(i13)), Boolean.TRUE)) {
                holder.getDataBinding().setVariable(this.variableIds[i13], g.c(this.localDataList.get(i13), i12));
            }
        }
        int i14 = f23803x;
        if (i14 == -1 || !j.c(mapD.get(Integer.valueOf(i14)), Boolean.TRUE)) {
            return;
        }
        holder.getDataBinding().setVariable(f23803x, Integer.valueOf(i12));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ViewHolder viewHolder;
        j.h(parent, "parent");
        if (viewType == this.itemTypeHeaderView) {
            if (this.mHeaderView == null) {
                throw new RuntimeException("HeaderView is Null!!");
            }
            View view = this.mHeaderView;
            j.e(view);
            ViewDataBinding viewDataBindingBind = DataBindingUtil.bind(view);
            j.e(viewDataBindingBind);
            viewHolder = new ViewHolder(viewDataBindingBind);
        } else if (viewType != this.itemTypeFooterView) {
            ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), this.layoutId, parent, false);
            j.g(viewDataBindingInflate, "inflate(\n               …                   false)");
            LifecycleOwner lifecycleOwner = this.lifecycleOwner;
            if (lifecycleOwner != null) {
                viewDataBindingInflate.setLifecycleOwner(lifecycleOwner);
            }
            viewHolder = new ViewHolder(viewDataBindingInflate);
        } else {
            if (this.mFooterView == null) {
                throw new RuntimeException("FooterView is Null!!");
            }
            View view2 = this.mFooterView;
            j.e(view2);
            ViewDataBinding viewDataBindingBind2 = DataBindingUtil.bind(view2);
            j.e(viewDataBindingBind2);
            viewHolder = new ViewHolder(viewDataBindingBind2);
        }
        if (f23802w != -1) {
            viewHolder.getDataBinding().setVariable(f23802w, viewHolder);
        }
        return viewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(ViewHolder holder) {
        j.h(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (q(holder.getLayoutPosition())) {
            z(holder);
        }
    }

    public final void y(View view) {
        View view2 = this.mFooterView;
        byte b11 = (view2 != null || view == null) ? (view2 == null || view != null) ? (byte) 0 : (byte) -1 : (byte) 1;
        this.mFooterView = view;
        if (b11 == -1) {
            notifyItemRemoved(getItemCount() - 1);
        } else if (b11 != 1) {
            notifyItemChanged(getItemCount() - 1);
        } else {
            notifyItemInserted(getItemCount() - 1);
        }
    }
}
