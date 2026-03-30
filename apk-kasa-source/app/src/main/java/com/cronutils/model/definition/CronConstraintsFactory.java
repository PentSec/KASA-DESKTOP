package com.cronutils.model.definition;

import com.cronutils.model.Cron;
import com.cronutils.model.field.CronField;
import com.cronutils.model.field.CronFieldName;
import com.cronutils.model.field.expression.QuestionMark;

/* JADX INFO: loaded from: classes.dex */
public class CronConstraintsFactory {
    public static CronConstraint a() {
        return new CronConstraint("Both, a day-of-week AND a day-of-month parameter, are not supported.") { // from class: com.cronutils.model.definition.CronConstraintsFactory.2
            private static final long serialVersionUID = -4423693913868081656L;

            @Override // com.cronutils.model.definition.CronConstraint
            public boolean validate(Cron cron) {
                CronField cronFieldRetrieve = cron.retrieve(CronFieldName.DAY_OF_YEAR);
                if (cronFieldRetrieve == null || (cronFieldRetrieve.getExpression() instanceof QuestionMark)) {
                    return !(cron.retrieve(CronFieldName.DAY_OF_MONTH).getExpression() instanceof QuestionMark) ? cron.retrieve(CronFieldName.DAY_OF_WEEK).getExpression() instanceof QuestionMark : !(cron.retrieve(CronFieldName.DAY_OF_WEEK).getExpression() instanceof QuestionMark);
                }
                return true;
            }
        };
    }
}
