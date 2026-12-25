package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o1 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qc3 V;

    public /* synthetic */ o1(qc3 qc3Var, int i) {
        this.U = i;
        this.V = qc3Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i;
        ra3 ra3Var;
        int i2;
        int i3;
        int i4;
        int i5 = this.U;
        il3 il3Var = ej9.a;
        e04 e04Var = u64.M0;
        iu4 iu4Var = iu4.b;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        qc3 qc3Var = this.V;
        switch (i5) {
            case 0:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    oy4 oy4VarC = a5a.c(qc3Var.i, ra3Var2);
                    hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var2, iu4Var2);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, hh1VarA);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    wf7.a(ze9.m(iu4Var2, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.gesture_action_accessibility_title, kr2.U, null, null, ra3Var2, 384, 24);
                    int iOrdinal = ((xc3) oy4VarC.getValue()).q.ordinal();
                    if (iOrdinal == 0) {
                        i = 0;
                    } else if (iOrdinal == 1) {
                        i = 1;
                    } else {
                        if (iOrdinal != 2) {
                            ev2.m();
                            return null;
                        }
                        i = 2;
                    }
                    Object objO = ra3Var2.O();
                    if (objO == lo8Var) {
                        Integer numValueOf = Integer.valueOf(R.drawable.ic_accessibility_back);
                        r67 r67Var = r67.V;
                        objO = qz8.l(new p67(numValueOf, null, null, r67Var, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_accessibility_home), null, null, r67Var, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_accessibility_multitasking), null, null, r67Var, null, null, null, 502));
                        ra3Var2.k0(objO);
                    }
                    List list = (List) objO;
                    lu4 lu4VarC = nt6.c(ze9.l(iu4Var2, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                    int i6 = st6.a;
                    lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
                    ra4 ra4VarC = s7a.c(1, ra3Var2, false);
                    boolean zH = ra3Var2.h(qc3Var);
                    Object objO2 = ra3Var2.O();
                    if (zH || objO2 == lo8Var) {
                        objO2 = new p1(qc3Var, 0);
                        ra3Var2.k0(objO2);
                    }
                    gt9.b(lu4VarE, list, i, ra4VarC, false, false, false, (z83) objO2, ra3Var2, 0, 112);
                    ra3Var2.p(true);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 1:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    lu4 lu4VarM = ze9.m(iu4.b, 0.0f, 22.0f, 0.0f, 0.0f, 13);
                    boolean zH2 = ra3Var3.h(qc3Var);
                    Object objO3 = ra3Var3.O();
                    if (zH2 || objO3 == lo8Var) {
                        objO3 = new qr(qc3Var, 1);
                        ra3Var3.k0(objO3);
                    }
                    wf7.a(lu4VarM, R.string.main_screen_cards_title, hi0.q(true, R.string.dialog_guide_title, (x83) objO3, false), null, null, ra3Var3, 0, 24);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 2:
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    oy4 oy4VarC2 = a5a.c(qc3Var.q, ra3Var4);
                    lu4 lu4VarD2 = r48.d(ln8.e(nt6.f(ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f), st6.c, Float.NaN), sq1.Y.U), p58.f(ra3Var4).D, sq1.V.U);
                    boolean zH3 = ra3Var4.h(qc3Var);
                    Object objO4 = ra3Var4.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new qr(qc3Var, 3);
                        ra3Var4.k0(objO4);
                    }
                    lu4 lu4VarB = u58.b(lu4VarD2, false, null, null, (x83) objO4, 15);
                    b30 b30Var = ro3.Z;
                    sn4 sn4VarD = o70.d(b30Var, false);
                    int iHashCode2 = Long.hashCode(ra3Var4.T);
                    qk5 qk5VarL2 = ra3Var4.l();
                    lu4 lu4VarD3 = x29.d(ra3Var4, lu4VarB);
                    qk1.h.getClass();
                    ra3Var4.e0();
                    if (ra3Var4.S) {
                        ra3Var4.k(e04Var);
                    } else {
                        ra3Var4.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var4, sn4VarD);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var4, qk5VarL2);
                    Integer numValueOf2 = Integer.valueOf(iHashCode2);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var4, numValueOf2);
                    t58.d(ra3Var4);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var4, lu4VarD3);
                    lu4 lu4VarL = ze9.l(iu4Var, 16.0f, 16.0f, 16.0f, 16.0f);
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var4, 48);
                    int iHashCode3 = Long.hashCode(ra3Var4.T);
                    qk5 qk5VarL3 = ra3Var4.l();
                    lu4 lu4VarD4 = x29.d(ra3Var4, lu4VarL);
                    ra3Var4.e0();
                    if (ra3Var4.S) {
                        ra3Var4.k(e04Var);
                    } else {
                        ra3Var4.n0();
                    }
                    t58.e(xj1Var, ra3Var4, f96VarA);
                    t58.e(xj1Var2, ra3Var4, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var4, xj1Var3, ra3Var4);
                    t58.e(xj1Var4, ra3Var4, lu4VarD4);
                    dc2 dc2Var = (dc2) ra3Var4.j(ol1.h);
                    float f = st6.m;
                    int i7 = ln4.i(dc2Var.C(f));
                    boolean zF = ra3Var4.f(oy4VarC2);
                    Object objO5 = ra3Var4.O();
                    if (zF || objO5 == lo8Var) {
                        oq3 oq3Var = (oq3) oy4VarC2.getValue();
                        ye yeVar = oq3Var != null ? new ye(oq3Var.b(i7)) : null;
                        ra3Var4.k0(yeVar);
                        objO5 = yeVar;
                    }
                    ye yeVar2 = (ye) objO5;
                    if (yeVar2 == null) {
                        ra3Var4.a0(1488097065);
                        i2 = 0;
                        ra3Var4.p(false);
                        ra3Var = ra3Var4;
                    } else {
                        ra3Var4.a0(1488097066);
                        e5a.c(yeVar2, null, g0a.b(ln8.e(nt6.i(iu4Var, f - 4.0f), t86.a), 1.2f, 1.2f), null, null, ra3Var4, 48, 248);
                        ra3Var = ra3Var4;
                        i2 = 0;
                        ra3Var.p(false);
                    }
                    lu4 lu4VarK = ze9.k(nt6.p(new k74(1.0f, true), 3), 16.0f, 0.0f, 2);
                    hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var, i2);
                    int iHashCode4 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL4 = ra3Var.l();
                    lu4 lu4VarD5 = x29.d(ra3Var, lu4VarK);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, hh1VarA2);
                    t58.e(xj1Var2, ra3Var, qk5VarL4);
                    hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD5);
                    lu4 lu4VarP = nt6.p(iu4Var, 3);
                    oq3 oq3Var2 = (oq3) oy4VarC2.getValue();
                    ra3 ra3Var5 = ra3Var;
                    nc7.b(oq3Var2 != null ? oq3Var2.a : "Material Capsule", lu4VarP, p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, p58.g(ra3Var).k, ra3Var5, 48, 24960, 110584);
                    lu4 lu4VarM2 = ze9.m(nt6.p(iu4Var, 3), 0.0f, 4.0f, 0.0f, 0.0f, 13);
                    oq3 oq3Var3 = (oq3) oy4VarC2.getValue();
                    nc7.b(oq3Var3 != null ? oq3Var3.b : "com.pryshedko.mtisland", lu4VarM2, p58.f(ra3Var5).s, null, 0L, n63.a0, null, 0L, null, 0L, 2, false, 1, 0, p58.g(ra3Var5).k, ra3Var5, 1572864, 24960, 110520);
                    ra3Var5.p(true);
                    lu4 lu4VarD6 = r48.d(ln8.e(nt6.i(iu4Var, 28.0f), t86.a), p58.f(ra3Var5).H, il3Var);
                    sn4 sn4VarD2 = o70.d(b30Var, false);
                    int iHashCode5 = Long.hashCode(ra3Var5.T);
                    qk5 qk5VarL5 = ra3Var5.l();
                    lu4 lu4VarD7 = x29.d(ra3Var5, lu4VarD6);
                    ra3Var5.e0();
                    if (ra3Var5.S) {
                        ra3Var5.k(e04Var);
                    } else {
                        ra3Var5.n0();
                    }
                    t58.e(xj1Var, ra3Var5, sn4VarD2);
                    t58.e(xj1Var2, ra3Var5, qk5VarL5);
                    hi0.r(iHashCode5, ra3Var5, xj1Var3, ra3Var5);
                    t58.e(xj1Var4, ra3Var5, lu4VarD7);
                    uq3.a(no8.e(R.drawable.ic_chevron_right_centered, ra3Var5, 6), null, nt6.i(iu4Var, 20.0f), p58.f(ra3Var5).s, ra3Var5, 432, 0);
                    uq1.s(ra3Var5, true, true, true);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 3:
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var6.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    yr9.a(qc3Var, ra3Var6, 8);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
            case 4:
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var7.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    String str = ((xc3) a5a.c(qc3Var.i, ra3Var7).getValue()).e;
                    boolean zH4 = ra3Var7.h(qc3Var);
                    Object objO6 = ra3Var7.O();
                    if (zH4 || objO6 == lo8Var) {
                        objO6 = new p1(qc3Var, 7);
                        ra3Var7.k0(objO6);
                    }
                    z83 z83Var = (z83) objO6;
                    boolean zH5 = ra3Var7.h(qc3Var);
                    Object objO7 = ra3Var7.O();
                    if (zH5 || objO7 == lo8Var) {
                        objO7 = new qr(qc3Var, 7);
                        ra3Var7.k0(objO7);
                    }
                    x83 x83Var = (x83) objO7;
                    boolean zH6 = ra3Var7.h(qc3Var);
                    Object objO8 = ra3Var7.O();
                    if (zH6 || objO8 == lo8Var) {
                        objO8 = new qr(qc3Var, 8);
                        ra3Var7.k0(objO8);
                    }
                    q69.a(str, z83Var, x83Var, (x83) objO8, ra3Var7, 3072);
                } else {
                    ra3Var7.U();
                }
                return mm7Var;
            case 5:
                ra3 ra3Var8 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var8.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    String str2 = ((xc3) a5a.c(qc3Var.i, ra3Var8).getValue()).f;
                    lu4 lu4VarM3 = ze9.m(iu4.b, 0.0f, 14.0f, 0.0f, 0.0f, 13);
                    mo6 mo6Var = sq1.V.U;
                    boolean zH7 = ra3Var8.h(qc3Var);
                    Object objO9 = ra3Var8.O();
                    if (zH7 || objO9 == lo8Var) {
                        objO9 = new p1(qc3Var, 6);
                        ra3Var8.k0(objO9);
                    }
                    u69.a(lu4VarM3, false, mo6Var, R.string.intent_extras_type, R.drawable.ic_key, str2, (z83) objO9, ra3Var8, 48);
                } else {
                    ra3Var8.U();
                }
                return mm7Var;
            case 6:
                ra3 ra3Var9 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var9.R(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    String str3 = ((xc3) a5a.c(qc3Var.i, ra3Var9).getValue()).g;
                    lu4 lu4VarM4 = ze9.m(iu4.b, 0.0f, 2.0f, 0.0f, 0.0f, 13);
                    mo6 mo6Var2 = sq1.X.U;
                    boolean zH8 = ra3Var9.h(qc3Var);
                    Object objO10 = ra3Var9.O();
                    if (zH8 || objO10 == lo8Var) {
                        objO10 = new p1(qc3Var, 8);
                        ra3Var9.k0(objO10);
                    }
                    u69.a(lu4VarM4, true, mo6Var2, R.string.intent_extras_value, R.drawable.ic_edit, str3, (z83) objO10, ra3Var9, 48);
                } else {
                    ra3Var9.U();
                }
                return mm7Var;
            case 7:
                ra3 ra3Var10 = (ra3) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var10.R(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    String str4 = ((xc3) a5a.c(qc3Var.i, ra3Var10).getValue()).u;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = str4;
                    boolean zH9 = ra3Var10.h(qc3Var);
                    Object objO11 = ra3Var10.O();
                    if (zH9 || objO11 == lo8Var) {
                        objO11 = new p1(qc3Var, 9);
                        ra3Var10.k0(objO11);
                    }
                    s48.a(R.string.add_contact_shortcut_contact_information, R.drawable.ic_phone, R.string.add_contact_shortcut_phone_number, true, str5, (z83) objO11, ra3Var10, 3072);
                } else {
                    ra3Var10.U();
                }
                return mm7Var;
            case 8:
                ra3 ra3Var11 = (ra3) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var11.R(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    int iOrdinal2 = ((xc3) a5a.c(qc3Var.i, ra3Var11).getValue()).h.ordinal();
                    if (iOrdinal2 == 0) {
                        i3 = 1;
                    } else if (iOrdinal2 == 1) {
                        i3 = 0;
                    } else if (iOrdinal2 != 2) {
                        if (iOrdinal2 == 3) {
                            i4 = 4;
                        } else if (iOrdinal2 != 4) {
                            i4 = 5;
                            if (iOrdinal2 != 5) {
                                ev2.m();
                                return null;
                            }
                        } else {
                            i3 = 3;
                        }
                        i3 = i4;
                    } else {
                        i3 = 2;
                    }
                    Object objO12 = ra3Var11.O();
                    if (objO12 == lo8Var) {
                        Integer numValueOf3 = Integer.valueOf(R.drawable.ic_skip_previous);
                        r67 r67Var2 = r67.V;
                        objO12 = qz8.l(new p67(numValueOf3, null, null, r67Var2, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_play), null, null, r67Var2, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_skip_next), null, null, r67Var2, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_volume_low), null, null, r67Var2, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_volume_high), null, null, r67Var2, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_media_open_app), null, null, r67Var2, null, null, null, 502));
                        ra3Var11.k0(objO12);
                    }
                    List list2 = (List) objO12;
                    lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                    int i8 = st6.a;
                    lu4 lu4VarE2 = nt6.e(lu4VarC2, 56.0f);
                    ra4 ra4VarC2 = s7a.c(1, ra3Var11, false);
                    boolean zH10 = ra3Var11.h(qc3Var);
                    Object objO13 = ra3Var11.O();
                    if (zH10 || objO13 == lo8Var) {
                        objO13 = new p1(qc3Var, 10);
                        ra3Var11.k0(objO13);
                    }
                    gt9.b(lu4VarE2, list2, i3, ra4VarC2, false, false, false, (z83) objO13, ra3Var11, 0, 112);
                } else {
                    ra3Var11.U();
                }
                return mm7Var;
            case 9:
                u70 u70Var = (u70) obj;
                ra3 ra3Var12 = (ra3) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                u70Var.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= ra3Var12.f(u70Var) ? 4 : 2;
                }
                if (ra3Var12.R(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    float fD = u70Var.d();
                    lu4 lu4VarD8 = r48.d(ln8.e(ze9.i(iu4Var, 8.0f), t86.b(12.0f)), p58.f(ra3Var12).D, il3Var);
                    f96 f96VarA2 = e96.a(i18.a, ro3.f0, ra3Var12, 48);
                    int iHashCode6 = Long.hashCode(ra3Var12.T);
                    qk5 qk5VarL6 = ra3Var12.l();
                    lu4 lu4VarD9 = x29.d(ra3Var12, lu4VarD8);
                    qk1.h.getClass();
                    ra3Var12.e0();
                    if (ra3Var12.S) {
                        ra3Var12.k(e04Var);
                    } else {
                        ra3Var12.n0();
                    }
                    t58.e(m7a.a0, ra3Var12, f96VarA2);
                    t58.e(m7a.Z, ra3Var12, qk5VarL6);
                    t58.e(m7a.b0, ra3Var12, Integer.valueOf(iHashCode6));
                    t58.d(ra3Var12);
                    nc7.b(p6a.c(R.string.gestures_pro_action, ra3Var12), ze9.i(j33.e(ra3Var12, lu4VarD9, m7a.Y, 1.0f, true), 16.0f), p58.f(ra3Var12).q, null, 0L, null, null, 0L, new z87(5), 0L, 0, false, 0, 0, p58.g(ra3Var12).k, ra3Var12, 0, 0, 130040);
                    s86 s86VarA = t86.a(100);
                    lu4 lu4VarE3 = ln8.e(ze9.m(nt6.f(nt6.o(iu4Var, 0.0f, fD * 0.4f, 1), st6.h, Float.NaN), 0.0f, 0.0f, 16.0f, 0.0f, 11), s86VarA);
                    boolean zH11 = ra3Var12.h(qc3Var);
                    Object objO14 = ra3Var12.O();
                    if (zH11 || objO14 == lo8Var) {
                        objO14 = new qr(qc3Var, 10);
                        ra3Var12.k0(objO14);
                    }
                    nc7.b(p6a.c(R.string.main_screen_unlock_pro, ra3Var12), j33.f(nt6.p(ze9.j(r48.d(u58.b(lu4VarE3, false, null, null, (x83) objO14, 15), p58.f(ra3Var12).j, s86VarA), 16.0f, 4.0f), 2)), p58.f(ra3Var12).k, null, 0L, null, null, 0L, new z87(3), 0L, 2, false, 2, 0, p58.g(ra3Var12).m, ra3Var12, 0, 24960, 109560);
                    ra3Var12.p(true);
                } else {
                    ra3Var12.U();
                }
                return mm7Var;
            case 10:
                ra3 ra3Var13 = (ra3) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var13.R(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    oy4 oy4VarC3 = a5a.c(qc3Var.i, ra3Var13);
                    Object objO15 = ra3Var13.O();
                    if (objO15 == lo8Var) {
                        Integer numValueOf4 = Integer.valueOf(R.drawable.ic_swipe_up);
                        r67 r67Var3 = r67.V;
                        objO15 = qz8.l(new p67(numValueOf4, null, null, r67Var3, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_swipe_down), null, null, r67Var3, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_swipe_left), null, null, r67Var3, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_swipe_right), null, null, r67Var3, null, null, null, 502));
                        ra3Var13.k0(objO15);
                    }
                    List list3 = (List) objO15;
                    lu4 lu4VarC3 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                    int i9 = st6.a;
                    lu4 lu4VarE4 = nt6.e(lu4VarC3, 56.0f);
                    int i10 = ((xc3) oy4VarC3.getValue()).s;
                    ra4 ra4VarC3 = s7a.c(1, ra3Var13, false);
                    boolean zH12 = ra3Var13.h(qc3Var);
                    Object objO16 = ra3Var13.O();
                    if (zH12 || objO16 == lo8Var) {
                        objO16 = new p1(qc3Var, 15);
                        ra3Var13.k0(objO16);
                    }
                    gt9.b(lu4VarE4, list3, i10, ra4VarC3, false, false, false, (z83) objO16, ra3Var13, 0, 112);
                } else {
                    ra3Var13.U();
                }
                return mm7Var;
            default:
                ra3 ra3Var14 = (ra3) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var14.R(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    oy4 oy4VarC4 = a5a.c(qc3Var.i, ra3Var14);
                    Object objO17 = ra3Var14.O();
                    if (objO17 == lo8Var) {
                        r67 r67Var4 = r67.U;
                        objO17 = qz8.l(new p67(null, null, "1x", r67Var4, null, null, null, 499), new p67(null, null, "2x", r67Var4, null, null, null, 499), new p67(null, null, "3x", r67Var4, null, null, null, 499), new p67(null, null, "4x", r67Var4, null, null, null, 499));
                        ra3Var14.k0(objO17);
                    }
                    List list4 = (List) objO17;
                    lu4 lu4VarC4 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                    int i11 = st6.a;
                    lu4 lu4VarE5 = nt6.e(lu4VarC4, 56.0f);
                    int i12 = ((xc3) oy4VarC4.getValue()).t;
                    ra4 ra4VarC4 = s7a.c(1, ra3Var14, false);
                    boolean zH13 = ra3Var14.h(qc3Var);
                    Object objO18 = ra3Var14.O();
                    if (zH13 || objO18 == lo8Var) {
                        objO18 = new p1(qc3Var, 16);
                        ra3Var14.k0(objO18);
                    }
                    gt9.b(lu4VarE5, list4, i12, ra4VarC4, false, false, false, (z83) objO18, ra3Var14, 0, 112);
                } else {
                    ra3Var14.U();
                }
                return mm7Var;
        }
    }
}
