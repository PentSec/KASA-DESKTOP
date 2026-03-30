package com.tplink.iot.view.home.message;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.PopupWindow;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.home.HomeFamilySelectBean;
import com.tplink.iot.adapter.notification.NotDisturbAddDeviceAdapter;
import com.tplink.iot.adapter.notification.NotDisturbAddDeviceOneTypeAdapter;
import com.tplink.iot.base.BaseKtActivity;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.databinding.ActivityNotDisturbAddDeviceBinding;
import com.tplink.iot.model.notification.DeviceFamilyBean;
import com.tplink.iot.view.home.message.NotDisturbAddDeviceActivity;
import com.tplink.iot.view.home.message.z;
import com.tplink.iot.viewmodel.notification.NotDisturbViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: NotDisturbAddDeviceActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b/\u00100J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\u0012\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0005H\u0016R\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010$\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/tplink/iot/view/home/message/NotDisturbAddDeviceActivity;", "Lcom/tplink/iot/base/BaseKtActivity;", "Lcom/tplink/iot/databinding/ActivityNotDisturbAddDeviceBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/adapter/notification/NotDisturbAddDeviceOneTypeAdapter$a;", "", "familyIndex", "Lpf0/j;", "yh", "th", "Lcom/tplink/iot/model/notification/a;", "familyBean", "vh", "Landroid/view/View;", "view", "rh", "wh", "Lcom/tplink/iot/cloud/bean/family/common/FamilyInfo;", "", "qh", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "v", "onClick", "selectNum", "l9", "", "c", "Ljava/util/List;", "mFamilyInfoList", "d", "mFamily", "e", "I", "mCurrentFamilyIndex", "Lcom/tplink/iot/view/home/message/z;", "f", "Lcom/tplink/iot/view/home/message/z;", "familyListPopupMenu", "Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "g", "Lpf0/f;", "ph", "()Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotDisturbAddDeviceActivity extends BaseKtActivity<ActivityNotDisturbAddDeviceBinding> implements View.OnClickListener, NotDisturbAddDeviceOneTypeAdapter.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mCurrentFamilyIndex;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private z familyListPopupMenu;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f50810i = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<FamilyInfo> mFamilyInfoList = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<DeviceFamilyBean> mFamily = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<NotDisturbViewModel>() { // from class: com.tplink.iot.view.home.message.NotDisturbAddDeviceActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final NotDisturbViewModel invoke() {
            return (NotDisturbViewModel) new ViewModelProvider(this.this$0).get(NotDisturbViewModel.class);
        }
    });

    /* JADX INFO: compiled from: NotDisturbAddDeviceActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/home/message/NotDisturbAddDeviceActivity$a", "Lcom/tplink/iot/view/home/message/z$a;", "Landroid/view/View;", "view", "", "position", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements z.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<HomeFamilySelectBean> f50811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NotDisturbAddDeviceActivity f50812b;

        a(List<HomeFamilySelectBean> list, NotDisturbAddDeviceActivity notDisturbAddDeviceActivity) {
            this.f50811a = list;
            this.f50812b = notDisturbAddDeviceActivity;
        }

        @Override // com.tplink.iot.view.home.message.z.a
        public void a(View view, int i11) {
            kotlin.jvm.internal.j.h(view, "view");
            if (i11 < 0 || i11 >= this.f50811a.size()) {
                return;
            }
            this.f50812b.mCurrentFamilyIndex = i11;
            NotDisturbAddDeviceActivity notDisturbAddDeviceActivity = this.f50812b;
            notDisturbAddDeviceActivity.yh(notDisturbAddDeviceActivity.mCurrentFamilyIndex);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.home.message.NotDisturbAddDeviceActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotDisturbAddDeviceActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/iot/cloud/bean/family/common/FamilyInfo;", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<List<? extends FamilyInfo>, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(yf0.l tmp0, Object obj) {
            kotlin.jvm.internal.j.h(tmp0, "$tmp0");
            tmp0.invoke(obj);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends FamilyInfo> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends FamilyInfo> it) {
            List<? extends FamilyInfo> list = it;
            boolean z11 = true;
            if (list == null || list.isEmpty()) {
                NotDisturbAddDeviceActivity.hh(NotDisturbAddDeviceActivity.this).f28449c.setVisibility(4);
                NotDisturbAddDeviceActivity.this.th();
                return;
            }
            if (NotDisturbAddDeviceActivity.this.mFamilyInfoList.isEmpty()) {
                List list2 = NotDisturbAddDeviceActivity.this.mFamilyInfoList;
                kotlin.jvm.internal.j.g(it, "it");
                list2.addAll(list);
                List list3 = NotDisturbAddDeviceActivity.this.mFamilyInfoList;
                if (list3 != null && !list3.isEmpty()) {
                    z11 = false;
                }
                if (!z11) {
                    String string = NotDisturbAddDeviceActivity.this.getString(R.string.home_all_device);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.home_all_device)");
                    NotDisturbAddDeviceActivity.this.mFamilyInfoList.add(0, new FamilyInfo(string, string));
                }
                MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataW = NotDisturbAddDeviceActivity.this.ph().w();
                final NotDisturbAddDeviceActivity notDisturbAddDeviceActivity = NotDisturbAddDeviceActivity.this;
                final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.view.home.message.NotDisturbAddDeviceActivity.subscribeToViewModel.1.1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list4) {
                        invoke2(list4);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(List<? extends BaseALIoTDevice> list4) {
                        List<? extends BaseALIoTDevice> list5 = list4;
                        int i11 = 0;
                        if (list5 == null || list5.isEmpty()) {
                            NotDisturbAddDeviceActivity.hh(notDisturbAddDeviceActivity).f28449c.setVisibility(4);
                            notDisturbAddDeviceActivity.th();
                            return;
                        }
                        NotDisturbViewModel notDisturbViewModelPh = notDisturbAddDeviceActivity.ph();
                        NotDisturbAddDeviceActivity notDisturbAddDeviceActivity2 = notDisturbAddDeviceActivity;
                        List<DeviceFamilyBean> listN = notDisturbViewModelPh.N(notDisturbAddDeviceActivity2, list4, notDisturbAddDeviceActivity2.mFamilyInfoList);
                        if (listN.isEmpty()) {
                            NotDisturbAddDeviceActivity.hh(notDisturbAddDeviceActivity).f28449c.setVisibility(4);
                            notDisturbAddDeviceActivity.th();
                            return;
                        }
                        NotDisturbAddDeviceActivity.hh(notDisturbAddDeviceActivity).f28449c.setVisibility(0);
                        notDisturbAddDeviceActivity.mFamily.clear();
                        notDisturbAddDeviceActivity.mFamily.addAll(listN);
                        notDisturbAddDeviceActivity.mCurrentFamilyIndex = 0;
                        List list6 = notDisturbAddDeviceActivity.mFamily;
                        NotDisturbAddDeviceActivity notDisturbAddDeviceActivity3 = notDisturbAddDeviceActivity;
                        for (Object obj : list6) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                kotlin.collections.r.r();
                            }
                            if (notDisturbAddDeviceActivity3.ph().H(((DeviceFamilyBean) obj).getFamilyId())) {
                                notDisturbAddDeviceActivity3.mCurrentFamilyIndex = i11;
                            }
                            i11 = i12;
                        }
                        NotDisturbAddDeviceActivity notDisturbAddDeviceActivity4 = notDisturbAddDeviceActivity;
                        notDisturbAddDeviceActivity4.yh(notDisturbAddDeviceActivity4.mCurrentFamilyIndex);
                    }
                };
                mediatorLiveDataW.observe(notDisturbAddDeviceActivity, new Observer() { // from class: com.tplink.iot.view.home.message.d
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        NotDisturbAddDeviceActivity.AnonymousClass1.b(lVar, obj);
                    }
                });
            }
        }
    }

    public static final /* synthetic */ ActivityNotDisturbAddDeviceBinding hh(NotDisturbAddDeviceActivity notDisturbAddDeviceActivity) {
        return notDisturbAddDeviceActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotDisturbViewModel ph() {
        return (NotDisturbViewModel) this.mViewModel.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String qh(com.tplink.iot.cloud.bean.family.common.FamilyInfo r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L5
            java.lang.String r3 = ""
            goto L4e
        L5:
            r0 = 2131955533(0x7f130f4d, float:1.9547596E38)
            java.lang.String r0 = r2.getString(r0)
            java.lang.String r1 = "getString(R.string.home_all_device)"
            kotlin.jvm.internal.j.g(r0, r1)
            java.lang.String r1 = r3.getId()
            boolean r1 = kotlin.jvm.internal.j.c(r1, r0)
            if (r1 == 0) goto L1d
            r3 = r0
            goto L49
        L1d:
            boolean r0 = r3.isDefault()
            if (r0 == 0) goto L45
            java.lang.String r0 = r3.getName()
            if (r0 == 0) goto L45
            java.lang.String r0 = r3.getName()
            java.lang.String r1 = "familyBean.name"
            kotlin.jvm.internal.j.g(r0, r1)
            int r0 = r0.length()
            if (r0 != 0) goto L3a
            r0 = 1
            goto L3b
        L3a:
            r0 = 0
        L3b:
            if (r0 == 0) goto L45
            r3 = 2131955542(0x7f130f56, float:1.9547614E38)
            java.lang.String r3 = r2.getString(r3)
            goto L49
        L45:
            java.lang.String r3 = r3.getName()
        L49:
            java.lang.String r0 = "{\n            val allStr…e\n            }\n        }"
            kotlin.jvm.internal.j.g(r3, r0)
        L4e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.home.message.NotDisturbAddDeviceActivity.qh(com.tplink.iot.cloud.bean.family.common.FamilyInfo):java.lang.String");
    }

    private final void rh(View view) {
        z zVar = this.familyListPopupMenu;
        if (zVar != null && zVar.isShowing()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : this.mFamilyInfoList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            FamilyInfo familyInfo = (FamilyInfo) obj;
            HomeFamilySelectBean homeFamilySelectBean = new HomeFamilySelectBean();
            homeFamilySelectBean.setFamilyId(familyInfo.getId());
            homeFamilySelectBean.setFamilyName(qh(familyInfo));
            homeFamilySelectBean.setSelected(i11 == this.mCurrentFamilyIndex);
            arrayList.add(homeFamilySelectBean);
            i11 = i12;
        }
        z zVar2 = new z(this, arrayList);
        zVar2.setAnimationStyle(R.style.home_popupAnim);
        zVar2.g(new a(arrayList, this));
        zVar2.h(view);
        ObjectAnimator.ofFloat(getMBinding().f28448b, View.ROTATION.getName(), 180.0f).start();
        zVar2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.tplink.iot.view.home.message.c
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                NotDisturbAddDeviceActivity.sh(this.f50885a);
            }
        });
        this.familyListPopupMenu = zVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(NotDisturbAddDeviceActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ObjectAnimator.ofFloat(this$0.getMBinding().f28448b, View.ROTATION.getName(), -180.0f, 0.0f).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void vh(DeviceFamilyBean deviceFamilyBean) {
        ActivityNotDisturbAddDeviceBinding mBinding = getMBinding();
        mBinding.f28451e.setVisibility(0);
        mBinding.f28451e.setLayoutManager(new LinearLayoutManager(this));
        NotDisturbAddDeviceAdapter notDisturbAddDeviceAdapter = new NotDisturbAddDeviceAdapter(R.layout.item_devices_of_one_type_add, ph(), this);
        mBinding.f28451e.setAdapter(notDisturbAddDeviceAdapter);
        notDisturbAddDeviceAdapter.p0(deviceFamilyBean.a());
    }

    private final void wh(int i11) {
        FamilyInfo familyInfo;
        ActivityNotDisturbAddDeviceBinding mBinding = getMBinding();
        try {
            familyInfo = this.mFamilyInfoList.get(i11);
        } catch (Exception e11) {
            e11.printStackTrace();
            familyInfo = null;
        }
        mBinding.f28452f.setText(qh(familyInfo));
        List<DeviceFamilyBean> list = this.mFamily;
        if (list == null || list.isEmpty()) {
            mBinding.f28449c.setVisibility(4);
            return;
        }
        if (this.mFamily.size() == 1) {
            mBinding.f28449c.setVisibility(0);
            mBinding.f28448b.setVisibility(8);
        } else {
            mBinding.f28449c.setVisibility(0);
            mBinding.f28448b.setVisibility(0);
            mBinding.f28449c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.home.message.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NotDisturbAddDeviceActivity.xh(this.f50883a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(NotDisturbAddDeviceActivity this$0, View it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        this$0.rh(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yh(int i11) {
        DeviceFamilyBean deviceFamilyBean;
        try {
            deviceFamilyBean = this.mFamily.get(i11);
        } catch (Exception unused) {
            deviceFamilyBean = null;
        }
        if (deviceFamilyBean == null) {
            th();
            return;
        }
        getMBinding();
        wh(i11);
        vh(deviceFamilyBean);
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public int getLayoutId() {
        return R.layout.activity_not_disturb_add_device;
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().f28450d);
    }

    @Override // com.tplink.iot.adapter.notification.NotDisturbAddDeviceOneTypeAdapter.a
    public void l9(int i11) {
        getMBinding().f28453g.setText(getString(R.string.add_devices) + '(' + i11 + ')');
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            onBackPressed();
        }
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(this);
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MutableLiveData<List<FamilyInfo>> mutableLiveDataZ = ph().z();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        mutableLiveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.view.home.message.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotDisturbAddDeviceActivity.uh(anonymousClass1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void th() {
    }
}
