package defpackage;

import android.graphics.Typeface;
import android.os.Parcel;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wp implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ wp(jg8 jg8Var, int i, Parcel parcel) {
        this.U = 2;
        this.W = jg8Var;
        this.V = i;
        this.X = parcel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        ie0 ie0Var;
        ArrayList arrayList2;
        String str;
        String str2;
        switch (this.U) {
            case 0:
                ((TextView) this.W).setTypeface((Typeface) this.X, this.V);
                return;
            case 1:
                vd4 vd4Var = (vd4) this.X;
                int i = this.V;
                le4 le4Var = (le4) this.W;
                boolean z = vd4Var.W;
                AtomicInteger atomicInteger = vd4Var.X;
                ArrayList arrayList3 = vd4Var.V;
                if (!vd4Var.isDone()) {
                    try {
                        if (arrayList3 != null) {
                            bj9.f("Tried to set value from future which is not done", le4Var.isDone());
                            arrayList3.set(i, d89.e(le4Var));
                            int iDecrementAndGet = atomicInteger.decrementAndGet();
                            bj9.f("Less than 0 remaining futures", iDecrementAndGet >= 0);
                            if (iDecrementAndGet == 0) {
                                if (arrayList != null) {
                                    ie0Var = vd4Var.Z;
                                    arrayList2 = new ArrayList(arrayList);
                                    ie0Var.a(arrayList2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    } catch (ExecutionException e) {
                        if (z) {
                            vd4Var.Z.c(e.getCause());
                        }
                        int iDecrementAndGet2 = atomicInteger.decrementAndGet();
                        bj9.f("Less than 0 remaining futures", iDecrementAndGet2 >= 0);
                        if (iDecrementAndGet2 == 0) {
                            if (arrayList != null) {
                                ie0Var = vd4Var.Z;
                                arrayList2 = new ArrayList(arrayList);
                            }
                            return;
                        }
                        return;
                    } catch (RuntimeException e2) {
                        if (z) {
                            vd4Var.Z.c(e2);
                        }
                        int iDecrementAndGet3 = atomicInteger.decrementAndGet();
                        bj9.f("Less than 0 remaining futures", iDecrementAndGet3 >= 0);
                        if (iDecrementAndGet3 == 0) {
                            if (arrayList != null) {
                                ie0Var = vd4Var.Z;
                                arrayList2 = new ArrayList(arrayList);
                            }
                            return;
                        }
                        return;
                    } catch (Error e3) {
                        vd4Var.Z.c(e3);
                        int iDecrementAndGet4 = atomicInteger.decrementAndGet();
                        bj9.f("Less than 0 remaining futures", iDecrementAndGet4 >= 0);
                        if (iDecrementAndGet4 == 0) {
                            if (arrayList != null) {
                                ie0Var = vd4Var.Z;
                                arrayList2 = new ArrayList(arrayList);
                            }
                            return;
                        }
                        return;
                    } catch (CancellationException unused) {
                        if (z) {
                            vd4Var.cancel(false);
                        }
                        int iDecrementAndGet5 = atomicInteger.decrementAndGet();
                        bj9.f("Less than 0 remaining futures", iDecrementAndGet5 >= 0);
                        if (iDecrementAndGet5 == 0) {
                            if (arrayList != null) {
                                ie0Var = vd4Var.Z;
                                arrayList2 = new ArrayList(arrayList);
                            }
                            return;
                        }
                        return;
                    } finally {
                        int iDecrementAndGet6 = atomicInteger.decrementAndGet();
                        bj9.f("Less than 0 remaining futures", iDecrementAndGet6 >= 0);
                        if (iDecrementAndGet6 == 0) {
                            arrayList = vd4Var.V;
                            if (arrayList != null) {
                                vd4Var.Z.a(new ArrayList(arrayList));
                            }
                            bj9.f(null, vd4Var.isDone());
                        }
                    }
                }
                bj9.f("Future was done before all dependencies completed", z);
                return;
            case 2:
                jg8 jg8Var = (jg8) this.W;
                int i2 = this.V;
                Parcel parcel = (Parcel) this.X;
                try {
                    try {
                        boolean zTransact = jg8Var.b.transact(i2, parcel, null, 1);
                        parcel.recycle();
                        if (zTransact) {
                            return;
                        }
                        jg8.d.logp(Level.FINEST, "io.grpc.binder.internal.OneWayBinderProxy$InProcessImpl", "transact", "A oneway transaction was not understood - ignoring");
                        return;
                    } catch (Throwable th) {
                        parcel.recycle();
                        throw th;
                    }
                } catch (Exception e4) {
                    jg8.d.logp(Level.FINEST, "io.grpc.binder.internal.OneWayBinderProxy$InProcessImpl", "transact", "A oneway transaction threw - ignoring", (Throwable) e4);
                    return;
                }
            default:
                nn1 nn1Var = rb8.e;
                x8a x8aVar = (x8a) this.X;
                rj8 rj8Var = (rj8) x8aVar.X;
                if (rj8Var.w.a == db8.Y) {
                    return;
                }
                nj8 nj8Var = (nj8) x8aVar.W;
                if (rj8Var.v == nj8Var) {
                    rj8Var.v = null;
                    rj8Var.m.s();
                    rj8Var.i(db8.X);
                    String strB = x8a.B(rj8Var.m.t());
                    String str3 = (String) rj8Var.m.t().a.get(nn1Var);
                    str = str3 != null ? str3 : "";
                    int i3 = this.V;
                    y30 y30Var = rj8Var.m;
                    switch (i3) {
                        case 1:
                            str2 = "subchannel shutdown";
                            break;
                        case 2:
                            str2 = "connection reset";
                            break;
                        case 3:
                            str2 = "connection timed out";
                            break;
                        case 4:
                            str2 = "connection aborted";
                            break;
                        case 5:
                            str2 = "socket error";
                            break;
                        case 6:
                            str2 = "unknown";
                            break;
                        default:
                            throw null;
                    }
                    String strA = x8a.A((ke8) y30Var.t().a.get(vx9.a));
                    String str4 = rj8Var.z;
                    sd8 sd8Var = rj8Var.y.a;
                    dd8 dd8Var = wn8.b;
                    jx8 jx8VarQ = nw8.q(str4);
                    Object[] objArr = {strB, str, str2};
                    m89.j(3, objArr);
                    sd8Var.d(dd8Var, jx8VarQ, nw8.r(3, objArr));
                    dd8 dd8Var2 = wn8.e;
                    jx8 jx8VarQ2 = nw8.q(str4);
                    Object[] objArr2 = {strA, strB, str};
                    m89.j(3, objArr2);
                    sd8Var.k(dd8Var2, -1L, jx8VarQ2, nw8.r(3, objArr2));
                    return;
                }
                if (rj8Var.u == nj8Var) {
                    String strB2 = x8a.B(rj8Var.m.t());
                    String str5 = (String) rj8Var.m.t().a.get(nn1Var);
                    str = str5 != null ? str5 : "";
                    String str6 = rj8Var.z;
                    sd8 sd8Var2 = rj8Var.y.a;
                    dd8 dd8Var3 = wn8.d;
                    jx8 jx8VarQ3 = nw8.q(str6);
                    Object[] objArr3 = {strB2, str};
                    m89.j(2, objArr3);
                    sd8Var2.d(dd8Var3, jx8VarQ3, nw8.r(2, objArr3));
                    c89.l(rj8Var.w.a, "Expected state is CONNECTING, actual state is %s", rj8Var.w.a == db8.U);
                    y30 y30Var2 = rj8Var.m;
                    rb8 rb8Var = (rb8) ((List) y30Var2.W).get(y30Var2.U);
                    int i4 = y30Var2.V + 1;
                    y30Var2.V = i4;
                    if (i4 >= rb8Var.a.size()) {
                        y30Var2.U++;
                        y30Var2.V = 0;
                    }
                    y30 y30Var3 = rj8Var.m;
                    if (y30Var3.U < ((List) y30Var3.W).size()) {
                        rj8Var.h();
                        return;
                    }
                    rj8Var.u = null;
                    rj8Var.m.s();
                    pe8 pe8Var = (pe8) this.W;
                    we8 we8Var = rj8Var.l;
                    we8Var.c();
                    c89.e("The error status must not be OK", !pe8Var.f());
                    rj8Var.f(new eb8(db8.W, pe8Var));
                    if (rj8Var.j) {
                        return;
                    }
                    if (rj8Var.A == null) {
                        rj8Var.A = new ni8();
                    }
                    long jA = rj8Var.A.a();
                    lv8 lv8Var = rj8Var.o;
                    long jNanoTime = jA - (lv8Var.a ? System.nanoTime() - lv8Var.b : 0L);
                    rj8Var.i.b(2, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", rj8.g(pe8Var), Long.valueOf(jNanoTime));
                    c89.k("previous reconnectTask is not done", rj8Var.p == null);
                    rj8Var.p = we8Var.d(new jj8(rj8Var), jNanoTime, TimeUnit.NANOSECONDS, rj8Var.e);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ wp(Object obj, int i, Object obj2, int i2) {
        this.U = i2;
        this.X = obj;
        this.V = i;
        this.W = obj2;
    }

    public wp(TextView textView, Typeface typeface, int i) {
        this.U = 0;
        this.W = textView;
        this.X = typeface;
        this.V = i;
    }
}
