package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o36 extends t54 implements o93 {
    public final /* synthetic */ p36 V;
    public final /* synthetic */ z83 W;
    public final /* synthetic */ x83 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o36(p36 p36Var, z83 z83Var, x83 x83Var) {
        super(3);
        this.V = p36Var;
        this.W = z83Var;
        this.X = x83Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        lu4 lu4Var = (lu4) obj;
        ra3 ra3Var = (ra3) obj2;
        ((Number) obj3).intValue();
        lu4Var.getClass();
        ra3Var.a0(231415144);
        ra3Var.a0(-1020090083);
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = a5a.k(new p95(0L));
            ra3Var.k0(objO);
        }
        oy4 oy4Var = (oy4) objO;
        ra3Var.p(false);
        ra3Var.a0(-1020087938);
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = a5a.k(new tx3(0L));
            ra3Var.k0(objO2);
        }
        oy4 oy4Var2 = (oy4) objO2;
        ra3Var.p(false);
        Object objO3 = ra3Var.O();
        if (objO3 == lo8Var) {
            pl1 pl1Var = new pl1(f79.j(ra3Var));
            ra3Var.k0(pl1Var);
            objO3 = pl1Var;
        }
        gr1 gr1Var = ((pl1) objO3).U;
        ra3Var.a0(-1020083824);
        Object objO4 = ra3Var.O();
        if (objO4 == lo8Var) {
            objO4 = new l36(0, oy4Var, oy4Var2);
            ra3Var.k0(objO4);
        }
        ra3Var.p(false);
        lu4 lu4VarC = ed9.c(lu4Var, (z83) objO4);
        p36 p36Var = this.V;
        b46 b46Var = p36Var.a;
        String str = p36Var.b;
        b46Var.getClass();
        int i = 1;
        boolean z = ((Boolean) a5a.e(new n36(1, str, b46Var)).getValue()).booleanValue() || !((Boolean) p36Var.a.l.getValue()).booleanValue();
        ra3Var.a0(-1020069521);
        boolean zH = ra3Var.h(gr1Var) | ra3Var.f(p36Var);
        z83 z83Var = this.W;
        boolean zF = zH | ra3Var.f(z83Var);
        Object objO5 = ra3Var.O();
        if (zF || objO5 == lo8Var) {
            objO5 = new m36(gr1Var, z83Var, this.V, oy4Var, oy4Var2);
            ra3Var.k0(objO5);
        }
        z83 z83Var2 = (z83) objO5;
        ra3Var.p(false);
        ra3Var.a0(-1020052768);
        boolean zF2 = ra3Var.f(p36Var);
        x83 x83Var = this.X;
        boolean zF3 = zF2 | ra3Var.f(x83Var);
        Object objO6 = ra3Var.O();
        if (zF3 || objO6 == lo8Var) {
            objO6 = new n36(0, p36Var, x83Var);
            ra3Var.k0(objO6);
        }
        x83 x83Var2 = (x83) objO6;
        ra3Var.p(false);
        ra3Var.a0(-1020048579);
        boolean zF4 = ra3Var.f(p36Var);
        Object objO7 = ra3Var.O();
        if (zF4 || objO7 == lo8Var) {
            objO7 = new dk(i, p36Var);
            ra3Var.k0(objO7);
        }
        n93 n93Var = (n93) objO7;
        ra3Var.p(false);
        lu4VarC.getClass();
        z83Var2.getClass();
        x83Var2.getClass();
        n93Var.getClass();
        lu4 lu4VarA = x29.a(lu4VarC, new cj2(b46Var, x83Var2, z, z83Var2, n93Var));
        ra3Var.p(false);
        return lu4VarA;
    }
}
