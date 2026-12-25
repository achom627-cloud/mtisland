package defpackage;

import android.content.Context;
import android.os.Build;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t1 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x83 V;

    public /* synthetic */ t1(int i, int i2, x83 x83Var) {
        this.U = i2;
        this.V = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i;
        int i2 = this.U;
        js jsVar = i18.c;
        nr7 nr7Var = iw9.d;
        is isVar = i18.a;
        il3 il3Var = ej9.a;
        e04 e04Var = u64.M0;
        lo8 lo8Var = wk1.a;
        boolean z = false;
        int i3 = 1;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.V;
        switch (i2) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    Context context = (Context) ra3Var.j(id.b);
                    boolean zH = ra3Var.h(context) | ra3Var.f(x83Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new u1(context, x83Var, z ? 1 : 0);
                        ra3Var.k0(objO);
                    }
                    xq7.c((x83) objO, ra3Var, 0);
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarF = iw9.f(iu4Var, nr7Var);
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = new g1(1);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarB = pk6.b(lu4VarF, false, (z83) objO2);
                    hh1 hh1VarA = gh1.a(jsVar, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarB);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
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
                    boolean zF = ra3Var.f(x83Var);
                    Object objO3 = ra3Var.O();
                    if (zF || objO3 == lo8Var) {
                        objO3 = new s1(1, x83Var);
                        ra3Var.k0(objO3);
                    }
                    yg7.c(R.drawable.ic_accessibility, R.string.accessibility_title, (x83) objO3, ra3Var, 6);
                    float f = et1.b;
                    lu4 lu4VarM = ze9.m(iu4Var, f, 0.0f, f, 0.0f, 10);
                    i07 i07Var = jn4.a;
                    long j = ((hn4) ra3Var.j(i07Var)).a.D;
                    sq1 sq1Var = sq1.Y;
                    lu4 lu4VarC = hi0.c(1.0f, ze9.i(r48.d(lu4VarM, j, sq1Var.U), 16.0f), false);
                    Object objO4 = ra3Var.O();
                    if (objO4 == lo8Var) {
                        objO4 = new g1(2);
                        ra3Var.k0(objO4);
                    }
                    s8a.a(lu4VarC, null, null, null, null, null, false, null, (z83) objO4, ra3Var, 0, 510);
                    ra3 ra3Var2 = ra3Var;
                    if (y27.n(Build.MANUFACTURER, "samsung", true)) {
                        ra3Var2.a0(1123151176);
                        nc7.b(p6a.c(R.string.accessibility_description_samsung, ra3Var2), hi0.d(ro3.i0, ze9.i(r48.d(nt6.c(ze9.m(iu4Var, 20.0f, 16.0f, 20.0f, 0.0f, 8), 1.0f), ((hn4) ra3Var2.j(i07Var)).a.D, sq1Var.U), 16.0f)), ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, new z87(5), 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var2, 0, 0, 130040);
                        ra3Var2 = ra3Var2;
                        i = 0;
                        ra3Var2.p(false);
                    } else {
                        i = 0;
                        ra3Var2.a0(1123986285);
                        ra3Var2.p(false);
                    }
                    lu4 lu4VarJ = ze9.j(iu4Var, 20.0f, 16.0f);
                    f96 f96VarA = e96.a(isVar, ro3.e0, ra3Var2, i);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarJ);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var, ra3Var2, f96VarA);
                    t58.e(xj1Var2, ra3Var2, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                    t58.e(xj1Var4, ra3Var2, lu4VarD2);
                    boolean zF2 = ra3Var2.f(x83Var);
                    Object objO5 = ra3Var2.O();
                    if (zF2 || objO5 == lo8Var) {
                        objO5 = new s1(2, x83Var);
                        ra3Var2.k0(objO5);
                    }
                    x7a.c((x83) objO5, ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), false, null, null, null, null, y58.a, ra3Var2, 805306368, 508);
                    h5a.b(ra3Var2, new k74(1.0f, true));
                    boolean zH2 = ra3Var2.h(context);
                    Object objO6 = ra3Var2.O();
                    if (zH2 || objO6 == lo8Var) {
                        objO6 = new v1(context, 0);
                        ra3Var2.k0(objO6);
                    }
                    x7a.a((x83) objO6, null, false, null, null, null, null, null, y58.b, ra3Var2, 805306368, 510);
                    ra3Var2.p(true);
                    ra3Var2.p(true);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                zy9.a(x83Var, (ra3) obj, hv9.j(7));
                break;
            case 2:
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    Context context2 = (Context) ra3Var3.j(id.b);
                    if (((Boolean) ra3Var3.j(ww3.a)).booleanValue()) {
                        ra3Var3.a0(154537081);
                        ra3Var3.p(false);
                    } else {
                        ra3Var3.a0(154447708);
                        boolean zH3 = ra3Var3.h(context2) | ra3Var3.f(x83Var);
                        Object objO7 = ra3Var3.O();
                        Object obj3 = objO7;
                        if (zH3 || objO7 == lo8Var) {
                            u1 u1Var = new u1(context2, x83Var, i3);
                            ra3Var3.k0(u1Var);
                            obj3 = u1Var;
                        }
                        xq7.c((x83) obj3, ra3Var3, 0);
                        ra3Var3.p(false);
                    }
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarF2 = iw9.f(iu4Var2, nr7Var);
                    z20 z20Var = ro3.h0;
                    hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var3, 0);
                    int iHashCode3 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL3 = ra3Var3.l();
                    lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarF2);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(e04Var);
                    } else {
                        ra3Var3.n0();
                    }
                    xj1 xj1Var5 = m7a.a0;
                    t58.e(xj1Var5, ra3Var3, hh1VarA2);
                    xj1 xj1Var6 = m7a.Z;
                    t58.e(xj1Var6, ra3Var3, qk5VarL3);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    xj1 xj1Var7 = m7a.b0;
                    t58.e(xj1Var7, ra3Var3, numValueOf2);
                    t58.d(ra3Var3);
                    xj1 xj1Var8 = m7a.Y;
                    t58.e(xj1Var8, ra3Var3, lu4VarD3);
                    boolean zF3 = ra3Var3.f(x83Var);
                    Object objO8 = ra3Var3.O();
                    Object obj4 = objO8;
                    if (zF3 || objO8 == lo8Var) {
                        s1 s1Var = new s1(4, x83Var);
                        ra3Var3.k0(s1Var);
                        obj4 = s1Var;
                    }
                    yg7.c(R.drawable.ic_warning_1, R.string.accessibility_warning, (x83) obj4, ra3Var3, 6);
                    float f2 = et1.b;
                    lu4 lu4VarC2 = hi0.c(1.0f, r48.d(ln8.e(ze9.m(iu4Var2, f2, 0.0f, f2, 0.0f, 10), sq1.Y.U), ((hn4) ra3Var3.j(jn4.a)).a.D, il3Var), false);
                    wf5 wf5Var = new wf5(16.0f, 16.0f, 16.0f, 16.0f);
                    Object objO9 = ra3Var3.O();
                    Object obj5 = objO9;
                    if (objO9 == lo8Var) {
                        g1 g1Var = new g1(4);
                        ra3Var3.k0(g1Var);
                        obj5 = g1Var;
                    }
                    s8a.a(lu4VarC2, null, wf5Var, null, null, null, false, null, (z83) obj5, ra3Var3, 0, 506);
                    lu4 lu4VarJ2 = ze9.j(iu4Var2, 20.0f, 16.0f);
                    hh1 hh1VarA3 = gh1.a(new ls(8.0f, true, new ev2(2)), z20Var, ra3Var3, 0);
                    int iHashCode4 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL4 = ra3Var3.l();
                    lu4 lu4VarD4 = x29.d(ra3Var3, lu4VarJ2);
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(e04Var);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(xj1Var5, ra3Var3, hh1VarA3);
                    t58.e(xj1Var6, ra3Var3, qk5VarL4);
                    hi0.r(iHashCode4, ra3Var3, xj1Var7, ra3Var3);
                    t58.e(xj1Var8, ra3Var3, lu4VarD4);
                    boolean zH4 = ra3Var3.h(context2);
                    Object objO10 = ra3Var3.O();
                    Object obj6 = objO10;
                    if (zH4 || objO10 == lo8Var) {
                        v1 v1Var = new v1(context2, 1);
                        ra3Var3.k0(v1Var);
                        obj6 = v1Var;
                    }
                    x7a.a((x83) obj6, nt6.c(iu4Var2, 1.0f), false, null, null, null, null, null, f68.b, ra3Var3, 805306416, 508);
                    boolean zF4 = ra3Var3.f(x83Var);
                    Object objO11 = ra3Var3.O();
                    Object obj7 = objO11;
                    if (zF4 || objO11 == lo8Var) {
                        s1 s1Var2 = new s1(5, x83Var);
                        ra3Var3.k0(s1Var2);
                        obj7 = s1Var2;
                    }
                    x7a.c((x83) obj7, nt6.c(iu4Var2, 1.0f), false, null, null, null, null, f68.c, ra3Var3, 805306416, 508);
                    ra3Var3.p(true);
                    ra3Var3.p(true);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                dz9.a(x83Var, (ra3) obj, hv9.j(7));
                break;
            case 4:
                ((Integer) obj2).getClass();
                k58.a(x83Var, (ra3) obj, hv9.j(1));
                break;
            case 5:
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    float f3 = st6.h;
                    iu4 iu4Var3 = iu4.b;
                    lu4 lu4VarE = ln8.e(ze9.m(nt6.e(iu4Var3, f3), 0.0f, 0.0f, 24.0f, 0.0f, 11), t86.a(100));
                    i07 i07Var2 = jn4.a;
                    lu4 lu4VarD5 = r48.d(lu4VarE, ((hn4) ra3Var4.j(i07Var2)).a.h, il3Var);
                    boolean zF5 = ra3Var4.f(x83Var);
                    Object objO12 = ra3Var4.O();
                    if (zF5 || objO12 == lo8Var) {
                        objO12 = new s1(10, x83Var);
                        ra3Var4.k0(objO12);
                    }
                    lu4 lu4VarB2 = u58.b(lu4VarD5, false, null, null, (x83) objO12, 15);
                    f96 f96VarA2 = e96.a(isVar, ro3.e0, ra3Var4, 0);
                    int iHashCode5 = Long.hashCode(ra3Var4.T);
                    qk5 qk5VarL5 = ra3Var4.l();
                    lu4 lu4VarD6 = x29.d(ra3Var4, lu4VarB2);
                    qk1.h.getClass();
                    ra3Var4.e0();
                    if (ra3Var4.S) {
                        ra3Var4.k(e04Var);
                    } else {
                        ra3Var4.n0();
                    }
                    t58.e(m7a.a0, ra3Var4, f96VarA2);
                    t58.e(m7a.Z, ra3Var4, qk5VarL5);
                    t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode5));
                    t58.d(ra3Var4);
                    t58.e(m7a.Y, ra3Var4, lu4VarD6);
                    nc7.b(p6a.c(R.string.add_contact_shortcut_import_contact, ra3Var4), j33.f(nt6.p(ze9.m(nt6.p(iu4Var3, 3), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2)), ((hn4) ra3Var4.j(i07Var2)).a.i, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var4.j(i07Var2)).b.m, ra3Var4, 0, 0, 131064);
                    uq3.a(no8.e(R.drawable.ic_contacts, ra3Var4, 6), null, j33.f(ze9.k(iu4Var3, 16.0f, 0.0f, 2)), ((hn4) ra3Var4.j(i07Var2)).a.i, ra3Var4, 48, 0);
                    ra3Var4.p(true);
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                t18.a(x83Var, (ra3) obj, hv9.j(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                s69.a(x83Var, (ra3) obj, hv9.j(1));
                break;
            case 8:
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var5.R(1 & iIntValue4, (iIntValue4 & 3) != 2)) {
                    ra3Var5.U();
                } else {
                    vaa.a(i29.c(-1670727318, new t1(9, x83Var), ra3Var5), ra3Var5, 6);
                }
                break;
            case 9:
                ra3 ra3Var6 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!ra3Var6.R(1 & iIntValue5, (iIntValue5 & 3) != 2)) {
                    ra3Var6.U();
                } else {
                    k58.a(x83Var, ra3Var6, 0);
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                p49.a(x83Var, (ra3) obj, hv9.j(55));
                break;
            case 11:
                ra3 ra3Var7 = (ra3) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!ra3Var7.R(1 & iIntValue6, (iIntValue6 & 3) != 2)) {
                    ra3Var7.U();
                } else {
                    boolean zF6 = ra3Var7.f(x83Var);
                    Object objO13 = ra3Var7.O();
                    if (zF6 || objO13 == lo8Var) {
                        objO13 = new f55(23, x83Var);
                        ra3Var7.k0(objO13);
                    }
                    x7a.c((x83) objO13, null, false, null, null, null, null, x49.b, ra3Var7, 805306368, 510);
                }
                break;
            case 12:
                ((Integer) obj2).getClass();
                f7a.f(x83Var, (ra3) obj, hv9.j(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                vd7.d(x83Var, (ra3) obj, hv9.j(7));
                break;
            case 14:
                ((Integer) obj2).getClass();
                vd7.a(x83Var, (ra3) obj, hv9.j(1));
                break;
            case 15:
                rb4 rb4Var = (rb4) obj2;
                ((fc4) obj).getClass();
                rb4Var.getClass();
                if (rb4Var == rb4.ON_STOP) {
                    x83Var.c();
                }
                break;
            case 16:
                ((Integer) obj2).getClass();
                xq7.d(x83Var, (ra3) obj, hv9.j(1));
                break;
            case 17:
                rb4 rb4Var2 = (rb4) obj2;
                ((fc4) obj).getClass();
                rb4Var2.getClass();
                if (rb4Var2 == rb4.ON_RESUME) {
                    x83Var.c();
                }
                break;
            case 18:
                ((Integer) obj2).getClass();
                xq7.c(x83Var, (ra3) obj, hv9.j(1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                xq7.a(x83Var, (ra3) obj, hv9.j(1));
                break;
            case 20:
                rb4 rb4Var3 = (rb4) obj2;
                ((fc4) obj).getClass();
                rb4Var3.getClass();
                if (rb4Var3 == rb4.ON_PAUSE) {
                    x83Var.c();
                }
                break;
            case 21:
                ((Integer) obj2).getClass();
                xq7.b(x83Var, (ra3) obj, hv9.j(1));
                break;
            default:
                ((Integer) obj2).getClass();
                pv9.a(x83Var, (ra3) obj, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ t1(int i, x83 x83Var) {
        this.U = i;
        this.V = x83Var;
    }
}
