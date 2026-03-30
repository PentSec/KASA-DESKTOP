package com.tplink.iot.devices.camerahub.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.databinding.ItemSirenTypeBinding;
import com.tplink.iot.devicecommon.feature.LottieAnimationViewFeature;
import com.tplink.iot.devices.camerahub.adapter.SirenTypeAdapter;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import vq.SirenTypeItem;

/* JADX INFO: compiled from: SirenTypeAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\"?B\u0017\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010$\u001a\u00020!¢\u0006\u0004\b=\u0010>J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001c\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016J\u0014\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0004J\u0016\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\nR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010)\u001a\n &*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u0010:\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006@"}, d2 = {"Lcom/tplink/iot/devices/camerahub/adapter/SirenTypeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/devices/camerahub/adapter/SirenTypeAdapter$SirenTypeViewHolder;", "", "Lvq/a;", "newData", "oldData", "p", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "holder", "position", "Lpf0/j;", "r", "getItemCount", "items", "y", "Lcom/tplink/iot/devices/camerahub/adapter/SirenTypeAdapter$a;", "callback", "v", "item", "x", "", "typeName", "", "isPlaying", "z", "u", "pos", "t", "Landroidx/lifecycle/LifecycleOwner;", "a", "Landroidx/lifecycle/LifecycleOwner;", "mLifecycleOwner", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "mLayoutInflater", "", "c", "Ljava/util/List;", "mItems", "d", "Lcom/tplink/iot/devices/camerahub/adapter/SirenTypeAdapter$a;", "mCallback", "e", "I", "mSelectedPos", "f", "Z", "q", "()Z", "w", "(Z)V", "isPlayIconHiddenAlways", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;)V", "SirenTypeViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SirenTypeAdapter extends RecyclerView.Adapter<SirenTypeViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner mLifecycleOwner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<SirenTypeItem> mItems;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a mCallback;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mSelectedPos;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isPlayIconHiddenAlways;

    /* JADX INFO: compiled from: SirenTypeAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/devices/camerahub/adapter/SirenTypeAdapter$SirenTypeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lpf0/j;", "n", "q", "Lvq/a;", "item", "m", "Lcom/tplink/iot/databinding/ItemSirenTypeBinding;", "a", "Lcom/tplink/iot/databinding/ItemSirenTypeBinding;", "mBinding", "b", "Lvq/a;", "mItem", "<init>", "(Lcom/tplink/iot/devices/camerahub/adapter/SirenTypeAdapter;Lcom/tplink/iot/databinding/ItemSirenTypeBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class SirenTypeViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemSirenTypeBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private SirenTypeItem mItem;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SirenTypeAdapter f39634c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SirenTypeViewHolder(SirenTypeAdapter sirenTypeAdapter, ItemSirenTypeBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f39634c = sirenTypeAdapter;
            this.mBinding = mBinding;
            n();
        }

        private final void n() {
            LottieAnimationViewFeature.Companion companion = LottieAnimationViewFeature.INSTANCE;
            LifecycleOwner lifecycleOwner = this.f39634c.mLifecycleOwner;
            LottieAnimationView lottieAnimationView = this.mBinding.f36700d;
            j.g(lottieAnimationView, "mBinding.lavPlayAnim");
            companion.a(lifecycleOwner, lottieAnimationView, R.raw.ringtone_play);
            View root = this.mBinding.getRoot();
            final SirenTypeAdapter sirenTypeAdapter = this.f39634c;
            root.setOnClickListener(new View.OnClickListener() { // from class: uq.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SirenTypeAdapter.SirenTypeViewHolder.o(this.f90953a, sirenTypeAdapter, view);
                }
            });
            this.mBinding.f36697a.setOnClickListener(new View.OnClickListener() { // from class: uq.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SirenTypeAdapter.SirenTypeViewHolder.p(this.f90955a, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void o(SirenTypeViewHolder this$0, SirenTypeAdapter this$1, View view) {
            j.h(this$0, "this$0");
            j.h(this$1, "this$1");
            int bindingAdapterPosition = this$0.getBindingAdapterPosition();
            SirenTypeItem sirenTypeItem = (SirenTypeItem) this$1.mItems.get(bindingAdapterPosition);
            if (sirenTypeItem.getIsSelected()) {
                return;
            }
            this$1.t(bindingAdapterPosition);
            a aVar = this$1.mCallback;
            if (aVar != null) {
                aVar.d9(sirenTypeItem);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(SirenTypeViewHolder this$0, View view) {
            j.h(this$0, "this$0");
            this$0.q();
        }

        private final void q() {
            SirenTypeItem sirenTypeItem = this.mItem;
            if (sirenTypeItem != null && sirenTypeItem.getIsSelected()) {
                if (sirenTypeItem.getIsPlaying()) {
                    sirenTypeItem.d(false);
                    this.f39634c.notifyItemChanged(getBindingAdapterPosition());
                    a aVar = this.f39634c.mCallback;
                    if (aVar != null) {
                        aVar.i8(sirenTypeItem);
                        return;
                    }
                    return;
                }
                sirenTypeItem.d(true);
                this.f39634c.notifyItemChanged(getBindingAdapterPosition());
                a aVar2 = this.f39634c.mCallback;
                if (aVar2 != null) {
                    aVar2.D7(sirenTypeItem);
                }
            }
        }

        public final void m(SirenTypeItem item) {
            j.h(item, "item");
            this.mItem = item;
            this.mBinding.f(item);
            this.mBinding.executePendingBindings();
            FrameLayout frameLayout = this.mBinding.f36697a;
            j.g(frameLayout, "mBinding.flPlay");
            frameLayout.setVisibility(!item.getIsSelected() || this.f39634c.getIsPlayIconHiddenAlways() ? 4 : 0);
            ImageView imageView = this.mBinding.f36699c;
            j.g(imageView, "mBinding.ivPlay");
            imageView.setVisibility(item.getIsSelected() && !item.getIsPlaying() ? 0 : 8);
            LottieAnimationView lottieAnimationView = this.mBinding.f36700d;
            j.g(lottieAnimationView, "mBinding.lavPlayAnim");
            lottieAnimationView.setVisibility(item.getIsSelected() && item.getIsPlaying() ? 0 : 8);
            LottieAnimationView lottieAnimationView2 = this.mBinding.f36700d;
            if (!item.getIsSelected()) {
                if (lottieAnimationView2.n()) {
                    lottieAnimationView2.h();
                }
            } else if (item.getIsPlaying()) {
                lottieAnimationView2.q();
            } else {
                if (item.getIsPlaying()) {
                    return;
                }
                lottieAnimationView2.h();
            }
        }
    }

    /* JADX INFO: compiled from: SirenTypeAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devices/camerahub/adapter/SirenTypeAdapter$a;", "", "Lvq/a;", "item", "Lpf0/j;", "D7", "i8", "d9", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void D7(SirenTypeItem sirenTypeItem);

        void d9(SirenTypeItem sirenTypeItem);

        void i8(SirenTypeItem sirenTypeItem);
    }

    public SirenTypeAdapter(Context context, LifecycleOwner mLifecycleOwner) {
        j.h(context, "context");
        j.h(mLifecycleOwner, "mLifecycleOwner");
        this.mLifecycleOwner = mLifecycleOwner;
        this.mLayoutInflater = LayoutInflater.from(context);
        this.mItems = new ArrayList();
        this.mSelectedPos = -1;
    }

    private final List<SirenTypeItem> p(List<SirenTypeItem> newData, List<SirenTypeItem> oldData) {
        Object next;
        if (oldData.isEmpty()) {
            return newData;
        }
        ArrayList arrayList = new ArrayList();
        for (SirenTypeItem sirenTypeItem : newData) {
            Iterator<T> it = oldData.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (j.c(((SirenTypeItem) next).getTypeName(), sirenTypeItem.getTypeName())) {
                    break;
                }
            }
            SirenTypeItem sirenTypeItem2 = (SirenTypeItem) next;
            if (sirenTypeItem2 != null) {
                sirenTypeItem.e(sirenTypeItem2.getIsSelected());
                sirenTypeItem.d(sirenTypeItem2.getIsPlaying());
            }
            arrayList.add(sirenTypeItem);
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItems.size();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsPlayIconHiddenAlways() {
        return this.isPlayIconHiddenAlways;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SirenTypeViewHolder holder, int i11) {
        j.h(holder, "holder");
        qb0.a.q("CameraHub", "SirenTypeAdapter.VH bindVH pos: " + i11 + " item: " + this.mItems.get(i11));
        holder.m(this.mItems.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public SirenTypeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemSirenTypeBinding itemSirenTypeBindingD = ItemSirenTypeBinding.d(this.mLayoutInflater, parent, false);
        j.g(itemSirenTypeBindingD, "inflate(mLayoutInflater, parent, false)");
        return new SirenTypeViewHolder(this, itemSirenTypeBindingD);
    }

    public final void t(int i11) {
        qb0.a.q("CameraHub", "SirenTypeAdapter selectSirenType mSelectedPos: " + this.mSelectedPos + " newPos: " + i11);
        if (i11 != this.mSelectedPos) {
            if (i11 >= 0 && i11 < this.mItems.size()) {
                int size = this.mItems.size();
                int i12 = this.mSelectedPos;
                if (i12 >= 0 && i12 < size) {
                    this.mItems.get(i12).e(false);
                    notifyItemChanged(this.mSelectedPos);
                }
                this.mSelectedPos = i11;
                this.mItems.get(i11).e(true);
                notifyItemChanged(i11);
            }
        }
    }

    public final void u(String typeName) {
        j.h(typeName, "typeName");
        Iterator<SirenTypeItem> it = this.mItems.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (j.c(it.next().getTypeName(), typeName)) {
                break;
            } else {
                i11++;
            }
        }
        t(i11);
    }

    public final void v(a callback) {
        j.h(callback, "callback");
        this.mCallback = callback;
    }

    public final void w(boolean z11) {
        this.isPlayIconHiddenAlways = z11;
    }

    public final void x(SirenTypeItem item) {
        j.h(item, "item");
        Iterator<SirenTypeItem> it = this.mItems.iterator();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (j.c(it.next().getTypeName(), item.getTypeName())) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0 && i11 < this.mItems.size()) {
            z11 = true;
        }
        if (z11) {
            this.mItems.set(i11, item);
            notifyItemChanged(i11);
        }
    }

    public final void y(List<SirenTypeItem> items) {
        j.h(items, "items");
        List<SirenTypeItem> listP = p(items, this.mItems);
        this.mItems.clear();
        this.mItems.addAll(listP);
        notifyDataSetChanged();
    }

    public final void z(String typeName, boolean z11) {
        j.h(typeName, "typeName");
        Iterator<SirenTypeItem> it = this.mItems.iterator();
        boolean z12 = false;
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (j.c(it.next().getTypeName(), typeName)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0 && i11 < this.mItems.size()) {
            z12 = true;
        }
        if (z12) {
            this.mItems.get(i11).d(z11);
            notifyItemChanged(i11);
        }
    }
}
