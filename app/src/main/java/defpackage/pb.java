package defpackage;

import android.view.autofill.AutofillId;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pb implements ox {
    public final uc a;
    public final sx b;
    public final AutofillId c;

    public pb(uc ucVar, sx sxVar) {
        this.a = ucVar;
        this.b = sxVar;
        ucVar.setImportantForAutofill(1);
        AutofillId autofillId = ucVar.getAutofillId();
        if (autofillId == null) {
            throw uq1.f("Required value was null.");
        }
        this.c = autofillId;
    }
}
