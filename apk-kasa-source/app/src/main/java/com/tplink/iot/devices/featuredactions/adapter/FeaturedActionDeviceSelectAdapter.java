package com.tplink.iot.devices.featuredactions.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.devices.featuredactions.adapter.FeaturedActionDeviceSelectAdapter;
import com.tplink.iot.view.firmware.FirmwareSlideActivity;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.t;
import pf0.j;
import yf0.l;
import yq.DevicePlaceholder;
import yq.FeaturedActionDeviceInfo;
import yq.FeaturedActionDeviceSelectBean;

/* JADX INFO: compiled from: FeaturedActionDeviceSelectAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001$\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u000bH\u0002J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J \u0010\u0016\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0003H\u0016J\"\u0010\u001b\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017J\u001a\u0010 \u001a\u00020\u000b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u001eR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010*\u001a\u0004\u0018\u00010\u000e*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010.\u001a\u0004\u0018\u00010+*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u001a\u00100\u001a\u0004\u0018\u00010\u000e*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010)R\u001a\u00102\u001a\u0004\u0018\u00010+*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010-R\u001a\u00106\u001a\u0004\u0018\u000103*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u001a\u00108\u001a\u0004\u0018\u000103*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00105¨\u0006="}, d2 = {"Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionDeviceSelectAdapter;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", "Lyq/d;", "", "position", "", "Q", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "holder", "data", "pos", "Lpf0/j;", ExifInterface.LONGITUDE_EAST, "P", "Landroid/widget/TextView;", "tv", "Lyq/a;", "U", "R", "getItemViewType", "viewType", "p", "D", "", "Lyq/c;", "deviceList", "devicePlaceholders", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "L", "Lkotlin/Function1;", "onChange", ExifInterface.LONGITUDE_WEST, "d", "Lyf0/l;", "mSelectedItemsChangeListener", "com/tplink/iot/devices/featuredactions/adapter/FeaturedActionDeviceSelectAdapter$a", "e", "Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionDeviceSelectAdapter$a;", "mDeviceComparator", "M", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Landroid/widget/TextView;", "tvDeviceName", "Landroid/widget/ImageView;", "I", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Landroid/widget/ImageView;", "ivDeviceImage", "O", "tvSubTitle", "J", "ivDeviceSelect", "Landroid/view/View;", "H", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Landroid/view/View;", "flIndicator", "K", "llFirmware", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FeaturedActionDeviceSelectAdapter extends GeneralAdapter<FeaturedActionDeviceSelectBean> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l<? super Boolean, j> mSelectedItemsChangeListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a mDeviceComparator;

    /* JADX INFO: compiled from: FeaturedActionDeviceSelectAdapter.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/devices/featuredactions/adapter/FeaturedActionDeviceSelectAdapter$a", "Ljava/util/Comparator;", "Lyq/d;", "Lkotlin/Comparator;", "o1", "o2", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Comparator<FeaturedActionDeviceSelectBean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f39921a;

        a(Context context) {
            this.f39921a = context;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(FeaturedActionDeviceSelectBean o12, FeaturedActionDeviceSelectBean o22) {
            FeaturedActionDeviceInfo deviceInfo;
            FeaturedActionDeviceInfo deviceInfo2;
            if (o12 == null || (deviceInfo = o12.getDeviceInfo()) == null) {
                return 1;
            }
            if (o22 == null || (deviceInfo2 = o22.getDeviceInfo()) == null) {
                return -1;
            }
            String strF = q.f(this.f39921a, deviceInfo.getDevice());
            kotlin.jvm.internal.j.g(strF, "getDeviceName(context, d1.device)");
            String strF2 = q.f(this.f39921a, deviceInfo2.getDevice());
            kotlin.jvm.internal.j.g(strF2, "getDeviceName(context, d2.device)");
            if (deviceInfo.getIsSupport()) {
                if (deviceInfo2.getIsSupport()) {
                    return t.o(strF, strF2, true);
                }
            } else {
                if (!deviceInfo.b()) {
                    if (deviceInfo2.getIsSupport() || deviceInfo2.b()) {
                        return 1;
                    }
                    return t.o(strF, strF2, true);
                }
                if (deviceInfo2.getIsSupport()) {
                    return 1;
                }
                if (deviceInfo2.b()) {
                    return t.o(strF, strF2, true);
                }
            }
            return -1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeaturedActionDeviceSelectAdapter(Context context) {
        super(context, null, 2, null);
        kotlin.jvm.internal.j.h(context, "context");
        this.mDeviceComparator = new a(context);
    }

    private final void E(GeneralAdapter.GeneralVH generalVH, final FeaturedActionDeviceSelectBean featuredActionDeviceSelectBean, final int i11) {
        BaseALIoTDevice device;
        d.d(generalVH.itemView, Q(i11 - 1), Q(i11 + 1) || i11 == getItemCount() - 1);
        FeaturedActionDeviceInfo deviceInfo = featuredActionDeviceSelectBean.getDeviceInfo();
        if (deviceInfo != null && (device = deviceInfo.getDevice()) != null) {
            Context mContext = getMContext();
            ImageView imageViewI = I(generalVH);
            kotlin.jvm.internal.j.e(imageViewI);
            q.t(mContext, device, imageViewI);
            TextView textViewM = M(generalVH);
            if (textViewM != null) {
                textViewM.setText(q.f(getMContext(), device));
            }
            ImageView imageViewI2 = I(generalVH);
            if (imageViewI2 != null) {
                imageViewI2.setActivated(true);
            }
        }
        FeaturedActionDeviceInfo deviceInfo2 = featuredActionDeviceSelectBean.getDeviceInfo();
        boolean z11 = deviceInfo2 != null && deviceInfo2.getIsSupport();
        FeaturedActionDeviceInfo deviceInfo3 = featuredActionDeviceSelectBean.getDeviceInfo();
        boolean z12 = deviceInfo3 != null && deviceInfo3.b();
        if (z11) {
            Context mContext2 = getMContext();
            FeaturedActionDeviceInfo deviceInfo4 = featuredActionDeviceSelectBean.getDeviceInfo();
            String strE = q.e(mContext2, deviceInfo4 != null ? deviceInfo4.getDevice() : null);
            TextView textViewO = O(generalVH);
            if (textViewO != null) {
                textViewO.setText(strE);
                textViewO.setVisibility(strE == null || strE.length() == 0 ? 8 : 0);
            }
            ImageView imageViewJ = J(generalVH);
            if (imageViewJ != null) {
                imageViewJ.setVisibility(0);
                imageViewJ.setImageResource(featuredActionDeviceSelectBean.getIsSelected() ? R.mipmap.home_plug_off_selecter_selected : R.mipmap.home_plug_off_selecter_unselected);
            }
            View viewH = H(generalVH);
            if (viewH != null) {
                viewH.setVisibility(0);
            }
            View viewK = K(generalVH);
            if (viewK != null) {
                viewK.setVisibility(8);
            }
            View view = generalVH.itemView;
            view.setEnabled(true);
            view.setAlpha(1.0f);
            view.setOnClickListener(new View.OnClickListener() { // from class: xq.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FeaturedActionDeviceSelectAdapter.F(featuredActionDeviceSelectBean, this, i11, view2);
                }
            });
            return;
        }
        if (z11 || !z12) {
            TextView textViewO2 = O(generalVH);
            if (textViewO2 != null) {
                textViewO2.setVisibility(0);
                textViewO2.setText(R.string.scene_device_not_support);
            }
            View viewH2 = H(generalVH);
            if (viewH2 != null) {
                viewH2.setVisibility(8);
            }
            View view2 = generalVH.itemView;
            view2.setEnabled(false);
            view2.setAlpha(0.5f);
            view2.setOnClickListener(null);
            return;
        }
        TextView textViewO3 = O(generalVH);
        if (textViewO3 != null) {
            textViewO3.setVisibility(0);
            textViewO3.setText(R.string.scene_device_not_support);
        }
        View viewH3 = H(generalVH);
        if (viewH3 != null) {
            viewH3.setVisibility(0);
        }
        View viewK2 = K(generalVH);
        if (viewK2 != null) {
            viewK2.setVisibility(0);
        }
        ImageView imageViewJ2 = J(generalVH);
        if (imageViewJ2 != null) {
            imageViewJ2.setVisibility(8);
        }
        View view3 = generalVH.itemView;
        view3.setEnabled(true);
        view3.setAlpha(1.0f);
        view3.setOnClickListener(new View.OnClickListener() { // from class: xq.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                FeaturedActionDeviceSelectAdapter.G(this.f92891a, view4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(FeaturedActionDeviceSelectBean data, FeaturedActionDeviceSelectAdapter this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(data, "$data");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        data.g(!data.getIsSelected());
        this$0.z(i11, data);
        this$0.R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(FeaturedActionDeviceSelectAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.P();
    }

    private final View H(GeneralAdapter.GeneralVH generalVH) {
        return generalVH.getView(R.id.fl_indicator);
    }

    private final ImageView I(GeneralAdapter.GeneralVH generalVH) {
        return (ImageView) generalVH.getView(R.id.iv_device_image);
    }

    private final ImageView J(GeneralAdapter.GeneralVH generalVH) {
        return (ImageView) generalVH.getView(R.id.iv_device_select);
    }

    private final View K(GeneralAdapter.GeneralVH generalVH) {
        return generalVH.getView(R.id.ll_firmware);
    }

    private final TextView M(GeneralAdapter.GeneralVH generalVH) {
        return (TextView) generalVH.getView(R.id.tv_device_name);
    }

    private final TextView O(GeneralAdapter.GeneralVH generalVH) {
        return (TextView) generalVH.getView(R.id.tv_subtitle);
    }

    private final void P() {
        FirmwareSlideActivity.Bh(getMContext(), "FeaturedActionHostActivity");
    }

    private final boolean Q(int position) {
        FeaturedActionDeviceSelectBean featuredActionDeviceSelectBeanO = o(position);
        return (featuredActionDeviceSelectBeanO != null ? featuredActionDeviceSelectBeanO.getType() : -1) == 0;
    }

    private final void R() {
        l<? super Boolean, j> lVar = this.mSelectedItemsChangeListener;
        if (lVar != null) {
            List<FeaturedActionDeviceSelectBean> listS = s();
            boolean z11 = false;
            if (!(listS instanceof Collection) || !listS.isEmpty()) {
                Iterator<T> it = listS.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((FeaturedActionDeviceSelectBean) it.next()).getIsSelected()) {
                        z11 = true;
                        break;
                    }
                }
            }
            lVar.invoke(Boolean.valueOf(!z11));
        }
    }

    private final void U(TextView textView, final DevicePlaceholder devicePlaceholder) {
        w0.c(textView, getMContext().getString(R.string.wss_function_learn_more), ContextCompat.getColor(getMContext(), R.color.common_iot_purple), new w0.i() { // from class: xq.d
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                FeaturedActionDeviceSelectAdapter.V(this.f92892a, devicePlaceholder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(FeaturedActionDeviceSelectAdapter this$0, DevicePlaceholder data) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(data, "$data");
        WssAmazonInstrWebActivity.mh(this$0.getMContext(), data.getUrl());
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, FeaturedActionDeviceSelectBean data, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        kotlin.jvm.internal.j.h(data, "data");
        int type = data.getType();
        if (type == 1) {
            E(holder, data, i11);
            return;
        }
        if (type != 2) {
            holder.m(R.id.tv_smart_list_type_name, data.getTitle());
            return;
        }
        DevicePlaceholder devicePlaceholder = data.getDevicePlaceholder();
        if (devicePlaceholder != null) {
            holder.m(R.id.tv_device_name, devicePlaceholder.getName());
            ImageView imageView = (ImageView) holder.getView(R.id.iv_device_image);
            if (imageView != null) {
                imageView.setImageResource(devicePlaceholder.getIconRes());
            }
            ImageView imageView2 = (ImageView) holder.getView(R.id.iv_device_image);
            if (imageView2 != null) {
                imageView2.setActivated(true);
            }
            TextView textView = (TextView) holder.getView(R.id.tv_extra);
            if (textView != null) {
                U(textView, devicePlaceholder);
            }
        }
    }

    public final List<BaseALIoTDevice> L() {
        BaseALIoTDevice device;
        ArrayList arrayList = new ArrayList();
        List<FeaturedActionDeviceSelectBean> listS = s();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listS) {
            FeaturedActionDeviceSelectBean featuredActionDeviceSelectBean = (FeaturedActionDeviceSelectBean) obj;
            if (featuredActionDeviceSelectBean.e() && featuredActionDeviceSelectBean.getIsSelected()) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            FeaturedActionDeviceInfo deviceInfo = ((FeaturedActionDeviceSelectBean) it.next()).getDeviceInfo();
            if (deviceInfo != null && (device = deviceInfo.getDevice()) != null) {
                arrayList.add(device);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[LOOP:1: B:11:0x0047->B:60:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T(java.util.List<yq.FeaturedActionDeviceInfo> r12, java.util.List<yq.DevicePlaceholder> r13) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.featuredactions.adapter.FeaturedActionDeviceSelectAdapter.T(java.util.List, java.util.List):void");
    }

    public final void W(l<? super Boolean, j> onChange) {
        kotlin.jvm.internal.j.h(onChange, "onChange");
        this.mSelectedItemsChangeListener = onChange;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return s().get(position).getType();
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public int p(int viewType) {
        return viewType != 1 ? viewType != 2 ? R.layout.layout_feature_action_title : R.layout.item_device_placeholder : R.layout.item_featured_action_device;
    }
}
