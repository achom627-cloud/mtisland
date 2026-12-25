package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uf9 {
    public static final StackTraceElement[] a = new StackTraceElement[0];
    public static kt3 b;

    public static final void a(boolean z, x83 x83Var, ra3 ra3Var, int i) {
        boolean z2;
        boolean z3;
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        ra3Var2.c0(1267115423);
        int i2 = (ra3Var2.g(z) ? 4 : 2) | i | (ra3Var2.h(x83Var) ? 32 : 16);
        if (ra3Var2.R(i2 & 1, (i2 & 19) != 18)) {
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            Context context = (Context) ra3Var2.j(id.b);
            String strC = p6a.c(R.string.accessibility_create, ra3Var2);
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z4 = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z4) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            long j = sh9.a(context).h;
            long j2 = sh9.a(context).i;
            i07 i07Var = jn4.a;
            lq3 lq3Var = new lq3(j, j2, ((hn4) ra3Var2.j(i07Var)).a.F, ((hn4) ra3Var2.j(i07Var)).a.s);
            s86 s86VarA = t86.a(100);
            lu4 lu4VarK = ze9.k(iu4Var, 16.0f, 0.0f, 2);
            int i3 = st6.a;
            lu4 lu4VarA = s1a.a(ln8.e(nt6.i(lu4VarK, 48.0f), t86.a(100)), z ? 1.0f : 0.5f);
            boolean zF = ra3Var2.f(strC);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                z2 = false;
                objO = new bq5(strC, 0);
                ra3Var2.k0(objO);
            } else {
                z2 = false;
            }
            lu4 lu4VarB = pk6.b(lu4VarA, z2, (z83) objO);
            boolean zH = ((i2 & 112) == 32) | ra3Var2.h(dt7Var);
            Object objO2 = ra3Var2.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new b51(dt7Var, x83Var, 8);
                ra3Var2.k0(objO2);
            }
            r4a.b((x83) objO2, lu4VarB, false, lq3Var, null, s86VarA, n39.a, ra3Var, 1572864, 20);
            ra3Var2 = ra3Var;
            if (z) {
                z3 = true;
                ra3Var2.a0(-1271327639);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-2119240825);
                lu4 lu4VarD2 = r48.d(nt6.i(ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), 24.0f), ((hn4) ra3Var2.j(i07Var)).a.c, t86.a);
                b30 b30Var2 = ro3.d0;
                t70 t70Var = t70.a;
                lu4 lu4VarA2 = t70Var.a(lu4VarD2, b30Var2);
                Object objO3 = ra3Var2.O();
                if (objO3 == lo8Var) {
                    objO3 = new sn5(8);
                    ra3Var2.k0(objO3);
                }
                lu4 lu4VarA3 = pk6.a(lu4VarA2, (z83) objO3);
                sn4 sn4VarD2 = o70.d(b30Var, false);
                int iHashCode2 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL2 = ra3Var2.l();
                lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarA3);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, sn4VarD2);
                t58.e(xj1Var2, ra3Var2, qk5VarL2);
                hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD3);
                uq3.b(r89.b(R.drawable.ic_crown_2, ra3Var2, 0), "", g0a.b(t70Var.a(iu4Var, ro3.Z), 0.9f, 0.9f), ((hn4) ra3Var2.j(i07Var)).a.d, ra3Var2, 56, 0);
                z3 = true;
                ra3Var2.p(true);
                ra3Var2.p(false);
            }
            ra3Var2.p(z3);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new py(i, 2, x83Var, z);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.DriveFileRenameOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(15.0f, 16.0f));
        arrayList.add(new sj5(-4.0f, 4.0f));
        arrayList.add(new rj5(8.0f));
        arrayList.add(new qj5(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f));
        arrayList.add(new xj5(0.0f));
        arrayList.add(new qj5(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f));
        arrayList.add(new jj5(15.0f));
        hj5 hj5Var = hj5.c;
        arrayList.add(hj5Var);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarW = j33.w(12.06f, 7.19f, -8.77f, 8.77f);
        bj5VarW.d(3.11f, 16.14f, 3.0f, 16.4f, 3.0f, 16.66f);
        bj5VarW.n(19.0f);
        bj5VarW.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarW.g(2.34f);
        bj5VarW.e(0.27f, 0.0f, 0.52f, -0.11f, 0.71f, -0.29f);
        j33.x(bj5VarW, 8.77f, -8.77f, 12.06f, 7.19f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(18.71f, 8.04f));
        arrayList2.add(new qj5(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f));
        arrayList2.add(new sj5(-2.34f, -2.34f));
        arrayList2.add(new qj5(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f));
        arrayList2.add(new sj5(-1.83f, 1.83f));
        arrayList2.add(new sj5(3.75f, 3.75f));
        arrayList2.add(new kj5(18.71f, 8.04f));
        arrayList2.add(hj5Var);
        jt3.a(jt3Var, arrayList2, 0, ex6Var3);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
