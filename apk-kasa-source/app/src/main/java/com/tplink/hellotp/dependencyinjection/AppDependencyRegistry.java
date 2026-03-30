package com.tplink.hellotp.dependencyinjection;

import android.app.Application;
import com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl;
import com.tplink.hellotp.data.colorpreset.ColorPresetRepositoryImpl;
import com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl;
import com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl;
import com.tplink.hellotp.data.kasacare.KasaCareRepositoryImpl;
import com.tplink.hellotp.data.kasacare.KasaCareSubscriptionVersionInteractor;
import com.tplink.hellotp.data.lightingeffects.LightingEffectsRepositoryImpl;
import com.tplink.hellotp.data.lightingeffects.custom.CustomizedEffectsRepositoryImpl;
import com.tplink.hellotp.data.lightingeffects.predefined.PredefinedEffectsRepositoryImpl;
import com.tplink.hellotp.data.lightingeffects.predefined.template.PredefinedEffectsTemplateRepositoryImpl;
import com.tplink.hellotp.dependencyinjection.AppDependencyRegistry;
import com.tplink.hellotp.domain.cameracloudservice.QueryCameraCloudServiceInteractorImpl;
import com.tplink.hellotp.domain.cvr.onoffswitch.CVRSwichInteractorImpl;
import com.tplink.hellotp.domain.device.alertsound.PlaySirenInteractor;
import com.tplink.hellotp.domain.device.authentication.SetDeviceLocalPasswordInteractorImpl;
import com.tplink.hellotp.domain.device.camera.clipaudiosetting.GetClipAudioSettingInteractorImpl;
import com.tplink.hellotp.domain.device.camera.clipaudiosetting.UpdateClipAudioSettingInteractorImpl;
import com.tplink.hellotp.domain.device.camera.multisetting.GetMultiCameraSettingInteractorImpl;
import com.tplink.hellotp.domain.device.camera.preset.GetCameraPresetsInteractorImpl;
import com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor;
import com.tplink.hellotp.domain.device.common.CoreIOTDeviceInteractor;
import com.tplink.hellotp.domain.device.common.GetDeviceContextInteractorImpl;
import com.tplink.hellotp.domain.device.light.ApplyLightStateInteractorImpl;
import com.tplink.hellotp.domain.device.light.GetLightStateInteractorImpl;
import com.tplink.hellotp.domain.device.light.preset.ApplyLightPresetInteractorImpl;
import com.tplink.hellotp.domain.device.light.preset.GetLightPresetsInteractorImpl;
import com.tplink.hellotp.domain.device.light.preset.SaveLightPresetInteractorImpl;
import com.tplink.hellotp.domain.device.psecertification.ProcessPSECertificationResponseInteractorImpl;
import com.tplink.hellotp.domain.kasacare.KasaCareCameraFreeOfferingEligibilityInteractorImpl;
import com.tplink.hellotp.domain.kasacare.MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl;
import com.tplink.hellotp.domain.lightingeffects.ApplyLightingEffectInteractorImpl;
import com.tplink.hellotp.domain.lightingeffects.LightingEffectSyncDownInteractorImpl;
import com.tplink.hellotp.domain.lightingeffects.createedit.SanitizeEffectNameInteractorImpl;
import com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.CompareColorPaintingSegmentsInteractorImpl;
import com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.PreviewColorPaintingEffectInteractorImpl;
import com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.SaveColorPaintingEffectInteractorImpl;
import com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl;
import com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl;
import com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl;
import com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl;
import com.tplink.hellotp.domain.motiondetection.EnableMotionDetectionInteractorImpl;
import com.tplink.hellotp.domain.persondetection.EnablePersonDetectionInteractorImpl;
import com.tplink.hellotp.domain.persondetection.EnablePersonDetectionNotificationsInteractorImpl;
import com.tplink.hellotp.domain.sdcardsetting.formatsdcard.FormatSDCardInteractorImpl;
import com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.QuerySDCardStatusInteractorImpl;
import com.tplink.hellotp.features.device.devicelist.CameraOnboardingStatusInteractor;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.CheckActivityZoneSetupInteractorImpl;
import com.tplink.hellotp.features.kasacare.featurechecker.KasaCareFeatureCheckerV3;
import com.tplink.hellotp.features.onboarding.OnboardingLoadingUIResourceResolver;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.PostSetupFirmwareUpdateHelper;
import com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupUIResourceResolver;
import com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.SmartModeBackgroundInteractorImpl;
import com.tplink.hellotp.service.HelloIOTCloudandAccountSettingInteractor;
import com.tplinkra.appsetting.android.LocalAppSetting;
import com.tplinkra.iot.App;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.lightingeffects.android.LocalLightingEffects;
import com.tplinkra.smartactions.SmartActions;
import com.tplinkra.tplink.appserver.AppServerFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class AppDependencyRegistry {

    /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1, reason: invalid class name */
    class AnonymousClass1 extends HashMap<Class, n1<?>> {
        final /* synthetic */ Application val$application;

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$a */
        class a implements n1<km.c> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ vm.f f10884a;

            a(vm.f fVar) {
                this.f10884a = fVar;
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public km.c a() {
                return new km.c(zd0.a.s(AnonymousClass1.this.val$application), new km.b(this.f10884a).a());
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$b */
        class b implements n1<com.tplink.hellotp.features.kasacare.h> {
            b() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.tplink.hellotp.features.kasacare.h a() {
                return new com.tplink.hellotp.features.kasacare.h(new com.tplink.hellotp.features.kasacare.c(AnonymousClass1.this.val$application), new com.tplink.hellotp.features.kasacare.a(zd0.a.s(AnonymousClass1.this.val$application), x7.i.u().f().b()));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$c */
        class c implements n1<com.tplink.hellotp.features.kasacare.featurechecker.a> {
            c() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.tplink.hellotp.features.kasacare.featurechecker.a a() {
                com.tplink.hellotp.features.kasacare.c cVar = new com.tplink.hellotp.features.kasacare.c(AnonymousClass1.this.val$application);
                m8.c cVarB = x7.i.u().f().b();
                zd0.a aVarS = zd0.a.s(AnonymousClass1.this.val$application);
                return new com.tplink.hellotp.features.kasacare.featurechecker.a(new com.tplink.hellotp.features.kasacare.featurechecker.c(new com.tplink.hellotp.features.kasacare.h(cVar, new com.tplink.hellotp.features.kasacare.a(aVarS, cVarB)), cVarB), new KasaCareFeatureCheckerV3(new KasaCareRepositoryImpl(KasaCareRepositoryImpl.INSTANCE.a(AnonymousClass1.this.val$application), aVarS, ClientFactory.getKasaCareV3Client(), com.tplink.hellotp.data.kasacare.c.INSTANCE.a(AnonymousClass1.this.val$application)), cVarB), (com.tplink.hellotp.features.kasacare.c) x7.i.u().h().get(com.tplink.hellotp.features.kasacare.c.class));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$d */
        class d implements n1<jh.a> {
            d() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public jh.a a() {
                return jh.a.a(AnonymousClass1.this.val$application);
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$e */
        class e implements n1<km.e> {
            e() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public km.e a() {
                return new km.e(x7.i.u().c());
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$f */
        class f implements n1<z8.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ vm.f f10890a;

            f(vm.f fVar) {
                this.f10890a = fVar;
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public z8.a a() {
                return new z8.c(zd0.a.s(AnonymousClass1.this.val$application), new km.b(this.f10890a).a());
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$g */
        class g implements n1<z8.d> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ vm.f f10892a;

            g(vm.f fVar) {
                this.f10892a = fVar;
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public z8.d a() {
                return new z8.e(zd0.a.s(AnonymousClass1.this.val$application), new km.b(this.f10892a).a());
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$h */
        class h implements n1<u8.a> {
            h() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public u8.a a() {
                return new u8.c(zd0.a.s(AnonymousClass1.this.val$application));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$i */
        class i implements n1<s8.a> {
            i() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public s8.a a() {
                return new s8.c(zd0.a.s(AnonymousClass1.this.val$application));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$j */
        class j implements n1<cd.b> {
            j() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public cd.b a() {
                return new cd.b(new cd.a(AnonymousClass1.this.val$application));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$k */
        class k implements n1<com.tplink.hellotp.features.device.devicedeleter.b> {
            k() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.tplink.hellotp.features.device.devicedeleter.b a() {
                x7.i iVarU = x7.i.u();
                return new com.tplink.hellotp.features.device.devicedeleter.b(iVarU.c(), zd0.a.t(iVarU), iVarU.n().a(), (lh.d) iVarU.h().get(lh.d.class), (com.tplink.hellotp.features.notification.a) iVarU.h().get(com.tplink.hellotp.features.notification.a.class), (z8.a) iVarU.h().get(z8.a.class), (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f) iVarU.h().get(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f.class), new j8.a(AnonymousClass1.this.val$application), ie.a.d(AnonymousClass1.this.val$application));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$l */
        class l implements n1<com.tplink.hellotp.features.device.devicedeleter.d> {
            l() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.tplink.hellotp.features.device.devicedeleter.d a() {
                return new com.tplink.hellotp.features.device.devicedeleter.d(zd0.a.s(AnonymousClass1.this.val$application), (com.tplink.hellotp.features.device.devicedeleter.b) x7.i.u().h().get(com.tplink.hellotp.features.device.devicedeleter.b.class));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$m */
        class m implements n1<com.tplink.hellotp.features.device.f> {
            m() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.tplink.hellotp.features.device.f a() {
                x7.i iVarU = x7.i.u();
                return new com.tplink.hellotp.features.device.f(iVarU.c(), iVarU.f().b());
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$n */
        class n implements n1<com.tplink.hellotp.data.appsetting.a> {
            n() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.tplink.hellotp.data.appsetting.a a() {
                return new AppSettingRepositoryImpl(zd0.a.s(AnonymousClass1.this.val$application), new LocalAppSetting(MessageBrokerFactory.getDefaultMessageBroker()), AppSettingRepositoryImpl.INSTANCE.a(AnonymousClass1.this.val$application));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$o */
        class o implements n1<i8.a> {
            o() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i8.a a() {
                return new i8.a((com.tplink.hellotp.data.appsetting.a) x7.i.u().h().get(com.tplink.hellotp.data.appsetting.a.class));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$p */
        class p implements n1<com.tplink.hellotp.domain.device.alertsound.a> {
            p() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.tplink.hellotp.domain.device.alertsound.a a() {
                return new PlaySirenInteractor(zd0.a.s(AnonymousClass1.this.val$application), x7.i.u().c(), (i8.a) x7.i.u().h().get(i8.a.class));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$q */
        class q implements n1<ul.c> {
            q() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ul.c a() {
                return new ul.c((com.tplink.hellotp.data.appsetting.a) x7.i.u().h().get(com.tplink.hellotp.data.appsetting.a.class), ul.b.b(AnonymousClass1.this.val$application.getApplicationContext()));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dependencyinjection.AppDependencyRegistry$1$r */
        class r implements n1<com.tplink.hellotp.features.notification.a> {
            r() {
            }

            @Override // com.tplink.hellotp.dependencyinjection.n1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.tplink.hellotp.features.notification.a a() {
                return new com.tplink.hellotp.features.notification.a(zd0.a.s(AnonymousClass1.this.val$application), (aa.b) x7.i.u().o().getSettings());
            }
        }

        AnonymousClass1(final Application application) {
            this.val$application = application;
            put(cd.b.class, new j());
            put(com.tplink.hellotp.features.device.devicedeleter.b.class, new k());
            put(com.tplink.hellotp.features.device.devicedeleter.d.class, new l());
            put(z9.d.class, new z9.c());
            put(com.tplink.hellotp.features.device.f.class, new m());
            put(lh.d.class, new lh.e(zd0.a.s(application), m8.a.a(application), new lh.g(MessageBrokerFactory.getDefaultMessageBroker(), x7.i.u().c()), x7.i.u().c()));
            put(com.tplink.hellotp.data.appsetting.a.class, new n());
            put(i8.a.class, new o());
            put(com.tplink.hellotp.domain.device.alertsound.a.class, new p());
            put(ul.c.class, new q());
            put(com.tplink.hellotp.features.notification.a.class, new r());
            vm.f fVarA = x7.i.u().i().a();
            put(SmartActions.class, new km.b(fVarA));
            put(km.c.class, new a(fVarA));
            put(com.tplink.hellotp.features.kasacare.h.class, new b());
            put(com.tplink.hellotp.features.kasacare.featurechecker.a.class, new c());
            put(jh.a.class, new d());
            put(km.e.class, new e());
            put(z8.a.class, new f(fVarA));
            put(z8.d.class, new g(fVarA));
            put(u8.a.class, new h());
            put(s8.a.class, new i());
            put(com.tplink.hellotp.data.lightingeffects.predefined.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.b
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.w0(application);
                }
            });
            put(com.tplink.hellotp.data.lightingeffects.custom.c.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.d
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.x0(application);
                }
            });
            put(com.tplink.hellotp.data.lightingeffects.predefined.template.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.p
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.I0(application);
                }
            });
            put(com.tplink.hellotp.data.lightingeffects.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.b0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.T0();
                }
            });
            put(com.tplink.hellotp.domain.lightingeffects.d.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.n0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.e1();
                }
            });
            put(com.tplink.hellotp.domain.lightingeffects.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.z0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.p1(application);
                }
            });
            put(com.tplink.hellotp.domain.device.light.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.d1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.A1(application);
                }
            });
            put(com.tplink.hellotp.domain.device.light.preset.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.f1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.D1();
                }
            });
            put(com.tplink.hellotp.domain.device.light.preset.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.g1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.E1(application);
                }
            });
            put(com.tplink.hellotp.data.colorpreset.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.h1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.F1(application);
                }
            });
            put(k8.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.m
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.y0(application);
                }
            });
            put(com.tplink.hellotp.domain.device.light.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.x
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.z0(application);
                }
            });
            put(com.tplink.hellotp.domain.device.light.preset.c.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.i0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.A0(application);
                }
            });
            put(x8.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.t0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.B0();
                }
            });
            put(com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.e1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.C0();
                }
            });
            put(com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.i1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.D0();
                }
            });
            put(com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.j1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.E0();
                }
            });
            put(com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.c.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.k1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.F0();
                }
            });
            put(com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.l1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.G0();
                }
            });
            put(com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.c
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.H0(application);
                }
            });
            put(com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.e
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.J0(application);
                }
            });
            put(com.tplink.hellotp.domain.lightingeffects.createedit.c.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.f
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.K0();
                }
            });
            put(com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.g
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.L0(application);
                }
            });
            put(com.tplink.hellotp.domain.sdcardsetting.formatsdcard.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.h
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.M0(application);
                }
            });
            put(com.tplink.hellotp.domain.cvr.onoffswitch.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.i
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.N0(application);
                }
            });
            put(com.tplink.hellotp.data.cvr.cvrstatus.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.j
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.O0(application);
                }
            });
            put(com.tplink.hellotp.domain.device.camera.preset.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.k
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.P0(application);
                }
            });
            put(KasaUserFormFactors.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.l
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.Q0(application);
                }
            });
            put(OnboardingLoadingUIResourceResolver.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.n
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.R0(application);
                }
            });
            put(PostSetupFirmwareUpdateHelper.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.o
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.S0(application);
                }
            });
            put(SuccessfulSetupUIResourceResolver.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.q
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.U0(application);
                }
            });
            put(pb.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.r
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.V0(application);
                }
            });
            put(HelloIOTCloudandAccountSettingInteractor.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.s
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.W0(application);
                }
            });
            put(com.tplink.hellotp.features.device.devicelist.c.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.t
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.X0(application);
                }
            });
            put(com.tplink.hellotp.domain.cameracloudservice.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.u
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.Y0(application);
                }
            });
            put(com.tplink.hellotp.domain.device.camera.clipaudiosetting.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.v
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.Z0(application);
                }
            });
            put(com.tplink.hellotp.domain.device.camera.multisetting.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.w
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.a1(application);
                }
            });
            put(com.tplink.hellotp.domain.device.camera.clipaudiosetting.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.y
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.b1(application);
                }
            });
            put(com.tplink.hellotp.data.kasacare.d.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.z
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.c1(application);
                }
            });
            put(KasaCareSubscriptionVersionInteractor.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.a0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.d1(application);
                }
            });
            put(com.tplink.hellotp.features.kasacare.c.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.c0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.f1(application);
                }
            });
            put(com.tplink.hellotp.data.kasacare.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.d0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.g1(application);
                }
            });
            put(com.tplink.hellotp.features.kasacare.d.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.e0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.h1();
                }
            });
            put(com.tplink.hellotp.features.kasacare.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.f0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.i1(application);
                }
            });
            put(com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.g0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.j1(application);
                }
            });
            put(com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.h0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.k1(application);
                }
            });
            put(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.j0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.l1(application);
                }
            });
            put(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.k0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.m1(application);
                }
            });
            put(com.tplink.hellotp.domain.device.authentication.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.l0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.n1(application);
                }
            });
            put(com.tplink.hellotp.data.kasacare.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.m0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.o1();
                }
            });
            put(com.tplink.hellotp.domain.kasacare.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.o0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.q1();
                }
            });
            put(com.tplink.hellotp.domain.kasacare.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.p0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.r1(application);
                }
            });
            put(com.tplink.hellotp.domain.device.common.c.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.q0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return new CoreIOTDeviceInteractor();
                }
            });
            put(AuthenticatingIOTDeviceInteractor.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.r0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.s1();
                }
            });
            put(com.tplink.hellotp.domain.device.common.d.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.s0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.t1(application);
                }
            });
            put(p8.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.u0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.u1(application);
                }
            });
            put(com.tplink.hellotp.domain.persondetection.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.v0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.v1(application);
                }
            });
            put(com.tplink.hellotp.domain.motiondetection.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.w0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.w1(application);
                }
            });
            put(com.tplink.hellotp.domain.persondetection.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.x0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.x1();
                }
            });
            put(com.tplink.hellotp.domain.device.psecertification.a.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.y0
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.y1(application);
                }
            });
            put(com.tplink.hellotp.domain.device.common.b.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.a1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.z1(application);
                }
            });
            put(CameraOnboardingStatusInteractor.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.b1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.B1(application);
                }
            });
            put(com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.d.class, new n1() { // from class: com.tplink.hellotp.dependencyinjection.c1
                @Override // com.tplink.hellotp.dependencyinjection.n1
                public final Object a() {
                    return AppDependencyRegistry.AnonymousClass1.C1(application);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.device.light.preset.c A0(Application application) {
            return new SaveLightPresetInteractorImpl(zd0.a.s(application), (com.tplink.hellotp.data.lightingeffects.b) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class), (com.tplink.hellotp.domain.device.light.b) x7.i.u().h().get(com.tplink.hellotp.domain.device.light.b.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.device.light.a A1(Application application) {
            return new ApplyLightStateInteractorImpl(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ x8.a B0() {
            return new x8.a(new a9.b(com.samskivert.mustache.d.b(), new ArrayList(c9.b.INSTANCE.a().values()), new ArrayList(b9.b.INSTANCE.a().values())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ CameraOnboardingStatusInteractor B1(Application application) {
            return new CameraOnboardingStatusInteractor(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.b C0() {
            return new SaveCustomPredefinedEffectInteractorImpl((com.tplink.hellotp.data.lightingeffects.b) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class), (x8.a) x7.i.u().h().get(x8.a.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.d C1(Application application) {
            return new SmartModeBackgroundInteractorImpl(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.a D0() {
            return new PreviewCustomPredefinedEffectInteractorImpl((com.tplink.hellotp.data.lightingeffects.b) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class), (x8.a) x7.i.u().h().get(x8.a.class), (com.tplink.hellotp.domain.lightingeffects.a) x7.i.u().h().get(com.tplink.hellotp.domain.lightingeffects.a.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.device.light.preset.a D1() {
            return new ApplyLightPresetInteractorImpl((com.tplink.hellotp.domain.device.light.a) x7.i.u().h().get(com.tplink.hellotp.domain.device.light.a.class), (com.tplink.hellotp.domain.lightingeffects.a) x7.i.u().h().get(com.tplink.hellotp.domain.lightingeffects.a.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.b E0() {
            return new PreviewColorPaintingEffectInteractorImpl((com.tplink.hellotp.data.lightingeffects.b) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class), (com.tplink.hellotp.domain.device.light.a) x7.i.u().h().get(com.tplink.hellotp.domain.device.light.a.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.device.light.preset.b E1(Application application) {
            return new GetLightPresetsInteractorImpl(zd0.a.s(application), (com.tplink.hellotp.data.lightingeffects.b) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.c F0() {
            return new SaveColorPaintingEffectInteractorImpl((com.tplink.hellotp.data.lightingeffects.b) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.data.colorpreset.a F1(Application application) {
            return new ColorPresetRepositoryImpl(application.getResources());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.a G0() {
            return new CompareColorPaintingSegmentsInteractorImpl((com.tplink.hellotp.data.lightingeffects.b) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b H0(Application application) {
            return new SyncDeviceEffectsInteractorImpl(zd0.a.s(application), x7.i.u().c());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.data.lightingeffects.predefined.template.a I0(Application application) {
            return new PredefinedEffectsTemplateRepositoryImpl(zd0.a.s(application), new LocalLightingEffects(MessageBrokerFactory.getDefaultMessageBroker()), PredefinedEffectsTemplateRepositoryImpl.INSTANCE.a(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a J0(Application application) {
            return new GetLightingEffectUsageInteractorImpl(zd0.a.s(application), x7.i.u().c());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.lightingeffects.createedit.c K0() {
            return new SanitizeEffectNameInteractorImpl((com.tplink.hellotp.data.lightingeffects.b) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object L0(Application application) {
            return new QuerySDCardStatusInteractorImpl(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object M0(Application application) {
            return new FormatSDCardInteractorImpl(zd0.a.s(application), (com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a) x7.i.u().h().get(com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object N0(Application application) {
            return new CVRSwichInteractorImpl(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object O0(Application application) {
            return new CameraCVRStatusRepositoryImpl(CameraCVRStatusRepositoryImpl.INSTANCE.a(application), (com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a) x7.i.u().h().get(com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a.class), (com.tplink.hellotp.domain.cvr.onoffswitch.a) x7.i.u().h().get(com.tplink.hellotp.domain.cvr.onoffswitch.a.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.device.camera.preset.a P0(Application application) {
            return new GetCameraPresetsInteractorImpl(zd0.a.s(application), (AuthenticatingIOTDeviceInteractor) x7.i.u().h().get(AuthenticatingIOTDeviceInteractor.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ KasaUserFormFactors Q0(Application application) {
            return new KasaUserFormFactors(application.getApplicationContext().getAssets(), e9.c.d(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ OnboardingLoadingUIResourceResolver R0(Application application) {
            KasaUserFormFactors kasaUserFormFactors = new KasaUserFormFactors(application.getApplicationContext().getAssets(), e9.c.d(application));
            kasaUserFormFactors.init();
            return new OnboardingLoadingUIResourceResolver(kasaUserFormFactors);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ PostSetupFirmwareUpdateHelper S0(Application application) {
            KasaUserFormFactors kasaUserFormFactors = new KasaUserFormFactors(application.getApplicationContext().getAssets(), e9.c.d(application));
            kasaUserFormFactors.init();
            return new PostSetupFirmwareUpdateHelper(kasaUserFormFactors);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.data.lightingeffects.b T0() {
            return new LightingEffectsRepositoryImpl((com.tplink.hellotp.data.lightingeffects.predefined.a) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.predefined.a.class), (com.tplink.hellotp.data.lightingeffects.custom.c) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.custom.c.class), (com.tplink.hellotp.data.lightingeffects.predefined.template.a) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.predefined.template.a.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ SuccessfulSetupUIResourceResolver U0(Application application) {
            KasaUserFormFactors kasaUserFormFactors = new KasaUserFormFactors(application.getApplicationContext().getAssets(), e9.c.d(application));
            kasaUserFormFactors.init();
            return new SuccessfulSetupUIResourceResolver(kasaUserFormFactors);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ pb.a V0(Application application) {
            KasaUserFormFactors kasaUserFormFactors = new KasaUserFormFactors(application.getApplicationContext().getAssets(), e9.c.d(application));
            kasaUserFormFactors.init();
            return new pb.a(kasaUserFormFactors);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object W0(Application application) {
            bn.a aVarA = bn.a.a(application);
            zd0.a aVarS = zd0.a.s(application);
            App appG = td0.c.g(zd0.c.i());
            vm.h hVarB = x7.i.u().i().b();
            x7.i.u().f().b();
            return new HelloIOTCloudandAccountSettingInteractor(aVarA, aVarS, appG, hVarB, e9.c.d(application), pa.c.c(application), jo.a.INSTANCE.a(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object X0(Application application) {
            return new com.tplink.hellotp.features.device.devicelist.c(td0.c.o(zd0.a.s(application)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object Y0(Application application) {
            return new QueryCameraCloudServiceInteractorImpl(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object Z0(Application application) {
            return new GetClipAudioSettingInteractorImpl(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object a1(Application application) {
            return new GetMultiCameraSettingInteractorImpl(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object b1(Application application) {
            return new UpdateClipAudioSettingInteractorImpl(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object c1(Application application) {
            return new KasaCareRepositoryImpl(KasaCareRepositoryImpl.INSTANCE.a(application), zd0.a.s(application), ClientFactory.getKasaCareV3Client(), com.tplink.hellotp.data.kasacare.c.INSTANCE.a(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object d1(Application application) {
            return new KasaCareSubscriptionVersionInteractor(zd0.a.s(application), (com.tplink.hellotp.features.kasacare.c) x7.i.u().h().get(com.tplink.hellotp.features.kasacare.c.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.lightingeffects.d e1() {
            return new LightingEffectSyncDownInteractorImpl((com.tplink.hellotp.data.lightingeffects.b) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class), x7.i.u().f().b());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object f1(Application application) {
            return new com.tplink.hellotp.features.kasacare.c(application);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object g1(Application application) {
            return new KasaCareFreeStorageInfoRepositoryImpl(KasaCareFreeStorageInfoRepositoryImpl.INSTANCE.a(application), zd0.a.s(application), x7.i.u().c(), ClientFactory.getCameraStorageClient());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object h1() {
            x7.i iVarU = x7.i.u();
            return new com.tplink.hellotp.features.kasacare.d((com.tplink.hellotp.features.kasacare.h) iVarU.h().get(com.tplink.hellotp.features.kasacare.h.class), (com.tplink.hellotp.data.kasacare.d) iVarU.h().get(com.tplink.hellotp.data.kasacare.d.class), (KasaCareSubscriptionVersionInteractor) iVarU.h().get(KasaCareSubscriptionVersionInteractor.class), (com.tplink.hellotp.features.kasacare.c) iVarU.h().get(com.tplink.hellotp.features.kasacare.c.class), new com.tplink.hellotp.features.kasacare.f(jo.a.INSTANCE.a(x7.i.e()), (com.tplink.hellotp.features.kasacare.h) iVarU.h().get(com.tplink.hellotp.features.kasacare.h.class)), (com.tplink.hellotp.data.kasacare.b) iVarU.h().get(com.tplink.hellotp.data.kasacare.b.class), (com.tplink.hellotp.domain.kasacare.b) iVarU.h().get(com.tplink.hellotp.domain.kasacare.b.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object i1(Application application) {
            return new com.tplink.hellotp.features.kasacare.b((com.tplink.hellotp.features.kasacare.h) x7.i.u().h().get(com.tplink.hellotp.features.kasacare.h.class), (com.tplink.hellotp.data.kasacare.d) x7.i.u().h().get(com.tplink.hellotp.data.kasacare.d.class), new com.tplink.hellotp.features.kasacare.c(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object j1(Application application) {
            KasaUserFormFactors kasaUserFormFactors = new KasaUserFormFactors(application.getApplicationContext().getAssets(), e9.c.d(application));
            kasaUserFormFactors.init();
            return new com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.a(kasaUserFormFactors);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object k1(Application application) {
            KasaUserFormFactors kasaUserFormFactors = new KasaUserFormFactors(application.getApplicationContext().getAssets(), e9.c.d(application));
            kasaUserFormFactors.init();
            return new com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip.a(kasaUserFormFactors);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object l1(Application application) {
            return new com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f(application);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object m1(Application application) {
            return new CheckActivityZoneSetupInteractorImpl(zd0.a.s(application), (com.tplink.hellotp.domain.device.camera.preset.a) x7.i.u().h().get(com.tplink.hellotp.domain.device.camera.preset.a.class), (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f) x7.i.u().h().get(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object n1(Application application) {
            return new SetDeviceLocalPasswordInteractorImpl(zd0.a.s(application), x7.i.u().c());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object o1() {
            return new com.tplink.hellotp.data.kasacare.a((com.tplink.hellotp.data.appsetting.a) x7.i.u().h().get(com.tplink.hellotp.data.appsetting.a.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.lightingeffects.a p1(Application application) {
            return new ApplyLightingEffectInteractorImpl(zd0.a.s(application), x7.i.u().c(), (com.tplink.hellotp.data.lightingeffects.b) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object q1() {
            x7.i iVarU = x7.i.u();
            return new MarkKasaCareFreeOfferingLimitEnforcementInteractorImpl((com.tplink.hellotp.data.kasacare.a) iVarU.h().get(com.tplink.hellotp.data.kasacare.a.class), (com.tplink.hellotp.data.kasacare.b) iVarU.h().get(com.tplink.hellotp.data.kasacare.b.class), (com.tplink.hellotp.domain.kasacare.a) iVarU.h().get(com.tplink.hellotp.domain.kasacare.a.class), iVarU.c());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object r1(Application application) {
            return new KasaCareCameraFreeOfferingEligibilityInteractorImpl((com.tplink.hellotp.data.kasacare.d) x7.i.u().h().get(com.tplink.hellotp.data.kasacare.d.class), (com.tplink.hellotp.features.kasacare.h) x7.i.u().h().get(com.tplink.hellotp.features.kasacare.h.class), new com.tplink.hellotp.features.kasacare.c(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AuthenticatingIOTDeviceInteractor s1() {
            return new AuthenticatingIOTDeviceInteractor((com.tplink.hellotp.domain.device.common.c) x7.i.u().h().get(com.tplink.hellotp.domain.device.common.c.class), (com.tplink.hellotp.domain.device.authentication.a) x7.i.u().h().get(com.tplink.hellotp.domain.device.authentication.a.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.device.common.d t1(Application application) {
            return new com.tplink.hellotp.domain.device.common.e(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ p8.a u1(Application application) {
            return new p8.b(zd0.a.s(application), AppServerFactory.getInstance());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.persondetection.a v1(Application application) {
            return new EnablePersonDetectionInteractorImpl(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.data.lightingeffects.predefined.a w0(Application application) {
            return new PredefinedEffectsRepositoryImpl(zd0.a.s(application), new LocalLightingEffects(MessageBrokerFactory.getDefaultMessageBroker()), PredefinedEffectsRepositoryImpl.INSTANCE.a(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.motiondetection.a w1(Application application) {
            return new EnableMotionDetectionInteractorImpl(zd0.a.s(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.data.lightingeffects.custom.c x0(Application application) {
            return new CustomizedEffectsRepositoryImpl(zd0.a.s(application), new LocalLightingEffects(MessageBrokerFactory.getDefaultMessageBroker()), new com.tplink.hellotp.data.lightingeffects.custom.a(m8.a.a(application).getLocalDBCustomizedEffectDAO()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.persondetection.b x1() {
            return new EnablePersonDetectionNotificationsInteractorImpl((com.tplink.hellotp.features.notification.a) x7.i.u().h().get(com.tplink.hellotp.features.notification.a.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ k8.b y0(Application application) {
            return new k8.b(new k8.a(application));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.device.psecertification.a y1(Application application) {
            return new ProcessPSECertificationResponseInteractorImpl(new j8.a(application), (com.tplink.hellotp.features.device.devicedeleter.d) x7.i.u().h().get(com.tplink.hellotp.features.device.devicedeleter.d.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.device.light.b z0(Application application) {
            return new GetLightStateInteractorImpl(zd0.a.s(application), (com.tplink.hellotp.data.lightingeffects.b) x7.i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.tplink.hellotp.domain.device.common.b z1(Application application) {
            return new GetDeviceContextInteractorImpl(zd0.a.s(application), x7.i.u().c());
        }
    }

    static Map<Class, n1<?>> a(Application application) {
        return new AnonymousClass1(application);
    }
}
