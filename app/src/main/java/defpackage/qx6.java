package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qx6 {
    public static final long a = jaa.f(14);
    public static final long b = jaa.f(0);
    public static final long c = ef1.i;
    public static final cc7 d;

    static {
        long j = ef1.b;
        d = j != 16 ? new mg1(j) : bc7.a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0171  */
    /* JADX WARN: Code duplicated, block: B:106:0x0176 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x0186  */
    /* JADX WARN: Code duplicated, block: B:115:0x018b  */
    /* JADX WARN: Code duplicated, block: B:116:0x018e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0192  */
    /* JADX WARN: Code duplicated, block: B:119:0x0195  */
    /* JADX WARN: Code duplicated, block: B:121:0x0199  */
    /* JADX WARN: Code duplicated, block: B:122:0x019c  */
    /* JADX WARN: Code duplicated, block: B:124:0x019f  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:137:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:142:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:149:0x01df  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0112  */
    /* JADX WARN: Code duplicated, block: B:82:0x0116  */
    /* JADX WARN: Code duplicated, block: B:84:0x0125  */
    /* JADX WARN: Code duplicated, block: B:85:0x012b  */
    /* JADX WARN: Code duplicated, block: B:86:0x012d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0133  */
    /* JADX WARN: Code duplicated, block: B:89:0x013d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0142  */
    /* JADX WARN: Code duplicated, block: B:93:0x0146  */
    /* JADX WARN: Code duplicated, block: B:96:0x0154  */
    public static final px6 a(px6 px6Var, long j, x80 x80Var, float f, long j2, n63 n63Var, j63 j63Var, k63 k63Var, n53 n53Var, String str, long j3, v10 v10Var, dc7 dc7Var, kf4 kf4Var, long j4, ga7 ga7Var, io6 io6Var, jm5 jm5Var, mj2 mj2Var) {
        v10 v10Var2;
        io6 io6Var2;
        jm5 jm5Var2;
        mj2 mj2Var2;
        bc7 bc7Var;
        cc7 mg1Var;
        cc7 cc7Var;
        boolean z;
        long j5;
        n63 n63Var2;
        j63 j63Var2;
        dc7 dc7Var2;
        kf4 kf4Var2;
        long j6;
        ga7 ga7Var2;
        io6 io6Var3;
        jm5 jm5Var3;
        long jB;
        k63 k63Var2 = k63Var;
        n53 n53Var2 = n53Var;
        String str2 = str;
        long j7 = j3;
        ld7[] ld7VarArr = kd7.b;
        long j8 = j2 & 1095216660480L;
        if ((j8 == 0 || kd7.a(j2, px6Var.b)) && ((x80Var != null || j == 16 || ef1.d(j, px6Var.a.a())) && ((j63Var == null || j63Var.equals(px6Var.d)) && ((n63Var == null || n63Var.equals(px6Var.c)) && ((n53Var2 == null || n53Var2 == px6Var.f) && (((j7 & 1095216660480L) == 0 || kd7.a(j7, px6Var.h)) && ((ga7Var == null || ga7Var.equals(px6Var.m)) && oz3.d(x80Var, px6Var.a.b()) && ((x80Var == null || f == px6Var.a.c()) && ((k63Var2 == null || k63Var2.equals(px6Var.e)) && (str2 == null || str2.equals(px6Var.g))))))))))) {
            if (v10Var != null) {
                v10Var2 = v10Var;
                if (v10Var2.equals(px6Var.i)) {
                }
                bc7Var = bc7.a;
                if (x80Var != null) {
                    if (x80Var instanceof ex6) {
                        jB = j9a.b(f, ((ex6) x80Var).a);
                        if (jB != 16) {
                            mg1Var = new mg1(jB);
                        } else {
                            mg1Var = bc7Var;
                        }
                    } else {
                        if (!(x80Var instanceof go6)) {
                            ev2.m();
                            return null;
                        }
                        mg1Var = new z80((go6) x80Var, f);
                    }
                } else if (j != 16) {
                    mg1Var = new mg1(j);
                } else {
                    mg1Var = bc7Var;
                }
                cc7Var = px6Var.a;
                cc7Var.getClass();
                z = mg1Var instanceof z80;
                if (!z && (cc7Var instanceof z80)) {
                    z80 z80Var = (z80) mg1Var;
                    go6 go6Var = z80Var.a;
                    float f2 = z80Var.b;
                    if (Float.isNaN(f2)) {
                        f2 = ((z80) cc7Var).b;
                    }
                    mg1Var = new z80(go6Var, f2);
                } else if ((z || (cc7Var instanceof z80)) && ((!z && (cc7Var instanceof z80)) || mg1Var.equals(bc7Var))) {
                }
                if (n53Var2 == null) {
                    n53Var2 = px6Var.f;
                }
                if (j8 == 0) {
                    j5 = px6Var.b;
                } else {
                    j5 = j2;
                }
                if (n63Var == null) {
                    n63Var2 = px6Var.c;
                } else {
                    n63Var2 = n63Var;
                }
                if (j63Var == null) {
                    j63Var2 = px6Var.d;
                } else {
                    j63Var2 = j63Var;
                }
                if (k63Var2 == null) {
                    k63Var2 = px6Var.e;
                }
                if (str2 == null) {
                    str2 = px6Var.g;
                }
                if ((j7 & 1095216660480L) == 0) {
                    j7 = px6Var.h;
                }
                if (v10Var2 == null) {
                    v10Var2 = px6Var.i;
                }
                if (dc7Var == null) {
                    dc7Var2 = px6Var.j;
                } else {
                    dc7Var2 = dc7Var;
                }
                long j9 = j5;
                if (kf4Var == null) {
                    kf4Var2 = px6Var.k;
                } else {
                    kf4Var2 = kf4Var;
                }
                if (j4 != 16) {
                    j6 = j4;
                } else {
                    j6 = px6Var.l;
                }
                long j10 = j6;
                if (ga7Var == null) {
                    ga7Var2 = px6Var.m;
                } else {
                    ga7Var2 = ga7Var;
                }
                if (io6Var2 == null) {
                    io6Var3 = px6Var.n;
                } else {
                    io6Var3 = io6Var2;
                }
                jm5Var3 = px6Var.o;
                if (jm5Var3 == null) {
                    jm5Var3 = jm5Var2;
                }
                if (mj2Var2 == null) {
                    mj2Var2 = px6Var.p;
                }
                return new px6(mg1Var, j9, n63Var2, j63Var2, k63Var2, n53Var2, str2, j7, v10Var2, dc7Var2, kf4Var2, j10, ga7Var2, io6Var3, jm5Var3, mj2Var2);
            }
            v10Var2 = v10Var;
            if (dc7Var == null || dc7Var.equals(px6Var.j)) {
                if (kf4Var == null || kf4Var.equals(px6Var.k)) {
                    if (j4 == 16 || ef1.d(j4, px6Var.l)) {
                        io6Var2 = io6Var;
                        if (io6Var2 == null || io6Var2.equals(px6Var.n)) {
                            jm5Var2 = jm5Var;
                            if (jm5Var2 == null || jm5Var2.equals(px6Var.o)) {
                                mj2Var2 = mj2Var;
                                if (mj2Var2 == null || mj2Var2.equals(px6Var.p)) {
                                    return px6Var;
                                }
                            }
                        }
                        mj2Var2 = mj2Var;
                    }
                    jm5Var2 = jm5Var;
                    mj2Var2 = mj2Var;
                }
            }
            bc7Var = bc7.a;
            if (x80Var != null) {
                if (x80Var instanceof ex6) {
                    jB = j9a.b(f, ((ex6) x80Var).a);
                    if (jB != 16) {
                        mg1Var = new mg1(jB);
                    } else {
                        mg1Var = bc7Var;
                    }
                } else {
                    if (!(x80Var instanceof go6)) {
                        ev2.m();
                        return null;
                    }
                    mg1Var = new z80((go6) x80Var, f);
                }
            } else if (j != 16) {
                mg1Var = new mg1(j);
            } else {
                mg1Var = bc7Var;
            }
            cc7Var = px6Var.a;
            cc7Var.getClass();
            z = mg1Var instanceof z80;
            if (!z) {
                mg1Var = z ? cc7Var : cc7Var;
            } else if (z) {
            }
            if (n53Var2 == null) {
                n53Var2 = px6Var.f;
            }
            if (j8 == 0) {
                j5 = px6Var.b;
            } else {
                j5 = j2;
            }
            if (n63Var == null) {
                n63Var2 = px6Var.c;
            } else {
                n63Var2 = n63Var;
            }
            if (j63Var == null) {
                j63Var2 = px6Var.d;
            } else {
                j63Var2 = j63Var;
            }
            if (k63Var2 == null) {
                k63Var2 = px6Var.e;
            }
            if (str2 == null) {
                str2 = px6Var.g;
            }
            if ((j7 & 1095216660480L) == 0) {
                j7 = px6Var.h;
            }
            if (v10Var2 == null) {
                v10Var2 = px6Var.i;
            }
            if (dc7Var == null) {
                dc7Var2 = px6Var.j;
            } else {
                dc7Var2 = dc7Var;
            }
            long j11 = j5;
            if (kf4Var == null) {
                kf4Var2 = px6Var.k;
            } else {
                kf4Var2 = kf4Var;
            }
            if (j4 != 16) {
                j6 = j4;
            } else {
                j6 = px6Var.l;
            }
            long j12 = j6;
            if (ga7Var == null) {
                ga7Var2 = px6Var.m;
            } else {
                ga7Var2 = ga7Var;
            }
            if (io6Var2 == null) {
                io6Var3 = px6Var.n;
            } else {
                io6Var3 = io6Var2;
            }
            jm5Var3 = px6Var.o;
            if (jm5Var3 == null) {
                jm5Var3 = jm5Var2;
            }
            if (mj2Var2 == null) {
                mj2Var2 = px6Var.p;
            }
            return new px6(mg1Var, j11, n63Var2, j63Var2, k63Var2, n53Var2, str2, j7, v10Var2, dc7Var2, kf4Var2, j12, ga7Var2, io6Var3, jm5Var3, mj2Var2);
        }
        v10Var2 = v10Var;
        io6Var2 = io6Var;
        jm5Var2 = jm5Var;
        mj2Var2 = mj2Var;
        bc7Var = bc7.a;
        if (x80Var != null) {
            if (x80Var instanceof ex6) {
                jB = j9a.b(f, ((ex6) x80Var).a);
                if (jB != 16) {
                    mg1Var = new mg1(jB);
                } else {
                    mg1Var = bc7Var;
                }
            } else {
                if (!(x80Var instanceof go6)) {
                    ev2.m();
                    return null;
                }
                mg1Var = new z80((go6) x80Var, f);
            }
        } else if (j != 16) {
            mg1Var = new mg1(j);
        } else {
            mg1Var = bc7Var;
        }
        cc7Var = px6Var.a;
        cc7Var.getClass();
        z = mg1Var instanceof z80;
        if (!z) {
            if (z) {
            }
        } else if (z) {
        }
        if (n53Var2 == null) {
            n53Var2 = px6Var.f;
        }
        if (j8 == 0) {
            j5 = px6Var.b;
        } else {
            j5 = j2;
        }
        if (n63Var == null) {
            n63Var2 = px6Var.c;
        } else {
            n63Var2 = n63Var;
        }
        if (j63Var == null) {
            j63Var2 = px6Var.d;
        } else {
            j63Var2 = j63Var;
        }
        if (k63Var2 == null) {
            k63Var2 = px6Var.e;
        }
        if (str2 == null) {
            str2 = px6Var.g;
        }
        if ((j7 & 1095216660480L) == 0) {
            j7 = px6Var.h;
        }
        if (v10Var2 == null) {
            v10Var2 = px6Var.i;
        }
        if (dc7Var == null) {
            dc7Var2 = px6Var.j;
        } else {
            dc7Var2 = dc7Var;
        }
        long j13 = j5;
        if (kf4Var == null) {
            kf4Var2 = px6Var.k;
        } else {
            kf4Var2 = kf4Var;
        }
        if (j4 != 16) {
            j6 = j4;
        } else {
            j6 = px6Var.l;
        }
        long j14 = j6;
        if (ga7Var == null) {
            ga7Var2 = px6Var.m;
        } else {
            ga7Var2 = ga7Var;
        }
        if (io6Var2 == null) {
            io6Var3 = px6Var.n;
        } else {
            io6Var3 = io6Var2;
        }
        jm5Var3 = px6Var.o;
        if (jm5Var3 == null) {
            jm5Var3 = jm5Var2;
        }
        if (mj2Var2 == null) {
            mj2Var2 = px6Var.p;
        }
        return new px6(mg1Var, j13, n63Var2, j63Var2, k63Var2, n53Var2, str2, j7, v10Var2, dc7Var2, kf4Var2, j14, ga7Var2, io6Var3, jm5Var3, mj2Var2);
    }

    public static final Object b(Object obj, Object obj2, float f) {
        return ((double) f) < 0.5d ? obj : obj2;
    }

    public static final long c(long j, long j2, float f) {
        ld7[] ld7VarArr = kd7.b;
        long j3 = j & 1095216660480L;
        if (j3 == 0 || (1095216660480L & j2) == 0) {
            return ((kd7) b(new kd7(j), new kd7(j2), f)).a;
        }
        jaa.b(j, j2);
        return jaa.g(q58.e(kd7.c(j), kd7.c(j2), f), j3);
    }
}
