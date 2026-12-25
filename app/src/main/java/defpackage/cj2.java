package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cj2 extends t54 implements o93 {
    public final /* synthetic */ Object V;
    public final /* synthetic */ x83 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ z83 Y;
    public final /* synthetic */ n93 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj2(Object obj, x83 x83Var, boolean z, z83 z83Var, n93 n93Var) {
        super(3);
        this.V = obj;
        this.W = x83Var;
        this.X = z;
        this.Y = z83Var;
        this.Z = n93Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        lu4 lu4Var = (lu4) obj;
        ra3 ra3Var = (ra3) obj2;
        ((Number) obj3).intValue();
        lu4Var.getClass();
        ra3Var.a0(1321786060);
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            pl1 pl1Var = new pl1(f79.j(ra3Var));
            ra3Var.k0(pl1Var);
            objO = pl1Var;
        }
        gr1 gr1Var = ((pl1) objO).U;
        ra3Var.a0(-98757340);
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = a5a.k(null);
            ra3Var.k0(objO2);
        }
        oy4 oy4Var = (oy4) objO2;
        ra3Var.p(false);
        ra3Var.a0(-98754771);
        Object objO3 = ra3Var.O();
        if (objO3 == lo8Var) {
            objO3 = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO3);
        }
        oy4 oy4Var2 = (oy4) objO3;
        ra3Var.p(false);
        ra3Var.a0(-98752375);
        boolean zH = ra3Var.h(gr1Var) | ra3Var.f(null);
        x83 x83Var = this.W;
        boolean zF = zH | ra3Var.f(x83Var);
        Object objO4 = ra3Var.O();
        if (zF || objO4 == lo8Var) {
            aj2 aj2Var = new aj2(x83Var, oy4Var2, oy4Var, gr1Var, 0);
            ra3Var.k0(aj2Var);
            objO4 = aj2Var;
        }
        ra3Var.p(false);
        f79.a(this.V, (z83) objO4, ra3Var);
        boolean z = this.X;
        Boolean boolValueOf = Boolean.valueOf(z);
        ra3Var.a0(-98737076);
        boolean zG = ra3Var.g(z) | ra3Var.h(k6a.X) | ra3Var.h(gr1Var) | ra3Var.f(null);
        z83 z83Var = this.Y;
        boolean zF2 = zG | ra3Var.f(z83Var) | ra3Var.f(x83Var);
        n93 n93Var = this.Z;
        boolean zF3 = zF2 | ra3Var.f(n93Var);
        Object objO5 = ra3Var.O();
        if (zF3 || objO5 == lo8Var) {
            ms0 ms0Var = new ms0(this.X, n93Var, z83Var, oy4Var2, gr1Var, oy4Var, x83Var, null);
            ra3Var.k0(ms0Var);
            objO5 = ms0Var;
        }
        ra3Var.p(false);
        dq5 dq5Var = h67.a;
        lu4 lu4VarC = lu4Var.c(new f67(this.V, boolValueOf, null, new g67((n93) objO5), 4));
        ra3Var.p(false);
        return lu4VarC;
    }
}
