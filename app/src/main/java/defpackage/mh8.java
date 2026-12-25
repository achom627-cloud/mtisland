package defpackage;

import java.nio.charset.Charset;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mh8 extends sa8 {
    public static final Logger o = Logger.getLogger(mh8.class.getName());
    public static final double p;
    public final ng5 a;
    public final Executor b;
    public final boolean c;
    public final gh5 d;
    public final lb8 e;
    public ih8 f;
    public final boolean g;
    public ia8 h;
    public nh8 i;
    public boolean j;
    public boolean k;
    public final ScheduledExecutorService l;
    public qb8 m = qb8.c;
    public final hf3 n;

    static {
        "gzip".getBytes(Charset.forName("US-ASCII"));
        p = 1.0E9d;
    }

    public mh8(ng5 ng5Var, Executor executor, ia8 ia8Var, hf3 hf3Var, ScheduledExecutorService scheduledExecutorService, gh5 gh5Var) {
        bb8 bb8Var = bb8.b;
        this.a = ng5Var;
        ng5Var.getClass();
        System.identityHashCode(this);
        int i = ko8.a;
        if (executor == l09.U) {
            this.b = new in8();
            this.c = true;
        } else {
            this.b = new nn8(executor);
            this.c = false;
        }
        this.d = gh5Var;
        Logger logger = lb8.a;
        lb8 lb8VarC = fb8.a.c();
        this.e = lb8VarC == null ? lb8.b : lb8VarC;
        qd8 qd8Var = (qd8) ng5Var.W;
        this.g = qd8Var == qd8.U || qd8Var == qd8.W;
        this.h = ia8Var;
        this.n = hf3Var;
        this.l = scheduledExecutorService;
    }

    @Override // defpackage.sa8
    public final void a(ra8 ra8Var, od8 od8Var) {
        nh8 dk8Var;
        ia8 ia8Var;
        int i = ko8.a;
        c89.k("Already started", this.i == null);
        c89.k("call was cancelled", !this.j);
        c89.n(ra8Var, "observer");
        c89.n(od8Var, "headers");
        lb8 lb8Var = this.e;
        ia8 ia8Var2 = this.h;
        ha8 ha8Var = yk8.g;
        yk8 yk8Var = (yk8) ia8Var2.b(ha8Var);
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (yk8Var != null) {
            Long l = yk8Var.a;
            if (l != null) {
                long jLongValue = l.longValue();
                mb8 mb8Var = ob8.X;
                Objects.requireNonNull(timeUnit, "units");
                ob8 ob8Var = new ob8(mb8Var, System.nanoTime(), jLongValue);
                ob8 ob8Var2 = this.h.a;
                if (ob8Var2 == null || ob8Var.compareTo(ob8Var2) < 0) {
                    ia8 ia8Var3 = this.h;
                    ia8Var3.getClass();
                    ga8 ga8VarD = ia8.d(ia8Var3);
                    ga8VarD.a = ob8Var;
                    this.h = new ia8(ga8VarD);
                }
            }
            Boolean bool = yk8Var.b;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                ia8 ia8Var4 = this.h;
                ia8Var4.getClass();
                if (zBooleanValue) {
                    ga8 ga8VarD2 = ia8.d(ia8Var4);
                    ga8VarD2.e = Boolean.TRUE;
                    ia8Var = new ia8(ga8VarD2);
                } else {
                    ga8 ga8VarD3 = ia8.d(ia8Var4);
                    ga8VarD3.e = Boolean.FALSE;
                    ia8Var = new ia8(ga8VarD3);
                }
                this.h = ia8Var;
            }
            Integer num = yk8Var.c;
            if (num != null) {
                ia8 ia8Var5 = this.h;
                Integer num2 = ia8Var5.f;
                if (num2 != null) {
                    int iMin = Math.min(num2.intValue(), num.intValue());
                    c89.f(iMin, "invalid maxsize %s", iMin >= 0);
                    ga8 ga8VarD4 = ia8.d(ia8Var5);
                    ga8VarD4.f = Integer.valueOf(iMin);
                    this.h = new ia8(ga8VarD4);
                } else {
                    int iIntValue = num.intValue();
                    c89.f(iIntValue, "invalid maxsize %s", iIntValue >= 0);
                    ga8 ga8VarD5 = ia8.d(ia8Var5);
                    ga8VarD5.f = num;
                    this.h = new ia8(ga8VarD5);
                }
            }
            Integer num3 = yk8Var.d;
            if (num3 != null) {
                ia8 ia8Var6 = this.h;
                Integer num4 = ia8Var6.g;
                if (num4 != null) {
                    int iMin2 = Math.min(num4.intValue(), num3.intValue());
                    c89.f(iMin2, "invalid maxsize %s", iMin2 >= 0);
                    ga8 ga8VarD6 = ia8.d(ia8Var6);
                    ga8VarD6.g = Integer.valueOf(iMin2);
                    this.h = new ia8(ga8VarD6);
                } else {
                    int iIntValue2 = num3.intValue();
                    c89.f(iIntValue2, "invalid maxsize %s", iIntValue2 >= 0);
                    ga8 ga8VarD7 = ia8.d(ia8Var6);
                    ga8VarD7.g = num3;
                    this.h = new ia8(ga8VarD7);
                }
            }
        }
        za8 za8Var = za8.a;
        qb8 qb8Var = this.m;
        od8Var.b(dj8.h);
        od8Var.b(dj8.d);
        jd8 jd8Var = dj8.e;
        od8Var.b(jd8Var);
        byte[] bArr = qb8Var.b;
        if (bArr.length != 0) {
            od8Var.a(jd8Var, bArr);
        }
        od8Var.b(dj8.f);
        od8Var.b(dj8.g);
        ob8 ob8Var3 = this.h.a;
        ob8 ob8Var4 = ob8Var3 == null ? null : ob8Var3;
        boolean z = ob8Var4 != null && ob8Var4.equals(null);
        ih8 ih8Var = new ih8(this, ob8Var4, z);
        this.f = ih8Var;
        if (ob8Var4 == null || ih8Var.W > 0) {
            hf3 hf3Var = this.n;
            ng5 ng5Var = this.a;
            ia8 ia8Var7 = this.h;
            rk8 rk8Var = (rk8) hf3Var.a;
            if (rk8Var.U) {
                yk8 yk8Var2 = (yk8) ia8Var7.b(ha8Var);
                dk8Var = new dk8(hf3Var, ng5Var, od8Var, ia8Var7, yk8Var2 == null ? null : yk8Var2.e, yk8Var2 == null ? null : yk8Var2.f, lb8Var);
            } else {
                wa8[] wa8VarArrC = dj8.c(ia8Var7, od8Var, 0, false, false);
                lb8 lb8VarA = lb8Var.a();
                try {
                    dk8Var = rk8Var.C.e(ng5Var, od8Var, ia8Var7, wa8VarArrC);
                    lb8Var.b(lb8VarA);
                } catch (Throwable th) {
                    lb8Var.b(lb8VarA);
                    throw th;
                }
            }
            this.i = dk8Var;
        } else {
            wa8[] wa8VarArrC2 = dj8.c(this.h, od8Var, 0, false, false);
            String str = true != z ? "CallOptions" : "Context";
            Long l2 = (Long) this.h.b(wa8.a);
            double d = this.f.W;
            double d2 = p;
            this.i = new oi8(pe8.h.e(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str, Double.valueOf(d / d2), Double.valueOf(l2 == null ? 0.0d : l2.longValue() / d2))), oh8.U, wa8VarArrC2);
        }
        if (this.c) {
            this.i.o();
        }
        Integer num5 = this.h.f;
        if (num5 != null) {
            this.i.k(num5.intValue());
        }
        Integer num6 = this.h.g;
        if (num6 != null) {
            this.i.t(num6.intValue());
        }
        if (ob8Var4 != null) {
            this.i.j(ob8Var4);
        }
        this.i.f(za8Var);
        this.i.h(this.m);
        gh5 gh5Var = this.d;
        ((xj8) gh5Var.W).zza();
        ((xn8) gh5Var.V).zza();
        this.i.s(new uu4(this, ra8Var));
        ih8 ih8Var2 = this.f;
        if (ih8Var2.Y) {
            return;
        }
        if (ih8Var2.V && !ih8Var2.U) {
            mh8 mh8Var = ih8Var2.Z;
            if (mh8Var.l != null) {
                ih8Var2.X = mh8Var.l.schedule(new wj8(ih8Var2), ih8Var2.W, timeUnit);
            }
        }
        if (ih8Var2.Y) {
            ih8Var2.Y = true;
            ScheduledFuture scheduledFuture = ih8Var2.X;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
        }
    }

    @Override // defpackage.sa8
    public final void b(int i) {
        int i2 = ko8.a;
        c89.k("Not started", this.i != null);
        c89.e("Number requested must be non-negative", i >= 0);
        this.i.l(i);
    }

    @Override // defpackage.sa8
    public final void c(String str, Throwable th) {
        int i = ko8.a;
        if (str == null && th == null) {
            CancellationException cancellationException = new CancellationException("Cancelled without a message or cause");
            o.logp(Level.WARNING, "io.grpc.internal.ClientCallImpl", "cancelInternal", "Cancelling without a message or cause is suboptimal", (Throwable) cancellationException);
            th = cancellationException;
        }
        if (this.j) {
            return;
        }
        this.j = true;
        try {
            if (this.i != null) {
                pe8 pe8Var = pe8.f;
                pe8 pe8VarE = str != null ? pe8Var.e(str) : pe8Var.e("Call cancelled without message");
                if (th != null) {
                    pe8VarE = pe8VarE.d(th);
                }
                this.i.v(pe8VarE);
            }
        } finally {
            ih8 ih8Var = this.f;
            if (ih8Var != null) {
                ih8Var.Y = true;
                ScheduledFuture scheduledFuture = ih8Var.X;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
            }
        }
    }

    @Override // defpackage.sa8
    public final void d() {
        int i = ko8.a;
        c89.k("Not started", this.i != null);
        c89.k("call was cancelled", !this.j);
        c89.k("call already half-closed", !this.k);
        this.k = true;
        this.i.d();
    }

    @Override // defpackage.sa8
    public final void e(Object obj) {
        int i = ko8.a;
        c89.k("Not started", this.i != null);
        c89.k("call was cancelled", !this.j);
        c89.k("call was half-closed", !this.k);
        try {
            nh8 nh8Var = this.i;
            if (nh8Var instanceof dk8) {
                ((dk8) nh8Var).w(obj);
            } else {
                ((ho8) this.a.Z).getClass();
                gb0 gb0Var = new gb0();
                gb0Var.V = (h68) obj;
                nh8Var.q(gb0Var);
            }
            if (this.g) {
                return;
            }
            this.i.g();
        } catch (Error e) {
            this.i.v(pe8.f.e("Client sendMessage() failed with Error"));
            throw e;
        } catch (RuntimeException e2) {
            this.i.v(pe8.f.d(e2).e("Failed to stream message"));
        }
    }

    @Override // defpackage.sa8
    public final boolean f() {
        if (this.k) {
            return false;
        }
        return this.i.a();
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.a, "method");
        return j30VarC.toString();
    }
}
