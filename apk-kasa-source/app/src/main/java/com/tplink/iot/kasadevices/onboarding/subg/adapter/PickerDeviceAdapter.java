package com.tplink.iot.kasadevices.onboarding.subg.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.a;
import com.tplink.iot.databinding.LayoutListAddNewItemBinding;
import com.tplink.iot.databinding.LayoutListItemPickDeviceBinding;
import com.tplink.iot.databinding.LayoutTitleListItemDeviceBinding;
import com.tplink.iot.kasadevices.kasatrv.adapter.PickerSensorModel;
import com.tplink.iot.kasadevices.onboarding.subg.adapter.PickerDeviceAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import io.netty.handler.codec.dns.DnsRecord;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PickerDeviceAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00050\u001e#12B\u000f\u0012\u0006\u0010 \u001a\u00020\u001d¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J(\u0010\r\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0006\u0010\u0016\u001a\u00020\nJ\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00063"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "position", "Lpf0/j;", "s", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "alIoTDevices", "", "selectDeviceId", "mParentDeviceIdMD5", "v", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "holder", "onBindViewHolder", "getItemCount", "getItemViewType", "u", "id", "x", "t", "Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter$b;", "l", "w", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/q;", "b", "Ljava/util/List;", "deviceList", "c", "Ljava/lang/String;", "d", "lastSelectDeviceId", "e", "Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter$b;", "itemClickListener", "<init>", "(Landroid/content/Context;)V", "f", "AddNewHolder", "ItemHolder", "TitleHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PickerDeviceAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<PickerSensorModel> deviceList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String selectDeviceId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String lastSelectDeviceId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private b itemClickListener;

    /* JADX INFO: compiled from: PickerDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter$AddNewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lpf0/j;", "l", "Lcom/tplink/iot/databinding/LayoutListAddNewItemBinding;", "a", "Lcom/tplink/iot/databinding/LayoutListAddNewItemBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter;Lcom/tplink/iot/databinding/LayoutListAddNewItemBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class AddNewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutListAddNewItemBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickerDeviceAdapter f44585b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddNewHolder(PickerDeviceAdapter pickerDeviceAdapter, LayoutListAddNewItemBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f44585b = pickerDeviceAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(PickerDeviceAdapter this$0, View view) {
            j.h(this$0, "this$0");
            b bVar = this$0.itemClickListener;
            if (bVar != null) {
                bVar.y();
            }
        }

        public final void l() {
            View view = this.itemView;
            final PickerDeviceAdapter pickerDeviceAdapter = this.f44585b;
            view.setOnClickListener(new View.OnClickListener() { // from class: hs.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PickerDeviceAdapter.AddNewHolder.m(pickerDeviceAdapter, view2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: PickerDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/q;", "data", "", "position", "Lpf0/j;", "n", "Lcom/tplink/iot/databinding/LayoutListItemPickDeviceBinding;", "a", "Lcom/tplink/iot/databinding/LayoutListItemPickDeviceBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter;Lcom/tplink/iot/databinding/LayoutListItemPickDeviceBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ItemHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutListItemPickDeviceBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickerDeviceAdapter f44587b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemHolder(PickerDeviceAdapter pickerDeviceAdapter, LayoutListItemPickDeviceBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f44587b = pickerDeviceAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void o(PickerDeviceAdapter this$0, PickerSensorModel data, View view) {
            j.h(this$0, "this$0");
            j.h(data, "$data");
            b bVar = this$0.itemClickListener;
            if (bVar != null) {
                bVar.V(data.getBaseALIoTDevice());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(PickerSensorModel data, PickerDeviceAdapter this$0, ItemHolder this$1, int i11, CompoundButton compoundButton, boolean z11, boolean z12) {
            j.h(data, "$data");
            j.h(this$0, "this$0");
            j.h(this$1, "this$1");
            if (z12) {
                if (!z11) {
                    String str = this$0.selectDeviceId;
                    BaseALIoTDevice baseALIoTDevice = data.getBaseALIoTDevice();
                    if (TextUtils.equals(str, baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null)) {
                        this$1.mBinding.f37512b.setChecked(true);
                        return;
                    }
                    return;
                }
                BaseALIoTDevice baseALIoTDevice2 = data.getBaseALIoTDevice();
                if (baseALIoTDevice2 != null) {
                    this$0.lastSelectDeviceId = this$0.selectDeviceId;
                    String deviceId = baseALIoTDevice2.getDeviceId();
                    j.g(deviceId, "it.deviceId");
                    this$0.selectDeviceId = deviceId;
                    this$0.s(i11);
                    b bVar = this$0.itemClickListener;
                    if (bVar != null) {
                        bVar.q4(data.getBaseALIoTDevice());
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(ItemHolder this$0, PickerDeviceAdapter this$1, PickerSensorModel data, int i11, View view) {
            j.h(this$0, "this$0");
            j.h(this$1, "this$1");
            j.h(data, "$data");
            if (this$0.mBinding.f37512b.isChecked()) {
                return;
            }
            this$0.mBinding.f37512b.setChecked(true);
            this$1.lastSelectDeviceId = this$1.selectDeviceId;
            BaseALIoTDevice baseALIoTDevice = data.getBaseALIoTDevice();
            String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
            if (deviceId == null) {
                deviceId = "";
            }
            this$1.selectDeviceId = deviceId;
            this$1.s(i11);
            b bVar = this$1.itemClickListener;
            if (bVar != null) {
                bVar.q4(data.getBaseALIoTDevice());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void n(final com.tplink.iot.kasadevices.kasatrv.adapter.PickerSensorModel r10, final int r11) {
            /*
                Method dump skipped, instruction units count: 439
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.onboarding.subg.adapter.PickerDeviceAdapter.ItemHolder.n(com.tplink.iot.kasadevices.kasatrv.adapter.q, int):void");
        }
    }

    /* JADX INFO: compiled from: PickerDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter$TitleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "data", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;", "a", "Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter;Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class TitleHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutTitleListItemDeviceBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickerDeviceAdapter f44589b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleHolder(PickerDeviceAdapter pickerDeviceAdapter, LayoutTitleListItemDeviceBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f44589b = pickerDeviceAdapter;
            this.mBinding = mBinding;
        }

        public final void k(String str) {
            this.mBinding.f38306b.setText(str);
        }
    }

    /* JADX INFO: compiled from: PickerDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/subg/adapter/PickerDeviceAdapter$b;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lpf0/j;", "q4", "y", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void V(BaseALIoTDevice baseALIoTDevice);

        void q4(BaseALIoTDevice baseALIoTDevice);

        void y();
    }

    public PickerDeviceAdapter(Context context) {
        j.h(context, "context");
        this.context = context;
        this.deviceList = new ArrayList();
        this.selectDeviceId = "";
        this.lastSelectDeviceId = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(int i11) {
        int i12 = 0;
        for (Object obj : this.deviceList) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                r.r();
            }
            ((PickerSensorModel) obj).i(i12 == i11);
            i12 = i13;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.deviceList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.deviceList.get(position).getBaseALIoTDevice() != null) {
            return 1;
        }
        if (this.deviceList.get(position).getAddNew() != null) {
            return 2;
        }
        return this.deviceList.get(position).getTitle() != null ? 0 : 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i11) {
        j.h(holder, "holder");
        if (getItemViewType(i11) == 0) {
            ((TitleHolder) holder).k(this.deviceList.get(i11).getTitle());
            return;
        }
        if (getItemViewType(i11) == 3) {
            ((TitleHolder) holder).k(this.deviceList.get(i11).getDescription());
        } else if (getItemViewType(i11) == 2) {
            ((AddNewHolder) holder).l();
        } else {
            ((ItemHolder) holder).n(this.deviceList.get(i11), i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        if (viewType == 0) {
            ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_title_list_item_device, parent, false);
            j.g(viewDataBindingInflate, "inflate<LayoutTitleListI…  false\n                )");
            return new TitleHolder(this, (LayoutTitleListItemDeviceBinding) viewDataBindingInflate);
        }
        if (viewType == 1) {
            ViewDataBinding viewDataBindingInflate2 = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_list_item_pick_device, parent, false);
            j.g(viewDataBindingInflate2, "inflate<LayoutListItemPi…  false\n                )");
            return new ItemHolder(this, (LayoutListItemPickDeviceBinding) viewDataBindingInflate2);
        }
        if (viewType != 2) {
            ViewDataBinding viewDataBindingInflate3 = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_title_list_item_device, parent, false);
            j.g(viewDataBindingInflate3, "inflate<LayoutTitleListI…  false\n                )");
            return new TitleHolder(this, (LayoutTitleListItemDeviceBinding) viewDataBindingInflate3);
        }
        ViewDataBinding viewDataBindingInflate4 = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_list_add_new_item, parent, false);
        j.g(viewDataBindingInflate4, "inflate<LayoutListAddNew…  false\n                )");
        return new AddNewHolder(this, (LayoutListAddNewItemBinding) viewDataBindingInflate4);
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getLastSelectDeviceId() {
        return this.lastSelectDeviceId;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getSelectDeviceId() {
        return this.selectDeviceId;
    }

    public final void v(List<? extends BaseALIoTDevice> list, String selectDeviceId, String mParentDeviceIdMD5) {
        j.h(selectDeviceId, "selectDeviceId");
        j.h(mParentDeviceIdMD5, "mParentDeviceIdMD5");
        this.deviceList.clear();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice != null && a.f15228a.h(baseALIoTDevice.getDeviceModel()) && TextUtils.equals(baseALIoTDevice.getParentDeviceIDMD5(), mParentDeviceIdMD5)) {
                    if (TextUtils.equals(baseALIoTDevice.getDeviceId(), selectDeviceId)) {
                        arrayList.add(new PickerSensorModel(baseALIoTDevice, null, null, null, true, true, null, false, BR.text, null));
                    } else {
                        if (baseALIoTDevice.isOnline()) {
                            arrayList.add(new PickerSensorModel(baseALIoTDevice, null, null, null, false, true, null, false, BR.viewState, null));
                        }
                        if (baseALIoTDevice.isDeviceOffLine()) {
                            arrayList2.add(new PickerSensorModel(baseALIoTDevice, null, null, null, false, false, null, false, DnsRecord.CLASS_NONE, null));
                        }
                    }
                }
            }
            this.deviceList.addAll(arrayList);
            if (!arrayList2.isEmpty()) {
                this.deviceList.add(new PickerSensorModel(null, this.context.getString(R.string.ke110_ob_unavailable_devices), null, null, false, false, null, false, 253, null));
                this.deviceList.addAll(arrayList2);
            }
        }
        notifyDataSetChanged();
    }

    public final void w(b l11) {
        j.h(l11, "l");
        this.itemClickListener = l11;
    }

    public final void x(String id2) {
        j.h(id2, "id");
        this.selectDeviceId = id2;
    }
}
