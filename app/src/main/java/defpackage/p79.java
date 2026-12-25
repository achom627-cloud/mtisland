package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p79 {
    public static final kw2 a = new kw2(0);
    public static final /* synthetic */ int b = 0;

    public static final boolean a(x16 x16Var, float f, float f2) {
        float f3 = x16Var.a;
        if (f > x16Var.c || f3 > f) {
            return false;
        }
        return f2 <= x16Var.d && x16Var.b <= f2;
    }

    public static int b(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iL = r79.l(obj);
        int i2 = iL & i;
        int iC = c(i2, obj3);
        if (iC != 0) {
            int i3 = ~i;
            int i4 = iL & i3;
            int i5 = -1;
            while (true) {
                int i6 = iC - 1;
                int i7 = iArr[i6];
                int i8 = i7 & i;
                if ((i7 & i3) != i4 || !u69.d(obj, objArr[i6]) || (objArr2 != null && !u69.d(obj2, objArr2[i6]))) {
                    if (i8 == 0) {
                        break;
                    }
                    i5 = i6;
                    iC = i8;
                } else {
                    if (i5 == -1) {
                        e(i2, obj3, i8);
                        return i6;
                    }
                    iArr[i5] = (iArr[i5] & i3) | (i8 & i);
                    return i6;
                }
            }
        }
        return -1;
    }

    public static int c(int i, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & 255;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i] : ((int[]) obj)[i];
    }

    public static Object d(int i) {
        if (i < 2 || i > 1073741824 || Integer.highestOneBit(i) != i) {
            ev2.o(kq5.n("must be power of 2 between 2^1 and 2^30: ", i));
            return null;
        }
        if (i <= 256) {
            return new byte[i];
        }
        return i <= 65536 ? new short[i] : new int[i];
    }

    public static void e(int i, Object obj, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }
}
