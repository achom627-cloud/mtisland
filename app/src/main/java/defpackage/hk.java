package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hk extends t54 implements n93 {
    public final /* synthetic */ Object V;
    public final /* synthetic */ fi7 W;
    public final /* synthetic */ kk5 X;
    public final /* synthetic */ z83 Y;
    public final /* synthetic */ sk Z;
    public final /* synthetic */ tw6 a0;
    public final /* synthetic */ p93 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk(Object obj, fi7 fi7Var, kk5 kk5Var, z83 z83Var, sk skVar, tw6 tw6Var, p93 p93Var) {
        super(2);
        this.V = obj;
        this.W = fi7Var;
        this.X = kk5Var;
        this.Y = z83Var;
        this.Z = skVar;
        this.a0 = tw6Var;
        this.b0 = p93Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        bp1 bp1Var;
        zw2 zw2Var;
        ra3 ra3Var = (ra3) obj;
        int iIntValue = ((Number) obj2).intValue();
        int i = 0;
        if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
            fi7 fi7Var = this.W;
            ji5 ji5Var = fi7Var.e;
            ji5 ji5Var2 = fi7Var.d;
            Object value = ji5Var.getValue();
            Object obj3 = this.V;
            boolean zG = ra3Var.g(oz3.d(obj3, value));
            Object objO = ra3Var.O();
            z83 z83Var = this.Y;
            kk5 kk5Var = this.X;
            lo8 lo8Var = wk1.a;
            sk skVar = this.Z;
            if (zG || objO == lo8Var) {
                if (!oz3.d(obj3, ji5Var.getValue()) || kk5Var == null) {
                    bp1Var = (oz3.d(obj3, fi7Var.f().c()) || oz3.d(obj3, fi7Var.f().d())) ? (bp1) z83Var.n(skVar) : (bp1) z83Var.n(new kk5(skVar, fi7Var.f().c(), obj3));
                } else {
                    bp1Var = (bp1) z83Var.n(kk5Var);
                }
                objO = bp1Var;
                ra3Var.k0(objO);
            }
            bp1 bp1Var2 = (bp1) objO;
            boolean zG2 = ra3Var.g(oz3.d(fi7Var.f().d(), obj3)) | ra3Var.g(oz3.d(obj3, ji5Var.getValue()));
            Object objO2 = ra3Var.O();
            if (zG2 || objO2 == lo8Var) {
                if (oz3.d(fi7Var.f().d(), obj3) || (oz3.d(obj3, ji5Var.getValue()) && kk5Var != null)) {
                    zw2Var = zw2.b;
                } else {
                    zw2Var = (oz3.d(obj3, fi7Var.f().c()) || oz3.d(obj3, fi7Var.f().d())) ? ((bp1) z83Var.n(skVar)).b : ((bp1) z83Var.n(new kk5(skVar, obj3, fi7Var.f().c()))).b;
                }
                objO2 = zw2Var;
                ra3Var.k0(objO2);
            }
            zw2 zw2Var2 = (zw2) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new nk(oz3.d(obj3, ji5Var2.getValue()));
                ra3Var.k0(objO3);
            }
            nk nkVar = (nk) objO3;
            ys2 ys2Var = bp1Var2.a;
            t08 t08Var = new t08(obj3, bp1Var2.c.i());
            nkVar.b.setValue(Boolean.valueOf(oz3.d(obj3, ji5Var2.getValue())));
            nkVar.c.setValue(Boolean.valueOf((!oz3.d(obj3, ji5Var.getValue()) || oz3.d(obj3, ji5Var2.getValue()) || oz3.d(obj3, fi7Var.a.u())) ? false : true));
            lu4 lu4VarC = t08Var.c(nkVar);
            boolean zH = ra3Var.h(obj3);
            Object objO4 = ra3Var.O();
            if (zH || objO4 == lo8Var) {
                objO4 = new ck(0, obj3);
                ra3Var.k0(objO4);
            }
            z83 z83Var2 = (z83) objO4;
            boolean zF = ra3Var.f(zw2Var2);
            Object objO5 = ra3Var.O();
            if (zF || objO5 == lo8Var) {
                objO5 = new dk(i, zw2Var2);
                ra3Var.k0(objO5);
            }
            do4.a(this.W, z83Var2, lu4VarC, ys2Var, zw2Var2, (n93) objO5, i29.c(1831990167, new gk(obj3, this.a0, skVar, this.b0), ra3Var), ra3Var, 100663296);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
