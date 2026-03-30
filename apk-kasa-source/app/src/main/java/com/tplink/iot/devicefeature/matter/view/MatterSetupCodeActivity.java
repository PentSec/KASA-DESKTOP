package com.tplink.iot.devicefeature.matter.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tplink.iot.databinding.ActivityFragmentContainerHostBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.kasa_android.R;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MatterSetupCodeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000f\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/view/MatterSetupCodeActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityFragmentContainerHostBinding;", "", "tag", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "fragmentProducer", "Lpf0/j;", "fh", "", "getLayoutId", "initData", "initView", "Lcom/tplink/iot/devicefeature/matter/view/MatterSetupCodeActivity$PageType;", "a", "Lcom/tplink/iot/devicefeature/matter/view/MatterSetupCodeActivity$PageType;", "mPageType", "<init>", "()V", "c", "PageType", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MatterSetupCodeActivity extends IoTMVVMBaseActivity<ActivityFragmentContainerHostBinding> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f39456b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private PageType mPageType = PageType.SETUP_CODE;

    /* JADX INFO: compiled from: MatterSetupCodeActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/view/MatterSetupCodeActivity$PageType;", "", "(Ljava/lang/String;I)V", "SETUP_CODE", "BIND_TO_MATTER", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum PageType {
        SETUP_CODE,
        BIND_TO_MATTER
    }

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.matter.view.MatterSetupCodeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MatterSetupCodeActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/view/MatterSetupCodeActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lcom/tplink/iot/devicefeature/matter/view/MatterSetupCodeActivity$PageType;", "pageType", "Lpf0/j;", "a", "EXTRA_PAGE_TYPE", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, PageType pageType) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(pageType, "pageType");
            Intent intent = new Intent(context, (Class<?>) MatterSetupCodeActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("Extra.PageType", pageType);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MatterSetupCodeActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39457a;

        static {
            int[] iArr = new int[PageType.values().length];
            try {
                iArr[PageType.SETUP_CODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PageType.BIND_TO_MATTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f39457a = iArr;
        }
    }

    private final void fh(String str, yf0.a<? extends Fragment> aVar) {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().show(fragmentFindFragmentByTag).commit();
        } else {
            getSupportFragmentManager().beginTransaction().add(getMBinding().f26888a.getId(), aVar.invoke(), str).commit();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f39456b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f39456b;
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
        return R.layout.activity_fragment_container_host;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("Extra.PageType") : null;
        PageType pageType = serializableExtra instanceof PageType ? (PageType) serializableExtra : null;
        if (pageType == null) {
            pageType = PageType.SETUP_CODE;
        }
        this.mPageType = pageType;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        int i11 = b.f39457a[this.mPageType.ordinal()];
        if (i11 == 1) {
            fh("MatterSetupCodeFragment.Tag", new yf0.a<Fragment>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterSetupCodeActivity.initView.1
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // yf0.a
                public final Fragment invoke() {
                    return MatterSetupCodeFragment.INSTANCE.a(MatterSetupCodeActivity.this.getMDeviceIdMD5());
                }
            });
        } else {
            if (i11 != 2) {
                return;
            }
            fh("MatterBindToMatterFragment.Tag", new yf0.a<Fragment>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterSetupCodeActivity.initView.2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // yf0.a
                public final Fragment invoke() {
                    return MatterBindToMatterFragment.INSTANCE.a(MatterSetupCodeActivity.this.getMDeviceIdMD5());
                }
            });
        }
    }
}
