package defpackage;

import android.content.res.Resources;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s51 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public s51(un8 un8Var, sn8 sn8Var, tn8 tn8Var, Object obj) {
        this.U = 5;
        this.V = sn8Var;
        this.W = tn8Var;
        this.X = obj;
        Objects.requireNonNull(un8Var);
        this.Y = un8Var;
    }

    private final void a() {
        un8 un8Var = (un8) this.Y;
        synchronized (un8Var) {
            try {
                if (((sn8) this.V).b == 0) {
                    IdentityHashMap identityHashMap = un8Var.a;
                    tn8 tn8Var = (tn8) this.W;
                    identityHashMap.remove(tn8Var);
                    if (un8Var.a.isEmpty()) {
                        un8Var.b.shutdown();
                        un8Var.b = null;
                    }
                    tn8Var.a(this.X);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0196  */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        jx8 jx8VarR;
        String str2;
        vu8 vu8VarE;
        int i = 0;
        switch (this.U) {
            case 0:
                u51 u51Var = (u51) ((i86) this.Y).V;
                zp4 zp4Var = (zp4) this.W;
                t51 t51Var = (t51) this.V;
                if (t51Var != null) {
                    u51Var.t0 = true;
                    t51Var.b.c(false);
                    u51Var.t0 = false;
                }
                if (zp4Var.isEnabled() && zp4Var.hasSubMenu()) {
                    ((wp4) this.X).q(zp4Var, null, 4);
                    return;
                }
                return;
            case 1:
                c68 c68Var = (c68) this.V;
                cf cfVar = (cf) this.W;
                l4a l4aVar = (l4a) this.X;
                String str3 = (String) this.Y;
                kf1 kf1Var = (kf1) cfVar.W;
                kf1Var.W = l4aVar;
                c58 c58Var = (c58) kf1Var.V;
                if (c58Var != null) {
                    str = c58Var.d;
                    if (a89.f(str)) {
                        str = "NA";
                    } else {
                        ni9.e(str);
                    }
                } else {
                    str = "NA";
                }
                ev1 ev1Var = new ev1();
                ev1Var.a = c68Var.a;
                ev1Var.b = c68Var.b;
                synchronized (c68.class) {
                    try {
                        jx8VarR = c68.i;
                        if (jx8VarR == null) {
                            lf4 lf4Var = new lf4(new mf4(Resources.getSystem().getConfiguration().getLocales()));
                            Object[] objArrCopyOf = new Object[4];
                            int i2 = 0;
                            while (i < lf4Var.c()) {
                                Locale localeB = lf4Var.b(i);
                                ze3 ze3Var = bi1.a;
                                String languageTag = localeB.toLanguageTag();
                                languageTag.getClass();
                                int length = objArrCopyOf.length;
                                int i3 = i2 + 1;
                                int iA = js8.a(length, i3);
                                if (iA > length) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iA);
                                }
                                objArrCopyOf[i2] = languageTag;
                                i++;
                                i2 = i3;
                            }
                            jx8VarR = nw8.r(i2, objArrCopyOf);
                            c68.i = jx8VarR;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ev1Var.e = jx8VarR;
                ev1Var.h = Boolean.TRUE;
                ev1Var.d = str;
                ev1Var.c = str3;
                w5a w5aVar = c68Var.f;
                ev1Var.f = w5aVar.f() ? (String) w5aVar.d() : c68Var.d.a();
                ev1Var.j = 10;
                ev1Var.k = Integer.valueOf(c68Var.h);
                cfVar.X = ev1Var;
                c68Var.c.a(cfVar);
                return;
            case 2:
                ArrayList arrayList = (ArrayList) this.W;
                int size = arrayList.size();
                pe8 pe8Var = (pe8) this.X;
                for (int i4 = 0; i4 < size; i4++) {
                    xf8 xf8Var = (xf8) arrayList.get(i4);
                    synchronized (xf8Var) {
                        xf8Var.g(pe8Var, pe8Var, false);
                    }
                }
                ArrayList arrayList2 = (ArrayList) this.Y;
                int size2 = arrayList2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    ((Future) arrayList2.get(i5)).cancel(false);
                }
                tf8 tf8Var = (tf8) this.V;
                synchronized (tf8Var) {
                    qf8 qf8Var = (qf8) tf8Var;
                    if (qf8Var.v.getAndSet(0) > 0) {
                        qf8Var.z.o(false);
                    }
                    ScheduledFuture scheduledFuture = qf8Var.B;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        qf8Var.B = null;
                    }
                    qf8Var.u.c(pe8.f);
                    qf8Var.z.d();
                    break;
                }
                qf8 qf8Var2 = (qf8) tf8Var;
                qf8Var2.a.b(qf8Var2.b);
                qf8Var2.r.b(qf8Var2.s);
                return;
            case 3:
                ((ph8) ((t37) this.Y).V).m((pe8) this.V, (oh8) this.W, (od8) this.X);
                return;
            case 4:
                dk8 dk8Var = (dk8) this.Y;
                dk8Var.t0 = true;
                dk8Var.o0.m((pe8) this.V, (oh8) this.W, (od8) this.X);
                return;
            case 5:
                a();
                return;
            default:
                v6a v6aVar = (v6a) this.V;
                cf cfVar2 = (cf) this.W;
                cw9 cw9Var = (cw9) this.X;
                String str4 = (String) this.Y;
                xo xoVar = (xo) cfVar2.W;
                xoVar.b = cw9Var;
                b4a b4aVar = (b4a) xoVar.a;
                if (b4aVar == null || (str2 = b4aVar.d) == null || str2.isEmpty()) {
                    str2 = "NA";
                } else {
                    ni9.e(str2);
                }
                ev1 ev1Var2 = new ev1();
                ev1Var2.a = v6aVar.a;
                ev1Var2.b = v6aVar.b;
                synchronized (v6a.class) {
                    try {
                        vu8VarE = v6a.k;
                        if (vu8VarE == null) {
                            lf4 lf4Var2 = new lf4(new mf4(Resources.getSystem().getConfiguration().getLocales()));
                            js8 js8Var = new js8(0);
                            while (i < lf4Var2.c()) {
                                Locale localeB2 = lf4Var2.b(i);
                                ze3 ze3Var2 = bi1.a;
                                js8Var.b(localeB2.toLanguageTag());
                                i++;
                            }
                            vu8VarE = js8Var.e();
                            v6a.k = vu8VarE;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ev1Var2.e = vu8VarE;
                ev1Var2.h = Boolean.TRUE;
                ev1Var2.d = str2;
                ev1Var2.c = str4;
                ev1Var2.f = v6aVar.f.f() ? (String) v6aVar.f.d() : v6aVar.d.a();
                ev1Var2.j = 10;
                ev1Var2.k = Integer.valueOf(v6aVar.h);
                cfVar2.X = ev1Var2;
                v6aVar.c.a(cfVar2);
                return;
        }
    }

    public /* synthetic */ s51(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.U = i;
        this.Y = obj;
        this.V = obj2;
        this.W = obj3;
        this.X = obj4;
    }

    public /* synthetic */ s51(Object obj, Object obj2, Object obj3, Serializable serializable, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = serializable;
    }
}
