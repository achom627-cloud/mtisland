package defpackage;

import android.content.Context;
import androidx.compose.ui.tooling.PreviewActivity;
import com.pryshedko.mtisland.R;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n55 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ n55(x83 x83Var, Context context, oy4 oy4Var) {
        this.U = 11;
        this.V = x83Var;
        this.W = context;
        this.X = oy4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        js jsVar = i18.c;
        iu4 iu4Var = iu4.b;
        nr7 nr7Var = iw9.d;
        is isVar = i18.a;
        e04 e04Var = u64.M0;
        lo8 lo8Var = wk1.a;
        Object[] objArr = 0;
        int i2 = 2;
        int i3 = 1;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        Object obj4 = this.V;
        Object obj5 = this.W;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                rc9.a((r45) obj5, (x83) obj4, (n93) obj3, (ra3) obj, hv9.j(49));
                break;
            case 1:
                ((Integer) obj2).getClass();
                rc9.o((lu4) obj5, (g65) obj3, (x83) obj4, (ra3) obj, hv9.j(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                rc9.q((lu4) obj5, (String) obj3, (x83) obj4, (ra3) obj, hv9.j(385));
                break;
            case 3:
                zb5 zb5Var = (zb5) obj5;
                oy4 oy4Var = (oy4) obj4;
                qz6 qz6Var = (qz6) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarM = ze9.m(iu4Var2, 0.0f, 22.0f, 0.0f, 0.0f, 13);
                    f96 f96VarA = e96.a(isVar, ro3.e0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, f96VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    String strC = p6a.c(R.string.add_card_colors, ra3Var);
                    lu4 lu4VarM2 = ze9.m(iu4Var2, 20.0f, 0.0f, 0.0f, 0.0f, 14);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarM2, ((hn4) ra3Var.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(i07Var)).b.h, ra3Var, 0, 24576, 114680);
                    h5a.b(ra3Var, g96.b(iu4Var2, 1.0f));
                    do4.e(((yb5) oy4Var.getValue()).d, nt6.q(iu4Var2, 3), mn1.s, mn1.t, null, i29.c(-1914157200, new g8(22, zb5Var), ra3Var), ra3Var, 1573254, 16);
                    ra3Var.p(true);
                    lu4 lu4VarF = nt6.f(ze9.l(nt6.c(iu4Var2, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f), st6.c, Float.NaN);
                    sq1 sq1Var = sq1.Y;
                    lu4 lu4VarD2 = r48.d(ln8.e(lu4VarF, sq1Var.U), ((hn4) ra3Var.j(i07Var)).a.D, sq1Var.U);
                    long j = ((ef1) qz6Var.getValue()).a;
                    boolean zH = ra3Var.h(zb5Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new h84(16, zb5Var);
                        ra3Var.k0(objO);
                    }
                    d86.a(lu4VarD2, R.string.add_color_palette_select_color, j, (z83) objO, ra3Var, 0);
                }
                break;
            case 4:
                q05 q05Var = (q05) obj5;
                zb5 zb5Var2 = (zb5) obj4;
                oy4 oy4Var2 = (oy4) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    float f = et1.c;
                    iu4 iu4Var3 = iu4.b;
                    lu4 lu4VarF2 = iw9.f(nt6.e(ze9.k(iu4Var3, f, 0.0f, 2), et1.e), nr7Var);
                    f96 f96VarA2 = e96.a(isVar, ro3.f0, ra3Var2, 48);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarF2);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, f96VarA2);
                    t58.e(m7a.Z, ra3Var2, qk5VarL2);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD3);
                    boolean zH2 = ra3Var2.h(q05Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new ak4(q05Var, 11);
                        ra3Var2.k0(objO2);
                    }
                    x7a.c((x83) objO2, null, false, null, null, null, null, d39.a, ra3Var2, 805306368, 510);
                    if (((yb5) oy4Var2.getValue()).c) {
                        ra3Var2.a0(-929187746);
                        lu4 lu4VarM3 = ze9.m(iu4Var3, 14.0f, 0.0f, 0.0f, 0.0f, 14);
                        boolean zH3 = ra3Var2.h(zb5Var2) | ra3Var2.h(q05Var);
                        Object objO3 = ra3Var2.O();
                        if (zH3 || objO3 == lo8Var) {
                            objO3 = new wb5(zb5Var2, q05Var, i2);
                            ra3Var2.k0(objO3);
                        }
                        x7a.d((x83) objO3, lu4VarM3, false, null, null, null, d39.b, ra3Var2, 805306368);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(-928903290);
                        ra3Var2.p(false);
                    }
                    h5a.b(ra3Var2, new k74(1.0f, true));
                    boolean zH4 = ra3Var2.h(zb5Var2) | ra3Var2.h(q05Var);
                    Object objO4 = ra3Var2.O();
                    if (zH4 || objO4 == lo8Var) {
                        objO4 = new wb5(zb5Var2, q05Var, i3);
                        ra3Var2.k0(objO4);
                    }
                    x7a.a((x83) objO4, null, false, null, null, null, null, null, d39.c, ra3Var2, 805306368, 510);
                    ra3Var2.p(true);
                }
                break;
            case 5:
                String str = (String) obj5;
                String str2 = (String) obj4;
                Object[] objArr2 = (Object[]) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i4 = PreviewActivity.q0;
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    h29.e(str, str2, ra3Var3, Arrays.copyOf(objArr2, 0));
                }
                break;
            case 6:
                g26 g26Var = (g26) obj5;
                wf6 wf6Var = (wf6) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                long jI = wf6Var.i(wf6Var.e(fFloatValue - g26Var.U));
                wf6 wf6Var2 = ((vf6) obj3).a;
                g26Var.U += wf6Var.e(wf6Var.h(wf6Var2.d(wf6Var2.k, jI, 1)));
                break;
            case 7:
                ((Integer) obj2).getClass();
                e1a.b((x83) obj4, (List) obj5, (z83) obj3, (ra3) obj, hv9.j(7));
                break;
            case 8:
                hs4 hs4Var = (hs4) obj5;
                fr0 fr0Var = (fr0) obj4;
                ht0 ht0Var = (ht0) obj3;
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    f58.k(fr0.h << 3, fr0Var, ht0Var, ra3Var4, hs4Var);
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                a4a.a((zm4) obj5, (x83) obj4, (x83) obj3, (ra3) obj, hv9.j(49));
                break;
            case 10:
                qz6 qz6Var2 = (qz6) obj5;
                c17 c17Var = (c17) obj4;
                q05 q05Var2 = (q05) obj3;
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ra3Var5.U();
                } else {
                    iu4 iu4Var4 = iu4.b;
                    lu4 lu4VarC = nt6.c(iu4Var4, 1.0f);
                    int i5 = st6.a;
                    lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
                    f96 f96VarA3 = e96.a(isVar, ro3.f0, ra3Var5, 48);
                    int iHashCode3 = Long.hashCode(ra3Var5.T);
                    qk5 qk5VarL3 = ra3Var5.l();
                    lu4 lu4VarD4 = x29.d(ra3Var5, lu4VarE);
                    qk1.h.getClass();
                    ra3Var5.e0();
                    if (ra3Var5.S) {
                        ra3Var5.k(e04Var);
                    } else {
                        ra3Var5.n0();
                    }
                    t58.e(m7a.a0, ra3Var5, f96VarA3);
                    t58.e(m7a.Z, ra3Var5, qk5VarL3);
                    t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode3));
                    t58.d(ra3Var5);
                    t58.e(m7a.Y, ra3Var5, lu4VarD4);
                    lu4 lu4VarF3 = j33.f(ze9.m(iu4Var4, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                    boolean zH5 = ra3Var5.h(q05Var2);
                    Object objO5 = ra3Var5.O();
                    if (zH5 || objO5 == lo8Var) {
                        objO5 = new ak4(q05Var2, 20);
                        ra3Var5.k0(objO5);
                    }
                    kk8.a(lu4VarF3, R.drawable.ic_arrow_back, (x83) objO5, ra3Var5, 0);
                    lu4 lu4VarP = nt6.p(ze9.m(nt6.b(nt6.c(iu4Var4, 1.0f).c(new k74(1.0f, true)), 1.0f), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2);
                    String strC2 = p6a.c(R.string.status_bar_hiding_title, ra3Var5);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strC2, lu4VarP, ((hn4) ra3Var5.j(i07Var2)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 2, false, 2, 0, ((hn4) ra3Var5.j(i07Var2)).b.g, ra3Var5, 1572864, 24960, 110520);
                    lu4 lu4VarM4 = ze9.m(iu4Var4, 0.0f, 0.0f, 24.0f, 0.0f, 11);
                    boolean zH6 = ra3Var5.h(c17Var);
                    Object objO6 = ra3Var5.O();
                    if (zH6 || objO6 == lo8Var) {
                        objO6 = new t07(c17Var, 2);
                        ra3Var5.k0(objO6);
                    }
                    kk8.a(lu4VarM4, R.drawable.ic_info, (x83) objO6, ra3Var5, 0);
                    ra3Var5.p(true);
                    er6 er6Var = (er6) qz6Var2.getValue();
                    boolean zH7 = ra3Var5.h(c17Var);
                    Object objO7 = ra3Var5.O();
                    if (zH7 || objO7 == lo8Var) {
                        objO7 = new t07(c17Var, 3);
                        ra3Var5.k0(objO7);
                    }
                    p3a.a(er6Var, false, (x83) objO7, ra3Var5, 0, 2);
                }
                break;
            case 11:
                x83 x83Var = (x83) obj4;
                Context context = (Context) obj5;
                oy4 oy4Var3 = (oy4) obj3;
                ra3 ra3Var6 = (ra3) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    ra3Var6.U();
                } else {
                    hh1 hh1VarA = gh1.a(jsVar, ro3.h0, ra3Var6, 0);
                    int iHashCode4 = Long.hashCode(ra3Var6.T);
                    qk5 qk5VarL4 = ra3Var6.l();
                    lu4 lu4VarD5 = x29.d(ra3Var6, iu4Var);
                    qk1.h.getClass();
                    ra3Var6.e0();
                    if (ra3Var6.S) {
                        ra3Var6.k(e04Var);
                    } else {
                        ra3Var6.n0();
                    }
                    t58.e(m7a.a0, ra3Var6, hh1VarA);
                    t58.e(m7a.Z, ra3Var6, qk5VarL4);
                    t58.e(m7a.b0, ra3Var6, Integer.valueOf(iHashCode4));
                    t58.d(ra3Var6);
                    t58.e(m7a.Y, ra3Var6, lu4VarD5);
                    yg7.c(R.drawable.ic_doc, R.string.app_settings_app_licenses, x83Var, ra3Var6, 6);
                    lu4 lu4VarE2 = ln8.e(ze9.k(new k74(1.0f, false), et1.b, 0.0f, 2), t86.b(st6.d));
                    boolean zH8 = ra3Var6.h(context) | ra3Var6.f(oy4Var3);
                    Object objO8 = ra3Var6.O();
                    if (zH8 || objO8 == lo8Var) {
                        objO8 = new mz(context, oy4Var3, 6);
                        ra3Var6.k0(objO8);
                    }
                    s8a.a(lu4VarE2, null, null, null, null, null, false, null, (z83) objO8, ra3Var6, 0, 510);
                    vd7.a(x83Var, ra3Var6, 0);
                    ra3Var6.p(true);
                }
                break;
            case 12:
                td7 td7Var = (td7) obj5;
                x83 x83Var2 = (x83) obj4;
                qz6 qz6Var3 = (qz6) obj3;
                ra3 ra3Var7 = (ra3) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!ra3Var7.R(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    ra3Var7.U();
                } else {
                    hh1 hh1VarA2 = gh1.a(jsVar, ro3.h0, ra3Var7, 0);
                    int iHashCode5 = Long.hashCode(ra3Var7.T);
                    qk5 qk5VarL5 = ra3Var7.l();
                    lu4 lu4VarD6 = x29.d(ra3Var7, iu4Var);
                    qk1.h.getClass();
                    ra3Var7.e0();
                    if (ra3Var7.S) {
                        ra3Var7.k(e04Var);
                    } else {
                        ra3Var7.n0();
                    }
                    t58.e(m7a.a0, ra3Var7, hh1VarA2);
                    t58.e(m7a.Z, ra3Var7, qk5VarL5);
                    t58.e(m7a.b0, ra3Var7, Integer.valueOf(iHashCode5));
                    t58.d(ra3Var7);
                    t58.e(m7a.Y, ra3Var7, lu4VarD6);
                    yg7.d(R.drawable.ic_doc, 6, x83Var2, ra3Var7, td7Var.U);
                    String string = r27.Z((String) qz6Var3.getValue()).toString();
                    lu4 lu4VarD7 = ak9.d(ln8.e(ze9.k(new k74(1.0f, false), et1.b, 0.0f, 2), t86.b(st6.d)), ak9.c(ra3Var7));
                    i07 i07Var3 = jn4.a;
                    nc7.b(string, lu4VarD7, ((hn4) ra3Var7.j(i07Var3)).a.s, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var7.j(i07Var3)).b.l, ra3Var7, 0, 0, 131064);
                    vd7.a(x83Var2, ra3Var7, 0);
                    ra3Var7.p(true);
                }
                break;
            case 13:
                q05 q05Var3 = (q05) obj5;
                ne7 ne7Var = (ne7) obj4;
                oy4 oy4Var4 = (oy4) obj3;
                ra3 ra3Var8 = (ra3) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!ra3Var8.R(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    ra3Var8.U();
                } else {
                    float f2 = et1.c;
                    iu4 iu4Var5 = iu4.b;
                    lu4 lu4VarF4 = iw9.f(nt6.e(ze9.k(iu4Var5, f2, 0.0f, 2), et1.e), nr7Var);
                    f96 f96VarA4 = e96.a(isVar, ro3.f0, ra3Var8, 48);
                    int iHashCode6 = Long.hashCode(ra3Var8.T);
                    qk5 qk5VarL6 = ra3Var8.l();
                    lu4 lu4VarD8 = x29.d(ra3Var8, lu4VarF4);
                    qk1.h.getClass();
                    ra3Var8.e0();
                    if (ra3Var8.S) {
                        ra3Var8.k(e04Var);
                    } else {
                        ra3Var8.n0();
                    }
                    t58.e(m7a.a0, ra3Var8, f96VarA4);
                    t58.e(m7a.Z, ra3Var8, qk5VarL6);
                    t58.e(m7a.b0, ra3Var8, Integer.valueOf(iHashCode6));
                    t58.d(ra3Var8);
                    t58.e(m7a.Y, ra3Var8, lu4VarD8);
                    boolean zH9 = ra3Var8.h(q05Var3);
                    Object objO9 = ra3Var8.O();
                    if (zH9 || objO9 == lo8Var) {
                        objO9 = new ak4(q05Var3, 24);
                        ra3Var8.k0(objO9);
                    }
                    x7a.c((x83) objO9, null, false, null, null, null, null, l59.a, ra3Var8, 805306368, 510);
                    if (((me7) oy4Var4.getValue()).c) {
                        ra3Var8.a0(844751217);
                        lu4 lu4VarM5 = ze9.m(iu4Var5, 14.0f, 0.0f, 0.0f, 0.0f, 14);
                        boolean zH10 = ra3Var8.h(ne7Var) | ra3Var8.h(q05Var3);
                        Object objO10 = ra3Var8.O();
                        if (zH10 || objO10 == lo8Var) {
                            objO10 = new je7(ne7Var, q05Var3, i3);
                            ra3Var8.k0(objO10);
                        }
                        x7a.d((x83) objO10, lu4VarM5, false, null, null, null, l59.b, ra3Var8, 805306368);
                        ra3Var8.p(false);
                    } else {
                        ra3Var8.a0(845035673);
                        ra3Var8.p(false);
                    }
                    h5a.b(ra3Var8, new k74(1.0f, true));
                    boolean zH11 = ra3Var8.h(ne7Var) | ra3Var8.h(q05Var3);
                    Object objO11 = ra3Var8.O();
                    if (zH11 || objO11 == lo8Var) {
                        objO11 = new je7(ne7Var, q05Var3, i2);
                        ra3Var8.k0(objO11);
                    }
                    x7a.a((x83) objO11, null, false, null, null, null, null, null, l59.c, ra3Var8, 805306368, 510);
                    ra3Var8.p(true);
                }
                break;
            case 14:
                ((Integer) obj2).getClass();
                iv7.c((lu4) obj5, (a01) obj4, (List) obj3, (ra3) obj, hv9.j(1));
                break;
            case 15:
                a01 a01Var = (a01) obj5;
                ht0 ht0Var2 = (ht0) obj4;
                List list = (List) obj3;
                ra3 ra3Var9 = (ra3) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (!ra3Var9.R(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    ra3Var9.U();
                } else if (hv7.a[a01Var.a.ordinal()] != 1) {
                    ra3Var9.a0(-835761744);
                    iv7.c(ht0Var2.e, a01Var, list, ra3Var9, 0);
                    ra3Var9.p(false);
                } else {
                    ra3Var9.a0(-835764181);
                    x89.a(ht0Var2.e, a01Var, null, null, ra3Var9, 0, 12);
                    ra3Var9.p(false);
                }
                break;
            default:
                f08 f08Var = (f08) obj5;
                uk1 uk1Var = (uk1) obj4;
                ij1 ij1Var = (ij1) obj3;
                ra3 ra3Var10 = (ra3) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (!ra3Var10.R(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    ra3Var10.U();
                } else {
                    uc ucVar = f08Var.U;
                    boolean zH12 = ra3Var10.h(f08Var);
                    Object objO12 = ra3Var10.O();
                    rp1 rp1Var = null;
                    if (zH12 || objO12 == lo8Var) {
                        objO12 = new e08(f08Var, rp1Var, objArr == true ? 1 : 0);
                        ra3Var10.k0(objO12);
                    }
                    f79.c((n93) objO12, ra3Var10, ucVar);
                    boolean zH13 = ra3Var10.h(f08Var);
                    Object objO13 = ra3Var10.O();
                    if (zH13 || objO13 == lo8Var) {
                        objO13 = new e08(f08Var, rp1Var, i3);
                        ra3Var10.k0(objO13);
                    }
                    f79.c((n93) objO13, ra3Var10, ucVar);
                    uk1Var.a(ucVar, ij1Var, ra3Var10, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ n55(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.W = obj;
        this.V = obj2;
        this.X = obj3;
    }

    public /* synthetic */ n55(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.U = i2;
        this.W = obj;
        this.V = obj2;
        this.X = obj3;
    }

    public /* synthetic */ n55(x83 x83Var, List list, z83 z83Var, int i) {
        this.U = 7;
        this.V = x83Var;
        this.W = list;
        this.X = z83Var;
    }

    public /* synthetic */ n55(lu4 lu4Var, Object obj, x83 x83Var, int i, int i2) {
        this.U = i2;
        this.W = lu4Var;
        this.X = obj;
        this.V = x83Var;
    }
}
