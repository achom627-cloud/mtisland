package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ty9 {
    public static final d96 d(nn4 nn4Var) {
        Object objL = nn4Var.l();
        if (objL instanceof d96) {
            return (d96) objL;
        }
        return null;
    }

    public static final float e(d96 d96Var) {
        if (d96Var != null) {
            return d96Var.a;
        }
        return 0.0f;
    }

    public static byte[] h(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrCopyOf = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrCopyOf, i3, i2);
                if (i4 < 0) {
                    break;
                }
                i2 -= i4;
                i3 += i4;
            }
            if (i2 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
            } else {
                int i5 = fileInputStream.read();
                if (i5 != -1) {
                    cx2 cx2Var = new cx2(8193);
                    cx2Var.write(i5);
                    c8a.a(fileInputStream, cx2Var);
                    int size = cx2Var.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrG = cx2Var.g();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    bt.i(i, 0, cx2Var.size(), bArrG, bArrCopyOf);
                }
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ip8.a(fileInputStream, th);
                throw th2;
            }
        }
    }

    public abstract boolean a(c1 c1Var, y0 y0Var, y0 y0Var2);

    public abstract boolean b(c1 c1Var, Object obj, Object obj2);

    public abstract boolean c(c1 c1Var, b1 b1Var, b1 b1Var2);

    public abstract void f(b1 b1Var, b1 b1Var2);

    public abstract void g(b1 b1Var, Thread thread);
}
