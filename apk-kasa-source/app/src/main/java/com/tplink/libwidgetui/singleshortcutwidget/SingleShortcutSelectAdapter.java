package com.tplink.libwidgetui.singleshortcutwidget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.tplink.libwidgetui.databinding.ItemShortcutSelectBinding;
import com.tplink.libwidgetui.singleshortcutwidget.SingleShortcutSelectAdapter;
import gd0.f;
import java.util.List;
import jd0.a;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import xc0.b;
import zc0.e;

/* JADX INFO: compiled from: SingleShortcutSelectAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u001d\u0012\u0006\u0010#\u001a\u00020\"\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b$\u0010%J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003J\u0014\u0010\u0014\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001e\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006'"}, d2 = {"Lcom/tplink/libwidgetui/singleshortcutwidget/SingleShortcutSelectAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/libwidgetui/singleshortcutwidget/SingleShortcutSelectAdapter$ShortcutViewHolder;", "", "old", AppSettingsData.STATUS_NEW, "Lpf0/j;", "n", "getItemCount", "Landroid/view/ViewGroup;", "parent", "viewType", "r", "holder", "position", "p", "s", "", "Lgd0/f;", "data", "t", "o", "", "a", "Ljava/util/List;", "mData", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "mLayoutInflater", "c", "I", "mSelectPos", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "ShortcutViewHolder", "libwidgetui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SingleShortcutSelectAdapter extends RecyclerView.Adapter<ShortcutViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<f> mData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mSelectPos;

    /* JADX INFO: compiled from: SingleShortcutSelectAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/libwidgetui/singleshortcutwidget/SingleShortcutSelectAdapter$ShortcutViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lgd0/f;", "data", "Lpf0/j;", "k", "Lcom/tplink/libwidgetui/databinding/ItemShortcutSelectBinding;", "a", "Lcom/tplink/libwidgetui/databinding/ItemShortcutSelectBinding;", "mBinding", "<init>", "(Lcom/tplink/libwidgetui/databinding/ItemShortcutSelectBinding;)V", "libwidgetui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ShortcutViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemShortcutSelectBinding mBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShortcutViewHolder(ItemShortcutSelectBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.mBinding = mBinding;
        }

        public final void k(f data) {
            j.h(data, "data");
            this.mBinding.f71498c.setText(data.d());
            String strB = data.b();
            ImageView imageView = this.mBinding.f71497b;
            j.g(imageView, "mBinding.ivShortcutIcon");
            a.m(strB, imageView);
            this.mBinding.f71496a.setImageResource(data.e() ? zc0.f.radio_button_on : zc0.f.radio_button_off);
        }
    }

    public SingleShortcutSelectAdapter(Context context, List<? extends f> data) {
        j.h(context, "context");
        j.h(data, "data");
        this.mData = CollectionsKt___CollectionsKt.q0(data);
        this.mLayoutInflater = LayoutInflater.from(context);
        this.mSelectPos = -1;
    }

    private final void n(int i11, int i12) {
        if (i11 != i12) {
            boolean z11 = false;
            if (i12 >= 0 && i12 < this.mData.size()) {
                z11 = true;
            }
            if (z11) {
                this.mSelectPos = i12;
                notifyItemChanged(i11);
                notifyItemChanged(i12);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(SingleShortcutSelectAdapter this$0, int i11, View view) {
        j.h(this$0, "this$0");
        this$0.n(this$0.mSelectPos, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    public final f o() {
        return (f) CollectionsKt___CollectionsKt.O(this.mData, this.mSelectPos);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ShortcutViewHolder holder, final int i11) {
        j.h(holder, "holder");
        f fVar = this.mData.get(i11);
        fVar.f(i11 == this.mSelectPos);
        holder.k(fVar);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: jd0.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SingleShortcutSelectAdapter.q(this.f79974a, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public ShortcutViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(this.mLayoutInflater, e.item_shortcut_select, parent, false);
        j.g(viewDataBindingInflate, "inflate(mLayoutInflater,…ut_select, parent, false)");
        return new ShortcutViewHolder((ItemShortcutSelectBinding) viewDataBindingInflate);
    }

    public final void s(int i11) {
        n(this.mSelectPos, i11);
    }

    public final void t(List<? extends f> data) {
        j.h(data, "data");
        qb0.a.q("ShortcutAdapter", "updateDataSet size: " + data.size() + ' ' + b.k(data));
        this.mSelectPos = -1;
        this.mData.clear();
        this.mData.addAll(data);
        notifyDataSetChanged();
    }
}
