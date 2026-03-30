package com.tplink.iot.kasadevices.kasatrv.adapter;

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
import com.tplink.iot.databinding.LayoutListAddNewItemBinding;
import com.tplink.iot.databinding.LayoutListItemPickDeviceForWindowBinding;
import com.tplink.iot.databinding.LayoutTitleListItemDeviceBinding;
import com.tplink.iot.kasadevices.kasatrv.adapter.PickerConcatSensorAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import io.netty.handler.codec.dns.DnsRecord;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PickerConcatSensorAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005)\u0019\u001e*+B\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'J.\u0010\n\u001a\u00020\t2\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\b\u001a\u00020\u0006J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u000e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0018\u0010%\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006,"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "alIoTDevices", "", "selectDeviceId", "mParentDeviceIdMD5", "Lpf0/j;", "o", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "onBindViewHolder", "getItemCount", "getItemViewType", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter$b;", "l", "p", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/q;", "b", "Ljava/util/List;", "deviceList", "c", "selectDeviceList", "d", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter$b;", "itemClickListener", "<init>", "(Landroid/content/Context;)V", "e", "AddNewHolder", "ItemHolder", "TitleHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PickerConcatSensorAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<PickerSensorModel> deviceList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<String> selectDeviceList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private b itemClickListener;

    /* JADX INFO: compiled from: PickerConcatSensorAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter$AddNewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lpf0/j;", "l", "Lcom/tplink/iot/databinding/LayoutListAddNewItemBinding;", "a", "Lcom/tplink/iot/databinding/LayoutListAddNewItemBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter;Lcom/tplink/iot/databinding/LayoutListAddNewItemBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class AddNewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutListAddNewItemBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickerConcatSensorAdapter f43175b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddNewHolder(PickerConcatSensorAdapter pickerConcatSensorAdapter, LayoutListAddNewItemBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.f43175b = pickerConcatSensorAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(PickerConcatSensorAdapter this$0, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            b bVar = this$0.itemClickListener;
            if (bVar != null) {
                bVar.y();
            }
        }

        public final void l() {
            View view = this.itemView;
            final PickerConcatSensorAdapter pickerConcatSensorAdapter = this.f43175b;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PickerConcatSensorAdapter.AddNewHolder.m(pickerConcatSensorAdapter, view2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: PickerConcatSensorAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/q;", "data", "", "position", "Lpf0/j;", "o", "Lcom/tplink/iot/databinding/LayoutListItemPickDeviceForWindowBinding;", "a", "Lcom/tplink/iot/databinding/LayoutListItemPickDeviceForWindowBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter;Lcom/tplink/iot/databinding/LayoutListItemPickDeviceForWindowBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ItemHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutListItemPickDeviceForWindowBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickerConcatSensorAdapter f43177b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemHolder(PickerConcatSensorAdapter pickerConcatSensorAdapter, LayoutListItemPickDeviceForWindowBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.f43177b = pickerConcatSensorAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(PickerConcatSensorAdapter this$0, PickerSensorModel data, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(data, "$data");
            b bVar = this$0.itemClickListener;
            if (bVar != null) {
                bVar.V(data.getBaseALIoTDevice());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(PickerConcatSensorAdapter this$0, PickerSensorModel data, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(data, "$data");
            b bVar = this$0.itemClickListener;
            if (bVar != null) {
                bVar.V(data.getBaseALIoTDevice());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(PickerSensorModel data, PickerConcatSensorAdapter this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
            b bVar;
            b bVar2;
            kotlin.jvm.internal.j.h(data, "$data");
            kotlin.jvm.internal.j.h(this$0, "this$0");
            if (z12) {
                if (z11) {
                    BaseALIoTDevice baseALIoTDevice = data.getBaseALIoTDevice();
                    if (baseALIoTDevice == null || (bVar2 = this$0.itemClickListener) == null) {
                        return;
                    }
                    String deviceId = baseALIoTDevice.getDeviceId();
                    kotlin.jvm.internal.j.g(deviceId, "it.deviceId");
                    bVar2.de(deviceId, true);
                    return;
                }
                BaseALIoTDevice baseALIoTDevice2 = data.getBaseALIoTDevice();
                if (baseALIoTDevice2 == null || (bVar = this$0.itemClickListener) == null) {
                    return;
                }
                String deviceId2 = baseALIoTDevice2.getDeviceId();
                kotlin.jvm.internal.j.g(deviceId2, "it.deviceId");
                bVar.de(deviceId2, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void s(ItemHolder this$0, PickerSensorModel data, PickerConcatSensorAdapter this$1, View view) {
            b bVar;
            b bVar2;
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(data, "$data");
            kotlin.jvm.internal.j.h(this$1, "this$1");
            if (this$0.mBinding.f37526b.isChecked()) {
                BaseALIoTDevice baseALIoTDevice = data.getBaseALIoTDevice();
                if (baseALIoTDevice != null && (bVar2 = this$1.itemClickListener) != null) {
                    String deviceId = baseALIoTDevice.getDeviceId();
                    kotlin.jvm.internal.j.g(deviceId, "it.deviceId");
                    bVar2.de(deviceId, false);
                }
            } else {
                BaseALIoTDevice baseALIoTDevice2 = data.getBaseALIoTDevice();
                if (baseALIoTDevice2 != null && (bVar = this$1.itemClickListener) != null) {
                    String deviceId2 = baseALIoTDevice2.getDeviceId();
                    kotlin.jvm.internal.j.g(deviceId2, "it.deviceId");
                    bVar.de(deviceId2, true);
                }
            }
            this$0.mBinding.f37526b.setChecked(!r2.isChecked());
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void o(final com.tplink.iot.kasadevices.kasatrv.adapter.PickerSensorModel r9, int r10) {
            /*
                Method dump skipped, instruction units count: 494
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.adapter.PickerConcatSensorAdapter.ItemHolder.o(com.tplink.iot.kasadevices.kasatrv.adapter.q, int):void");
        }
    }

    /* JADX INFO: compiled from: PickerConcatSensorAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter$TitleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "data", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;", "a", "Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter;Lcom/tplink/iot/databinding/LayoutTitleListItemDeviceBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class TitleHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutTitleListItemDeviceBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PickerConcatSensorAdapter f43179b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleHolder(PickerConcatSensorAdapter pickerConcatSensorAdapter, LayoutTitleListItemDeviceBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.f43179b = pickerConcatSensorAdapter;
            this.mBinding = mBinding;
        }

        public final void k(String str) {
            this.mBinding.f38306b.setText(str);
        }
    }

    /* JADX INFO: compiled from: PickerConcatSensorAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\b\u001a\u00020\u0006H&J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH&¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter$b;", "", "", "deciceId", "", "isSelected", "Lpf0/j;", "de", "y", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void V(BaseALIoTDevice baseALIoTDevice);

        void de(String str, boolean z11);

        void y();
    }

    public PickerConcatSensorAdapter(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        this.context = context;
        this.deviceList = new ArrayList();
        this.selectDeviceList = new ArrayList();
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

    public final void o(List<? extends BaseALIoTDevice> list, List<String> selectDeviceId, String mParentDeviceIdMD5) {
        kotlin.jvm.internal.j.h(selectDeviceId, "selectDeviceId");
        kotlin.jvm.internal.j.h(mParentDeviceIdMD5, "mParentDeviceIdMD5");
        this.deviceList.clear();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice != null && cs.a.e(baseALIoTDevice)) {
                    if (!TextUtils.equals(baseALIoTDevice.getParentDeviceIDMD5(), mParentDeviceIdMD5)) {
                        arrayList2.add(new PickerSensorModel(baseALIoTDevice, null, null, null, false, false, null, false, DnsRecord.CLASS_NONE, null));
                    } else if (selectDeviceId.contains(baseALIoTDevice.getDeviceId())) {
                        arrayList.add(new PickerSensorModel(baseALIoTDevice, null, null, null, true, true, null, false, BR.text, null));
                    } else {
                        if (baseALIoTDevice.isOnline()) {
                            arrayList.add(new PickerSensorModel(baseALIoTDevice, null, null, null, false, true, null, false, BR.viewState, null));
                        }
                        if (baseALIoTDevice.isDeviceOffLine()) {
                            arrayList.add(new PickerSensorModel(baseALIoTDevice, null, null, null, false, true, null, false, BR.viewState, null));
                        }
                    }
                }
            }
            this.deviceList.addAll(arrayList);
            this.deviceList.add(new PickerSensorModel(null, null, this.context.getString(R.string.temp_correction_add_new_sensor), null, false, false, null, false, 251, null));
            if (!arrayList2.isEmpty()) {
                this.deviceList.add(new PickerSensorModel(null, this.context.getString(R.string.temp_correction_unavailable_sensor), null, null, false, false, null, false, 253, null));
                this.deviceList.addAll(arrayList2);
                this.deviceList.add(new PickerSensorModel(null, null, null, this.context.getString(R.string.window_open_offline_device_note), false, false, null, false, 247, null));
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        if (getItemViewType(i11) == 0) {
            ((TitleHolder) holder).k(this.deviceList.get(i11).getTitle());
            return;
        }
        if (getItemViewType(i11) == 3) {
            ((TitleHolder) holder).k(this.deviceList.get(i11).getDescription());
        } else if (getItemViewType(i11) == 2) {
            ((AddNewHolder) holder).l();
        } else {
            ((ItemHolder) holder).o(this.deviceList.get(i11), i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        if (viewType == 0) {
            ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_title_list_item_device, parent, false);
            kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate<LayoutTitleListI…  false\n                )");
            return new TitleHolder(this, (LayoutTitleListItemDeviceBinding) viewDataBindingInflate);
        }
        if (viewType == 1) {
            ViewDataBinding viewDataBindingInflate2 = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_list_item_pick_device_for_window, parent, false);
            kotlin.jvm.internal.j.g(viewDataBindingInflate2, "inflate<LayoutListItemPi…  false\n                )");
            return new ItemHolder(this, (LayoutListItemPickDeviceForWindowBinding) viewDataBindingInflate2);
        }
        if (viewType != 2) {
            ViewDataBinding viewDataBindingInflate3 = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_title_list_item_device, parent, false);
            kotlin.jvm.internal.j.g(viewDataBindingInflate3, "inflate<LayoutTitleListI…  false\n                )");
            return new TitleHolder(this, (LayoutTitleListItemDeviceBinding) viewDataBindingInflate3);
        }
        ViewDataBinding viewDataBindingInflate4 = DataBindingUtil.inflate(LayoutInflater.from(this.context), R.layout.layout_list_add_new_item, parent, false);
        kotlin.jvm.internal.j.g(viewDataBindingInflate4, "inflate<LayoutListAddNew…  false\n                )");
        return new AddNewHolder(this, (LayoutListAddNewItemBinding) viewDataBindingInflate4);
    }

    public final void p(b l11) {
        kotlin.jvm.internal.j.h(l11, "l");
        this.itemClickListener = l11;
    }
}
