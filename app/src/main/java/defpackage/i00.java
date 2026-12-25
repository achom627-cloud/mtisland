package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i00 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ i00(ct7 ct7Var, tl5 tl5Var, int i) {
        this.U = 7;
        this.X = ct7Var;
        this.W = tl5Var;
        this.V = i;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        cl1 cl1Var;
        long[] jArr;
        cl1 cl1Var2;
        long[] jArr2;
        int i;
        int i2 = this.U;
        int i3 = 2;
        int i4 = 0;
        mm7 mm7Var = mm7.a;
        int i5 = this.V;
        Object obj2 = this.W;
        Object obj3 = this.X;
        switch (i2) {
            case 0:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(-12819331, true, new v4((List) obj3, i5, (z83) obj2, i3)), 3);
                return mm7Var;
            case 1:
                eh6 eh6Var = (eh6) obj3;
                z83 z83Var = (z83) obj2;
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                j94.g(j94Var2, null, new ij1(1701248168, true, new v4(eh6Var, i5, z83Var, 4)), 3);
                List list = eh6Var.c;
                j94Var2.h(list.size(), new i5(15, new xj1(17, (byte) 0), list), new j5(10, list), new ij1(2039820996, true, new cc3(z83Var, list, i5)));
                return mm7Var;
            case 2:
                lj ljVar = (lj) obj2;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                float f = i5 * 0.12f;
                float fB = xu9.b((xu9.b(((Number) ((x83) obj3).c()).floatValue(), 0.0f, 1.0f) - f) / (1.0f - f), 0.0f, 1.0f);
                v66Var.c(fB);
                v66Var.I(v66Var.n0.b() * rk3.i * (1.0f - fB));
                v66Var.r(((Number) ljVar.e()).floatValue());
                v66Var.s(((Number) ljVar.e()).floatValue());
                return mm7Var;
            case 3:
                float[] fArr = (float[]) obj3;
                float[] fArr2 = (float[]) obj2;
                c64 c64Var = (c64) obj;
                c64Var.getClass();
                if (i5 < fArr.length) {
                    c64 c64VarM = c64Var.m();
                    fArr[i5] = Float.intBitsToFloat((int) ((c64VarM != null ? c64VarM.u(c64Var, 0L) : 0L) & 4294967295L));
                    fArr2[i5] = (int) (c64Var.S() & 4294967295L);
                }
                return mm7Var;
            case 4:
                m16 m16Var = (m16) obj3;
                ux4 ux4Var = (ux4) obj2;
                cl1 cl1Var3 = (cl1) obj;
                if (m16Var.e == i5 && oz3.d(ux4Var, m16Var.f) && (cl1Var3 instanceof il1)) {
                    long[] jArr3 = ux4Var.a;
                    int length = jArr3.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j = jArr3[i6];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8;
                                int i8 = 8 - ((~(i6 - length)) >>> 31);
                                int i9 = i4;
                                while (i9 < i8) {
                                    if ((255 & j) < 128) {
                                        int i10 = (i6 << 3) + i9;
                                        Object obj4 = ux4Var.b[i10];
                                        boolean z = ux4Var.c[i10] != i5;
                                        if (z) {
                                            i = i7;
                                            il1 il1Var = (il1) cl1Var3;
                                            cl1Var2 = cl1Var3;
                                            hy4 hy4Var = il1Var.a0;
                                            k0a.i(hy4Var, obj4, m16Var);
                                            jArr2 = jArr3;
                                            if (obj4 instanceof mc2) {
                                                mc2 mc2Var = (mc2) obj4;
                                                if (!hy4Var.c(mc2Var)) {
                                                    k0a.j(il1Var.d0, mc2Var);
                                                }
                                                hy4 hy4Var2 = m16Var.g;
                                                if (hy4Var2 != null) {
                                                    hy4Var2.k(obj4);
                                                }
                                            }
                                        } else {
                                            cl1Var2 = cl1Var3;
                                            jArr2 = jArr3;
                                            i = i7;
                                        }
                                        if (z) {
                                            ux4Var.f(i10);
                                        }
                                    } else {
                                        cl1Var2 = cl1Var3;
                                        jArr2 = jArr3;
                                        i = i7;
                                    }
                                    j >>= i;
                                    i9++;
                                    i7 = i;
                                    cl1Var3 = cl1Var2;
                                    jArr3 = jArr2;
                                }
                                cl1Var = cl1Var3;
                                jArr = jArr3;
                                if (i8 == i7) {
                                }
                            } else {
                                cl1Var = cl1Var3;
                                jArr = jArr3;
                            }
                            if (i6 != length) {
                                i6++;
                                cl1Var3 = cl1Var;
                                jArr3 = jArr;
                                i4 = 0;
                            }
                        }
                    }
                }
                return mm7Var;
            case 5:
                ve6 ve6Var = (ve6) obj3;
                tl5 tl5Var = (tl5) obj2;
                sl5 sl5Var = (sl5) obj;
                int iA = ve6Var.i0.a.a();
                if (iA < 0) {
                    iA = 0;
                }
                if (iA <= i5) {
                    i5 = iA;
                }
                int i11 = -i5;
                boolean z2 = ve6Var.j0;
                int i12 = z2 ? 0 : i11;
                int i13 = z2 ? i11 : 0;
                sl5Var.U = true;
                sl5.m(sl5Var, tl5Var, i12, i13, null, 12);
                sl5Var.U = false;
                return mm7Var;
            case 6:
                b90 b90Var = (b90) obj3;
                ((kf2) obj).getClass();
                b90Var.a[i5] = new gs6((qz6) obj2, 0);
                return new js6(b90Var, i5);
            default:
                ct7 ct7Var = (ct7) obj3;
                tl5 tl5Var2 = (tl5) obj2;
                sl5 sl5Var2 = (sl5) obj;
                int i14 = ct7Var.c;
                kb7 kb7Var = ct7Var.b;
                vh7 vh7Var = ct7Var.d;
                tc7 tc7Var = (tc7) ct7Var.e.c();
                kb7Var.a(vd5.U, o9a.b(sl5Var2, i14, vh7Var, tc7Var != null ? tc7Var.a : null, false, tl5Var2.U), i5, tl5Var2.V);
                sl5.l(sl5Var2, tl5Var2, 0, Math.round(-kb7Var.a.i()));
                return mm7Var;
        }
    }

    public /* synthetic */ i00(int i, Object obj, Object obj2, int i2) {
        this.U = i2;
        this.V = i;
        this.X = obj;
        this.W = obj2;
    }

    public /* synthetic */ i00(Object obj, int i, Object obj2, int i2) {
        this.U = i2;
        this.X = obj;
        this.V = i;
        this.W = obj2;
    }
}
