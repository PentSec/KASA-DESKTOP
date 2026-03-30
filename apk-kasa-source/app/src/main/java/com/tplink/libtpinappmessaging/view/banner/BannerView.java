package com.tplink.libtpinappmessaging.view.banner;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial;
import com.tplink.libtpinappmessaging.databinding.LayoutBannerBinding;
import com.tplink.libtpinappmessaging.view.banner.BannerView;
import com.tplink.libtpinappmessaging.view.banner.adapter.MyBannerAdapter;
import com.tplink.libtpinappmessaging.view.banner.indicator.CircleIndicator;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import q70.a;
import q70.b;

/* JADX INFO: compiled from: BannerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u00100\u001a\u00020/\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\b\b\u0002\u00103\u001a\u00020\u0007¢\u0006\u0004\b4\u00105J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0014J0\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0014J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0014J%\u0010\u0019\u001a\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0007H\u0016J\u0010\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010.¨\u00066"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/BannerView;", "Landroid/widget/FrameLayout;", "Lq70/b;", "Lcom/tplink/libtpinappmessaging/cloud/nbu/bean/iam/BannerMaterial;", "Lpf0/j;", "c", "f", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", EventConstants.ClientConnection.NAME_CHANGED, MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "onLayout", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "", "dataList", "", "loopDuration", "g", "(Ljava/util/List;Ljava/lang/Long;)V", "data", "position", "e", "Lq70/a;", "bannerListener", "setBannerListener", "Lcom/tplink/libtpinappmessaging/view/banner/adapter/MyBannerAdapter;", "a", "Lcom/tplink/libtpinappmessaging/view/banner/adapter/MyBannerAdapter;", "bannerAdapter", "Lcom/tplink/libtpinappmessaging/databinding/LayoutBannerBinding;", "b", "Lcom/tplink/libtpinappmessaging/databinding/LayoutBannerBinding;", "binding", "Ljava/util/List;", "mDataList", "d", "Ljava/lang/Long;", "mLoopDuration", "Lq70/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class BannerView extends FrameLayout implements b<BannerMaterial> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private MyBannerAdapter bannerAdapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private LayoutBannerBinding binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends BannerMaterial> mDataList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Long mLoopDuration;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a bannerListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f69804f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BannerView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void c() {
        LayoutBannerBinding layoutBannerBindingC = LayoutBannerBinding.c(LayoutInflater.from(getContext()), this, true);
        j.g(layoutBannerBindingC, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = layoutBannerBindingC;
        if (layoutBannerBindingC == null) {
            j.y("binding");
            layoutBannerBindingC = null;
        }
        layoutBannerBindingC.f69682c.setOnClickListener(new View.OnClickListener() { // from class: m70.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannerView.d(this.f82553a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(BannerView this$0, View view) {
        j.h(this$0, "this$0");
        MyBannerAdapter myBannerAdapter = this$0.bannerAdapter;
        LayoutBannerBinding layoutBannerBinding = null;
        if (myBannerAdapter == null) {
            j.y("bannerAdapter");
            myBannerAdapter = null;
        }
        LayoutBannerBinding layoutBannerBinding2 = this$0.binding;
        if (layoutBannerBinding2 == null) {
            j.y("binding");
        } else {
            layoutBannerBinding = layoutBannerBinding2;
        }
        int iO = myBannerAdapter.o(layoutBannerBinding.f69683d.getCurrentItem());
        a aVar = this$0.bannerListener;
        if (aVar != null) {
            aVar.b(iO);
        }
    }

    private final void f() {
        List<? extends BannerMaterial> list = this.mDataList;
        if (list != null) {
            MyBannerAdapter myBannerAdapter = this.bannerAdapter;
            LayoutBannerBinding layoutBannerBinding = null;
            if (myBannerAdapter == null) {
                j.y("bannerAdapter");
                myBannerAdapter = null;
            }
            LayoutBannerBinding layoutBannerBinding2 = this.binding;
            if (layoutBannerBinding2 == null) {
                j.y("binding");
                layoutBannerBinding2 = null;
            }
            int iO = myBannerAdapter.o(layoutBannerBinding2.f69683d.getCurrentItem()) + 1;
            g(list, this.mLoopDuration);
            LayoutBannerBinding layoutBannerBinding3 = this.binding;
            if (layoutBannerBinding3 == null) {
                j.y("binding");
                layoutBannerBinding3 = null;
            }
            layoutBannerBinding3.f69683d.u(iO, false);
            LayoutBannerBinding layoutBannerBinding4 = this.binding;
            if (layoutBannerBinding4 == null) {
                j.y("binding");
            } else {
                layoutBannerBinding = layoutBannerBinding4;
            }
            layoutBannerBinding.f69683d.D();
        }
    }

    @Override // q70.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void a(BannerMaterial data, int i11) {
        j.h(data, "data");
        a aVar = this.bannerListener;
        if (aVar != null) {
            aVar.a(data, i11);
        }
    }

    public final void g(List<? extends BannerMaterial> dataList, Long loopDuration) {
        j.h(dataList, "dataList");
        LayoutBannerBinding layoutBannerBinding = this.binding;
        MyBannerAdapter myBannerAdapter = null;
        if (layoutBannerBinding == null) {
            j.y("binding");
            layoutBannerBinding = null;
        }
        Banner banner = layoutBannerBinding.f69683d;
        Context context = banner.getContext();
        j.g(context, "context");
        MyBannerAdapter myBannerAdapter2 = new MyBannerAdapter(context, dataList);
        this.bannerAdapter = myBannerAdapter2;
        this.mDataList = dataList;
        this.mLoopDuration = loopDuration;
        myBannerAdapter2.s(this);
        MyBannerAdapter myBannerAdapter3 = this.bannerAdapter;
        if (myBannerAdapter3 == null) {
            j.y("bannerAdapter");
        } else {
            myBannerAdapter = myBannerAdapter3;
        }
        banner.s(myBannerAdapter);
        banner.p(true);
        if (loopDuration != null) {
            banner.J(loopDuration.longValue());
        } else {
            banner.J(3000L);
        }
        banner.v(new CircleIndicator(banner.getContext(), null, 0, 6, null));
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        j.h(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        f();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        LayoutBannerBinding layoutBannerBinding = this.binding;
        if (layoutBannerBinding == null) {
            j.y("binding");
            layoutBannerBinding = null;
        }
        layoutBannerBinding.f69683d.getLayoutParams().height = getMeasuredHeight();
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        setMeasuredDimension(size, (int) (((((double) size) * 1.0d) / ((double) 1040)) * ((double) 330)));
    }

    public final void setBannerListener(a aVar) {
        this.bannerListener = aVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BannerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f69804f = new LinkedHashMap();
        c();
    }

    public /* synthetic */ BannerView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
