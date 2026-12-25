package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nt6 {
    public static final xz2 a;
    public static final xz2 b;
    public static final xz2 c;
    public static final c08 d;
    public static final c08 e;
    public static final c08 f;
    public static final c08 g;
    public static final c08 h;
    public static final c08 i;

    static {
        me2 me2Var = me2.V;
        a = new xz2(me2Var, 1.0f);
        me2 me2Var2 = me2.U;
        b = new xz2(me2Var2, 1.0f);
        me2 me2Var3 = me2.W;
        c = new xz2(me2Var3, 1.0f);
        z20 z20Var = ro3.i0;
        int i2 = 26;
        d = new c08(me2Var, false, new aw4(i2, z20Var), z20Var);
        z20 z20Var2 = ro3.h0;
        e = new c08(me2Var, false, new aw4(i2, z20Var2), z20Var2);
        a30 a30Var = ro3.f0;
        int i3 = 27;
        f = new c08(me2Var2, false, new aw4(i3, a30Var), a30Var);
        a30 a30Var2 = ro3.e0;
        g = new c08(me2Var2, false, new aw4(i3, a30Var2), a30Var2);
        b30 b30Var = ro3.Z;
        int i4 = 28;
        h = new c08(me2Var3, false, new aw4(i4, b30Var), b30Var);
        b30 b30Var2 = ro3.V;
        i = new c08(me2Var3, false, new aw4(i4, b30Var2), b30Var2);
    }

    public static final lu4 a(lu4 lu4Var, float f2, float f3) {
        return lu4Var.c(new yn7(f2, f3));
    }

    public static final lu4 b(lu4 lu4Var, float f2) {
        return lu4Var.c(f2 == 1.0f ? b : new xz2(me2.U, f2));
    }

    public static final lu4 c(lu4 lu4Var, float f2) {
        return lu4Var.c(f2 == 1.0f ? a : new xz2(me2.V, f2));
    }

    public static final lu4 e(lu4 lu4Var, float f2) {
        return lu4Var.c(new mt6(0.0f, f2, 0.0f, f2, true, 5));
    }

    public static final lu4 f(lu4 lu4Var, float f2, float f3) {
        return lu4Var.c(new mt6(0.0f, f2, 0.0f, f3, true, 5));
    }

    public static final lu4 g(lu4 lu4Var, float f2, float f3) {
        return lu4Var.c(new mt6(f2, f3, f2, f3, false));
    }

    public static lu4 h(lu4 lu4Var, float f2, float f3, float f4, float f5, int i2) {
        return lu4Var.c(new mt6(f2, (i2 & 2) != 0 ? Float.NaN : f3, (i2 & 4) != 0 ? Float.NaN : f4, (i2 & 8) != 0 ? Float.NaN : f5, false));
    }

    public static final lu4 i(lu4 lu4Var, float f2) {
        return lu4Var.c(new mt6(f2, f2, f2, f2, true));
    }

    public static final lu4 j(long j, lu4 lu4Var) {
        return k(lu4Var, fh2.b(j), fh2.a(j));
    }

    public static final lu4 k(lu4 lu4Var, float f2, float f3) {
        return lu4Var.c(new mt6(f2, f3, f2, f3, true));
    }

    public static final lu4 l(lu4 lu4Var, float f2, float f3, float f4, float f5) {
        return lu4Var.c(new mt6(f2, f3, f4, f5, true));
    }

    public static /* synthetic */ lu4 m(lu4 lu4Var, float f2, float f3, int i2) {
        float f4 = (i2 & 2) != 0 ? Float.NaN : 24.0f;
        if ((i2 & 4) != 0) {
            f3 = Float.NaN;
        }
        return l(lu4Var, f2, f4, f3, Float.NaN);
    }

    public static final lu4 n(lu4 lu4Var, float f2) {
        return lu4Var.c(new mt6(f2, 0.0f, f2, 0.0f, true, 10));
    }

    public static lu4 o(lu4 lu4Var, float f2, float f3, int i2) {
        return lu4Var.c(new mt6((i2 & 1) != 0 ? Float.NaN : f2, 0.0f, (i2 & 2) != 0 ? Float.NaN : f3, 0.0f, true, 10));
    }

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
    public static lu4 p(lu4 lu4Var, int i2) {
        c08 c08Var;
        a30 a30Var = ro3.f0;
        boolean z = (i2 & 2) == 0;
        if (a30Var.equals(a30Var) && !z) {
            c08Var = f;
        } else if (!a30Var.equals(ro3.e0) || z) {
            c08Var = new c08(me2.U, z, new aw4(27, a30Var), a30Var);
        } else {
            c08Var = g;
        }
        return lu4Var.c(c08Var);
    }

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
    public static lu4 q(lu4 lu4Var, int i2) {
        c08 c08Var;
        b30 b30Var = ro3.Z;
        boolean z = (i2 & 2) == 0;
        if (b30Var.equals(b30Var) && !z) {
            c08Var = h;
        } else if (!b30Var.equals(ro3.V) || z) {
            c08Var = new c08(me2.W, z, new aw4(28, b30Var), b30Var);
        } else {
            c08Var = i;
        }
        return lu4Var.c(c08Var);
    }

    public static lu4 r(lu4 lu4Var) {
        c08 c08Var;
        z20 z20Var = ro3.i0;
        if (oz3.d(z20Var, z20Var)) {
            c08Var = d;
        } else if (oz3.d(z20Var, ro3.h0)) {
            c08Var = e;
        } else {
            c08Var = new c08(me2.V, false, new aw4(26, z20Var), z20Var);
        }
        return lu4Var.c(c08Var);
    }
}
