package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bu {
    public static final bu a = new bu();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(w06 w06Var, ct3 ct3Var, sp1 sp1Var) {
        au auVar;
        if (sp1Var instanceof au) {
            auVar = (au) sp1Var;
            int i = auVar.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                auVar.a0 = i - Integer.MIN_VALUE;
            } else {
                auVar = new au(this, sp1Var);
            }
        } else {
            auVar = new au(this, sp1Var);
        }
        Object objB = auVar.Y;
        int i2 = auVar.a0;
        if (i2 == 0) {
            fy9.e(objB);
            auVar.X = ct3Var;
            auVar.a0 = 1;
            objB = w06Var.b(ct3Var, auVar);
            Object obj = hr1.U;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ct3Var = auVar.X;
            fy9.e(objB);
        }
        gt3 gt3Var = (gt3) objB;
        if (gt3Var instanceof v37) {
            v37 v37Var = (v37) gt3Var;
            return new xt(f5a.a(v37Var.a, ct3Var.a, 1), v37Var);
        }
        if (!(gt3Var instanceof tt2)) {
            ev2.m();
            return null;
        }
        tt2 tt2Var = (tt2) gt3Var;
        lr3 lr3Var = tt2Var.a;
        return new vt(lr3Var != null ? f5a.a(lr3Var, ct3Var.a, 1) : null, tt2Var);
    }
}
