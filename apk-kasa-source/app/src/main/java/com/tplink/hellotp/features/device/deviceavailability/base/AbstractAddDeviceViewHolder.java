package com.tplink.hellotp.features.device.deviceavailability.base;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.util.r;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import ld.a;
import u7.i;

/* JADX INFO: compiled from: AbstractAddDeviceViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u0016*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001\tB\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u0011\u001a\u00020\f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/base/AbstractAddDeviceViewHolder;", "Lld/a;", "VM", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "viewModel", "Lpf0/j;", "k", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "ivPrimary", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "l", "()Landroid/widget/TextView;", "tvPrimary", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractAddDeviceViewHolder<VM extends ld.a<?>> extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f14727c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    private static final String f14728d = AbstractAddDeviceViewHolder.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivPrimary;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView tvPrimary;

    /* JADX INFO: compiled from: AbstractAddDeviceViewHolder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/base/AbstractAddDeviceViewHolder$a;", "", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractAddDeviceViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
        ImageView imageView = (ImageView) itemView.findViewById(i.iv_primary);
        j.g(imageView, "itemView.iv_primary");
        this.ivPrimary = imageView;
        TextViewPlus textViewPlus = (TextViewPlus) itemView.findViewById(i.tv_primary);
        j.g(textViewPlus, "itemView.tv_primary");
        this.tvPrimary = textViewPlus;
    }

    public void k(Object viewModel) {
        j.h(viewModel, "viewModel");
        if (viewModel instanceof ld.a) {
            try {
                this.ivPrimary.setImageResource(((ld.a) viewModel).a());
                this.tvPrimary.setText(((ld.a) viewModel).b());
            } catch (Exception e11) {
                String str = f14728d;
                r.b(str, "resourceId: " + ((ld.a) viewModel).a());
                r.b(str, r.d(e11));
            }
        }
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    protected final TextView getTvPrimary() {
        return this.tvPrimary;
    }
}
