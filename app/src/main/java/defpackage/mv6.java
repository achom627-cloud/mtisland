package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mv6 {
    public final jv6 a;
    public int[] b;
    public Object[] c;
    public ArrayList d;
    public HashMap e;
    public lx4 f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ux3 p;
    public final ux3 q;
    public final ux3 r;
    public lx4 s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public kx4 x;

    public mv6(jv6 jv6Var) {
        this.a = jv6Var;
        int[] iArr = jv6Var.U;
        this.b = iArr;
        Object[] objArr = jv6Var.W;
        this.c = objArr;
        this.d = jv6Var.c0;
        this.e = jv6Var.d0;
        this.f = jv6Var.e0;
        int i = jv6Var.V;
        this.g = i;
        this.h = (iArr.length / 5) - i;
        int i2 = jv6Var.X;
        this.k = i2;
        this.l = objArr.length - i2;
        this.m = i;
        this.p = new ux3();
        this.q = new ux3();
        this.r = new ux3();
        this.u = i;
        this.v = -1;
    }

    public static int i(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    public static void z(mv6 mv6Var) {
        int i = mv6Var.v;
        int iR = mv6Var.r(i);
        int[] iArr = mv6Var.b;
        int i2 = (iR * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) != 0) {
            return;
        }
        int i4 = (i3 & (-134217729)) | 134217728;
        iArr[i2] = i4;
        if ((67108864 & i4) != 0) {
            return;
        }
        mv6Var.T(mv6Var.E(iArr, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(jv6 jv6Var, int i) {
        if (this.n <= 0) {
            al1.a("Check failed");
        }
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i == 0 && this.t == 0 && this.a.V == 0) {
            int[] iArr = jv6Var.U;
            int i2 = iArr[(i * 5) + 3];
            int i3 = jv6Var.V;
            if (i2 == i3) {
                int[] iArr2 = this.b;
                Object[] objArr3 = this.c;
                ArrayList arrayList = this.d;
                HashMap map = this.e;
                lx4 lx4Var = this.f;
                Object[] objArr4 = jv6Var.W;
                int i4 = jv6Var.X;
                HashMap map2 = jv6Var.d0;
                lx4 lx4Var2 = jv6Var.e0;
                this.b = iArr;
                this.c = objArr4;
                this.d = jv6Var.c0;
                this.g = i3;
                this.h = (iArr.length / 5) - i3;
                this.k = i4;
                this.l = objArr4.length - i4;
                this.m = i3;
                this.e = map2;
                this.f = lx4Var2;
                jv6Var.U = iArr2;
                jv6Var.V = objArr2 == true ? 1 : 0;
                jv6Var.W = objArr3;
                jv6Var.X = objArr == true ? 1 : 0;
                jv6Var.c0 = arrayList;
                jv6Var.d0 = map;
                jv6Var.e0 = lx4Var;
                return;
            }
        }
        mv6 mv6VarH = jv6Var.h();
        try {
            t4a.c(mv6VarH, i, this, true, true, false);
            boolean z2 = true;
        } finally {
            mv6VarH.e(z);
        }
    }

    public final void B(int i) {
        ma3 ma3Var;
        int i2;
        ma3 ma3Var2;
        int i3;
        int i4;
        int i5 = this.h;
        int i6 = this.g;
        if (i6 != i) {
            if (!this.d.isEmpty()) {
                int iO = o() - this.h;
                ArrayList arrayList = this.d;
                if (i6 < i) {
                    for (int iA = lv6.a(arrayList, i6, iO); iA < this.d.size() && (i3 = (ma3Var2 = (ma3) this.d.get(iA)).a) < 0 && (i4 = i3 + iO) < i; iA++) {
                        ma3Var2.a = i4;
                    }
                } else {
                    for (int iA2 = lv6.a(arrayList, i, iO); iA2 < this.d.size() && (i2 = (ma3Var = (ma3) this.d.get(iA2)).a) >= 0; iA2++) {
                        ma3Var.a = -(iO - i2);
                    }
                }
            }
            if (i5 > 0) {
                int[] iArr = this.b;
                int i7 = i * 5;
                int i8 = i5 * 5;
                int i9 = i6 * 5;
                if (i < i6) {
                    bt.j(i8 + i7, i7, i9, iArr, iArr);
                } else {
                    bt.j(i9, i9 + i8, i7 + i8, iArr, iArr);
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int iO2 = o();
            if (i6 >= iO2) {
                al1.a("Check failed");
            }
            while (i6 < iO2) {
                int i10 = (i6 * 5) + 2;
                int i11 = this.b[i10];
                int iP = i11 > -2 ? i11 : (p() + i11) - (-2);
                if (iP >= i) {
                    iP = -((p() - iP) - (-2));
                }
                if (iP != i11) {
                    this.b[i10] = iP;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.g = i;
    }

    public final void C(int i, int i2) {
        int i3 = this.l;
        int i4 = this.k;
        int i5 = this.m;
        if (i4 != i) {
            Object[] objArr = this.c;
            if (i < i4) {
                System.arraycopy(objArr, i, objArr, i + i3, i4 - i);
            } else {
                int i6 = i4 + i3;
                System.arraycopy(objArr, i6, objArr, i4, (i + i3) - i6);
            }
        }
        int iMin = Math.min(i2 + 1, p());
        if (i5 != iMin) {
            int length = this.c.length - i3;
            if (iMin < i5) {
                int iR = r(iMin);
                int iR2 = r(i5);
                int i7 = this.g;
                while (iR < iR2) {
                    int i8 = (iR * 5) + 4;
                    int i9 = this.b[i8];
                    if (i9 < 0) {
                        al1.a("Unexpected anchor value, expected a positive anchor");
                    }
                    this.b[i8] = -((length - i9) + 1);
                    iR++;
                    if (iR == i7) {
                        iR += this.h;
                    }
                }
            } else {
                int iR3 = r(i5);
                int iR4 = r(iMin);
                while (iR3 < iR4) {
                    int i10 = (iR3 * 5) + 4;
                    int i11 = this.b[i10];
                    if (i11 >= 0) {
                        al1.a("Unexpected anchor value, expected a negative anchor");
                    }
                    this.b[i10] = i11 + length + 1;
                    iR3++;
                    if (iR3 == this.g) {
                        iR3 += this.h;
                    }
                }
            }
            this.m = iMin;
        }
        this.k = i;
    }

    public final Object D(int i) {
        int iR = r(i);
        int[] iArr = this.b;
        if ((iArr[(iR * 5) + 1] & 1073741824) != 0) {
            return this.c[h(g(iArr, iR))];
        }
        return null;
    }

    public final int E(int[] iArr, int i) {
        int i2 = iArr[(r(i) * 5) + 2];
        return i2 > -2 ? i2 : (p() + i2) - (-2);
    }

    public final Object F(Object obj) {
        if (this.n > 0) {
            x(1, this.v);
        }
        Object[] objArr = this.c;
        int i = this.i;
        this.i = i + 1;
        Object obj2 = objArr[h(i)];
        if (this.i > this.j) {
            al1.a("Writing to an invalid slot");
        }
        this.c[h(this.i - 1)] = obj;
        return obj2;
    }

    public final void G() {
        int i;
        kx4 kx4Var = this.x;
        if (kx4Var != null) {
            while (kx4Var.b != 0) {
                int iB = lr9.b(kx4Var);
                int iR = r(iB);
                int iU = iB + 1;
                int iU2 = u(iB) + iB;
                while (true) {
                    if (iU >= iU2) {
                        i = 0;
                        break;
                    } else {
                        if ((this.b[(r(iU) * 5) + 1] & 201326592) != 0) {
                            i = 1;
                            break;
                        }
                        iU += u(iU);
                    }
                }
                int[] iArr = this.b;
                int i2 = (iR * 5) + 1;
                int i3 = iArr[i2];
                if (((67108864 & i3) != 0 ? 1 : 0) != i) {
                    iArr[i2] = (i << 26) | ((-67108865) & i3);
                    int iE = E(iArr, iB);
                    if (iE >= 0) {
                        lr9.a(kx4Var, iE);
                    }
                }
            }
        }
    }

    public final boolean H() {
        if (this.n != 0) {
            al1.a("Cannot remove group while inserting");
        }
        int i = this.t;
        int i2 = this.i;
        int iG = g(this.b, r(i));
        int iL = L();
        O(this.v);
        kx4 kx4Var = this.x;
        if (kx4Var != null) {
            while (true) {
                int i3 = kx4Var.b;
                if (i3 == 0) {
                    break;
                }
                if (i3 == 0) {
                    b66.l("IntList is empty.");
                    return false;
                }
                if (kx4Var.a[0] < i) {
                    break;
                }
                lr9.b(kx4Var);
            }
        }
        boolean zI = I(i, this.t - i);
        J(iG, this.i - iG, i - 1);
        this.t = i;
        this.i = i2;
        this.o -= iL;
        return zI;
    }

    public final boolean I(int i, int i2) {
        boolean z = false;
        if (i2 > 0) {
            ArrayList arrayList = this.d;
            B(i);
            if (!arrayList.isEmpty()) {
                HashMap map = this.e;
                int i3 = i + i2;
                int iA = lv6.a(this.d, i3, o() - this.h);
                if (iA >= this.d.size()) {
                    iA--;
                }
                int i4 = iA + 1;
                int i5 = 0;
                while (iA >= 0) {
                    ma3 ma3Var = (ma3) this.d.get(iA);
                    int iC = c(ma3Var);
                    if (iC < i) {
                        break;
                    }
                    if (iC < i3) {
                        ma3Var.a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i5 == 0) {
                            i5 = iA + 1;
                        }
                        i4 = iA;
                    }
                    iA--;
                }
                z = i4 < i5;
                if (z) {
                    this.d.subList(i4, i5).clear();
                }
            }
            this.g = i;
            this.h += i2;
            int i6 = this.m;
            if (i6 > i) {
                this.m = Math.max(i, i6 - i2);
            }
            int i7 = this.u;
            if (i7 >= this.g) {
                this.u = i7 - i2;
            }
            int i8 = this.v;
            if (i8 >= 0 && (this.b[(r(i8) * 5) + 1] & 67108864) != 0) {
                T(i8);
            }
        }
        return z;
    }

    public final void J(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.l;
            int i5 = i + i2;
            C(i5, i3);
            this.k = i;
            this.l = i4 + i2;
            Arrays.fill(this.c, i, i5, (Object) null);
            int i6 = this.j;
            if (i6 >= i) {
                this.j = i6 - i2;
            }
        }
    }

    public final Object K(int i, Object obj, int i2) {
        int iN = N(this.b, r(i));
        int iG = g(this.b, r(i + 1));
        int i3 = iN + i2;
        if (i3 < iN || i3 >= iG) {
            al1.a("Write to an invalid slot index " + i2 + " for group " + i);
        }
        int iH = h(i3);
        Object[] objArr = this.c;
        Object obj2 = objArr[iH];
        objArr[iH] = obj;
        return obj2;
    }

    public final int L() {
        int iR = r(this.t);
        int i = this.t;
        int[] iArr = this.b;
        int i2 = iR * 5;
        int i3 = iArr[i2 + 3] + i;
        this.t = i3;
        this.i = g(iArr, r(i3));
        int i4 = this.b[i2 + 1];
        if ((1073741824 & i4) != 0) {
            return 1;
        }
        return i4 & 67108863;
    }

    public final void M() {
        int i = this.u;
        this.t = i;
        this.i = g(this.b, r(i));
    }

    public final int N(int[] iArr, int i) {
        if (i >= o()) {
            return this.c.length - this.l;
        }
        int iB = lv6.b(iArr, i);
        return iB < 0 ? (this.c.length - this.l) + iB + 1 : iB;
    }

    public final ta3 O(int i) {
        ma3 ma3VarR;
        HashMap map = this.e;
        if (map == null || (ma3VarR = R(i)) == null) {
            return null;
        }
        return (ta3) map.get(ma3VarR);
    }

    public final void P() {
        if (this.n != 0) {
            al1.a("Key must be supplied when inserting");
        }
        lo8 lo8Var = wk1.a;
        Q(lo8Var, lo8Var, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q(Object obj, Object obj2, boolean z, int i) {
        int i2;
        int i3 = this.v;
        Object[] objArr = this.n > 0;
        this.r.c(this.o);
        lo8 lo8Var = wk1.a;
        if (objArr == true) {
            int i4 = this.t;
            int iG = g(this.b, r(i4));
            w(1);
            this.i = iG;
            this.j = iG;
            int iR = r(i4);
            int i5 = obj != lo8Var ? 1 : 0;
            int i6 = (z || obj2 == lo8Var) ? 0 : 1;
            int i7 = i(iG, this.k, this.l, this.c.length);
            if (i7 >= 0 && this.m < i4) {
                i7 = -(((this.c.length - this.l) - i7) + 1);
            }
            int[] iArr = this.b;
            int i8 = this.v;
            int i9 = iR * 5;
            iArr[i9] = i;
            iArr[i9 + 1] = ((z ? 1 : 0) << 30) | (i5 << 29) | (i6 << 28);
            iArr[i9 + 2] = i8;
            iArr[i9 + 3] = 0;
            iArr[i9 + 4] = i7;
            int i10 = (z ? 1 : 0) + i5 + i6;
            if (i10 > 0) {
                x(i10, i4);
                Object[] objArr2 = this.c;
                int i11 = this.i;
                if (z) {
                    objArr2[i11] = obj2;
                    i11++;
                }
                if (i5 != 0) {
                    objArr2[i11] = obj;
                    i11++;
                }
                if (i6 != 0) {
                    objArr2[i11] = obj2;
                    i11++;
                }
                this.i = i11;
            }
            this.o = 0;
            i2 = i4 + 1;
            this.v = i4;
            this.t = i2;
            if (i3 >= 0) {
                O(i3);
            }
        } else {
            this.p.c(i3);
            this.q.c((o() - this.h) - this.u);
            int i12 = this.t;
            int iR2 = r(i12);
            if (!oz3.d(obj2, lo8Var)) {
                if (z) {
                    U(this.t, obj2);
                } else {
                    S(obj2);
                }
            }
            this.i = N(this.b, iR2);
            this.j = g(this.b, r(this.t + 1));
            int[] iArr2 = this.b;
            int i13 = iR2 * 5;
            this.o = iArr2[i13 + 1] & 67108863;
            this.v = i12;
            this.t = i12 + 1;
            i2 = i12 + iArr2[i13 + 3];
        }
        this.u = i2;
    }

    public final ma3 R(int i) {
        ArrayList arrayList;
        int iE;
        if (i < 0 || i >= p() || (iE = lv6.e((arrayList = this.d), i, p())) < 0) {
            return null;
        }
        return (ma3) arrayList.get(iE);
    }

    public final void S(Object obj) {
        int iR = r(this.t);
        int i = (iR * 5) + 1;
        if ((this.b[i] & 268435456) == 0) {
            al1.a("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.c;
        int[] iArr = this.b;
        objArr[h(Integer.bitCount(iArr[i] >> 29) + g(iArr, iR))] = obj;
    }

    public final void T(int i) {
        if (i >= 0) {
            kx4 kx4Var = this.x;
            if (kx4Var == null) {
                kx4Var = new kx4();
                this.x = kx4Var;
            }
            lr9.a(kx4Var, i);
        }
    }

    public final void U(int i, Object obj) {
        int iR = r(i);
        int[] iArr = this.b;
        if (iR >= iArr.length || (iArr[(iR * 5) + 1] & 1073741824) == 0) {
            al1.a("Updating the node of a group at " + i + " that was not created with as a node group");
        }
        this.c[h(g(this.b, iR))] = obj;
    }

    public final void a(int i) {
        if (i < 0) {
            al1.a("Cannot seek backwards");
        }
        if (this.n > 0) {
            wr5.b("Cannot call seek() while inserting");
        }
        if (i == 0) {
            return;
        }
        int i2 = this.t + i;
        int i3 = this.v;
        if (i2 < i3 || i2 > this.u) {
            al1.a("Cannot seek outside the current group (" + i3 + "-" + this.u + ")");
        }
        this.t = i2;
        int iG = g(this.b, r(i2));
        this.i = iG;
        this.j = iG;
    }

    public final ma3 b(int i) {
        ArrayList arrayList = this.d;
        int iE = lv6.e(arrayList, i, p());
        if (iE >= 0) {
            return (ma3) arrayList.get(iE);
        }
        if (i > this.g) {
            i = -(p() - i);
        }
        ma3 ma3Var = new ma3(i);
        arrayList.add(-(iE + 1), ma3Var);
        return ma3Var;
    }

    public final int c(ma3 ma3Var) {
        int i = ma3Var.a;
        return i < 0 ? p() + i : i;
    }

    public final void d() {
        int i = this.n;
        this.n = i + 1;
        if (i == 0) {
            this.q.c((o() - this.h) - this.u);
        }
    }

    public final void e(boolean z) {
        this.w = true;
        if (z && this.p.b == 0) {
            B(p());
            C(this.c.length - this.l, this.g);
            int i = this.k;
            Arrays.fill(this.c, i, this.l + i, (Object) null);
            G();
        }
        int[] iArr = this.b;
        int i2 = this.g;
        Object[] objArr = this.c;
        int i3 = this.k;
        ArrayList arrayList = this.d;
        HashMap map = this.e;
        lx4 lx4Var = this.f;
        jv6 jv6Var = this.a;
        if (!jv6Var.a0) {
            wr5.a("Unexpected writer close()");
        }
        jv6Var.a0 = false;
        jv6Var.U = iArr;
        jv6Var.V = i2;
        jv6Var.W = objArr;
        jv6Var.X = i3;
        jv6Var.c0 = arrayList;
        jv6Var.d0 = map;
        jv6Var.e0 = lx4Var;
    }

    public final int f(int i) {
        return g(this.b, r(i));
    }

    public final int g(int[] iArr, int i) {
        if (i >= o()) {
            return this.c.length - this.l;
        }
        int i2 = iArr[(i * 5) + 4];
        return i2 < 0 ? (this.c.length - this.l) + i2 + 1 : i2;
    }

    public final int h(int i) {
        return (this.l * (i < this.k ? 0 : 1)) + i;
    }

    public final void j() {
        yx4 yx4Var;
        boolean z = this.n > 0;
        int i = this.t;
        int i2 = this.u;
        int i3 = this.v;
        int iR = r(i3);
        int i4 = this.o;
        int i5 = i - i3;
        int i6 = iR * 5;
        int i7 = i6 + 1;
        boolean z2 = (this.b[i7] & 1073741824) != 0;
        ux3 ux3Var = this.r;
        if (z) {
            lx4 lx4Var = this.s;
            if (lx4Var != null && (yx4Var = (yx4) lx4Var.b(i3)) != null) {
                Object[] objArr = yx4Var.a;
                int i8 = yx4Var.b;
                for (int i9 = 0; i9 < i8; i9++) {
                    F(objArr[i9]);
                }
            }
            int[] iArr = this.b;
            iArr[i6 + 3] = i5;
            lv6.c(iR, i4, iArr);
            int iB = ux3Var.b();
            if (z2) {
                i4 = 1;
            }
            this.o = iB + i4;
            int iE = E(this.b, i3);
            this.v = iE;
            int iP = iE < 0 ? p() : r(iE + 1);
            int iG = iP >= 0 ? g(this.b, iP) : 0;
            this.i = iG;
            this.j = iG;
            return;
        }
        if (i != i2) {
            al1.a("Expected to be at the end of a group");
        }
        int[] iArr2 = this.b;
        int i10 = i6 + 3;
        int i11 = iArr2[i10];
        int i12 = iArr2[i7] & 67108863;
        iArr2[i10] = i5;
        lv6.c(iR, i4, iArr2);
        int iB2 = this.p.b();
        this.u = (o() - this.h) - this.q.b();
        this.v = iB2;
        int iE2 = E(this.b, i3);
        int iB3 = ux3Var.b();
        this.o = iB3;
        if (iE2 == iB2) {
            this.o = iB3 + (z2 ? 0 : i4 - i12);
            return;
        }
        int i13 = i5 - i11;
        int i14 = z2 ? 0 : i4 - i12;
        if (i13 != 0 || i14 != 0) {
            while (iE2 != 0 && iE2 != iB2 && (i14 != 0 || i13 != 0)) {
                int iR2 = r(iE2);
                if (i13 != 0) {
                    int[] iArr3 = this.b;
                    int i15 = (iR2 * 5) + 3;
                    iArr3[i15] = iArr3[i15] + i13;
                }
                if (i14 != 0) {
                    int[] iArr4 = this.b;
                    lv6.c(iR2, (iArr4[(iR2 * 5) + 1] & 67108863) + i14, iArr4);
                }
                int[] iArr5 = this.b;
                if ((iArr5[(iR2 * 5) + 1] & 1073741824) != 0) {
                    i14 = 0;
                }
                iE2 = E(iArr5, iE2);
            }
        }
        this.o += i14;
    }

    public final void k() {
        if (this.n <= 0) {
            wr5.b("Unbalanced begin/end insert");
        }
        int i = this.n - 1;
        this.n = i;
        if (i == 0) {
            if (this.r.b != this.p.b) {
                al1.a("startGroup/endGroup mismatch while inserting");
            }
            this.u = (o() - this.h) - this.q.b();
        }
    }

    public final void l(int i) {
        boolean z = false;
        if (!(this.n <= 0)) {
            al1.a("Cannot call ensureStarted() while inserting");
        }
        int i2 = this.v;
        if (i2 != i) {
            if (i >= i2 && i < this.u) {
                z = true;
            }
            if (!z) {
                al1.a("Started group at " + i + " must be a subgroup of the group at " + i2);
            }
            int i3 = this.t;
            int i4 = this.i;
            int i5 = this.j;
            this.t = i;
            P();
            this.t = i3;
            this.i = i4;
            this.j = i5;
        }
    }

    public final void m(int i, int i2, int i3) {
        if (i >= this.g) {
            i = -((p() - i) + 2);
        }
        while (i3 < i2) {
            this.b[(r(i3) * 5) + 2] = i;
            int i4 = this.b[(r(i3) * 5) + 3] + i3;
            m(i3, i4, i3 + 1);
            i3 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    public final void n(int i, n93 n93Var) {
        int i2;
        int i3;
        int i4;
        int iE = E(this.b, i);
        int iP = p();
        int iU = u(i) + i;
        int i5 = i;
        mx4 mx4Var = null;
        kx4 kx4Var = null;
        while (i5 < iU) {
            int iF = f(i5);
            int i6 = i5 + 1;
            int iF2 = f(i6);
            while (iF < iF2) {
                Object obj = this.c[h(iF)];
                if (obj instanceof va3) {
                    va3 va3Var = (va3) obj;
                    if (!(va3Var instanceof va3)) {
                        va3Var = null;
                    }
                    if (va3Var == null) {
                        al1.b("Inconsistent composition");
                        ev2.q();
                        return;
                    }
                    int i7 = va3Var.b;
                    if (i7 >= 0) {
                        int iU2 = u(i5) + i5;
                        int i8 = i6;
                        int i9 = 0;
                        while (i8 < iU2 && i9 < i7) {
                            int iR = r(i8);
                            int i10 = iE;
                            int[] iArr = this.b;
                            int i11 = iR * 5;
                            i8 = iArr[i11 + 3] + i8;
                            if (i8 < iU2 && (iArr[i11 + 1] & 536870912) == 0) {
                                i9++;
                            }
                            iE = i10;
                        }
                        i4 = iE;
                        if (mx4Var == null) {
                            int[] iArr2 = sx3.a;
                            mx4Var = new mx4();
                        }
                        if (kx4Var == null) {
                            kx4Var = new kx4();
                        }
                        mx4Var.a(i8);
                        kx4Var.a(i8);
                        kx4Var.a(iF);
                    } else {
                        i4 = iE;
                        n93Var.k(Integer.valueOf(iF), obj);
                    }
                } else {
                    i4 = iE;
                    n93Var.k(Integer.valueOf(iF), obj);
                }
                iF++;
                iE = i4;
            }
            int i12 = iE;
            iE = i6 < iP ? E(this.b, i6) : -1;
            if (iE != i5) {
                int iE2 = i12;
                while (true) {
                    if (kx4Var == null || mx4Var == null || !mx4Var.g(i5)) {
                        i2 = iP;
                    } else {
                        int i13 = kx4Var.b;
                        int i14 = i13 / 2;
                        int i15 = 0;
                        int i16 = 0;
                        while (i15 < i14) {
                            int i17 = i15 * 2;
                            int i18 = iP;
                            int iC = kx4Var.c(i17);
                            if (iC == i5) {
                                int iC2 = kx4Var.c(i17 + 1);
                                n93Var.k(Integer.valueOf(iC2), this.c[h(iC2)]);
                            } else if (i17 != i16) {
                                int i19 = i16 + 1;
                                kx4Var.g(i16, iC);
                                i16 += 2;
                                kx4Var.g(i19, kx4Var.c(i17 + 1));
                            } else {
                                i16 += 2;
                            }
                            i15++;
                            n93Var = n93Var;
                            iP = i18;
                        }
                        i2 = iP;
                        if (i16 != i13) {
                            if (i16 < 0 || i16 > (i3 = kx4Var.b) || i13 < 0 || i13 > i3) {
                                ev2.j("Index must be between 0 and size");
                                return;
                            }
                            if (i13 < i16) {
                                ev2.o("The end index must be < start index");
                                return;
                            } else if (i13 != i16) {
                                if (i13 < i3) {
                                    int[] iArr3 = kx4Var.a;
                                    bt.j(i16, i13, i3, iArr3, iArr3);
                                }
                                kx4Var.b -= i13 - i16;
                            }
                        }
                    }
                    if (i5 == i || iE2 == iE) {
                        break;
                    }
                    i5 = iE2;
                    iP = i2;
                    iE2 = E(this.b, iE2);
                    n93Var = n93Var;
                }
            } else {
                i2 = iP;
            }
            i5 = i6;
            iP = i2;
        }
    }

    public final int o() {
        return this.b.length / 5;
    }

    public final int p() {
        return o() - this.h;
    }

    public final Object q(int i) {
        int iR = r(i);
        int[] iArr = this.b;
        int i2 = (iR * 5) + 1;
        if ((iArr[i2] & 268435456) == 0) {
            return wk1.a;
        }
        return this.c[Integer.bitCount(iArr[i2] >> 29) + g(iArr, iR)];
    }

    public final int r(int i) {
        return (this.h * (i < this.g ? 0 : 1)) + i;
    }

    public final int s(int i) {
        return this.b[r(i) * 5];
    }

    public final Object t(int i) {
        int iR = r(i);
        int[] iArr = this.b;
        int i2 = iR * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) == 0) {
            return null;
        }
        return this.c[Integer.bitCount(i3 >> 30) + iArr[i2 + 4]];
    }

    public final String toString() {
        int i = this.t;
        int i2 = this.u;
        int iP = p();
        int i3 = this.g;
        int i4 = this.h + i3;
        StringBuilder sbN = hi0.n(i, i2, "SlotWriter(current = ", " end=", " size = ");
        sbN.append(iP);
        sbN.append(" gap=");
        sbN.append(i3);
        sbN.append("-");
        return hi0.j(i4, ")", sbN);
    }

    public final int u(int i) {
        return this.b[(r(i) * 5) + 3];
    }

    public final boolean v(int i, int i2) {
        int iO;
        int iU;
        if (i2 == this.v) {
            iO = this.u;
        } else {
            ux3 ux3Var = this.p;
            if (i2 > ux3Var.a(0)) {
                iU = u(i2);
            } else {
                int[] iArr = ux3Var.a;
                int iMin = Math.min(iArr.length, ux3Var.b);
                int i3 = 0;
                while (true) {
                    if (i3 >= iMin) {
                        i3 = -1;
                        break;
                    }
                    if (iArr[i3] == i2) {
                        break;
                    }
                    i3++;
                }
                if (i3 < 0) {
                    iU = u(i2);
                } else {
                    iO = (o() - this.h) - this.q.a[i3];
                }
            }
            iO = iU + i2;
        }
        return i > i2 && i < iO;
    }

    public final void w(int i) {
        if (i > 0) {
            int i2 = this.t;
            B(i2);
            int i3 = this.g;
            int i4 = this.h;
            int[] iArr = this.b;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i6 = iMax - i5;
                bt.j(0, 0, i3 * 5, iArr, iArr2);
                bt.j((i3 + i6) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.b = iArr2;
                i4 = i6;
            }
            int i7 = this.u;
            if (i7 >= i3) {
                this.u = i7 + i;
            }
            int i8 = i3 + i;
            this.g = i8;
            this.h = i4 - i;
            int i9 = i(i5 > 0 ? f(i2 + i) : 0, this.m >= i3 ? this.k : 0, this.l, this.c.length);
            for (int i10 = i3; i10 < i8; i10++) {
                this.b[(i10 * 5) + 4] = i9;
            }
            int i11 = this.m;
            if (i11 >= i3) {
                this.m = i11 + i;
            }
        }
    }

    public final void x(int i, int i2) {
        if (i > 0) {
            C(this.i, i2);
            int i3 = this.k;
            int i4 = this.l;
            if (i4 < i) {
                Object[] objArr = this.c;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                int i8 = i4 + i3;
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(objArr, i8, objArr2, i3 + i7, length - i8);
                this.c = objArr2;
                i4 = i7;
            }
            int i9 = this.j;
            if (i9 >= i3) {
                this.j = i9 + i;
            }
            this.k = i3 + i;
            this.l = i4 - i;
        }
    }

    public final boolean y(int i) {
        return (this.b[(r(i) * 5) + 1] & 1073741824) != 0;
    }
}
