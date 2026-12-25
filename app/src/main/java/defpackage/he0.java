package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class he0 extends t81 {
    public final n93 Y;

    public he0(n93 n93Var, xq1 xq1Var, int i, f90 f90Var) {
        super(n93Var, xq1Var, i, f90Var);
        this.Y = n93Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.t81, defpackage.s81
    public final Object f(cv5 cv5Var, rp1 rp1Var) {
        ge0 ge0Var;
        if (rp1Var instanceof ge0) {
            ge0Var = (ge0) rp1Var;
            int i = ge0Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ge0Var.a0 = i - Integer.MIN_VALUE;
            } else {
                ge0Var = new ge0(this, (sp1) rp1Var);
            }
        } else {
            ge0Var = new ge0(this, (sp1) rp1Var);
        }
        Object obj = ge0Var.Y;
        int i2 = ge0Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            ge0Var.X = cv5Var;
            ge0Var.a0 = 1;
            Object objF = super.f(cv5Var, ge0Var);
            Object obj2 = hr1.U;
            if (objF == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cv5Var = ge0Var.X;
            fy9.e(obj);
        }
        if (cv5Var.Z.G()) {
            return mm7.a;
        }
        ev2.r("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // defpackage.t81, defpackage.s81
    public final s81 g(xq1 xq1Var, int i, f90 f90Var) {
        return new he0(this.Y, xq1Var, i, f90Var);
    }
}
