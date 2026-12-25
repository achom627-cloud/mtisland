package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aw2 implements yl6 {
    public static final aw2 U = new aw2();
    public static final x9 V;

    static {
        w9 w9VarV = x9.v();
        w9VarV.f(a(b85.W, true));
        w9VarV.f(a(b85.X, false));
        w9VarV.f(a(b85.g0, false));
        w9VarV.f(a(b85.n0, false));
        w9VarV.f(a(b85.o0, false));
        w9VarV.f(a(b85.r0, false));
        w9VarV.f(a(b85.q0, false));
        w9VarV.f(a(b85.k0, false));
        w9VarV.f(a(b85.j0, false));
        w9VarV.f(a(b85.l0, false));
        w9VarV.f(a(b85.m0, false));
        w9VarV.f(a(b85.Y, false));
        w9VarV.f(a(b85.Z, false));
        w9VarV.f(a(b85.a0, false));
        w9VarV.f(a(b85.p0, false));
        w9VarV.f(a(b85.h0, false));
        w9VarV.f(a(b85.i0, false));
        w9VarV.f(a(b85.f0, false));
        w9VarV.f(a(b85.b0, false));
        w9VarV.f(a(b85.d0, false));
        w9VarV.f(a(b85.e0, false));
        w9VarV.f(a(b85.c0, false));
        w9VarV.f(a(b85.s0, false));
        w9VarV.f(a(b85.t0, false));
        w9VarV.f(a(b85.u0, false));
        w9VarV.f(a(b85.v0, false));
        w9VarV.f(a(b85.w0, false));
        w9VarV.f(a(b85.x0, false));
        w9VarV.f(a(b85.y0, false));
        w9VarV.f(a(b85.z0, false));
        V = (x9) w9VarV.a();
    }

    public static a85 a(b85 b85Var, boolean z) {
        List list = sv2.a;
        b85Var.getClass();
        ch5 ch5VarA = sv2.a(e58.g(b85Var));
        Object obj = ch5VarA.V;
        Object obj2 = ch5VarA.U;
        z75 z75VarE0 = a85.E0();
        b85 b85Var2 = b85Var != b85.D0 ? b85Var : null;
        if (b85Var2 == null) {
            b85Var2 = b85.V;
        }
        z75VarE0.c();
        a85.V((a85) z75VarE0.V, b85Var2);
        z75VarE0.c();
        a85.O((a85) z75VarE0.V, z);
        Number number = (Number) obj2;
        long jLongValue = number.longValue();
        z75VarE0.c();
        a85.A((a85) z75VarE0.V, jLongValue);
        long jLongValue2 = number.longValue();
        z75VarE0.c();
        a85.B((a85) z75VarE0.V, jLongValue2);
        Number number2 = (Number) obj;
        long jLongValue3 = number2.longValue();
        z75VarE0.c();
        a85.C((a85) z75VarE0.V, jLongValue3);
        long jLongValue4 = number2.longValue();
        z75VarE0.c();
        a85.D((a85) z75VarE0.V, jLongValue4);
        z75VarE0.c();
        a85.E((a85) z75VarE0.V, true);
        z75VarE0.c();
        a85.G((a85) z75VarE0.V, true);
        z75VarE0.c();
        a85.F((a85) z75VarE0.V, true);
        z75VarE0.c();
        a85.H((a85) z75VarE0.V, true);
        int iOrdinal = b85Var.ordinal();
        int i = (iOrdinal == 4 || iOrdinal == 6) ? -1 : 0;
        z75VarE0.c();
        a85.P(i, (a85) z75VarE0.V);
        z75VarE0.c();
        a85.S(0, (a85) z75VarE0.V);
        int iB = hu9.b(e58.g(b85Var));
        z75VarE0.c();
        a85.R(iB, (a85) z75VarE0.V);
        z75VarE0.c();
        a85.Q(5, (a85) z75VarE0.V);
        z75VarE0.c();
        a85.T(5, (a85) z75VarE0.V);
        return (a85) z75VarE0.a();
    }

    @Override // defpackage.yl6
    public final void f(Object obj, OutputStream outputStream) {
        ((x9) obj).e(outputStream);
    }

    @Override // defpackage.yl6
    public final Object g() {
        return V;
    }

    @Override // defpackage.yl6
    public final Object i(InputStream inputStream) {
        b85 b85Var;
        try {
            x9 x9VarW = x9.w(inputStream);
            vy3 vy3VarU = x9VarW.u();
            vy3VarU.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<E> it = vy3VarU.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                b85Var = b85.D0;
                if (!zHasNext) {
                    break;
                }
                b85 b85VarZ0 = ((a85) it.next()).z0();
                if (b85VarZ0 == b85Var) {
                    b85VarZ0 = null;
                }
                if (b85VarZ0 != null) {
                    arrayList.add(b85VarZ0);
                }
            }
            Set setR0 = df1.r0(arrayList);
            b85[] b85VarArrValues = b85.values();
            ArrayList arrayList2 = new ArrayList();
            for (b85 b85Var2 : b85VarArrValues) {
                if (b85Var2 != b85Var) {
                    arrayList2.add(b85Var2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                if (!setR0.contains((b85) obj)) {
                    arrayList3.add(obj);
                }
            }
            if (arrayList3.isEmpty()) {
                return x9VarW;
            }
            w9 w9Var = (w9) x9VarW.r();
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                w9Var.f(a((b85) obj2, false));
            }
            return w9Var.a();
        } catch (yz3 unused) {
            return V;
        }
    }
}
