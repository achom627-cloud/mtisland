package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kq0 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x83 V;

    public /* synthetic */ kq0(int i, x83 x83Var) {
        this.U = i;
        this.V = x83Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        e04 e04Var = u64.M0;
        il3 il3Var = ej9.a;
        iu4 iu4Var = iu4.b;
        lr2 lr2Var = lr2.U;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.V;
        switch (i) {
            case 0:
                vn4 vn4Var = (vn4) obj;
                nn4 nn4Var = (nn4) obj2;
                in1 in1Var = (in1) obj3;
                vn4Var.getClass();
                nn4Var.getClass();
                rs1 rs1Var = (rs1) x83Var.c();
                float f = rs1Var.c;
                float f2 = rs1Var.d;
                int i2 = ln4.i(f);
                if (i2 < 0) {
                    i2 = 0;
                }
                int i3 = ln4.i(f2);
                if (i3 < 0) {
                    i3 = 0;
                }
                if (!((i2 >= 0) & (i3 >= 0))) {
                    xv3.a("width and height must be >= 0");
                }
                tl5 tl5VarE = nn4Var.e(jn1.h(i2, i2, i3, i3));
                long j = in1Var.a;
                return vn4Var.p0(in1.d(j) ? in1.h(j) : ln4.i(rs1Var.a + rs1Var.c), in1.c(j) ? in1.g(j) : ln4.i(rs1Var.b + f2), lr2Var, new n(22, tl5VarE, rs1Var));
            case 1:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = t86.a(100);
                        ra3Var.k0(objO);
                    }
                    lu4 lu4VarF = j33.f(ze9.m(iu4.b, 0.0f, 0.0f, 24.0f, 0.0f, 11));
                    boolean zF = ra3Var.f(x83Var);
                    Object objO2 = ra3Var.O();
                    if (zF || objO2 == lo8Var) {
                        objO2 = new s1(20, x83Var);
                        ra3Var.k0(objO2);
                    }
                    kk8.a(lu4VarF, R.drawable.ic_info, (x83) objO2, ra3Var, 0);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 2:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    lu4 lu4VarM = ze9.m(iu4.b, 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    boolean zF2 = ra3Var2.f(x83Var);
                    Object objO3 = ra3Var2.O();
                    if (zF2 || objO3 == lo8Var) {
                        objO3 = new s1(26, x83Var);
                        ra3Var2.k0(objO3);
                    }
                    kk8.a(lu4VarM, R.drawable.ic_info, (x83) objO3, ra3Var2, 6);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 3:
                lu4 lu4Var = (lu4) obj;
                ra3 ra3Var3 = (ra3) obj2;
                ((Integer) obj3).getClass();
                lu4Var.getClass();
                ra3Var3.a0(-1546153037);
                Object objO4 = ra3Var3.O();
                if (objO4 == lo8Var) {
                    objO4 = a5a.k(Boolean.FALSE);
                    ra3Var3.k0(objO4);
                }
                oy4 oy4Var = (oy4) objO4;
                float fFloatValue = ((Number) wj.b(((Boolean) oy4Var.getValue()).booleanValue() ? 1.09f : 1.0f, x79.m(((Boolean) oy4Var.getValue()).booleanValue()), "pressScale", ra3Var3, 3072, 20).getValue()).floatValue();
                lu4 lu4VarB = g0a.b(lu4Var, fFloatValue, fFloatValue);
                boolean zF3 = ra3Var3.f(x83Var);
                Object objO5 = ra3Var3.O();
                if (zF3 || objO5 == lo8Var) {
                    objO5 = new s61(10, x83Var, oy4Var);
                    ra3Var3.k0(objO5);
                }
                lu4 lu4VarC = lu4VarB.c(new vk1(new vl0(1, (z83) objO5)));
                ra3Var3.p(false);
                return lu4VarC;
            case 4:
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    String strC = p6a.c(R.string.events_reset, ra3Var4);
                    lu4 lu4VarM2 = ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11);
                    boolean zF4 = ra3Var4.f(strC);
                    Object objO6 = ra3Var4.O();
                    Object obj4 = objO6;
                    if (zF4 || objO6 == lo8Var) {
                        m5 m5Var = new m5(strC, 14);
                        ra3Var4.k0(m5Var);
                        obj4 = m5Var;
                    }
                    lu4 lu4VarB2 = pk6.b(lu4VarM2, false, (z83) obj4);
                    boolean zF5 = ra3Var4.f(x83Var);
                    Object objO7 = ra3Var4.O();
                    Object obj5 = objO7;
                    if (zF5 || objO7 == lo8Var) {
                        xs1 xs1Var = new xs1(10, x83Var);
                        ra3Var4.k0(xs1Var);
                        obj5 = xs1Var;
                    }
                    cl8.b(lu4VarB2, (x83) obj5, ra3Var4, 0);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 5:
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    lu4 lu4VarE = ln8.e(ze9.k(nt6.e(iu4Var, st6.h), 16.0f, 0.0f, 2), t86.a(100));
                    i07 i07Var = jn4.a;
                    lu4 lu4VarK = ze9.k(u58.b(r48.d(lu4VarE, ((hn4) ra3Var5.j(i07Var)).a.l, il3Var), false, null, null, this.V, 15), 16.0f, 0.0f, 2);
                    sn4 sn4VarD = o70.d(ro3.Z, false);
                    int iHashCode = Long.hashCode(ra3Var5.T);
                    qk5 qk5VarL = ra3Var5.l();
                    lu4 lu4VarD = x29.d(ra3Var5, lu4VarK);
                    qk1.h.getClass();
                    ra3Var5.e0();
                    if (ra3Var5.S) {
                        ra3Var5.k(e04Var);
                    } else {
                        ra3Var5.n0();
                    }
                    t58.e(m7a.a0, ra3Var5, sn4VarD);
                    t58.e(m7a.Z, ra3Var5, qk5VarL);
                    t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode));
                    t58.d(ra3Var5);
                    t58.e(m7a.Y, ra3Var5, lu4VarD);
                    nc7.b(p6a.c(R.string.gesture_test_gesture, ra3Var5), null, ((hn4) ra3Var5.j(i07Var)).a.m, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var5.j(i07Var)).b.m, ra3Var5, 0, 0, 131066);
                    ra3Var5.p(true);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 6:
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var6.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    lu4 lu4VarK2 = ze9.k(nt6.p(ln8.e(nt6.r(ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11)), t86.a(100)), 2), 8.0f, 0.0f, 2);
                    boolean zF6 = ra3Var6.f(x83Var);
                    Object objO8 = ra3Var6.O();
                    if (zF6 || objO8 == lo8Var) {
                        objO8 = new f55(12, x83Var);
                        ra3Var6.k0(objO8);
                    }
                    lu4 lu4VarC2 = w2a.c(lu4VarK2, (x83) objO8, ra3Var6);
                    String strC2 = p6a.c(R.string.warning_theme_not_active, ra3Var6);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strC2, lu4VarC2, ((hn4) ra3Var6.j(i07Var2)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var6.j(i07Var2)).b.h, ra3Var6, 0, 0, 131064);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
            case 7:
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var7.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    lu4 lu4VarE2 = ln8.e(ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11), t86.a(100));
                    boolean zF7 = ra3Var7.f(x83Var);
                    Object objO9 = ra3Var7.O();
                    if (zF7 || objO9 == lo8Var) {
                        objO9 = new f55(17, x83Var);
                        ra3Var7.k0(objO9);
                    }
                    lu4 lu4VarK3 = ze9.k(w2a.c(lu4VarE2, (x83) objO9, ra3Var7), 8.0f, 0.0f, 2);
                    String strC3 = p6a.c(R.string.edit_screen_btn_reset, ra3Var7);
                    i07 i07Var3 = jn4.a;
                    nc7.b(strC3, lu4VarK3, ((hn4) ra3Var7.j(i07Var3)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var7.j(i07Var3)).b.h, ra3Var7, 0, 0, 131064);
                } else {
                    ra3Var7.U();
                }
                return mm7Var;
            case 8:
                ra3 ra3Var8 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var8.R(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    String strC4 = p6a.c(R.string.player_shuffle_design_undo, ra3Var8);
                    float f3 = ((ch2) x19.e(new ch2(22.0f), new ch2(30.0f))).U;
                    boolean zBooleanValue = ((Boolean) ra3Var8.j(xq7.g)).booleanValue();
                    i07 i07Var4 = jn4.a;
                    fg1 fg1Var = ((hn4) ra3Var8.j(i07Var4)).a;
                    long j2 = zBooleanValue ? fg1Var.H : fg1Var.u;
                    long j3 = zBooleanValue ? fg1Var.a : fg1Var.e;
                    long j4 = zBooleanValue ? fg1Var.q : fg1Var.v;
                    long j5 = j2;
                    lu4 lu4VarM3 = ze9.m(u58.b(r48.d(ln8.e(nt6.e(iu4Var, 44.0f), t86.b(22.0f)), j2, il3Var), false, null, new y76(0), this.V, 11), 6.0f, 0.0f, 22.0f, 0.0f, 10);
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var8, 48);
                    int iHashCode2 = Long.hashCode(ra3Var8.T);
                    qk5 qk5VarL2 = ra3Var8.l();
                    lu4 lu4VarD2 = x29.d(ra3Var8, lu4VarM3);
                    qk1.h.getClass();
                    ra3Var8.e0();
                    if (ra3Var8.S) {
                        ra3Var8.k(e04Var);
                    } else {
                        ra3Var8.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var8, f96VarA);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var8, qk5VarL2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var8, numValueOf);
                    t58.d(ra3Var8);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var8, lu4VarD2);
                    lu4 lu4VarD3 = r48.d(nt6.k(iu4Var, f3, 32.0f), j3, t86.c(16.0f, 6.0f, 6.0f, 16.0f));
                    sn4 sn4VarD2 = o70.d(ro3.Z, false);
                    long j6 = j4;
                    int iHashCode3 = Long.hashCode(ra3Var8.T);
                    qk5 qk5VarL3 = ra3Var8.l();
                    lu4 lu4VarD4 = x29.d(ra3Var8, lu4VarD3);
                    ra3Var8.e0();
                    if (ra3Var8.S) {
                        ra3Var8.k(e04Var);
                    } else {
                        ra3Var8.n0();
                    }
                    t58.e(xj1Var, ra3Var8, sn4VarD2);
                    t58.e(xj1Var2, ra3Var8, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var8, xj1Var3, ra3Var8);
                    t58.e(xj1Var4, ra3Var8, lu4VarD4);
                    uq3.a(no8.e(R.drawable.ic_reset_brightness, ra3Var8, 6), null, nt6.i(iu4Var, 18.0f), j5, ra3Var8, 432, 0);
                    ra3Var8.p(true);
                    h5a.b(ra3Var8, nt6.n(iu4Var, 12.0f));
                    nc7.b(strC4, null, j6, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var8.j(i07Var4)).b.m, ra3Var8, 0, 0, 131066);
                    ra3Var8.p(true);
                } else {
                    ra3Var8.U();
                }
                return mm7Var;
            case 9:
                ra3 ra3Var9 = (ra3) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var9.R(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    lu4 lu4VarP = nt6.p(ln8.e(nt6.r(ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11)), t86.a(100)), 2);
                    boolean zF8 = ra3Var9.f(x83Var);
                    Object objO10 = ra3Var9.O();
                    if (zF8 || objO10 == lo8Var) {
                        objO10 = new f55(20, x83Var);
                        ra3Var9.k0(objO10);
                    }
                    lu4 lu4VarK4 = ze9.k(w2a.c(lu4VarP, (x83) objO10, ra3Var9), 8.0f, 0.0f, 2);
                    String strC5 = p6a.c(R.string.edit_screen_btn_reset, ra3Var9);
                    i07 i07Var5 = jn4.a;
                    nc7.b(strC5, lu4VarK4, ((hn4) ra3Var9.j(i07Var5)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var9.j(i07Var5)).b.h, ra3Var9, 0, 0, 131064);
                } else {
                    ra3Var9.U();
                }
                return mm7Var;
            case 10:
                ra3 ra3Var10 = (ra3) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var10.R(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    zg5 zg5VarB = r89.b(R.drawable.ic_error, ra3Var10, 0);
                    lu4 lu4VarP2 = nt6.p(ln8.e(ze9.m(iu4.b, 0.0f, 0.0f, 24.0f, 0.0f, 11), t86.a), 2);
                    boolean zF9 = ra3Var10.f(x83Var);
                    Object objO11 = ra3Var10.O();
                    if (zF9 || objO11 == lo8Var) {
                        objO11 = new f55(21, x83Var);
                        ra3Var10.k0(objO11);
                    }
                    uq3.b(zg5VarB, "error", u58.b(lu4VarP2, false, null, null, (x83) objO11, 15), ((hn4) ra3Var10.j(jn4.a)).a.w, ra3Var10, 56, 0);
                } else {
                    ra3Var10.U();
                }
                return mm7Var;
            case 11:
                vn4 vn4Var2 = (vn4) obj;
                nn4 nn4Var2 = (nn4) obj2;
                vn4Var2.getClass();
                nn4Var2.getClass();
                int i4 = ln4.i(((rs1) x83Var.c()).c);
                if (i4 < 0) {
                    i4 = 0;
                }
                if (((i4 >= 0 ? (char) 1 : (char) 0) & (i4 >= 0 ? (char) 1 : (char) 0)) == 0) {
                    xv3.a("width and height must be >= 0");
                }
                return vn4Var2.p0(i4, i4, lr2Var, new d0(nn4Var2.e(jn1.h(i4, i4, i4, i4)), 18));
            case 12:
                ra3 ra3Var11 = (ra3) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var11.R(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    lu4 lu4VarN = x79.n(ze9.m(iu4.b, 0.0f, 0.0f, 14.0f, 0.0f, 11));
                    Integer numValueOf2 = Integer.valueOf(R.drawable.ic_reset_brightness);
                    i07 i07Var6 = jn4.a;
                    long j7 = ((hn4) ra3Var11.j(i07Var6)).a.j;
                    long j8 = ((hn4) ra3Var11.j(i07Var6)).a.k;
                    s86 s86VarA = t86.a(100);
                    boolean zF10 = ra3Var11.f(x83Var);
                    Object objO12 = ra3Var11.O();
                    if (zF10 || objO12 == lo8Var) {
                        objO12 = new v07(0, x83Var);
                        ra3Var11.k0(objO12);
                    }
                    z5a.b(lu4VarN, numValueOf2, R.string.status_bar_hiding_reset, j7, j8, s86VarA, (x83) objO12, ra3Var11, 0);
                } else {
                    ra3Var11.U();
                }
                return mm7Var;
            case 13:
                ra3 ra3Var12 = (ra3) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var12.R(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    lu4 lu4VarM4 = ze9.m(x79.n(iu4Var), 0.0f, 0.0f, 16.0f, 0.0f, 11);
                    Integer numValueOf3 = Integer.valueOf(R.drawable.ic_eye);
                    i07 i07Var7 = jn4.a;
                    long j9 = ((hn4) ra3Var12.j(i07Var7)).a.j;
                    long j10 = ((hn4) ra3Var12.j(i07Var7)).a.k;
                    s86 s86VarA2 = t86.a(100);
                    boolean zF11 = ra3Var12.f(x83Var);
                    Object objO13 = ra3Var12.O();
                    if (zF11 || objO13 == lo8Var) {
                        objO13 = new v07(5, x83Var);
                        ra3Var12.k0(objO13);
                    }
                    z5a.b(lu4VarM4, numValueOf3, R.string.gesture_test_gesture, j9, j10, s86VarA2, (x83) objO13, ra3Var12, 0);
                } else {
                    ra3Var12.U();
                }
                return mm7Var;
            case 14:
                vn4 vn4Var3 = (vn4) obj;
                nn4 nn4Var3 = (nn4) obj2;
                in1 in1Var2 = (in1) obj3;
                float f4 = ((ch2) x83Var.c()).U;
                tl5 tl5VarE2 = nn4Var3.e(in1.a(in1Var2.a, 0, 0, jn1.f(ch2.b(f4, Float.NaN) ? 0 : vn4Var3.W(f4), in1Var2.a), 0, 11));
                return vn4Var3.p0(tl5VarE2.U, tl5VarE2.V, lr2Var, new d0(tl5VarE2, 23));
            default:
                ra3 ra3Var13 = (ra3) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var13.R(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    lu4 lu4VarP3 = nt6.p(ln8.e(nt6.r(ze9.m(iu4.b, 0.0f, 0.0f, 0.0f, 0.0f, 11)), t86.a(100)), 2);
                    boolean zF12 = ra3Var13.f(x83Var);
                    Object objO14 = ra3Var13.O();
                    if (zF12 || objO14 == lo8Var) {
                        objO14 = new v07(7, x83Var);
                        ra3Var13.k0(objO14);
                    }
                    lu4 lu4VarK5 = ze9.k(w2a.c(lu4VarP3, (x83) objO14, ra3Var13), 8.0f, 0.0f, 2);
                    String strC6 = p6a.c(R.string.dialog_guide_title, ra3Var13);
                    i07 i07Var8 = jn4.a;
                    nc7.b(strC6, lu4VarK5, ((hn4) ra3Var13.j(i07Var8)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var13.j(i07Var8)).b.h, ra3Var13, 0, 0, 131064);
                } else {
                    ra3Var13.U();
                }
                return mm7Var;
        }
    }
}
