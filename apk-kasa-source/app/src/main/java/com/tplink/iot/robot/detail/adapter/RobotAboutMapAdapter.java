package com.tplink.iot.robot.detail.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemRobotAboutMapBinding;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotAboutMapAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0012\u001aB!\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003J\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001c\u0010\u000f\u001a\u00020\u00062\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotAboutMapAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/detail/adapter/RobotAboutMapAdapter$ViewHolder;", "", "Lcom/tplink/iot/robot/detail/adapter/RobotAboutMapAdapter$a;", "itemList", "Lpf0/j;", "p", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "holder", "position", "n", "getItemCount", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "", "b", "Ljava/util/List;", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAboutMapAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<Item> itemList;

    /* JADX INFO: compiled from: RobotAboutMapAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotAboutMapAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "position", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemRobotAboutMapBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotAboutMapBinding;", "getBinding", "()Lcom/tplink/iot/databinding/ItemRobotAboutMapBinding;", "binding", "<init>", "(Lcom/tplink/iot/robot/detail/adapter/RobotAboutMapAdapter;Lcom/tplink/iot/databinding/ItemRobotAboutMapBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotAboutMapBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotAboutMapAdapter f46940b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RobotAboutMapAdapter robotAboutMapAdapter, ItemRobotAboutMapBinding binding) {
            super(binding.getRoot());
            j.h(binding, "binding");
            this.f46940b = robotAboutMapAdapter;
            this.binding = binding;
        }

        public final void k(int i11) {
            Item item = (Item) this.f46940b.itemList.get(i11);
            this.binding.f36517a.setBackgroundResource(item.getImgResId());
            this.binding.f36519c.setText(item.getTitleResId());
            this.binding.f36518b.setText(item.getContentResId());
            this.binding.executePendingBindings();
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.detail.adapter.RobotAboutMapAdapter$a, reason: from toString */
    /* JADX INFO: compiled from: RobotAboutMapAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\r\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotAboutMapAdapter$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "c", "()I", "titleResId", "b", "contentResId", "imgResId", "<init>", "(III)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class Item {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int titleResId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final int contentResId;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final int imgResId;

        public Item(@StringRes int i11, @StringRes int i12, int i13) {
            this.titleResId = i11;
            this.contentResId = i12;
            this.imgResId = i13;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getContentResId() {
            return this.contentResId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getImgResId() {
            return this.imgResId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getTitleResId() {
            return this.titleResId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return this.titleResId == item.titleResId && this.contentResId == item.contentResId && this.imgResId == item.imgResId;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.titleResId) * 31) + Integer.hashCode(this.contentResId)) * 31) + Integer.hashCode(this.imgResId);
        }

        public String toString() {
            return "Item(titleResId=" + this.titleResId + ", contentResId=" + this.contentResId + ", imgResId=" + this.imgResId + ')';
        }
    }

    public RobotAboutMapAdapter(Context context, List<Item> list) {
        j.h(context, "context");
        this.context = context;
        this.itemList = new ArrayList();
        p(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.k(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemRobotAboutMapBinding binding = (ItemRobotAboutMapBinding) DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.item_robot_about_map, parent, false);
        j.g(binding, "binding");
        return new ViewHolder(this, binding);
    }

    public final void p(List<Item> list) {
        this.itemList.clear();
        if (list != null) {
            this.itemList.addAll(list);
        }
        notifyDataSetChanged();
    }
}
