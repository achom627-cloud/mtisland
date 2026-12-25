package defpackage;

import android.content.res.Resources;
import android.os.Handler;
import java.util.Arrays;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x46 implements Runnable {
    public final /* synthetic */ int U;
    public Object V;
    public Object W;
    public Object X;

    public /* synthetic */ x46(ol9 ol9Var, i58 i58Var, String str) {
        this.U = 9;
        this.V = ol9Var;
        this.W = i58Var;
        this.X = str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        od8 od8Var;
        pe8 pe8Var;
        String str;
        z1a z1aVar;
        int i = 0;
        int i2 = 4;
        switch (this.U) {
            case 0:
                try {
                    objCall = ((z53) this.V).call();
                    break;
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.X).post(new ca3(i2, (qm2) this.W, objCall));
                return;
            case 1:
                wl0 wl0Var = (wl0) this.V;
                try {
                    t7a.f(wl0Var.Y.d0(sv4.W), new hf((c86) this.W, wl0Var, (xi5) this.X, (rp1) null, 22));
                    return;
                } catch (Throwable th) {
                    wl0Var.a(th);
                    return;
                }
            case 2:
                we8 we8Var = (we8) this.X;
                we8Var.b((ve8) this.V);
                we8Var.a();
                return;
            case 3:
                ci8 ci8Var = (ci8) this.X;
                if (ci8Var.d != null) {
                    pe8Var = ci8Var.d;
                    od8Var = new od8();
                } else {
                    od8Var = (od8) this.W;
                    pe8Var = (pe8) this.V;
                }
                try {
                    ci8Var.b.c(pe8Var, od8Var);
                    return;
                } catch (RuntimeException e) {
                    mk8.s.logp(Level.WARNING, "io.grpc.internal.DelayedClientCall$DelayedListener$3", "run", "Exception thrown by onClose() in ClientCall", (Throwable) e);
                    return;
                }
            case 4:
                x8a x8aVar = (x8a) this.V;
                synchronized (x8aVar.W) {
                    if (x8aVar.V) {
                        return;
                    }
                    x8aVar.V = true;
                    ((dk8) ((i58) this.X).V).V.execute(new ju8(this, (cn8) this.W, null == true ? 1 : 0, 20));
                    return;
                }
            case 5:
                h30 h30Var = (h30) this.V;
                m30 m30Var = (m30) this.W;
                nn1 nn1Var = (nn1) this.X;
                z30 z30Var = pu8.k;
                h30Var.t(24, 4, z30Var);
                m30Var.b(z30Var, nn1Var.V);
                return;
            case 6:
                super/*h30*/.e((zm4) this.W, (q30) this.X);
                return;
            case 7:
                super/*h30*/.b((m30) this.X, (nn1) this.W);
                return;
            case 8:
                super/*h30*/.a((v2) this.W, (m30) this.X);
                return;
            default:
                ol9 ol9Var = (ol9) this.V;
                i58 i58Var = (i58) this.W;
                n99 n99Var = n99.V;
                String str2 = (String) this.X;
                h49 h49Var = (h49) i58Var.U;
                h49Var.V = n99Var;
                lh9 lh9Var = (lh9) h49Var.U;
                if (lh9Var != null) {
                    str = lh9Var.d;
                    int i3 = zv8.a;
                    if (str == null || str.isEmpty()) {
                        str = "NA";
                    }
                } else {
                    str = "NA";
                }
                ev1 ev1Var = new ev1();
                ev1Var.a = ol9Var.a;
                ev1Var.b = ol9Var.b;
                synchronized (ol9.class) {
                    try {
                        z1aVar = ol9.j;
                        if (z1aVar == null) {
                            lf4 lf4Var = new lf4(new mf4(Resources.getSystem().getConfiguration().getLocales()));
                            Object[] objArrCopyOf = new Object[4];
                            int i4 = 0;
                            while (i < lf4Var.c()) {
                                Locale localeB = lf4Var.b(i);
                                ze3 ze3Var = bi1.a;
                                String languageTag = localeB.toLanguageTag();
                                languageTag.getClass();
                                int i5 = i4 + 1;
                                int length = objArrCopyOf.length;
                                if (length < i5) {
                                    int i6 = length + (length >> 1) + 1;
                                    if (i6 < i5) {
                                        int iHighestOneBit = Integer.highestOneBit(i4);
                                        i6 = iHighestOneBit + iHighestOneBit;
                                    }
                                    if (i6 < 0) {
                                        i6 = Integer.MAX_VALUE;
                                    }
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i6);
                                }
                                objArrCopyOf[i4] = languageTag;
                                i++;
                                i4 = i5;
                            }
                            fn9 fn9Var = sr9.V;
                            z1aVar = i4 == 0 ? z1a.Y : new z1a(i4, objArrCopyOf);
                            ol9.j = z1aVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ev1Var.e = z1aVar;
                ev1Var.h = Boolean.TRUE;
                ev1Var.d = str;
                ev1Var.c = str2;
                ev1Var.f = ol9Var.f.f() ? (String) ol9Var.f.d() : ol9Var.d.a();
                ev1Var.j = 10;
                ev1Var.k = Integer.valueOf(ol9Var.h);
                i58Var.V = ev1Var;
                ol9Var.c.a(i58Var);
                return;
        }
    }

    public String toString() {
        switch (this.U) {
            case 2:
                return String.valueOf(((Runnable) this.W).toString()).concat("(scheduled in SynchronizationContext)");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ x46(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    public /* synthetic */ x46(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.U = i;
        this.V = obj2;
        this.W = obj3;
        this.X = obj;
    }

    public /* synthetic */ x46() {
        this.U = 0;
    }
}
