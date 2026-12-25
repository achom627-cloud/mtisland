package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vv {
    public final long a;
    public final long b;
    public final long c;

    public vv(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        long j4 = kd7.c;
        if (kd7.a(j, j4)) {
            ev2.o("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for minFontSize. Try using other values e.g. 10.sp");
            throw null;
        }
        if (kd7.a(j2, j4)) {
            ev2.o("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for maxFontSize. Try using other values e.g. 100.sp");
            throw null;
        }
        if (kd7.a(j3, j4)) {
            ev2.o("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for stepSize. Try using other values e.g. 0.25.sp");
            throw null;
        }
        if (ld7.a(kd7.b(j), kd7.b(j2))) {
            jaa.b(j, j2);
            if (Float.compare(kd7.c(j), kd7.c(j2)) > 0) {
                this.a = j2;
            }
        }
        if (ld7.a(kd7.b(j3), 4294967296L)) {
            long jG = jaa.g(1.0E-4f, 4294967296L);
            jaa.b(j3, jG);
            if (Float.compare(kd7.c(j3), kd7.c(jG)) < 0) {
                ev2.o("AutoSize.StepBased: stepSize must be greater than or equal to 0.0001f.sp");
                throw null;
            }
        }
        if (kd7.c(this.a) < 0.0f) {
            ev2.o("AutoSize.StepBased: minFontSize must not be negative");
            throw null;
        }
        if (kd7.c(j2) >= 0.0f) {
            return;
        }
        ev2.o("AutoSize.StepBased: maxFontSize must not be negative");
        throw null;
    }

    public static boolean a(sc7 sc7Var) {
        vv4 vv4Var = sc7Var.b;
        long j = sc7Var.c;
        int i = sc7Var.a.f;
        if (i == 1 || i == 3) {
            return ((float) ((int) (j >> 32))) < vv4Var.d || vv4Var.c || ((float) ((int) (j & 4294967295L))) < vv4Var.e;
        }
        if (i != 4 && i != 5 && i != 2) {
            ev2.o(kq5.o("TextOverflow type ", daa.c(i), " is not supported."));
            return false;
        }
        int i2 = vv4Var.f;
        if (i2 != 0) {
            if (i2 == 1) {
                return sc7Var.k(0);
            }
            if (i == 4 || i == 5) {
                return ((float) ((int) (j >> 32))) < vv4Var.d || vv4Var.c || ((float) ((int) (j & 4294967295L))) < vv4Var.e;
            }
            if (i == 2) {
                return sc7Var.k(i2 - 1);
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof vv)) {
            return false;
        }
        vv vvVar = (vv) obj;
        return kd7.a(vvVar.a, this.a) && kd7.a(vvVar.b, this.b) && kd7.a(vvVar.c, this.c);
    }

    public final int hashCode() {
        ld7[] ld7VarArr = kd7.b;
        return Long.hashCode(this.c) + uq1.c(Long.hashCode(this.a) * 31, 31, this.b);
    }
}
