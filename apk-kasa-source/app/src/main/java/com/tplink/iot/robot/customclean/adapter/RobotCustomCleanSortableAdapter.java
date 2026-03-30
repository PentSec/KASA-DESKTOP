package com.tplink.iot.robot.customclean.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.adapter.home.ItemTouchHelperCallback2;
import com.tplink.iot.databinding.ItemRobotCustomCleanSortableBinding;
import com.tplink.iot.robot.customclean.adapter.RobotCustomCleanSortableAdapter;
import com.tplink.kasa_android.R;
import cu.RobotCustomCleanItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.j;
import lp.s;

/* JADX INFO: compiled from: RobotCustomCleanSortableAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0003,;<B\u000f\u0012\u0006\u0010.\u001a\u00020+¢\u0006\u0004\b9\u0010:J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001c\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\r\u001a\u00060\u0002R\u00020\u0000H\u0003J\u0010\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u001c\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\u001c\u0010\u0017\u001a\u00020\b2\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0012\u0010\u001f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010 \u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u001eH\u0016J\u0014\u0010$\u001a\u00020\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!J\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!J\u000e\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u001cJ\u000e\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u00101\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00107¨\u0006="}, d2 = {"Lcom/tplink/iot/robot/customclean/adapter/RobotCustomCleanSortableAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/customclean/adapter/RobotCustomCleanSortableAdapter$CustomCleanSortableViewHolder;", "Llp/s;", "Landroid/view/View;", "view", "", "position", "Lpf0/j;", "B", "q", "Lcom/tplink/iot/databinding/ItemRobotCustomCleanSortableBinding;", "binding", "viewHolder", "s", "Lcom/tplink/iot/robot/customclean/adapter/RobotCustomCleanSortableAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "y", "Landroid/view/ViewGroup;", "parent", "viewType", "x", "holder", "w", "getItemCount", "fromPosition", "toPosition", ExifInterface.LATITUDE_SOUTH, "", "i", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "e", "d", "", "Lcu/c;", "list", "D", "r", "sortable", "z", "Landroidx/recyclerview/widget/ItemTouchHelper;", "touchHelper", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/app/Activity;", "a", "Landroid/app/Activity;", "mContext", "b", "Ljava/util/List;", "mConfigList", "c", "Z", "mSortable", "Landroidx/recyclerview/widget/ItemTouchHelper;", "mItemTouchHelper", "Lcom/tplink/iot/robot/customclean/adapter/RobotCustomCleanSortableAdapter$a;", "mItemClickedListener", "<init>", "(Landroid/app/Activity;)V", "CustomCleanSortableViewHolder", "SortTouchHelperCallback", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCustomCleanSortableAdapter extends RecyclerView.Adapter<CustomCleanSortableViewHolder> implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Activity mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<RobotCustomCleanItem> mConfigList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean mSortable;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ItemTouchHelper mItemTouchHelper;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a mItemClickedListener;

    /* JADX INFO: compiled from: RobotCustomCleanSortableAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/robot/customclean/adapter/RobotCustomCleanSortableAdapter$CustomCleanSortableViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcu/c;", "data", "", "sortable", "", "totalNum", "Lpf0/j;", "l", "k", "Lcom/tplink/iot/databinding/ItemRobotCustomCleanSortableBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotCustomCleanSortableBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/robot/customclean/adapter/RobotCustomCleanSortableAdapter;Lcom/tplink/iot/databinding/ItemRobotCustomCleanSortableBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class CustomCleanSortableViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotCustomCleanSortableBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotCustomCleanSortableAdapter f46863b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomCleanSortableViewHolder(RobotCustomCleanSortableAdapter robotCustomCleanSortableAdapter, ItemRobotCustomCleanSortableBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f46863b = robotCustomCleanSortableAdapter;
            this.mBinding = mBinding;
        }

        public final void k(int i11) {
            ItemRobotCustomCleanSortableBinding itemRobotCustomCleanSortableBinding = this.mBinding;
            itemRobotCustomCleanSortableBinding.e(getBindingAdapterPosition() < i11 - 1);
            itemRobotCustomCleanSortableBinding.executePendingBindings();
        }

        public final void l(RobotCustomCleanItem data, boolean z11, int i11) {
            j.h(data, "data");
            ItemRobotCustomCleanSortableBinding itemRobotCustomCleanSortableBinding = this.mBinding;
            itemRobotCustomCleanSortableBinding.d(data);
            itemRobotCustomCleanSortableBinding.f(z11);
            itemRobotCustomCleanSortableBinding.e(getBindingAdapterPosition() < i11 - 1);
            itemRobotCustomCleanSortableBinding.executePendingBindings();
        }
    }

    /* JADX INFO: compiled from: RobotCustomCleanSortableAdapter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/customclean/adapter/RobotCustomCleanSortableAdapter$SortTouchHelperCallback;", "Lcom/tplink/iot/adapter/home/ItemTouchHelperCallback2;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "", "actionState", "Lpf0/j;", "onSelectedChanged", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "clearView", "target", "", "onMove", "Llp/s;", "itemCallbackListener", "<init>", "(Llp/s;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class SortTouchHelperCallback extends ItemTouchHelperCallback2 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SortTouchHelperCallback(s itemCallbackListener) {
            super(itemCallbackListener);
            j.h(itemCallbackListener, "itemCallbackListener");
        }

        @Override // com.tplink.iot.adapter.home.ItemTouchHelperCallback2, androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            j.h(recyclerView, "recyclerView");
            j.h(viewHolder, "viewHolder");
            super.clearView(recyclerView, viewHolder);
            View view = viewHolder.itemView;
            view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.clickable_item_background));
            view.setTranslationZ(0.0f);
        }

        @Override // com.tplink.iot.adapter.home.ItemTouchHelperCallback2, androidx.recyclerview.widget.ItemTouchHelper.Callback
        public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
            j.h(recyclerView, "recyclerView");
            j.h(viewHolder, "viewHolder");
            j.h(target, "target");
            boolean zOnMove = super.onMove(recyclerView, viewHolder, target);
            CustomCleanSortableViewHolder customCleanSortableViewHolder = viewHolder instanceof CustomCleanSortableViewHolder ? (CustomCleanSortableViewHolder) viewHolder : null;
            if (customCleanSortableViewHolder != null) {
                customCleanSortableViewHolder.k(recyclerView.getChildCount());
            }
            CustomCleanSortableViewHolder customCleanSortableViewHolder2 = target instanceof CustomCleanSortableViewHolder ? (CustomCleanSortableViewHolder) target : null;
            if (customCleanSortableViewHolder2 != null) {
                customCleanSortableViewHolder2.k(recyclerView.getChildCount());
            }
            return zOnMove;
        }

        @Override // com.tplink.iot.adapter.home.ItemTouchHelperCallback2, androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i11) {
            View view;
            super.onSelectedChanged(viewHolder, i11);
            if (viewHolder == null || (view = viewHolder.itemView) == null || i11 != 2) {
                return;
            }
            view.setBackgroundColor(Color.parseColor("#FFFFFF"));
            view.setTranslationZ(30.0f);
        }
    }

    /* JADX INFO: compiled from: RobotCustomCleanSortableAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/robot/customclean/adapter/RobotCustomCleanSortableAdapter$a;", "", "", "customId", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(String str);
    }

    public RobotCustomCleanSortableAdapter(Activity mContext) {
        j.h(mContext, "mContext");
        this.mContext = mContext;
    }

    private final void B(View view, final int i11) {
        Activity activity = this.mContext;
        String string = activity.getString(R.string.common_delete);
        j.g(string, "mContext.getString(R.string.common_delete)");
        Locale locale = Locale.getDefault();
        j.g(locale, "getDefault()");
        String upperCase = string.toUpperCase(locale);
        j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
        c1 c1Var = new c1(activity, q.d(upperCase));
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(ContextCompat.getColor(this.mContext, R.color.color_FF2954));
        c1Var.g(new c1.d() { // from class: au.d
            @Override // com.tplink.iot.Utils.c1.d
            public final void a(View view2, int i12) {
                RobotCustomCleanSortableAdapter.C(this.f860a, i11, view2, i12);
            }
        });
        c1Var.j(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(RobotCustomCleanSortableAdapter this$0, int i11, View view, int i12) {
        j.h(this$0, "this$0");
        this$0.q(i11);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void s(ItemRobotCustomCleanSortableBinding itemRobotCustomCleanSortableBinding, final CustomCleanSortableViewHolder customCleanSortableViewHolder) {
        ConstraintLayout constraintLayout = itemRobotCustomCleanSortableBinding.f36557c;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: au.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotCustomCleanSortableAdapter.u(this.f854a, customCleanSortableViewHolder, view);
            }
        });
        constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: au.b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return RobotCustomCleanSortableAdapter.v(this.f856a, customCleanSortableViewHolder, view);
            }
        });
        itemRobotCustomCleanSortableBinding.f36556b.setOnTouchListener(new View.OnTouchListener() { // from class: au.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RobotCustomCleanSortableAdapter.t(this.f858a, customCleanSortableViewHolder, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(RobotCustomCleanSortableAdapter this$0, CustomCleanSortableViewHolder viewHolder, View view, MotionEvent motionEvent) {
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        if (!this$0.mSortable || motionEvent.getAction() != 0) {
            return false;
        }
        ItemTouchHelper itemTouchHelper = this$0.mItemTouchHelper;
        if (itemTouchHelper != null) {
            itemTouchHelper.startDrag(viewHolder);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(RobotCustomCleanSortableAdapter this$0, CustomCleanSortableViewHolder viewHolder, View view) {
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        List<RobotCustomCleanItem> list = this$0.mConfigList;
        if (list != null) {
            int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
            a aVar = this$0.mItemClickedListener;
            if (aVar != null) {
                aVar.a(list.get(bindingAdapterPosition).getRuleId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(RobotCustomCleanSortableAdapter this$0, CustomCleanSortableViewHolder viewHolder, View it) {
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        if (this$0.mSortable) {
            return false;
        }
        j.g(it, "it");
        this$0.B(it, viewHolder.getBindingAdapterPosition());
        return true;
    }

    public final void A(ItemTouchHelper touchHelper) {
        j.h(touchHelper, "touchHelper");
        this.mItemTouchHelper = touchHelper;
    }

    public final void D(List<RobotCustomCleanItem> list) {
        j.h(list, "list");
        List<RobotCustomCleanItem> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(RobotCustomCleanItem.b((RobotCustomCleanItem) it.next(), null, null, null, false, 15, null));
        }
        this.mConfigList = arrayList;
        notifyDataSetChanged();
    }

    @Override // lp.s
    public void S(int i11, int i12) {
        List<RobotCustomCleanItem> list = this.mConfigList;
        if (list != null) {
            if (!(list.size() > i11 && list.size() > i12 && i11 != i12)) {
                list = null;
            }
            if (list != null) {
                Collections.swap(list, i11, i12);
                notifyItemMoved(i11, i12);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RobotCustomCleanItem> list = this.mConfigList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // lp.s
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getMSortable() {
        return this.mSortable;
    }

    public final List<RobotCustomCleanItem> r() {
        return this.mConfigList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(CustomCleanSortableViewHolder holder, int i11) {
        j.h(holder, "holder");
        List<RobotCustomCleanItem> list = this.mConfigList;
        if (list != null) {
            holder.l(list.get(i11), this.mSortable, list.size());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public CustomCleanSortableViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemRobotCustomCleanSortableBinding binding = (ItemRobotCustomCleanSortableBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_robot_custom_clean_sortable, parent, false);
        j.g(binding, "binding");
        CustomCleanSortableViewHolder customCleanSortableViewHolder = new CustomCleanSortableViewHolder(this, binding);
        s(binding, customCleanSortableViewHolder);
        return customCleanSortableViewHolder;
    }

    public final void y(a aVar) {
        this.mItemClickedListener = aVar;
    }

    public final void z(boolean z11) {
        this.mSortable = z11;
        notifyDataSetChanged();
    }

    private final void q(int i11) {
    }

    @Override // lp.s
    public void d(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // lp.s
    public void e(RecyclerView.ViewHolder viewHolder) {
    }
}
