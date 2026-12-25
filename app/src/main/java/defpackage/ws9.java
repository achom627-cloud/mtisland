package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ws9 {
    public static final v2 a = new v2("NONE", 2);
    public static final v2 b = new v2("PENDING", 2);

    public static final tz6 a(Object obj) {
        if (obj == null) {
            obj = xc9.a;
        }
        return new tz6(obj);
    }

    public static final int d(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                ev2.o("Step is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    public abstract void b(s96 s96Var, Object obj);

    public abstract String c();

    public void e(l96 l96Var, Object obj) {
        l96Var.getClass();
        if (obj == null) {
            return;
        }
        s96 s96VarR0 = l96Var.r0(c());
        try {
            b(s96VarR0, obj);
            s96VarR0.m0();
            q4a.c(s96VarR0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q4a.c(s96VarR0, th);
                throw th2;
            }
        }
    }

    public long f(l96 l96Var, Object obj) {
        l96Var.getClass();
        if (obj == null) {
            return -1L;
        }
        s96 s96VarR0 = l96Var.r0(c());
        try {
            b(s96VarR0, obj);
            s96VarR0.m0();
            q4a.c(s96VarR0, null);
            if (fz9.c(l96Var) == 0) {
                return -1L;
            }
            s96 s96VarR1 = l96Var.r0("SELECT last_insert_rowid()");
            try {
                s96VarR1.m0();
                long j = s96VarR1.getLong(0);
                q4a.c(s96VarR1, null);
                return j;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    q4a.c(s96VarR1, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                q4a.c(s96VarR0, th3);
                throw th4;
            }
        }
    }
}
