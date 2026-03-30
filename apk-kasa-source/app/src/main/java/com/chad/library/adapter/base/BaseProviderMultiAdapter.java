package com.chad.library.adapter.base;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BaseProviderMultiAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$¢\u0006\u0004\b%\u0010&J\u001e\u0010\b\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H$J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0014J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00028\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0006H\u0014J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\u0006H\u0014J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0003H\u0014J\u0018\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0006H\u0014R'\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00190\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "data", "", "position", "E0", "Landroid/view/ViewGroup;", "parent", "viewType", "b0", "B", "holder", "item", "Lpf0/j;", "t", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/Object;)V", "", "payloads", "u", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "viewHolder", "q", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "D0", "e0", "G0", "A0", "x0", "Landroid/util/SparseArray;", "Lpf0/f;", "F0", "()Landroid/util/SparseArray;", "mItemProviders", "", "<init>", "(Ljava/util/List;)V", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
public abstract class BaseProviderMultiAdapter<T> extends BaseQuickAdapter<T, BaseViewHolder> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final pf0.f mItemProviders;

    public BaseProviderMultiAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(BaseViewHolder viewHolder, BaseProviderMultiAdapter this$0, View it) {
        j.h(viewHolder, "$viewHolder");
        j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return;
        }
        int iG = bindingAdapterPosition - this$0.G();
        BaseItemProvider<T> baseItemProvider = this$0.F0().get(viewHolder.getItemViewType());
        j.g(it, "it");
        baseItemProvider.j(viewHolder, it, this$0.z().get(iG), iG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C0(BaseViewHolder viewHolder, BaseProviderMultiAdapter this$0, View it) {
        j.h(viewHolder, "$viewHolder");
        j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return false;
        }
        int iG = bindingAdapterPosition - this$0.G();
        BaseItemProvider<T> baseItemProvider = this$0.F0().get(viewHolder.getItemViewType());
        j.g(it, "it");
        return baseItemProvider.l(viewHolder, it, this$0.z().get(iG), iG);
    }

    private final SparseArray<BaseItemProvider<T>> F0() {
        return (SparseArray) this.mItemProviders.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(BaseViewHolder viewHolder, BaseProviderMultiAdapter this$0, BaseItemProvider provider, View v11) {
        j.h(viewHolder, "$viewHolder");
        j.h(this$0, "this$0");
        j.h(provider, "$provider");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return;
        }
        int iG = bindingAdapterPosition - this$0.G();
        j.g(v11, "v");
        provider.h(viewHolder, v11, this$0.z().get(iG), iG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(BaseViewHolder viewHolder, BaseProviderMultiAdapter this$0, BaseItemProvider provider, View v11) {
        j.h(viewHolder, "$viewHolder");
        j.h(this$0, "this$0");
        j.h(provider, "$provider");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return false;
        }
        int iG = bindingAdapterPosition - this$0.G();
        j.g(v11, "v");
        return provider.i(viewHolder, v11, this$0.z().get(iG), iG);
    }

    protected void A0(final BaseViewHolder viewHolder) {
        j.h(viewHolder, "viewHolder");
        if (getMOnItemClickListener() == null) {
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseProviderMultiAdapter.B0(viewHolder, this, view);
                }
            });
        }
        P();
        viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chad.library.adapter.base.h
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return BaseProviderMultiAdapter.C0(viewHolder, this, view);
            }
        });
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected int B(int position) {
        return E0(z(), position);
    }

    protected BaseItemProvider<T> D0(int viewType) {
        return F0().get(viewType);
    }

    protected abstract int E0(List<? extends T> data, int position);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(BaseViewHolder holder) {
        j.h(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        BaseItemProvider<T> baseItemProviderD0 = D0(holder.getItemViewType());
        if (baseItemProviderD0 == null) {
            return;
        }
        baseItemProviderD0.n(holder);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected BaseViewHolder b0(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        BaseItemProvider<T> baseItemProviderD0 = D0(viewType);
        if (baseItemProviderD0 == null) {
            throw new IllegalStateException(("ViewType: " + viewType + " no such provider found，please use addItemProvider() first!").toString());
        }
        Context context = parent.getContext();
        j.g(context, "parent.context");
        baseItemProviderD0.p(context);
        BaseViewHolder baseViewHolderK = baseItemProviderD0.k(parent, viewType);
        baseItemProviderD0.o(baseViewHolderK, viewType);
        return baseViewHolderK;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: e0 */
    public void onViewAttachedToWindow(BaseViewHolder holder) {
        j.h(holder, "holder");
        super.onViewAttachedToWindow(holder);
        BaseItemProvider<T> baseItemProviderD0 = D0(holder.getItemViewType());
        if (baseItemProviderD0 == null) {
            return;
        }
        baseItemProviderD0.m(holder);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void q(BaseViewHolder viewHolder, int i11) {
        j.h(viewHolder, "viewHolder");
        super.q(viewHolder, i11);
        A0(viewHolder);
        x0(viewHolder, i11);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void t(BaseViewHolder holder, T item) {
        j.h(holder, "holder");
        BaseItemProvider<T> baseItemProviderD0 = D0(holder.getItemViewType());
        j.e(baseItemProviderD0);
        baseItemProviderD0.a(holder, item);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void u(BaseViewHolder holder, T item, List<? extends Object> payloads) {
        j.h(holder, "holder");
        j.h(payloads, "payloads");
        BaseItemProvider<T> baseItemProviderD0 = D0(holder.getItemViewType());
        j.e(baseItemProviderD0);
        baseItemProviderD0.b(holder, item, payloads);
    }

    protected void x0(final BaseViewHolder viewHolder, int i11) {
        j.h(viewHolder, "viewHolder");
        L();
        final BaseItemProvider<T> baseItemProviderD0 = D0(i11);
        if (baseItemProviderD0 == null) {
            return;
        }
        Iterator<T> it = baseItemProviderD0.c().iterator();
        while (it.hasNext()) {
            View viewFindViewById = viewHolder.itemView.findViewById(((Number) it.next()).intValue());
            if (viewFindViewById != null) {
                if (!viewFindViewById.isClickable()) {
                    viewFindViewById.setClickable(true);
                }
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BaseProviderMultiAdapter.y0(viewHolder, this, baseItemProviderD0, view);
                    }
                });
            }
        }
        M();
        final BaseItemProvider<T> baseItemProviderD02 = D0(i11);
        if (baseItemProviderD02 == null) {
            return;
        }
        Iterator<T> it2 = baseItemProviderD02.d().iterator();
        while (it2.hasNext()) {
            View viewFindViewById2 = viewHolder.itemView.findViewById(((Number) it2.next()).intValue());
            if (viewFindViewById2 != null) {
                if (!viewFindViewById2.isLongClickable()) {
                    viewFindViewById2.setLongClickable(true);
                }
                viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chad.library.adapter.base.f
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return BaseProviderMultiAdapter.z0(viewHolder, this, baseItemProviderD02, view);
                    }
                });
            }
        }
    }

    public /* synthetic */ BaseProviderMultiAdapter(List list, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? null : list);
    }

    public BaseProviderMultiAdapter(List<T> list) {
        super(0, list);
        this.mItemProviders = kotlin.b.a(LazyThreadSafetyMode.NONE, new yf0.a<SparseArray<BaseItemProvider<T>>>() { // from class: com.chad.library.adapter.base.BaseProviderMultiAdapter$mItemProviders$2
            @Override // yf0.a
            public final SparseArray<BaseItemProvider<T>> invoke() {
                return new SparseArray<>();
            }
        });
    }
}
