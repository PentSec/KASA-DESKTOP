package com.tplink.iot.robot.detail.adapter;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.ItemRobotCustomCleanShortcutBinding;
import com.tplink.iot.robot.detail.adapter.RobotCustomCleanShortcutAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import cu.RobotCustomCleanItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import va0.a;

/* JADX INFO: compiled from: RobotCustomCleanShortcutAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 /2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0004 01$B\u000f\u0012\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u001c\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\u0010\t\u001a\u00060\u0002R\u00020\u0000H\u0002J\u0010\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u001c\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u001c\u0010\u0013\u001a\u00020\u00052\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015J\u0014\u0010\u001b\u001a\u00020\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001e\u0010&\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00062"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanShortcutAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanShortcutAdapter$CustomCleanShortcutViewHolder;", "", "position", "Lpf0/j;", "s", "Lcom/tplink/iot/databinding/ItemRobotCustomCleanShortcutBinding;", "binding", "viewHolder", "o", "Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanShortcutAdapter$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "t", "Landroid/view/ViewGroup;", "parent", "viewType", "r", "holder", "q", "getItemCount", "", "mapId", "u", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleInfo;", "customCleanList", "v", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "cleanMode", "n", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "Lcu/c;", "b", "Ljava/util/List;", "mCustomCleanItemList", "c", "Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanShortcutAdapter$b;", "mCustomCleanShortcutListener", "d", "Ljava/lang/String;", "mUsingMapId", "<init>", "(Landroid/content/Context;)V", "e", "CustomCleanShortcutViewHolder", "RobotCustomCleanShortcutDecoration", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCustomCleanShortcutAdapter extends RecyclerView.Adapter<CustomCleanShortcutViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<RobotCustomCleanItem> mCustomCleanItemList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b mCustomCleanShortcutListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mUsingMapId;

    /* JADX INFO: compiled from: RobotCustomCleanShortcutAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanShortcutAdapter$CustomCleanShortcutViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcu/c;", "data", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemRobotCustomCleanShortcutBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotCustomCleanShortcutBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanShortcutAdapter;Lcom/tplink/iot/databinding/ItemRobotCustomCleanShortcutBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class CustomCleanShortcutViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotCustomCleanShortcutBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotCustomCleanShortcutAdapter f46961b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomCleanShortcutViewHolder(RobotCustomCleanShortcutAdapter robotCustomCleanShortcutAdapter, ItemRobotCustomCleanShortcutBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f46961b = robotCustomCleanShortcutAdapter;
            this.mBinding = mBinding;
        }

        public final void k(RobotCustomCleanItem data) {
            j.h(data, "data");
            ItemRobotCustomCleanShortcutBinding itemRobotCustomCleanShortcutBinding = this.mBinding;
            itemRobotCustomCleanShortcutBinding.d(data);
            itemRobotCustomCleanShortcutBinding.executePendingBindings();
        }
    }

    /* JADX INFO: compiled from: RobotCustomCleanShortcutAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanShortcutAdapter$RobotCustomCleanShortcutDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "getItemOffsets", "", "a", "I", "mItemMarginSize", "b", "mListMarginSize", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class RobotCustomCleanShortcutDecoration extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int mItemMarginSize;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int mListMarginSize;

        public RobotCustomCleanShortcutDecoration(Context context) {
            j.h(context, "context");
            this.mItemMarginSize = a.r(12, context);
            this.mListMarginSize = a.r(20, context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            j.h(outRect, "outRect");
            j.h(view, "view");
            j.h(parent, "parent");
            j.h(state, "state");
            if (parent.getChildAdapterPosition(view) == 0) {
                outRect.left = this.mListMarginSize;
            }
            if (parent.getChildAdapterPosition(view) == (parent.getAdapter() != null ? r4.getItemCount() : 0) - 1) {
                outRect.right = this.mListMarginSize;
            } else {
                outRect.right = this.mItemMarginSize;
            }
        }
    }

    /* JADX INFO: compiled from: RobotCustomCleanShortcutAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanShortcutAdapter$b;", "", "", "mapId", "ruleId", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(String str, String str2);
    }

    public RobotCustomCleanShortcutAdapter(Context mContext) {
        j.h(mContext, "mContext");
        this.mContext = mContext;
    }

    private final void o(ItemRobotCustomCleanShortcutBinding itemRobotCustomCleanShortcutBinding, final CustomCleanShortcutViewHolder customCleanShortcutViewHolder) {
        itemRobotCustomCleanShortcutBinding.f36548a.setOnClickListener(new View.OnClickListener() { // from class: bu.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotCustomCleanShortcutAdapter.p(customCleanShortcutViewHolder, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(CustomCleanShortcutViewHolder viewHolder, RobotCustomCleanShortcutAdapter this$0, View view) {
        RobotCustomCleanItem robotCustomCleanItem;
        String str;
        b bVar;
        j.h(viewHolder, "$viewHolder");
        j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        List<RobotCustomCleanItem> list = this$0.mCustomCleanItemList;
        if (list == null || (robotCustomCleanItem = (RobotCustomCleanItem) CollectionsKt___CollectionsKt.O(list, bindingAdapterPosition)) == null || (str = this$0.mUsingMapId) == null || (bVar = this$0.mCustomCleanShortcutListener) == null) {
            return;
        }
        bVar.a(str, robotCustomCleanItem.getRuleId());
    }

    private final void s(int i11) {
        List<RobotCustomCleanItem> list = this.mCustomCleanItemList;
        if (list != null) {
            Iterator<RobotCustomCleanItem> it = list.iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int i13 = i12 + 1;
                it.next().g(i12 == i11);
                i12 = i13;
            }
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RobotCustomCleanItem> list = this.mCustomCleanItemList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void n(RobotCleanModeType cleanMode) {
        List<RobotCustomCleanItem> list;
        j.h(cleanMode, "cleanMode");
        if (cleanMode instanceof RobotCleanModeType.RoomType) {
            s(0);
            return;
        }
        if (cleanMode instanceof RobotCleanModeType.CustomType) {
            RobotCleanModeType.CustomType customType = (RobotCleanModeType.CustomType) cleanMode;
            if (!(customType.getMCustomRuleId() != 0)) {
                cleanMode = null;
            }
            if (((RobotCleanModeType.CustomType) cleanMode) == null || (list = this.mCustomCleanItemList) == null) {
                return;
            }
            Iterator<RobotCustomCleanItem> it = list.iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                }
                RobotCustomCleanItem next = it.next();
                if (j.c(next.getMapId(), String.valueOf(customType.getMMapId())) && j.c(next.getRuleId(), String.valueOf(customType.getMCustomRuleId()))) {
                    break;
                } else {
                    i11++;
                }
            }
            s(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(CustomCleanShortcutViewHolder holder, int i11) {
        j.h(holder, "holder");
        List<RobotCustomCleanItem> list = this.mCustomCleanItemList;
        if (list != null) {
            holder.k(list.get(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public CustomCleanShortcutViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemRobotCustomCleanShortcutBinding binding = (ItemRobotCustomCleanShortcutBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_robot_custom_clean_shortcut, parent, false);
        j.g(binding, "binding");
        CustomCleanShortcutViewHolder customCleanShortcutViewHolder = new CustomCleanShortcutViewHolder(this, binding);
        o(binding, customCleanShortcutViewHolder);
        return customCleanShortcutViewHolder;
    }

    public final void t(b bVar) {
        this.mCustomCleanShortcutListener = bVar;
    }

    public final void u(String mapId) {
        j.h(mapId, "mapId");
        this.mUsingMapId = mapId;
    }

    public final void v(List<CustomCleanRuleInfo> customCleanList) {
        RobotCustomCleanItem robotCustomCleanItem;
        Object next;
        Object next2;
        j.h(customCleanList, "customCleanList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = customCleanList.iterator();
        while (it.hasNext()) {
            RobotCustomCleanItem robotCustomCleanItemA = RobotCustomCleanItem.INSTANCE.a((CustomCleanRuleInfo) it.next());
            if (robotCustomCleanItemA != null) {
                arrayList.add(robotCustomCleanItemA);
            }
        }
        List<RobotCustomCleanItem> listQ0 = CollectionsKt___CollectionsKt.q0(arrayList);
        String string = this.mContext.getString(R.string.robot_fast_cleaning);
        j.g(string, "mContext.getString(R.string.robot_fast_cleaning)");
        listQ0.add(0, new RobotCustomCleanItem(null, "room_clean", string, false, 8, null));
        if (customCleanList.size() < 10) {
            listQ0.add(new RobotCustomCleanItem(null, "add_custom", "+ " + this.mContext.getString(R.string.common_custom), false, 8, null));
        }
        List<RobotCustomCleanItem> list = this.mCustomCleanItemList;
        pf0.j jVar = null;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    if (((RobotCustomCleanItem) next).getSelected()) {
                        break;
                    }
                }
            }
            RobotCustomCleanItem robotCustomCleanItem2 = (RobotCustomCleanItem) next;
            if (robotCustomCleanItem2 != null) {
                Iterator<T> it3 = listQ0.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                    RobotCustomCleanItem robotCustomCleanItem3 = (RobotCustomCleanItem) next2;
                    if (j.c(robotCustomCleanItem3.getRuleId(), robotCustomCleanItem2.getRuleId()) && j.c(robotCustomCleanItem3.getMapId(), robotCustomCleanItem2.getMapId())) {
                        break;
                    }
                }
                RobotCustomCleanItem robotCustomCleanItem4 = (RobotCustomCleanItem) next2;
                if (robotCustomCleanItem4 != null) {
                    robotCustomCleanItem4.g(true);
                    jVar = pf0.j.f86523a;
                }
            }
        }
        if (jVar == null && (robotCustomCleanItem = (RobotCustomCleanItem) CollectionsKt___CollectionsKt.N(listQ0)) != null) {
            robotCustomCleanItem.g(true);
        }
        this.mCustomCleanItemList = listQ0;
        notifyDataSetChanged();
    }
}
