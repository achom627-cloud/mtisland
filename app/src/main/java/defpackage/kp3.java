package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kp3 {
    public Long a;
    public Long b;
    public Long c;

    static {
        sj7 sj7VarC;
        m26.a(kp3.class);
        try {
            sj7VarC = m26.c(kp3.class);
        } catch (Throwable unused) {
            sj7VarC = null;
        }
        if (sj7VarC != null && sj7VarC.b()) {
            b66.m("TypeInfo for nullable kotlinType ", sj7VarC, " must have isNullable set to true");
        } else if (r27.G("TimeoutConfiguration")) {
            ev2.o("Name can't be blank");
        }
    }

    public kp3() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public static void a(Long l) {
        if (l == null || l.longValue() > 0) {
            return;
        }
        ev2.o("Only positive timeout values are allowed, for infinite timeout use HttpTimeoutConfig.INFINITE_TIMEOUT_MS");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kp3.class != obj.getClass()) {
            return false;
        }
        kp3 kp3Var = (kp3) obj;
        return oz3.d(this.a, kp3Var.a) && oz3.d(this.b, kp3Var.b) && oz3.d(this.c, kp3Var.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l != null ? l.hashCode() : 0) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31;
        Long l3 = this.c;
        return iHashCode2 + (l3 != null ? l3.hashCode() : 0);
    }
}
