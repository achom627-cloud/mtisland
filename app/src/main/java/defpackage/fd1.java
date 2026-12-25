package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fd1 implements u13 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ a01 V;
    public final /* synthetic */ oy4 W;
    public final /* synthetic */ oy4 X;
    public final /* synthetic */ oy4 Y;

    public fd1(a01 a01Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3) {
        this.V = a01Var;
        this.W = oy4Var;
        this.X = oy4Var2;
        this.Y = oy4Var3;
    }

    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.Y;
        oy4 oy4Var2 = this.X;
        oy4 oy4Var3 = this.W;
        a01 a01Var = this.V;
        switch (i) {
            case 0:
                td1 td1Var = (td1) obj;
                oy4Var3.setValue(td1Var);
                oy4Var2.setValue(new Integer(xo8.d(a01Var.a, td1Var)));
                v85 v85Var = (v85) oy4Var.getValue();
                oy4Var.setValue(new v85(v85Var.a, v85Var.b, td1Var == td1.V ? d.U : d.V));
                break;
            default:
                cp5 cp5Var = (cp5) obj;
                long j = cp5Var != null ? cp5Var.b : 0L;
                long j2 = cp5Var != null ? cp5Var.a : 0L;
                if (a01Var.a == iu0.E0) {
                    oy4Var3.setValue(new Long((j2 / 1000) * 1000));
                    oy4Var2.setValue(Boolean.valueOf(j >= 3600000));
                }
                oy4Var.setValue(new Integer(xu9.c(j > 0 ? ln4.i((j2 / j) * 100.0f) : 0, 0, 100)));
                break;
        }
        return mm7Var;
    }

    public fd1(oy4 oy4Var, oy4 oy4Var2, a01 a01Var, oy4 oy4Var3) {
        this.W = oy4Var;
        this.X = oy4Var2;
        this.V = a01Var;
        this.Y = oy4Var3;
    }
}
