package com.tplink.iot.robot.setting.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemRadioListBinding;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.f;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: RobotSingleChoiceAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\t\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001,B=\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001c¢\u0006\u0004\b*\u0010+J\u0016\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003J\u0010\u0010\t\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004J\u001c\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u001c\u0010\u0011\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0006\u0010\u0013\u001a\u00020\u0006R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR0\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0015R\u0016\u0010)\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceAdapter$ViewHolder;", "", "", "items", "Lpf0/j;", "t", "currentItem", "s", "Landroid/view/ViewGroup;", "parent", "", "viewType", "r", "holder", "position", "q", "getItemCount", "u", "a", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "b", "Ljava/lang/String;", "getCurrentItem", "()Ljava/lang/String;", "Lkotlin/Function1;", "c", "Lyf0/l;", "p", "()Lyf0/l;", "setItemClickListener", "(Lyf0/l;)V", "itemClickListener", "", "d", "itemList", "e", "I", "selectedPosition", "<init>", "(Ljava/util/List;Ljava/lang/String;Lyf0/l;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSingleChoiceAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<String> items;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String currentItem;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private l<? super Integer, j> itemClickListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<String> itemList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int selectedPosition;

    /* JADX INFO: compiled from: RobotSingleChoiceAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "", "position", "Lpf0/j;", "k", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/databinding/ItemRadioListBinding;", "a", "Lcom/tplink/iot/databinding/ItemRadioListBinding;", "getBinding", "()Lcom/tplink/iot/databinding/ItemRadioListBinding;", "binding", "<init>", "(Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceAdapter;Lcom/tplink/iot/databinding/ItemRadioListBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRadioListBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotSingleChoiceAdapter f47932b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RobotSingleChoiceAdapter robotSingleChoiceAdapter, ItemRadioListBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f47932b = robotSingleChoiceAdapter;
            this.binding = binding;
        }

        public final void k(int i11) {
            ItemRadioListBinding itemRadioListBinding = this.binding;
            RobotSingleChoiceAdapter robotSingleChoiceAdapter = this.f47932b;
            itemRadioListBinding.f36487b.setText((CharSequence) robotSingleChoiceAdapter.itemList.get(i11));
            itemRadioListBinding.f36486a.setVisibility(i11 == robotSingleChoiceAdapter.selectedPosition ? 0 : 4);
            itemRadioListBinding.getRoot().setOnClickListener(this);
            itemRadioListBinding.executePendingBindings();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int layoutPosition = getLayoutPosition();
            l<Integer, j> lVarP = this.f47932b.p();
            if (lVarP != null) {
                lVarP.invoke(Integer.valueOf(layoutPosition));
            }
            if (this.f47932b.selectedPosition != layoutPosition) {
                this.f47932b.selectedPosition = layoutPosition;
                this.f47932b.notifyDataSetChanged();
            }
        }
    }

    public RobotSingleChoiceAdapter() {
        this(null, null, null, 7, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemList.size();
    }

    public final l<Integer, j> p() {
        return this.itemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.k(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemRadioListBinding binding = (ItemRadioListBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_radio_list, parent, false);
        kotlin.jvm.internal.j.g(binding, "binding");
        return new ViewHolder(this, binding);
    }

    public final void s(String str) {
        this.selectedPosition = CollectionsKt___CollectionsKt.Q(this.itemList, str);
    }

    public final void t(List<String> list) {
        this.itemList.clear();
        if (list != null) {
            this.itemList.addAll(list);
        }
        notifyDataSetChanged();
    }

    public final void u() {
        this.selectedPosition = -1;
        notifyDataSetChanged();
    }

    public /* synthetic */ RobotSingleChoiceAdapter(List list, String str, l lVar, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : lVar);
    }

    public RobotSingleChoiceAdapter(List<String> list, String str, l<? super Integer, j> lVar) {
        this.items = list;
        this.currentItem = str;
        this.itemClickListener = lVar;
        ArrayList arrayList = new ArrayList();
        this.itemList = arrayList;
        this.selectedPosition = -1;
        if (list != null) {
            arrayList.addAll(list);
        }
        this.selectedPosition = CollectionsKt___CollectionsKt.Q(arrayList, str);
    }
}
