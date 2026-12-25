package defpackage;

import android.os.Build;
import com.pryshedko.mtisland.R;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xj1 implements n93 {
    public final /* synthetic */ int U;

    public /* synthetic */ xj1(int i) {
        this.U = 18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v115 */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36, types: [ku4] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41, types: [ku4] */
    /* JADX WARN: Type inference failed for: r1v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [ty4] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [ty4] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        rh1 rh1Var;
        int i = this.U;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    lu4 lu4VarP = nt6.p(nt6.p(iu4Var, 3), 2);
                    String strC = p6a.c(R.string.add_application_search, ra3Var2);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarP, ((hn4) ra3Var2.j(i07Var)).a.A, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.g, ra3Var2, 48, 0, 131064);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                }
                return mm7Var;
            case 3:
                ((u64) ((qk1) obj)).e0((lu4) obj2);
                return mm7Var;
            case 4:
                ml1 ml1Var = (ml1) obj2;
                u64 u64Var = (u64) ((qk1) obj);
                u64Var.v0 = ml1Var;
                gb gbVar = u64Var.z0;
                i07 i07Var2 = ol1.h;
                qk5 qk5Var = (qk5) ml1Var;
                qk5Var.getClass();
                u64Var.a0((dc2) h39.c(qk5Var, i07Var2));
                qk5 qk5Var2 = (qk5) ml1Var;
                d64 d64Var = (d64) h39.c(qk5Var2, ol1.n);
                if (u64Var.t0 != d64Var) {
                    u64Var.t0 = d64Var;
                    u64Var.F();
                    u64 u64VarU = u64Var.u();
                    if (u64VarU != null) {
                        u64VarU.C();
                    } else {
                        of5 of5Var = u64Var.h0;
                        if (of5Var != null) {
                            ((uc) of5Var).invalidate();
                        }
                    }
                    u64Var.E();
                    for (ku4 ku4Var = (ku4) gbVar.g; ku4Var != null; ku4Var = ku4Var.Z) {
                        ku4Var.E0();
                    }
                }
                u64Var.f0((yt7) h39.c(qk5Var2, ol1.t));
                ku4 ku4Var2 = (ku4) gbVar.g;
                if ((ku4Var2.X & 32768) != 0) {
                    while (ku4Var2 != null) {
                        if ((ku4Var2.W & 32768) != 0) {
                            ?? B = ku4Var2;
                            ?? ty4Var = 0;
                            while (B != 0) {
                                if (B instanceof kl1) {
                                    ku4 ku4Var3 = ((ku4) ((kl1) B)).U;
                                    if (ku4Var3.h0) {
                                        a45.c(ku4Var3);
                                    } else {
                                        ku4Var3.d0 = true;
                                    }
                                } else if ((B.W & 32768) != 0 && (B instanceof qb2)) {
                                    ku4 ku4Var4 = ((qb2) B).j0;
                                    int i2 = 0;
                                    B = B;
                                    ty4Var = ty4Var;
                                    while (ku4Var4 != null) {
                                        if ((ku4Var4.W & 32768) != 0) {
                                            i2++;
                                            ty4Var = ty4Var;
                                            if (i2 == 1) {
                                                B = ku4Var4;
                                            } else {
                                                if (ty4Var == 0) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (B != 0) {
                                                    ty4Var.c(B);
                                                    B = 0;
                                                }
                                                ty4Var.c(ku4Var4);
                                            }
                                        }
                                        ku4Var4 = ku4Var4.Z;
                                        B = B;
                                        ty4Var = ty4Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                B = x99.b(ty4Var);
                            }
                        }
                        if ((ku4Var2.X & 32768) != 0) {
                            ku4Var2 = ku4Var2.Z;
                        }
                    }
                }
                return mm7Var;
            case 5:
                ((u64) ((qk1) obj)).d0((sn4) obj2);
                return mm7Var;
            case 6:
                ((Integer) obj2).getClass();
                ((u64) ((qk1) obj)).getClass();
                return mm7Var;
            case 7:
                xq1 xq1Var = (xq1) obj;
                vq1 vq1Var = (vq1) obj2;
                xq1Var.getClass();
                vq1Var.getClass();
                xq1 xq1VarD0 = xq1Var.d0(vq1Var.getKey());
                gr2 gr2Var = gr2.U;
                if (xq1VarD0 == gr2Var) {
                    return vq1Var;
                }
                sv4 sv4Var = sv4.W;
                zq1 zq1Var = (zq1) xq1VarD0.Q(sv4Var);
                if (zq1Var == null) {
                    rh1Var = new rh1(vq1Var, xq1VarD0);
                } else {
                    xq1 xq1VarD1 = xq1VarD0.d0(sv4Var);
                    if (xq1VarD1 == gr2Var) {
                        return new rh1(zq1Var, vq1Var);
                    }
                    rh1Var = new rh1(zq1Var, new rh1(vq1Var, xq1VarD1));
                }
                return rh1Var;
            case 8:
                return ((xq1) obj).F((vq1) obj2);
            case 9:
                return ((xq1) obj).F((vq1) obj2);
            case 10:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 11:
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    lu4 lu4VarP2 = nt6.p(nt6.p(iu4Var, 3), 2);
                    String strC2 = p6a.c(R.string.intent_action_name, ra3Var4);
                    i07 i07Var3 = jn4.a;
                    nc7.b(strC2, lu4VarP2, ((hn4) ra3Var4.j(i07Var3)).a.A, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var4.j(i07Var3)).b.k, ra3Var4, 48, 0, 131064);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 12:
                tq4 tq4Var = (tq4) obj;
                Throwable cancellationException = (Throwable) obj2;
                tq4Var.getClass();
                ei1 ei1Var = tq4Var.b;
                if (cancellationException == null) {
                    cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                ei1Var.y0(cancellationException);
                return mm7Var;
            case 13:
                v92 v92Var = (v92) obj2;
                return qz8.l(Integer.valueOf(v92Var.k()), Float.valueOf(xu9.b(((fi5) v92Var.d.Y).i(), -0.5f, 0.5f)), Integer.valueOf(v92Var.m()));
            case 14:
                int iIntValue5 = ((Integer) obj).intValue();
                k21 k21Var = (k21) obj2;
                k21Var.getClass();
                List list = zk2.a;
                return hg9.g(k21Var, zk2.c((es4) zk2.a.get(iIntValue5), !(Build.VERSION.SDK_INT >= 33)));
            case 15:
                int iIntValue6 = ((Integer) obj).intValue();
                nv2 nv2Var = (nv2) obj2;
                nv2Var.getClass();
                List list2 = zk2.a;
                return hg9.h(nv2Var, zk2.c((es4) zk2.a.get(iIntValue6), !(Build.VERSION.SDK_INT >= 33)));
            case 16:
                return Boolean.valueOf(oz3.d(obj, obj2));
            case 17:
                ((Integer) obj).intValue();
                dh6 dh6Var = (dh6) obj2;
                dh6Var.getClass();
                return Integer.valueOf(dh6Var.a);
            case 18:
                ((Integer) obj2).getClass();
                x1a.a(hv9.j(7), (ra3) obj);
                return mm7Var;
            case 19:
                return u2a.e(0.7f, 400.0f, null, 4);
            case 20:
                ((Integer) obj).intValue();
                k21 k21Var2 = (k21) obj2;
                k21Var2.getClass();
                return Long.valueOf(k21Var2.a);
            case 21:
                int iIntValue7 = ((Integer) obj2).intValue();
                ((yo3) obj).getClass();
                return Long.valueOf(rz5.V.h() + Math.min((long) (Math.pow(2.0d, iIntValue7 - 1) * 1000.0d), 60000L));
            case 22:
                ((zo3) obj).getClass();
                ((no3) obj2).getClass();
                return mm7Var;
            case 23:
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (ra3Var5.R(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    lu4 lu4VarJ = nt6.j(ee9.a(40.0f, 40.0f), iu4Var);
                    sn4 sn4VarD = o70.d(ro3.Z, false);
                    int iHashCode = Long.hashCode(ra3Var5.T);
                    qk5 qk5VarL = ra3Var5.l();
                    lu4 lu4VarD = x29.d(ra3Var5, lu4VarJ);
                    qk1.h.getClass();
                    ra3Var5.e0();
                    if (ra3Var5.S) {
                        ra3Var5.k(u64.M0);
                    } else {
                        ra3Var5.n0();
                    }
                    t58.e(m7a.a0, ra3Var5, sn4VarD);
                    t58.e(m7a.Z, ra3Var5, qk5VarL);
                    t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode));
                    t58.d(ra3Var5);
                    t58.e(m7a.Y, ra3Var5, lu4VarD);
                    j33.r(0, n19.a, ra3Var5, true);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 24:
                v94 v94Var = (v94) obj2;
                return qz8.l(Integer.valueOf(v94Var.h()), Integer.valueOf(v94Var.i()));
            case 25:
                Map mapE = ((aa4) obj2).e();
                if (mapE.isEmpty()) {
                    return null;
                }
                return mapE;
            case 26:
                ra4 ra4Var = ((va4) obj2).c;
                return qz8.l((int[]) ra4Var.d, (int[]) ra4Var.e);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ra3 ra3Var6 = (ra3) obj;
                ((Integer) obj2).getClass();
                ra3Var6.a0(-511854661);
                WeakHashMap weakHashMap = cz7.w;
                sc4 sc4Var = new sc4(g68.f(ra3Var6).l, 48);
                ra3Var6.p(false);
                return sc4Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return (du4) ((cu4) obj2).b.g.getValue();
            default:
                ((lj2) obj).getClass();
                return mm7Var;
        }
    }

    public /* synthetic */ xj1(int i, byte b) {
        this.U = i;
    }
}
