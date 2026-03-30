package com.tplink.iot.view.smart.shortcut;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.databinding.ItemSmartShortcutResortBinding;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartShortcutResortAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0002 4B\u000f\u0012\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b2\u00103J\u001c\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001c\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006H\u0017J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0014\u0010\u001a\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u000e\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010-R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00065"}, d2 = {"Lcom/tplink/iot/view/smart/shortcut/SmartShortcutResortAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutResortAdapter$ViewHolder;", "Llp/s;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "holder", "position", "Lpf0/j;", "p", "getItemCount", "fromPosition", "toPosition", ExifInterface.LATITUDE_SOUTH, "", "i", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "e", "d", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "shortcutList", "t", "o", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutResortAdapter$a;", "sortListener", "u", "Landroidx/fragment/app/FragmentActivity;", "a", "Landroidx/fragment/app/FragmentActivity;", "mContext", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "b", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mActionViewModel", "c", "Ljava/util/List;", "mShorcutList", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutResortAdapter$a;", "mSortListener", "Landroid/view/View;", "Landroid/view/View;", "mSortShortcut", "f", "I", "mMoveEndPostion", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartShortcutResortAdapter extends RecyclerView.Adapter<ViewHolder> implements lp.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FragmentActivity mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SmartActionViewModel mActionViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartInfo> mShorcutList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a mSortListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private View mSortShortcut;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mMoveEndPostion;

    /* JADX INFO: compiled from: SmartShortcutResortAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/smart/shortcut/SmartShortcutResortAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemSmartShortcutResortBinding;", "a", "Lcom/tplink/iot/databinding/ItemSmartShortcutResortBinding;", "mBinding", "binding", "<init>", "(Lcom/tplink/iot/view/smart/shortcut/SmartShortcutResortAdapter;Lcom/tplink/iot/databinding/ItemSmartShortcutResortBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemSmartShortcutResortBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartShortcutResortAdapter f57698b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SmartShortcutResortAdapter smartShortcutResortAdapter, ItemSmartShortcutResortBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f57698b = smartShortcutResortAdapter;
            this.mBinding = binding;
        }

        public final void k(SmartInfo smartInfo) {
            kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
            ItemSmartShortcutResortBinding itemSmartShortcutResortBinding = this.mBinding;
            itemSmartShortcutResortBinding.e(smartInfo);
            itemSmartShortcutResortBinding.executePendingBindings();
        }
    }

    /* JADX INFO: compiled from: SmartShortcutResortAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/view/smart/shortcut/SmartShortcutResortAdapter$a;", "", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutResortAdapter$ViewHolder;", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutResortAdapter;", "holder", "Lpf0/j;", "m4", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void m4(ViewHolder viewHolder);
    }

    public SmartShortcutResortAdapter(FragmentActivity mContext) {
        kotlin.jvm.internal.j.h(mContext, "mContext");
        this.mContext = mContext;
        this.mMoveEndPostion = -1;
        SmartActionViewModel smartActionViewModel = (SmartActionViewModel) new ViewModelProvider(mContext).get(SmartActionViewModel.class);
        this.mActionViewModel = smartActionViewModel;
        List<SmartInfo> value = smartActionViewModel.h0().getValue();
        this.mShorcutList = value == null ? new ArrayList<>() : value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(ViewHolder holder) {
        kotlin.jvm.internal.j.h(holder, "$holder");
        holder.itemView.setFocusable(true);
        holder.itemView.setFocusableInTouchMode(true);
        holder.itemView.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(SmartShortcutResortAdapter this$0, ViewHolder holder, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(holder, "$holder");
        if (motionEvent.getAction() != 0) {
            return false;
        }
        a aVar = this$0.mSortListener;
        if (aVar == null) {
            return true;
        }
        aVar.m4(holder);
        return true;
    }

    @Override // lp.s
    public void S(int i11, int i12) {
        if (this.mShorcutList.size() <= 1 || i11 == i12 || i11 < 0 || i11 >= this.mShorcutList.size() || i12 < 0 || i12 >= this.mShorcutList.size()) {
            return;
        }
        Collections.swap(this.mShorcutList, i11, i12);
        notifyItemMoved(i11, i12);
    }

    @Override // lp.s
    public void d(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder != null) {
            int adapterPosition = viewHolder.getAdapterPosition() + 1;
            this.mMoveEndPostion = viewHolder.getAdapterPosition();
            viewHolder.itemView.announceForAccessibility(this.mContext.getString(R.string.talkback_move_end_position, String.valueOf(adapterPosition)));
        }
        if (dn.a.a(this.mContext)) {
            notifyDataSetChanged();
        }
    }

    @Override // lp.s
    public void e(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder != null) {
            viewHolder.itemView.announceForAccessibility(this.mContext.getString(R.string.talkback_move_start_position, String.valueOf(viewHolder.getAdapterPosition() + 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mShorcutList.size();
    }

    @Override // lp.s
    /* JADX INFO: renamed from: i */
    public boolean getMSortable() {
        return true;
    }

    public final List<SmartInfo> o() {
        return this.mShorcutList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.k(this.mShorcutList.get(i11));
        holder.itemView.setContentDescription(this.mContext.getString(R.string.talkback_device_type_reorder, this.mShorcutList.get(i11).getName()) + this.mContext.getString(R.string.talkback_in_list_position, String.valueOf(i11 + 1), String.valueOf(this.mShorcutList.size())));
        if (i11 == this.mMoveEndPostion) {
            holder.itemView.post(new Runnable() { // from class: com.tplink.iot.view.smart.shortcut.t
                @Override // java.lang.Runnable
                public final void run() {
                    SmartShortcutResortAdapter.q(holder);
                }
            });
        }
        View view = this.mSortShortcut;
        if (view == null) {
            kotlin.jvm.internal.j.y("mSortShortcut");
            view = null;
        }
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.tplink.iot.view.smart.shortcut.u
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return SmartShortcutResortAdapter.r(this.f57723a, holder, view2, motionEvent);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_smart_shortcut_resort, parent, false);
        ItemSmartShortcutResortBinding itemSmartShortcutResortBinding = (ItemSmartShortcutResortBinding) viewDataBindingInflate;
        itemSmartShortcutResortBinding.setLifecycleOwner(this.mContext);
        itemSmartShortcutResortBinding.d(this.mActionViewModel);
        ImageView ivShortcutSortPoint = itemSmartShortcutResortBinding.f36739b;
        kotlin.jvm.internal.j.g(ivShortcutSortPoint, "ivShortcutSortPoint");
        this.mSortShortcut = ivShortcutSortPoint;
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate<ItemSmartShortcu…utSortPoint\n            }");
        return new ViewHolder(this, itemSmartShortcutResortBinding);
    }

    public final void t(List<? extends SmartInfo> shortcutList) {
        kotlin.jvm.internal.j.h(shortcutList, "shortcutList");
        this.mShorcutList = shortcutList;
        notifyDataSetChanged();
    }

    public final void u(a sortListener) {
        kotlin.jvm.internal.j.h(sortListener, "sortListener");
        this.mSortListener = sortListener;
    }
}
