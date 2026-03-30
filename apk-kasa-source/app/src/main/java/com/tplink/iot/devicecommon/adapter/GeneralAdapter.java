package com.tplink.iot.devicecommon.adapter;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: GeneralAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u00013B!\b\u0007\u0012\u0006\u0010$\u001a\u00020\u001f\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000%¢\u0006\u0004\b1\u00102J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0004H\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0004H\u0016J!\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00028\u00002\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0014\u0010\u001d\u001a\u00020\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bJ\u0014\u0010\u001e\u001a\u00020\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bR\u001a\u0010$\u001a\u00020\u001f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000%8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u00100\u001a\u00020+8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00064"}, d2 = {"Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "", "viewType", "p", "holder", "data", "pos", "Lpf0/j;", "m", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;Ljava/lang/Object;I)V", "n", "Landroid/view/ViewGroup;", "parent", "w", "getItemCount", "position", "v", "newItem", "t", "(Ljava/lang/Object;I)V", "z", "(ILjava/lang/Object;)V", "o", "(I)Ljava/lang/Object;", "", "newData", "x", "y", "Landroid/content/Context;", "a", "Landroid/content/Context;", "r", "()Landroid/content/Context;", "mContext", "", "b", "Ljava/util/List;", "s", "()Ljava/util/List;", "mData", "Landroid/view/LayoutInflater;", "c", "Landroid/view/LayoutInflater;", "q", "()Landroid/view/LayoutInflater;", "layoutInflater", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "GeneralVH", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class GeneralAdapter<T> extends RecyclerView.Adapter<GeneralVH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<T> mData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: compiled from: GeneralAdapter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0006\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u0004J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u000e\u001a\u00020\u0004R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", ExifInterface.GPS_DIRECTION_TRUE, "", "id", "getView", "(I)Landroid/view/View;", "", "text", "Lpf0/j;", "m", "textId", "l", "resId", "k", "Landroid/util/SparseArray;", "a", "Landroid/util/SparseArray;", "views", "v", "<init>", "(Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class GeneralVH extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SparseArray<View> views;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GeneralVH(View v11) {
            super(v11);
            j.h(v11, "v");
            this.views = new SparseArray<>();
        }

        /* JADX WARN: Incorrect return type in method signature: <T:Landroid/view/View;>(I)TT; */
        public final View getView(int id2) {
            View view = this.views.get(id2);
            if (view != null) {
                return view;
            }
            View viewFindViewById = this.itemView.findViewById(id2);
            if (viewFindViewById == null) {
                return null;
            }
            this.views.put(id2, viewFindViewById);
            return viewFindViewById;
        }

        public final void k(int i11, @DrawableRes int i12) {
            ImageView imageView = (ImageView) getView(i11);
            if (imageView != null) {
                imageView.setImageResource(i12);
            }
        }

        public final void l(int i11, @StringRes int i12) {
            TextView textView = (TextView) getView(i11);
            if (textView != null) {
                textView.setText(i12);
            }
        }

        public final void m(int i11, String str) {
            TextView textView = (TextView) getView(i11);
            if (textView == null) {
                return;
            }
            textView.setText(str);
        }
    }

    public /* synthetic */ GeneralAdapter(Context context, List list, int i11, f fVar) {
        this(context, (i11 & 2) != 0 ? new ArrayList() : list);
    }

    public static /* synthetic */ void u(GeneralAdapter generalAdapter, Object obj, int i11, int i12, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: insertItem");
        }
        if ((i12 & 2) != 0) {
            i11 = -1;
        }
        generalAdapter.t(obj, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    public abstract void m(GeneralVH holder, T data, int pos);

    public void n(GeneralVH holder, int i11) {
        j.h(holder, "holder");
    }

    public final T o(int pos) {
        return (T) CollectionsKt___CollectionsKt.O(this.mData, pos);
    }

    public abstract int p(int viewType);

    /* JADX INFO: renamed from: q, reason: from getter */
    protected final LayoutInflater getLayoutInflater() {
        return this.layoutInflater;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    protected final Context getMContext() {
        return this.mContext;
    }

    protected final List<T> s() {
        return this.mData;
    }

    public void t(T newItem, int pos) {
        if (pos == -1) {
            this.mData.add(newItem);
            notifyItemInserted(this.mData.size() - 1);
        } else {
            if (pos >= 0 && pos <= this.mData.size()) {
                this.mData.add(pos, newItem);
                notifyItemInserted(pos);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(GeneralVH holder, int i11) {
        j.h(holder, "holder");
        boolean z11 = false;
        if (i11 >= 0 && i11 < this.mData.size()) {
            z11 = true;
        }
        if (z11) {
            m(holder, this.mData.get(i11), i11);
        } else {
            n(holder, i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w */
    public GeneralVH onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = this.layoutInflater.inflate(p(viewType), parent, false);
        j.g(viewInflate, "layoutInflater.inflate(g…viewType), parent, false)");
        return new GeneralVH(viewInflate);
    }

    public final void x(List<? extends T> newData) {
        j.h(newData, "newData");
        int size = this.mData.size();
        int size2 = newData.size();
        this.mData.clear();
        if (size2 < size) {
            notifyItemRangeRemoved(size2, size - size2);
        }
        this.mData.addAll(newData);
        notifyItemRangeChanged(0, this.mData.size());
    }

    public final void y(List<? extends T> newData) {
        j.h(newData, "newData");
        this.mData.clear();
        this.mData.addAll(newData);
        notifyDataSetChanged();
    }

    public final void z(int pos, T newItem) {
        boolean z11 = false;
        if (pos >= 0 && pos < this.mData.size()) {
            z11 = true;
        }
        if (z11) {
            this.mData.set(pos, newItem);
            notifyItemChanged(pos);
        }
    }

    public GeneralAdapter(Context mContext, List<T> mData) {
        j.h(mContext, "mContext");
        j.h(mData, "mData");
        this.mContext = mContext;
        this.mData = mData;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mContext);
        j.g(layoutInflaterFrom, "from(mContext)");
        this.layoutInflater = layoutInflaterFrom;
    }
}
