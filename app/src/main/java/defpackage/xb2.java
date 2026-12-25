package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xb2 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x83 V;
    public final /* synthetic */ x83 W;

    public /* synthetic */ xb2(x83 x83Var, x83 x83Var2, int i) {
        this.U = i;
        this.V = x83Var;
        this.W = x83Var2;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0386  */
    /* JADX WARN: Code duplicated, block: B:68:0x038a  */
    /* JADX WARN: Code duplicated, block: B:72:0x03a3 A[LOOP:0: B:70:0x03a0->B:72:0x03a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x0482  */
    /* JADX WARN: Code duplicated, block: B:79:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:80:0x04bf  */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        lo8 lo8Var;
        int i;
        ra3 ra3Var;
        boolean zF;
        Object objO;
        int i2 = this.U;
        nr7 nr7Var = iw9.d;
        is isVar = i18.a;
        e04 e04Var = u64.M0;
        js jsVar = i18.c;
        lo8 lo8Var2 = wk1.a;
        int i3 = 2;
        x83 x83Var = this.W;
        x83 x83Var2 = this.V;
        mm7 mm7Var = mm7.a;
        switch (i2) {
            case 0:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarF = iw9.f(iu4Var, nr7Var);
                    hh1 hh1VarA = gh1.a(jsVar, ro3.h0, ra3Var2, 0);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarF);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var2, hh1VarA);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var2, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var2, numValueOf);
                    t58.d(ra3Var2);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var2, lu4VarD);
                    boolean zF2 = ra3Var2.f(x83Var2);
                    Object objO2 = ra3Var2.O();
                    if (zF2 || objO2 == lo8Var2) {
                        objO2 = new xs1(4, x83Var2);
                        ra3Var2.k0(objO2);
                    }
                    yg7.c(R.drawable.ic_accessibility, R.string.dialog_delete_card_title, (x83) objO2, ra3Var2, 6);
                    float f = et1.b;
                    lu4 lu4VarC = hi0.c(1.0f, ze9.i(r48.d(ze9.m(iu4Var, f, 0.0f, f, 0.0f, 10), ((hn4) ra3Var2.j(jn4.a)).a.D, sq1.Y.U), 16.0f), false);
                    Object objO3 = ra3Var2.O();
                    if (objO3 == lo8Var2) {
                        objO3 = new ta1(27);
                        ra3Var2.k0(objO3);
                    }
                    s8a.a(lu4VarC, null, null, null, null, null, false, null, (z83) objO3, ra3Var2, 0, 510);
                    lu4 lu4VarJ = ze9.j(iu4Var, 20.0f, 16.0f);
                    f96 f96VarA = e96.a(isVar, ro3.e0, ra3Var2, 0);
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
                    boolean zF3 = ra3Var2.f(x83Var2);
                    Object objO4 = ra3Var2.O();
                    if (zF3 || objO4 == lo8Var2) {
                        objO4 = new xs1(5, x83Var2);
                        ra3Var2.k0(objO4);
                    }
                    x7a.c((x83) objO4, ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), false, null, null, null, null, ox8.a, ra3Var2, 805306368, 508);
                    h5a.b(ra3Var2, new k74(1.0f, true));
                    boolean zF4 = ra3Var2.f(x83Var) | ra3Var2.f(x83Var2);
                    Object objO5 = ra3Var2.O();
                    if (zF4 || objO5 == lo8Var2) {
                        objO5 = new ld0(x83Var, x83Var2, 2);
                        ra3Var2.k0(objO5);
                    }
                    x7a.a((x83) objO5, null, false, null, null, null, null, null, ox8.b, ra3Var2, 805306368, 510);
                    ra3Var2.p(true);
                    ra3Var2.p(true);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                aa9.a(x83Var2, x83Var, (ra3) obj, hv9.j(7));
                break;
            case 2:
                xj1 xj1Var5 = m7a.Y;
                xj1 xj1Var6 = m7a.b0;
                xj1 xj1Var7 = m7a.Z;
                xj1 xj1Var8 = m7a.a0;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                z20 z20Var = ro3.i0;
                if (!ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    hh1 hh1VarA2 = gh1.a(jsVar, ro3.h0, ra3Var3, 0);
                    int iHashCode3 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL3 = ra3Var3.l();
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarD3 = x29.d(ra3Var3, iu4Var2);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(e04Var);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(xj1Var8, ra3Var3, hh1VarA2);
                    t58.e(xj1Var7, ra3Var3, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var3, xj1Var6, ra3Var3);
                    t58.e(xj1Var5, ra3Var3, lu4VarD3);
                    boolean zF5 = ra3Var3.f(x83Var2);
                    Object objO6 = ra3Var3.O();
                    if (!zF5) {
                        lo8Var = lo8Var2;
                        if (objO6 == lo8Var) {
                        }
                        yg7.c(R.drawable.ic_review, R.string.dialog_leave_review_title, (x83) objO6, ra3Var3, 6);
                        lu4 lu4VarK = ze9.k(r48.d(ze9.k(nt6.e(iu4Var2, 56.0f).c(new bl3(z20Var)), 16.0f, 0.0f, 2), ((hn4) ra3Var3.j(jn4.a)).a.H, t86.b(st6.d)), 16.0f, 0.0f, 2);
                        f96 f96VarA2 = e96.a(isVar, ro3.f0, ra3Var3, 48);
                        int iHashCode4 = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL4 = ra3Var3.l();
                        lu4 lu4VarD4 = x29.d(ra3Var3, lu4VarK);
                        ra3Var3.e0();
                        if (ra3Var3.S) {
                            ra3Var3.k(e04Var);
                        } else {
                            ra3Var3.n0();
                        }
                        t58.e(xj1Var8, ra3Var3, f96VarA2);
                        t58.e(xj1Var7, ra3Var3, qk5VarL4);
                        hi0.r(iHashCode4, ra3Var3, xj1Var6, ra3Var3);
                        t58.e(xj1Var5, ra3Var3, lu4VarD4);
                        ra3Var3.a0(976463261);
                        i = 0;
                        while (i < 5) {
                            ra3 ra3Var4 = ra3Var3;
                            uq3.a(no8.e(R.drawable.ic_star, ra3Var3, 6), null, ze9.i(iu4Var2, 8.0f), ((hn4) ra3Var3.j(jn4.a)).a.a, ra3Var4, 48, 0);
                            i++;
                            ra3Var3 = ra3Var4;
                        }
                        ra3Var = ra3Var3;
                        ra3Var.p(false);
                        ra3Var.p(true);
                        lu4 lu4VarM = ze9.m(hi0.d(z20Var, nt6.c(iu4Var2, 1.0f)), 16.0f, 16.0f, 16.0f, 0.0f, 8);
                        long j = p58.f(ra3Var).H;
                        float f2 = st6.d;
                        nc7.b(p6a.c(R.string.dialog_leave_review_descrioption, ra3Var), ze9.i(r48.d(lu4VarM, j, t86.b(f2)), 16.0f), p58.f(ra3Var).s, null, 0L, null, null, 0L, new z87(5), 0L, 0, false, 0, 0, p58.g(ra3Var).j, ra3Var, 0, 0, 130040);
                        lu4 lu4VarD5 = r48.d(ln8.e(nt6.e(nt6.c(ze9.i(iu4Var2, 16.0f), 1.0f), 48.0f), t86.b(f2)), p58.f(ra3Var).a, ej9.a);
                        zF = ra3Var.f(x83Var) | ra3Var.f(x83Var2);
                        objO = ra3Var.O();
                        if (zF || objO == lo8Var) {
                            objO = new ld0(x83Var, x83Var2, 3);
                            ra3Var.k0(objO);
                        }
                        lu4 lu4VarB = u58.b(lu4VarD5, false, null, null, (x83) objO, 15);
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode5 = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL5 = ra3Var.l();
                        lu4 lu4VarD6 = x29.d(ra3Var, lu4VarB);
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(e04Var);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(xj1Var8, ra3Var, sn4VarD);
                        t58.e(xj1Var7, ra3Var, qk5VarL5);
                        hi0.r(iHashCode5, ra3Var, xj1Var6, ra3Var);
                        t58.e(xj1Var5, ra3Var, lu4VarD6);
                        nc7.b(p6a.c(R.string.dialog_leave_review_button, ra3Var), t70.a.a(iu4Var2, ro3.Z), p58.f(ra3Var).b, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, p58.g(ra3Var).m, ra3Var, 0, 0, 130040);
                        ra3Var.p(true);
                        ra3Var.p(true);
                    } else {
                        lo8Var = lo8Var2;
                    }
                    objO6 = new xs1(22, x83Var2);
                    ra3Var3.k0(objO6);
                    yg7.c(R.drawable.ic_review, R.string.dialog_leave_review_title, (x83) objO6, ra3Var3, 6);
                    lu4 lu4VarK2 = ze9.k(r48.d(ze9.k(nt6.e(iu4Var2, 56.0f).c(new bl3(z20Var)), 16.0f, 0.0f, 2), ((hn4) ra3Var3.j(jn4.a)).a.H, t86.b(st6.d)), 16.0f, 0.0f, 2);
                    f96 f96VarA3 = e96.a(isVar, ro3.f0, ra3Var3, 48);
                    int iHashCode6 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL6 = ra3Var3.l();
                    lu4 lu4VarD7 = x29.d(ra3Var3, lu4VarK2);
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(e04Var);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(xj1Var8, ra3Var3, f96VarA3);
                    t58.e(xj1Var7, ra3Var3, qk5VarL6);
                    hi0.r(iHashCode6, ra3Var3, xj1Var6, ra3Var3);
                    t58.e(xj1Var5, ra3Var3, lu4VarD7);
                    ra3Var3.a0(976463261);
                    i = 0;
                    while (i < 5) {
                        ra3 ra3Var5 = ra3Var3;
                        uq3.a(no8.e(R.drawable.ic_star, ra3Var3, 6), null, ze9.i(iu4Var2, 8.0f), ((hn4) ra3Var3.j(jn4.a)).a.a, ra3Var5, 48, 0);
                        i++;
                        ra3Var3 = ra3Var5;
                    }
                    ra3Var = ra3Var3;
                    ra3Var.p(false);
                    ra3Var.p(true);
                    lu4 lu4VarM2 = ze9.m(hi0.d(z20Var, nt6.c(iu4Var2, 1.0f)), 16.0f, 16.0f, 16.0f, 0.0f, 8);
                    long j2 = p58.f(ra3Var).H;
                    float f3 = st6.d;
                    nc7.b(p6a.c(R.string.dialog_leave_review_descrioption, ra3Var), ze9.i(r48.d(lu4VarM2, j2, t86.b(f3)), 16.0f), p58.f(ra3Var).s, null, 0L, null, null, 0L, new z87(5), 0L, 0, false, 0, 0, p58.g(ra3Var).j, ra3Var, 0, 0, 130040);
                    lu4 lu4VarD8 = r48.d(ln8.e(nt6.e(nt6.c(ze9.i(iu4Var2, 16.0f), 1.0f), 48.0f), t86.b(f3)), p58.f(ra3Var).a, ej9.a);
                    zF = ra3Var.f(x83Var) | ra3Var.f(x83Var2);
                    objO = ra3Var.O();
                    if (zF) {
                        objO = new ld0(x83Var, x83Var2, 3);
                        ra3Var.k0(objO);
                    } else {
                        objO = new ld0(x83Var, x83Var2, 3);
                        ra3Var.k0(objO);
                    }
                    lu4 lu4VarB2 = u58.b(lu4VarD8, false, null, null, (x83) objO, 15);
                    sn4 sn4VarD2 = o70.d(ro3.V, false);
                    int iHashCode7 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL7 = ra3Var.l();
                    lu4 lu4VarD9 = x29.d(ra3Var, lu4VarB2);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var8, ra3Var, sn4VarD2);
                    t58.e(xj1Var7, ra3Var, qk5VarL7);
                    hi0.r(iHashCode7, ra3Var, xj1Var6, ra3Var);
                    t58.e(xj1Var5, ra3Var, lu4VarD9);
                    nc7.b(p6a.c(R.string.dialog_leave_review_button, ra3Var), t70.a.a(iu4Var2, ro3.Z), p58.f(ra3Var).b, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, p58.g(ra3Var).m, ra3Var, 0, 0, 130040);
                    ra3Var.p(true);
                    ra3Var.p(true);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                u9a.a(x83Var2, x83Var, (ra3) obj, hv9.j(1));
                break;
            case 4:
                ra3 ra3Var6 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var6.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var6.U();
                } else {
                    Context context = (Context) ra3Var6.j(id.b);
                    boolean zH = ra3Var6.h(context);
                    x83 x83Var3 = this.V;
                    boolean zF6 = zH | ra3Var6.f(x83Var3);
                    Object objO7 = ra3Var6.O();
                    if (zF6 || objO7 == lo8Var2) {
                        objO7 = new u1(context, x83Var3, i3);
                        ra3Var6.k0(objO7);
                    }
                    xq7.c((x83) objO7, ra3Var6, 0);
                    iu4 iu4Var3 = iu4.b;
                    lu4 lu4VarF2 = iw9.f(iu4Var3, nr7Var);
                    hh1 hh1VarA3 = gh1.a(jsVar, ro3.h0, ra3Var6, 0);
                    int iHashCode8 = Long.hashCode(ra3Var6.T);
                    qk5 qk5VarL8 = ra3Var6.l();
                    lu4 lu4VarD10 = x29.d(ra3Var6, lu4VarF2);
                    qk1.h.getClass();
                    ra3Var6.e0();
                    if (ra3Var6.S) {
                        ra3Var6.k(e04Var);
                    } else {
                        ra3Var6.n0();
                    }
                    xj1 xj1Var9 = m7a.a0;
                    t58.e(xj1Var9, ra3Var6, hh1VarA3);
                    xj1 xj1Var10 = m7a.Z;
                    t58.e(xj1Var10, ra3Var6, qk5VarL8);
                    Integer numValueOf2 = Integer.valueOf(iHashCode8);
                    xj1 xj1Var11 = m7a.b0;
                    t58.e(xj1Var11, ra3Var6, numValueOf2);
                    t58.d(ra3Var6);
                    xj1 xj1Var12 = m7a.Y;
                    t58.e(xj1Var12, ra3Var6, lu4VarD10);
                    yg7.c(R.drawable.ic_notification, R.string.notification_access_samsung_title, x83Var3, ra3Var6, 6);
                    float f4 = et1.b;
                    lu4 lu4VarD11 = ak9.d(hi0.c(1.0f, ze9.m(iu4Var3, f4, 0.0f, f4, 0.0f, 10), false), ak9.c(ra3Var6));
                    hh1 hh1VarA4 = gh1.a(jsVar, ro3.i0, ra3Var6, 48);
                    int iHashCode9 = Long.hashCode(ra3Var6.T);
                    qk5 qk5VarL9 = ra3Var6.l();
                    lu4 lu4VarD12 = x29.d(ra3Var6, lu4VarD11);
                    ra3Var6.e0();
                    if (ra3Var6.S) {
                        ra3Var6.k(e04Var);
                    } else {
                        ra3Var6.n0();
                    }
                    t58.e(xj1Var9, ra3Var6, hh1VarA4);
                    t58.e(xj1Var10, ra3Var6, qk5VarL9);
                    hi0.r(iHashCode9, ra3Var6, xj1Var11, ra3Var6);
                    t58.e(xj1Var12, ra3Var6, lu4VarD12);
                    o59.b(ze9.m(iu4Var3, 0.0f, 0.0f, 0.0f, 16.0f, 7), ra3Var6, 0);
                    lu4 lu4VarC2 = nt6.c(iu4Var3, 1.0f);
                    i07 i07Var = jn4.a;
                    nc7.b(p6a.c(R.string.notification_access_samsung_description, ra3Var6), ze9.i(r48.d(lu4VarC2, ((hn4) ra3Var6.j(i07Var)).a.D, sq1.Y.U), 16.0f), ((hn4) ra3Var6.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var6.j(i07Var)).b.j, 0L, 0L, null, null, 0L, 0L, null, null, vc4.c, 14680063), ra3Var6, 0, 0, 131064);
                    ra3Var6.p(true);
                    lu4 lu4VarJ2 = ze9.j(iu4Var3, 20.0f, 16.0f);
                    f96 f96VarA4 = e96.a(isVar, ro3.e0, ra3Var6, 0);
                    int iHashCode10 = Long.hashCode(ra3Var6.T);
                    qk5 qk5VarL10 = ra3Var6.l();
                    lu4 lu4VarD13 = x29.d(ra3Var6, lu4VarJ2);
                    ra3Var6.e0();
                    if (ra3Var6.S) {
                        ra3Var6.k(e04Var);
                    } else {
                        ra3Var6.n0();
                    }
                    t58.e(xj1Var9, ra3Var6, f96VarA4);
                    t58.e(xj1Var10, ra3Var6, qk5VarL10);
                    hi0.r(iHashCode10, ra3Var6, xj1Var11, ra3Var6);
                    t58.e(xj1Var12, ra3Var6, lu4VarD13);
                    x7a.c(x83Var3, ze9.m(iu4Var3, 0.0f, 0.0f, 16.0f, 0.0f, 11), false, null, null, null, null, u29.a, ra3Var6, 805306368, 508);
                    h5a.b(ra3Var6, new k74(1.0f, true));
                    x7a.a(this.W, null, false, null, null, null, null, null, u29.b, ra3Var6, 805306368, 510);
                    ra3Var6.p(true);
                    ra3Var6.p(true);
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                o59.a(x83Var2, x83Var, (ra3) obj, hv9.j(7));
                break;
            case 6:
                ((Integer) obj2).getClass();
                r2a.b(x83Var2, x83Var, (ra3) obj, hv9.j(1));
                break;
            default:
                ra3 ra3Var7 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var7.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var7.U();
                } else {
                    boolean zF7 = ra3Var7.f(x83Var2) | ra3Var7.f(x83Var);
                    Object objO8 = ra3Var7.O();
                    if (zF7 || objO8 == lo8Var2) {
                        objO8 = new ld0(x83Var2, x83Var, 5);
                        ra3Var7.k0(objO8);
                    }
                    x7a.a((x83) objO8, null, false, null, null, null, null, null, x49.a, ra3Var7, 805306368, 510);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ xb2(x83 x83Var, x83 x83Var2, int i, int i2) {
        this.U = i2;
        this.V = x83Var;
        this.W = x83Var2;
    }
}
