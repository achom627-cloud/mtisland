package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class br3 implements p93 {
    public final /* synthetic */ ArrayList U;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ dt7 Z;
    public final /* synthetic */ dr3 a0;
    public final /* synthetic */ qz6 b0;

    public br3(ArrayList arrayList, qz6 qz6Var, long j, long j2, long j3, dt7 dt7Var, dr3 dr3Var, qz6 qz6Var2) {
        this.U = arrayList;
        this.V = qz6Var;
        this.W = j;
        this.X = j2;
        this.Y = j3;
        this.Z = dt7Var;
        this.a0 = dr3Var;
        this.b0 = qz6Var2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:103:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:105:0x030e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0311  */
    /* JADX WARN: Code duplicated, block: B:109:0x0320  */
    /* JADX WARN: Code duplicated, block: B:111:0x0324  */
    /* JADX WARN: Code duplicated, block: B:113:0x0336  */
    /* JADX WARN: Code duplicated, block: B:115:0x033c  */
    /* JADX WARN: Code duplicated, block: B:120:0x038f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0386 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0205  */
    /* JADX WARN: Code duplicated, block: B:75:0x0210  */
    /* JADX WARN: Code duplicated, block: B:79:0x024c  */
    /* JADX WARN: Code duplicated, block: B:82:0x025d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0260  */
    /* JADX WARN: Code duplicated, block: B:89:0x027d  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:94:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:97:0x02d7  */
    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        String str;
        lo8 lo8Var;
        br3 br3Var;
        lj ljVar;
        lj ljVar2;
        lj ljVar3;
        Object zq3Var;
        Object objO;
        boolean z;
        String str2;
        dt7 dt7Var;
        boolean zH;
        Object objO2;
        boolean z2;
        dr3 dr3Var;
        boolean zH2;
        Object objO3;
        e04 e04Var;
        boolean z3;
        String str3;
        boolean zF;
        Object objO4;
        wm4 wm4Var;
        boolean z4;
        qz6 qz6Var;
        int i2;
        boolean z5;
        zg5 zg5VarB;
        vm4 vm4Var;
        kt3 kt3Var;
        float f;
        br3 br3Var2 = this;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        q74 q74Var = (q74) obj;
        int iIntValue = ((Number) obj2).intValue();
        ra3 ra3Var = (ra3) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (ra3Var.f(q74Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ra3Var.d(iIntValue) ? 32 : 16;
        }
        boolean zR = ra3Var.R(i & 1, (i & 147) != 146);
        mm7 mm7Var = mm7.a;
        if (!zR) {
            ra3Var.U();
            return mm7Var;
        }
        List list = (List) br3Var2.U.get(iIntValue);
        ra3Var.a0(-1435714839);
        int size = 5 - list.size();
        ArrayList arrayList = new ArrayList(size);
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= size) {
                break;
            }
            arrayList.add(null);
            i3++;
        }
        ArrayList arrayListU = df1.U(list, arrayList);
        iu4 iu4Var = iu4.b;
        lu4 lu4VarK = ze9.k(nt6.c(iu4Var, 1.0f), 16.0f, 0.0f, 2);
        float f2 = 0.0f;
        f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
        int iHashCode = Long.hashCode(ra3Var.T);
        qk5 qk5VarL = ra3Var.l();
        lu4 lu4VarD = x29.d(ra3Var, lu4VarK);
        qk1.h.getClass();
        ra3Var.e0();
        boolean z6 = ra3Var.S;
        e04 e04Var2 = u64.M0;
        if (z6) {
            ra3Var.k(e04Var2);
        } else {
            ra3Var.n0();
        }
        t58.e(xj1Var4, ra3Var, f96VarA);
        t58.e(xj1Var3, ra3Var, qk5VarL);
        hi0.r(iHashCode, ra3Var, xj1Var2, ra3Var);
        t58.e(xj1Var, ra3Var, lu4VarD);
        ra3Var.a0(-1013063780);
        int size2 = arrayListU.size();
        int i4 = 0;
        while (i4 < size2) {
            int i5 = i4 + 1;
            tm4 tm4Var = (tm4) arrayListU.get(i4);
            Object objO5 = ra3Var.O();
            lo8 lo8Var2 = wk1.a;
            if (objO5 == lo8Var2) {
                objO5 = a5a.k(Boolean.TRUE);
                ra3Var.k0(objO5);
            }
            oy4 oy4Var = (oy4) objO5;
            boolean zD = oz3.d(tm4Var != null ? tm4Var.a : str, br3Var2.V.getValue());
            Object objO6 = ra3Var.O();
            e04 e04Var3 = e04Var2;
            long j = br3Var2.W;
            if (objO6 == lo8Var2) {
                objO6 = at6.a(zD ? j : ef1.i);
                ra3Var.k0(objO6);
            }
            lj ljVar4 = (lj) objO6;
            ArrayList arrayList2 = arrayListU;
            Object objO7 = ra3Var.O();
            xj1 xj1Var5 = xj1Var;
            xj1 xj1Var6 = xj1Var2;
            long j2 = br3Var2.Y;
            xj1 xj1Var7 = xj1Var3;
            xj1 xj1Var8 = xj1Var4;
            long j3 = br3Var2.X;
            if (objO7 == lo8Var2) {
                objO7 = at6.a(zD ? j3 : j2);
                ra3Var.k0(objO7);
            }
            lj ljVar5 = (lj) objO7;
            int i6 = size2;
            Object objO8 = ra3Var.O();
            if (objO8 == lo8Var2) {
                objO8 = pk4.a(f2);
                ra3Var.k0(objO8);
            }
            lj ljVar6 = (lj) objO8;
            iu4 iu4Var2 = iu4Var;
            Object objO9 = ra3Var.O();
            if (objO9 == lo8Var2) {
                if (zD) {
                    f = st6.d;
                } else {
                    int i7 = st6.a;
                    f = 24.0f;
                }
                objO9 = new lj(new ch2(f), hv9.c, null, 12);
                ra3Var.k0(objO9);
            }
            lj ljVar7 = (lj) objO9;
            s86 s86VarB = t86.b(((ch2) ljVar7.e()).U);
            Boolean boolValueOf = Boolean.valueOf(zD);
            boolean zE = ra3Var.e(j2) | ra3Var.e(j3) | ra3Var.g(zD) | ra3Var.h(ljVar6) | ra3Var.h(ljVar7) | ra3Var.h(ljVar4) | ra3Var.e(j) | ra3Var.h(ljVar5);
            Object objO10 = ra3Var.O();
            if (zE) {
                lo8Var = lo8Var2;
            } else {
                lo8Var = lo8Var2;
                if (objO10 != lo8Var) {
                    zq3Var = objO10;
                    ljVar = ljVar5;
                    ljVar2 = ljVar6;
                    ljVar3 = ljVar4;
                    br3Var = this;
                }
                f79.c((n93) zq3Var, ra3Var, boolValueOf);
                objO = ra3Var.O();
                if (objO == lo8Var) {
                    z = false;
                    str2 = null;
                    objO = new ar3(oy4Var, null, 0);
                    ra3Var.k0(objO);
                } else {
                    z = false;
                    str2 = null;
                }
                mm7 mm7Var2 = mm7Var;
                f79.c((n93) objO, ra3Var, mm7Var2);
                lu4 lu4VarD2 = r48.d(ln8.e(t18.b(1.0f, new k74(1.0f, true), z), s86VarB), ((ef1) ljVar3.e()).a, ej9.a);
                boolean zH3 = ra3Var.h(tm4Var);
                dt7Var = br3Var.Z;
                zH = zH3 | ra3Var.h(dt7Var);
                objO2 = ra3Var.O();
                if (zH || objO2 == lo8Var) {
                    objO2 = new jr(6, tm4Var, dt7Var);
                    ra3Var.k0(objO2);
                }
                lu4 lu4VarK2 = x79.k(lu4VarD2, (x83) objO2);
                if (tm4Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zH4 = ra3Var.h(tm4Var) | ra3Var.h(dt7Var);
                dr3Var = br3Var.a0;
                zH2 = zH4 | ra3Var.h(dr3Var);
                objO3 = ra3Var.O();
                if (zH2 || objO3 == lo8Var) {
                    objO3 = new h5(2, tm4Var, dt7Var, dr3Var);
                    ra3Var.k0(objO3);
                }
                lu4 lu4VarB = u58.b(lu4VarK2, z2, null, null, (x83) objO3, 14);
                sn4 sn4VarD = o70.d(ro3.Z, false);
                int iHashCode2 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL2 = ra3Var.l();
                lu4 lu4VarD3 = x29.d(ra3Var, lu4VarB);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    e04Var = e04Var3;
                    ra3Var.k(e04Var);
                } else {
                    e04Var = e04Var3;
                    ra3Var.n0();
                }
                t58.e(xj1Var8, ra3Var, sn4VarD);
                t58.e(xj1Var7, ra3Var, qk5VarL2);
                hi0.r(iHashCode2, ra3Var, xj1Var6, ra3Var);
                t58.e(xj1Var5, ra3Var, lu4VarD3);
                if (tm4Var != null) {
                    str3 = tm4Var.a;
                    ra3Var.a0(160675368);
                    zF = ra3Var.f(str3);
                    objO4 = ra3Var.O();
                    if (zF || objO4 == lo8Var) {
                        objO4 = xm4.a(str3);
                        ra3Var.k0(objO4);
                    }
                    wm4Var = (wm4) objO4;
                    z4 = wm4Var instanceof vm4;
                    qz6Var = br3Var.b0;
                    if (z4) {
                        ra3Var.a0(1806307339);
                        vm4Var = (vm4) wm4Var;
                        if (((Number) qz6Var.getValue()).intValue() == 0) {
                            kt3Var = vm4Var.a;
                        } else {
                            kt3Var = vm4Var.b;
                        }
                        zg5VarB = do8.d(kt3Var, ra3Var);
                        z5 = false;
                        ra3Var.p(false);
                    } else {
                        if (wm4Var instanceof um4) {
                            throw j33.c(1806304359, ra3Var, false);
                        }
                        ra3Var.a0(161151001);
                        if (((Number) qz6Var.getValue()).intValue() == 0) {
                            i2 = ((um4) wm4Var).a;
                        } else {
                            i2 = ((um4) wm4Var).b;
                        }
                        z5 = false;
                        zg5VarB = r89.b(i2, ra3Var, 0);
                        ra3Var.p(false);
                    }
                    iu4Var2 = iu4Var2;
                    zg5 zg5Var = zg5VarB;
                    z3 = true;
                    uq3.b(zg5Var, str3, ny9.d(nt6.i(iu4Var2, 24.0f), ((Number) ljVar2.e()).floatValue()), ((ef1) ljVar.e()).a, ra3Var, 8, 0);
                    ra3Var.p(z5);
                } else {
                    z3 = true;
                    ra3Var.a0(162106297);
                    ra3Var.p(false);
                }
                ra3Var.p(z3);
                f2 = f2;
                br3Var2 = br3Var;
                xj1Var3 = xj1Var7;
                xj1Var4 = xj1Var8;
                i4 = i5;
                str = str2;
                e04Var2 = e04Var;
                arrayListU = arrayList2;
                xj1Var = xj1Var5;
                xj1Var2 = xj1Var6;
                size2 = i6;
                iu4Var = iu4Var2;
                mm7Var = mm7Var2;
            }
            br3Var = this;
            ljVar = ljVar5;
            ljVar2 = ljVar6;
            ljVar3 = ljVar4;
            zq3Var = new zq3(oy4Var, zD, ljVar2, ljVar7, ljVar3, br3Var.W, ljVar, br3Var.X, br3Var.Y, null);
            ra3Var.k0(zq3Var);
            f79.c((n93) zq3Var, ra3Var, boolValueOf);
            objO = ra3Var.O();
            if (objO == lo8Var) {
                z = false;
                str2 = null;
                objO = new ar3(oy4Var, null, 0);
                ra3Var.k0(objO);
            } else {
                z = false;
                str2 = null;
            }
            mm7 mm7Var3 = mm7Var;
            f79.c((n93) objO, ra3Var, mm7Var3);
            lu4 lu4VarD4 = r48.d(ln8.e(t18.b(1.0f, new k74(1.0f, true), z), s86VarB), ((ef1) ljVar3.e()).a, ej9.a);
            boolean zH5 = ra3Var.h(tm4Var);
            dt7Var = br3Var.Z;
            zH = zH5 | ra3Var.h(dt7Var);
            objO2 = ra3Var.O();
            if (zH) {
                objO2 = new jr(6, tm4Var, dt7Var);
                ra3Var.k0(objO2);
            } else {
                objO2 = new jr(6, tm4Var, dt7Var);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarK3 = x79.k(lu4VarD4, (x83) objO2);
            if (tm4Var != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zH6 = ra3Var.h(tm4Var) | ra3Var.h(dt7Var);
            dr3Var = br3Var.a0;
            zH2 = zH6 | ra3Var.h(dr3Var);
            objO3 = ra3Var.O();
            if (zH2) {
                objO3 = new h5(2, tm4Var, dt7Var, dr3Var);
                ra3Var.k0(objO3);
            } else {
                objO3 = new h5(2, tm4Var, dt7Var, dr3Var);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarB2 = u58.b(lu4VarK3, z2, null, null, (x83) objO3, 14);
            sn4 sn4VarD2 = o70.d(ro3.Z, false);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD5 = x29.d(ra3Var, lu4VarB2);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                e04Var = e04Var3;
                ra3Var.k(e04Var);
            } else {
                e04Var = e04Var3;
                ra3Var.n0();
            }
            t58.e(xj1Var8, ra3Var, sn4VarD2);
            t58.e(xj1Var7, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var6, ra3Var);
            t58.e(xj1Var5, ra3Var, lu4VarD5);
            if (tm4Var != null) {
                str3 = tm4Var.a;
                ra3Var.a0(160675368);
                zF = ra3Var.f(str3);
                objO4 = ra3Var.O();
                if (zF) {
                    objO4 = xm4.a(str3);
                    ra3Var.k0(objO4);
                } else {
                    objO4 = xm4.a(str3);
                    ra3Var.k0(objO4);
                }
                wm4Var = (wm4) objO4;
                z4 = wm4Var instanceof vm4;
                qz6Var = br3Var.b0;
                if (z4) {
                    ra3Var.a0(1806307339);
                    vm4Var = (vm4) wm4Var;
                    if (((Number) qz6Var.getValue()).intValue() == 0) {
                        kt3Var = vm4Var.a;
                    } else {
                        kt3Var = vm4Var.b;
                    }
                    zg5VarB = do8.d(kt3Var, ra3Var);
                    z5 = false;
                    ra3Var.p(false);
                } else {
                    if (wm4Var instanceof um4) {
                        throw j33.c(1806304359, ra3Var, false);
                    }
                    ra3Var.a0(161151001);
                    if (((Number) qz6Var.getValue()).intValue() == 0) {
                        i2 = ((um4) wm4Var).a;
                    } else {
                        i2 = ((um4) wm4Var).b;
                    }
                    z5 = false;
                    zg5VarB = r89.b(i2, ra3Var, 0);
                    ra3Var.p(false);
                }
                iu4Var2 = iu4Var2;
                zg5 zg5Var2 = zg5VarB;
                z3 = true;
                uq3.b(zg5Var2, str3, ny9.d(nt6.i(iu4Var2, 24.0f), ((Number) ljVar2.e()).floatValue()), ((ef1) ljVar.e()).a, ra3Var, 8, 0);
                ra3Var.p(z5);
            } else {
                z3 = true;
                ra3Var.a0(162106297);
                ra3Var.p(false);
            }
            ra3Var.p(z3);
            f2 = f2;
            br3Var2 = br3Var;
            xj1Var3 = xj1Var7;
            xj1Var4 = xj1Var8;
            i4 = i5;
            str = str2;
            e04Var2 = e04Var;
            arrayListU = arrayList2;
            xj1Var = xj1Var5;
            xj1Var2 = xj1Var6;
            size2 = i6;
            iu4Var = iu4Var2;
            mm7Var = mm7Var3;
        }
        mm7 mm7Var4 = mm7Var;
        uq1.s(ra3Var, false, true, false);
        return mm7Var4;
    }
}
