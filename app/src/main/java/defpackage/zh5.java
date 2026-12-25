package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zh5 {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        ld7[] ld7VarArr = kd7.b;
        a = kd7.c;
    }

    public static final yh5 a(yh5 yh5Var, int i, int i2, long j, ec7 ec7Var, cm5 cm5Var, bd4 bd4Var, int i3, int i4, yc7 yc7Var) {
        long j2;
        int i5 = i;
        int i6 = i2;
        long j3 = j;
        ec7 ec7Var2 = ec7Var;
        cm5 cm5Var2 = cm5Var;
        bd4 bd4Var2 = bd4Var;
        int i7 = i3;
        int i8 = i4;
        yc7 yc7Var2 = yc7Var;
        if (i5 == 0 || i5 == yh5Var.a) {
            ld7[] ld7VarArr = kd7.b;
            if ((j3 & 1095216660480L) == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                if (kd7.a(j3, yh5Var.c)) {
                }
            }
            if ((ec7Var2 == null || ec7Var2.equals(yh5Var.d)) && ((i6 == 0 || i6 == yh5Var.b) && ((cm5Var2 == null || cm5Var2.equals(yh5Var.e)) && ((bd4Var2 == null || bd4Var2.equals(yh5Var.f)) && ((i7 == 0 || i7 == yh5Var.g) && ((i8 == 0 || i8 == yh5Var.h) && (yc7Var2 == null || yc7Var2.equals(yh5Var.i)))))))) {
                return yh5Var;
            }
        } else {
            j2 = 0;
        }
        ld7[] ld7VarArr2 = kd7.b;
        if ((j3 & 1095216660480L) == j2) {
            j3 = yh5Var.c;
        }
        if (ec7Var2 == null) {
            ec7Var2 = yh5Var.d;
        }
        if (i5 == 0) {
            i5 = yh5Var.a;
        }
        if (i6 == 0) {
            i6 = yh5Var.b;
        }
        cm5 cm5Var3 = yh5Var.e;
        if (cm5Var3 != null && cm5Var2 == null) {
            cm5Var2 = cm5Var3;
        }
        if (bd4Var2 == null) {
            bd4Var2 = yh5Var.f;
        }
        if (i7 == 0) {
            i7 = yh5Var.g;
        }
        if (i8 == 0) {
            i8 = yh5Var.h;
        }
        if (yc7Var2 == null) {
            yc7Var2 = yh5Var.i;
        }
        return new yh5(i5, i6, j3, ec7Var2, cm5Var2, bd4Var2, i7, i8, yc7Var2);
    }
}
