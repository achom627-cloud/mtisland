package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l4 implements gu7 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ l4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0299  */
    /* JADX WARN: Code duplicated, block: B:35:0x029d  */
    /* JADX WARN: Code duplicated, block: B:36:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x02a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gu7
    public final cu7 b(Class cls, gx4 gx4Var) {
        cu7 cu7Var;
        Closeable closeable;
        du7 du7Var;
        eu7 eu7Var;
        z83 z83Var;
        int i = 0;
        Object[] objArr = 0;
        cu7 cu7Var2 = null;
        switch (this.a) {
            case 0:
                return new n4(new uu1(((yu1) ((m4) ys9.b((vn) this.b, m4.class))).n), new kl0(gx4Var));
            case 1:
                final o66 o66Var = new o66();
                ic1 ic1Var = (ic1) this.b;
                ic1Var.X = oj9.c(gx4Var);
                zu1 zu1Var = new zu1((yu1) ic1Var.V, (uu1) ic1Var.W, new fa6(26), (ra6) ic1Var.X);
                zu1 zu1Var2 = (zu1) ((ck3) at9.c(zu1Var, ck3.class));
                zu1Var2.getClass();
                cf cfVar = new cf(5, (boolean) (objArr == true ? 1 : 0));
                cfVar.W = new Object[122];
                cfVar.V = 0;
                cfVar.r(zu1Var2.c, "x4");
                cfVar.r(zu1Var2.d, "r5");
                cfVar.r(zu1Var2.e, "e6");
                cfVar.r(zu1Var2.f, "j6");
                cfVar.r(zu1Var2.g, "n6");
                cfVar.r(zu1Var2.h, "q6");
                cfVar.r(zu1Var2.i, "x6");
                cfVar.r(zu1Var2.j, "z6");
                cfVar.r(zu1Var2.k, "j7");
                cfVar.r(zu1Var2.l, "w7");
                cfVar.r(zu1Var2.m, "b8");
                cfVar.r(zu1Var2.n, "l8");
                cfVar.r(zu1Var2.o, "k00");
                cfVar.r(zu1Var2.p, "wd0");
                cfVar.r(zu1Var2.q, "bp0");
                cfVar.r(zu1Var2.r, "xx0");
                cfVar.r(zu1Var2.s, "h01");
                cfVar.r(zu1Var2.t, "p51");
                cfVar.r(zu1Var2.u, "p61");
                cfVar.r(zu1Var2.v, "c71");
                cfVar.r(zu1Var2.w, "k81");
                cfVar.r(zu1Var2.x, "ya1");
                cfVar.r(zu1Var2.y, "cb1");
                cfVar.r(zu1Var2.z, "cg1");
                cfVar.r(zu1Var2.A, "xr1");
                cfVar.r(zu1Var2.B, "r82");
                cfVar.r(zu1Var2.C, "sl2");
                cfVar.r(zu1Var2.D, "ln2");
                cfVar.r(zu1Var2.E, "tn2");
                cfVar.r(zu1Var2.F, "eo2");
                cfVar.r(zu1Var2.G, "jo2");
                cfVar.r(zu1Var2.H, "zo2");
                cfVar.r(zu1Var2.I, "av2");
                cfVar.r(zu1Var2.J, "cw2");
                cfVar.r(zu1Var2.L, "qc3");
                cfVar.r(zu1Var2.M, "qd3");
                cfVar.r(zu1Var2.N, "qh3");
                cfVar.r(zu1Var2.O, "sh3");
                cfVar.r(zu1Var2.P, "vi3");
                cfVar.r(zu1Var2.Q, "dr3");
                cfVar.r(zu1Var2.R, "xj4");
                cfVar.r(zu1Var2.S, "al4");
                cfVar.r(zu1Var2.T, "bx4");
                cfVar.r(zu1Var2.U, "q65");
                cfVar.r(zu1Var2.V, "m85");
                cfVar.r(zu1Var2.W, "zb5");
                cfVar.r(zu1Var2.X, "bp5");
                cfVar.r(zu1Var2.Y, "et5");
                cfVar.r(zu1Var2.Z, "tu5");
                cfVar.r(zu1Var2.a0, "yv5");
                cfVar.r(zu1Var2.b0, "ce6");
                cfVar.r(zu1Var2.c0, "je6");
                cfVar.r(zu1Var2.d0, "wg6");
                cfVar.r(zu1Var2.e0, "wn6");
                cfVar.r(zu1Var2.f0, "fo6");
                cfVar.r(zu1Var2.g0, "c17");
                cfVar.r(zu1Var2.h0, "b47");
                cfVar.r(zu1Var2.i0, "ne7");
                cfVar.r(zu1Var2.j0, "uf7");
                cfVar.r(zu1Var2.k0, "en7");
                cfVar.r(zu1Var2.l0, "rx7");
                ix5 ix5Var = (ix5) cfVar.d().get(cls.getName());
                z83 z83Var2 = (z83) gx4Var.a.get(dk3.d);
                ((ck3) at9.c(zu1Var, ck3.class)).getClass();
                Object obj = w26.b0.get(cls);
                if (obj == null) {
                    if (z83Var2 != null) {
                        ev2.k("Found creation callback but class ", cls.getName(), " does not have an assisted factory specified in @HiltViewModel.");
                    } else if (ix5Var != null) {
                        cu7Var = (cu7) ix5Var.get();
                        cu7Var2 = cu7Var;
                        closeable = new Closeable() { // from class: ak3
                            @Override // java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                o66Var.a();
                            }
                        };
                        cu7Var2.getClass();
                        du7Var = cu7Var2.a;
                        if (du7Var != null) {
                            if (du7Var.d) {
                                du7.a(closeable);
                            } else {
                                synchronized (du7Var.a) {
                                    du7Var.c.add(closeable);
                                }
                            }
                        }
                    } else {
                        ev2.k("Expected the @HiltViewModel-annotated class ", cls.getName(), " to be available in the multi-binding of @HiltViewModelMap but none was found.");
                    }
                } else {
                    if (ix5Var != null) {
                        throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
                    }
                    if (z83Var2 != null) {
                        cu7Var = (cu7) z83Var2.n(obj);
                        cu7Var2 = cu7Var;
                        closeable = new Closeable() { // from class: ak3
                            @Override // java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                o66Var.a();
                            }
                        };
                        cu7Var2.getClass();
                        du7Var = cu7Var2.a;
                        if (du7Var != null) {
                            if (du7Var.d) {
                                du7.a(closeable);
                            } else {
                                synchronized (du7Var.a) {
                                    du7Var.c.add(closeable);
                                }
                            }
                        }
                    } else {
                        ev2.k("Found @HiltViewModel-annotated class ", cls.getName(), " using @AssistedInject but no creation callback was provided in CreationExtras.");
                    }
                }
                return cu7Var2;
            default:
                pb1 pb1VarA = m26.a(cls);
                eu7[] eu7VarArr = (eu7[]) this.b;
                eu7[] eu7VarArr2 = (eu7[]) Arrays.copyOf(eu7VarArr, eu7VarArr.length);
                int length = eu7VarArr2.length;
                while (true) {
                    if (i < length) {
                        eu7Var = eu7VarArr2[i];
                        if (!eu7Var.a.equals(pb1VarA)) {
                            i++;
                        }
                    } else {
                        eu7Var = null;
                    }
                }
                cu7 cu7Var3 = (eu7Var == null || (z83Var = eu7Var.b) == null) ? null : (cu7) z83Var.n(gx4Var);
                if (cu7Var3 != null) {
                    return cu7Var3;
                }
                ev2.g(hi0.k("No initializer set for given class ", pb1VarA.c()));
                return null;
        }
    }
}
