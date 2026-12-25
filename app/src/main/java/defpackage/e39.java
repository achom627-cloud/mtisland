package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e39 {
    public static final ij1 a = new ij1(951459936, false, new yj1(10));
    public static kt3 b;
    public static kt3 c;

    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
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
    public static final void a(gx5 gx5Var, n93 n93Var, ra3 ra3Var, int i) {
        hr7 hr7Var;
        boolean z;
        m16 m16VarT;
        ra3Var.c0(-149765515);
        ux3 ux3Var = ra3Var.x;
        qk5 qk5VarL = ra3Var.l();
        ra3Var.X(201, al1.b);
        Object objO = ra3Var.O();
        if (oz3.d(objO, wk1.a)) {
            hr7Var = null;
        } else {
            objO.getClass();
            hr7Var = (hr7) objO;
        }
        dx5 dx5Var = gx5Var.a;
        hr7 hr7VarD = dx5Var.d(gx5Var, hr7Var);
        boolean zEquals = hr7VarD.equals(hr7Var);
        if (!zEquals) {
            ra3Var.k0(hr7VarD);
        }
        if (!ra3Var.S) {
            iv6 iv6Var = ra3Var.G;
            Object objB = iv6Var.b(iv6Var.b, iv6Var.g);
            objB.getClass();
            qk5 qk5Var = (qk5) objB;
            if (!(ra3Var.D() && zEquals) && (gx5Var.g || !qk5VarL.containsKey(dx5Var))) {
                qk5VarL = qk5VarL.d(dx5Var, hr7VarD);
            } else if ((zEquals && !ra3Var.w) || !ra3Var.w) {
                qk5VarL = qk5Var;
            }
            if (ra3Var.y || qk5Var != qk5VarL) {
                z = true;
            }
            if (z && !ra3Var.S) {
                ra3Var.M(qk5VarL);
            }
            ux3Var.c(ra3Var.w ? 1 : 0);
            ra3Var.w = z;
            ra3Var.K = qk5VarL;
            ra3Var.V(202, al1.c, qk5VarL, 0);
            n93Var.k(ra3Var, Integer.valueOf((i >> 3) & 14));
            ra3Var.p(false);
            ra3Var.p(false);
            ra3Var.w = ux3Var.b() != 0;
            ra3Var.K = null;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new xq(i, gx5Var, n93Var, 4);
            }
        }
        if (gx5Var.g || !qk5VarL.containsKey(dx5Var)) {
            qk5VarL = qk5VarL.d(dx5Var, hr7VarD);
        }
        ra3Var.J = true;
        z = false;
        if (z) {
            ra3Var.M(qk5VarL);
        }
        ux3Var.c(ra3Var.w ? 1 : 0);
        ra3Var.w = z;
        ra3Var.K = qk5VarL;
        ra3Var.V(202, al1.c, qk5VarL, 0);
        n93Var.k(ra3Var, Integer.valueOf((i >> 3) & 14));
        ra3Var.p(false);
        ra3Var.p(false);
        ra3Var.w = ux3Var.b() != 0;
        ra3Var.K = null;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(i, gx5Var, n93Var, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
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
    public static final void b(gx5[] gx5VarArr, n93 n93Var, ra3 ra3Var, int i) {
        qk5 qk5VarA;
        boolean z;
        m16 m16VarT;
        ra3Var.c0(415205898);
        ux3 ux3Var = ra3Var.x;
        qk5 qk5VarL = ra3Var.l();
        ra3Var.X(201, al1.b);
        boolean z2 = ra3Var.S;
        bc5 bc5Var = al1.d;
        if (z2) {
            qk5 qk5VarD = h39.d(gx5VarArr, qk5VarL, qk5.X);
            qk5VarL.getClass();
            pk5 pk5Var = new pk5(qk5VarL);
            pk5Var.a0 = qk5VarL;
            pk5Var.putAll(qk5VarD);
            qk5VarA = pk5Var.a();
            ra3Var.X(204, bc5Var);
            ra3Var.G();
            ra3Var.l0(qk5VarA);
            ra3Var.G();
            ra3Var.l0(qk5VarD);
            ra3Var.p(false);
            ra3Var.J = true;
        } else {
            iv6 iv6Var = ra3Var.G;
            Object objH = iv6Var.h(iv6Var.g, 0);
            objH.getClass();
            qk5 qk5Var = (qk5) objH;
            iv6 iv6Var2 = ra3Var.G;
            Object objH2 = iv6Var2.h(iv6Var2.g, 1);
            objH2.getClass();
            qk5 qk5Var2 = (qk5) objH2;
            qk5 qk5VarD2 = h39.d(gx5VarArr, qk5VarL, qk5Var2);
            if (!ra3Var.D() || ra3Var.y || !qk5Var2.equals(qk5VarD2)) {
                qk5VarL.getClass();
                pk5 pk5Var2 = new pk5(qk5VarL);
                pk5Var2.a0 = qk5VarL;
                pk5Var2.putAll(qk5VarD2);
                qk5VarA = pk5Var2.a();
                ra3Var.X(204, bc5Var);
                ra3Var.G();
                ra3Var.l0(qk5VarA);
                ra3Var.G();
                ra3Var.l0(qk5VarD2);
                ra3Var.p(false);
                if (ra3Var.y || !oz3.d(qk5VarA, qk5Var)) {
                    z = true;
                }
                if (z && !ra3Var.S) {
                    ra3Var.M(qk5VarA);
                }
                ux3Var.c(ra3Var.w ? 1 : 0);
                ra3Var.w = z;
                ra3Var.K = qk5VarA;
                ra3Var.V(202, al1.c, qk5VarA, 0);
                n93Var.k(ra3Var, Integer.valueOf((i >> 3) & 14));
                ra3Var.p(false);
                ra3Var.p(false);
                ra3Var.w = ux3Var.b() != 0;
                ra3Var.K = null;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new xq(i, gx5VarArr, n93Var, 5);
                }
            }
            ra3Var.l = ra3Var.G.s() + ra3Var.l;
            qk5VarA = qk5Var;
        }
        z = false;
        if (z) {
            ra3Var.M(qk5VarA);
        }
        ux3Var.c(ra3Var.w ? 1 : 0);
        ra3Var.w = z;
        ra3Var.K = qk5VarA;
        ra3Var.V(202, al1.c, qk5VarA, 0);
        n93Var.k(ra3Var, Integer.valueOf((i >> 3) & 14));
        ra3Var.p(false);
        ra3Var.p(false);
        ra3Var.w = ux3Var.b() != 0;
        ra3Var.K = null;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(i, gx5VarArr, n93Var, 5);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Navigation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(12.93f, 4.26f, 6.15f, 14.99f);
        bj5VarW.e(0.34f, 0.83f, -0.51f, 1.66f, -1.33f, 1.29f);
        bj5VarW.i(-5.34f, -2.36f);
        bj5VarW.e(-0.26f, -0.11f, -0.55f, -0.11f, -0.81f, 0.0f);
        bj5VarW.i(-5.34f, 2.36f);
        bj5VarW.e(-0.82f, 0.36f, -1.67f, -0.46f, -1.33f, -1.29f);
        bj5VarW.i(6.15f, -14.99f);
        bj5VarW.e(0.33f, -0.83f, 1.51f, -0.83f, 1.85f, 0.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.WbAuto", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(6.85f, 12.65f);
        bj5Var.g(2.3f);
        bj5Var.h(8.0f, 9.0f);
        bj5Var.c();
        bj5Var.j(22.72f, 7.0f);
        bj5Var.e(-0.42f, 0.0f, -0.77f, 0.3f, -0.85f, 0.7f);
        bj5Var.i(-1.07f, 5.59f);
        bj5Var.i(-1.31f, -5.51f);
        bj5Var.e(-0.11f, -0.46f, -0.52f, -0.78f, -0.99f, -0.78f);
        bj5Var.m(-0.88f, 0.32f, -0.98f, 0.78f);
        bj5Var.i(-1.31f, 5.51f);
        bj5Var.i(-1.07f, -5.59f);
        bj5Var.e(-0.08f, -0.4f, -0.44f, -0.7f, -0.85f, -0.7f);
        bj5Var.e(-0.01f, 0.0f, -0.03f, 0.01f, -0.04f, 0.01f);
        bj5Var.d(12.78f, 5.18f, 10.53f, 4.0f, 8.0f, 4.0f);
        bj5Var.e(-4.42f, 0.0f, -8.0f, 3.58f, -8.0f, 8.0f);
        bj5Var.m(3.58f, 8.0f, 8.0f, 8.0f);
        bj5Var.e(3.17f, 0.0f, 5.9f, -1.85f, 7.2f, -4.52f);
        bj5Var.e(0.2f, 0.32f, 0.55f, 0.52f, 0.94f, 0.52f);
        bj5Var.e(0.51f, 0.0f, 0.95f, -0.35f, 1.07f, -0.84f);
        bj5Var.h(18.5f, 9.9f);
        bj5Var.i(1.29f, 5.26f);
        bj5Var.e(0.12f, 0.49f, 0.57f, 0.84f, 1.07f, 0.84f);
        bj5Var.e(0.52f, 0.0f, 0.96f, -0.36f, 1.08f, -0.86f);
        bj5Var.i(1.61f, -7.08f);
        bj5Var.e(0.13f, -0.54f, -0.28f, -1.06f, -0.83f, -1.06f);
        bj5Var.c();
        bj5Var.j(10.93f, 16.0f);
        bj5Var.e(-0.38f, 0.0f, -0.72f, -0.24f, -0.84f, -0.6f);
        bj5Var.h(9.6f, 14.0f);
        bj5Var.h(6.4f, 14.0f);
        bj5Var.i(-0.49f, 1.4f);
        bj5Var.e(-0.13f, 0.36f, -0.46f, 0.6f, -0.84f, 0.6f);
        bj5Var.e(-0.62f, 0.0f, -1.05f, -0.61f, -0.84f, -1.19f);
        bj5Var.i(2.44f, -6.86f);
        bj5Var.d(6.87f, 7.38f, 7.4f, 7.0f, 8.0f, 7.0f);
        bj5Var.m(1.13f, 0.38f, 1.34f, 0.94f);
        bj5Var.i(2.44f, 6.86f);
        bj5Var.e(0.2f, 0.59f, -0.23f, 1.2f, -0.85f, 1.2f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
