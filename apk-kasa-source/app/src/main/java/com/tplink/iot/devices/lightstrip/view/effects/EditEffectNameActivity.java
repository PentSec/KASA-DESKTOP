package com.tplink.iot.devices.lightstrip.view.effects;

import android.content.Context;
import android.content.Intent;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import com.tplink.iot.databinding.ActivityEditEffectsNameBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: EditEffectNameActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001cB\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J*\u0010\u0019\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0016J*\u0010\u001b\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0016R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006/"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/EditEffectNameActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityEditEffectsNameBinding;", "Landroid/text/TextWatcher;", "Lpf0/j;", "gh", "", "getLayoutId", "initData", "initView", "subscribeToViewModel", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Landroid/text/Editable;", "s", "afterTextChanged", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "a", "Landroid/view/MenuItem;", "mDoneMenuBtn", "Lcom/tplink/libbaseui/base/widget/DrawableEditText;", "b", "Lpf0/f;", "fh", "()Lcom/tplink/libbaseui/base/widget/DrawableEditText;", "mNameEt", "c", "Ljava/lang/CharSequence;", "mNameCharSequence", "", "d", "Ljava/lang/String;", "mOriginName", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EditEffectNameActivity extends IoTMVVMBaseActivity<ActivityEditEffectsNameBinding> implements TextWatcher {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private MenuItem mDoneMenuBtn;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private CharSequence mNameCharSequence;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f40333e = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mNameEt = kotlin.b.b(new yf0.a<DrawableEditText>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.EditEffectNameActivity$mNameEt$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final DrawableEditText invoke() {
            DrawableEditText drawableEditText = this.this$0.getMBinding().f26651a;
            kotlin.jvm.internal.j.g(drawableEditText, "mBinding.editEffectName");
            return drawableEditText;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mOriginName = "";

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.view.effects.EditEffectNameActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EditEffectNameActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/EditEffectNameActivity$a;", "", "Landroid/content/Context;", "context", "", "originName", "Landroid/content/Intent;", "a", "EXTRA_EFFECT_NAME", "Ljava/lang/String;", "", "REQUEST_CODE_EFFECT_NAME", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Intent a(Context context, String originName) {
            kotlin.jvm.internal.j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) EditEffectNameActivity.class);
            intent.putExtra("EffectName", originName);
            return intent;
        }

        private Companion() {
        }
    }

    private final DrawableEditText fh() {
        return (DrawableEditText) this.mNameEt.getValue();
    }

    private final void gh() {
        String string = fh().getText().toString();
        Intent intent = new Intent();
        intent.putExtra("EffectName", string);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40333e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40333e;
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

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void afterTextChanged(android.text.Editable r5) {
        /*
            r4 = this;
            java.lang.String r0 = "s"
            kotlin.jvm.internal.j.h(r5, r0)
            java.lang.CharSequence r0 = r4.mNameCharSequence
            if (r0 != 0) goto Lb
            java.lang.String r0 = ""
        Lb:
            java.lang.String r1 = r0.toString()
            java.nio.charset.Charset r2 = kotlin.text.d.UTF_8
            byte[] r1 = r1.getBytes(r2)
            java.lang.String r2 = "this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.j.g(r1, r2)
            int r1 = r1.length
            r2 = 32
            r3 = 1
            if (r1 <= r2) goto L3e
            int r1 = r0.length()
            int r1 = r1 - r3
            int r0 = r0.length()
            r5.delete(r1, r0)
            com.tplink.libbaseui.base.widget.DrawableEditText r0 = r4.fh()
            r0.setText(r5)
            com.tplink.libbaseui.base.widget.DrawableEditText r0 = r4.fh()
            int r1 = r5.length()
            r0.setSelection(r1)
        L3e:
            android.view.MenuItem r0 = r4.mDoneMenuBtn
            if (r0 != 0) goto L43
            goto L71
        L43:
            java.lang.String r1 = r5.toString()
            int r1 = r1.length()
            r2 = 0
            if (r1 <= 0) goto L50
            r1 = r3
            goto L51
        L50:
            r1 = r2
        L51:
            if (r1 == 0) goto L6d
            java.lang.String r1 = r4.mOriginName
            int r1 = r1.length()
            if (r1 != 0) goto L5d
            r1 = r3
            goto L5e
        L5d:
            r1 = r2
        L5e:
            if (r1 != 0) goto L6e
            java.lang.String r1 = r4.mOriginName
            java.lang.String r5 = r5.toString()
            boolean r5 = kotlin.jvm.internal.j.c(r1, r5)
            if (r5 != 0) goto L6d
            goto L6e
        L6d:
            r3 = r2
        L6e:
            r0.setEnabled(r3)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.lightstrip.view.effects.EditEffectNameActivity.afterTextChanged(android.text.Editable):void");
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_edit_effects_name;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("EffectName") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mOriginName = stringExtra;
        this.mNameCharSequence = stringExtra;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        fh().m();
        fh().f(this);
        if (this.mOriginName.length() > 0) {
            com.tplink.iot.Utils.iot.q.r(fh(), this.mOriginName, 32);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onCreateOptionsMenu(android.view.Menu r7) {
        /*
            r6 = this;
            android.view.MenuInflater r0 = r6.getMenuInflater()
            r1 = 2131623953(0x7f0e0011, float:1.8875072E38)
            r0.inflate(r1, r7)
            r0 = 0
            if (r7 == 0) goto L4a
            r1 = 2131361921(0x7f0a0081, float:1.8343608E38)
            android.view.MenuItem r1 = r7.findItem(r1)
            if (r1 == 0) goto L4a
            java.lang.CharSequence r2 = r6.mNameCharSequence
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L25
            int r2 = r2.length()
            if (r2 != 0) goto L23
            goto L25
        L23:
            r2 = r3
            goto L26
        L25:
            r2 = r4
        L26:
            if (r2 != 0) goto L46
            java.lang.String r2 = r6.mOriginName
            int r2 = r2.length()
            if (r2 != 0) goto L32
            r2 = r4
            goto L33
        L32:
            r2 = r3
        L33:
            if (r2 != 0) goto L45
            java.lang.String r2 = r6.mOriginName
            java.lang.CharSequence r5 = r6.mNameCharSequence
            if (r5 == 0) goto L3f
            java.lang.String r0 = r5.toString()
        L3f:
            boolean r0 = kotlin.jvm.internal.j.c(r2, r0)
            if (r0 != 0) goto L46
        L45:
            r3 = r4
        L46:
            r1.setEnabled(r3)
            r0 = r1
        L4a:
            r6.mDoneMenuBtn = r0
            boolean r7 = super.onCreateOptionsMenu(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.lightstrip.view.effects.EditEffectNameActivity.onCreateOptionsMenu(android.view.Menu):boolean");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != R.id.action_done) {
            return super.onOptionsItemSelected(item);
        }
        gh();
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.mNameCharSequence = charSequence;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
