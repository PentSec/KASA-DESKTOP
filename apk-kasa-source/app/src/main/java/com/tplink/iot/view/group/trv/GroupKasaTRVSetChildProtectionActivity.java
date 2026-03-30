package com.tplink.iot.view.group.trv;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.RadioGroup;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.databinding.ActivityGroupKasaTrvSetChildProtectionBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.group.trv.GroupKasaTRVSetChildProtectionActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: GroupKasaTRVSetChildProtectionActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0012B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\u001a\u0010\u0010\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupKasaTRVSetChildProtectionActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityGroupKasaTrvSetChildProtectionBinding;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "", "ih", "", "getLayoutId", "Lpf0/j;", "initData", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/widget/RadioGroup;", MigrationParams.Trait.GROUP, "checkedId", "onCheckedChanged", "", "a", "Ljava/lang/String;", "mGroupId", "Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "b", "Lpf0/f;", "jh", "()Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "mViewModel", "<init>", "()V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupKasaTRVSetChildProtectionActivity extends IoTMVVMBaseActivity<ActivityGroupKasaTrvSetChildProtectionBinding> implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f50504c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<GroupSettingViewModel>() { // from class: com.tplink.iot.view.group.trv.GroupKasaTRVSetChildProtectionActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupSettingViewModel invoke() {
            return (GroupSettingViewModel) new ViewModelProvider(this.this$0).get(GroupSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupKasaTRVSetChildProtectionActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GroupKasaTRVSetChildProtectionActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupKasaTRVSetChildProtectionActivity$a;", "", "Landroid/app/Activity;", "activity", "", "groupId", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String groupId) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(groupId, "groupId");
            Intent intent = new Intent(activity, (Class<?>) GroupKasaTRVSetChildProtectionActivity.class);
            intent.putExtra("GROUP_ID", groupId);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupKasaTRVSetChildProtectionActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: GroupKasaTRVSetChildProtectionActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "", "syncFailedDeviceIds", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass2 extends Lambda implements yf0.l<List<String>, pf0.j> {
        AnonymousClass2() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(GroupKasaTRVSetChildProtectionActivity this$0, List list, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            f0.w(this$0);
            this$0.jh().a0(list, this$0.ih());
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<String> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final List<String> list) {
            f0.j();
            if (list.size() == 0) {
                TSnackbar.x(GroupKasaTRVSetChildProtectionActivity.this, R.string.settings_sync_to_group_device_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
            } else {
                final GroupKasaTRVSetChildProtectionActivity groupKasaTRVSetChildProtectionActivity = GroupKasaTRVSetChildProtectionActivity.this;
                com.tplink.iot.Utils.iot.t.k(groupKasaTRVSetChildProtectionActivity, list, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.view.group.trv.i
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        GroupKasaTRVSetChildProtectionActivity.AnonymousClass2.b(groupKasaTRVSetChildProtectionActivity, list, dialogInterface, i11);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ih() {
        return getMBinding().f27014b.isChecked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupSettingViewModel jh() {
        return (GroupSettingViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(GroupKasaTRVSetChildProtectionActivity this$0, ChildProtectionBean childProtectionBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f27015c.setOnCheckedChangeListener(null);
        if (childProtectionBean == null) {
            this$0.getMBinding().f27015c.clearCheck();
        } else if (childProtectionBean.getEnable()) {
            this$0.getMBinding().f27015c.check(R.id.enable_rb);
        } else {
            this$0.getMBinding().f27015c.check(R.id.disable_rb);
        }
        this$0.getMBinding().f27015c.setOnCheckedChangeListener(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f50504c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f50504c;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_group_kasa_trv_set_child_protection;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("GROUP_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
        jh().Y(this.mGroupId);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_child_protection_title);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        if (i11 == R.id.disable_rb) {
            f0.w(this);
            jh().Z(this.mGroupId, false);
        } else {
            if (i11 != R.id.enable_rb) {
                return;
            }
            f0.w(this);
            jh().Z(this.mGroupId, true);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().f27015c.clearCheck();
        getMBinding().f27015c.setOnCheckedChangeListener(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        jh().C().observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupKasaTRVSetChildProtectionActivity.kh(this.f50557a, (ChildProtectionBean) obj);
            }
        });
        MediatorLiveData<List<String>> mediatorLiveDataN = jh().N();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        mediatorLiveDataN.observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupKasaTRVSetChildProtectionActivity.subscribeToViewModel$lambda$1(anonymousClass2, obj);
            }
        });
    }
}
