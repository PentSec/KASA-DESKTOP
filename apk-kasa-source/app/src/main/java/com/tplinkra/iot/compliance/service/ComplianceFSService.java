package com.tplinkra.iot.compliance.service;

import ch0.c;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.compliance.model.ComplianceFSConfig;
import com.tplinkra.iot.compliance.model.entity.AbstractExportEntity;
import com.tplinkra.iot.compliance.model.entity.ExportEntity;
import com.tplinkra.iot.compliance.model.entity.MultiExportEntity;
import com.tplinkra.iot.compliance.utils.ComplianceUtils;
import com.tplinkra.iot.config.ComplianceConfig;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.exceptions.MandatoryParameterMissingException;
import com.tplinkra.iot.util.IOTUtils;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ComplianceFSService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ComplianceFSConfig f72799a;

    public ComplianceFSService(String str) {
        if (ComplianceUtils.c()) {
            IOTUtils.b(Configuration.getConfig().getCompliance(), "SDKConfig.Compliance");
            ComplianceConfig compliance = Configuration.getConfig().getCompliance();
            this.f72799a = ComplianceFSConfig.a().c(str).b(compliance != null ? compliance.getTmpLocalStoragePath() : null).a();
        }
    }

    private void b(String str, AbstractExportEntity abstractExportEntity) throws IOException {
        if (Utils.h0(this.f72799a.getBasePath())) {
            throw new MandatoryParameterMissingException("Compliance.TmpLocalStoragePath");
        }
        c.B(new File(ComplianceUtils.a(this.f72799a.getBasePath(), this.f72799a.getModule(), str, abstractExportEntity.getName())), abstractExportEntity.a().getBytes());
    }

    public void a(String str) throws IOException {
        if (Utils.h0(this.f72799a.getBasePath())) {
            throw new MandatoryParameterMissingException("Compliance.TmpLocalStoragePath");
        }
        c.f(new File(ComplianceUtils.b(this.f72799a.getBasePath(), this.f72799a.getModule(), str)));
    }

    public <T> void c(String str, String str2, T t11) throws IOException {
        b(str, new ExportEntity(str2, t11));
    }

    public <T> void d(String str, String str2, List<T> list) throws IOException {
        b(str, new MultiExportEntity(str2, list));
    }

    public ComplianceFSConfig getFsConfig() {
        return this.f72799a;
    }
}
