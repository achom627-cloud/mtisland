package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ws0 {
    public static final ns1 a = new ns1(0.3f, 0.0f, 0.2f, 1.0f);
    public static final ns1 b = new ns1(0.45f, 0.0f, 0.55f, 1.0f);

    public static final float a(float f, float f2, float f3, float f4, float[] fArr, int i) {
        float f5 = f * f4;
        float f6 = f2 * f4;
        return xu9.b(uq1.z((float) Math.sin((f3 * 1.6f) + ((f5 * 1.7f) - (f6 * 0.9f)) + fArr[i + 2]), 0.3f, (((float) Math.sin((((f6 * 1.6f) + (((-f) * f4) * 1.1f)) - (f3 * 0.8f)) + fArr[i + 1])) * 0.7f) + ((float) Math.sin((f3 * 1.1f) + (0.45f * f6) + f5 + fArr[i])), 0.8f), -1.0f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0243  */
    /* JADX WARN: Code duplicated, block: B:102:0x0247  */
    /* JADX WARN: Code duplicated, block: B:55:0x015f A[PHI: r9
      0x015f: PHI (r9v15 rz5) = (r9v10 rz5), (r9v16 rz5) binds: [B:54:0x015d, B:50:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0190  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01de  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e4 A[PHI: r0
      0x01e4: PHI (r0v18 x83) = (r0v14 x83), (r0v19 x83) binds: [B:78:0x01e2, B:74:0x01db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x0200  */
    /* JADX WARN: Code duplicated, block: B:89:0x0206 A[PHI: r15
      0x0206: PHI (r15v6 int) = (r15v3 int), (r15v7 int) binds: [B:88:0x0204, B:86:0x01fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0209  */
    /* JADX WARN: Code duplicated, block: B:93:0x022f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0235  */
    public static final lu4 b(lu4 lu4Var, x83 x83Var, t13 t13Var, boolean z, ra3 ra3Var, int i, int i2) {
        rz5 rz5Var;
        boolean z2;
        boolean zH;
        Object objO;
        lj ljVar;
        t13 t13Var2;
        lj ljVar2;
        lj ljVar3;
        oy4 oy4Var;
        oy4 oy4Var2;
        boolean z3;
        x83 x83Var2;
        boolean z4;
        int i3;
        boolean z5;
        boolean zH2;
        Object objO2;
        lu4Var.getClass();
        x83Var.getClass();
        t13Var.getClass();
        long j = ((hn4) ra3Var.j(jn4.a)).a.a;
        ns1 ns1Var = mn1.a;
        boolean z6 = (i2 & 16) != 0 ? ((ed0) ra3Var.j(xq7.c)).Q : z;
        oy4 oy4VarN = a5a.n(new ef1(j), ra3Var);
        Object objO3 = ra3Var.O();
        Object obj = wk1.a;
        if (objO3 == obj) {
            objO3 = pk4.a(0.0f);
            ra3Var.k0(objO3);
        }
        lj ljVar4 = (lj) objO3;
        Object objO4 = ra3Var.O();
        if (objO4 == obj) {
            objO4 = pk4.a(0.0f);
            ra3Var.k0(objO4);
        }
        lj ljVar5 = (lj) objO4;
        Object objO5 = ra3Var.O();
        if (objO5 == obj) {
            objO5 = pk4.a(0.0f);
            ra3Var.k0(objO5);
        }
        lj ljVar6 = (lj) objO5;
        Object objO6 = ra3Var.O();
        if (objO6 == obj) {
            objO6 = j33.g(1.0f, ra3Var);
        }
        fi5 fi5Var = (fi5) objO6;
        Object objO7 = ra3Var.O();
        if (objO7 == obj) {
            objO7 = a5a.k(Boolean.TRUE);
            ra3Var.k0(objO7);
        }
        oy4 oy4Var3 = (oy4) objO7;
        Object objO8 = ra3Var.O();
        if (objO8 == obj) {
            objO8 = a5a.k(vz0.e(j, true));
            ra3Var.k0(objO8);
        }
        oy4 oy4Var4 = (oy4) objO8;
        Object objO9 = ra3Var.O();
        if (objO9 == obj) {
            objO9 = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO9);
        }
        oy4 oy4Var5 = (oy4) objO9;
        Object objO10 = ra3Var.O();
        if (objO10 == obj) {
            objO10 = vu9.b(System.nanoTime());
            ra3Var.k0(objO10);
        }
        rz5 rz5Var2 = (rz5) objO10;
        Object objO11 = ra3Var.O();
        if (objO11 == obj) {
            objO11 = a5a.k(new wh3(rz5Var2));
            ra3Var.k0(objO11);
        }
        oy4 oy4Var6 = (oy4) objO11;
        Object objO12 = ra3Var.O();
        Object obj2 = objO12;
        if (objO12 == obj) {
            uh3 uh3Var = new uh3();
            uh3Var.a = new float[512];
            uh3Var.b = new float[512];
            uh3Var.c = new float[512];
            uh3Var.d = new float[512];
            uh3Var.g = -1.0f;
            uh3Var.h = -1.0f;
            uh3Var.i = -1.0f;
            ra3Var.k0(uh3Var);
            obj2 = uh3Var;
        }
        uh3 uh3Var2 = (uh3) obj2;
        Object objO13 = ra3Var.O();
        if (objO13 == obj) {
            objO13 = new vh3();
            ra3Var.k0(objO13);
        }
        vh3 vh3Var = (vh3) objO13;
        Boolean boolValueOf = Boolean.valueOf(z6);
        boolean zH3 = ra3Var.h(ljVar5) | ((((i & 896) ^ 384) > 256 && ra3Var.h(t13Var)) || (i & 384) == 256) | ra3Var.f(oy4VarN) | ra3Var.h(rz5Var2);
        if (((3670016 & i) ^ 1572864) > 1048576) {
            rz5Var = rz5Var2;
            if (ra3Var.e(750L)) {
                z2 = true;
            }
            int i4 = (458752 & i) ^ 196608;
            zH = z2 | zH3 | ra3Var.h(ljVar4) | ra3Var.h(ljVar6) | ((i4 <= 131072 && ra3Var.g(z6)) || (i & 196608) == 131072);
            objO = ra3Var.O();
            if (!zH || objO == obj) {
                ljVar = ljVar4;
                t13Var2 = t13Var;
                ljVar2 = ljVar5;
                ljVar3 = ljVar6;
                rz5 rz5Var3 = rz5Var;
                oy4Var = oy4Var5;
                oy4Var2 = oy4Var4;
                z3 = true;
                Object vs0Var = new vs0(t13Var2, rz5Var3, ljVar2, ljVar, ljVar3, oy4Var, oy4Var3, oy4VarN, oy4Var2, oy4Var6, fi5Var, z6, null);
                ra3Var.k0(vs0Var);
                objO = vs0Var;
            } else {
                t13Var2 = t13Var;
                ljVar = ljVar4;
                ljVar2 = ljVar5;
                ljVar3 = ljVar6;
                oy4Var = oy4Var5;
                oy4Var2 = oy4Var4;
                z3 = true;
            }
            f79.d(t13Var2, boolValueOf, (n93) objO, ra3Var);
            if (((i & 112) ^ 48) > 32) {
                x83Var2 = x83Var;
                if (!ra3Var.f(x83Var2)) {
                    z4 = z3;
                }
                if (((i & 57344) ^ 24576) > 16384 || !ra3Var.c(40.0f)) {
                    i3 = i;
                    if ((i3 & 24576) != 16384) {
                        z5 = false;
                    }
                    zH2 = z4 | z5 | ra3Var.h(uh3Var2) | ra3Var.h(vh3Var) | ra3Var.h(ljVar) | ra3Var.h(ljVar2) | ra3Var.h(ljVar3) | (((i4 <= 131072 && ra3Var.g(z6)) || (i3 & 196608) == 131072) ? z3 : false);
                    objO2 = ra3Var.O();
                    if (zH2 || objO2 == obj) {
                        Object ss0Var = new ss0(x83Var2, uh3Var2, vh3Var, ljVar, ljVar2, ljVar3, z6, oy4Var, oy4Var2, oy4Var3, oy4Var6, fi5Var);
                        ra3Var.k0(ss0Var);
                        objO2 = ss0Var;
                    }
                    return d79.b(lu4Var, (z83) objO2);
                }
                i3 = i;
                z5 = z3;
                zH2 = z4 | z5 | ra3Var.h(uh3Var2) | ra3Var.h(vh3Var) | ra3Var.h(ljVar) | ra3Var.h(ljVar2) | ra3Var.h(ljVar3) | (((i4 <= 131072 && ra3Var.g(z6)) || (i3 & 196608) == 131072) ? z3 : false);
                objO2 = ra3Var.O();
                if (zH2) {
                    Object ss0Var2 = new ss0(x83Var2, uh3Var2, vh3Var, ljVar, ljVar2, ljVar3, z6, oy4Var, oy4Var2, oy4Var3, oy4Var6, fi5Var);
                    ra3Var.k0(ss0Var2);
                    objO2 = ss0Var2;
                } else {
                    Object ss0Var3 = new ss0(x83Var2, uh3Var2, vh3Var, ljVar, ljVar2, ljVar3, z6, oy4Var, oy4Var2, oy4Var3, oy4Var6, fi5Var);
                    ra3Var.k0(ss0Var3);
                    objO2 = ss0Var3;
                }
                return d79.b(lu4Var, (z83) objO2);
            }
            x83Var2 = x83Var;
            if ((i & 48) == 32) {
                z4 = z3;
            } else {
                z4 = false;
            }
            if (((i & 57344) ^ 24576) > 16384) {
                i3 = i;
                if ((i3 & 24576) != 16384) {
                    z5 = z3;
                } else {
                    z5 = false;
                }
            } else {
                i3 = i;
                if ((i3 & 24576) != 16384) {
                    z5 = z3;
                } else {
                    z5 = false;
                }
            }
            zH2 = z4 | z5 | ra3Var.h(uh3Var2) | ra3Var.h(vh3Var) | ra3Var.h(ljVar) | ra3Var.h(ljVar2) | ra3Var.h(ljVar3) | (((i4 <= 131072 && ra3Var.g(z6)) || (i3 & 196608) == 131072) ? z3 : false);
            objO2 = ra3Var.O();
            if (zH2) {
                Object ss0Var4 = new ss0(x83Var2, uh3Var2, vh3Var, ljVar, ljVar2, ljVar3, z6, oy4Var, oy4Var2, oy4Var3, oy4Var6, fi5Var);
                ra3Var.k0(ss0Var4);
                objO2 = ss0Var4;
            } else {
                Object ss0Var5 = new ss0(x83Var2, uh3Var2, vh3Var, ljVar, ljVar2, ljVar3, z6, oy4Var, oy4Var2, oy4Var3, oy4Var6, fi5Var);
                ra3Var.k0(ss0Var5);
                objO2 = ss0Var5;
            }
            return d79.b(lu4Var, (z83) objO2);
        }
        rz5Var = rz5Var2;
        if ((i & 1572864) == 1048576) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i5 = (458752 & i) ^ 196608;
        zH = z2 | zH3 | ra3Var.h(ljVar4) | ra3Var.h(ljVar6) | ((i5 <= 131072 && ra3Var.g(z6)) || (i & 196608) == 131072);
        objO = ra3Var.O();
        if (zH) {
            ljVar = ljVar4;
            t13Var2 = t13Var;
            ljVar2 = ljVar5;
            ljVar3 = ljVar6;
            rz5 rz5Var4 = rz5Var;
            oy4Var = oy4Var5;
            oy4Var2 = oy4Var4;
            z3 = true;
            Object vs0Var2 = new vs0(t13Var2, rz5Var4, ljVar2, ljVar, ljVar3, oy4Var, oy4Var3, oy4VarN, oy4Var2, oy4Var6, fi5Var, z6, null);
            ra3Var.k0(vs0Var2);
            objO = vs0Var2;
        } else {
            ljVar = ljVar4;
            t13Var2 = t13Var;
            ljVar2 = ljVar5;
            ljVar3 = ljVar6;
            rz5 rz5Var5 = rz5Var;
            oy4Var = oy4Var5;
            oy4Var2 = oy4Var4;
            z3 = true;
            Object vs0Var3 = new vs0(t13Var2, rz5Var5, ljVar2, ljVar, ljVar3, oy4Var, oy4Var3, oy4VarN, oy4Var2, oy4Var6, fi5Var, z6, null);
            ra3Var.k0(vs0Var3);
            objO = vs0Var3;
        }
        f79.d(t13Var2, boolValueOf, (n93) objO, ra3Var);
        if (((i & 112) ^ 48) > 32) {
            x83Var2 = x83Var;
            if (!ra3Var.f(x83Var2)) {
                z4 = z3;
            }
            if (((i & 57344) ^ 24576) > 16384) {
                i3 = i;
                if ((i3 & 24576) != 16384) {
                    z5 = z3;
                } else {
                    z5 = false;
                }
            } else {
                i3 = i;
                if ((i3 & 24576) != 16384) {
                    z5 = z3;
                } else {
                    z5 = false;
                }
            }
            zH2 = z4 | z5 | ra3Var.h(uh3Var2) | ra3Var.h(vh3Var) | ra3Var.h(ljVar) | ra3Var.h(ljVar2) | ra3Var.h(ljVar3) | (((i5 <= 131072 && ra3Var.g(z6)) || (i3 & 196608) == 131072) ? z3 : false);
            objO2 = ra3Var.O();
            if (zH2) {
                Object ss0Var6 = new ss0(x83Var2, uh3Var2, vh3Var, ljVar, ljVar2, ljVar3, z6, oy4Var, oy4Var2, oy4Var3, oy4Var6, fi5Var);
                ra3Var.k0(ss0Var6);
                objO2 = ss0Var6;
            } else {
                Object ss0Var7 = new ss0(x83Var2, uh3Var2, vh3Var, ljVar, ljVar2, ljVar3, z6, oy4Var, oy4Var2, oy4Var3, oy4Var6, fi5Var);
                ra3Var.k0(ss0Var7);
                objO2 = ss0Var7;
            }
            return d79.b(lu4Var, (z83) objO2);
        }
        x83Var2 = x83Var;
        if ((i & 48) == 32) {
            z4 = z3;
        } else {
            z4 = false;
        }
        if (((i & 57344) ^ 24576) > 16384) {
            i3 = i;
            if ((i3 & 24576) != 16384) {
                z5 = z3;
            } else {
                z5 = false;
            }
        } else {
            i3 = i;
            if ((i3 & 24576) != 16384) {
                z5 = z3;
            } else {
                z5 = false;
            }
        }
        zH2 = z4 | z5 | ra3Var.h(uh3Var2) | ra3Var.h(vh3Var) | ra3Var.h(ljVar) | ra3Var.h(ljVar2) | ra3Var.h(ljVar3) | (((i5 <= 131072 && ra3Var.g(z6)) || (i3 & 196608) == 131072) ? z3 : false);
        objO2 = ra3Var.O();
        if (zH2) {
            Object ss0Var8 = new ss0(x83Var2, uh3Var2, vh3Var, ljVar, ljVar2, ljVar3, z6, oy4Var, oy4Var2, oy4Var3, oy4Var6, fi5Var);
            ra3Var.k0(ss0Var8);
            objO2 = ss0Var8;
        } else {
            Object ss0Var9 = new ss0(x83Var2, uh3Var2, vh3Var, ljVar, ljVar2, ljVar3, z6, oy4Var, oy4Var2, oy4Var3, oy4Var6, fi5Var);
            ra3Var.k0(ss0Var9);
            objO2 = ss0Var9;
        }
        return d79.b(lu4Var, (z83) objO2);
    }
}
