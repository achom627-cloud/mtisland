package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z16 {
    public final jx3 a;
    public final uc b;
    public final cf c;
    public final se7 d;
    public final yx4 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public jc i;
    public long j;
    public final fa5 k;
    public final gy4 l;

    public z16(lx4 lx4Var, uc ucVar) {
        this.a = lx4Var;
        this.b = ucVar;
        cf cfVar = new cf(9, false);
        cfVar.W = new long[192];
        cfVar.X = new long[192];
        this.c = cfVar;
        this.d = new se7();
        this.e = new yx4();
        this.j = -1L;
        this.k = new fa5(8, this);
        this.l = new gy4();
    }

    public static boolean c(z35 z35Var) {
        nf5 nf5Var = z35Var.N0;
        return (nf5Var == null || s58.d(((vg3) nf5Var).b())) ? false : true;
    }

    public static boolean d(u64 u64Var) {
        return u64Var.a0 != -4;
    }

    public static long g(u64 u64Var) {
        gb gbVar = u64Var.z0;
        z35 z35Var = (z35) gbVar.e;
        long jD = 0;
        for (z35 z35Var2 = (bw3) gbVar.d; z35Var2 != null && z35Var2 != z35Var; z35Var2 = z35Var2.q0) {
            if (c(z35Var2)) {
                return 9223372034707292159L;
            }
            jD = lx3.d(jD, z35Var2.z0);
        }
        return jD;
    }

    public static void j(u64 u64Var) {
        if (!u64Var.W || c((z35) u64Var.z0.e)) {
            return;
        }
        u64Var.W = false;
        if (u64Var.Y) {
            u64Var.X = g(u64Var);
            u64Var.Y = false;
        }
        if (lx3.b(u64Var.X, 9223372034707292159L)) {
            return;
        }
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            j((u64) objArr[i2]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0242  */
    /* JADX WARN: Code duplicated, block: B:103:0x024b A[LOOP:11: B:102:0x0249->B:103:0x024b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0254 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0256 A[LOOP:9: B:95:0x0225->B:107:0x0256, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x025d A[ADDED_TO_REGION, LOOP:12: B:110:0x025d->B:111:0x025f, LOOP_START, PHI: r1
      0x025d: PHI (r1v9 re7) = (r1v8 re7), (r1v10 re7) binds: [B:109:0x025b, B:111:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x025f A[LOOP:12: B:110:0x025d->B:111:0x025f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x026c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0259 A[EDGE_INSN: B:136:0x0259->B:108:0x0259 BREAK  A[LOOP:9: B:95:0x0225->B:107:0x0256], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0259 A[EDGE_INSN: B:137:0x0259->B:108:0x0259 BREAK  A[LOOP:9: B:95:0x0225->B:107:0x0256], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x017f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0189 A[ADDED_TO_REGION, LOOP:7: B:73:0x0189->B:74:0x018b, LOOP_START, PHI: r3
      0x0189: PHI (r3v7 re7) = (r3v6 re7), (r3v8 re7) binds: [B:72:0x0187, B:74:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x018b A[LOOP:7: B:73:0x0189->B:74:0x018b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:88:0x0211  */
    /* JADX WARN: Code duplicated, block: B:92:0x0219  */
    /* JADX WARN: Code duplicated, block: B:94:0x0224  */
    /* JADX WARN: Code duplicated, block: B:97:0x0231  */
    /* JADX WARN: Code duplicated, block: B:99:0x023c  */
    public final void a() {
        boolean z;
        long j;
        int i;
        long j2;
        long j3;
        int i2;
        Object[] objArr;
        long[] jArr;
        int length;
        re7 re7Var;
        int i3;
        long j4;
        int i4;
        long j5;
        int i5;
        re7 re7Var2;
        long[] jArr2;
        long[] jArr3;
        int i6;
        int i7;
        int i8;
        long j6;
        long j7;
        float[] fArr;
        re7 re7Var3;
        long[] jArr4;
        long j8;
        long j9;
        jc jcVar = this.i;
        if (jcVar != null) {
            this.b.removeCallbacks(jcVar);
            this.i = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f;
        boolean z3 = z2 || this.g;
        cf cfVar = this.c;
        boolean z4 = true;
        se7 se7Var = this.d;
        if (z2) {
            this.f = false;
            yx4 yx4Var = this.e;
            Object[] objArr2 = yx4Var.a;
            int i9 = yx4Var.b;
            for (int i10 = 0; i10 < i9; i10++) {
                ((x83) objArr2[i10]).c();
            }
            long[] jArr5 = (long[]) cfVar.W;
            int i11 = cfVar.V;
            int i12 = 0;
            while (i12 < jArr5.length - 2 && i12 < i11) {
                long j10 = jArr5[i12 + 2];
                boolean z5 = z4;
                int i13 = i11;
                if ((((int) (j10 >> 60)) & 1) != 0) {
                    long j11 = jArr5[i12];
                    long j12 = jArr5[i12 + 1];
                    re7 re7Var4 = (re7) se7Var.a.b(((int) j10) & 33554431);
                    while (re7Var4 != null) {
                        re7 re7Var5 = re7Var4.d;
                        boolean z6 = z3;
                        long j13 = re7Var4.g;
                        boolean z7 = (jCurrentTimeMillis - j13 >= 0 || j13 == Long.MIN_VALUE) ? z5 : false;
                        re7Var4.e = j11;
                        re7Var4.f = j12;
                        if (z7) {
                            re7Var4.g = jCurrentTimeMillis;
                            j8 = j11;
                            j9 = j12;
                            re7Var4.a(j8, j9, se7Var.d, se7Var.e, se7Var.g);
                        } else {
                            j8 = j11;
                            j9 = j12;
                        }
                        re7Var4 = re7Var5;
                        j11 = j8;
                        j12 = j9;
                        z3 = z6;
                    }
                }
                i12 += 3;
                z4 = z5;
                i11 = i13;
                z3 = z3;
            }
            z = z3;
            j = 0;
            long[] jArr6 = (long[]) cfVar.W;
            int i14 = cfVar.V;
            for (int i15 = 0; i15 < jArr6.length - 2 && i15 < i14; i15 += 3) {
                int i16 = i15 + 2;
                jArr6[i16] = jArr6[i16] & (-1152921504606846977L);
            }
        } else {
            z = z3;
            j = 0;
        }
        if (this.g) {
            this.g = false;
            long j14 = se7Var.d;
            long j15 = se7Var.e;
            float[] fArr2 = se7Var.g;
            lx4 lx4Var = se7Var.a;
            j2 = 128;
            Object[] objArr3 = lx4Var.c;
            long[] jArr7 = lx4Var.a;
            int length2 = jArr7.length - 2;
            if (length2 >= 0) {
                int i17 = 0;
                int i18 = 8;
                j3 = 255;
                while (true) {
                    long j16 = j14;
                    long j17 = jArr7[i17];
                    int i19 = i18;
                    cfVar = cfVar;
                    if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i20 = 8 - ((~(i17 - length2)) >>> 31);
                        long j18 = j17;
                        int i21 = 0;
                        while (i21 < i20) {
                            if ((j18 & 255) < 128) {
                                re7 re7Var6 = (re7) objArr3[(i17 << 3) + i21];
                                while (re7Var6 != null) {
                                    se7Var.a(re7Var6, j16, j15, fArr2, jCurrentTimeMillis);
                                    re7Var6 = re7Var6.d;
                                    i19 = i19;
                                    jArr7 = jArr7;
                                }
                            }
                            long[] jArr8 = jArr7;
                            int i22 = i19;
                            j18 >>= i22;
                            i21++;
                            j16 = j16;
                            i19 = i22;
                            jArr7 = jArr8;
                        }
                        jArr4 = jArr7;
                        i = i19;
                        j14 = j16;
                        if (i20 != i) {
                            break;
                        }
                    } else {
                        jArr4 = jArr7;
                        i = i19;
                        j14 = j16;
                    }
                    if (i17 == length2) {
                        break;
                    }
                    i17++;
                    i18 = i;
                    cfVar = cfVar;
                    jArr7 = jArr4;
                }
            } else {
                i = 8;
            }
            if (z) {
                j6 = se7Var.d;
                j7 = se7Var.e;
                fArr = se7Var.g;
                re7Var3 = se7Var.b;
                if (re7Var3 != null) {
                    while (re7Var3 != null) {
                        u64 u64VarH = x99.h(re7Var3.b);
                        long jB = ((uc) x64.a(u64VarH)).getRectManager().b(u64VarH);
                        re7Var3.e = jB;
                        rn4 rn4Var = u64VarH.A0.p;
                        re7Var3.f = (((long) (rn4Var.U + ((int) (jB >> 32)))) << 32) | (((long) (rn4Var.V + ((int) (jB & 4294967295L)))) & 4294967295L);
                        se7Var.a(re7Var3, j6, j7, fArr, jCurrentTimeMillis);
                        re7Var3 = re7Var3.d;
                    }
                }
            }
            if (this.h) {
                i2 = 0;
                this.h = false;
                cf cfVar2 = cfVar;
                jArr2 = (long[]) cfVar2.W;
                int i23 = cfVar2.V;
                jArr3 = (long[]) cfVar2.X;
                i7 = 0;
                for (i6 = 0; i6 < jArr2.length - 2 && i7 < jArr3.length - 2 && i6 < i23; i6 += 3) {
                    i8 = i6 + 2;
                    if (jArr2[i8] != y16.a) {
                        jArr3[i7] = jArr2[i6];
                        jArr3[i7 + 1] = jArr2[i6 + 1];
                        jArr3[i7 + 2] = jArr2[i8];
                        i7 += 3;
                    }
                }
                cfVar2.V = i7;
                cfVar2.W = jArr3;
                cfVar2.X = jArr2;
            } else {
                i2 = 0;
            }
            if (se7Var.c <= jCurrentTimeMillis) {
                lx4 lx4Var2 = se7Var.a;
                objArr = lx4Var2.c;
                jArr = lx4Var2.a;
                length = jArr.length - 2;
                if (length >= 0) {
                    i3 = i2;
                    while (true) {
                        j4 = jArr[i3];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            i4 = 8 - ((~(i3 - length)) >>> 31);
                            j5 = j4;
                            for (i5 = i2; i5 < i4; i5++) {
                                if ((j5 & j3) < j2) {
                                    for (re7Var2 = (re7) objArr[(i3 << 3) + i5]; re7Var2 != null; re7Var2 = re7Var2.d) {
                                    }
                                }
                                j5 >>= i;
                            }
                            if (i4 == i) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                re7Var = se7Var.b;
                if (re7Var != null) {
                    while (re7Var != null) {
                        re7Var = re7Var.d;
                    }
                }
                se7Var.c = -1L;
            }
            if (se7Var.c > j) {
                k();
            }
        }
        i = 8;
        j2 = 128;
        j3 = 255;
        if (z) {
            j6 = se7Var.d;
            j7 = se7Var.e;
            fArr = se7Var.g;
            re7Var3 = se7Var.b;
            if (re7Var3 != null) {
                while (re7Var3 != null) {
                    u64 u64VarH2 = x99.h(re7Var3.b);
                    long jB2 = ((uc) x64.a(u64VarH2)).getRectManager().b(u64VarH2);
                    re7Var3.e = jB2;
                    rn4 rn4Var2 = u64VarH2.A0.p;
                    re7Var3.f = (((long) (rn4Var2.U + ((int) (jB2 >> 32)))) << 32) | (((long) (rn4Var2.V + ((int) (jB2 & 4294967295L)))) & 4294967295L);
                    se7Var.a(re7Var3, j6, j7, fArr, jCurrentTimeMillis);
                    re7Var3 = re7Var3.d;
                }
            }
        }
        if (this.h) {
            i2 = 0;
            this.h = false;
            cf cfVar3 = cfVar;
            jArr2 = (long[]) cfVar3.W;
            int i24 = cfVar3.V;
            jArr3 = (long[]) cfVar3.X;
            i7 = 0;
            while (i6 < jArr2.length - 2) {
                i8 = i6 + 2;
                if (jArr2[i8] != y16.a) {
                    jArr3[i7] = jArr2[i6];
                    jArr3[i7 + 1] = jArr2[i6 + 1];
                    jArr3[i7 + 2] = jArr2[i8];
                    i7 += 3;
                }
            }
            cfVar3.V = i7;
            cfVar3.W = jArr3;
            cfVar3.X = jArr2;
        } else {
            i2 = 0;
        }
        if (se7Var.c <= jCurrentTimeMillis) {
            lx4 lx4Var3 = se7Var.a;
            objArr = lx4Var3.c;
            jArr = lx4Var3.a;
            length = jArr.length - 2;
            if (length >= 0) {
                i3 = i2;
                while (true) {
                    j4 = jArr[i3];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        i4 = 8 - ((~(i3 - length)) >>> 31);
                        j5 = j4;
                        while (i5 < i4) {
                            if ((j5 & j3) < j2) {
                                while (re7Var2 != null) {
                                }
                            }
                            j5 >>= i;
                        }
                        if (i4 == i) {
                            break;
                            break;
                        } else {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
            re7Var = se7Var.b;
            if (re7Var != null) {
                while (re7Var != null) {
                    re7Var = re7Var.d;
                }
            }
            se7Var.c = -1L;
        }
        if (se7Var.c > j) {
            k();
        }
    }

    public final long b(u64 u64Var) {
        if (!d(u64Var)) {
            return 9223372034707292159L;
        }
        long j = ((long[]) this.c.W)[e(u64Var)];
        int i = (int) (j >> 32);
        return (((long) ((int) j)) & 4294967295L) | (((long) i) << 32);
    }

    public final int e(u64 u64Var) {
        int i = u64Var.a0;
        if (i != -4) {
            int i2 = u64Var.V;
            cf cfVar = this.c;
            long[] jArr = (long[]) cfVar.W;
            if (i < 0 || i >= cfVar.V - 2 || (((int) jArr[i + 2]) & 33554431) != (i2 & 33554431)) {
                int i3 = i2 & 33554431;
                int i4 = cfVar.V;
                int i5 = 0;
                while (true) {
                    if (i5 >= i4 - 2) {
                        i = -4;
                        break;
                    }
                    if ((((int) jArr[i5 + 2]) & 33554431) == i3) {
                        i = i5;
                        break;
                    }
                    i5 += 3;
                }
            }
        } else {
            i = -4;
            break;
        }
        if (i == -4) {
            vv3.a("LayoutNode " + u64Var.V + " not found in RectList");
        }
        u64Var.a0 = i;
        return i;
    }

    public final void f(u64 u64Var) {
        u64Var.W = true;
        gb gbVar = u64Var.z0;
        rn4 rn4Var = u64Var.A0.p;
        int iL0 = rn4Var.l0();
        float fJ0 = rn4Var.j0();
        gy4 gy4Var = this.l;
        gy4Var.b = 0.0f;
        gy4Var.c = 0.0f;
        gy4Var.d = iL0;
        gy4Var.e = fJ0;
        for (z35 z35Var = (z35) gbVar.e; z35Var != null; z35Var = z35Var.q0) {
            u64 u64Var2 = z35Var.o0;
            if (z35Var == ((z35) u64Var2.z0.e) && !u64Var2.W) {
                long jB = b(u64Var2);
                if (!lx3.b(jB, 9223372034707292159L)) {
                    gy4Var.c((((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L));
                    break;
                }
            }
            nf5 nf5Var = z35Var.N0;
            if (nf5Var != null) {
                float[] fArrB = ((vg3) nf5Var).b();
                if (!s58.d(fArrB)) {
                    mn4.c(fArrB, gy4Var);
                }
            }
            long j = z35Var.z0;
            gy4Var.c((4294967295L & ((long) Float.floatToRawIntBits((int) (j & 4294967295L)))) | (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32));
        }
        int i = (int) gy4Var.b;
        int i2 = (int) gy4Var.c;
        int i3 = (int) gy4Var.d;
        int i4 = (int) gy4Var.e;
        int i5 = u64Var.V;
        int i6 = u64Var.a0;
        cf cfVar = this.c;
        if (i6 != -4) {
            int iE = e(u64Var);
            long[] jArr = (long[]) cfVar.W;
            jArr[iE] = (((long) i) << 32) | (((long) i2) & 4294967295L);
            jArr[iE + 1] = (4294967295L & ((long) i4)) | (((long) i3) << 32);
            int i7 = iE + 2;
            long j2 = jArr[i7];
            jArr[i7] = j2 | (((j2 >> 63) & 1) << 60);
        } else {
            u64 u64VarU = u64Var.u();
            u64Var.a0 = cfVar.o(i5, i, i2, i3, i4, u64VarU != null ? u64VarU.V : -1, u64VarU != null ? e(u64VarU) : -4, gbVar.j(1024), gbVar.j(16), this.d.a.a(i5));
        }
        u64Var.Z = false;
        this.f = true;
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i8 = ty4VarZ.W;
        for (int i9 = 0; i9 < i8; i9++) {
            u64 u64Var3 = (u64) objArr[i9];
            if (u64Var3.J()) {
                f(u64Var3);
            }
        }
    }

    public final void h(u64 u64Var) {
        long j;
        boolean zJ = u64Var.J();
        gb gbVar = u64Var.z0;
        if (zJ && u64Var.Z) {
            u64 u64VarU = u64Var.u();
            if (u64VarU == null || u64VarU.W) {
                j = u64VarU == null ? 0L : 9223372034707292159L;
            } else {
                if (u64VarU.Y) {
                    u64VarU.Y = false;
                    u64VarU.X = g(u64VarU);
                }
                j = u64VarU.X;
            }
            z35 z35Var = (z35) gbVar.e;
            if (lx3.b(j, 9223372034707292159L) || c(z35Var)) {
                f(u64Var);
            } else if (u64Var.W) {
                f(u64Var);
                j(u64Var);
            } else {
                long jD = lx3.d(j, z35Var.z0);
                rn4 rn4Var = u64Var.A0.p;
                int iL0 = rn4Var.l0();
                int iJ0 = rn4Var.j0();
                int i = u64Var.a0;
                cf cfVar = this.c;
                if (i != -4) {
                    int iE = e(u64Var);
                    if (u64VarU != null) {
                        int iE2 = e(u64VarU);
                        long[] jArr = (long[]) cfVar.W;
                        long j2 = jArr[iE2];
                        int i2 = ((int) (j2 >> 32)) + ((int) (jD >> 32));
                        int i3 = ((int) j2) + ((int) (jD & 4294967295L));
                        long j3 = jArr[iE];
                        int i4 = i2 - ((int) (j3 >> 32));
                        int i5 = i3 - ((int) j3);
                        int i6 = iE + 2;
                        long j4 = jArr[i6];
                        jArr[iE] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
                        jArr[iE + 1] = (((long) (iL0 + i2)) << 32) | (((long) (iJ0 + i3)) & 4294967295L);
                        jArr[i6] = (((j4 >> 63) & 1) << 60) | j4;
                        if (i4 != 0 || i5 != 0) {
                            cfVar.w(iE, i4, i5, j4);
                        }
                    } else {
                        int iE3 = e(u64Var);
                        int i7 = (int) (jD >> 32);
                        int i8 = (int) (jD & 4294967295L);
                        long[] jArr2 = (long[]) cfVar.W;
                        long j5 = jArr2[iE3];
                        jArr2[iE3] = (((long) i8) & 4294967295L) | (((long) i7) << 32);
                        jArr2[iE3 + 1] = (((long) (iJ0 + i8)) & 4294967295L) | (((long) (iL0 + i7)) << 32);
                        int i9 = iE3 + 2;
                        long j6 = jArr2[i9];
                        jArr2[i9] = (((j6 >> 63) & 1) << 60) | j6;
                        int i10 = i7 - ((int) (j5 >> 32));
                        int i11 = i8 - ((int) j5);
                        if (i10 != 0 || i11 != 0) {
                            cfVar.w(iE3, i10, i11, j6);
                        }
                    }
                } else {
                    int i12 = u64Var.V;
                    boolean zJ2 = gbVar.j(1024);
                    boolean zJ3 = gbVar.j(16);
                    boolean zA = this.d.a.a(i12);
                    if (u64VarU != null) {
                        int i13 = u64VarU.V;
                        int iE4 = e(u64VarU);
                        int i14 = (int) (jD >> 32);
                        int i15 = (int) (jD & 4294967295L);
                        int i16 = i12 & 33554431;
                        long[] jArr3 = (long[]) cfVar.W;
                        if ((((int) jArr3[iE4 + 2]) & 33554431) != (33554431 & i13)) {
                            vv3.a("Inserted child " + i16 + " without valid parent index or parent " + i13 + " not found");
                        }
                        long j7 = jArr3[iE4];
                        int i17 = (int) j7;
                        int i18 = ((int) (j7 >> 32)) + i14;
                        int i19 = i17 + i15;
                        u64Var.a0 = cfVar.o(i16, i18, i19, iL0 + i18, i19 + iJ0, i13, iE4, zJ2, zJ3, zA);
                    } else {
                        int i20 = (int) (jD >> 32);
                        int i21 = (int) (jD & 4294967295L);
                        u64Var.a0 = cfVar.o(i12, i20, i21, i20 + iL0, i21 + iJ0, -1, -4, zJ2, zJ3, zA);
                    }
                }
            }
            u64Var.Z = false;
            this.f = true;
            k();
        }
    }

    public final void i(u64 u64Var) {
        if (d(u64Var)) {
            int iE = e(u64Var);
            long[] jArr = (long[]) this.c.W;
            jArr[iE] = -1;
            jArr[iE + 1] = -1;
            jArr[iE + 2] = y16.a;
            u64Var.a0 = -4;
            u64Var.Z = true;
            this.f = true;
            this.h = true;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void k() {
        jc jcVar = this.i;
        boolean z = jcVar != null;
        long j = this.d.c;
        if (j >= 0 || !z) {
            if (this.j == j && z) {
                return;
            }
            uc ucVar = this.b;
            if (jcVar != null) {
                ucVar.removeCallbacks(jcVar);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j, 16 + jCurrentTimeMillis);
            this.j = jMax;
            jc jcVar2 = new jc(1, this.k);
            ucVar.postDelayed(jcVar2, jMax - jCurrentTimeMillis);
            this.i = jcVar2;
        }
    }
}
