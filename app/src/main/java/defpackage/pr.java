package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pr implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ xc3 V;
    public final /* synthetic */ qc3 W;

    public /* synthetic */ pr(xc3 xc3Var, qc3 qc3Var, int i) {
        this.U = i;
        this.V = xc3Var;
        this.W = qc3Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i;
        int i2 = this.U;
        final int i3 = 8;
        e04 e04Var = u64.M0;
        js jsVar = i18.c;
        final int i4 = 4;
        final int i5 = 2;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        qc3 qc3Var = this.W;
        xc3 xc3Var = this.V;
        final int i6 = 1;
        final int i7 = 0;
        switch (i2) {
            case 0:
                rr rrVar = xc3Var.w;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                    hh1 hh1VarA = gh1.a(jsVar, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, hh1VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
                    boolean z = rrVar != rr.W;
                    boolean zH = ra3Var.h(qc3Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new qr(qc3Var, 0);
                        ra3Var.k0(objO);
                    }
                    wf7.a(lu4VarM, R.string.app_search_style_title, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var, 0, 24);
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        Integer numValueOf = Integer.valueOf(R.drawable.ic_app_search_default);
                        Integer numValueOf2 = Integer.valueOf(R.string.app_search_style_default);
                        r67 r67Var = r67.U;
                        objO2 = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_app_search_large), Integer.valueOf(R.string.app_search_style_large), null, r67Var, null, null, null, 500));
                        ra3Var.k0(objO2);
                    }
                    List list = (List) objO2;
                    lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                    int i8 = st6.a;
                    lu4 lu4VarE = nt6.e(lu4VarC2, 56.0f);
                    int iOrdinal = rrVar.ordinal();
                    ra4 ra4VarC = s7a.c(1, ra3Var, false);
                    boolean zH2 = ra3Var.h(qc3Var);
                    Object objO3 = ra3Var.O();
                    if (zH2 || objO3 == lo8Var) {
                        objO3 = new p1(qc3Var, 1);
                        ra3Var.k0(objO3);
                    }
                    gt9.b(lu4VarE, list, iOrdinal, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
                    ra3Var.p(true);
                } else {
                    ra3Var.U();
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    lu4 lu4VarC3 = nt6.c(iu4.b, 1.0f);
                    hh1 hh1VarA2 = gh1.a(jsVar, ro3.h0, ra3Var2, 0);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC3);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, hh1VarA2);
                    t58.e(m7a.Z, ra3Var2, qk5VarL2);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD2);
                    o58.a(ih1.a, xc3Var.w == rr.X, null, i29.c(592188713, new pr(xc3Var, qc3Var, i5), ra3Var2), ra3Var2, 3078);
                    ra3Var2.p(true);
                } else {
                    ra3Var2.U();
                }
                break;
            case 2:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    long j = xc3Var.x;
                    long j2 = j == 0 ? 2L : j;
                    boolean z2 = j2 != 2;
                    boolean zH3 = ra3Var3.h(qc3Var);
                    Object objO4 = ra3Var3.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new p1(qc3Var, 2);
                        ra3Var3.k0(objO4);
                    }
                    h1a.c(j2, z2, 0L, (z83) objO4, ra3Var3, 6, 8);
                } else {
                    ra3Var3.U();
                }
                break;
            case 3:
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    Object objO5 = ra3Var4.O();
                    Object obj4 = objO5;
                    if (objO5 == lo8Var) {
                        ft2<pv4> ft2Var = pv4.d0;
                        ArrayList arrayList = new ArrayList(ye1.r(ft2Var, 10));
                        for (pv4 pv4Var : ft2Var) {
                            arrayList.add(new p67(Integer.valueOf(pv4Var.V), Integer.valueOf(pv4Var.W), null, r67.U, null, Integer.valueOf(pv4Var.X), null, 468));
                        }
                        ra3Var4.k0(arrayList);
                        obj4 = arrayList;
                    }
                    List list2 = (List) obj4;
                    lu4 lu4VarC4 = nt6.c(ze9.l(iu4.b, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                    int i9 = st6.a;
                    lu4 lu4VarE2 = nt6.e(lu4VarC4, 72.0f);
                    int iOrdinal2 = xc3Var.v.ordinal();
                    ra4 ra4VarC2 = s7a.c(0, ra3Var4, true);
                    boolean zH4 = ra3Var4.h(qc3Var);
                    Object objO6 = ra3Var4.O();
                    if (zH4 || objO6 == lo8Var) {
                        objO6 = new p1(qc3Var, 11);
                        ra3Var4.k0(objO6);
                    }
                    gt9.b(lu4VarE2, list2, iOrdinal2, ra4VarC2, false, false, false, (z83) objO6, ra3Var4, 0, 112);
                } else {
                    ra3Var4.U();
                }
                break;
            case 4:
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    long j3 = xc3Var.z;
                    boolean z3 = j3 != 0;
                    boolean zH5 = ra3Var5.h(qc3Var);
                    Object objO7 = ra3Var5.O();
                    if (zH5 || objO7 == lo8Var) {
                        objO7 = new p1(qc3Var, 12);
                        ra3Var5.k0(objO7);
                    }
                    h1a.c(j3, z3, 0L, (z83) objO7, ra3Var5, 3078, 0);
                } else {
                    ra3Var5.U();
                }
                break;
            case 5:
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    Context context = (Context) ra3Var6.j(id.b);
                    Object objO8 = ra3Var6.O();
                    if (objO8 == lo8Var) {
                        objO8 = new i35(14);
                        ra3Var6.k0(objO8);
                    }
                    z83 z83Var = (z83) objO8;
                    Object objO9 = ra3Var6.O();
                    if (objO9 == lo8Var) {
                        objO9 = new i35(8);
                        ra3Var6.k0(objO9);
                    }
                    kl0 kl0VarD = s49.d("android.permission.RECORD_AUDIO", z83Var, (z83) objO9, ra3Var6, 438);
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarC5 = nt6.c(iu4Var2, 1.0f);
                    hh1 hh1VarA3 = gh1.a(jsVar, ro3.h0, ra3Var6, 0);
                    int iHashCode3 = Long.hashCode(ra3Var6.T);
                    qk5 qk5VarL3 = ra3Var6.l();
                    lu4 lu4VarD3 = x29.d(ra3Var6, lu4VarC5);
                    qk1.h.getClass();
                    ra3Var6.e0();
                    if (ra3Var6.S) {
                        ra3Var6.k(e04Var);
                    } else {
                        ra3Var6.n0();
                    }
                    t58.e(m7a.a0, ra3Var6, hh1VarA3);
                    t58.e(m7a.Z, ra3Var6, qk5VarL3);
                    t58.e(m7a.b0, ra3Var6, Integer.valueOf(iHashCode3));
                    t58.d(ra3Var6);
                    t58.e(m7a.Y, ra3Var6, lu4VarD3);
                    lu4 lu4VarM2 = ze9.m(iu4Var2, 0.0f, 22.0f, 0.0f, 0.0f, 13);
                    a55 a55Var = xc3Var.y;
                    a55 a55Var2 = a55.WRITE;
                    boolean z4 = a55Var != a55Var2;
                    boolean zH6 = ra3Var6.h(qc3Var);
                    Object objO10 = ra3Var6.O();
                    if (zH6 || objO10 == lo8Var) {
                        objO10 = new qr(qc3Var, 9);
                        ra3Var6.k0(objO10);
                    }
                    wf7.a(lu4VarM2, R.string.capsule_notes_action_title, hi0.q(z4, R.string.edit_screen_btn_reset, (x83) objO10, false), null, null, ra3Var6, 0, 24);
                    Object objO11 = ra3Var6.O();
                    Object obj5 = objO11;
                    if (objO11 == lo8Var) {
                        ft2<a55> ft2Var2 = a55.b0;
                        ArrayList arrayList2 = new ArrayList(ye1.r(ft2Var2, 10));
                        for (a55 a55Var3 : ft2Var2) {
                            arrayList2.add(new p67(Integer.valueOf(a55Var3.V), Integer.valueOf(a55Var3.W), null, r67.U, null, null, null, 500));
                        }
                        ra3Var6.k0(arrayList2);
                        obj5 = arrayList2;
                    }
                    List list3 = (List) obj5;
                    lu4 lu4VarC6 = nt6.c(ze9.l(iu4Var2, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                    int i10 = st6.a;
                    lu4 lu4VarE3 = nt6.e(lu4VarC6, 72.0f);
                    int iOrdinal3 = a55Var.ordinal();
                    ra4 ra4VarC3 = s7a.c(0, ra3Var6, true);
                    boolean zH7 = ra3Var6.h(qc3Var) | ra3Var6.f(kl0VarD) | ra3Var6.h(context);
                    Object objO12 = ra3Var6.O();
                    if (zH7 || objO12 == lo8Var) {
                        objO12 = new u45(1, qc3Var, kl0VarD, context);
                        ra3Var6.k0(objO12);
                    }
                    gt9.b(lu4VarE3, list3, iOrdinal3, ra4VarC3, false, false, false, (z83) objO12, ra3Var6, 0, 112);
                    a55 a55Var4 = xc3Var.y;
                    Object objO13 = ra3Var6.O();
                    if (objO13 == lo8Var) {
                        objO13 = new i35(9);
                        ra3Var6.k0(objO13);
                    }
                    ln4.b(a55Var4, null, (z83) objO13, null, "notesActionHint", null, l29.a, ra3Var6, 1597824, 42);
                    o58.a(ih1.a, a55Var == a55Var2, null, i29.c(-949924536, new pr(xc3Var, qc3Var, 4), ra3Var6), ra3Var6, 3078);
                    ra3Var6.p(true);
                } else {
                    ra3Var6.U();
                }
                break;
            case 6:
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var7.R(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    dt7 dt7Var = (dt7) ra3Var7.j(xq7.f);
                    int i11 = xc3Var.p;
                    boolean zH8 = ra3Var7.h(dt7Var) | ra3Var7.h(qc3Var);
                    Object objO14 = ra3Var7.O();
                    if (zH8 || objO14 == lo8Var) {
                        objO14 = new ry5(dt7Var, qc3Var, 0);
                        ra3Var7.k0(objO14);
                    }
                    z83 z83Var2 = (z83) objO14;
                    boolean zH9 = ra3Var7.h(dt7Var) | ra3Var7.h(qc3Var);
                    Object objO15 = ra3Var7.O();
                    if (zH9 || objO15 == lo8Var) {
                        objO15 = new ga5(4, dt7Var, qc3Var);
                        ra3Var7.k0(objO15);
                    }
                    y0a.a(R.string.gesture_qr_code_size, 2, i11, 2, 4, z83Var2, (x83) objO15, ra3Var7, 221574);
                } else {
                    ra3Var7.U();
                }
                break;
            default:
                ra3 ra3Var8 = (ra3) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var8.R(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    Object objO16 = ra3Var8.O();
                    if (objO16 == lo8Var) {
                        final p1 p1Var = new p1(qc3Var, 17);
                        k04 k04Var = new k04(Integer.valueOf(R.drawable.ic_network), null, R.string.gesture_setting_type_network, null, null, null, false, false, null, null, new x83() { // from class: ae2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i12 = i7;
                                mm7 mm7Var2 = mm7.a;
                                p1 p1Var2 = p1Var;
                                switch (i12) {
                                    case 0:
                                        p1Var2.n(0);
                                        break;
                                    case 1:
                                        p1Var2.n(1);
                                        break;
                                    case 2:
                                        p1Var2.n(2);
                                        break;
                                    case 3:
                                        p1Var2.n(3);
                                        break;
                                    case 4:
                                        p1Var2.n(4);
                                        break;
                                    case 5:
                                        p1Var2.n(5);
                                        break;
                                    case 6:
                                        p1Var2.n(6);
                                        break;
                                    case 7:
                                        p1Var2.n(8);
                                        break;
                                    default:
                                        p1Var2.n(7);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        k04 k04Var2 = new k04(Integer.valueOf(R.drawable.ic_wifi), null, R.string.gesture_setting_type_wifi, null, null, null, false, false, null, null, new x83() { // from class: ae2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i12 = i6;
                                mm7 mm7Var2 = mm7.a;
                                p1 p1Var2 = p1Var;
                                switch (i12) {
                                    case 0:
                                        p1Var2.n(0);
                                        break;
                                    case 1:
                                        p1Var2.n(1);
                                        break;
                                    case 2:
                                        p1Var2.n(2);
                                        break;
                                    case 3:
                                        p1Var2.n(3);
                                        break;
                                    case 4:
                                        p1Var2.n(4);
                                        break;
                                    case 5:
                                        p1Var2.n(5);
                                        break;
                                    case 6:
                                        p1Var2.n(6);
                                        break;
                                    case 7:
                                        p1Var2.n(8);
                                        break;
                                    default:
                                        p1Var2.n(7);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        k04 k04Var3 = new k04(Integer.valueOf(R.drawable.ic_bluetooth), null, R.string.gesture_setting_type_bluetooth, null, null, null, false, false, null, null, new x83() { // from class: ae2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i12 = i5;
                                mm7 mm7Var2 = mm7.a;
                                p1 p1Var2 = p1Var;
                                switch (i12) {
                                    case 0:
                                        p1Var2.n(0);
                                        break;
                                    case 1:
                                        p1Var2.n(1);
                                        break;
                                    case 2:
                                        p1Var2.n(2);
                                        break;
                                    case 3:
                                        p1Var2.n(3);
                                        break;
                                    case 4:
                                        p1Var2.n(4);
                                        break;
                                    case 5:
                                        p1Var2.n(5);
                                        break;
                                    case 6:
                                        p1Var2.n(6);
                                        break;
                                    case 7:
                                        p1Var2.n(8);
                                        break;
                                    default:
                                        p1Var2.n(7);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        final int i12 = 3;
                        k04 k04Var4 = new k04(Integer.valueOf(R.drawable.ic_volume), null, R.string.gesture_setting_type_volume, null, null, null, false, false, null, null, new x83() { // from class: ae2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i13 = i12;
                                mm7 mm7Var2 = mm7.a;
                                p1 p1Var2 = p1Var;
                                switch (i13) {
                                    case 0:
                                        p1Var2.n(0);
                                        break;
                                    case 1:
                                        p1Var2.n(1);
                                        break;
                                    case 2:
                                        p1Var2.n(2);
                                        break;
                                    case 3:
                                        p1Var2.n(3);
                                        break;
                                    case 4:
                                        p1Var2.n(4);
                                        break;
                                    case 5:
                                        p1Var2.n(5);
                                        break;
                                    case 6:
                                        p1Var2.n(6);
                                        break;
                                    case 7:
                                        p1Var2.n(8);
                                        break;
                                    default:
                                        p1Var2.n(7);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        k04 k04Var5 = new k04(Integer.valueOf(R.drawable.ic_location), null, R.string.gesture_setting_type_location, null, null, null, false, false, null, null, new x83() { // from class: ae2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i13 = i4;
                                mm7 mm7Var2 = mm7.a;
                                p1 p1Var2 = p1Var;
                                switch (i13) {
                                    case 0:
                                        p1Var2.n(0);
                                        break;
                                    case 1:
                                        p1Var2.n(1);
                                        break;
                                    case 2:
                                        p1Var2.n(2);
                                        break;
                                    case 3:
                                        p1Var2.n(3);
                                        break;
                                    case 4:
                                        p1Var2.n(4);
                                        break;
                                    case 5:
                                        p1Var2.n(5);
                                        break;
                                    case 6:
                                        p1Var2.n(6);
                                        break;
                                    case 7:
                                        p1Var2.n(8);
                                        break;
                                    default:
                                        p1Var2.n(7);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        final int i13 = 5;
                        k04 k04Var6 = new k04(Integer.valueOf(R.drawable.ic_battery_outline_100), null, R.string.gesture_setting_type_battery, null, null, null, false, false, null, null, new x83() { // from class: ae2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i14 = i13;
                                mm7 mm7Var2 = mm7.a;
                                p1 p1Var2 = p1Var;
                                switch (i14) {
                                    case 0:
                                        p1Var2.n(0);
                                        break;
                                    case 1:
                                        p1Var2.n(1);
                                        break;
                                    case 2:
                                        p1Var2.n(2);
                                        break;
                                    case 3:
                                        p1Var2.n(3);
                                        break;
                                    case 4:
                                        p1Var2.n(4);
                                        break;
                                    case 5:
                                        p1Var2.n(5);
                                        break;
                                    case 6:
                                        p1Var2.n(6);
                                        break;
                                    case 7:
                                        p1Var2.n(8);
                                        break;
                                    default:
                                        p1Var2.n(7);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        final int i14 = 6;
                        k04 k04Var7 = new k04(Integer.valueOf(R.drawable.ic_brightness_medium), null, R.string.gesture_setting_type_display, null, null, null, false, false, null, null, new x83() { // from class: ae2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i15 = i14;
                                mm7 mm7Var2 = mm7.a;
                                p1 p1Var2 = p1Var;
                                switch (i15) {
                                    case 0:
                                        p1Var2.n(0);
                                        break;
                                    case 1:
                                        p1Var2.n(1);
                                        break;
                                    case 2:
                                        p1Var2.n(2);
                                        break;
                                    case 3:
                                        p1Var2.n(3);
                                        break;
                                    case 4:
                                        p1Var2.n(4);
                                        break;
                                    case 5:
                                        p1Var2.n(5);
                                        break;
                                    case 6:
                                        p1Var2.n(6);
                                        break;
                                    case 7:
                                        p1Var2.n(8);
                                        break;
                                    default:
                                        p1Var2.n(7);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        final int i15 = 7;
                        n04 n04Var = new n04(R.string.gesture_settings_type, qz8.l(k04Var, k04Var2, k04Var3, k04Var4, k04Var5, k04Var6, k04Var7, new k04(Integer.valueOf(R.drawable.ic_policy), null, R.string.gesture_setting_type_security, null, null, null, false, false, null, null, new x83() { // from class: ae2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i16 = i15;
                                mm7 mm7Var2 = mm7.a;
                                p1 p1Var2 = p1Var;
                                switch (i16) {
                                    case 0:
                                        p1Var2.n(0);
                                        break;
                                    case 1:
                                        p1Var2.n(1);
                                        break;
                                    case 2:
                                        p1Var2.n(2);
                                        break;
                                    case 3:
                                        p1Var2.n(3);
                                        break;
                                    case 4:
                                        p1Var2.n(4);
                                        break;
                                    case 5:
                                        p1Var2.n(5);
                                        break;
                                    case 6:
                                        p1Var2.n(6);
                                        break;
                                    case 7:
                                        p1Var2.n(8);
                                        break;
                                    default:
                                        p1Var2.n(7);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085), new k04(Integer.valueOf(R.drawable.ic_info), null, R.string.gesture_setting_type_device_info, null, null, null, false, false, null, null, new x83() { // from class: ae2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i16 = i3;
                                mm7 mm7Var2 = mm7.a;
                                p1 p1Var2 = p1Var;
                                switch (i16) {
                                    case 0:
                                        p1Var2.n(0);
                                        break;
                                    case 1:
                                        p1Var2.n(1);
                                        break;
                                    case 2:
                                        p1Var2.n(2);
                                        break;
                                    case 3:
                                        p1Var2.n(3);
                                        break;
                                    case 4:
                                        p1Var2.n(4);
                                        break;
                                    case 5:
                                        p1Var2.n(5);
                                        break;
                                    case 6:
                                        p1Var2.n(6);
                                        break;
                                    case 7:
                                        p1Var2.n(8);
                                        break;
                                    default:
                                        p1Var2.n(7);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085)), kr2.U);
                        ra3Var8.k0(n04Var);
                        objO16 = n04Var;
                    }
                    n04 n04Var2 = (n04) objO16;
                    int i16 = xc3Var.r;
                    boolean zD = ra3Var8.d(i16);
                    Object objO17 = ra3Var8.O();
                    if (zD || objO17 == lo8Var) {
                        switch (i16) {
                            case 1:
                                i = R.string.gesture_setting_type_wifi;
                                break;
                            case 2:
                                i = R.string.gesture_setting_type_bluetooth;
                                break;
                            case 3:
                                i = R.string.gesture_setting_type_volume;
                                break;
                            case 4:
                                i = R.string.gesture_setting_type_location;
                                break;
                            case 5:
                                i = R.string.gesture_setting_type_battery;
                                break;
                            case 6:
                                i = R.string.gesture_setting_type_display;
                                break;
                            case 7:
                                i = R.string.gesture_setting_type_device_info;
                                break;
                            case 8:
                                i = R.string.gesture_setting_type_security;
                                break;
                            default:
                                i = R.string.gesture_setting_type_network;
                                break;
                        }
                        objO17 = Integer.valueOf(i);
                        ra3Var8.k0(objO17);
                    }
                    int iIntValue9 = ((Number) objO17).intValue();
                    boolean zD2 = ra3Var8.d(i16);
                    Object objO18 = ra3Var8.O();
                    if (zD2 || objO18 == lo8Var) {
                        pd4 pd4VarG = qz8.g();
                        pd4VarG.add(new rm7(R.string.gesture_settings_type, -1, n04Var2, 0, xc3Var.r, iIntValue9));
                        objO18 = qz8.f(pd4VarG);
                        ra3Var8.k0(objO18);
                    }
                    List list4 = (List) objO18;
                    boolean zH10 = ra3Var8.h(qc3Var);
                    Object objO19 = ra3Var8.O();
                    if (zH10 || objO19 == lo8Var) {
                        objO19 = new qr(qc3Var, 11);
                        ra3Var8.k0(objO19);
                    }
                    k58.e(R.string.gesture_system_settings_single_line, (x83) objO19, list4, ra3Var8, 0);
                } else {
                    ra3Var8.U();
                }
                break;
        }
        return mm7Var;
    }
}
