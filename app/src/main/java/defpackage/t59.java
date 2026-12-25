package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t59 {
    public static final ij1 a = new ij1(1866683530, false, new wj1(6));

    public static final void a(boolean z, float f, List list, b75 b75Var, z83 z83Var, x83 x83Var, ra3 ra3Var, int i) {
        Object qt4Var;
        a75 a75Var;
        ra3 ra3Var2 = ra3Var;
        list.getClass();
        z83Var.getClass();
        x83Var.getClass();
        ra3Var2.c0(1357149260);
        int i2 = 2;
        int i3 = i | (ra3Var2.g(z) ? 4 : 2) | (ra3Var2.c(f) ? 32 : 16) | (ra3Var2.c(16.0f) ? 256 : 128) | (ra3Var2.f(list) ? 2048 : 1024) | (ra3Var2.f(b75Var) ? 16384 : 8192) | (ra3Var2.h(z83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var2.h(x83Var) ? 1048576 : 524288);
        boolean z2 = true;
        boolean z3 = false;
        if (ra3Var2.R(i3 & 1, (599187 & i3) != 599186)) {
            Context context = (Context) ra3Var2.j(id.b);
            if (list.isEmpty()) {
                ra3Var2.a0(-1988099212);
                ra3Var2.p(false);
            } else {
                int size = list.size();
                iu4 iu4Var = iu4.b;
                lo8 lo8Var = wk1.a;
                float f2 = 0.0f;
                if (size <= 3) {
                    ra3Var2.a0(-1988008196);
                    float f3 = 1.0f;
                    lu4 lu4VarJ = ze9.j(nt6.p(nt6.c(iu4Var, 1.0f), 3), f, 16.0f);
                    f96 f96VarA = e96.a(new ls(16.0f, true, new ev2(i2)), ro3.e0, ra3Var2, 0);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarJ);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(u64.M0);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, f96VarA);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    ra3Var2.a0(-222392021);
                    Iterator it = list.iterator();
                    int i4 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            qz8.q();
                            throw null;
                        }
                        a75 a75Var2 = (a75) next;
                        o11 o11VarA = b75Var.a(i4);
                        lu4 lu4VarE = nt6.e(new k74(f3, z2), 40.0f);
                        wf5 wf5Var = ga0.a;
                        float f4 = f3;
                        Context context2 = context;
                        float f5 = f2;
                        Iterator it2 = it;
                        int i6 = i3;
                        fa0 fa0VarA = ga0.a(o11VarA.a, o11VarA.b, 0L, 0L, ra3Var, 12);
                        w50 w50Var = o11VarA.c;
                        wf5 wf5Var2 = new wf5(f5, f5, f5, f5);
                        boolean zH = ra3Var.h(a75Var2) | ((i6 & 458752) == 131072) | ra3Var.h(context2) | ((i6 & 14) == 4) | ((i6 & 3670016) == 1048576);
                        Object objO = ra3Var.O();
                        if (zH || objO == lo8Var) {
                            a75Var = a75Var2;
                            qt4Var = new qt4(a75Var, z83Var, context2, z, x83Var);
                            ra3Var.k0(qt4Var);
                        } else {
                            qt4Var = objO;
                            a75Var = a75Var2;
                        }
                        x7a.a((x83) qt4Var, lu4VarE, false, null, fa0VarA, null, w50Var, wf5Var2, i29.c(932864957, new d71(27, a75Var, b75Var), ra3Var), ra3Var, 817889280, 300);
                        context = context2;
                        f2 = f5;
                        ra3Var2 = ra3Var;
                        i4 = i5;
                        i3 = i6;
                        f3 = f4;
                        it = it2;
                        z2 = true;
                        z3 = false;
                    }
                    uq1.s(ra3Var2, z3, z2, z3);
                } else if (list.size() > 3) {
                    ra3Var2.a0(-1986079841);
                    lu4 lu4VarP = nt6.p(ze9.k(iu4Var, 0.0f, 16.0f, 1), 3);
                    lu4VarP.getClass();
                    boolean z4 = true;
                    lu4 lu4VarC = d79.c(j89.b(lu4VarP, new ta1(20)), new kt1(f2, f2, f, f, 1));
                    wf5 wf5VarB = ze9.b(2, f);
                    boolean zH2 = ((i3 & 7168) == 2048) | ((57344 & i3) == 16384) | ((i3 & 458752) == 131072) | ra3Var2.h(context) | ((i3 & 14) == 4);
                    if ((i3 & 3670016) != 1048576) {
                        z4 = false;
                    }
                    boolean z5 = zH2 | z4;
                    Object objO2 = ra3Var2.O();
                    if (z5 || objO2 == lo8Var) {
                        fq1 fq1Var = new fq1(list, b75Var, z83Var, context, z, x83Var);
                        ra3Var2.k0(fq1Var);
                        objO2 = fq1Var;
                    }
                    s8a.b(lu4VarC, null, wf5VarB, null, null, null, false, null, (z83) objO2, ra3Var2, 0, 506);
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(-1984237418);
                    ra3Var2.p(false);
                }
            }
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new kt2(z, f, list, b75Var, z83Var, x83Var, i);
        }
    }

    public static final void b(ij1 ij1Var, ra3 ra3Var, int i) {
        ra3Var.c0(815638056);
        if (ra3Var.R(i & 1, (i & 3) != 2)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = be.l;
                ra3Var.k0(objO);
            }
            sn4 sn4Var = (sn4) objO;
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, iu4.b);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4Var);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            j33.r(6, ij1Var, ra3Var, true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new g60(i, 21, ij1Var);
        }
    }
}
