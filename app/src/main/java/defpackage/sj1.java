package defpackage;

import android.graphics.RuntimeShader;
import android.os.Build;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sj1 implements o93 {
    public final /* synthetic */ int U;

    public /* synthetic */ sj1(int i) {
        this.U = i;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        e04 e04Var = u64.M0;
        lr2 lr2Var = lr2.U;
        lo8 lo8Var = wk1.a;
        mk5 mk5Var = mk5.V;
        mk5 mk5Var2 = mk5.Z;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        final int i2 = 1;
        boolean z = false;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    xz2 xz2Var = nt6.c;
                    sn4 sn4VarD = o70.d(ro3.Z, false);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, xz2Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    lu4 lu4VarK = ze9.k(iu4Var, 16.0f, 0.0f, 2);
                    String strC = p6a.c(R.string.gesture_no_settings, ra3Var);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarK, ((hn4) ra3Var.j(i07Var)).a.f, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 0, 0, 130040);
                    ra3Var.p(true);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    xz2 xz2Var2 = nt6.c;
                    Object objO = ra3Var2.O();
                    if (objO == lo8Var) {
                        objO = new ta1(4);
                        ra3Var2.k0(objO);
                    }
                    lu4 lu4VarA = pk6.a(xz2Var2, (z83) objO);
                    sn4 sn4VarD2 = o70.d(ro3.Z, false);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarA);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, sn4VarD2);
                    t58.e(m7a.Z, ra3Var2, qk5VarL2);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD2);
                    x1a.a(6, ra3Var2);
                    ra3Var2.p(true);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                Integer num = (Integer) obj;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ra3Var3.f(num) ? 4 : 2;
                }
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    ra3Var3.U();
                } else if (num == null) {
                    ra3Var3.a0(1350547622);
                    ra3Var3.p(false);
                } else {
                    ra3Var3.a0(1350547623);
                    e5a.b(r89.b(num.intValue(), ra3Var3, 0), null, nt6.c, null, yo1.a, 0.0f, null, ra3Var3, 25016, 104);
                    ra3Var3.p(false);
                }
                return mm7Var;
            case 3:
                q74 q74Var = (q74) obj;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                q74Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ra3Var4.f(q74Var) ? 4 : 2;
                }
                if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    lu4 lu4VarD3 = hi0.d(ro3.i0, q74.b(q74Var, nt6.p(iu4Var, 3)));
                    String strC2 = p6a.c(R.string.accessibility_description, ra3Var4);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strC2, lu4VarD3, ((hn4) ra3Var4.j(i07Var2)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 1, false, 0, 0, hd7.a(((hn4) ra3Var4.j(i07Var2)).b.j, 0L, 0L, null, null, 0L, 0L, null, null, vc4.c, 14680063), ra3Var4, 0, 384, 125944);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 4:
                vn4 vn4Var = (vn4) obj;
                final int iW = vn4Var.W(10.0f);
                int i3 = iW * 2;
                final tl5 tl5VarE = ((nn4) obj2).e(jn1.i(i3, 0, ((in1) obj3).a));
                int i4 = tl5VarE.V;
                int i5 = tl5VarE.U - i3;
                final int i6 = z ? 1 : 0;
                return vn4Var.p0(i5, i4, lr2Var, new z83() { // from class: k2
                    @Override // defpackage.z83
                    public final Object n(Object obj4) {
                        int i7 = i6;
                        mm7 mm7Var2 = mm7.a;
                        int i8 = iW;
                        tl5 tl5Var = tl5VarE;
                        sl5 sl5Var = (sl5) obj4;
                        switch (i7) {
                            case 0:
                                sl5Var.i(tl5Var, -i8, 0, 0.0f);
                                break;
                            default:
                                sl5Var.i(tl5Var, 0, -i8, 0.0f);
                                break;
                        }
                        return mm7Var2;
                    }
                });
            case 5:
                vn4 vn4Var2 = (vn4) obj;
                final int iW2 = vn4Var2.W(10.0f);
                int i7 = iW2 * 2;
                final tl5 tl5VarE2 = ((nn4) obj2).e(jn1.i(0, i7, ((in1) obj3).a));
                return vn4Var2.p0(tl5VarE2.U, tl5VarE2.V - i7, lr2Var, new z83() { // from class: k2
                    @Override // defpackage.z83
                    public final Object n(Object obj4) {
                        int i8 = i2;
                        mm7 mm7Var2 = mm7.a;
                        int i9 = iW2;
                        tl5 tl5Var = tl5VarE2;
                        sl5 sl5Var = (sl5) obj4;
                        switch (i8) {
                            case 0:
                                sl5Var.i(tl5Var, -i9, 0, 0.0f);
                                break;
                            default:
                                sl5Var.i(tl5Var, 0, -i9, 0.0f);
                                break;
                        }
                        return mm7Var2;
                    }
                });
            case 6:
                q74 q74Var2 = (q74) obj;
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                q74Var2.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ra3Var5.f(q74Var2) ? 4 : 2;
                }
                if (ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    lu4 lu4VarD4 = hi0.d(ro3.i0, q74.b(q74Var2, nt6.p(iu4Var, 3)));
                    String strC3 = p6a.c(R.string.accessibility_warning_desctiption, ra3Var5);
                    i07 i07Var3 = jn4.a;
                    nc7.b(strC3, lu4VarD4, ((hn4) ra3Var5.j(i07Var3)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 1, false, 0, 0, hd7.a(((hn4) ra3Var5.j(i07Var3)).b.j, 0L, 0L, null, null, 0L, 0L, null, null, vc4.c, 14680063), ra3Var5, 0, 384, 125944);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 7:
                ra3 ra3Var6 = (ra3) obj2;
                ((Integer) obj3).getClass();
                ((lu4) obj).getClass();
                ra3Var6.a0(773256116);
                Object objO2 = ra3Var6.O();
                if (objO2 == lo8Var) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        vl2.g();
                        objO2 = vl2.b((String) ok7.x.getValue());
                    } else {
                        objO2 = null;
                    }
                    ra3Var6.k0(objO2);
                }
                RuntimeShader runtimeShaderA = vl2.a(objO2);
                boolean zH = ra3Var6.h(runtimeShaderA) | ra3Var6.c(1.5f);
                Object objO3 = ra3Var6.O();
                Object obj4 = objO3;
                if (zH || objO3 == lo8Var) {
                    fb1 fb1Var = new fb1(runtimeShaderA, z ? 1 : 0);
                    ra3Var6.k0(fb1Var);
                    obj4 = fb1Var;
                }
                lu4 lu4VarB = j89.b(iu4Var, (z83) obj4);
                ra3Var6.p(false);
                return lu4VarB;
            case 8:
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var7.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.dialog_card_type_discard, ra3Var7), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var7, 0, 0, 262142);
                } else {
                    ra3Var7.U();
                }
                return mm7Var;
            case 9:
                ra3 ra3Var8 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var8.R(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.accessibility_go_to_settings, ra3Var8), null, 0L, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ra3Var8, 0, 24960, 241662);
                } else {
                    ra3Var8.U();
                }
                return mm7Var;
            case 10:
                ra3 ra3Var9 = (ra3) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var9.R(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.accessibility_warning_contact_support, ra3Var9), null, 0L, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, null, ra3Var9, 0, 0, 261118);
                } else {
                    ra3Var9.U();
                }
                return mm7Var;
            case 11:
                ra3 ra3Var10 = (ra3) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var10.R(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.global_close_screen, ra3Var10), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var10, 0, 0, 262142);
                } else {
                    ra3Var10.U();
                }
                return mm7Var;
            case 12:
                ra3 ra3Var11 = (ra3) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var11.R(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    ia9.b(mk5Var, ra3Var11, 6);
                } else {
                    ra3Var11.U();
                }
                return mm7Var;
            case 13:
                ra3 ra3Var12 = (ra3) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var12.R(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    ia9.b(mk5Var2, ra3Var12, 6);
                } else {
                    ra3Var12.U();
                }
                return mm7Var;
            case 14:
                ra3 ra3Var13 = (ra3) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((s70) obj).getClass();
                if (!ra3Var13.R(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    ra3Var13.U();
                }
                return mm7Var;
            case 15:
                ra3 ra3Var14 = (ra3) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var14.R(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC4 = p6a.c(R.string.settings_capsule_colors, ra3Var14);
                    i07 i07Var4 = jn4.a;
                    nc7.b(strC4, lu4VarM, ((hn4) ra3Var14.j(i07Var4)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var14.j(i07Var4)).b.h, ra3Var14, 0, 0, 131064);
                } else {
                    ra3Var14.U();
                }
                return mm7Var;
            case 16:
                ra3 ra3Var15 = (ra3) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var15.R(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    lu4 lu4VarM2 = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC5 = p6a.c(R.string.settings_capsule_animations, ra3Var15);
                    i07 i07Var5 = jn4.a;
                    nc7.b(strC5, lu4VarM2, ((hn4) ra3Var15.j(i07Var5)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var15.j(i07Var5)).b.h, ra3Var15, 0, 0, 131064);
                } else {
                    ra3Var15.U();
                }
                return mm7Var;
            case 17:
                ra3 ra3Var16 = (ra3) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var16.R(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    lu4 lu4VarM3 = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC6 = p6a.c(R.string.settings_capsule_behavior, ra3Var16);
                    i07 i07Var6 = jn4.a;
                    nc7.b(strC6, lu4VarM3, ((hn4) ra3Var16.j(i07Var6)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var16.j(i07Var6)).b.h, ra3Var16, 0, 0, 131064);
                } else {
                    ra3Var16.U();
                }
                return mm7Var;
            case 18:
                ra3 ra3Var17 = (ra3) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var17.R(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    lu4 lu4VarM4 = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC7 = p6a.c(R.string.app_settings_capsule_haptic, ra3Var17);
                    i07 i07Var7 = jn4.a;
                    nc7.b(strC7, lu4VarM4, ((hn4) ra3Var17.j(i07Var7)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var17.j(i07Var7)).b.h, ra3Var17, 0, 0, 131064);
                } else {
                    ra3Var17.U();
                }
                return mm7Var;
            case 19:
                ra3 ra3Var18 = (ra3) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var18.R(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    lu4 lu4VarM5 = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC8 = p6a.c(R.string.capsule_visibility_group, ra3Var18);
                    i07 i07Var8 = jn4.a;
                    nc7.b(strC8, lu4VarM5, ((hn4) ra3Var18.j(i07Var8)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var18.j(i07Var8)).b.h, ra3Var18, 0, 0, 131064);
                } else {
                    ra3Var18.U();
                }
                return mm7Var;
            case 20:
                ra3 ra3Var19 = (ra3) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var19.R(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    lu4 lu4VarM6 = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC9 = p6a.c(R.string.settings_capsule_shizuku, ra3Var19);
                    i07 i07Var9 = jn4.a;
                    nc7.b(strC9, lu4VarM6, ((hn4) ra3Var19.j(i07Var9)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var19.j(i07Var9)).b.h, ra3Var19, 0, 0, 131064);
                } else {
                    ra3Var19.U();
                }
                return mm7Var;
            case 21:
                ra3 ra3Var20 = (ra3) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var20.R(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    wf7.a(ze9.m(iu4.b, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.capsule_visibility_apps, null, null, null, ra3Var20, 0, 28);
                } else {
                    ra3Var20.U();
                }
                return mm7Var;
            case 22:
                ra3 ra3Var21 = (ra3) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var21.R(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    ia9.b(mk5Var, ra3Var21, 6);
                } else {
                    ra3Var21.U();
                }
                return mm7Var;
            case 23:
                ra3 ra3Var22 = (ra3) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var22.R(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    ia9.b(mk5Var2, ra3Var22, 6);
                } else {
                    ra3Var22.U();
                }
                return mm7Var;
            case 24:
                ra3 ra3Var23 = (ra3) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var23.R(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    wf7.a(ze9.m(iu4.b, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.choose_application, kr2.U, null, null, ra3Var23, 384, 24);
                } else {
                    ra3Var23.U();
                }
                return mm7Var;
            case 25:
                ra3 ra3Var24 = (ra3) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var24.R(iIntValue23 & 1, (iIntValue23 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.dialog_dismis, ra3Var24), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var24, 0, 0, 262142);
                } else {
                    ra3Var24.U();
                }
                return mm7Var;
            case 26:
                ra3 ra3Var25 = (ra3) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var25.R(iIntValue24 & 1, (iIntValue24 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.dialog_confirm, ra3Var25), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var25, 0, 0, 262142);
                } else {
                    ra3Var25.U();
                }
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ra3 ra3Var26 = (ra3) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var26.R(iIntValue25 & 1, (iIntValue25 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.dialog_dismis, ra3Var26), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var26, 0, 0, 262142);
                } else {
                    ra3Var26.U();
                }
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ra3 ra3Var27 = (ra3) obj2;
                int iIntValue26 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var27.R(iIntValue26 & 1, (iIntValue26 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.dialog_confirm, ra3Var27), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var27, 0, 0, 262142);
                } else {
                    ra3Var27.U();
                }
                return mm7Var;
            default:
                ra3 ra3Var28 = (ra3) obj2;
                int iIntValue27 = ((Integer) obj3).intValue();
                ((s70) obj).getClass();
                if (!ra3Var28.R(iIntValue27 & 1, (iIntValue27 & 17) != 16)) {
                    ra3Var28.U();
                }
                return mm7Var;
        }
    }
}
