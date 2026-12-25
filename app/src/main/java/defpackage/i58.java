package defpackage;

import android.content.Context;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i58 implements vc8, ph8, iu8 {
    public Object U;
    public Object V;

    public i58(Context context, qe9 qe9Var) {
        kl0 kl0Var = new kl0();
        try {
            mi7.b(context);
            kl0Var.b = mi7.a().c(kc0.e).P("PLAY_BILLING_LIBRARY", new as2("proto"), new fa6(28));
        } catch (Throwable unused) {
            kl0Var.a = true;
        }
        this.V = kl0Var;
        this.U = qe9Var;
    }

    public static final Integer n(od8 od8Var) {
        Object objC;
        hd8 hd8Var = dk8.z0;
        int i = od8Var.b - 1;
        while (true) {
            if (i < 0) {
                objC = null;
                break;
            }
            byte[] bArr = hd8Var.b;
            id8 id8Var = hd8Var.e;
            int i2 = i + i;
            if (Arrays.equals(bArr, (byte[]) od8Var.a[i2])) {
                Object obj = od8Var.a[i2 + 1];
                if (!(obj instanceof byte[])) {
                    objC = id8Var.c(new String(((ld8) obj).a(), StandardCharsets.US_ASCII));
                    break;
                }
                objC = id8Var.c(new String((byte[]) obj, StandardCharsets.US_ASCII));
                break;
            }
            i--;
        }
        String str = (String) objC;
        if (str == null) {
            return null;
        }
        try {
            return Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    @Override // defpackage.vc8
    public void a(eb8 eb8Var) {
        db8 db8Var;
        uc8 mc8Var;
        tl8 tl8Var = (tl8) this.V;
        tc8 tc8Var = (tc8) this.U;
        tc8 tc8Var2 = tl8Var.g;
        nc8 nc8Var = tl8Var.f;
        if (tc8Var == tc8Var2 && (db8Var = eb8Var.a) != db8.Y) {
            db8 db8Var2 = db8.X;
            db8 db8Var3 = db8.W;
            if (db8Var == db8Var3 || db8Var == db8Var2) {
                nc8Var.c();
            }
            if (tl8Var.h == db8Var3) {
                if (db8Var == db8.U) {
                    return;
                }
                if (db8Var == db8Var2) {
                    tc8 tc8Var3 = tl8Var.g;
                    if (tc8Var3 != null) {
                        tc8Var3.c();
                        return;
                    }
                    return;
                }
            }
            int iOrdinal = db8Var.ordinal();
            if (iOrdinal == 0) {
                mc8Var = new mc8(tl8.i);
            } else if (iOrdinal == 1) {
                mc8Var = new mc8(new pc8(tc8Var, pe8.e, false, null, null));
            } else if (iOrdinal == 2) {
                mc8Var = new mc8(pc8.a(eb8Var.b));
            } else {
                if (iOrdinal != 3) {
                    ev2.o("Unsupported state:".concat(db8Var.toString()));
                    return;
                }
                mc8Var = new sl8(tl8Var);
            }
            tl8Var.h = db8Var;
            nc8Var.b(db8Var, mc8Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public Object b(fc8 fc8Var, od8 od8Var, sp1 sp1Var) {
        j48 j48Var;
        if (sp1Var instanceof j48) {
            j48Var = (j48) sp1Var;
            int i = j48Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                j48Var.Z = i - Integer.MIN_VALUE;
            } else {
                j48Var = new j48(this, sp1Var);
            }
        } else {
            j48Var = new j48(this, sp1Var);
        }
        Object objR = j48Var.X;
        hr1 hr1Var = hr1.U;
        int i2 = j48Var.Z;
        rp1 rp1Var = null;
        int i3 = 1;
        if (i2 == 0) {
            fy9.e(objR);
            ed8 ed8Var = (ed8) this.U;
            ed8Var.getClass();
            ng5 ng5VarA = jaa.a;
            if (ng5VarA == null) {
                synchronized (jaa.class) {
                    try {
                        ng5VarA = jaa.a;
                        if (ng5VarA == null) {
                            pd8 pd8Var = new pd8();
                            pd8Var.a = null;
                            pd8Var.b = null;
                            pd8Var.c = qd8.U;
                            pd8Var.d = ng5.d("com.google.android.libraries.speech.transcription.recognition.grpc.GoogleAsrService", "CheckModelAvailability");
                            pd8Var.e = true;
                            fc8 fc8VarO = fc8.o();
                            u68 u68Var = io8.a;
                            pd8Var.a = new ho8(fc8VarO);
                            pd8Var.b = new ho8(nf8.q());
                            ng5VarA = pd8Var.a();
                            jaa.a = ng5VarA;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ng5 ng5Var = ng5VarA;
            ia8 ia8Var = (ia8) this.V;
            ia8Var.getClass();
            j48Var.Z = 1;
            if (((qd8) ng5Var.W) != qd8.U) {
                new StringBuilder(ng5Var.toString().length() + 37);
                ng5Var.toString();
                ev2.o("Expected a unary RPC method, but got ".concat(ng5Var.toString()));
                return null;
            }
            int i4 = 9;
            objR = pz9.r(new tw0(i4, new zx5(new tw0(i4, new vj(ia8Var, ed8Var, ng5Var, od8Var, new co8(i3, fc8Var), (rp1) null, 10)), ng5Var, rp1Var, 23)), j48Var);
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objR);
        }
        objR.getClass();
        return objR;
    }

    @Override // defpackage.ph8
    public void c() {
        dk8 dk8Var = (dk8) this.V;
        if (dk8Var.a()) {
            we8 we8Var = dk8Var.W;
            we8Var.b(new bn8(this, 1));
            we8Var.a();
        }
    }

    public void d() {
        ((ve8) this.U).V = true;
        ((ScheduledFuture) this.V).cancel(false);
    }

    public void e(nn1 nn1Var, Object obj) {
        k(1).put(nn1Var, obj);
    }

    public void f(tb9 tb9Var) {
        try {
            v(tb9Var, (qe9) this.U);
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object g(rp1 rp1Var) throws Throwable {
        go8 go8Var;
        if (rp1Var instanceof go8) {
            go8Var = (go8) rp1Var;
            int i = go8Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                go8Var.Z = i - Integer.MIN_VALUE;
            } else {
                go8Var = new go8(this, rp1Var);
            }
        } else {
            go8Var = new go8(this, rp1Var);
        }
        Object obj = go8Var.X;
        int i2 = go8Var.Z;
        if (i2 != 0 && i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        while (!((Boolean) ((g5) this.U).c()).booleanValue()) {
            o90 o90Var = (o90) this.V;
            go8Var.Z = 1;
            o90Var.getClass();
            Object objL = o90.L(o90Var, go8Var);
            hr1 hr1Var = hr1.U;
            if (objL == hr1Var) {
                return hr1Var;
            }
        }
        return mm7.a;
    }

    public fa8 h() {
        if (((IdentityHashMap) this.V) != null) {
            this.U = new fa8((IdentityHashMap) this.V, 0);
            this.V = null;
        }
        return (fa8) this.U;
    }

    @Override // defpackage.ph8
    public void i(xf8 xf8Var) {
        dk8 dk8Var = (dk8) this.V;
        cn8 cn8Var = dk8Var.i0.f;
        boolean z = false;
        c89.k("Headers should be received prior to messages.", cn8Var != null);
        if (cn8Var == ((cn8) this.U)) {
            we8 we8Var = dk8Var.W;
            we8Var.b(new ju8(this, xf8Var, z, 21));
            we8Var.a();
        } else {
            Logger logger = dj8.a;
            while (true) {
                InputStream inputStreamF = xf8Var.f();
                if (inputStreamF == null) {
                    return;
                } else {
                    dj8.d(inputStreamF);
                }
            }
        }
    }

    public void j(tb9 tb9Var, int i, long j) {
        try {
            je9 je9Var = (je9) ((qe9) this.U).l();
            je9Var.b();
            qe9.B((qe9) je9Var.V, i);
            qe9 qe9Var = (qe9) je9Var.a();
            this.U = qe9Var;
            if (j != 0) {
                je9 je9Var2 = (je9) qe9Var.l();
                je9Var2.e(j);
                qe9Var = (qe9) je9Var2.a();
            }
            v(tb9Var, qe9Var);
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    public IdentityHashMap k(int i) {
        if (((IdentityHashMap) this.V) == null) {
            IdentityHashMap identityHashMap = new IdentityHashMap(((fa8) this.U).a.size() + i);
            this.V = identityHashMap;
            identityHashMap.putAll(((fa8) this.U).a);
            this.U = null;
        }
        return (IdentityHashMap) this.V;
    }

    public void l(tb9 tb9Var, long j, boolean z) {
        try {
            mb9 mb9Var = (mb9) tb9Var.l();
            rf9 rf9Var = (rf9) tb9Var.t().l();
            rf9Var.b();
            ig9.p((ig9) rf9Var.V, z);
            mb9Var.b();
            tb9.o((tb9) mb9Var.V, (ig9) rf9Var.a());
            tb9 tb9Var2 = (tb9) mb9Var.a();
            qe9 qe9Var = (qe9) this.U;
            if (j != 0) {
                je9 je9Var = (je9) qe9Var.l();
                je9Var.e(j);
                qe9Var = (qe9) je9Var.a();
            }
            v(tb9Var2, qe9Var);
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:96:0x01cf  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ph8
    public void m(pe8 pe8Var, oh8 oh8Var, od8 od8Var) {
        Object[] objArr;
        x8a x8aVar;
        String strR;
        dk8 dk8Var = (dk8) this.V;
        synchronized (dk8Var.c0) {
            try {
                an8 an8Var = dk8Var.i0;
                cn8 cn8Var = (cn8) this.U;
                cn8Var.b = true;
                Collection collection = an8Var.c;
                if (collection.contains(cn8Var)) {
                    ArrayList arrayList = new ArrayList(collection);
                    arrayList.remove(cn8Var);
                    an8Var = new an8(an8Var.b, Collections.unmodifiableCollection(arrayList), an8Var.d, an8Var.f, an8Var.g, an8Var.a, an8Var.h, an8Var.e);
                }
                dk8Var.i0 = an8Var;
                dk8Var.h0.a.add(pe8Var.a.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
        dk8 dk8Var2 = (dk8) this.V;
        int i = 0;
        if (dk8Var2.l0.decrementAndGet() == Integer.MIN_VALUE) {
            we8 we8Var = dk8Var2.W;
            we8Var.b(new bn8(this, i));
            we8Var.a();
            return;
        }
        cn8 cn8Var2 = (cn8) this.U;
        if (cn8Var2.c) {
            hm8 hm8VarB = dk8Var2.b(cn8Var2);
            if (hm8VarB != null) {
                dk8Var2.V.execute(hm8VarB);
            }
            if (dk8Var2.i0.f == cn8Var2) {
                dk8Var2.p(pe8Var, oh8Var, od8Var);
                return;
            }
            return;
        }
        oh8 oh8Var2 = oh8.X;
        if (oh8Var == oh8Var2 && dk8Var2.k0.incrementAndGet() > 1000) {
            hm8 hm8VarB2 = dk8Var2.b(cn8Var2);
            if (hm8VarB2 != null) {
                dk8Var2.V.execute(hm8VarB2);
            }
            if (dk8Var2.i0.f == cn8Var2) {
                me8 me8Var = me8.j0;
                Logger logger = dj8.a;
                pe8 pe8VarA = me8Var.a();
                String str = pe8Var.b;
                me8 me8Var2 = pe8Var.a;
                if (str == null) {
                    strR = me8Var2.toString();
                } else {
                    String string = me8Var2.toString();
                    String str2 = pe8Var.b;
                    strR = kq5.r(new StringBuilder(string.length() + 2 + String.valueOf(str2).length()), string, ": ", str2);
                }
                dk8Var2.p(pe8VarA.e("Too many transparent retries. Might be a bug in gRPC: ".concat(String.valueOf(strR))).d(pe8Var.c), oh8Var, od8Var);
                return;
            }
            return;
        }
        if (dk8Var2.i0.f == null) {
            if (oh8Var == oh8Var2 || (oh8Var == oh8.V && dk8Var2.j0.compareAndSet(false, true))) {
                dk8 dk8Var3 = (dk8) this.V;
                cn8 cn8Var3 = (cn8) this.U;
                cn8 cn8VarC = dk8Var3.c(cn8Var3.d, true, false);
                if (cn8VarC != null) {
                    if (dk8Var3.b0) {
                        synchronized (dk8Var3.c0) {
                            an8 an8Var2 = dk8Var3.i0;
                            ArrayList arrayList2 = new ArrayList(an8Var2.d);
                            arrayList2.remove(cn8Var3);
                            arrayList2.add(cn8VarC);
                            dk8Var3.i0 = new an8(an8Var2.b, an8Var2.c, Collections.unmodifiableCollection(arrayList2), an8Var2.f, an8Var2.g, an8Var2.a, an8Var2.h, an8Var2.e);
                        }
                    }
                    ((dk8) this.V).V.execute(new ca3(this, cn8VarC, null == true ? 1 : 0, 21));
                    return;
                }
                return;
            }
            if (oh8Var != oh8.W) {
                dk8Var2.j0.set(true);
                if (dk8Var2.b0) {
                    Integer numN = n(od8Var);
                    dk8 dk8Var4 = (dk8) this.V;
                    boolean zContains = dk8Var4.a0.c.contains(pe8Var.a);
                    boolean z = (dk8Var4.g0 == null || (!zContains && (numN == null || numN.intValue() >= 0))) ? false : !dk8Var4.g0.a();
                    if (zContains && !z && !pe8Var.f() && numN != null && numN.intValue() > 0) {
                        numN = 0;
                    }
                    boolean z2 = zContains && !z;
                    if (z2) {
                        dk8Var4.x(numN);
                    }
                    synchronized (dk8Var4.c0) {
                        try {
                            an8 an8Var3 = dk8Var4.i0;
                            cn8 cn8Var4 = (cn8) this.U;
                            ArrayList arrayList3 = new ArrayList(an8Var3.d);
                            arrayList3.remove(cn8Var4);
                            dk8Var4.i0 = new an8(an8Var3.b, an8Var3.c, Collections.unmodifiableCollection(arrayList3), an8Var3.f, an8Var3.g, an8Var3.a, an8Var3.h, an8Var3.e);
                            if (!z2 || (!dk8Var4.m(dk8Var4.i0) && dk8Var4.i0.d.isEmpty())) {
                            }
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                en8 en8Var = dk8Var2.Z;
                long nanos = 0;
                if (en8Var == null) {
                    objArr = false;
                } else {
                    boolean zContains2 = en8Var.f.contains(pe8Var.a);
                    Integer numN2 = n(od8Var);
                    boolean z3 = (dk8Var2.g0 == null || (!zContains2 && (numN2 == null || numN2.intValue() >= 0))) ? false : !dk8Var2.g0.a();
                    en8 en8Var2 = dk8Var2.Z;
                    if (en8Var2.a <= cn8Var2.d + 1 || z3) {
                        objArr = false;
                    } else if (numN2 == null) {
                        if (zContains2) {
                            long j = dk8Var2.r0;
                            Random random = dk8.B0;
                            double d = j;
                            long jNextDouble = (long) ((dk8.C0 ? (random.nextDouble() * 0.4d) + 0.8d : random.nextDouble()) * d);
                            dk8Var2.r0 = Math.min((long) (d * en8Var2.d), dk8Var2.Z.c);
                            objArr = true;
                            nanos = jNextDouble;
                        } else {
                            objArr = false;
                        }
                    } else if (numN2.intValue() >= 0) {
                        nanos = TimeUnit.MILLISECONDS.toNanos(numN2.intValue());
                        dk8Var2.r0 = dk8Var2.Z.b;
                        objArr = true;
                    } else {
                        objArr = false;
                    }
                }
                if (objArr != false) {
                    cn8 cn8VarC2 = dk8Var2.c(cn8Var2.d + 1, false, false);
                    if (cn8VarC2 != null) {
                        synchronized (dk8Var2.c0) {
                            x8aVar = new x8a(dk8Var2.c0);
                            dk8Var2.p0 = x8aVar;
                        }
                        x8aVar.v(((dk8) this.V).X.schedule(new x46(4, this, x8aVar, cn8VarC2, false), nanos, TimeUnit.NANOSECONDS));
                        return;
                    }
                    return;
                }
            } else if (dk8Var2.b0) {
                dk8Var2.n();
            }
        }
        dk8 dk8Var5 = (dk8) this.V;
        cn8 cn8Var5 = (cn8) this.U;
        hm8 hm8VarB3 = dk8Var5.b(cn8Var5);
        if (hm8VarB3 != null) {
            dk8Var5.V.execute(hm8VarB3);
        }
        if (dk8Var5.i0.f == cn8Var5) {
            dk8Var5.p(pe8Var, oh8Var, od8Var);
        }
    }

    public void o(tb9 tb9Var, int i, long j, boolean z) {
        try {
            je9 je9Var = (je9) ((qe9) this.U).l();
            je9Var.b();
            qe9.B((qe9) je9Var.V, i);
            this.U = (qe9) je9Var.a();
            mb9 mb9Var = (mb9) tb9Var.l();
            rf9 rf9Var = (rf9) tb9Var.t().l();
            rf9Var.b();
            ig9.p((ig9) rf9Var.V, z);
            mb9Var.b();
            tb9.o((tb9) mb9Var.V, (ig9) rf9Var.a());
            tb9 tb9Var2 = (tb9) mb9Var.a();
            qe9 qe9Var = (qe9) this.U;
            if (j != 0) {
                je9 je9Var2 = (je9) qe9Var.l();
                je9Var2.e(j);
                qe9Var = (qe9) je9Var2.a();
            }
            v(tb9Var2, qe9Var);
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.ph8
    public void p(od8 od8Var) {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        cn8 cn8Var = (cn8) this.U;
        int i3 = cn8Var.d;
        if (i3 > 0) {
            hd8 hd8Var = dk8.y0;
            od8Var.b(hd8Var);
            od8Var.a(hd8Var, String.valueOf(i3));
        }
        dk8 dk8Var = (dk8) this.V;
        hm8 hm8VarB = dk8Var.b(cn8Var);
        if (hm8VarB != null) {
            dk8Var.V.execute(hm8VarB);
        }
        if (dk8Var.i0.f == cn8Var) {
            dn8 dn8Var = dk8Var.g0;
            if (dn8Var != null) {
                do {
                    atomicInteger = dn8Var.d;
                    i = atomicInteger.get();
                    i2 = dn8Var.a;
                    if (i == i2) {
                        break;
                    }
                } while (!atomicInteger.compareAndSet(i, Math.min(dn8Var.c + i, i2)));
            }
            we8 we8Var = dk8Var.W;
            we8Var.b(new ca3(this, od8Var, false, 20));
            we8Var.a();
        }
    }

    public void q(id9 id9Var) {
        try {
            mg9 mg9VarQ = tg9.q();
            mg9VarQ.c((qe9) this.U);
            mg9VarQ.b();
            tg9.t((tg9) mg9VarQ.V, id9Var);
            ((kl0) this.V).q((tg9) mg9VarQ.a());
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void r(z30 z30Var, long j) {
        try {
            vd9 vd9VarO = fe9.o();
            vd9VarO.b();
            fe9.t((fe9) vd9VarO.V, 4);
            pd9 pd9Var = pd9.Z;
            vd9VarO.b();
            fe9.p((fe9) vd9VarO.V, pd9Var);
            if (z30Var != null) {
                lc9 lc9VarP = yc9.p();
                int i = z30Var.a;
                lc9VarP.b();
                yc9.o((yc9) lc9VarP.V, i);
                String str = z30Var.c;
                lc9VarP.b();
                yc9.r((yc9) lc9VarP.V, str);
                vd9VarO.b();
                fe9.q((fe9) vd9VarO.V, (yc9) lc9VarP.a());
            }
            mg9 mg9VarQ = tg9.q();
            qe9 qe9Var = (qe9) this.U;
            if (j != 0) {
                je9 je9Var = (je9) qe9Var.l();
                je9Var.e(j);
                qe9Var = (qe9) je9Var.a();
            }
            mg9VarQ.c(qe9Var);
            mg9VarQ.b();
            tg9.u((tg9) mg9VarQ.V, (fe9) vd9VarO.a());
            ((kl0) this.V).q((tg9) mg9VarQ.a());
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void s(wh9 wh9Var) {
        try {
            mg9 mg9VarQ = tg9.q();
            mg9VarQ.c((qe9) this.U);
            vd9 vd9VarO = fe9.o();
            vd9VarO.b();
            fe9.r((fe9) vd9VarO.V);
            vd9VarO.b();
            fe9.t((fe9) vd9VarO.V, 2);
            vd9VarO.b();
            fe9.s((fe9) vd9VarO.V, wh9Var);
            mg9VarQ.b();
            tg9.u((tg9) mg9VarQ.V, (fe9) vd9VarO.a());
            ((kl0) this.V).q((tg9) mg9VarQ.a());
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void t(hi9 hi9Var) {
        try {
            kl0 kl0Var = (kl0) this.V;
            mg9 mg9VarQ = tg9.q();
            mg9VarQ.c((qe9) this.U);
            mg9VarQ.b();
            tg9.o((tg9) mg9VarQ.V, hi9Var);
            kl0Var.q((tg9) mg9VarQ.a());
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void u(ui9 ui9Var) {
        if (ui9Var == null) {
            return;
        }
        try {
            mg9 mg9VarQ = tg9.q();
            mg9VarQ.c((qe9) this.U);
            mg9VarQ.b();
            tg9.p((tg9) mg9VarQ.V, ui9Var);
            ((kl0) this.V).q((tg9) mg9VarQ.a());
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void v(tb9 tb9Var, qe9 qe9Var) {
        if (tb9Var == null) {
            return;
        }
        try {
            mg9 mg9VarQ = tg9.q();
            mg9VarQ.c(qe9Var);
            mg9VarQ.b();
            tg9.r((tg9) mg9VarQ.V, tb9Var);
            ((kl0) this.V).q((tg9) mg9VarQ.a());
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void w(hc9 hc9Var, qe9 qe9Var) {
        if (hc9Var == null) {
            return;
        }
        try {
            mg9 mg9VarQ = tg9.q();
            mg9VarQ.c(qe9Var);
            mg9VarQ.b();
            tg9.s((tg9) mg9VarQ.V, hc9Var);
            ((kl0) this.V).q((tg9) mg9VarQ.a());
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    public /* synthetic */ i58(Object obj, Object obj2, boolean z) {
        this.U = obj2;
        this.V = obj;
    }

    public /* synthetic */ i58(fa8 fa8Var) {
        this.U = fa8Var;
    }

    public /* synthetic */ i58(Object obj, Object obj2) {
        this.U = obj;
        this.V = obj2;
    }

    public i58(dk8 dk8Var, cn8 cn8Var) {
        Objects.requireNonNull(dk8Var);
        this.V = dk8Var;
        this.U = cn8Var;
    }
}
