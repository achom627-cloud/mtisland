package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mc2 extends a07 implements qz6 {
    public final x83 V;
    public final pw6 W;
    public lc2 X = new lc2(iw6.j().g());

    public mc2(x83 x83Var, pw6 pw6Var) {
        this.V = x83Var;
        this.W = pw6Var;
    }

    @Override // defpackage.zz6
    public final c07 b() {
        return this.X;
    }

    @Override // defpackage.zz6
    public final void e(c07 c07Var) {
        c07Var.getClass();
        this.X = (lc2) c07Var;
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        z83 z83VarE = iw6.j().e();
        if (z83VarE != null) {
            z83VarE.n(this);
        }
        dw6 dw6VarJ = iw6.j();
        return i((lc2) iw6.i(this.X, dw6VarJ), dw6VarJ, true, this.V).f;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x009c A[EDGE_INSN: B:101:0x009c->B:31:0x009c BREAK  A[LOOP:1: B:16:0x0049->B:30:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: all -> 0x0038, LOOP:1: B:16:0x0049->B:30:0x0099, LOOP_END, TryCatch #3 {all -> 0x0038, blocks: (B:8:0x0023, B:10:0x002f, B:13:0x003b, B:16:0x0049, B:18:0x0059, B:20:0x0065, B:22:0x006f, B:24:0x0087, B:26:0x008d, B:30:0x0099, B:31:0x009c), top: B:96:0x0023 }] */
    public final lc2 i(lc2 lc2Var, dw6 dw6Var, boolean z, x83 x83Var) {
        lc2 lc2Var2;
        pw6 pw6Var;
        int i;
        if (lc2Var.c(this, dw6Var)) {
            if (z) {
                ty4 ty4VarD = a5a.d();
                Object[] objArr = ty4VarD.U;
                int i2 = ty4VarD.W;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((qa3) objArr[i3]).b();
                }
                try {
                    ux4 ux4Var = lc2Var.e;
                    uu4 uu4Var = qw6.a;
                    qx3 qx3Var = (qx3) uu4Var.A();
                    if (qx3Var == null) {
                        qx3Var = new qx3();
                        uu4Var.U(qx3Var);
                    }
                    int i4 = qx3Var.a;
                    Object[] objArr2 = ux4Var.b;
                    int[] iArr = ux4Var.c;
                    long[] jArr = ux4Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i5 != length) {
                                    break;
                                    break;
                                }
                                i5++;
                            } else {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        zz6 zz6Var = (zz6) objArr2[i9];
                                        i = i6;
                                        qx3Var.a = i4 + iArr[i9];
                                        z83 z83VarE = dw6Var.e();
                                        if (z83VarE != null) {
                                            z83VarE.n(zz6Var);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                                if (i5 != length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    qx3Var.a = i4;
                } finally {
                    Object[] objArr3 = ty4VarD.U;
                    int i10 = ty4VarD.W;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((qa3) objArr3[i11]).a();
                    }
                }
            }
            return lc2Var;
        }
        ux4 ux4Var2 = new ux4();
        uu4 uu4Var2 = qw6.a;
        qx3 qx3Var2 = (qx3) uu4Var2.A();
        if (qx3Var2 == null) {
            qx3Var2 = new qx3();
            uu4Var2.U(qx3Var2);
        }
        qx3 qx3Var3 = qx3Var2;
        int i12 = qx3Var3.a;
        ty4 ty4VarD2 = a5a.d();
        Object[] objArr4 = ty4VarD2.U;
        int i13 = ty4VarD2.W;
        for (int i14 = 0; i14 < i13; i14++) {
            ((qa3) objArr4[i14]).b();
        }
        try {
            qx3Var3.a = i12 + 1;
            Object objF = x4a.f(new f01(i12, 3, this, qx3Var3, ux4Var2), x83Var);
            qx3Var3.a = i12;
            Object[] objArr5 = ty4VarD2.U;
            int i15 = ty4VarD2.W;
            for (int i16 = 0; i16 < i15; i16++) {
                ((qa3) objArr5[i16]).a();
            }
            Object obj = iw6.c;
            synchronized (obj) {
                try {
                    dw6 dw6VarJ = iw6.j();
                    Object obj2 = lc2Var.f;
                    if (obj2 == lc2.h || (pw6Var = this.W) == null || !pw6Var.c(objF, obj2)) {
                        lc2 lc2Var3 = this.X;
                        synchronized (obj) {
                            c07 c07VarM = iw6.m(lc2Var3, this);
                            c07VarM.a(lc2Var3);
                            c07VarM.a = dw6VarJ.g();
                            lc2Var2 = (lc2) c07VarM;
                            lc2Var2.e = ux4Var2;
                            lc2Var2.g = lc2Var2.d(this, dw6VarJ);
                            lc2Var2.f = objF;
                        }
                        return lc2Var2;
                    }
                    lc2Var.e = ux4Var2;
                    lc2Var.g = lc2Var.d(this, dw6VarJ);
                    lc2Var2 = lc2Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            qx3 qx3Var4 = (qx3) qw6.a.A();
            if (qx3Var4 == null || qx3Var4.a != 0) {
                return lc2Var2;
            }
            iw6.j().m();
            synchronized (obj) {
                dw6 dw6VarJ2 = iw6.j();
                lc2Var2.c = dw6VarJ2.g();
                lc2Var2.d = dw6VarJ2.h();
                return lc2Var2;
            }
        } catch (Throwable th2) {
            Object[] objArr6 = ty4VarD2.U;
            int i17 = ty4VarD2.W;
            for (int i18 = 0; i18 < i17; i18++) {
                ((qa3) objArr6[i18]).a();
            }
            throw th2;
        }
    }

    public final lc2 j() {
        dw6 dw6VarJ = iw6.j();
        return i((lc2) iw6.i(this.X, dw6VarJ), dw6VarJ, false, this.V);
    }

    public final String toString() {
        lc2 lc2Var = (lc2) iw6.h(this.X);
        return "DerivedState(value=" + (lc2Var.c(this, iw6.j()) ? String.valueOf(lc2Var.f) : "<Not calculated>") + ")@" + hashCode();
    }
}
