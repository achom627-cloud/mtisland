package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ui7 {
    public static final ui7 e = new ui7(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final sv4 c;
    public Object[] d;

    public ui7(int i, int i2, Object[] objArr, sv4 sv4Var) {
        this.a = i;
        this.b = i2;
        this.c = sv4Var;
        this.d = objArr;
    }

    public static ui7 j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, sv4 sv4Var) {
        if (i3 > 30) {
            return new ui7(0, 0, new Object[]{obj, obj2, obj3, obj4}, sv4Var);
        }
        int iE = t48.e(i, i3);
        int iE2 = t48.e(i2, i3);
        if (iE != iE2) {
            return new ui7((1 << iE) | (1 << iE2), 0, iE < iE2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, sv4Var);
        }
        return new ui7(0, 1 << iE, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, sv4Var)}, sv4Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, sv4 sv4Var) {
        Object obj3 = this.d[i];
        ui7 ui7VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, sv4Var);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        bt.o(0, i, 6, objArr, objArr2);
        bt.k(i, i + 2, i5, objArr, objArr2);
        objArr2[iT - 1] = ui7VarJ;
        bt.k(iT, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        mx3 mx3VarH = xu9.h(xu9.i(0, this.d.length), 2);
        int i = mx3VarH.U;
        int i2 = mx3VarH.V;
        int i3 = mx3VarH.W;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!oz3.d(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i, Object obj, int i2) {
        int iE = 1 << t48.e(i, i2);
        if (h(iE)) {
            return oz3.d(obj, this.d[f(iE)]);
        }
        if (!i(iE)) {
            return false;
        }
        ui7 ui7VarS = s(t(iE));
        return i2 == 30 ? ui7VarS.c(obj) : ui7VarS.d(i, obj, i2 + 5);
    }

    public final boolean e(ui7 ui7Var) {
        if (this == ui7Var) {
            return true;
        }
        if (this.b == ui7Var.b && this.a == ui7Var.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == ui7Var.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) * 2;
    }

    public final Object g(int i, Object obj, int i2) {
        int iE = 1 << t48.e(i, i2);
        if (h(iE)) {
            int iF = f(iE);
            if (oz3.d(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iE)) {
            return null;
        }
        ui7 ui7VarS = s(t(iE));
        if (i2 != 30) {
            return ui7VarS.g(i, obj, i2 + 5);
        }
        mx3 mx3VarH = xu9.h(xu9.i(0, ui7VarS.d.length), 2);
        int i3 = mx3VarH.U;
        int i4 = mx3VarH.V;
        int i5 = mx3VarH.W;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!oz3.d(obj, ui7VarS.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return ui7VarS.x(i3);
    }

    public final boolean h(int i) {
        return (this.a & i) != 0;
    }

    public final boolean i(int i) {
        return (this.b & i) != 0;
    }

    public final ui7 k(int i, tk5 tk5Var) {
        tk5Var.c(tk5Var.Z - 1);
        tk5Var.X = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != tk5Var.V) {
            return new ui7(0, 0, t48.c(i, objArr), tk5Var.V);
        }
        this.d = t48.c(i, objArr);
        return this;
    }

    public final ui7 l(int i, Object obj, Object obj2, int i2, tk5 tk5Var) {
        tk5 tk5Var2;
        ui7 ui7VarL;
        int iE = 1 << t48.e(i, i2);
        boolean zH = h(iE);
        sv4 sv4Var = this.c;
        if (zH) {
            int iF = f(iE);
            if (!oz3.d(obj, this.d[iF])) {
                tk5Var.c(tk5Var.Z + 1);
                sv4 sv4Var2 = tk5Var.V;
                if (sv4Var != sv4Var2) {
                    return new ui7(this.a ^ iE, this.b | iE, a(iF, iE, i, obj, obj2, i2, sv4Var2), sv4Var2);
                }
                this.d = a(iF, iE, i, obj, obj2, i2, sv4Var2);
                this.a ^= iE;
                this.b |= iE;
                return this;
            }
            tk5Var.X = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (sv4Var == tk5Var.V) {
                this.d[iF + 1] = obj2;
                return this;
            }
            tk5Var.Y++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new ui7(this.a, this.b, objArrCopyOf, tk5Var.V);
        }
        if (!i(iE)) {
            tk5Var.c(tk5Var.Z + 1);
            sv4 sv4Var3 = tk5Var.V;
            int iF2 = f(iE);
            Object[] objArr2 = this.d;
            if (sv4Var != sv4Var3) {
                return new ui7(this.a | iE, this.b, t48.b(objArr2, iF2, obj, obj2), sv4Var3);
            }
            this.d = t48.b(objArr2, iF2, obj, obj2);
            this.a |= iE;
            return this;
        }
        int iT = t(iE);
        ui7 ui7VarS = s(iT);
        if (i2 == 30) {
            mx3 mx3VarH = xu9.h(xu9.i(0, ui7VarS.d.length), 2);
            int i3 = mx3VarH.U;
            int i4 = mx3VarH.V;
            int i5 = mx3VarH.W;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!oz3.d(obj, ui7VarS.d[i3])) {
                        if (i3 == i4) {
                            tk5Var.c(tk5Var.Z + 1);
                            ui7VarL = new ui7(0, 0, t48.b(ui7VarS.d, 0, obj, obj2), tk5Var.V);
                            break;
                        }
                        i3 += i5;
                    } else {
                        tk5Var.X = ui7VarS.x(i3);
                        if (ui7VarS.c != tk5Var.V) {
                            tk5Var.Y++;
                            Object[] objArr3 = ui7VarS.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i3 + 1] = obj2;
                            ui7VarL = new ui7(0, 0, objArrCopyOf2, tk5Var.V);
                            break;
                        }
                        ui7VarS.d[i3 + 1] = obj2;
                        ui7VarL = ui7VarS;
                        break;
                    }
                }
            } else {
                tk5Var.c(tk5Var.Z + 1);
                ui7VarL = new ui7(0, 0, t48.b(ui7VarS.d, 0, obj, obj2), tk5Var.V);
                break;
            }
            tk5Var2 = tk5Var;
        } else {
            tk5Var2 = tk5Var;
            ui7VarL = ui7VarS.l(i, obj, obj2, i2 + 5, tk5Var2);
        }
        return ui7VarS == ui7VarL ? this : r(iT, ui7VarL, tk5Var2.V);
    }

    public final ui7 m(ui7 ui7Var, int i, cc2 cc2Var, tk5 tk5Var) {
        ui7 ui7Var2;
        Object[] objArr;
        ui7 ui7VarJ;
        if (this == ui7Var) {
            cc2Var.a += b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            sv4 sv4Var = tk5Var.V;
            int i3 = ui7Var.b;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + ui7Var.d.length);
            int length = this.d.length;
            mx3 mx3VarH = xu9.h(xu9.i(0, ui7Var.d.length), 2);
            int i4 = mx3VarH.U;
            int i5 = mx3VarH.V;
            int i6 = mx3VarH.W;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (c(ui7Var.d[i4])) {
                        cc2Var.a++;
                    } else {
                        Object[] objArr3 = ui7Var.d;
                        objArrCopyOf[length] = objArr3[i4];
                        objArrCopyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.d.length) {
                if (length == ui7Var.d.length) {
                    return ui7Var;
                }
                return length == objArrCopyOf.length ? new ui7(0, 0, objArrCopyOf, sv4Var) : new ui7(0, 0, Arrays.copyOf(objArrCopyOf, length), sv4Var);
            }
        } else {
            int i7 = this.b | ui7Var.b;
            int i8 = this.a;
            int i9 = ui7Var.a;
            int i10 = (i8 ^ i9) & (~i7);
            int i11 = i8 & i9;
            int i12 = i10;
            while (i11 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i11);
                if (oz3.d(this.d[f(iLowestOneBit)], ui7Var.d[ui7Var.f(iLowestOneBit)])) {
                    i12 |= iLowestOneBit;
                } else {
                    i7 |= iLowestOneBit;
                }
                i11 ^= iLowestOneBit;
            }
            if ((i7 & i12) != 0) {
                wr5.b("Check failed.");
            }
            if (oz3.d(this.c, tk5Var.V) && this.a == i12 && this.b == i7) {
                ui7Var2 = this;
            } else {
                ui7Var2 = new ui7(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) * 2)], null);
            }
            int i13 = i7;
            int i14 = 0;
            while (i13 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i13);
                Object[] objArr4 = ui7Var2.d;
                int length2 = (objArr4.length - 1) - i14;
                if (i(iLowestOneBit2)) {
                    ui7VarJ = s(t(iLowestOneBit2));
                    if (ui7Var.i(iLowestOneBit2)) {
                        ui7VarJ = ui7VarJ.m(ui7Var.s(ui7Var.t(iLowestOneBit2)), i + 5, cc2Var, tk5Var);
                        objArr = objArr4;
                    } else if (ui7Var.h(iLowestOneBit2)) {
                        int iF = ui7Var.f(iLowestOneBit2);
                        Object obj = ui7Var.d[iF];
                        Object objX = ui7Var.x(iF);
                        int i15 = tk5Var.Z;
                        objArr = objArr4;
                        ui7VarJ = ui7VarJ.l(obj != null ? obj.hashCode() : i2, obj, objX, i + 5, tk5Var);
                        if (tk5Var.Z == i15) {
                            cc2Var.a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (ui7Var.i(iLowestOneBit2)) {
                        ui7 ui7VarS = ui7Var.s(ui7Var.t(iLowestOneBit2));
                        if (h(iLowestOneBit2)) {
                            int iF2 = f(iLowestOneBit2);
                            Object obj2 = this.d[iF2];
                            int i16 = i + 5;
                            if (ui7VarS.d(obj2 != null ? obj2.hashCode() : 0, obj2, i16)) {
                                cc2Var.a++;
                                ui7VarJ = ui7VarS;
                            } else {
                                ui7VarJ = ui7VarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i16, tk5Var);
                            }
                        } else {
                            ui7VarJ = ui7VarS;
                        }
                    } else {
                        int iF3 = f(iLowestOneBit2);
                        Object obj3 = this.d[iF3];
                        Object objX2 = x(iF3);
                        int iF4 = ui7Var.f(iLowestOneBit2);
                        Object obj4 = ui7Var.d[iF4];
                        ui7VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, ui7Var.x(iF4), i + 5, tk5Var.V);
                    }
                }
                objArr[length2] = ui7VarJ;
                i14++;
                i13 ^= iLowestOneBit2;
                i2 = 0;
            }
            int i17 = 0;
            while (i12 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i12);
                int i18 = i17 * 2;
                if (ui7Var.h(iLowestOneBit3)) {
                    int iF5 = ui7Var.f(iLowestOneBit3);
                    Object[] objArr5 = ui7Var2.d;
                    objArr5[i18] = ui7Var.d[iF5];
                    objArr5[i18 + 1] = ui7Var.x(iF5);
                    if (h(iLowestOneBit3)) {
                        cc2Var.a++;
                    }
                } else {
                    int iF6 = f(iLowestOneBit3);
                    Object[] objArr6 = ui7Var2.d;
                    objArr6[i18] = this.d[iF6];
                    objArr6[i18 + 1] = x(iF6);
                }
                i17++;
                i12 ^= iLowestOneBit3;
            }
            if (!e(ui7Var2)) {
                return ui7Var.e(ui7Var2) ? ui7Var : ui7Var2;
            }
        }
        return this;
    }

    public final ui7 n(int i, Object obj, int i2, tk5 tk5Var) {
        ui7 ui7VarN;
        int iE = 1 << t48.e(i, i2);
        if (h(iE)) {
            int iF = f(iE);
            if (oz3.d(obj, this.d[iF])) {
                return p(iF, iE, tk5Var);
            }
        } else if (i(iE)) {
            int iT = t(iE);
            ui7 ui7VarS = s(iT);
            if (i2 == 30) {
                mx3 mx3VarH = xu9.h(xu9.i(0, ui7VarS.d.length), 2);
                int i3 = mx3VarH.U;
                int i4 = mx3VarH.V;
                int i5 = mx3VarH.W;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!oz3.d(obj, ui7VarS.d[i3])) {
                            if (i3 == i4) {
                                ui7VarN = ui7VarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            ui7VarN = ui7VarS.k(i3, tk5Var);
                            break;
                        }
                    }
                } else {
                    ui7VarN = ui7VarS;
                    break;
                }
            } else {
                ui7VarN = ui7VarS.n(i, obj, i2 + 5, tk5Var);
            }
            return q(ui7VarS, ui7VarN, iT, iE, tk5Var.V);
        }
        return this;
    }

    public final ui7 o(int i, Object obj, Object obj2, int i2, tk5 tk5Var) {
        tk5 tk5Var2;
        ui7 ui7VarO;
        int iE = 1 << t48.e(i, i2);
        if (h(iE)) {
            int iF = f(iE);
            return (oz3.d(obj, this.d[iF]) && oz3.d(obj2, x(iF))) ? p(iF, iE, tk5Var) : this;
        }
        if (!i(iE)) {
            return this;
        }
        int iT = t(iE);
        ui7 ui7VarS = s(iT);
        if (i2 == 30) {
            mx3 mx3VarH = xu9.h(xu9.i(0, ui7VarS.d.length), 2);
            int i3 = mx3VarH.U;
            int i4 = mx3VarH.V;
            int i5 = mx3VarH.W;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!oz3.d(obj, ui7VarS.d[i3]) || !oz3.d(obj2, ui7VarS.x(i3))) {
                        if (i3 == i4) {
                            ui7VarO = ui7VarS;
                            break;
                        }
                        i3 += i5;
                    } else {
                        ui7VarO = ui7VarS.k(i3, tk5Var);
                        break;
                    }
                }
            } else {
                ui7VarO = ui7VarS;
                break;
            }
            tk5Var2 = tk5Var;
        } else {
            tk5Var2 = tk5Var;
            ui7VarO = ui7VarS.o(i, obj, obj2, i2 + 5, tk5Var2);
        }
        return q(ui7VarS, ui7VarO, iT, iE, tk5Var2.V);
    }

    public final ui7 p(int i, int i2, tk5 tk5Var) {
        tk5Var.c(tk5Var.Z - 1);
        tk5Var.X = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != tk5Var.V) {
            return new ui7(i2 ^ this.a, this.b, t48.c(i, objArr), tk5Var.V);
        }
        this.d = t48.c(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final ui7 q(ui7 ui7Var, ui7 ui7Var2, int i, int i2, sv4 sv4Var) {
        sv4 sv4Var2 = this.c;
        if (ui7Var2 != null) {
            return (sv4Var2 == sv4Var || ui7Var != ui7Var2) ? r(i, ui7Var2, sv4Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (sv4Var2 != sv4Var) {
            return new ui7(this.a, this.b ^ i2, t48.d(i, objArr), sv4Var);
        }
        this.d = t48.d(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final ui7 r(int i, ui7 ui7Var, sv4 sv4Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && ui7Var.d.length == 2 && ui7Var.b == 0) {
            ui7Var.a = this.b;
            return ui7Var;
        }
        if (this.c == sv4Var) {
            objArr[i] = ui7Var;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = ui7Var;
        return new ui7(this.a, this.b, objArrCopyOf, sv4Var);
    }

    public final ui7 s(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (ui7) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c5, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ce, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d1, code lost:
    
        r14.c = w(r7, r2, (defpackage.ui7) r14.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00db, code lost:
    
        return r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ts8 u(int r14, java.lang.Object r15, java.lang.Object r16, int r17) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui7.u(int, java.lang.Object, java.lang.Object, int):ts8");
    }

    public final ui7 v(int i, Object obj, int i2) {
        ui7 ui7VarV;
        int iE = 1 << t48.e(i, i2);
        if (h(iE)) {
            int iF = f(iE);
            if (!oz3.d(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length != 2) {
                return new ui7(this.a ^ iE, this.b, t48.c(iF, objArr), null);
            }
        } else {
            if (!i(iE)) {
                return this;
            }
            int iT = t(iE);
            ui7 ui7VarS = s(iT);
            if (i2 == 30) {
                mx3 mx3VarH = xu9.h(xu9.i(0, ui7VarS.d.length), 2);
                int i3 = mx3VarH.U;
                int i4 = mx3VarH.V;
                int i5 = mx3VarH.W;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!oz3.d(obj, ui7VarS.d[i3])) {
                            if (i3 == i4) {
                                ui7VarV = ui7VarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            Object[] objArr2 = ui7VarS.d;
                            if (objArr2.length != 2) {
                                ui7VarV = new ui7(0, 0, t48.c(i3, objArr2), null);
                                break;
                            }
                            ui7VarV = null;
                            break;
                        }
                    }
                } else {
                    ui7VarV = ui7VarS;
                    break;
                }
            } else {
                ui7VarV = ui7VarS.v(i, obj, i2 + 5);
            }
            if (ui7VarV != null) {
                return ui7VarS != ui7VarV ? w(iT, iE, ui7VarV) : this;
            }
            Object[] objArr3 = this.d;
            if (objArr3.length != 1) {
                return new ui7(this.a, this.b ^ iE, t48.d(iT, objArr3), null);
            }
        }
        return null;
    }

    public final ui7 w(int i, int i2, ui7 ui7Var) {
        Object[] objArr = ui7Var.d;
        if (objArr.length != 2 || ui7Var.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = ui7Var;
            return new ui7(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            ui7Var.a = this.b;
            return ui7Var;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        bt.k(i + 2, i + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        bt.k(iF + 2, iF, i, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new ui7(this.a ^ i2, this.b ^ i2, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
