package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mm5 {
    public static final i07 a = new i07(new ba5(11));

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(cb4 cb4Var, hf hfVar, sp1 sp1Var) {
        km5 km5Var;
        if (sp1Var instanceof km5) {
            km5Var = (km5) sp1Var;
            int i = km5Var.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                km5Var.Y = i - Integer.MIN_VALUE;
            } else {
                km5Var = new km5(sp1Var);
            }
        } else {
            km5Var = new km5(sp1Var);
        }
        Object obj = km5Var.X;
        int i2 = km5Var.Y;
        if (i2 != 0) {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return;
            } else {
                fy9.e(obj);
                ev2.q();
                return;
            }
        }
        fy9.e(obj);
        if (!cb4Var.U.h0) {
            ev2.o("establishTextInputSession called from an unattached node");
            return;
        }
        of5 of5VarI = x99.i(cb4Var);
        qk5 qk5Var = (qk5) x99.h(cb4Var).v0;
        qk5Var.getClass();
        if (h39.c(qk5Var, a) != null) {
            e83.s();
        } else {
            km5Var.Y = 1;
            b(of5VarI, hfVar, km5Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void b(of5 of5Var, n93 n93Var, sp1 sp1Var) {
        lm5 lm5Var;
        if (sp1Var instanceof lm5) {
            lm5Var = (lm5) sp1Var;
            int i = lm5Var.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                lm5Var.Y = i - Integer.MIN_VALUE;
            } else {
                lm5Var = new lm5(sp1Var);
            }
        } else {
            lm5Var = new lm5(sp1Var);
        }
        Object obj = lm5Var.X;
        int i2 = lm5Var.Y;
        if (i2 == 0) {
            fy9.e(obj);
            lm5Var.Y = 1;
            ((uc) of5Var).I(n93Var, lm5Var);
        } else if (i2 == 1) {
            fy9.e(obj);
            ev2.q();
        } else if (i2 != 2) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
        } else {
            fy9.e(obj);
            ev2.q();
        }
    }
}
