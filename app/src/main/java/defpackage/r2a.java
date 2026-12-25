package defpackage;

import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r2a {
    public static final /* synthetic */ int a = 0;

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 27241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void a(defpackage.wn6 r96, defpackage.q05 r97, defpackage.ra3 r98, int r99) {
        /*
            Method dump skipped, instruction units count: 2724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r2a.a(wn6, q05, ra3, int):void");
    }

    public static final void b(x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        ra3Var.c0(-958215507);
        int i2 = i | (ra3Var.h(x83Var) ? 4 : 2) | (ra3Var.h(x83Var2) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var, iu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 0.0f, 22.0f, 0.0f, 0.0f, 13);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarM);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            lu4 lu4VarM2 = ze9.m(nt6.p(j33.e(ra3Var, lu4VarD2, xj1Var4, 1.0f, true), 3), 8.0f, 0.0f, 0.0f, 0.0f, 14);
            String strC = p6a.c(R.string.settings_support_development_title, ra3Var);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarM2, ((hn4) ra3Var.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            lu4 lu4VarE = ln8.e(ze9.m(iu4Var, 0.0f, 0.0f, 0.0f, 0.0f, 11), t86.a(100));
            boolean z2 = (i2 & 112) == 32;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new f55(19, x83Var2);
                ra3Var.k0(objO);
            }
            nc7.b(p6a.c(R.string.settings_support_development_remove, ra3Var), ze9.k(w2a.c(lu4VarE, (x83) objO, ra3Var), 8.0f, 0.0f, 2), ((hn4) ra3Var.j(i07Var)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            ra3Var.p(true);
            lu4 lu4VarM3 = ze9.m(nt6.f(nt6.c(iu4Var, 1.0f), st6.f, Float.NaN), 0.0f, 14.0f, 0.0f, 0.0f, 13);
            sq1 sq1Var = sq1.Y;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new gg1(2);
                ra3Var.k0(objO2);
            }
            m2a.d(lu4VarM3, false, false, true, R.drawable.ic_leave_tip, R.string.settings_support_development_item, R.string.settings_support_development_item_description, sq1Var, (x83) objO2, x83Var, dx2.PINK, ra3Var, 918556080, (i2 & 14) | 48);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xb2(x83Var, x83Var2, i, 6);
        }
    }

    public static mj c(z24 z24Var, ji4 ji4Var) {
        return new mj(0, o44.a(z24Var, ji4Var, 1.0f, k6a.W, false));
    }

    public static nj d(u24 u24Var, ji4 ji4Var, boolean z) {
        return new nj(o44.a(u24Var, ji4Var, z ? pq7.b() : 1.0f, fa6.X, false));
    }

    public static mj e(z24 z24Var, ji4 ji4Var, int i) {
        ko6 ko6Var = new ko6();
        ko6Var.U = i;
        ArrayList arrayListA = o44.a(z24Var, ji4Var, 1.0f, ko6Var, false);
        for (int i2 = 0; i2 < arrayListA.size(); i2++) {
            l44 l44Var = (l44) arrayListA.get(i2);
            if3 if3Var = (if3) l44Var.b;
            if3 if3Var2 = (if3) l44Var.c;
            if (if3Var != null && if3Var2 != null) {
                float[] fArr = if3Var.a;
                int length = fArr.length;
                float[] fArr2 = if3Var2.a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f = Float.NaN;
                    int i3 = 0;
                    for (int i4 = 0; i4 < length2; i4++) {
                        float f2 = fArr3[i4];
                        if (f2 != f) {
                            fArr3[i3] = f2;
                            i3++;
                            f = fArr3[i4];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i3);
                    l44Var = new l44(if3Var.b(fArrCopyOfRange), if3Var2.b(fArrCopyOfRange));
                }
            }
            arrayListA.set(i2, l44Var);
        }
        return new mj(1, arrayListA);
    }

    public static mj f(u24 u24Var, ji4 ji4Var) {
        return new mj(2, o44.a(u24Var, ji4Var, 1.0f, k6a.Y, false));
    }

    public static mj g(z24 z24Var, ji4 ji4Var) {
        return new mj(3, o44.a(z24Var, ji4Var, pq7.b(), k6a.a0, true));
    }
}
