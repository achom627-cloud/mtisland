package defpackage;

import android.os.Trace;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cg5 {
    public final zm4 a;
    public final lx4 b;
    public final mx4 c;
    public final jx4 d;
    public final lx4 e;
    public float f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;
    public int m;
    public final w84 n;
    public final uu4 o;

    public cg5(zm4 zm4Var, w84 w84Var, nq0 nq0Var) {
        this.a = zm4Var;
        lx4 lx4Var = kx3.a;
        this.b = new lx4();
        this.c = new mx4();
        int i = gx3.a;
        this.d = new jx4();
        this.e = new lx4();
        this.g = -1;
        this.h = Integer.MAX_VALUE;
        this.i = Integer.MIN_VALUE;
        this.n = w84Var;
        this.o = new uu4(nq0Var);
    }

    public final int a(uu4 uu4Var, int i, boolean z) {
        List list;
        List list2;
        lx4 lx4Var = this.e;
        if (lx4Var.a(i)) {
            Object objB = lx4Var.b(i);
            objB.getClass();
            return ((wc0) objB).b;
        }
        lx4 lx4Var2 = this.b;
        int i2 = 0;
        if (lx4Var2.a(i)) {
            if (!z || (list2 = (List) lx4Var2.b(i)) == null) {
                return -1;
            }
            int size = list2.size();
            while (i2 < size) {
                ((v84) list2.get(i2)).a();
                i2++;
            }
            return -1;
        }
        vc0 vc0Var = new vc0(this, uu4Var, i2);
        long j = uu4Var.I().u;
        w84 w84Var = (w84) uu4Var.X;
        if (w84Var == null) {
            oz3.i("state");
            throw null;
        }
        lx4Var2.i(i, qz8.k(w84Var.a(i, j, true, new z94(23, vc0Var, uu4Var))));
        if (!z || (list = (List) lx4Var2.b(i)) == null) {
            return -1;
        }
        int size2 = list.size();
        while (i2 < size2) {
            ((v84) list.get(i2)).a();
            i2++;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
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
    public final void b(uu4 uu4Var, int i, int i2) {
        int i3;
        int i4;
        lx4 lx4Var = this.e;
        wc0 wc0Var = (wc0) lx4Var.b(i);
        fa6 fa6Var = wc0.c;
        if (wc0Var != null) {
            wc0Var.b = i2;
            wc0Var.a = fa6Var;
        } else {
            wc0Var = new wc0();
            wc0Var.a = fa6Var;
            wc0Var.b = i2;
        }
        lx4Var.i(i, wc0Var);
        if (i > this.i) {
            this.i = i;
            this.k -= i2;
        } else if (i < this.h) {
            this.h = i;
            this.j -= i2;
        }
        int i5 = 1;
        if (Math.signum(this.f) <= 0.0f) {
            if (this.k > 0) {
                i3 = this.i + 1;
                i4 = i3;
            } else {
                i4 = -1;
            }
        } else if (Math.signum(this.f) <= 0.0f || this.j <= 0) {
            i4 = -1;
        } else {
            i3 = this.h - 1;
            i4 = i3;
        }
        if (i4 > 0) {
            uu4Var.getClass();
            if (i4 != -1 && i4 < this.m) {
                vc0 vc0Var = new vc0(this, uu4Var, i5);
                long j = uu4Var.I().u;
                w84 w84Var = (w84) uu4Var.X;
                if (w84Var == null) {
                    oz3.i("state");
                    throw null;
                }
                this.b.i(i4, qz8.k(w84Var.a(i4, j, true, new z94(23, vc0Var, uu4Var))));
            }
        }
        g();
    }

    public final void c(uu4 uu4Var, int i, int i2, int i3, int i4, int i5, float f, boolean z) {
        int i6;
        int i7;
        boolean z2 = Math.signum(f) == Math.signum(this.f);
        if (!z) {
            if (!z2 || this.l) {
                this.j = i3 - i5;
                this.h = i;
            } else {
                int i8 = ln4.i(Math.abs(f)) + this.j;
                int i9 = i3 - i5;
                if (i8 > i9) {
                    i8 = i9;
                }
                this.j = i8;
            }
            while (this.j > 0 && (i6 = this.h) > 0) {
                int iA = a(uu4Var, this.h - 1, i6 + (-1) == i + (-1) && f != 0.0f && Math.abs(f) >= ((float) i5));
                if (iA == -1) {
                    return;
                }
                this.h--;
                this.j -= iA;
            }
            return;
        }
        if (!z2 || this.l) {
            this.k = i3 - i4;
            this.i = i2;
        } else {
            int i10 = ln4.i(Math.abs(f)) + this.k;
            int i11 = i3 - i4;
            if (i10 > i11) {
                i10 = i11;
            }
            this.k = i10;
        }
        while (this.k > 0) {
            int i12 = this.i;
            uu4Var.getClass();
            if (i12 == -1 || (i7 = this.i) >= this.m - 1) {
                return;
            }
            int iA2 = a(uu4Var, this.i + 1, i7 + 1 == i2 + 1 && f != 0.0f && Math.abs(f) >= ((float) i4));
            if (iA2 == -1) {
                return;
            }
            this.i++;
            this.k -= iA2;
        }
    }

    public final void d(float f, lg5 lg5Var) {
        cg5 cg5Var;
        boolean z;
        int i;
        int i2;
        int i3;
        uu4 uu4Var = this.o;
        uu4Var.W = lg5Var;
        uu4Var.X = this.n;
        float f2 = -f;
        g();
        if (uu4Var.G()) {
            i89.b(uu4Var.I());
            uu4Var.I();
            this.m = uu4Var.O();
            int iE = uu4Var.E();
            int iH = uu4Var.H();
            int iO = uu4Var.O();
            int iK = uu4Var.K();
            int iJ = uu4Var.J();
            lx4 lx4Var = this.e;
            if (f2 <= 0.0f) {
                this.j = 0 - iK;
                this.h = iE;
                while (this.j > 0 && (i3 = this.h) > 0 && lx4Var.a(i3 - 1)) {
                    Object objB = lx4Var.b(this.h - 1);
                    objB.getClass();
                    int i4 = ((wc0) objB).b;
                    this.h--;
                    this.j -= i4;
                }
                e(0, this.h - 1);
            } else {
                this.k = 0 - iJ;
                this.i = iH;
                while (this.k > 0 && (i2 = this.i) < iO - 1 && lx4Var.a(i2 + 1)) {
                    Object objB2 = lx4Var.b(this.i + 1);
                    objB2.getClass();
                    int i5 = ((wc0) objB2).b;
                    this.i++;
                    this.k -= i5;
                }
                e(this.i + 1, iO - 1);
            }
        }
        if (uu4Var.G()) {
            i89.b(uu4Var.I());
            if (uu4Var.I().t != null) {
                i = ((ug5) this.a.U).o;
                z = false;
            } else {
                z = false;
                i = 0;
            }
            cg5Var = this;
            cg5Var.c(uu4Var, uu4Var.E(), uu4Var.H(), i, uu4Var.J(), uu4Var.K(), f2, f2 <= 0.0f ? true : z);
        } else {
            cg5Var = this;
        }
        cg5Var.f = f2;
        cg5Var.g();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00f5 A[EDGE_INSN: B:102:0x00f5->B:59:0x00f5 BREAK  A[LOOP:4: B:45:0x00c1->B:58:0x00f2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[LOOP:0: B:5:0x0020->B:18:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f2 A[LOOP:4: B:45:0x00c1->B:58:0x00f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0063 A[EDGE_INSN: B:88:0x0063->B:20:0x0063 BREAK  A[LOOP:0: B:5:0x0020->B:18:0x0056], SYNTHETIC] */
    public final void e(int i, int i2) {
        char c;
        long j;
        long j2;
        long j3;
        char c2;
        int[] iArr;
        long[] jArr;
        int i3;
        char c3;
        int i4;
        mx4 mx4Var = this.c;
        mx4Var.b();
        lx4 lx4Var = this.b;
        int[] iArr2 = lx4Var.b;
        long[] jArr2 = lx4Var.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i5 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j4 = jArr2[i5];
                c = 7;
                j3 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i5 != length) {
                        break;
                        break;
                    }
                    i5++;
                } else {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((j4 & 255) < 128 && i <= (i4 = iArr2[(i5 << 3) + i7]) && i4 <= i2) {
                            mx4Var.a(i4);
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    } else if (i5 != length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
        }
        jx4 jx4Var = this.d;
        int[] iArr3 = jx4Var.b;
        long[] jArr3 = jx4Var.a;
        int length2 = jArr3.length - 2;
        if (length2 >= 0) {
            int i8 = 0;
            while (true) {
                long j5 = jArr3[i8];
                if ((((~j5) << c) & j5 & j3) != j3) {
                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j5 & j2) < j) {
                            c3 = c;
                            int i11 = iArr3[(i8 << 3) + i10];
                            if (i <= i11 && i11 <= i2) {
                                mx4Var.a(i11);
                            }
                        } else {
                            c3 = c;
                        }
                        j5 >>= 8;
                        i10++;
                        c = c3;
                    }
                    c2 = c;
                    if (i9 != 8) {
                        break;
                    }
                } else {
                    c2 = c;
                }
                if (i8 == length2) {
                    break;
                }
                i8++;
                c = c2;
            }
        } else {
            c2 = c;
        }
        lx4 lx4Var2 = this.e;
        int[] iArr4 = lx4Var2.b;
        long[] jArr4 = lx4Var2.a;
        int length3 = jArr4.length - 2;
        if (length3 >= 0) {
            int i12 = 0;
            while (true) {
                long j6 = jArr4[i12];
                if ((((~j6) << c2) & j6 & j3) == j3) {
                    if (i12 != length3) {
                        break;
                        break;
                    }
                    i12++;
                } else {
                    int i13 = 8 - ((~(i12 - length3)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((j6 & j2) < j && i <= (i3 = iArr4[(i12 << 3) + i14]) && i3 <= i2) {
                            mx4Var.a(i3);
                        }
                        j6 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    } else if (i12 != length3) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
        }
        int[] iArr5 = mx4Var.b;
        long[] jArr5 = mx4Var.a;
        int length4 = jArr5.length - 2;
        if (length4 < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j7 = jArr5[i15];
            if ((((~j7) << c2) & j7 & j3) != j3) {
                int i16 = 8 - ((~(i15 - length4)) >>> 31);
                int i17 = 0;
                while (i17 < i16) {
                    if ((j7 & j2) < j) {
                        int i18 = iArr5[(i15 << 3) + i17];
                        List list = (List) lx4Var.g(i18);
                        if (list != null) {
                            int size = list.size();
                            for (int i19 = 0; i19 < size; i19++) {
                                ((v84) list.get(i19)).cancel();
                            }
                        }
                        int iC = jx4Var.c(i18);
                        if (iC >= 0) {
                            jx4Var.e--;
                            long[] jArr6 = jx4Var.a;
                            int i20 = jx4Var.d;
                            int i21 = iC >> 3;
                            int i22 = (iC & 7) << 3;
                            long j8 = (jArr6[i21] & (~(j2 << i22))) | (254 << i22);
                            jArr6[i21] = j8;
                            jArr6[(((iC - 7) & i20) + (i20 & 7)) >> 3] = j8;
                        }
                        lx4Var2.g(i18);
                    } else {
                        iArr5 = iArr5;
                        jArr5 = jArr5;
                    }
                    j7 >>= 8;
                    i17++;
                    iArr5 = iArr5;
                    jArr5 = jArr5;
                }
                iArr = iArr5;
                jArr = jArr5;
                if (i16 != 8) {
                    return;
                }
            } else {
                iArr = iArr5;
                jArr = jArr5;
            }
            if (i15 == length4) {
                return;
            }
            i15++;
            iArr5 = iArr;
            jArr5 = jArr;
        }
    }

    public final void f() {
        this.h = Integer.MAX_VALUE;
        this.i = Integer.MIN_VALUE;
        this.j = 0;
        this.k = 0;
        this.l = false;
        this.d.a();
        this.e.c();
        lx4 lx4Var = this.b;
        long[] jArr = lx4Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = lx4Var.b[i4];
                        List list = (List) lx4Var.c[i4];
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            ((v84) list.get(i6)).cancel();
                        }
                        lx4Var.h(i4);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void g() {
        Trace.setCounter("prefetchWindowStartExtraSpace", this.j);
        Trace.setCounter("prefetchWindowEndExtraSpace", this.k);
        Trace.setCounter("prefetchWindowStartIndex", this.h);
        Trace.setCounter("prefetchWindowEndIndex", this.i);
    }
}
