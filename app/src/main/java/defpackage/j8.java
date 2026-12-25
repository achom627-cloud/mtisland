package defpackage;

import android.os.Build;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j8 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ j8(os6 os6Var, x83 x83Var, boolean z, int i) {
        this.U = 10;
        this.W = os6Var;
        this.X = x83Var;
        this.V = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        boolean z;
        int i = this.U;
        lo8 lo8Var = wk1.a;
        boolean z2 = this.V;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        Object obj4 = this.W;
        switch (i) {
            case 0:
                l8 l8Var = (l8) obj4;
                oy4 oy4Var = (oy4) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    boolean z3 = ((y31) oy4Var.getValue()).a.w0;
                    boolean z4 = z3 ? true : z2;
                    boolean zH = ra3Var.h(l8Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new h8(l8Var, 0);
                        ra3Var.k0(objO);
                    }
                    v1a.a(R.string.use_custom_settings, z4, z3, (z83) objO, ra3Var, 0);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                o58.k((dp5) obj4, z2, (x83) obj3, (ra3) obj, hv9.j(55));
                break;
            case 2:
                qz6 qz6Var = (qz6) obj4;
                xr1 xr1Var = (xr1) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    lu4 lu4VarE = iu4.b;
                    if (z2) {
                        ra3Var2.a0(219776617);
                        z = false;
                    } else {
                        z = false;
                        ra3Var2.a0(219777376);
                        lu4VarE = x79.e(lu4VarE, 22.0f, 0.0f, 0.0f, ra3Var2, 14);
                    }
                    ra3Var2.p(z);
                    z20 z20Var = ro3.i0;
                    boolean zF = ra3Var2.f(qz6Var) | ra3Var2.h(xr1Var);
                    Object objO2 = ra3Var2.O();
                    if (zF || objO2 == lo8Var) {
                        objO2 = new s61(8, qz6Var, xr1Var);
                        ra3Var2.k0(objO2);
                    }
                    s8a.a(lu4VarE, null, null, null, z20Var, null, false, null, (z83) objO2, ra3Var2, 196608, 478);
                }
                break;
            case 3:
                q05 q05Var = (q05) obj4;
                zo2 zo2Var = (zo2) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    String strC = p6a.c(R.string.events_edit_all, ra3Var3);
                    boolean zH2 = ra3Var3.h(q05Var);
                    Object objO3 = ra3Var3.O();
                    if (zH2 || objO3 == lo8Var) {
                        objO3 = new u5(q05Var, 16);
                        ra3Var3.k0(objO3);
                    }
                    x83 x83Var = (x83) objO3;
                    boolean zH3 = ra3Var3.h(zo2Var);
                    Object objO4 = ra3Var3.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new no2(zo2Var, 0);
                        ra3Var3.k0(objO4);
                    }
                    np2.a(strC, this.V, x83Var, (z83) objO4, ra3Var3, 0);
                }
                break;
            case 4:
                q05 q05Var2 = (q05) obj4;
                ln2 ln2Var = (ln2) obj3;
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    String strC2 = p6a.c(R.string.events_edit_all, ra3Var4);
                    boolean zH4 = ra3Var4.h(q05Var2);
                    Object objO5 = ra3Var4.O();
                    if (zH4 || objO5 == lo8Var) {
                        objO5 = new u5(q05Var2, 17);
                        ra3Var4.k0(objO5);
                    }
                    x83 x83Var2 = (x83) objO5;
                    boolean zH5 = ra3Var4.h(ln2Var);
                    Object objO6 = ra3Var4.O();
                    if (zH5 || objO6 == lo8Var) {
                        objO6 = new bp2(ln2Var, 1);
                        ra3Var4.k0(objO6);
                    }
                    np2.a(strC2, this.V, x83Var2, (z83) objO6, ra3Var4, 0);
                }
                break;
            case 5:
                float f = 1.0f;
                boolean z5 = ((xc3) obj4).a;
                qc3 qc3Var = (qc3) obj3;
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ra3Var5.U();
                } else {
                    lu4 lu4VarM = ze9.m(iu4.b, 0.0f, 0.0f, 24.0f, 0.0f, 11);
                    if (z5 || !z2) {
                        float f2 = gn1.a;
                    } else {
                        float f3 = gn1.a;
                        f = 0.5f;
                    }
                    lu4 lu4VarA = s1a.a(lu4VarM, f);
                    boolean zH6 = ra3Var5.h(qc3Var);
                    Object objO7 = ra3Var5.O();
                    if (zH6 || objO7 == lo8Var) {
                        objO7 = new qr(qc3Var, 5);
                        ra3Var5.k0(objO7);
                    }
                    is9.a(0, (x83) objO7, ra3Var5, lu4VarA, z5);
                }
                break;
            case 6:
                n6 n6Var = (n6) obj4;
                oy4 oy4Var2 = (oy4) obj3;
                ra3 ra3Var6 = (ra3) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    ra3Var6.U();
                } else {
                    boolean z6 = ((y31) oy4Var2.getValue()).a.w0;
                    boolean z7 = z6 ? true : z2;
                    boolean zH7 = ra3Var6.h(n6Var);
                    Object objO8 = ra3Var6.O();
                    if (zH7 || objO8 == lo8Var) {
                        objO8 = new r11(n6Var, 2);
                        ra3Var6.k0(objO8);
                    }
                    v1a.a(R.string.use_custom_settings, z7, z6, (z83) objO8, ra3Var6, 0);
                }
                break;
            case 7:
                q6 q6Var = (q6) obj4;
                oy4 oy4Var3 = (oy4) obj3;
                ra3 ra3Var7 = (ra3) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!ra3Var7.R(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    ra3Var7.U();
                } else {
                    boolean z8 = ((y31) oy4Var3.getValue()).a.w0;
                    boolean z9 = z8 ? true : z2;
                    boolean zH8 = ra3Var7.h(q6Var);
                    Object objO9 = ra3Var7.O();
                    if (zH8 || objO9 == lo8Var) {
                        objO9 = new o21(q6Var, 2);
                        ra3Var7.k0(objO9);
                    }
                    v1a.a(R.string.use_custom_settings, z9, z8, (z83) objO9, ra3Var7, 0);
                }
                break;
            case 8:
                x6 x6Var = (x6) obj4;
                oy4 oy4Var4 = (oy4) obj3;
                ra3 ra3Var8 = (ra3) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!ra3Var8.R(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    ra3Var8.U();
                } else {
                    boolean z10 = ((y31) oy4Var4.getValue()).a.w0;
                    boolean z11 = z10 ? true : z2;
                    boolean zH9 = ra3Var8.h(x6Var);
                    Object objO10 = ra3Var8.O();
                    if (zH9 || objO10 == lo8Var) {
                        objO10 = new b31(x6Var, 25);
                        ra3Var8.k0(objO10);
                    }
                    v1a.a(R.string.use_custom_settings, z11, z10, (z83) objO10, ra3Var8, 0);
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                ee9.e(z2, (x83) obj4, (x83) obj3, (ra3) obj, hv9.j(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                x3a.b((os6) obj4, (x83) obj3, z2, (ra3) obj, hv9.j(49));
                break;
            case 11:
                x83 x83Var3 = (x83) obj4;
                q93 q93Var = (q93) obj3;
                ra3 ra3Var9 = (ra3) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (!ra3Var9.R(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    ra3Var9.U();
                } else {
                    boolean z12 = Build.VERSION.SDK_INT >= 33;
                    Object objO11 = ra3Var9.O();
                    if (objO11 == lo8Var) {
                        objO11 = a5a.k(Boolean.TRUE);
                        ra3Var9.k0(objO11);
                    }
                    oy4 oy4Var5 = (oy4) objO11;
                    Object objO12 = ra3Var9.O();
                    if (objO12 == lo8Var) {
                        objO12 = a5a.k(Boolean.valueOf(z12));
                        ra3Var9.k0(objO12);
                    }
                    oy4 oy4Var6 = (oy4) objO12;
                    Object objO13 = ra3Var9.O();
                    if (objO13 == lo8Var) {
                        objO13 = a5a.k(Boolean.TRUE);
                        ra3Var9.k0(objO13);
                    }
                    oy4 oy4Var7 = (oy4) objO13;
                    Object objO14 = ra3Var9.O();
                    if (objO14 == lo8Var) {
                        objO14 = a5a.k(Boolean.valueOf(z2));
                        ra3Var9.k0(objO14);
                    }
                    oy4 oy4Var8 = (oy4) objO14;
                    Object objO15 = ra3Var9.O();
                    if (objO15 == lo8Var) {
                        objO15 = a5a.k(Boolean.TRUE);
                        ra3Var9.k0(objO15);
                    }
                    oy4 oy4Var9 = (oy4) objO15;
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var9, 0);
                    int iHashCode = Long.hashCode(ra3Var9.T);
                    qk5 qk5VarL = ra3Var9.l();
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var9, iu4Var);
                    qk1.h.getClass();
                    ra3Var9.e0();
                    boolean z13 = ra3Var9.S;
                    e04 e04Var = u64.M0;
                    if (z13) {
                        ra3Var9.k(e04Var);
                    } else {
                        ra3Var9.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var9, hh1VarA);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var9, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var9, numValueOf);
                    t58.d(ra3Var9);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var9, lu4VarD);
                    nc7.b(p6a.c(R.string.apply_design_for_events_confirmation, ra3Var9), ze9.j(nt6.p(nt6.f(iu4Var, et1.d, Float.NaN), 2), et1.c + 4.0f, 10.0f), ((hn4) ra3Var9.j(jn4.a)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 2, false, 2, 0, et1.a(ra3Var9), ra3Var9, 0, 24960, 109560);
                    x6a.a(R.drawable.ic_event_style_settings, dx2.PURPLE, R.string.apply_design_style, oy4Var5, sq1.V, ra3Var9, 27696);
                    if (z12) {
                        ra3Var9.a0(-1184478026);
                        x6a.a(R.drawable.ic_effect2_glass, dx2.TEAL, R.string.icon_effect, oy4Var6, sq1.W, ra3Var9, 27696);
                        ra3Var9.p(false);
                    } else {
                        ra3Var9.a0(1936050230);
                        ra3Var9.p(false);
                    }
                    dx2 dx2Var = dx2.PISTACHIO;
                    sq1 sq1Var = sq1.W;
                    x6a.a(R.drawable.ic_player_color_settings, dx2Var, R.string.apply_design_colors, oy4Var7, sq1Var, ra3Var9, 27696);
                    x6a.a(R.drawable.ic_icon_anim_animated, dx2.ORANGE, R.string.icon_cross_title, oy4Var8, sq1Var, ra3Var9, 27696);
                    x6a.a(R.drawable.ic_capsule_settings, dx2.BLUE, R.string.capsule_entry_animation, oy4Var9, sq1.X, ra3Var9, 27696);
                    lu4 lu4VarJ = ze9.j(iu4Var, 20.0f, 16.0f);
                    f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var9, 0);
                    int iHashCode2 = Long.hashCode(ra3Var9.T);
                    qk5 qk5VarL2 = ra3Var9.l();
                    lu4 lu4VarD2 = x29.d(ra3Var9, lu4VarJ);
                    ra3Var9.e0();
                    if (ra3Var9.S) {
                        ra3Var9.k(e04Var);
                    } else {
                        ra3Var9.n0();
                    }
                    t58.e(xj1Var, ra3Var9, f96VarA);
                    t58.e(xj1Var2, ra3Var9, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var9, xj1Var3, ra3Var9);
                    t58.e(xj1Var4, ra3Var9, lu4VarD2);
                    boolean zF2 = ra3Var9.f(x83Var3);
                    Object objO16 = ra3Var9.O();
                    if (zF2 || objO16 == lo8Var) {
                        objO16 = new v07(2, x83Var3);
                        ra3Var9.k0(objO16);
                    }
                    x7a.c((x83) objO16, ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), false, null, null, null, null, d59.a, ra3Var9, 805306368, 508);
                    h5a.b(ra3Var9, new k74(1.0f, true));
                    boolean zF3 = ra3Var9.f(q93Var) | ra3Var9.g(z12) | ra3Var9.f(x83Var3);
                    Object objO17 = ra3Var9.O();
                    if (zF3 || objO17 == lo8Var) {
                        xp5 xp5Var = new xp5(q93Var, oy4Var5, oy4Var6, z12, oy4Var7, oy4Var9, oy4Var8, x83Var3);
                        ra3Var9.k0(xp5Var);
                        objO17 = xp5Var;
                    }
                    x7a.a((x83) objO17, null, false, null, null, null, null, null, d59.b, ra3Var9, 805306368, 510);
                    ra3Var9.p(true);
                    ra3Var9.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                cu1.i(hv9.j(1), (x83) obj3, (ra3) obj, (lu4) obj4, z2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ j8(xc3 xc3Var, boolean z, qc3 qc3Var) {
        this.U = 5;
        this.W = xc3Var;
        this.V = z;
        this.X = qc3Var;
    }

    public /* synthetic */ j8(Object obj, boolean z, x83 x83Var, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = z;
        this.X = x83Var;
    }

    public /* synthetic */ j8(boolean z, x83 x83Var, x83 x83Var2, int i) {
        this.U = 9;
        this.V = z;
        this.W = x83Var;
        this.X = x83Var2;
    }

    public /* synthetic */ j8(boolean z, Object obj, Object obj2, int i) {
        this.U = i;
        this.V = z;
        this.W = obj;
        this.X = obj2;
    }
}
