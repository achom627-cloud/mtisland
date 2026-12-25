package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class un0 {
    public static int i;
    public static final long a = jaa.f(14);
    public static final float b = 8.0f;
    public static final float c = 4.0f;
    public static final float d = 11.0f;
    public static final float e = 11.0f;
    public static final float f = 4.5f;
    public static final float g = 24.0f;
    public static final float h = 140.0f;
    public static final float j = 200.0f;
    public static final float k = 20.0f;

    public static final void a(ie3 ie3Var, dp0 dp0Var, boolean z, boolean z2, rt5 rt5Var, lu4 lu4Var, zz0 zz0Var, p07 p07Var, ch5 ch5Var, ra3 ra3Var, int i2, int i3) {
        zz0 zz0Var2;
        int i4;
        int i5;
        ch5 ch5Var2;
        int i6;
        lu4 lu4Var2;
        p07 p07Var2;
        zz0 zz0Var3;
        zz0 zz0Var4;
        Object on0Var;
        ra3 ra3Var2;
        lo8 lo8Var;
        int i7;
        zz0 zz0Var5;
        dc2 dc2Var;
        an0 an0Var;
        oy4 oy4Var;
        gi5 gi5Var;
        ie3 ie3Var2;
        Object qn0Var;
        lo8 lo8Var2;
        zz0 zz0Var6;
        oy4 oy4Var2;
        gi5 gi5Var2;
        zz0 zz0Var7;
        rt5 rt5Var2;
        zz0 zz0Var8;
        gi5 gi5Var3;
        oy4 oy4Var3;
        final an0 an0Var2;
        vd6 vd6Var;
        cp0 cp0Var;
        Float fValueOf = Float.valueOf(0.0f);
        dp0Var.getClass();
        rt5Var.getClass();
        ra3Var.c0(-929103111);
        int i8 = (ra3Var.h(ie3Var) ? 4 : 2) | i2 | (ra3Var.f(dp0Var) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i8 |= ra3Var.g(z2) ? 2048 : 1024;
        }
        int i9 = i8 | (ra3Var.f(rt5Var) ? 16384 : 8192);
        int i10 = 196608 | i9;
        int i11 = i3 & 64;
        if (i11 != 0) {
            i4 = i9 | 1769472;
            zz0Var2 = zz0Var;
        } else {
            zz0Var2 = zz0Var;
            i4 = i10 | (ra3Var.f(zz0Var2) ? 1048576 : 524288);
        }
        int i12 = i3 & 128;
        if (i12 != 0) {
            i5 = i4 | 12582912;
        } else {
            i5 = i4 | (ra3Var.f(p07Var) ? 8388608 : 4194304);
        }
        int i13 = i3 & 256;
        if (i13 != 0) {
            i6 = i5 | 100663296;
            ch5Var2 = ch5Var;
        } else {
            ch5Var2 = ch5Var;
            i6 = i5 | (ra3Var.f(ch5Var2) ? 67108864 : 33554432);
        }
        if (ra3Var.R(i6 & 1, (i6 & 38347923) != 38347922)) {
            zz0 zz0Var9 = i11 != 0 ? null : zz0Var2;
            p07 p07Var3 = i12 != 0 ? null : p07Var;
            ch5 ch5Var3 = i13 != 0 ? new ch5(fValueOf, fValueOf) : ch5Var2;
            Context context = (Context) ra3Var.j(id.b);
            dc2 dc2Var2 = (dc2) ra3Var.j(ol1.h);
            Object objO = ra3Var.O();
            lo8 lo8Var3 = wk1.a;
            if (objO == lo8Var3) {
                objO = new ed0(context);
                ra3Var.k0(objO);
            }
            final ed0 ed0Var = (ed0) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var3) {
                objO2 = new an0(new bn0());
                ra3Var.k0(objO2);
            }
            an0 an0Var3 = (an0) objO2;
            final fg1 fg1VarM = xq7.m(context, z);
            long j2 = fg1VarM.A;
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            boolean zF = ((i6 & 896) == 256) | ((i6 & 112) == 32) | ra3Var.f(pg1Var) | ra3Var.e(j2);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == lo8Var3) {
                objO3 = saa.f(z ? dp0Var.b : dp0Var.a, pg1Var, j2, z);
                ra3Var.k0(objO3);
            }
            final hp0 hp0Var = (hp0) objO3;
            int i14 = i6;
            qz6 qz6VarB = at6.b(fg1VarM.D, u2a.f(300, 0, mn1.a, 2), "previewBg", ra3Var, 384, 8);
            final ic1 ic1VarY = f58.y(ra3Var);
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var3) {
                objO4 = a5a.k(null);
                ra3Var.k0(objO4);
            }
            final oy4 oy4Var4 = (oy4) objO4;
            wz0 wz0Var = wz0.a;
            if (zz0Var9 == null) {
                zz0Var4 = z2 ? yz0.a : wz0Var;
            } else {
                zz0Var4 = zz0Var9;
            }
            Object objO5 = ra3Var.O();
            if (objO5 == lo8Var3) {
                objO5 = a5a.k(zz0Var4);
                ra3Var.k0(objO5);
            }
            oy4 oy4Var5 = (oy4) objO5;
            Object objO6 = ra3Var.O();
            if (objO6 == lo8Var3) {
                objO6 = a5a.k(null);
                ra3Var.k0(objO6);
            }
            oy4 oy4Var6 = (oy4) objO6;
            Object objO7 = ra3Var.O();
            if (objO7 == lo8Var3) {
                objO7 = j33.h(0, ra3Var);
            }
            gi5 gi5Var4 = (gi5) objO7;
            Object objO8 = ra3Var.O();
            if (objO8 == lo8Var3) {
                objO8 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO8);
            }
            oy4 oy4Var7 = (oy4) objO8;
            Object objO9 = ra3Var.O();
            if (objO9 == lo8Var3) {
                objO9 = j33.h(0, ra3Var);
            }
            gi5 gi5Var5 = (gi5) objO9;
            Object objO10 = ra3Var.O();
            if (objO10 == lo8Var3) {
                objO10 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO10);
            }
            oy4 oy4Var8 = (oy4) objO10;
            boolean z3 = (ie3Var == null || (cp0Var = ie3Var.c) == null) ? false : cp0Var.e;
            boolean zG = ra3Var.g(z3);
            Object objO11 = ra3Var.O();
            if (zG || objO11 == lo8Var3) {
                objO11 = a5a.e(new cn0(an0Var3, z3, 0));
                ra3Var.k0(objO11);
            }
            final qz6 qz6Var = (qz6) objO11;
            int i15 = i14 & 3670016;
            boolean zH = ((i14 & 234881024) == 67108864) | ((i14 & 14) == 4 || ra3Var.h(ie3Var)) | ra3Var.h(ed0Var) | ra3Var.f(dc2Var2) | (i15 == 1048576);
            Object objO12 = ra3Var.O();
            if (zH || objO12 == lo8Var3) {
                ra3Var2 = ra3Var;
                lo8Var = lo8Var3;
                ch5 ch5Var4 = ch5Var3;
                i7 = 16384;
                zz0Var5 = zz0Var9;
                on0Var = new on0(ie3Var, ed0Var, ch5Var4, dc2Var2, an0Var3, zz0Var5, oy4Var4, oy4Var5, oy4Var6, gi5Var4, oy4Var7, gi5Var5, null);
                dc2Var = dc2Var2;
                an0Var = an0Var3;
                oy4Var = oy4Var5;
                gi5Var = gi5Var5;
                ie3Var2 = ie3Var;
                ch5Var3 = ch5Var4;
                ra3Var2.k0(on0Var);
            } else {
                ra3Var2 = ra3Var;
                on0Var = objO12;
                gi5Var = gi5Var5;
                ie3Var2 = ie3Var;
                lo8Var = lo8Var3;
                an0Var = an0Var3;
                i7 = 16384;
                dc2Var = dc2Var2;
                oy4Var = oy4Var5;
                zz0Var5 = zz0Var9;
            }
            f79.d(ie3Var2, ch5Var3, (n93) on0Var, ra3Var2);
            zz0 zz0Var10 = zz0Var4;
            boolean zH2 = ((i14 & 57344) == i7) | (i15 == 1048576) | ra3Var2.h(zz0Var10);
            Object objO13 = ra3Var2.O();
            if (zH2) {
                lo8Var2 = lo8Var;
                zz0 zz0Var11 = zz0Var5;
                oy4 oy4Var9 = oy4Var;
                gi5 gi5Var6 = gi5Var;
                qn0Var = new qn0(rt5Var, zz0Var11, oy4Var4, gi5Var6, oy4Var7, zz0Var10, oy4Var9, oy4Var6, gi5Var4, (rp1) null);
                zz0Var6 = zz0Var11;
                oy4Var2 = oy4Var9;
                gi5Var2 = gi5Var6;
                zz0Var7 = zz0Var10;
                rt5Var2 = rt5Var;
                ra3Var2.k0(qn0Var);
            } else {
                lo8 lo8Var4 = lo8Var;
                if (objO13 == lo8Var4) {
                    lo8Var = lo8Var4;
                    lo8Var2 = lo8Var;
                    zz0 zz0Var12 = zz0Var5;
                    oy4 oy4Var10 = oy4Var;
                    gi5 gi5Var7 = gi5Var;
                    qn0Var = new qn0(rt5Var, zz0Var12, oy4Var4, gi5Var7, oy4Var7, zz0Var10, oy4Var10, oy4Var6, gi5Var4, (rp1) null);
                    zz0Var6 = zz0Var12;
                    oy4Var2 = oy4Var10;
                    gi5Var2 = gi5Var7;
                    zz0Var7 = zz0Var10;
                    rt5Var2 = rt5Var;
                    ra3Var2.k0(qn0Var);
                } else {
                    oy4Var2 = oy4Var;
                    zz0Var6 = zz0Var5;
                    zz0Var7 = zz0Var10;
                    rt5Var2 = rt5Var;
                    lo8Var2 = lo8Var4;
                    qn0Var = objO13;
                    gi5Var2 = gi5Var;
                }
            }
            f79.c((n93) qn0Var, ra3Var2, rt5Var2);
            Boolean bool = (Boolean) oy4Var7.getValue();
            bool.getClass();
            Object objO14 = ra3Var2.O();
            if (objO14 == lo8Var2) {
                objO14 = new hf(oy4Var7, oy4Var2, oy4Var6, gi5Var4, null, 3);
                ra3Var2.k0(objO14);
            }
            f79.c((n93) objO14, ra3Var2, bool);
            boolean z4 = ((ch5) oy4Var4.getValue()) != null;
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean zG2 = ra3Var2.g(z4) | ra3Var2.h(zz0Var7);
            Object objO15 = ra3Var2.O();
            if (zG2 || objO15 == lo8Var2) {
                oy4 oy4Var11 = oy4Var2;
                zz0 zz0Var13 = zz0Var7;
                objO15 = new rn0(z4, zz0Var13, oy4Var11, oy4Var6, gi5Var4, (rp1) null);
                zz0Var8 = zz0Var13;
                oy4Var2 = oy4Var11;
                oy4Var6 = oy4Var6;
                gi5Var3 = gi5Var4;
                ra3Var2.k0(objO15);
            } else {
                zz0Var8 = zz0Var7;
                gi5Var3 = gi5Var4;
            }
            f79.d(zz0Var8, boolValueOf, (n93) objO15, ra3Var2);
            Integer numValueOf = Integer.valueOf(gi5Var3.a());
            boolean zH3 = ra3Var2.h(r2);
            Object objO16 = ra3Var2.O();
            if (zH3 || objO16 == lo8Var2) {
                oy4Var3 = oy4Var8;
                oy4 oy4Var12 = oy4Var2;
                an0 an0Var4 = an0Var;
                objO16 = new jk0(r2, an0Var4, oy4Var6, oy4Var3, oy4Var12, oy4Var7, null);
                an0Var2 = an0Var4;
                oy4Var2 = oy4Var12;
                ra3Var2.k0(objO16);
            } else {
                an0Var2 = an0Var;
                oy4Var3 = oy4Var8;
            }
            f79.c((n93) objO16, ra3Var2, numValueOf);
            boolean zF2 = ra3Var2.f((ch5) oy4Var4.getValue());
            Object objO17 = ra3Var2.O();
            if (zF2 || objO17 == lo8Var2) {
                bn0 bn0Var = r2.m;
                objO17 = new rs1(bn0Var.e, bn0Var.f, bn0Var.i, bn0Var.j, bn0Var.g, bn0Var.h, dc2Var.C(60.0f), z3);
                ra3Var2.k0(objO17);
            }
            final rs1 rs1Var = (rs1) objO17;
            boolean zF3 = ra3Var2.f((ch5) oy4Var4.getValue());
            Object objO18 = ra3Var2.O();
            if (zF3 || objO18 == lo8Var2) {
                objO18 = r2.g;
                ra3Var2.k0(objO18);
            }
            final bn0 bn0Var2 = (bn0) objO18;
            boolean z5 = (zz0Var6 == null || !oz3.d((zz0) oy4Var2.getValue(), wz0Var) || ((Boolean) oy4Var3.getValue()).booleanValue()) ? false : true;
            final gi5 gi5Var8 = gi5Var2;
            final qz6 qz6VarB2 = wj.b(z5 ? 0.0f : 1.0f, u2a.f(350, 0, null, 6), "cardWindow", ra3Var2, 3120, 20);
            final qz6 qz6VarB3 = wj.b((!z5 || ie3Var2 == null || (vd6Var = ie3Var2.a) == null || vd6Var.u == te1.Y) ? 0.0f : vd6Var.j, u2a.f(350, 0, null, 6), "collapsedLook", ra3Var, 3120, 20);
            float f2 = zz0Var6 != null ? 1.0f : 0.0f;
            final long j3 = fg1VarM.A;
            int i16 = st6.a;
            s86 s86VarB = t86.b(32.0f);
            boolean zH4 = (i15 == 1048576) | ra3Var.h(zz0Var8);
            Object objO19 = ra3Var.O();
            if (zH4 || objO19 == lo8Var2) {
                objO19 = new in0(zz0Var6, oy4Var4, zz0Var8, oy4Var2, oy4Var6, gi5Var3);
                ra3Var.k0(objO19);
            }
            oy4 oy4VarN = a5a.n((x83) objO19, ra3Var);
            iu4 iu4Var = iu4.b;
            final float f3 = f2;
            lu4 lu4VarD = r48.d(ln8.e(rv4.a(ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f), u2a.e(1.0f, 400.0f, null, 4), 2), s86VarB), ((ef1) qz6VarB.getValue()).a, s86VarB);
            boolean zF4 = ra3Var.f(oy4VarN);
            Object objO20 = ra3Var.O();
            if (zF4 || objO20 == lo8Var2) {
                objO20 = new i60(oy4VarN, 1);
                ra3Var.k0(objO20);
            }
            lu4 lu4VarA = h67.a(lu4VarD, mm7.a, (PointerInputEventHandler) objO20);
            Object objO21 = ra3Var.O();
            if (objO21 == lo8Var2) {
                objO21 = new c60(5);
                ra3Var.k0(objO21);
            }
            final zz0 zz0Var14 = zz0Var6;
            final ie3 ie3Var3 = ie3Var2;
            final dc2 dc2Var3 = dc2Var;
            final p07 p07Var4 = p07Var3;
            final oy4 oy4Var13 = oy4Var2;
            final boolean z6 = z3;
            b7a.a(pk6.a(lu4VarA, (z83) objO21), null, i29.c(-1416014385, new o93() { // from class: kn0
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    ed0 ed0Var2;
                    lo8 lo8Var5;
                    boolean z7;
                    boolean z8;
                    cp0 cp0Var2;
                    u70 u70Var = (u70) obj;
                    ra3 ra3Var3 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    u70Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var3.f(u70Var) ? 4 : 2;
                    }
                    boolean zR = ra3Var3.R(iIntValue & 1, (iIntValue & 19) != 18);
                    mm7 mm7Var = mm7.a;
                    if (!zR) {
                        ra3Var3.U();
                        return mm7Var;
                    }
                    ch5 ch5Var5 = (ch5) oy4Var4.getValue();
                    iu4 iu4Var2 = iu4.b;
                    dc2 dc2Var4 = dc2Var3;
                    if (ch5Var5 == null) {
                        ra3Var3.a0(684299500);
                        int i17 = un0.i;
                        o70.a(nt6.e(iu4Var2, i17 > 0 ? dc2Var4.A0(i17) : un0.h), ra3Var3, 0);
                        ra3Var3.p(false);
                        return mm7Var;
                    }
                    ra3Var3.a0(684490739);
                    ra3Var3.p(false);
                    final int iIntValue2 = ((Number) ch5Var5.U).intValue();
                    final int iIntValue3 = ((Number) ch5Var5.V).intValue();
                    float fH = in1.h(u70Var.b);
                    float f4 = fH / iIntValue2;
                    float f5 = f4 > 1.0f ? 1.0f : f4;
                    ed0 ed0Var3 = ed0Var;
                    final boolean zW = ed0Var3.w();
                    final float fC = dc2Var4.C(un0.j);
                    float fC2 = dc2Var4.C(un0.k);
                    boolean z9 = ((zz0) oy4Var13.getValue()) instanceof xz0;
                    gi5Var8.a();
                    bn0 bn0Var3 = ed0Var3.m;
                    bn0 bn0Var4 = ed0Var3.k;
                    float fMin = (z9 ? Math.min(bn0Var4.e, bn0Var3.e) : bn0Var3.e) - fC2;
                    float fMin2 = (z9 ? Math.min(bn0Var4.f, bn0Var3.f) : bn0Var3.f) - fC2;
                    float fMax = (z9 ? Math.max(bn0Var4.e + bn0Var4.i, bn0Var3.e + bn0Var3.i) : bn0Var3.e + bn0Var3.i) + fC2;
                    float fMax2 = (z9 ? Math.max(bn0Var4.f + bn0Var4.j, bn0Var3.f + bn0Var3.j) : bn0Var3.f + bn0Var3.j) + fC2;
                    float fMin3 = Math.min(fH / (fMax - fMin), Math.min(fC / (fMax2 - fMin2), 1.0f));
                    lj7 lj7VarF = u2a.f(300, 0, mn1.a, 2);
                    final qz6 qz6VarB4 = wj.b(fMin3, lj7VarF, "previewZoom", ra3Var3, 3072, 20);
                    final qz6 qz6VarB5 = wj.b((fH / 2.0f) - (((fMin + fMax) / 2.0f) * fMin3), lj7VarF, "previewShiftX", ra3Var3, 3072, 20);
                    final qz6 qz6VarB6 = wj.b((fC / 2.0f) - (((fMin2 + fMax2) / 2.0f) * fMin3), lj7VarF, "previewShiftY", ra3Var3, 3072, 20);
                    boolean zD = ra3Var3.d(iIntValue2) | ra3Var3.d(iIntValue3) | ra3Var3.g(zW) | ra3Var3.f(qz6VarB4) | ra3Var3.c(f5) | ra3Var3.c(fC) | ra3Var3.f(qz6VarB5) | ra3Var3.f(qz6VarB6);
                    Object objO22 = ra3Var3.O();
                    lo8 lo8Var6 = wk1.a;
                    if (zD || objO22 == lo8Var6) {
                        final float f6 = f5;
                        ed0Var2 = ed0Var3;
                        o93 o93Var = new o93() { // from class: mn0
                            @Override // defpackage.o93
                            public final Object h(Object obj4, Object obj5, Object obj6) {
                                vn4 vn4Var = (vn4) obj4;
                                nn4 nn4Var = (nn4) obj5;
                                in1 in1Var = (in1) obj6;
                                vn4Var.getClass();
                                nn4Var.getClass();
                                final int i18 = iIntValue2;
                                boolean z10 = i18 >= 0;
                                int i19 = iIntValue3;
                                if (!((i19 >= 0) & z10)) {
                                    xv3.a("width and height must be >= 0");
                                }
                                final tl5 tl5VarE = nn4Var.e(jn1.h(i18, i18, i19, i19));
                                final int iH = in1.h(in1Var.a);
                                final boolean z11 = zW;
                                float fFloatValue = z11 ? ((Number) qz6VarB4.getValue()).floatValue() : f6;
                                int i20 = ln4.i(z11 ? fC : i19 * fFloatValue);
                                un0.i = i20;
                                final qz6 qz6Var2 = qz6VarB5;
                                final qz6 qz6Var3 = qz6VarB6;
                                final float f7 = fFloatValue;
                                return vn4Var.p0(iH, i20, lr2.U, new z83() { // from class: en0
                                    @Override // defpackage.z83
                                    public final Object n(Object obj7) {
                                        sl5 sl5Var = (sl5) obj7;
                                        sl5Var.getClass();
                                        final boolean z12 = z11;
                                        final float f8 = f7;
                                        int i21 = z12 ? 0 : ln4.i((iH - (i18 * f8)) / 2.0f);
                                        final qz6 qz6Var4 = qz6Var2;
                                        final qz6 qz6Var5 = qz6Var3;
                                        sl5.s(sl5Var, tl5VarE, i21, 0, new z83() { // from class: jn0
                                            @Override // defpackage.z83
                                            public final Object n(Object obj8) {
                                                v66 v66Var = (v66) obj8;
                                                v66Var.getClass();
                                                float f9 = f8;
                                                v66Var.r(f9);
                                                v66Var.s(f9);
                                                if (z12) {
                                                    v66Var.F(((Number) qz6Var4.getValue()).floatValue());
                                                    v66Var.I(((Number) qz6Var5.getValue()).floatValue());
                                                }
                                                v66Var.D(hz4.b(0.0f, 0.0f));
                                                return mm7.a;
                                            }
                                        }, 4);
                                        return mm7.a;
                                    }
                                });
                            }
                        };
                        ra3Var3.k0(o93Var);
                        objO22 = o93Var;
                    } else {
                        ed0Var2 = ed0Var3;
                    }
                    lu4 lu4VarD2 = ia9.d(iu4Var2, (o93) objO22);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL = ra3Var3.l();
                    lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarD2);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(u64.M0);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(m7a.a0, ra3Var3, sn4VarD);
                    t58.e(m7a.Z, ra3Var3, qk5VarL);
                    t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                    t58.d(ra3Var3);
                    t58.e(m7a.Y, ra3Var3, lu4VarD3);
                    p07 p07Var5 = p07Var4;
                    ie3 ie3Var4 = ie3Var3;
                    if (p07Var5 == null || ie3Var4 == null) {
                        lo8Var5 = lo8Var6;
                        ra3Var3.a0(1642494573);
                        ra3Var3.p(false);
                    } else {
                        ra3Var3.a0(1642359072);
                        sd6 sd6Var = ie3Var4.b;
                        lo8Var5 = lo8Var6;
                        un0.d(sd6Var.g, sd6Var.l, p07Var5, fg1VarM.q, ra3Var3, 6);
                        ra3Var3 = ra3Var3;
                        ra3Var3.p(false);
                    }
                    boolean z10 = ((ie3Var4 == null || (cp0Var2 = ie3Var4.c) == null) ? null : cp0Var2.a) != mt0.V;
                    t70 t70Var = t70.a;
                    lu4 lu4VarB = t70Var.b(iu4Var2);
                    qz6 qz6Var2 = qz6VarB2;
                    boolean zF5 = ra3Var3.f(qz6Var2);
                    Object objO23 = ra3Var3.O();
                    an0 an0Var5 = an0Var2;
                    if (zF5 || objO23 == lo8Var5) {
                        objO23 = new p3(25, an0Var5, qz6Var2);
                        ra3Var3.k0(objO23);
                    }
                    lu4 lu4VarV = f58.v(lu4VarB, (x83) objO23);
                    qz6 qz6Var3 = qz6Var;
                    boolean zF6 = ra3Var3.f(qz6Var3);
                    Object objO24 = ra3Var3.O();
                    if (zF6 || objO24 == lo8Var5) {
                        objO24 = new yu(qz6Var3, 1);
                        ra3Var3.k0(objO24);
                    }
                    x83 x83Var = (x83) objO24;
                    rs1 rs1Var2 = rs1Var;
                    boolean zH5 = ra3Var3.h(rs1Var2);
                    Object objO25 = ra3Var3.O();
                    if (zH5 || objO25 == lo8Var5) {
                        z7 = true;
                        objO25 = new qs1(rs1Var2, 1);
                        ra3Var3.k0(objO25);
                    } else {
                        z7 = true;
                    }
                    x83 x83Var2 = (x83) objO25;
                    boolean zH6 = ra3Var3.h(ed0Var2);
                    Object objO26 = ra3Var3.O();
                    if (zH6 || objO26 == lo8Var5) {
                        objO26 = new p3(26, ed0Var2, an0Var5);
                        ra3Var3.k0(objO26);
                    }
                    x83 x83Var3 = (x83) objO26;
                    Object objO27 = ra3Var3.O();
                    if (objO27 == lo8Var5) {
                        z8 = false;
                        objO27 = new nn0(an0Var5, 0);
                        ra3Var3.k0(objO27);
                    } else {
                        z8 = false;
                    }
                    ra3 ra3Var4 = ra3Var3;
                    lo8 lo8Var7 = lo8Var5;
                    ed0 ed0Var4 = ed0Var2;
                    f58.j(x83Var, x83Var2, hp0Var, ic1VarY, z6, lu4VarV, false, z10, false, null, x83Var3, (x83) objO27, null, null, null, kk8.a, ra3Var4, 0, 196656, 29504);
                    vd6 vd6Var2 = ie3Var4 != null ? ie3Var4.a : null;
                    lu4 lu4VarB2 = t70Var.b(iu4Var2);
                    zz0 zz0Var15 = zz0Var14;
                    boolean zH7 = ra3Var4.h(zz0Var15) | ra3Var4.h(vd6Var2);
                    bn0 bn0Var5 = bn0Var2;
                    boolean zH8 = zH7 | ra3Var4.h(bn0Var5);
                    long j4 = j3;
                    boolean zE = zH8 | ra3Var4.e(j4);
                    float f7 = f3;
                    boolean zC = zE | ra3Var4.c(f7);
                    qz6 qz6Var4 = qz6VarB3;
                    boolean zF7 = zC | ra3Var4.f(qz6Var4) | ra3Var4.h(ed0Var4);
                    Object objO28 = ra3Var4.O();
                    if (zF7 || objO28 == lo8Var7) {
                        objO28 = new dn0(zz0Var15, vd6Var2, bn0Var5, j4, f7, ed0Var4, qz6Var4, 0);
                        ra3Var4.k0(objO28);
                    }
                    o70.a(d79.b(lu4VarB2, (z83) objO28), ra3Var4, 0);
                    ra3Var4.p(true);
                    return mm7Var;
                }
            }, ra3Var), ra3Var, 3072, 6);
            p07Var2 = p07Var4;
            ch5Var2 = ch5Var3;
            zz0Var3 = zz0Var14;
            lu4Var2 = iu4Var;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            p07Var2 = p07Var;
            zz0Var3 = zz0Var2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ln0(ie3Var, dp0Var, z, z2, rt5Var, lu4Var2, zz0Var3, p07Var2, ch5Var2, i2, i3);
        }
    }

    public static final zz0 b(zz0 zz0Var, zz0 zz0Var2, oy4 oy4Var) {
        if (zz0Var != null) {
            return zz0Var instanceof xz0 ? wz0.a : new xz0(null, 7);
        }
        return ((zz0) oy4Var.getValue()) instanceof xz0 ? zz0Var2 : new xz0(null, 7);
    }

    public static final void c(oy4 oy4Var, gi5 gi5Var, jt5 jt5Var) {
        oy4Var.setValue(jt5Var);
        gi5Var.i(gi5Var.a() + 1);
    }

    public static final void d(int i2, int i3, p07 p07Var, long j2, ra3 ra3Var, int i4) {
        ra3 ra3Var2;
        Object g66Var;
        int iIntValue;
        boolean z;
        int i5;
        lo8 lo8Var;
        float f2;
        boolean z2;
        long j3;
        qz6 qz6Var;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        a30 a30Var = ro3.f0;
        ra3Var.c0(-1499868441);
        int i6 = (ra3Var.e(j2) ? 16384 : 8192) | i4 | (ra3Var.d(i2) ? 32 : 16) | (ra3Var.d(i3) ? 256 : 128) | (ra3Var.f(p07Var) ? 2048 : 1024);
        if (ra3Var.R(i6 & 1, (i6 & 9363) != 9362)) {
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            Context context = (Context) ra3Var.j(id.b);
            float fA0 = dc2Var.A0(i2 < 1 ? 1 : i2);
            boolean zF = ra3Var.f(context) | ra3Var.f(dc2Var);
            Object objO = ra3Var.O();
            lo8 lo8Var2 = wk1.a;
            if (zF || objO == lo8Var2) {
                int identifier = context.getResources().getIdentifier("status_bar_icon_size", "dimen", "android");
                if (identifier != 0) {
                    try {
                        g66Var = Integer.valueOf(context.getResources().getDimensionPixelSize(identifier));
                    } catch (Throwable th) {
                        g66Var = new g66(th);
                    }
                    boolean z3 = g66Var instanceof g66;
                    Object obj = g66Var;
                    if (z3) {
                        obj = 0;
                    }
                    iIntValue = ((Number) obj).intValue();
                } else {
                    iIntValue = 0;
                }
                ch2 ch2Var = new ch2(iIntValue > 0 ? dc2Var.A0(iIntValue) : 17.0f);
                ra3Var.k0(ch2Var);
                objO = ch2Var;
            }
            float f3 = ((ch2) objO).U;
            float fF0 = dc2Var.F0(i3 * 0.3f) + b;
            boolean zF2 = ra3Var.f(context);
            Object objO2 = ra3Var.O();
            if (zF2 || objO2 == lo8Var2) {
                ye yeVarJ = j(context, "com.android.systemui", "ic_mobile_3_4_bar");
                if (yeVarJ == null) {
                    yeVarJ = j(context, "android", "ic_signal_cellular_3_4_bar");
                }
                objO2 = yeVarJ;
                ra3Var.k0(objO2);
            }
            ye yeVar = (ye) objO2;
            boolean zF3 = ra3Var.f(context);
            Object objO3 = ra3Var.O();
            if (zF3 || objO3 == lo8Var2) {
                ye yeVarJ2 = j(context, "com.android.systemui", "ic_wifi_3");
                objO3 = yeVarJ2 == null ? j(context, "android", "ic_wifi_signal_4") : yeVarJ2;
                ra3Var.k0(objO3);
            }
            ye yeVar2 = (ye) objO3;
            ye yeVar3 = yeVar == null ? yeVar2 : yeVar;
            ch2 ch2Var2 = yeVar3 != null ? new ch2(dc2Var.A0(yeVar3.a.getHeight())) : null;
            float f4 = ch2Var2 != null ? ch2Var2.U : 0.7058824f * f3;
            qz6 qz6VarB = wj.b(p07Var.b ? 0.0f : 1.0f, u2a.f(350, 0, null, 6), "sbNotif", ra3Var, 3120, 20);
            qz6 qz6VarB2 = wj.b(p07Var.c ? 0.0f : 1.0f, u2a.f(350, 0, null, 6), "sbSystem", ra3Var, 3120, 20);
            b30 b30Var = ro3.V;
            t70 t70Var = t70.a;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(nt6.e(t70Var.a(iu4Var, b30Var), fA0), fF0, 0.0f, 0.0f, 0.0f, 14);
            f96 f96VarA = e96.a(i18.a, a30Var, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z4 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z4) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var4, ra3Var, f96VarA);
            t58.e(xj1Var3, ra3Var, qk5VarL);
            hi0.r(iHashCode, ra3Var, xj1Var2, ra3Var);
            t58.e(xj1Var, ra3Var, lu4VarD);
            do4.e(!p07Var.a, null, ts2.e(u2a.f(350, 0, null, 6), 2).a(ts2.b(u2a.f(350, 0, null, 6), 12)), ts2.g(u2a.f(350, 0, null, 6), 2).a(ts2.j(u2a.f(350, 0, null, 6), 12)), null, i29.c(804531747, new fn0(0, j2, a), ra3Var), ra3Var, 1600518, 18);
            boolean zF4 = ra3Var.f(qz6VarB);
            Object objO4 = ra3Var.O();
            if (zF4 || objO4 == lo8Var2) {
                z = true;
                objO4 = new yq(qz6VarB, true ? 1 : 0);
                ra3Var.k0(objO4);
            } else {
                z = true;
            }
            lu4 lu4VarB = j89.b(iu4Var, (z83) objO4);
            f96 f96VarA2 = e96.a(new ls(e, z, new ev2(2)), a30Var, ra3Var, 54);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarB);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var4, ra3Var, f96VarA2);
            t58.e(xj1Var3, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var2, ra3Var);
            t58.e(xj1Var, ra3Var, lu4VarD2);
            ra3Var.a0(-637466843);
            int i7 = 0;
            for (int i8 = 2; i7 < i8; i8 = 2) {
                lu4 lu4VarI = nt6.i(iu4Var, f);
                boolean z5 = (i6 & 57344) == 16384;
                Object objO5 = ra3Var.O();
                if (z5 || objO5 == lo8Var2) {
                    objO5 = new v5(4, j2);
                    ra3Var.k0(objO5);
                }
                naa.a(lu4VarI, (z83) objO5, ra3Var, 6);
                i7++;
            }
            uq1.s(ra3Var, false, true, true);
            lu4 lu4VarM2 = ze9.m(nt6.e(t70Var.a(iu4Var, ro3.X), fA0), 0.0f, 0.0f, fF0, 0.0f, 11);
            f96 f96VarA3 = e96.a(new ls(c, true, new ev2(2)), a30Var, ra3Var, 54);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarM2);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var4, ra3Var, f96VarA3);
            t58.e(xj1Var3, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var2, ra3Var);
            t58.e(xj1Var, ra3Var, lu4VarD3);
            long jB = ef1.b(ef1.e(j2) * 0.35f, j2);
            if (yeVar != null) {
                ra3Var.a0(1410270744);
                i5 = 16384;
                f(dc2Var, qz6VarB2, j2, yeVar, ra3Var);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
                z2 = false;
                lo8Var = lo8Var2;
                f2 = f3;
            } else {
                ra3Var2 = ra3Var;
                i5 = 16384;
                ra3Var2.a0(1410272251);
                float fFloatValue = ((Number) qz6VarB2.getValue()).floatValue();
                boolean zE = ra3Var2.e(jB) | ((i6 & 57344) == 16384);
                Object objO6 = ra3Var2.O();
                lo8Var = lo8Var2;
                if (zE || objO6 == lo8Var) {
                    gn0 gn0Var = new gn0(0, j2, jB);
                    ra3Var2.k0(gn0Var);
                    objO6 = gn0Var;
                }
                f2 = f3;
                e(f2, fFloatValue, (z83) objO6, ra3Var2);
                z2 = false;
                ra3Var2.p(false);
            }
            if (yeVar2 != null) {
                ra3Var2.a0(1410295670);
                j3 = j2;
                qz6Var = qz6VarB2;
                f(dc2Var, qz6Var, j3, yeVar2, ra3Var2);
            } else {
                j3 = j2;
                qz6Var = qz6VarB2;
                ra3Var2.a0(1410297017);
                float fFloatValue2 = ((Number) qz6Var.getValue()).floatValue();
                boolean z6 = (i6 & 57344) == i5;
                Object objO7 = ra3Var2.O();
                if (z6 || objO7 == lo8Var) {
                    objO7 = new v5(5, j3);
                    ra3Var2.k0(objO7);
                }
                e(f2, fFloatValue2, (z83) objO7, ra3Var2);
                z2 = false;
            }
            ra3Var2.p(z2);
            lu4 lu4VarK = nt6.k(iu4Var, 2.0f * f4, f4);
            boolean zF5 = ra3Var2.f(qz6Var);
            Object objO8 = ra3Var2.O();
            if (zF5 || objO8 == lo8Var) {
                objO8 = new yq(qz6Var, 2);
                ra3Var2.k0(objO8);
            }
            lu4 lu4VarB2 = j89.b(lu4VarK, (z83) objO8);
            boolean zE2 = ra3Var2.e(jB) | ((i6 & 57344) == i5);
            Object objO9 = ra3Var2.O();
            if (zE2 || objO9 == lo8Var) {
                objO9 = new gn0(1, jB, j3);
                ra3Var2.k0(objO9);
            }
            naa.a(lu4VarB2, (z83) objO9, ra3Var2, 0);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new hn0(i2, i3, p07Var, j2, i4, 0);
        }
    }

    public static final void e(float f2, float f3, z83 z83Var, ra3 ra3Var) {
        lu4 lu4VarI = nt6.i(iu4.b, f2);
        boolean zC = ra3Var.c(f3);
        Object objO = ra3Var.O();
        if (zC || objO == wk1.a) {
            objO = new r60(1, f3);
            ra3Var.k0(objO);
        }
        naa.a(j89.b(lu4VarI, (z83) objO), z83Var, ra3Var, 0);
    }

    public static final void f(dc2 dc2Var, qz6 qz6Var, long j2, ye yeVar, ra3 ra3Var) {
        Bitmap bitmap = yeVar.a;
        lu4 lu4VarK = nt6.k(iu4.b, dc2Var.A0(bitmap.getWidth()), dc2Var.A0(bitmap.getHeight()));
        boolean zF = ra3Var.f(qz6Var);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new yq(qz6Var, 3);
            ra3Var.k0(objO);
        }
        e5a.c(yeVar, null, j89.b(lu4VarK, (z83) objO), null, new o40(5, j2), ra3Var, 48, 184);
    }

    public static final void g(oy4 oy4Var, boolean z) {
        oy4Var.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(gr1 gr1Var, ed0 ed0Var, an0 an0Var, zz0 zz0Var, sp1 sp1Var) {
        sn0 sn0Var;
        if (sp1Var instanceof sn0) {
            sn0Var = (sn0) sp1Var;
            int i2 = sn0Var.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sn0Var.Y = i2 - Integer.MIN_VALUE;
            } else {
                sn0Var = new sn0(sp1Var);
            }
        } else {
            sn0Var = new sn0(sp1Var);
        }
        Object obj = sn0Var.X;
        int i3 = sn0Var.Y;
        int i4 = 1;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = null;
        if (i3 != 0) {
            if (i3 == 1) {
                fy9.e(obj);
                return mm7Var;
            }
            if (i3 == 2) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        xl xlVar = new xl(zz0Var, ed0Var, an0Var);
        if (zz0Var.equals(wz0.a)) {
            ro0.k(gr1Var, xlVar);
            return mm7Var;
        }
        yz0 yz0Var = yz0.a;
        boolean zEquals = zz0Var.equals(yz0Var);
        hr1 hr1Var = hr1.U;
        if (zEquals) {
            ed0Var.g(yz0Var);
            tn0 tn0Var = new tn0(xlVar, rp1Var, 0);
            sn0Var.Y = 1;
            if (i70.h(2000L, tn0Var, sn0Var) == hr1Var) {
                return hr1Var;
            }
            return mm7Var;
        }
        if (!(zz0Var instanceof xz0)) {
            ev2.m();
            return null;
        }
        tn0 tn0Var2 = new tn0(xlVar, rp1Var, i4);
        sn0Var.Y = 2;
        if (i70.h(2000L, tn0Var2, sn0Var) == hr1Var) {
            return hr1Var;
        }
        return mm7Var;
    }

    public static final Object i(gr1 gr1Var, ed0 ed0Var, an0 an0Var, zz0 zz0Var, zz0 zz0Var2, jk0 jk0Var) {
        boolean zD = oz3.d(zz0Var2, zz0Var);
        mm7 mm7Var = mm7.a;
        if (zD) {
            return mm7Var;
        }
        xl xlVar = new xl(zz0Var, ed0Var, an0Var);
        boolean z = zz0Var2 instanceof xz0;
        int i2 = 14;
        hr1 hr1Var = hr1.U;
        if (z) {
            ei1 ei1Var = new ei1();
            o8 o8Var = new o8(i2, ei1Var);
            gr1Var.getClass();
            ro0.e(gr1Var, xlVar, new e4(20), o8Var);
            Object objK = ei1Var.k(jk0Var);
            return objK == hr1Var ? objK : mm7Var;
        }
        if (oz3.d(zz0Var2, wz0.a)) {
            ed0Var.f(zz0Var);
            ei1 ei1Var2 = new ei1();
            o8 o8Var2 = new o8(i2, ei1Var2);
            gr1Var.getClass();
            ro0.d(gr1Var, xlVar, null, o8Var2);
            Object objK2 = ei1Var2.k(jk0Var);
            return objK2 == hr1Var ? objK2 : mm7Var;
        }
        if (!oz3.d(zz0Var2, yz0.a)) {
            ev2.m();
            return null;
        }
        ed0Var.g(zz0Var);
        ei1 ei1Var3 = new ei1();
        o8 o8Var3 = new o8(i2, ei1Var3);
        gr1Var.getClass();
        ro0.g(gr1Var, xlVar, null, o8Var3);
        Object objK3 = ei1Var3.k(jk0Var);
        return objK3 == hr1Var ? objK3 : mm7Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    public static final ye j(Context context, String str, String str2) {
        Object g66Var;
        Drawable drawable;
        try {
            Resources system = str.equals("android") ? Resources.getSystem() : context.getPackageManager().getResourcesForApplication(str);
            int identifier = system.getIdentifier(str2, "drawable", str);
            if (identifier == 0 || (drawable = system.getDrawable(identifier, null)) == null) {
                g66Var = null;
            } else {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                Integer numValueOf = Integer.valueOf(intrinsicWidth);
                if (intrinsicWidth <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    int intrinsicHeight = drawable.getIntrinsicHeight();
                    Integer numValueOf2 = Integer.valueOf(intrinsicHeight);
                    if (intrinsicHeight <= 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        g66Var = new ye(gf9.c(drawable, iIntValue, numValueOf2.intValue(), 4));
                    } else {
                        g66Var = null;
                    }
                } else {
                    g66Var = null;
                }
            }
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        return (ye) (g66Var instanceof g66 ? null : g66Var);
    }
}
