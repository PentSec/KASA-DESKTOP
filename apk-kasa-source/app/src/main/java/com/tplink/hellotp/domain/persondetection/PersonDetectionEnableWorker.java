package com.tplink.hellotp.domain.persondetection;

import android.content.Context;
import androidx.work.Constraints;
import androidx.work.CoroutineWorker;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkerParameters;
import com.tplink.hellotp.util.r;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pf0.h;

/* JADX INFO: compiled from: PersonDetectionEnableWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0003\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/domain/persondetection/PersonDetectionEnableWorker;", "Landroidx/work/CoroutineWorker;", "Landroidx/work/ListenableWorker$Result;", "doWork", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PersonDetectionEnableWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f11413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f11414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f11415d;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.persondetection.PersonDetectionEnableWorker$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PersonDetectionEnableWorker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001f\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/domain/persondetection/PersonDetectionEnableWorker$a;", "", "Landroid/content/Context;", "context", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", PreviewAudio.AUDIO_ENABLE, "Lpf0/j;", "a", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "EXTRA_DEVICE_ID", "b", "EXTRA_ENABLE_PERSON_DETECTION", "c", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context context, DeviceContext deviceContext, boolean z11) throws Throwable {
            j.h(context, "context");
            j.h(deviceContext, "deviceContext");
            int i11 = 0;
            Pair[] pairArr = {h.a(b(), deviceContext.getDeviceId()), h.a(c(), Boolean.valueOf(z11))};
            Data.Builder builder = new Data.Builder();
            while (i11 < 2) {
                Pair pair = pairArr[i11];
                i11++;
                builder.put((String) pair.getFirst(), pair.getSecond());
            }
            Data dataBuild = builder.build();
            j.g(dataBuild, "dataBuilder.build()");
            Constraints constraintsBuild = new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build();
            j.g(constraintsBuild, "Builder()\n              …                 .build()");
            OneTimeWorkRequest oneTimeWorkRequestBuild = new OneTimeWorkRequest.Builder(PersonDetectionEnableWorker.class).setInitialDelay(3L, TimeUnit.MINUTES).setInputData(dataBuild).setConstraints(constraintsBuild).build();
            j.g(oneTimeWorkRequestBuild, "OneTimeWorkRequestBuilde…                 .build()");
            r.a(d(), "enqueuing work with work manager");
            WorkManager.getInstance(context.getApplicationContext()).enqueue(oneTimeWorkRequestBuild);
        }

        public final String b() {
            return PersonDetectionEnableWorker.f11414c;
        }

        public final String c() {
            return PersonDetectionEnableWorker.f11415d;
        }

        public final String d() {
            return PersonDetectionEnableWorker.f11413b;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.persondetection.PersonDetectionEnableWorker$doWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: PersonDetectionEnableWorker.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @d(c = "com.tplink.hellotp.domain.persondetection.PersonDetectionEnableWorker", f = "PersonDetectionEnableWorker.kt", l = {60, 64}, m = "doWork")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PersonDetectionEnableWorker.this.doWork(this);
        }
    }

    static {
        String simpleName = PersonDetectionEnableWorker.class.getSimpleName();
        f11413b = simpleName;
        f11414c = simpleName + "_EXTRA_DEVICE_ID";
        f11415d = simpleName + "_EXTRA_ENABLE_PERSON_DETECTION";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonDetectionEnableWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        j.h(appContext, "appContext");
        j.h(workerParams, "workerParams");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object doWork(kotlin.coroutines.c<? super androidx.work.ListenableWorker.Result> r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.persondetection.PersonDetectionEnableWorker.doWork(kotlin.coroutines.c):java.lang.Object");
    }
}
