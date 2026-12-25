package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hw6 implements Iterable, h34 {
    public static final hw6 Y = new hw6(0, 0, 0, null);
    public final long U;
    public final long V;
    public final long W;
    public final long[] X;

    public hw6(long j, long j2, long j3, long[] jArr) {
        this.U = j;
        this.V = j2;
        this.W = j3;
        this.X = jArr;
    }

    public final hw6 b(hw6 hw6Var) {
        long[] jArr;
        hw6 hw6VarC = this;
        hw6 hw6Var2 = Y;
        if (hw6Var == hw6Var2) {
            return hw6VarC;
        }
        if (hw6VarC == hw6Var2) {
            return hw6Var2;
        }
        long j = hw6Var.W;
        long j2 = hw6Var.W;
        long[] jArr2 = hw6Var.X;
        long j3 = hw6Var.V;
        long j4 = hw6Var.U;
        long j5 = hw6VarC.W;
        if (j == j5 && jArr2 == (jArr = hw6VarC.X)) {
            return new hw6(hw6VarC.U & (~j4), hw6VarC.V & (~j3), j5, jArr);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                hw6VarC = hw6VarC.c(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    hw6VarC = hw6VarC.c(((long) i) + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    hw6VarC = hw6VarC.c(((long) i2) + j2 + 64);
                }
            }
        }
        return hw6VarC;
    }

    public final hw6 c(long j) {
        long[] jArr;
        int iC;
        long[] jArr2;
        long j2 = j - this.W;
        if (oz3.f(j2, 0L) >= 0 && oz3.f(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.V;
            if ((j4 & j3) != 0) {
                return new hw6(this.U, j4 & (~j3), this.W, this.X);
            }
        } else if (oz3.f(j2, 64L) >= 0 && oz3.f(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.U;
            if ((j6 & j5) != 0) {
                return new hw6(j6 & (~j5), this.V, this.W, this.X);
            }
        } else if (oz3.f(j2, 0L) < 0 && (jArr = this.X) != null && (iC = z4a.c(jArr, j)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (iC > 0) {
                    bt.m(jArr, jArr3, 0, 0, iC);
                }
                if (iC < i) {
                    bt.m(jArr, jArr3, iC, iC + 1, length);
                }
                jArr2 = jArr3;
            }
            return new hw6(this.U, this.V, this.W, jArr2);
        }
        return this;
    }

    public final boolean e(long j) {
        long[] jArr;
        long j2 = j - this.W;
        if (oz3.f(j2, 0L) >= 0 && oz3.f(j2, 64L) < 0) {
            return ((1 << ((int) j2)) & this.V) != 0;
        }
        if (oz3.f(j2, 64L) < 0 || oz3.f(j2, 128L) >= 0) {
            return oz3.f(j2, 0L) <= 0 && (jArr = this.X) != null && z4a.c(jArr, j) >= 0;
        }
        return ((1 << (((int) j2) + (-64))) & this.U) != 0;
    }

    public final hw6 h(hw6 hw6Var) {
        hw6 hw6VarI;
        long[] jArr;
        hw6 hw6VarI2 = this;
        hw6 hw6Var2 = Y;
        if (hw6Var == hw6Var2) {
            return hw6VarI2;
        }
        if (hw6VarI2 == hw6Var2) {
            return hw6Var;
        }
        long j = hw6Var.W;
        long j2 = hw6Var.W;
        long[] jArr2 = hw6Var.X;
        long j3 = hw6Var.V;
        long j4 = hw6Var.U;
        long j5 = hw6VarI2.W;
        long j6 = hw6VarI2.V;
        long j7 = hw6VarI2.U;
        if (j == j5 && jArr2 == (jArr = hw6VarI2.X)) {
            return new hw6(j7 | j4, j6 | j3, j5, jArr);
        }
        int i = 0;
        long[] jArr3 = hw6VarI2.X;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    hw6VarI2 = hw6VarI2.i(j8);
                }
            }
            if (j3 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j3) != 0) {
                        hw6VarI2 = hw6VarI2.i(((long) i2) + j2);
                    }
                }
            }
            if (j4 != 0) {
                while (i < 64) {
                    if (((1 << i) & j4) != 0) {
                        hw6VarI2 = hw6VarI2.i(((long) i) + j2 + 64);
                    }
                    i++;
                }
            }
            return hw6VarI2;
        }
        if (jArr3 != null) {
            hw6VarI = hw6Var;
            for (long j9 : jArr3) {
                hw6VarI = hw6VarI.i(j9);
            }
        } else {
            hw6VarI = hw6Var;
        }
        long j10 = hw6VarI2.W;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    hw6VarI = hw6VarI.i(((long) i3) + j10);
                }
            }
        }
        if (j7 != 0) {
            while (i < 64) {
                if (((1 << i) & j7) != 0) {
                    hw6VarI = hw6VarI.i(((long) i) + j10 + 64);
                }
                i++;
            }
        }
        return hw6VarI;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0152  */
    public final hw6 i(long j) {
        long[] jArr;
        long j2;
        long j3;
        long[] jArr2;
        long[] jArr3;
        int i;
        px4 px4Var;
        long j4 = this.W;
        long j5 = j - j4;
        long j6 = 0;
        int iF = oz3.f(j5, 0L);
        long j7 = this.V;
        if (iF < 0 || oz3.f(j5, 64L) >= 0) {
            int iF2 = oz3.f(j5, 64L);
            long j8 = this.U;
            int i2 = 64;
            if (iF2 < 0 || oz3.f(j5, 128L) >= 0) {
                int iF3 = oz3.f(j5, 128L);
                long[] jArr4 = this.X;
                if (iF3 < 0) {
                    if (jArr4 == null) {
                        return new hw6(this.U, this.V, this.W, new long[]{j});
                    }
                    int iC = z4a.c(jArr4, j);
                    if (iC < 0) {
                        int i3 = -(iC + 1);
                        int length = jArr4.length;
                        long[] jArr5 = new long[length + 1];
                        bt.m(jArr4, jArr5, 0, 0, i3);
                        bt.m(jArr4, jArr5, i3 + 1, i3, length);
                        jArr5[i3] = j;
                        return new hw6(this.U, this.V, this.W, jArr5);
                    }
                } else if (!e(j)) {
                    long j9 = ((j + 1) / 64) * 64;
                    if (oz3.f(j9, 0L) < 0) {
                        j9 = 9223372036854775680L;
                    }
                    long j10 = j8;
                    o83 o83Var = null;
                    while (true) {
                        if (oz3.f(j4, j9) >= 0) {
                            jArr = null;
                            j2 = j4;
                            j3 = j7;
                            break;
                        }
                        if (j7 != j6) {
                            if (o83Var == null) {
                                o83Var = new o83();
                                if (jArr4 != null) {
                                    long[] jArrCopyOf = Arrays.copyOf(jArr4, jArr4.length);
                                    jArr = null;
                                    px4Var = new px4(jArrCopyOf.length);
                                    int i4 = px4Var.b;
                                    if (i4 < 0) {
                                        ev2.j("");
                                        throw null;
                                    }
                                    j3 = j6;
                                    if (jArrCopyOf.length != 0) {
                                        int length2 = jArrCopyOf.length + i4;
                                        long[] jArr6 = px4Var.a;
                                        if (jArr6.length < length2) {
                                            px4Var.a = Arrays.copyOf(jArr6, Math.max(length2, (jArr6.length * 3) / 2));
                                        }
                                        long[] jArr7 = px4Var.a;
                                        int i5 = px4Var.b;
                                        if (i4 != i5) {
                                            bt.m(jArr7, jArr7, jArrCopyOf.length + i4, i4, i5);
                                        }
                                        bt.m(jArrCopyOf, jArr7, i4, 0, jArrCopyOf.length);
                                        px4Var.b += jArrCopyOf.length;
                                    }
                                } else {
                                    j3 = j6;
                                    jArr = null;
                                    px4Var = new px4();
                                }
                                o83Var.U = px4Var;
                            } else {
                                j3 = j6;
                                jArr = null;
                            }
                            i = i2;
                            for (int i6 = 0; i6 < i; i6++) {
                                if (((1 << i6) & j7) != j3) {
                                    ((px4) o83Var.U).a(((long) i6) + j4);
                                }
                            }
                        } else {
                            j3 = j6;
                            i = i2;
                            jArr = null;
                        }
                        if (j10 == j3) {
                            j2 = j9;
                            break;
                        }
                        j4 += 64;
                        i2 = i;
                        j7 = j10;
                        j6 = j3;
                        j10 = j6;
                    }
                    if (o83Var == null) {
                        jArr2 = jArr4;
                    } else {
                        px4 px4Var2 = (px4) o83Var.U;
                        int i7 = px4Var2.b;
                        if (i7 == 0) {
                            jArr3 = jArr;
                        } else {
                            long[] jArr8 = new long[i7];
                            long[] jArr9 = px4Var2.a;
                            for (int i8 = 0; i8 < i7; i8++) {
                                jArr8[i8] = jArr9[i8];
                            }
                            jArr3 = jArr8;
                        }
                        if (jArr3 == null) {
                            jArr2 = jArr4;
                        } else {
                            jArr2 = jArr3;
                        }
                    }
                    return new hw6(j10, j3, j2, jArr2).i(j);
                }
            } else {
                long j11 = 1 << (((int) j5) - 64);
                if ((j8 & j11) == 0) {
                    return new hw6(j8 | j11, this.V, this.W, this.X);
                }
            }
        } else {
            long j12 = 1 << ((int) j5);
            if ((j7 & j12) == 0) {
                return new hw6(this.U, j7 | j12, this.W, this.X);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ol6.a(new gw6(this, null));
    }

    public final String toString() {
        String string = super.toString();
        ArrayList arrayList = new ArrayList(ye1.r(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) obj.toString());
            }
        }
        sb.append((CharSequence) "");
        return string + " [" + sb.toString() + "]";
    }
}
