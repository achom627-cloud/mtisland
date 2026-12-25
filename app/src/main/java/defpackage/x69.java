package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x69 extends p00 {
    public final ht4 c;

    public x69(ht4 ht4Var) {
        super(2);
        this.c = ht4Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    @Override // defpackage.p00
    public final Object n(Object obj) {
        rk9 jp9Var;
        e00 e00Var = (e00) obj;
        ht4 ht4Var = this.c;
        Context contextB = ht4Var.b();
        v6a v6aVarC = k7a.c(true != qm8.c() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning");
        vu8 vu8Var = jp9.h;
        if (gm2.a(contextB, "com.google.mlkit.dynamite.barcode") > 0) {
            jp9Var = new jp9(contextB, e00Var, v6aVarC);
        } else {
            cf3.b.getClass();
            if (cf3.a(contextB) >= 204500000) {
                jp9Var = new jp9(contextB, e00Var, v6aVarC);
            } else {
                jh jhVar = new jh();
                d98 d98Var = new d98();
                jhVar.b = d98Var;
                jhVar.e = contextB;
                d98Var.U = e00Var.a;
                jhVar.c = v6aVarC;
                jp9Var = jhVar;
            }
        }
        return new ih9(ht4Var, e00Var, jp9Var, v6aVarC);
    }
}
