package com.tplink.iot.kasadevices.kasatrv.adapter;

import android.content.res.ColorStateList;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.kasadevices.kasatrv.adapter.GroupItemAdapter;
import com.tplink.kasa_android.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: GroupItemAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/GroupItemAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/GroupItemAdapter$a;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "pos", "Lpf0/j;", "t0", "", "groupId", "", "isSelected", "u0", "holder", "item", "v0", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupItemAdapter extends BaseQuickAdapter<Model, BaseViewHolder> {
    public GroupItemAdapter() {
        super(R.layout.item_group_label, null, 2, null);
        h0(new DiffUtil.ItemCallback<Model>() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.GroupItemAdapter$diffUtilCallback$1
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean areContentsTheSame(GroupItemAdapter.Model oldItem, GroupItemAdapter.Model newItem) {
                kotlin.jvm.internal.j.h(oldItem, "oldItem");
                kotlin.jvm.internal.j.h(newItem, "newItem");
                return kotlin.jvm.internal.j.c(oldItem, newItem);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean areItemsTheSame(GroupItemAdapter.Model oldItem, GroupItemAdapter.Model newItem) {
                kotlin.jvm.internal.j.h(oldItem, "oldItem");
                kotlin.jvm.internal.j.h(newItem, "newItem");
                return kotlin.jvm.internal.j.c(oldItem, newItem);
            }
        });
    }

    public final void t0(int i11) {
        Model modelJ = J(i11);
        if (modelJ != null) {
            modelJ.c(!modelJ.getIsSelected());
            f0(i11, modelJ);
        }
    }

    public final void u0(String groupId, boolean z11) {
        kotlin.jvm.internal.j.h(groupId, "groupId");
        for (Model model : z()) {
            if (kotlin.jvm.internal.j.c(groupId, model.getGroupInfo().getId())) {
                model.c(z11);
                f0(z().indexOf(model), model);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public void t(BaseViewHolder holder, Model item) {
        kotlin.jvm.internal.j.h(holder, "holder");
        kotlin.jvm.internal.j.h(item, "item");
        TextView textView = (TextView) holder.getView(R.id.tv_label);
        textView.setText(item.getGroupInfo().getName());
        if (item.getIsSelected()) {
            textView.setTextColor(ContextCompat.getColor(y(), R.color.common_iot_main_blue));
            textView.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(y(), R.color.color_1A00CCB4)));
        } else {
            textView.setTextColor(ContextCompat.getColor(y(), R.color.color_252525));
            textView.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(y(), R.color.white_smoke)));
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.adapter.GroupItemAdapter$a, reason: from toString */
    /* JADX INFO: compiled from: GroupItemAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\"\u0010\u0013\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/GroupItemAdapter$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "a", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "()Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "groupInfo", "b", "Z", "()Z", "c", "(Z)V", "isSelected", "<init>", "(Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;Z)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class Model {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final GroupInfo groupInfo;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private boolean isSelected;

        public Model(GroupInfo groupInfo, boolean z11) {
            kotlin.jvm.internal.j.h(groupInfo, "groupInfo");
            this.groupInfo = groupInfo;
            this.isSelected = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final GroupInfo getGroupInfo() {
            return this.groupInfo;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        public final void c(boolean z11) {
            this.isSelected = z11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return kotlin.jvm.internal.j.c(this.groupInfo, model.groupInfo) && this.isSelected == model.isSelected;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public int hashCode() {
            int iHashCode = this.groupInfo.hashCode() * 31;
            boolean z11 = this.isSelected;
            ?? r12 = z11;
            if (z11) {
                r12 = 1;
            }
            return iHashCode + r12;
        }

        public String toString() {
            return "Model(groupInfo=" + this.groupInfo + ", isSelected=" + this.isSelected + ')';
        }

        public /* synthetic */ Model(GroupInfo groupInfo, boolean z11, int i11, kotlin.jvm.internal.f fVar) {
            this(groupInfo, (i11 & 2) != 0 ? false : z11);
        }
    }
}
