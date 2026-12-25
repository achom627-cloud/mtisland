package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import java.io.Serializable;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pz9 {
    public static kt3 a;

    public static final e06 a(dq6 dq6Var) {
        return new e06(dq6Var, null);
    }

    public static final g06 b(py4 py4Var) {
        return new g06(py4Var, null);
    }

    public static t13 c(t13 t13Var, int i) {
        f90 f90Var;
        if (i < 0 && i != -2 && i != -1) {
            ev2.g(kq5.n("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", i));
            return null;
        }
        if (i == -1) {
            i = 0;
            f90Var = f90.V;
        } else {
            f90Var = f90.U;
        }
        int i2 = i;
        f90 f90Var2 = f90Var;
        return t13Var instanceof z93 ? z93.d((z93) t13Var, null, i2, f90Var2, 1) : new w81(t13Var, null, i2, f90Var2, 2);
    }

    public static final he0 d(n93 n93Var) {
        return new he0(n93Var, gr2.U, -2, f90.U);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable e(t13 t13Var, u13 u13Var, sp1 sp1Var) throws Throwable {
        i23 i23Var;
        j26 j26Var;
        CancellationException cancellationExceptionU;
        if (sp1Var instanceof i23) {
            i23Var = (i23) sp1Var;
            int i = i23Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                i23Var.Z = i - Integer.MIN_VALUE;
            } else {
                i23Var = new i23(sp1Var);
            }
        } else {
            i23Var = new i23(sp1Var);
        }
        Object obj = i23Var.Y;
        int i2 = i23Var.Z;
        if (i2 == 0) {
            j26 j26VarJ = kq5.j(obj);
            try {
                u13 grVar = new gr(9, u13Var, j26VarJ);
                i23Var.X = j26VarJ;
                i23Var.Z = 1;
                Object objA = t13Var.a(grVar, i23Var);
                hr1 hr1Var = hr1.U;
                if (objA == hr1Var) {
                    return hr1Var;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                j26Var = j26VarJ;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j26Var = i23Var.X;
            try {
                fy9.e(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) j26Var.U;
        if (th3 == null || !th3.equals(th)) {
            xq1 xq1Var = i23Var.V;
            xq1Var.getClass();
            t04 t04Var = (t04) xq1Var.Q(m7a.d0);
            if (t04Var == null || !t04Var.isCancelled() || (cancellationExceptionU = t04Var.U()) == null || !cancellationExceptionU.equals(th)) {
                if (th3 == null) {
                    return th;
                }
                if (th instanceof CancellationException) {
                    fv9.a(th3, th);
                    throw th3;
                }
                fv9.a(th, th3);
                throw th;
            }
        }
        throw th;
    }

    public static final Object f(t13 t13Var, n93 n93Var, rp1 rp1Var) {
        int i = u23.a;
        Object objA = c(t(t13Var, new t23(n93Var, (rp1) null, 0)), 0).a(o45.U, rp1Var);
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        if (objA != hr1Var) {
            objA = mm7Var;
        }
        return objA == hr1Var ? objA : mm7Var;
    }

    public static final su0 g(t13 t13Var, t13 t13Var2, t13 t13Var3, p93 p93Var) {
        return new su0(6, new t13[]{t13Var, t13Var2, t13Var3}, p93Var);
    }

    public static final t13 h(t13 t13Var, long j) {
        if (j < 0) {
            ev2.o("Debounce timeout should not be negative");
            return null;
        }
        if (j == 0) {
            return t13Var;
        }
        return new tw0(4, new b23(new v5(19, j), t13Var, null));
    }

    public static final t13 i(t13 t13Var) {
        return t13Var instanceof rz6 ? t13Var : v79.b(t13Var, v79.a);
    }

    public static final Object j(u13 u13Var, t13 t13Var, e67 e67Var) throws Throwable {
        if (u13Var instanceof te7) {
            throw ((te7) u13Var).U;
        }
        Object objA = t13Var.a(u13Var, e67Var);
        return objA == hr1.U ? objA : mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object k(t13 t13Var, rp1 rp1Var) {
        y23 y23Var;
        j26 j26VarJ;
        e e;
        v23 v23Var;
        if (rp1Var instanceof y23) {
            y23Var = (y23) rp1Var;
            int i = y23Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                y23Var.a0 = i - Integer.MIN_VALUE;
            } else {
                y23Var = new y23(rp1Var);
            }
        } else {
            y23Var = new y23(rp1Var);
        }
        Object obj = y23Var.Z;
        int i2 = y23Var.a0;
        v2 v2Var = xc9.a;
        if (i2 == 0) {
            j26VarJ = kq5.j(obj);
            j26VarJ.U = v2Var;
            v23 v23Var2 = new v23(0, j26VarJ);
            try {
                y23Var.X = j26VarJ;
                y23Var.Y = v23Var2;
                y23Var.a0 = 1;
                Object objA = t13Var.a(v23Var2, y23Var);
                Object obj2 = hr1.U;
                if (objA == obj2) {
                    return obj2;
                }
            } catch (e e2) {
                e = e2;
                v23Var = v23Var2;
                if (e.U == v23Var) {
                    throw e;
                }
                xq1 xq1Var = y23Var.V;
                xq1Var.getClass();
                u6a.c(xq1Var);
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v23Var = y23Var.Y;
            j26VarJ = y23Var.X;
            try {
                fy9.e(obj);
            } catch (e e3) {
                e = e3;
                if (e.U == v23Var) {
                    throw e;
                }
                xq1 xq1Var2 = y23Var.V;
                xq1Var2.getClass();
                u6a.c(xq1Var2);
            }
        }
        Object obj3 = j26VarJ.U;
        if (obj3 != v2Var) {
            return obj3;
        }
        b66.l("Expected at least one element");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(t13 t13Var, n93 n93Var, rp1 rp1Var) {
        z23 z23Var;
        j26 j26Var;
        e e;
        x23 x23Var;
        if (rp1Var instanceof z23) {
            z23Var = (z23) rp1Var;
            int i = z23Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                z23Var.a0 = i - Integer.MIN_VALUE;
            } else {
                z23Var = new z23(rp1Var);
            }
        } else {
            z23Var = new z23(rp1Var);
        }
        Object obj = z23Var.Z;
        int i2 = z23Var.a0;
        v2 v2Var = xc9.a;
        if (i2 == 0) {
            j26 j26VarJ = kq5.j(obj);
            j26VarJ.U = v2Var;
            x23 x23Var2 = new x23(n93Var, j26VarJ, 0);
            try {
                z23Var.X = j26VarJ;
                z23Var.Y = x23Var2;
                z23Var.a0 = 1;
                Object objA = t13Var.a(x23Var2, z23Var);
                Object obj2 = hr1.U;
                if (objA == obj2) {
                    return obj2;
                }
                j26Var = j26VarJ;
            } catch (e e2) {
                j26Var = j26VarJ;
                e = e2;
                x23Var = x23Var2;
                if (e.U == x23Var) {
                    throw e;
                }
                xq1 xq1Var = z23Var.V;
                xq1Var.getClass();
                u6a.c(xq1Var);
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x23Var = z23Var.Y;
            j26Var = z23Var.X;
            try {
                fy9.e(obj);
            } catch (e e3) {
                e = e3;
                if (e.U == x23Var) {
                    throw e;
                }
                xq1 xq1Var2 = z23Var.V;
                xq1Var2.getClass();
                u6a.c(xq1Var2);
            }
        }
        Object obj3 = j26Var.U;
        if (obj3 != v2Var) {
            return obj3;
        }
        b66.l("Expected at least one element matching the predicate");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(t13 t13Var, n93 n93Var, sp1 sp1Var) {
        b33 b33Var;
        j26 j26Var;
        e e;
        x23 x23Var;
        if (sp1Var instanceof b33) {
            b33Var = (b33) sp1Var;
            int i = b33Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                b33Var.a0 = i - Integer.MIN_VALUE;
            } else {
                b33Var = new b33(sp1Var);
            }
        } else {
            b33Var = new b33(sp1Var);
        }
        Object obj = b33Var.Z;
        int i2 = b33Var.a0;
        if (i2 == 0) {
            j26 j26VarJ = kq5.j(obj);
            x23 x23Var2 = new x23(n93Var, j26VarJ, 1);
            try {
                b33Var.X = j26VarJ;
                b33Var.Y = x23Var2;
                b33Var.a0 = 1;
                Object objA = t13Var.a(x23Var2, b33Var);
                Object obj2 = hr1.U;
                if (objA == obj2) {
                    return obj2;
                }
                j26Var = j26VarJ;
            } catch (e e2) {
                j26Var = j26VarJ;
                e = e2;
                x23Var = x23Var2;
                if (e.U == x23Var) {
                    throw e;
                }
                xq1 xq1Var = b33Var.V;
                xq1Var.getClass();
                u6a.c(xq1Var);
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x23Var = b33Var.Y;
            j26Var = b33Var.X;
            try {
                fy9.e(obj);
            } catch (e e3) {
                e = e3;
                if (e.U == x23Var) {
                    throw e;
                }
                xq1 xq1Var2 = b33Var.V;
                xq1Var2.getClass();
                u6a.c(xq1Var2);
            }
        }
        return j26Var.U;
    }

    public static final t13 n(t13 t13Var, xq1 xq1Var) {
        if (xq1Var.Q(m7a.d0) != null) {
            e83.v(xq1Var, "Flow context cannot contain job in it. Had ");
            return null;
        }
        if (xq1Var.equals(gr2.U)) {
            return t13Var;
        }
        return t13Var instanceof z93 ? z93.d((z93) t13Var, xq1Var, 0, null, 6) : new w81(t13Var, xq1Var, 0, null, 12);
    }

    public static final kt3 o() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Save", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(17.0f, 3.0f, 5.0f, 3.0f);
        bj5VarK.e(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(14.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(21.0f, 7.0f);
        bj5VarK.i(-4.0f, -4.0f);
        bj5VarK.c();
        bj5VarK.j(19.0f, 19.0f);
        bj5VarK.h(5.0f, 19.0f);
        bj5VarK.h(5.0f, 5.0f);
        bj5VarK.g(11.17f);
        hi0.A(bj5VarK, 19.0f, 7.83f, 19.0f, 19.0f);
        bj5VarK.j(12.0f, 12.0f);
        bj5VarK.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        bj5VarK.m(1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarK.m(3.0f, -1.34f, 3.0f, -3.0f);
        bj5VarK.m(-1.34f, -3.0f, -3.0f, -3.0f);
        uq1.t(bj5VarK, 6.0f, 6.0f, 9.0f, 4.0f);
        bj5VarK.h(6.0f, 10.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final dz6 p(t13 t13Var, gr1 gr1Var) {
        return t7a.e(gr1Var, null, null, new r3(t13Var, null, 20), 3);
    }

    public static final cl4 q(lz9 lz9Var, z83 z83Var, ra3 ra3Var, int i) {
        Object obj;
        a5a.n(lz9Var, ra3Var);
        Object objN = a5a.n(z83Var, ra3Var);
        Object[] objArr = new Object[0];
        Object objO = ra3Var.O();
        Object obj2 = wk1.a;
        if (objO == obj2) {
            objO = new e4(1);
            ra3Var.k0(objO);
        }
        Object obj3 = (String) iw9.c(objArr, (x83) objO, ra3Var, 48);
        k4 k4Var = (k4) ra3Var.j(ze4.a);
        if (k4Var == null) {
            ra3Var.a0(1213380307);
            Object baseContext = (Context) ra3Var.j(id.b);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof k4) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            k4Var = (k4) baseContext;
        } else {
            ra3Var.a0(1213379439);
        }
        ra3Var.p(false);
        if (k4Var == null) {
            ev2.r("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            return null;
        }
        Object objG = k4Var.g();
        Object objO2 = ra3Var.O();
        if (objO2 == obj2) {
            objO2 = new c4();
            ra3Var.k0(objO2);
        }
        c4 c4Var = (c4) objO2;
        Object objO3 = ra3Var.O();
        if (objO3 == obj2) {
            objO3 = new cl4(c4Var);
            ra3Var.k0(objO3);
        }
        cl4 cl4Var = (cl4) objO3;
        boolean zH = ra3Var.h(c4Var) | ra3Var.h(objG) | ra3Var.f(obj3) | ra3Var.h(lz9Var) | ra3Var.f(objN);
        Object objO4 = ra3Var.O();
        if (zH || objO4 == obj2) {
            obj = lz9Var;
            objO4 = new i4(c4Var, objG, obj3, obj, objN, 0);
            ra3Var.k0(objO4);
        } else {
            obj = lz9Var;
        }
        z83 z83Var2 = (z83) objO4;
        boolean zF = ra3Var.f(objG) | ra3Var.f(obj3) | ra3Var.f(obj);
        Object objO5 = ra3Var.O();
        if (zF || objO5 == obj2) {
            objO5 = new if2(z83Var2);
            ra3Var.k0(objO5);
        }
        return cl4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object r(tw0 tw0Var, sp1 sp1Var) {
        c33 c33Var;
        j26 j26Var;
        if (sp1Var instanceof c33) {
            c33Var = (c33) sp1Var;
            int i = c33Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c33Var.Z = i - Integer.MIN_VALUE;
            } else {
                c33Var = new c33(sp1Var);
            }
        } else {
            c33Var = new c33(sp1Var);
        }
        Object obj = c33Var.Y;
        int i2 = c33Var.Z;
        v2 v2Var = xc9.a;
        int i3 = 1;
        if (i2 == 0) {
            j26 j26VarJ = kq5.j(obj);
            j26VarJ.U = v2Var;
            u13 v23Var = new v23(i3, j26VarJ);
            c33Var.X = j26VarJ;
            c33Var.Z = 1;
            Object objA = tw0Var.a(v23Var, c33Var);
            Object obj2 = hr1.U;
            if (objA == obj2) {
                return obj2;
            }
            j26Var = j26VarJ;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j26Var = c33Var.X;
            fy9.e(obj);
        }
        Object obj3 = j26Var.U;
        if (obj3 != v2Var) {
            return obj3;
        }
        b66.l("Flow is empty");
        return null;
    }

    public static final g06 s(t13 t13Var, gr1 gr1Var, kq6 kq6Var, Object obj) {
        sf sfVarA = b0a.a(t13Var, 1);
        tz6 tz6VarA = ws9.a(obj);
        return new g06(tz6VarA, t7a.d(gr1Var, (xq1) sfVarA.e, oz3.d(kq6Var, jq6.a) ? jr1.U : jr1.X, new hf(kq6Var, (t13) sfVarA.c, tz6VarA, obj, (rp1) null)));
    }

    public static final z81 t(t13 t13Var, o93 o93Var) {
        int i = u23.a;
        return new z81(o93Var, t13Var, gr2.U, -2, f90.U);
    }
}
