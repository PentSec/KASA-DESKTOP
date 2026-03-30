package com.chad.library.adapter.base;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BaseBinderAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001/B\u0019\u0012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010+¢\u0006\u0004\b-\u0010.J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J&\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001e\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0014J\u0018\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u0014\u0010\u001d\u001a\u00020\u00062\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0004J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0003H\u0014J\u0018\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0014RH\u0010$\u001a6\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010!0 j\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010!`\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#R8\u0010&\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\u0004\u0012\u00020\u00060 j\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\u0004\u0012\u00020\u0006`\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R$\u0010*\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\u00100'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u00060"}, d2 = {"Lcom/chad/library/adapter/base/BaseBinderAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "b0", "holder", "item", "Lpf0/j;", "t", "", "payloads", "u", "Lcom/chad/library/adapter/base/binder/BaseItemBinder;", "F0", "G0", "position", "B", "viewHolder", "q", "e0", "I0", "", "H0", "Ljava/lang/Class;", "clazz", "E0", "B0", "y0", "Ljava/util/HashMap;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "classDiffMap", "H", "mTypeMap", "Landroid/util/SparseArray;", "I", "Landroid/util/SparseArray;", "mBinderArray", "", "list", "<init>", "(Ljava/util/List;)V", "a", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
public class BaseBinderAdapter extends BaseQuickAdapter<Object, BaseViewHolder> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final HashMap<Class<?>, DiffUtil.ItemCallback<Object>> classDiffMap;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final HashMap<Class<?>, Integer> mTypeMap;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final SparseArray<BaseItemBinder<Object, ?>> mBinderArray;

    /* JADX INFO: compiled from: BaseBinderAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0017J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"Lcom/chad/library/adapter/base/BaseBinderAdapter$a;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "", "oldItem", "newItem", "", "areItemsTheSame", "areContentsTheSame", "getChangePayload", "<init>", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
    private final class a extends DiffUtil.ItemCallback<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseBinderAdapter f3519a;

        public a(BaseBinderAdapter this$0) {
            j.h(this$0, "this$0");
            this.f3519a = this$0;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        @SuppressLint({"DiffUtilEquals"})
        public boolean areContentsTheSame(Object oldItem, Object newItem) {
            DiffUtil.ItemCallback itemCallback;
            j.h(oldItem, "oldItem");
            j.h(newItem, "newItem");
            if (!j.c(oldItem.getClass(), newItem.getClass()) || (itemCallback = (DiffUtil.ItemCallback) this.f3519a.classDiffMap.get(oldItem.getClass())) == null) {
                return true;
            }
            return itemCallback.areContentsTheSame(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(Object oldItem, Object newItem) {
            DiffUtil.ItemCallback itemCallback;
            j.h(oldItem, "oldItem");
            j.h(newItem, "newItem");
            return (!j.c(oldItem.getClass(), newItem.getClass()) || (itemCallback = (DiffUtil.ItemCallback) this.f3519a.classDiffMap.get(oldItem.getClass())) == null) ? j.c(oldItem, newItem) : itemCallback.areItemsTheSame(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public Object getChangePayload(Object oldItem, Object newItem) {
            DiffUtil.ItemCallback itemCallback;
            j.h(oldItem, "oldItem");
            j.h(newItem, "newItem");
            if (!j.c(oldItem.getClass(), newItem.getClass()) || (itemCallback = (DiffUtil.ItemCallback) this.f3519a.classDiffMap.get(oldItem.getClass())) == null) {
                return null;
            }
            return itemCallback.getChangePayload(oldItem, newItem);
        }
    }

    public BaseBinderAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(BaseViewHolder viewHolder, BaseBinderAdapter this$0, BaseItemBinder provider, View v11) {
        j.h(viewHolder, "$viewHolder");
        j.h(this$0, "this$0");
        j.h(provider, "$provider");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return;
        }
        int iG = bindingAdapterPosition - this$0.G();
        j.g(v11, "v");
        provider.g(viewHolder, v11, this$0.z().get(iG), iG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C0(BaseViewHolder viewHolder, BaseBinderAdapter this$0, View it) {
        j.h(viewHolder, "$viewHolder");
        j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return;
        }
        int iG = bindingAdapterPosition - this$0.G();
        BaseItemBinder<Object, BaseViewHolder> baseItemBinderF0 = this$0.F0(viewHolder.getItemViewType());
        j.g(it, "it");
        baseItemBinderF0.i(viewHolder, it, this$0.z().get(iG), iG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D0(BaseViewHolder viewHolder, BaseBinderAdapter this$0, View it) {
        j.h(viewHolder, "$viewHolder");
        j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return false;
        }
        int iG = bindingAdapterPosition - this$0.G();
        BaseItemBinder<Object, BaseViewHolder> baseItemBinderF0 = this$0.F0(viewHolder.getItemViewType());
        j.g(it, "it");
        return baseItemBinderF0.l(viewHolder, it, this$0.z().get(iG), iG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(BaseViewHolder viewHolder, BaseBinderAdapter this$0, BaseItemBinder provider, View v11) {
        j.h(viewHolder, "$viewHolder");
        j.h(this$0, "this$0");
        j.h(provider, "$provider");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return false;
        }
        int iG = bindingAdapterPosition - this$0.G();
        j.g(v11, "v");
        return provider.h(viewHolder, v11, this$0.z().get(iG), iG);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected int B(int position) {
        return E0(z().get(position).getClass());
    }

    protected void B0(final BaseViewHolder viewHolder) {
        j.h(viewHolder, "viewHolder");
        if (getMOnItemClickListener() == null) {
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseBinderAdapter.C0(viewHolder, this, view);
                }
            });
        }
        P();
        viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chad.library.adapter.base.b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return BaseBinderAdapter.D0(viewHolder, this, view);
            }
        });
    }

    protected final int E0(Class<?> clazz) {
        j.h(clazz, "clazz");
        Integer num = this.mTypeMap.get(clazz);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException(("findViewType: ViewType: " + clazz + " Not Find!").toString());
    }

    public BaseItemBinder<Object, BaseViewHolder> F0(int viewType) {
        BaseItemBinder<Object, BaseViewHolder> baseItemBinder = (BaseItemBinder) this.mBinderArray.get(viewType);
        if (baseItemBinder != null) {
            return baseItemBinder;
        }
        throw new IllegalStateException(("getItemBinder: viewType '" + viewType + "' no such Binder found，please use addItemBinder() first!").toString());
    }

    public BaseItemBinder<Object, BaseViewHolder> G0(int viewType) {
        BaseItemBinder<Object, BaseViewHolder> baseItemBinder = (BaseItemBinder) this.mBinderArray.get(viewType);
        if (baseItemBinder != null) {
            return baseItemBinder;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public boolean onFailedToRecycleView(BaseViewHolder holder) {
        j.h(holder, "holder");
        BaseItemBinder<Object, BaseViewHolder> baseItemBinderG0 = G0(holder.getItemViewType());
        if (baseItemBinderG0 == null) {
            return false;
        }
        return baseItemBinderG0.k(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(BaseViewHolder holder) {
        j.h(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        BaseItemBinder<Object, BaseViewHolder> baseItemBinderG0 = G0(holder.getItemViewType());
        if (baseItemBinderG0 == null) {
            return;
        }
        baseItemBinderG0.n(holder);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected BaseViewHolder b0(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        BaseItemBinder<Object, BaseViewHolder> baseItemBinderF0 = F0(viewType);
        baseItemBinderF0.o(y());
        return baseItemBinderF0.j(parent, viewType);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: e0 */
    public void onViewAttachedToWindow(BaseViewHolder holder) {
        j.h(holder, "holder");
        super.onViewAttachedToWindow(holder);
        BaseItemBinder<Object, BaseViewHolder> baseItemBinderG0 = G0(holder.getItemViewType());
        if (baseItemBinderG0 == null) {
            return;
        }
        baseItemBinderG0.m(holder);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void q(BaseViewHolder viewHolder, int i11) {
        j.h(viewHolder, "viewHolder");
        super.q(viewHolder, i11);
        B0(viewHolder);
        y0(viewHolder, i11);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void t(BaseViewHolder holder, Object item) {
        j.h(holder, "holder");
        j.h(item, "item");
        F0(holder.getItemViewType()).a(holder, item);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void u(BaseViewHolder holder, Object item, List<? extends Object> payloads) {
        j.h(holder, "holder");
        j.h(item, "item");
        j.h(payloads, "payloads");
        F0(holder.getItemViewType()).b(holder, item, payloads);
    }

    protected void y0(final BaseViewHolder viewHolder, int i11) {
        j.h(viewHolder, "viewHolder");
        L();
        final BaseItemBinder<Object, BaseViewHolder> baseItemBinderF0 = F0(i11);
        Iterator<T> it = baseItemBinderF0.c().iterator();
        while (it.hasNext()) {
            View viewFindViewById = viewHolder.itemView.findViewById(((Number) it.next()).intValue());
            if (viewFindViewById != null) {
                if (!viewFindViewById.isClickable()) {
                    viewFindViewById.setClickable(true);
                }
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BaseBinderAdapter.A0(viewHolder, this, baseItemBinderF0, view);
                    }
                });
            }
        }
        M();
        final BaseItemBinder<Object, BaseViewHolder> baseItemBinderF02 = F0(i11);
        Iterator<T> it2 = baseItemBinderF02.d().iterator();
        while (it2.hasNext()) {
            View viewFindViewById2 = viewHolder.itemView.findViewById(((Number) it2.next()).intValue());
            if (viewFindViewById2 != null) {
                if (!viewFindViewById2.isLongClickable()) {
                    viewFindViewById2.setLongClickable(true);
                }
                viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chad.library.adapter.base.d
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return BaseBinderAdapter.z0(viewHolder, this, baseItemBinderF02, view);
                    }
                });
            }
        }
    }

    public BaseBinderAdapter(List<Object> list) {
        super(0, list);
        this.classDiffMap = new HashMap<>();
        this.mTypeMap = new HashMap<>();
        this.mBinderArray = new SparseArray<>();
        h0(new a(this));
    }

    public /* synthetic */ BaseBinderAdapter(List list, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? null : list);
    }
}
