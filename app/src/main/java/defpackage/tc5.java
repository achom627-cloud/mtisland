package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tc5 extends ld5 {
    public static final tc5 d;
    public static final tc5 e;
    public static final tc5 f;
    public static final tc5 g;
    public final /* synthetic */ int c;

    static {
        int i = 1;
        d = new tc5(i, 2, 0);
        int i2 = 1;
        e = new tc5(i2, i2, 1);
        f = new tc5(i, 2, 2);
        int i3 = 1;
        g = new tc5(i3, i3, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tc5(int i, int i2, int i3) {
        super(i, i2);
        this.c = i3;
    }

    @Override // defpackage.ld5
    public final void a(vz vzVar, yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        switch (this.c) {
            case 0:
                Object objC = ((x83) vzVar.f(0)).c();
                ma3 ma3Var = (ma3) vzVar.f(1);
                int iE = vzVar.e(0);
                ma3Var.getClass();
                mv6Var.U(mv6Var.c(ma3Var), objC);
                yrVar.f(iE, objC);
                yrVar.d(objC);
                break;
            case 1:
                ma3 ma3Var2 = (ma3) vzVar.f(0);
                int iE2 = vzVar.e(0);
                yrVar.n();
                ma3Var2.getClass();
                yrVar.c(iE2, mv6Var.D(mv6Var.c(ma3Var2)));
                break;
            case 2:
                Object objF = vzVar.f(0);
                ma3 ma3Var3 = (ma3) vzVar.f(1);
                int iE3 = vzVar.e(0);
                if (objF instanceof va3) {
                    va3 va3Var = (va3) objF;
                    ((ty4) ev1Var.e).c(va3Var);
                    ((iy4) ev1Var.d).a(va3Var);
                }
                Object objK = mv6Var.K(mv6Var.c(ma3Var3), objF, iE3);
                if (objK instanceof va3) {
                    ev1Var.e((va3) objK);
                } else if (objK instanceof m16) {
                    ((m16) objK).c();
                }
                break;
            default:
                Object objF2 = vzVar.f(0);
                int iE4 = vzVar.e(0);
                if (objF2 instanceof va3) {
                    va3 va3Var2 = (va3) objF2;
                    ((ty4) ev1Var.e).c(va3Var2);
                    ((iy4) ev1Var.d).a(va3Var2);
                }
                Object objK2 = mv6Var.K(mv6Var.t, objF2, iE4);
                if (objK2 instanceof va3) {
                    ev1Var.e((va3) objK2);
                } else if (objK2 instanceof m16) {
                    ((m16) objK2).c();
                }
                break;
        }
    }

    @Override // defpackage.ld5
    public ma3 b(vz vzVar) {
        switch (this.c) {
            case 0:
                return (ma3) vzVar.f(1);
            case 1:
                return (ma3) vzVar.f(0);
            default:
                return super.b(vzVar);
        }
    }
}
