package defpackage;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ju8 implements Runnable {
    public final /* synthetic */ int U;
    public Object V;
    public final Object W;

    public ju8(rj8 rj8Var, List list) {
        this.U = 16;
        this.V = list;
        Objects.requireNonNull(rj8Var);
        this.W = rj8Var;
    }

    private final void a() {
        synchronized (((v39) this.W).W) {
            jb5 jb5Var = (jb5) ((v39) this.W).X;
            Exception excC = ((w5a) this.V).c();
            ni9.e(excC);
            jb5Var.o(excC);
        }
    }

    private final void b() {
        ih9 ih9Var = (ih9) this.V;
        p87 p87Var = (p87) this.W;
        int iDecrementAndGet = ih9Var.b.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException();
        }
        if (iDecrementAndGet == 0) {
            synchronized (ih9Var) {
                try {
                    ih9Var.e.zzb();
                    ih9.j = true;
                    xo xoVar = new xo();
                    yv9 yv9Var = ih9Var.i ? yv9.W : yv9.V;
                    v6a v6aVar = ih9Var.f;
                    xoVar.c = yv9Var;
                    kf1 kf1Var = new kf1(20, false);
                    kf1Var.W = qm8.a(ih9Var.d);
                    xoVar.d = new ax9(kf1Var);
                    u09.U.execute(new s51((Object) v6aVar, (Object) new cf(xoVar, 0), (Object) cw9.g0, (Serializable) v6aVar.c(), 6));
                } catch (Throwable th) {
                    throw th;
                }
            }
            ih9Var.c.set(false);
        }
        h4a.U.clear();
        i6a.a.clear();
        p87Var.a.j(null);
    }

    /* JADX WARN: Code duplicated, block: B:272:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:286:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0087, code lost:
    
        if (r5 == false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0090, code lost:
    
        r5 = r5 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0091, code lost:
    
        ((java.lang.Runnable) r12.V).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0098, code lost:
    
        r12.V = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a2, code lost:
    
        r6 = defpackage.c29.Z.a();
        r7 = java.util.logging.Level.SEVERE;
        r0 = java.lang.String.valueOf((java.lang.Runnable) r12.V);
        r10 = new java.lang.StringBuilder(r0.length() + 35);
        r10.append("Exception while executing runnable ");
        r10.append(r0);
        r6.logp(r7, "com.google.common.util.concurrent.SequentialExecutor$QueueWorker", "workOnQueue", r10.toString(), (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ce, code lost:
    
        r12.V = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d1, code lost:
    
        r12.V = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d3, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 1304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ju8.run():void");
    }

    public String toString() {
        String str;
        int i = this.U;
        Object obj = this.W;
        switch (i) {
            case 0:
                uu4 uu4Var = new uu4(ju8.class.getSimpleName());
                i58 i58Var = new i58();
                ((i58) uu4Var.X).V = i58Var;
                uu4Var.X = i58Var;
                i58Var.U = (sf) obj;
                return uu4Var.toString();
            case 24:
                Runnable runnable = (Runnable) this.V;
                if (runnable != null) {
                    String string = runnable.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 34);
                    sb.append("SequentialExecutorWorker{running=");
                    sb.append(string);
                    sb.append('}');
                    return sb.toString();
                }
                int i2 = ((c29) obj).Y;
                if (i2 == 1) {
                    str = "IDLE";
                } else if (i2 == 2) {
                    str = "QUEUING";
                } else if (i2 != 3) {
                    str = i2 != 4 ? "null" : "RUNNING";
                } else {
                    str = "QUEUED";
                }
                StringBuilder sb2 = new StringBuilder(str.length() + 32);
                sb2.append("SequentialExecutorWorker{state=");
                sb2.append(str);
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ju8(Object obj, Object obj2, boolean z, int i) {
        this.U = i;
        this.W = obj;
        this.V = obj2;
    }

    public /* synthetic */ ju8(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    public ju8(dk8 dk8Var, x8a x8aVar) {
        this.U = 19;
        Objects.requireNonNull(dk8Var);
        this.W = dk8Var;
        this.V = x8aVar;
    }

    public ju8(mk8 mk8Var, lh8 lh8Var) {
        this.U = 18;
        this.V = lh8Var;
        Objects.requireNonNull(mk8Var);
        this.W = mk8Var;
    }

    public /* synthetic */ ju8(c29 c29Var) {
        this.U = 24;
        this.W = c29Var;
    }
}
