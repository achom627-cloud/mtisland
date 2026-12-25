package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kr0 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ kr0(kb7 kb7Var, boolean z, nx4 nx4Var) {
        this.U = 6;
        this.W = kb7Var;
        this.V = z;
        this.X = nx4Var;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0285  */
    /* JADX WARN: Code duplicated, block: B:176:0x0437  */
    /* JADX WARN: Code duplicated, block: B:84:0x0221  */
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        hd7 hd7Var;
        Integer num;
        String str;
        long jG;
        boolean z;
        boolean z2;
        int i = this.U;
        int i2 = 3;
        iu4 iu4Var = iu4.b;
        int i3 = 2;
        boolean z3 = this.V;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.X;
        Object obj5 = this.W;
        switch (i) {
            case 0:
                String str2 = (String) obj5;
                hd7 hd7Var2 = (hd7) obj4;
                px6 px6Var = hd7Var2.a;
                u70 u70Var = (u70) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                u70Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ra3Var.f(u70Var) ? 4 : 2;
                }
                if (ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    wc7 wc7VarC = caa.c(ra3Var);
                    dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
                    long j = u70Var.b;
                    boolean zD = ra3Var.d(in1.h(j)) | ra3Var.f(str2) | ra3Var.f(hd7Var2) | ra3Var.f(wc7VarC) | ra3Var.f(dc2Var);
                    Object objO = ra3Var.O();
                    if (zD || objO == lo8Var) {
                        Iterator it = r27.Q(str2, new char[]{' '}).iterator();
                        if (it.hasNext()) {
                            hd7Var = hd7Var2;
                            wc7 wc7Var = wc7VarC;
                            Integer numValueOf = Integer.valueOf((int) (wc7.a(wc7VarC, (String) it.next(), hd7Var, 1, 0L, 996).c >> 32));
                            while (it.hasNext()) {
                                wc7 wc7Var2 = wc7Var;
                                String str3 = str2;
                                Integer numValueOf2 = Integer.valueOf((int) (wc7.a(wc7Var2, (String) it.next(), hd7Var, 1, 0L, 996).c >> 32));
                                if (numValueOf.compareTo(numValueOf2) < 0) {
                                    numValueOf = numValueOf2;
                                }
                                wc7Var = wc7Var2;
                                str2 = str3;
                            }
                            num = numValueOf;
                        } else {
                            num = null;
                            hd7Var = hd7Var2;
                        }
                        str = str2;
                        int iIntValue2 = num != null ? num.intValue() : 0;
                        float fH = in1.h(j) * 0.94f;
                        if (in1.d(j)) {
                            float f = iIntValue2;
                            if (f <= fH) {
                                jG = px6Var.b;
                            } else {
                                jG = jaa.g(((float) Math.floor(kd7.c(dc2Var.s0((dc2Var.k0(px6Var.b) * fH) / f)) / 0.5f)) * 0.5f, 4294967296L);
                            }
                        } else {
                            jG = px6Var.b;
                        }
                        objO = new kd7(jG);
                        ra3Var.k0(objO);
                    } else {
                        hd7Var = hd7Var2;
                        str = str2;
                    }
                    i5a.a(str, null, hd7Var, 0, false, z3 ? 1 : 2, 0, new vv(jaa.f(9), jaa.g(Math.max(9.0f, kd7.c(((kd7) objO).a)), 4294967296L), jaa.g(0.5f, 4294967296L)), ra3Var, 0, 442);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                w7 w7Var = (w7) obj5;
                oy4 oy4Var = (oy4) obj4;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var2.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ev6 ev6Var = ((y31) oy4Var.getValue()).a.h;
                    boolean z4 = ((y31) oy4Var.getValue()).a.e == dv6.W;
                    boolean zH = ra3Var2.h(w7Var);
                    Object objO2 = ra3Var2.O();
                    if (zH || objO2 == lo8Var) {
                        objO2 = new r7(w7Var, 20);
                        ra3Var2.k0(objO2);
                    }
                    p58.d(ev6Var, z4, this.V, (z83) objO2, ra3Var2, 0, 0);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                List list = (List) obj5;
                qc3 qc3Var = (qc3) obj4;
                q74 q74Var = (q74) obj;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                q74Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ra3Var3.f(q74Var) ? 4 : 2;
                }
                if (ra3Var3.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    if (!z3) {
                        int size = list != null ? list.size() : 0;
                        float f2 = gn1.a;
                        z = size >= 2;
                    }
                    lu4 lu4VarA = q74.a(q74Var, iu4Var);
                    boolean zH2 = ra3Var3.h(qc3Var);
                    Object objO3 = ra3Var3.O();
                    if (zH2 || objO3 == lo8Var) {
                        objO3 = new qr(qc3Var, i3);
                        ra3Var3.k0(objO3);
                    }
                    r58.a(0, (x83) objO3, ra3Var3, lu4VarA, z);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 3:
                List list2 = (List) obj5;
                p51 p51Var = (p51) obj4;
                q74 q74Var2 = (q74) obj;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                q74Var2.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ra3Var4.f(q74Var2) ? 4 : 2;
                }
                if (ra3Var4.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    if (z3) {
                        z2 = false;
                    } else {
                        int size2 = list2.size();
                        float f3 = gn1.a;
                        if (size2 >= 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    lu4 lu4VarA2 = q74.a(q74Var2, iu4Var);
                    boolean zH3 = ra3Var4.h(p51Var);
                    Object objO4 = ra3Var4.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new x41(p51Var, 1);
                        ra3Var4.k0(objO4);
                    }
                    r58.a(0, (x83) objO4, ra3Var4, lu4VarA2, z2);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 4:
                lu4 lu4Var = (lu4) obj5;
                ij1 ij1Var = (ij1) obj4;
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var5.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var5, 0);
                    int iHashCode = Long.hashCode(ra3Var5.T);
                    qk5 qk5VarL = ra3Var5.l();
                    lu4 lu4VarD = x29.d(ra3Var5, iu4Var);
                    qk1.h.getClass();
                    ra3Var5.e0();
                    if (ra3Var5.S) {
                        ra3Var5.k(u64.M0);
                    } else {
                        ra3Var5.n0();
                    }
                    t58.e(m7a.a0, ra3Var5, hh1VarA);
                    t58.e(m7a.Z, ra3Var5, qk5VarL);
                    t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode));
                    t58.d(ra3Var5);
                    t58.e(m7a.Y, ra3Var5, lu4VarD);
                    do4.b(ih1.a, this.V, lu4Var, null, null, null, i29.c(-1336726836, new kn6(ij1Var, i2), ra3Var5), ra3Var5, 1572870, 28);
                    ra3Var5.p(true);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 5:
                ((Integer) obj3).getClass();
                hu6.a.a((nx4) obj5, null, (xt6) obj4, this.V, 0L, (ra3) obj2, 196608, 18);
                return mm7Var;
            case 6:
                kb7 kb7Var = (kb7) obj5;
                ji5 ji5Var = kb7Var.f;
                nx4 nx4Var = (nx4) obj4;
                ra3 ra3Var6 = (ra3) obj2;
                ((Integer) obj3).getClass();
                ra3Var6.a0(-2137546592);
                boolean z5 = ((vd5) ji5Var.getValue()) == vd5.U || !(ra3Var6.j(ol1.n) == d64.V);
                boolean zF = ra3Var6.f(kb7Var);
                Object objO5 = ra3Var6.O();
                if (zF || objO5 == lo8Var) {
                    objO5 = new y97(3, kb7Var);
                    ra3Var6.k0(objO5);
                }
                oy4 oy4VarN = a5a.n((z83) objO5, ra3Var6);
                Object objO6 = ra3Var6.O();
                if (objO6 == lo8Var) {
                    ha2 ha2Var = new ha2(new sh(oy4VarN, 24));
                    ra3Var6.k0(ha2Var);
                    objO6 = ha2Var;
                }
                lf6 lf6Var = (lf6) objO6;
                boolean zF2 = ra3Var6.f(lf6Var) | ra3Var6.f(kb7Var);
                Object objO7 = ra3Var6.O();
                if (zF2 || objO7 == lo8Var) {
                    objO7 = new jb7(lf6Var, kb7Var);
                    ra3Var6.k0(objO7);
                }
                lu4 lu4VarB = gf6.b((jb7) objO7, (vd5) ji5Var.getValue(), z3 && kb7Var.b.i() != 0.0f, z5, nx4Var);
                ra3Var6.p(false);
                return lu4VarB;
            default:
                vj6 vj6Var = (vj6) obj5;
                oy4 oy4Var2 = (oy4) obj4;
                g96 g96Var = (g96) obj;
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                g96Var.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ra3Var7.f(g96Var) ? 4 : 2;
                }
                if (ra3Var7.R(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    lu4 lu4VarM = ze9.m(g96Var.a(iu4Var), 0.0f, 0.0f, 14.0f, 0.0f, 11);
                    boolean zG = ra3Var7.g(z3) | ra3Var7.h(vj6Var);
                    Object objO8 = ra3Var7.O();
                    if (zG || objO8 == lo8Var) {
                        objO8 = new lq0(z3, vj6Var, oy4Var2);
                        ra3Var7.k0(objO8);
                    }
                    cu1.i(0, (x83) objO8, ra3Var7, lu4VarM, z3);
                } else {
                    ra3Var7.U();
                }
                return mm7Var;
        }
    }

    public /* synthetic */ kr0(Object obj, Object obj2, boolean z, int i) {
        this.U = i;
        this.W = obj;
        this.X = obj2;
        this.V = z;
    }

    public /* synthetic */ kr0(boolean z, Object obj, Object obj2, int i) {
        this.U = i;
        this.V = z;
        this.W = obj;
        this.X = obj2;
    }
}
