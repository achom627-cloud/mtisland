package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vq7 {
    public static final long a = jn1.b(0, 0, 0, 0, 5);
    public static final /* synthetic */ int b = 0;

    /* JADX WARN: Code duplicated, block: B:6:0x0014 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public static final pt6 a(zo1 zo1Var, ra3 ra3Var) {
        Object obj;
        Object obj2;
        boolean zD = oz3.d(zo1Var, yo1.e);
        boolean zG = ra3Var.g(zD);
        Object objO = ra3Var.O();
        if (zG) {
            if (zD) {
                obj = pt6.a;
            } else {
                ln1 ln1Var = new ln1();
                ln1Var.b = a;
                ln1Var.c = new ArrayList();
                obj = ln1Var;
            }
            Object obj3 = obj;
            ra3Var.k0(obj3);
            obj2 = obj3;
        } else {
            obj2 = objO;
            if (objO == wk1.a) {
                if (zD) {
                    obj = pt6.a;
                } else {
                    ln1 ln1Var2 = new ln1();
                    ln1Var2.b = a;
                    ln1Var2.c = new ArrayList();
                    obj = ln1Var2;
                }
                Object obj4 = obj;
                ra3Var.k0(obj4);
                obj2 = obj4;
            }
        }
        return (pt6) obj2;
    }

    public static final long b(long j) {
        int i = ln4.i(Float.intBitsToFloat((int) (j >> 32)));
        return (((long) ln4.i(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) i) << 32);
    }

    public static void c(String str) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". " + kq5.o("If you wish to display this ", str, ", use androidx.compose.foundation.Image."));
    }
}
