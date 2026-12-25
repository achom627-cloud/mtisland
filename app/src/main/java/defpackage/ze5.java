package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ze5 implements o93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ ze5(boolean z, pg1 pg1Var, nv2 nv2Var, ln2 ln2Var) {
        this.V = z;
        this.W = pg1Var;
        this.X = nv2Var;
        this.Y = ln2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        Object obj6 = this.W;
        switch (i) {
            case 0:
                ij1 ij1Var = (ij1) obj6;
                lu4 lu4Var = (lu4) obj4;
                ij1 ij1Var2 = (ij1) obj5;
                u70 u70Var = (u70) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ql1 ql1Var = gf5.b;
                i07 i07Var = gf5.a;
                u70Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ra3Var.f(u70Var) ? 4 : 2;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ra3Var.U();
                } else if (this.V && gf5.i(u70Var.d(), u70Var.c())) {
                    ra3Var.a0(-2013019974);
                    e39.b(new gx5[]{i07Var.a(ij1Var), ql1Var.a(lu4Var)}, i29.c(1534187118, new g60(ij1Var2, 17), ra3Var), ra3Var, 48);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(212168693);
                    xz2 xz2Var = nt6.c;
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, xz2Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, hh1VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    ij1Var.k(ra3Var, 0);
                    e39.b(new gx5[]{i07Var.a(null), ql1Var.a(iu4.b)}, i29.c(812944557, new af5(lu4Var, ij1Var2, null == true ? 1 : 0), ra3Var), ra3Var, 48);
                    ra3Var.p(true);
                    ra3Var.p(false);
                }
                break;
            default:
                pg1 pg1Var = (pg1) obj6;
                nv2 nv2Var = (nv2) obj5;
                ln2 ln2Var = (ln2) obj4;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    boolean z = this.V;
                    long j = z ? nv2Var.x : nv2Var.w;
                    boolean z2 = z ? nv2Var.z : nv2Var.y;
                    boolean zH = ra3Var2.h(ln2Var);
                    Object objO = ra3Var2.O();
                    lo8 lo8Var = wk1.a;
                    if (zH || objO == lo8Var) {
                        objO = new a0(22, ln2Var);
                        ra3Var2.k0(objO);
                    }
                    n93 n93Var = (n93) objO;
                    boolean zH2 = ra3Var2.h(ln2Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new ap2(ln2Var, 3);
                        ra3Var2.k0(objO2);
                    }
                    x83 x83Var = (x83) objO2;
                    boolean zH3 = ra3Var2.h(ln2Var);
                    Object objO3 = ra3Var2.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new bp2(ln2Var, 8);
                        ra3Var2.k0(objO3);
                    }
                    f1a.a(true, z, pg1Var, j, z2, 1L, n93Var, x83Var, (z83) objO3, false, ra3Var2, 1572870, 1024);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ze5(boolean z, ij1 ij1Var, lu4 lu4Var, ij1 ij1Var2) {
        this.V = z;
        this.W = ij1Var;
        this.Y = lu4Var;
        this.X = ij1Var2;
    }
}
