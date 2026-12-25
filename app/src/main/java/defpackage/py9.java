package defpackage;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class py9 {
    public static final p86 a(float f, float f2, float f3, float f4, float f5, float f6) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        return new p86(f, f2, f3, f4, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static final p86 b(x16 x16Var, long j, long j2, long j3, long j4) {
        return new p86(x16Var.a, x16Var.b, x16Var.c, x16Var.d, j, j2, j3, j4);
    }

    public static final p86 c(float f, float f2, float f3, float f4, long j) {
        return a(f, f2, f3, f4, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(File file, z83 z83Var, sp1 sp1Var) throws IOException {
        sz2 sz2Var;
        if (sp1Var instanceof sz2) {
            sz2Var = (sz2) sp1Var;
            int i = sz2Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                sz2Var.Z = i - Integer.MIN_VALUE;
            } else {
                sz2Var = new sz2(sp1Var);
            }
        } else {
            sz2Var = new sz2(sp1Var);
        }
        Object obj = sz2Var.Y;
        int i2 = sz2Var.Z;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                File file2 = sz2Var.X;
                fy9.e(obj);
                return obj;
            }
            fy9.e(obj);
            sz2Var.X = file;
            sz2Var.Z = 1;
            Object objN = z83Var.n(sz2Var);
            Object obj2 = hr1.U;
            return objN == obj2 ? obj2 : objN;
        } catch (IOException e) {
            if (e instanceof mr1) {
                throw e;
            }
            file.getClass();
            if (!file.exists()) {
                throw ny9.b(file, e);
            }
            if (file.isFile()) {
                if (file.canRead()) {
                    if (file.canWrite()) {
                        throw ny9.b(file, e);
                    }
                    throw ny9.b(file, e);
                }
                if (file.canWrite()) {
                    throw ny9.b(file, e);
                }
                throw ny9.b(file, e);
            }
            if (file.canRead()) {
                if (file.canWrite()) {
                    throw ny9.b(file, e);
                }
                throw ny9.b(file, e);
            }
            if (file.canWrite()) {
                throw ny9.b(file, e);
            }
            throw ny9.b(file, e);
        }
    }

    public static void e(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            e83.e(i3, hi0.n(i, i2, "startIndex: ", ", endIndex: ", ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ev2.o(hi0.i(i, i2, "startIndex: ", " > endIndex: "));
        }
    }

    public static void f(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            e83.e(i3, hi0.n(i, i2, "fromIndex: ", ", toIndex: ", ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ev2.o(hi0.i(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }

    public static final boolean g(p86 p86Var) {
        long j = p86Var.e;
        return (j >>> 32) == (4294967295L & j) && j == p86Var.f && j == p86Var.g && j == p86Var.h;
    }
}
