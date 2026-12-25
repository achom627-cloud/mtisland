package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ts2 {
    public static final oj7 a = new oj7(yj.e0, yj.f0);
    public static final xy6 b = u2a.e(0.0f, 400.0f, null, 5);
    public static final xy6 c = u2a.e(0.0f, 400.0f, null, 5);
    public static final xy6 d;
    public static final xy6 e;

    static {
        Map map = dv7.a;
        d = u2a.e(0.0f, 400.0f, new lx3(4294967297L), 1);
        e = u2a.e(0.0f, 400.0f, new tx3(4294967297L), 1);
    }

    public static final void a(fi7 fi7Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-1186853286);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(fi7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ji5 ji5Var = fi7Var.e;
            ji5 ji5Var2 = fi7Var.d;
            boolean z = ji5Var.getValue() != null;
            if (oz3.d(fi7Var.a.u(), ji5Var2.getValue()) && !z) {
                x83Var.c();
            }
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            Object obj = objO;
            if (objO == lo8Var) {
                boolean[] zArr = {z};
                ra3Var.k0(zArr);
                obj = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new Object[1];
                ra3Var.k0(objO2);
            }
            Object[] objArr = (Object[]) objO2;
            if (!oz3.d(objArr[0], ji5Var2.getValue())) {
                if (!z && !zArr2[0]) {
                    x83Var.c();
                }
                objArr[0] = ji5Var2.getValue();
            }
            zArr2[0] = z;
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ms2(fi7Var, x83Var, i);
        }
    }

    public static ys2 b(d03 d03Var, int i) {
        b30 b30Var;
        z20 z20Var = ro3.j0;
        z20 z20Var2 = ro3.h0;
        int i2 = 1;
        if ((i & 1) != 0) {
            Map map = dv7.a;
            d03Var = u2a.e(0.0f, 400.0f, new tx3(4294967297L), 1);
        }
        z20 z20Var3 = (i & 2) != 0 ? z20Var : z20Var2;
        if (oz3.d(z20Var3, z20Var2)) {
            b30Var = ro3.Y;
        } else {
            b30Var = oz3.d(z20Var3, z20Var) ? ro3.a0 : ro3.Z;
        }
        return c(d03Var, b30Var, true, new yj(i2, 16));
    }

    public static final ys2 c(d03 d03Var, b30 b30Var, boolean z, z83 z83Var) {
        return new ys2(new ei7((by2) null, (tt6) null, new o81(b30Var, z83Var, d03Var, z), (lb6) null, (LinkedHashMap) null, 123));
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
    public static ys2 d() {
        b30 b30Var;
        Map map = dv7.a;
        int i = 1;
        xy6 xy6VarE = u2a.e(0.0f, 400.0f, new tx3(4294967297L), 1);
        a30 a30Var = ro3.g0;
        if (a30Var.equals(ro3.e0)) {
            b30Var = ro3.W;
        } else {
            b30Var = a30Var.equals(a30Var) ? ro3.c0 : ro3.Z;
        }
        return c(xy6VarE, b30Var, true, new yj(i, 17));
    }

    public static ys2 e(d03 d03Var, int i) {
        if ((i & 1) != 0) {
            d03Var = u2a.e(0.0f, 400.0f, null, 5);
        }
        return new ys2(new ei7(new by2(0.0f, d03Var), (tt6) null, (o81) null, (lb6) null, (LinkedHashMap) null, 126));
    }

    public static final zw2 f(float f, d03 d03Var) {
        return new zw2(new ei7(new by2(f, d03Var), (tt6) null, (o81) null, (lb6) null, (LinkedHashMap) null, 126));
    }

    public static /* synthetic */ zw2 g(d03 d03Var, int i) {
        if ((i & 1) != 0) {
            d03Var = u2a.e(0.0f, 400.0f, null, 5);
        }
        return f(0.0f, d03Var);
    }

    public static ys2 h(d03 d03Var, float f, int i) {
        if ((i & 1) != 0) {
            d03Var = u2a.e(0.0f, 400.0f, null, 5);
        }
        return new ys2(new ei7((by2) null, (tt6) null, (o81) null, new lb6(f, qh7.b, d03Var), (LinkedHashMap) null, 119));
    }

    public static zw2 i(lj7 lj7Var, float f, int i) {
        d03 d03VarE = lj7Var;
        if ((i & 1) != 0) {
            d03VarE = u2a.e(0.0f, 400.0f, null, 5);
        }
        return new zw2(new ei7((by2) null, (tt6) null, (o81) null, new lb6(f, qh7.b, d03VarE), (LinkedHashMap) null, 119));
    }

    public static zw2 j(d03 d03Var, int i) {
        b30 b30Var;
        z20 z20Var = ro3.j0;
        z20 z20Var2 = ro3.h0;
        int i2 = 1;
        if ((i & 1) != 0) {
            Map map = dv7.a;
            d03Var = u2a.e(0.0f, 400.0f, new tx3(4294967297L), 1);
        }
        z20 z20Var3 = (i & 2) != 0 ? z20Var : z20Var2;
        if (oz3.d(z20Var3, z20Var2)) {
            b30Var = ro3.Y;
        } else {
            b30Var = oz3.d(z20Var3, z20Var) ? ro3.a0 : ro3.Z;
        }
        return k(d03Var, b30Var, true, new yj(i2, 18));
    }

    public static final zw2 k(d03 d03Var, b30 b30Var, boolean z, z83 z83Var) {
        return new zw2(new ei7((by2) null, (tt6) null, new o81(b30Var, z83Var, d03Var, z), (lb6) null, (LinkedHashMap) null, 123));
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
    public static zw2 l() {
        b30 b30Var;
        Map map = dv7.a;
        int i = 1;
        xy6 xy6VarE = u2a.e(0.0f, 400.0f, new tx3(4294967297L), 1);
        a30 a30Var = ro3.g0;
        if (a30Var.equals(ro3.e0)) {
            b30Var = ro3.W;
        } else {
            b30Var = a30Var.equals(a30Var) ? ro3.c0 : ro3.Z;
        }
        return k(xy6VarE, b30Var, true, new yj(i, 19));
    }

    public static final ys2 m(d03 d03Var, z83 z83Var) {
        return new ys2(new ei7((by2) null, new tt6(d03Var, new ss2(1, z83Var)), (o81) null, (lb6) null, (LinkedHashMap) null, 125));
    }
}
