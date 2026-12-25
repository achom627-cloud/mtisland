package defpackage;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sa1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ zk6 V;

    public /* synthetic */ sa1(zk6 zk6Var, int i) {
        this.U = i;
        this.V = zk6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        Boolean boolValueOf;
        int i = this.U;
        boolean z = false;
        bg7 bg7Var = bg7.V;
        bg7 bg7Var2 = bg7.U;
        zk6 zk6Var = this.V;
        switch (i) {
            case 0:
                oi7 oi7Var = (oi7) obj;
                oi7Var.getClass();
                li5 li5Var = (li5) oi7Var;
                li5Var.j0 = true;
                li5Var.i0.n(zk6Var);
                o1a.c(li5Var);
                return Boolean.FALSE;
            case 1:
                AutofillValue autofillValue = ((ne) obj).a;
                boolValueOf = autofillValue.isToggle() ? Boolean.valueOf(autofillValue.getToggleValue()) : null;
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        bg7Var = bg7Var2;
                    }
                    xk6.m(zk6Var, bg7Var);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                AutofillValue autofillValue2 = ((ne) obj).a;
                boolValueOf = autofillValue2.isToggle() ? Boolean.valueOf(autofillValue2.getToggleValue()) : null;
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        bg7Var = bg7Var2;
                    }
                    xk6.m(zk6Var, bg7Var);
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
