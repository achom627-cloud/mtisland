package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class co8 extends eo8 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ co8(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    @Override // defpackage.eo8
    public final Object a(sa8 sa8Var, i58 i58Var, rp1 rp1Var) {
        bo8 bo8Var;
        int i = this.a;
        mm7 mm7Var = mm7.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                if (rp1Var instanceof bo8) {
                    bo8Var = (bo8) rp1Var;
                    int i2 = bo8Var.a0;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        bo8Var.a0 = i2 - Integer.MIN_VALUE;
                    } else {
                        bo8Var = new bo8(this, (sp1) rp1Var);
                    }
                } else {
                    bo8Var = new bo8(this, (sp1) rp1Var);
                }
                Object obj2 = bo8Var.Y;
                int i3 = bo8Var.a0;
                hr1 hr1Var = hr1.U;
                if (i3 == 0) {
                    fy9.e(obj2);
                    bo8Var.X = sa8Var;
                    bo8Var.b0 = i58Var;
                    bo8Var.a0 = 1;
                    if (i58Var.g(bo8Var) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        fy9.e(obj2);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i58Var = bo8Var.b0;
                sa8Var = bo8Var.X;
                fy9.e(obj2);
                gr grVar = new gr(16, sa8Var, i58Var);
                bo8Var.X = null;
                bo8Var.b0 = null;
                bo8Var.a0 = 2;
                if (((he0) obj).a(grVar, bo8Var) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            default:
                sa8Var.e(obj);
                return mm7Var;
        }
    }
}
