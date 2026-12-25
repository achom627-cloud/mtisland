package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class va4 implements lf6 {
    public static final e26 x = taa.j(new xj1(26, (byte) 0), new an3(27));
    public boolean a;
    public oa4 b;
    public final ra4 c;
    public final ji5 d = new ji5(pa4.a, lo8.Z);
    public final cf e = new cf(6);
    public final ji5 f;
    public final ji5 g;
    public u64 h;
    public final t94 i;
    public final yx j;
    public final d80 k;
    public final boolean l;
    public final w84 m;
    public final ha2 n;
    public float o;
    public int p;
    public final lx4 q;
    public final nx4 r;
    public final t84 s;
    public final g84 t;
    public final oy4 u;
    public final oy4 v;
    public final ds1 w;

    public va4(int[] iArr, int[] iArr2) {
        this.c = new ra4(iArr, iArr2, new mn(2, this, va4.class, "fillNearestIndices", "fillNearestIndices(II)[I", 0, 0, 5));
        Boolean bool = Boolean.FALSE;
        this.f = a5a.k(bool);
        this.g = a5a.k(bool);
        this.i = new t94(this, 1);
        this.j = new yx();
        this.k = new d80(1);
        this.l = true;
        this.m = new w84(null);
        this.n = new ha2(new h84(6, this));
        this.p = -1;
        lx4 lx4Var = kx3.a;
        this.q = new lx4();
        this.r = new nx4();
        this.s = new t84();
        this.t = new g84();
        this.u = z69.b();
        this.v = z69.b();
        this.w = new ds1(17);
    }

    @Override // defpackage.lf6
    public final boolean a() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    @Override // defpackage.lf6
    public final boolean b() {
        return this.n.b();
    }

    @Override // defpackage.lf6
    public final boolean c() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r6.n.d(r7, r8, r0) == r5) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.lf6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.vy4 r7, defpackage.n93 r8, defpackage.sp1 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.ua4
            if (r0 == 0) goto L13
            r0 = r9
            ua4 r0 = (defpackage.ua4) r0
            int r1 = r0.b0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b0 = r1
            goto L18
        L13:
            ua4 r0 = new ua4
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.Z
            int r1 = r0.b0
            r2 = 0
            r3 = 2
            r4 = 1
            hr1 r5 = defpackage.hr1.U
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.fy9.e(r9)
            goto L6a
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r6)
            return r2
        L31:
            e67 r7 = r0.Y
            r8 = r7
            n93 r8 = (defpackage.n93) r8
            vy4 r7 = r0.X
            defpackage.fy9.e(r9)
            goto L5b
        L3c:
            defpackage.fy9.e(r9)
            ji5 r9 = r6.d
            java.lang.Object r9 = r9.getValue()
            oa4 r1 = defpackage.pa4.a
            if (r9 != r1) goto L5b
            r0.X = r7
            r9 = r8
            e67 r9 = (defpackage.e67) r9
            r0.Y = r9
            r0.b0 = r4
            yx r9 = r6.j
            java.lang.Object r9 = r9.h(r0)
            if (r9 != r5) goto L5b
            goto L69
        L5b:
            r0.X = r2
            r0.Y = r2
            r0.b0 = r3
            ha2 r6 = r6.n
            java.lang.Object r6 = r6.d(r7, r8, r0)
            if (r6 != r5) goto L6a
        L69:
            return r5
        L6a:
            mm7 r6 = defpackage.mm7.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va4.d(vy4, n93, sp1):java.lang.Object");
    }

    @Override // defpackage.lf6
    public final float e(float f) {
        return this.n.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0177  */
    /* JADX WARN: Code duplicated, block: B:89:0x018e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(oa4 oa4Var, boolean z, boolean z2) {
        Object obj;
        z83 z83VarE;
        char c;
        boolean z3;
        ra4 ra4Var = this.c;
        ds1 ds1Var = this.w;
        if (!z && this.a) {
            this.b = oa4Var;
            dw6 dw6VarD = x4a.d();
            z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            try {
                if (!(((Number) ((bm) ds1Var.W).V.getValue()).floatValue() == 0.0f) && Arrays.equals(oa4Var.a, (int[]) ra4Var.d) && Arrays.equals(oa4Var.b, (int[]) ra4Var.e)) {
                    ds1Var.S();
                }
                return;
            } finally {
                x4a.g(dw6VarD, dw6VarE, z83VarE);
            }
        }
        if (z) {
            this.a = true;
        }
        float f = this.o;
        float f2 = oa4Var.c;
        List list = oa4Var.m;
        int[] iArr = oa4Var.a;
        int[] iArr2 = oa4Var.b;
        this.o = f - f2;
        this.d.setValue(oa4Var);
        if (!z2) {
            ra4Var.getClass();
            int iA = ra4.a(iArr);
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = list.get(i);
                if (((qa4) obj).a == iA) {
                    break;
                } else {
                    i++;
                }
            }
            qa4 qa4Var = (qa4) obj;
            ra4Var.h = qa4Var != null ? qa4Var.b : null;
            ((p84) ra4Var.i).b(iA);
            if (ra4Var.b || oa4Var.l > 0) {
                ra4Var.b = true;
                dw6 dw6VarD2 = x4a.d();
                z83VarE = dw6VarD2 != null ? dw6VarD2.e() : null;
                dw6 dw6VarE2 = x4a.e(dw6VarD2);
                try {
                    ra4Var.d = iArr;
                    ((gi5) ra4Var.f).i(ra4.a(iArr));
                    ra4Var.e = iArr2;
                    ((gi5) ra4Var.g).i(ra4.b(iArr, iArr2));
                    x4a.g(dw6VarD2, dw6VarE2, z83VarE);
                } catch (Throwable th) {
                    x4a.g(dw6VarD2, dw6VarE2, z83VarE);
                    throw th;
                }
            }
            if (this.p != -1 && !list.isEmpty()) {
                int i2 = ((qa4) df1.F(list)).a;
                int i3 = ((qa4) df1.P(list)).a;
                int i4 = this.p;
                if (i2 > i4 || i4 > i3) {
                    this.p = -1;
                    lx4 lx4Var = this.q;
                    Object[] objArr = lx4Var.c;
                    long[] jArr = lx4Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8 - ((~(i5 - length)) >>> 31);
                                c = 0;
                                for (int i7 = 0; i7 < i6; i7++) {
                                    if ((j & 255) < 128) {
                                        ((v84) objArr[(i5 << 3) + i7]).cancel();
                                    }
                                    j >>= 8;
                                }
                                if (i6 != 8) {
                                    break;
                                }
                            } else {
                                c = 0;
                            }
                            if (i5 == length) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        c = 0;
                    }
                    lx4Var.c();
                }
            }
            if (iArr[c] == 0 || iArr2[c] > 0) {
                z3 = 1;
            } else {
                z3 = c;
            }
            this.g.setValue(Boolean.valueOf(z3));
            this.f.setValue(Boolean.valueOf(oa4Var.f));
            if (z) {
                ds1Var.T(oa4Var.e, oa4Var.k, oa4Var.t);
            }
        }
        ra4Var.e = iArr2;
        ((gi5) ra4Var.g).i(ra4.b((int[]) ra4Var.d, iArr2));
        c = 0;
        if (iArr[c] == 0) {
            z3 = 1;
        } else {
            z3 = 1;
        }
        this.g.setValue(Boolean.valueOf(z3));
        this.f.setValue(Boolean.valueOf(oa4Var.f));
        if (z) {
            ds1Var.T(oa4Var.e, oa4Var.k, oa4Var.t);
        }
    }

    public final oa4 g() {
        return (oa4) this.d.getValue();
    }

    public final void h(float f, oa4 oa4Var) {
        lx4 lx4Var;
        int iH;
        int i;
        long jH;
        if (!this.l || oa4Var.m.isEmpty()) {
            return;
        }
        boolean z = f < 0.0f;
        List list = oa4Var.m;
        int i2 = z ? ((qa4) df1.P(list)).a : ((qa4) df1.F(list)).a;
        if (i2 == this.p) {
            return;
        }
        this.p = i2;
        int[] iArr = sx3.a;
        mx4 mx4Var = new mx4();
        ds1 ds1Var = oa4Var.i;
        int[] iArr2 = (int[]) ds1Var.W;
        int length = iArr2.length;
        int i3 = 0;
        while (true) {
            lx4Var = this.q;
            if (i3 >= length) {
                break;
            }
            cf cfVar = this.e;
            if (z) {
                iH = i2 + 1;
                int length2 = cfVar.V + ((int[]) cfVar.W).length;
                while (true) {
                    if (iH >= length2) {
                        iH = cfVar.V + ((int[]) cfVar.W).length;
                        break;
                    } else if (cfVar.c(iH, i3)) {
                        break;
                    } else {
                        iH++;
                    }
                }
            } else {
                iH = cfVar.h(i2, i3);
            }
            int i4 = iH;
            if (i4 < 0 || i4 >= oa4Var.l || mx4Var.c(i4)) {
                break;
            }
            mx4Var.b[mx4Var.d(i4)] = i4;
            if (!lx4Var.a(i4)) {
                boolean zP = oa4Var.j.P(i4);
                int i5 = zP ? 0 : i3;
                int i6 = zP ? length : 1;
                if (i6 == 1) {
                    i = iArr2[i5];
                } else {
                    int[] iArr3 = (int[]) ds1Var.V;
                    int i7 = iArr3[i5];
                    int i8 = (i5 + i6) - 1;
                    i = (iArr3[i8] + iArr2[i8]) - i7;
                }
                if (oa4Var.v == vd5.U) {
                    if (i < 0) {
                        xv3.a("width must be >= 0");
                    }
                    jH = jn1.h(i, i, 0, Integer.MAX_VALUE);
                } else {
                    if (i < 0) {
                        xv3.a("height must be >= 0");
                    }
                    jH = jn1.h(0, Integer.MAX_VALUE, i, i);
                }
                lx4Var.i(i4, this.m.a(i4, jH, true, null));
            }
            i3++;
            i2 = i4;
        }
        long[] jArr = lx4Var.a;
        int length3 = jArr.length - 2;
        if (length3 < 0) {
            return;
        }
        int i9 = 0;
        while (true) {
            long j = jArr[i9];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i9 - length3)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j) < 128) {
                        int i12 = (i9 << 3) + i11;
                        int i13 = lx4Var.b[i12];
                        v84 v84Var = (v84) lx4Var.c[i12];
                        boolean zC = mx4Var.c(i13);
                        if (!zC) {
                            v84Var.cancel();
                        }
                        if (!zC) {
                            lx4Var.h(i12);
                        }
                    }
                    j >>= 8;
                }
                if (i10 != 8) {
                    return;
                }
            }
            if (i9 == length3) {
                return;
            } else {
                i9++;
            }
        }
    }
}
