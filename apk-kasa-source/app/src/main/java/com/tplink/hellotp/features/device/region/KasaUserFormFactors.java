package com.tplink.hellotp.features.device.region;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.hellotp.features.device.region.KasaFormFactorType;
import com.tplink.hellotp.util.d;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.video.analytics.model.VideoAnalyticsState;
import e9.c;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.m;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import kotlin.text.StringsKt__StringsKt;
import pf0.h;
import wf0.g;

/* JADX INFO: compiled from: KasaUserFormFactors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0019\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J \u0010\r\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004J\u0016\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u0018\u0010\u001e\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0018\u0010\u001f\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tR\u0016\u0010!\u001a\u0004\u0018\u00010 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R$\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "", "Le9/c;", "accountSettingPersistence", "", "getUserCountryCode", "resType", "", "resId", "Landroid/content/Context;", "context", "getResourceIdByType", "resKey", "getResourceKeyByType", "baseResName", "suffix", "createResourceName", "Ljava/io/File;", "file", "extractFilePath", "extractFileExtension", "extractFileNameWithoutExtension", "Lpf0/j;", VideoAnalyticsState.STATE_INIT, "inputFileName", "getFileNameFromAssets", "iconKey", "getImageResourceKey", "stringKey", "getStringResourceKey", "getImageResourceId", "getStringResourceId", "Landroid/content/res/AssetManager;", "assetManager", "Landroid/content/res/AssetManager;", "Le9/c;", "Lcom/tplink/hellotp/features/device/region/KasaFormFactor;", "<set-?>", "userFormFactor", "Lcom/tplink/hellotp/features/device/region/KasaFormFactor;", "getUserFormFactor", "()Lcom/tplink/hellotp/features/device/region/KasaFormFactor;", "<init>", "(Landroid/content/res/AssetManager;Le9/c;)V", "Companion", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaUserFormFactors {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String JSON_FILE_PATH = "form_factors.json";
    private static final String TAG;
    private static final String ausForm = "AS/NZS 3112";
    private static final String ausSuffix = "aus";
    private static KasaFormFactor defaultUserFormFactor = null;
    private static final String euForm = "CEE 7";
    private static final String euSuffix = "eu";
    private static FormFactor[] formFactorsJsonArray = null;
    private static final Map<String, KasaFormFactor> formFactorsMap;
    private static final List<String> suffixLookupOrder;
    private static final String ukForm = "BS 1363";
    private static final String ukSuffix = "uk";
    private static final String usForm = "NEMA";
    private static final String usSuffix = "";
    private final c accountSettingPersistence;
    private final AssetManager assetManager;
    private KasaFormFactor userFormFactor;

    /* JADX INFO: compiled from: KasaUserFormFactors.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R$\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors$Companion;", "", "()V", "JSON_FILE_PATH", "", "TAG", "getTAG", "()Ljava/lang/String;", "ausForm", "ausSuffix", "defaultUserFormFactor", "Lcom/tplink/hellotp/features/device/region/KasaFormFactor;", "euForm", "euSuffix", "formFactorsJsonArray", "", "Lcom/tplink/hellotp/features/device/region/FormFactor;", "getFormFactorsJsonArray", "()[Lcom/tplink/hellotp/features/device/region/FormFactor;", "setFormFactorsJsonArray", "([Lcom/tplink/hellotp/features/device/region/FormFactor;)V", "[Lcom/tplink/hellotp/features/device/region/FormFactor;", "formFactorsMap", "", "getFormFactorsMap", "()Ljava/util/Map;", "suffixLookupOrder", "", "ukForm", "ukSuffix", "usForm", "usSuffix", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final FormFactor[] getFormFactorsJsonArray() {
            return KasaUserFormFactors.formFactorsJsonArray;
        }

        public final Map<String, KasaFormFactor> getFormFactorsMap() {
            return KasaUserFormFactors.formFactorsMap;
        }

        public final String getTAG() {
            return KasaUserFormFactors.TAG;
        }

        public final void setFormFactorsJsonArray(FormFactor[] formFactorArr) {
            KasaUserFormFactors.formFactorsJsonArray = formFactorArr;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = KasaUserFormFactors.class.getSimpleName();
        j.g(simpleName, "KasaUserFormFactors::class.java.simpleName");
        TAG = simpleName;
        KasaFormFactorType.US us2 = KasaFormFactorType.US.INSTANCE;
        defaultUserFormFactor = new KasaFormFactor(us2, "");
        suffixLookupOrder = r.l("", euSuffix, ukSuffix, ausSuffix);
        formFactorsMap = i0.i(h.a(usForm, new KasaFormFactor(us2, "")), h.a(euForm, new KasaFormFactor(KasaFormFactorType.EU.INSTANCE, euSuffix)), h.a(ukForm, new KasaFormFactor(KasaFormFactorType.UK.INSTANCE, ukSuffix)), h.a(ausForm, new KasaFormFactor(KasaFormFactorType.AUS.INSTANCE, ausSuffix)));
    }

    public KasaUserFormFactors(AssetManager assetManager, c accountSettingPersistence) {
        j.h(accountSettingPersistence, "accountSettingPersistence");
        this.assetManager = assetManager;
        this.accountSettingPersistence = accountSettingPersistence;
        this.userFormFactor = defaultUserFormFactor;
    }

    private final String createResourceName(String baseResName, String suffix) {
        if (TextUtils.isEmpty(suffix)) {
            p pVar = p.f81172a;
            String str = String.format(baseResName, Arrays.copyOf(new Object[0], 0));
            j.g(str, "format(format, *args)");
            return str;
        }
        p pVar2 = p.f81172a;
        String str2 = String.format(baseResName + "_%1s", Arrays.copyOf(new Object[]{suffix}, 1));
        j.g(str2, "format(format, *args)");
        return str2;
    }

    private final String extractFileExtension(File file) {
        return g.a(file);
    }

    private final String extractFileNameWithoutExtension(File file) {
        String name = file.getName();
        j.g(name, "file.name");
        return StringsKt__StringsKt.E0(name, ".", null, 2, null);
    }

    private final String extractFilePath(File file) {
        String parent = file.getParent();
        j.g(parent, "file.parent");
        return parent;
    }

    private final int getResourceIdByType(String resType, int resId, Context context) {
        try {
            String resKey = context.getResources().getResourceEntryName(resId);
            j.g(resKey, "resKey");
            int identifier = context.getResources().getIdentifier(createResourceName(resKey, this.userFormFactor.getSuffix()), resType, context.getPackageName());
            if (identifier != 0) {
                return identifier;
            }
            Iterator<String> it = suffixLookupOrder.iterator();
            while (it.hasNext()) {
                int identifier2 = context.getResources().getIdentifier(createResourceName(resKey, it.next()), resType, context.getPackageName());
                if (identifier2 != 0) {
                    return identifier2;
                }
            }
        } catch (Resources.NotFoundException e11) {
            com.tplink.hellotp.util.r.b(TAG, com.tplink.hellotp.util.r.d(e11));
        }
        return resId;
    }

    private final String getResourceKeyByType(String resType, String resKey, Context context) {
        String strCreateResourceName = createResourceName(resKey, this.userFormFactor.getSuffix());
        try {
            if (context.getResources().getIdentifier(strCreateResourceName, resType, context.getPackageName()) != 0) {
                return strCreateResourceName;
            }
            Iterator<String> it = suffixLookupOrder.iterator();
            while (it.hasNext()) {
                String strCreateResourceName2 = createResourceName(resKey, it.next());
                if (context.getResources().getIdentifier(strCreateResourceName2, resType, context.getPackageName()) != 0) {
                    return strCreateResourceName2;
                }
            }
        } catch (Resources.NotFoundException e11) {
            com.tplink.hellotp.util.r.b(TAG, com.tplink.hellotp.util.r.d(e11));
        }
        return resKey;
    }

    private final String getUserCountryCode(c accountSettingPersistence) {
        String countryCode = accountSettingPersistence.b();
        if (TextUtils.isEmpty(countryCode)) {
            countryCode = com.tplink.common.h.a();
        }
        j.g(countryCode, "countryCode");
        return countryCode;
    }

    public final String getFileNameFromAssets(String inputFileName) {
        j.h(inputFileName, "inputFileName");
        File file = new File(inputFileName);
        String strExtractFilePath = extractFilePath(file);
        if (strExtractFilePath == null) {
            return inputFileName;
        }
        AssetManager assetManager = this.assetManager;
        String[] list = assetManager != null ? assetManager.list(strExtractFilePath) : null;
        if (list == null) {
            return inputFileName;
        }
        String strExtractFileExtension = extractFileExtension(file);
        String strExtractFileNameWithoutExtension = extractFileNameWithoutExtension(file);
        String str = createResourceName(strExtractFileNameWithoutExtension, this.userFormFactor.getSuffix()) + '.' + strExtractFileExtension;
        if (m.o(list, str)) {
            return strExtractFilePath + '/' + str;
        }
        for (String str2 : suffixLookupOrder) {
            String str3 = createResourceName(strExtractFileNameWithoutExtension, this.userFormFactor.getSuffix()) + '.' + strExtractFileExtension;
            if (m.o(list, str3)) {
                return strExtractFilePath + '/' + str3;
            }
        }
        return inputFileName;
    }

    public final int getImageResourceId(@DrawableRes int resId, Context context) {
        j.h(context, "context");
        return getResourceIdByType("drawable", resId, context);
    }

    public final String getImageResourceKey(String iconKey, Context context) {
        j.h(iconKey, "iconKey");
        j.h(context, "context");
        return getResourceKeyByType("drawable", iconKey, context);
    }

    public final int getStringResourceId(@StringRes int resId, Context context) {
        j.h(context, "context");
        return getResourceIdByType("string", resId, context);
    }

    public final String getStringResourceKey(String stringKey, Context context) {
        j.h(stringKey, "stringKey");
        j.h(context, "context");
        return getResourceKeyByType("string", stringKey, context);
    }

    public final KasaFormFactor getUserFormFactor() {
        return this.userFormFactor;
    }

    public final void init() {
        String strA;
        if (formFactorsJsonArray == null && (strA = d.a(this.assetManager, JSON_FILE_PATH)) != null) {
            try {
                formFactorsJsonArray = (FormFactor[]) Utils.C(strA, FormFactor[].class);
            } catch (Exception e11) {
                com.tplink.hellotp.util.r.b(TAG, com.tplink.hellotp.util.r.d(e11));
            }
        }
        FormFactor[] formFactorArr = formFactorsJsonArray;
        if (formFactorArr != null) {
            String userCountryCode = getUserCountryCode(this.accountSettingPersistence);
            for (FormFactor formFactor : formFactorArr) {
                if (j.c(userCountryCode, formFactor.getCode())) {
                    KasaFormFactor kasaFormFactor = formFactorsMap.get(formFactor.getForm());
                    if (kasaFormFactor == null) {
                        kasaFormFactor = defaultUserFormFactor;
                    }
                    this.userFormFactor = kasaFormFactor;
                    return;
                }
            }
        }
    }
}
