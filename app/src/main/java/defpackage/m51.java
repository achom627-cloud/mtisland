package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m51 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ s33 V;
    public final /* synthetic */ p51 W;

    public /* synthetic */ m51(s33 s33Var, p51 p51Var, int i) {
        this.U = i;
        this.V = s33Var;
        this.W = p51Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        j51 j51Var;
        n51 n51Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        p51 p51Var = this.W;
        s33 s33Var = this.V;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                if (rp1Var instanceof j51) {
                    j51Var = (j51) rp1Var;
                    int i2 = j51Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        j51Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        j51Var = new j51(this, rp1Var);
                    }
                } else {
                    j51Var = new j51(this, rp1Var);
                }
                Object obj = j51Var.X;
                int i3 = j51Var.Y;
                if (i3 == 0) {
                    fy9.e(obj);
                    l51 l51Var = new l51(u13Var, p51Var, 0);
                    j51Var.Y = 1;
                    return s33Var.a(l51Var, j51Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (rp1Var instanceof n51) {
                    n51Var = (n51) rp1Var;
                    int i4 = n51Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        n51Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        n51Var = new n51(this, rp1Var);
                    }
                } else {
                    n51Var = new n51(this, rp1Var);
                }
                Object obj2 = n51Var.X;
                int i5 = n51Var.Y;
                if (i5 == 0) {
                    fy9.e(obj2);
                    l51 l51Var2 = new l51(u13Var, p51Var, 1);
                    n51Var.Y = 1;
                    return s33Var.a(l51Var2, n51Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj2);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
