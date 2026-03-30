package com.tplink.iot.robot.tab.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.quicksetup.DeviceCategoryBean;
import com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter;
import com.tplink.kasa_android.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AddRobotSelectAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/robot/tab/adapter/AddRobotSelectAdapter;", "Lcom/tplink/iot/adapter/quicksetup/SelectCategoryNewAdapter;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onCreateViewHolder", "viewHolder", "position", "Lpf0/j;", "onBindViewHolder", "Landroid/content/Context;", "context", "", "Lcom/tplink/iot/adapter/quicksetup/DeviceCategoryBean;", "categoryList", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AddRobotSelectAdapter extends SelectCategoryNewAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddRobotSelectAdapter(Context context, List<? extends DeviceCategoryBean> categoryList) {
        super(context, categoryList);
        j.h(context, "context");
        j.h(categoryList, "categoryList");
    }

    @Override // com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        j.h(viewHolder, "viewHolder");
        super.onBindViewHolder(viewHolder, i11);
        View viewFindViewById = viewHolder.itemView.findViewById(R.id.line_divider);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(i11 < getItemCount() + (-1) ? 0 : 8);
    }

    @Override // com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        return viewType == 0 ? new SelectCategoryNewAdapter.CategoryViewHolder(LayoutInflater.from(this.f24596a).inflate(R.layout.layout_item_select_category_name, parent, false)) : new SelectCategoryNewAdapter.ItemViewHolder(LayoutInflater.from(this.f24596a).inflate(R.layout.layout_robot_type, parent, false));
    }
}
