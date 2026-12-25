package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.os.Trace;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ll0 implements Runnable {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ ml0 V;
    public final /* synthetic */ Executor W;
    public final /* synthetic */ long X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ ie0 a0;

    public /* synthetic */ ll0(ml0 ml0Var, Context context, Executor executor, int i, ie0 ie0Var, long j) {
        this.V = ml0Var;
        this.Z = context;
        this.W = executor;
        this.Y = i;
        this.a0 = ie0Var;
        this.X = j;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0180 A[Catch: all -> 0x022a, TryCatch #4 {all -> 0x022a, blocks: (B:7:0x0030, B:9:0x0038, B:11:0x005d, B:13:0x0078, B:15:0x0086, B:17:0x00a7, B:20:0x00b3, B:21:0x00dc, B:23:0x00e2, B:24:0x00f2, B:26:0x0124, B:28:0x012a, B:29:0x0131, B:30:0x0133, B:34:0x0138, B:38:0x0142, B:39:0x0143, B:40:0x014f, B:47:0x016f, B:49:0x0180, B:50:0x0188, B:54:0x0191, B:79:0x021f, B:55:0x01c7, B:56:0x01ca, B:60:0x01cf, B:62:0x01d3, B:63:0x01d5, B:67:0x01da, B:71:0x01e1, B:72:0x01e2, B:74:0x01e6, B:75:0x020f, B:77:0x0213, B:78:0x0217, B:84:0x0229, B:43:0x0153, B:44:0x0160, B:45:0x0161, B:46:0x016e, B:58:0x01cc, B:59:0x01ce, B:65:0x01d7, B:66:0x01d9), top: B:91:0x0030, inners: #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01c7 A[Catch: all -> 0x022a, TryCatch #4 {all -> 0x022a, blocks: (B:7:0x0030, B:9:0x0038, B:11:0x005d, B:13:0x0078, B:15:0x0086, B:17:0x00a7, B:20:0x00b3, B:21:0x00dc, B:23:0x00e2, B:24:0x00f2, B:26:0x0124, B:28:0x012a, B:29:0x0131, B:30:0x0133, B:34:0x0138, B:38:0x0142, B:39:0x0143, B:40:0x014f, B:47:0x016f, B:49:0x0180, B:50:0x0188, B:54:0x0191, B:79:0x021f, B:55:0x01c7, B:56:0x01ca, B:60:0x01cf, B:62:0x01d3, B:63:0x01d5, B:67:0x01da, B:71:0x01e1, B:72:0x01e2, B:74:0x01e6, B:75:0x020f, B:77:0x0213, B:78:0x0217, B:84:0x0229, B:43:0x0153, B:44:0x0160, B:45:0x0161, B:46:0x016e, B:58:0x01cc, B:59:0x01ce, B:65:0x01d7, B:66:0x01d9), top: B:91:0x0030, inners: #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d3 A[Catch: all -> 0x022a, TryCatch #4 {all -> 0x022a, blocks: (B:7:0x0030, B:9:0x0038, B:11:0x005d, B:13:0x0078, B:15:0x0086, B:17:0x00a7, B:20:0x00b3, B:21:0x00dc, B:23:0x00e2, B:24:0x00f2, B:26:0x0124, B:28:0x012a, B:29:0x0131, B:30:0x0133, B:34:0x0138, B:38:0x0142, B:39:0x0143, B:40:0x014f, B:47:0x016f, B:49:0x0180, B:50:0x0188, B:54:0x0191, B:79:0x021f, B:55:0x01c7, B:56:0x01ca, B:60:0x01cf, B:62:0x01d3, B:63:0x01d5, B:67:0x01da, B:71:0x01e1, B:72:0x01e2, B:74:0x01e6, B:75:0x020f, B:77:0x0213, B:78:0x0217, B:84:0x0229, B:43:0x0153, B:44:0x0160, B:45:0x0161, B:46:0x016e, B:58:0x01cc, B:59:0x01ce, B:65:0x01d7, B:66:0x01d9), top: B:91:0x0030, inners: #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e2 A[Catch: all -> 0x022a, TryCatch #4 {all -> 0x022a, blocks: (B:7:0x0030, B:9:0x0038, B:11:0x005d, B:13:0x0078, B:15:0x0086, B:17:0x00a7, B:20:0x00b3, B:21:0x00dc, B:23:0x00e2, B:24:0x00f2, B:26:0x0124, B:28:0x012a, B:29:0x0131, B:30:0x0133, B:34:0x0138, B:38:0x0142, B:39:0x0143, B:40:0x014f, B:47:0x016f, B:49:0x0180, B:50:0x0188, B:54:0x0191, B:79:0x021f, B:55:0x01c7, B:56:0x01ca, B:60:0x01cf, B:62:0x01d3, B:63:0x01d5, B:67:0x01da, B:71:0x01e1, B:72:0x01e2, B:74:0x01e6, B:75:0x020f, B:77:0x0213, B:78:0x0217, B:84:0x0229, B:43:0x0153, B:44:0x0160, B:45:0x0161, B:46:0x016e, B:58:0x01cc, B:59:0x01ce, B:65:0x01d7, B:66:0x01d9), top: B:91:0x0030, inners: #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01e6 A[Catch: all -> 0x022a, TryCatch #4 {all -> 0x022a, blocks: (B:7:0x0030, B:9:0x0038, B:11:0x005d, B:13:0x0078, B:15:0x0086, B:17:0x00a7, B:20:0x00b3, B:21:0x00dc, B:23:0x00e2, B:24:0x00f2, B:26:0x0124, B:28:0x012a, B:29:0x0131, B:30:0x0133, B:34:0x0138, B:38:0x0142, B:39:0x0143, B:40:0x014f, B:47:0x016f, B:49:0x0180, B:50:0x0188, B:54:0x0191, B:79:0x021f, B:55:0x01c7, B:56:0x01ca, B:60:0x01cf, B:62:0x01d3, B:63:0x01d5, B:67:0x01da, B:71:0x01e1, B:72:0x01e2, B:74:0x01e6, B:75:0x020f, B:77:0x0213, B:78:0x0217, B:84:0x0229, B:43:0x0153, B:44:0x0160, B:45:0x0161, B:46:0x016e, B:58:0x01cc, B:59:0x01ce, B:65:0x01d7, B:66:0x01d9), top: B:91:0x0030, inners: #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x020f A[Catch: all -> 0x022a, TryCatch #4 {all -> 0x022a, blocks: (B:7:0x0030, B:9:0x0038, B:11:0x005d, B:13:0x0078, B:15:0x0086, B:17:0x00a7, B:20:0x00b3, B:21:0x00dc, B:23:0x00e2, B:24:0x00f2, B:26:0x0124, B:28:0x012a, B:29:0x0131, B:30:0x0133, B:34:0x0138, B:38:0x0142, B:39:0x0143, B:40:0x014f, B:47:0x016f, B:49:0x0180, B:50:0x0188, B:54:0x0191, B:79:0x021f, B:55:0x01c7, B:56:0x01ca, B:60:0x01cf, B:62:0x01d3, B:63:0x01d5, B:67:0x01da, B:71:0x01e1, B:72:0x01e2, B:74:0x01e6, B:75:0x020f, B:77:0x0213, B:78:0x0217, B:84:0x0229, B:43:0x0153, B:44:0x0160, B:45:0x0161, B:46:0x016e, B:58:0x01cc, B:59:0x01ce, B:65:0x01d7, B:66:0x01d9), top: B:91:0x0030, inners: #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0213 A[Catch: all -> 0x022a, TryCatch #4 {all -> 0x022a, blocks: (B:7:0x0030, B:9:0x0038, B:11:0x005d, B:13:0x0078, B:15:0x0086, B:17:0x00a7, B:20:0x00b3, B:21:0x00dc, B:23:0x00e2, B:24:0x00f2, B:26:0x0124, B:28:0x012a, B:29:0x0131, B:30:0x0133, B:34:0x0138, B:38:0x0142, B:39:0x0143, B:40:0x014f, B:47:0x016f, B:49:0x0180, B:50:0x0188, B:54:0x0191, B:79:0x021f, B:55:0x01c7, B:56:0x01ca, B:60:0x01cf, B:62:0x01d3, B:63:0x01d5, B:67:0x01da, B:71:0x01e1, B:72:0x01e2, B:74:0x01e6, B:75:0x020f, B:77:0x0213, B:78:0x0217, B:84:0x0229, B:43:0x0153, B:44:0x0160, B:45:0x0161, B:46:0x016e, B:58:0x01cc, B:59:0x01ce, B:65:0x01d7, B:66:0x01d9), top: B:91:0x0030, inners: #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0217 A[Catch: all -> 0x022a, TryCatch #4 {all -> 0x022a, blocks: (B:7:0x0030, B:9:0x0038, B:11:0x005d, B:13:0x0078, B:15:0x0086, B:17:0x00a7, B:20:0x00b3, B:21:0x00dc, B:23:0x00e2, B:24:0x00f2, B:26:0x0124, B:28:0x012a, B:29:0x0131, B:30:0x0133, B:34:0x0138, B:38:0x0142, B:39:0x0143, B:40:0x014f, B:47:0x016f, B:49:0x0180, B:50:0x0188, B:54:0x0191, B:79:0x021f, B:55:0x01c7, B:56:0x01ca, B:60:0x01cf, B:62:0x01d3, B:63:0x01d5, B:67:0x01da, B:71:0x01e1, B:72:0x01e2, B:74:0x01e6, B:75:0x020f, B:77:0x0213, B:78:0x0217, B:84:0x0229, B:43:0x0153, B:44:0x0160, B:45:0x0161, B:46:0x016e, B:58:0x01cc, B:59:0x01ce, B:65:0x01d7, B:66:0x01d9), top: B:91:0x0030, inners: #3, #5 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x01e6, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        qj0 qj0Var;
        q66 q66VarA;
        switch (this.U) {
            case 0:
                ml0 ml0Var = this.V;
                Context context = this.Z;
                Executor executor = this.W;
                int i = this.Y;
                ie0 ie0Var = this.a0;
                long j = this.X;
                ln4.e("CX:initAndRetryRecursively");
                try {
                    try {
                        th0 th0VarE = ml0Var.c.e();
                        try {
                            if (th0VarE == null) {
                                throw new nv3(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                            }
                            cw cwVar = new cw(ml0Var.d, ml0Var.e);
                            wj0 wj0VarD = ml0Var.c.d();
                            context.getClass();
                            kl0 kl0Var = new kl0(context, wj0VarD);
                            long jG = ml0Var.c.g();
                            if (ml0Var.c.r() == null) {
                                throw new nv3(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                            }
                            hl0 hl0Var = new hl0(context);
                            ml0Var.i = hl0Var;
                            e26 e26Var = new e26(hl0Var);
                            ml0Var.j = e26Var;
                            ml0Var.g = th0VarE.a(context, cwVar, wj0VarD, jG, ml0Var.c, e26Var);
                            if (ml0Var.c.q() == null) {
                                throw new nv3(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                            }
                            uk0 uk0Var = new uk0(context, (av1) ((g77) ml0Var.g.h).getValue(), ml0Var.g.h());
                            ml0Var.h = uk0Var;
                            ml0Var.j.W = uk0Var;
                            if (executor instanceof sh0) {
                                ((sh0) executor).g(ml0Var.g);
                            }
                            ml0Var.a.d(ml0Var.g);
                            lh0 lh0Var = (lh0) ml0Var.g.f;
                            lh0Var.b(ml0Var.a);
                            ml0Var.k = new gh5(ml0Var.a, lh0Var, ml0Var.i, ml0Var.j);
                            Iterator it = ml0Var.a.c().iterator();
                            while (it.hasNext()) {
                                ((oi0) it.next()).m().n(ml0Var.k);
                            }
                            ml0Var.n.g(kl0Var, ml0Var.g, ml0Var.a);
                            pj0 pj0Var = ml0Var.n;
                            uk0 uk0Var2 = ml0Var.h;
                            pj0Var.getClass();
                            uk0Var2.getClass();
                            pj0Var.m.add(uk0Var2);
                            pj0 pj0Var2 = ml0Var.n;
                            lh0 lh0Var2 = (lh0) ml0Var.g.f;
                            pj0Var2.getClass();
                            lh0Var2.getClass();
                            pj0Var2.m.add(lh0Var2);
                            kl0Var.p(ml0Var.a);
                            if (i > 1 && Trace.isEnabled()) {
                                Trace.setCounter("CX:CameraProvider-RetryStatus", -1);
                            }
                            synchronized (ml0Var.b) {
                                ml0Var.p = 4;
                                break;
                            }
                            ie0Var.a(null);
                            Trace.endSection();
                            return;
                        } catch (il0 | RuntimeException | nv3 e) {
                            e = e;
                            qj0Var = new qj0(j, e);
                            q66VarA = ml0Var.l.a(qj0Var);
                            if (Trace.isEnabled()) {
                                Trace.setCounter("CX:CameraProvider-RetryStatus", qj0Var.a);
                            }
                            if (q66VarA.b) {
                                synchronized (ml0Var.b) {
                                    ml0Var.p = 3;
                                    if (q66VarA.c) {
                                        synchronized (ml0Var.b) {
                                            ml0Var.p = 4;
                                            ie0Var.a(null);
                                        }
                                    } else {
                                        if (e instanceof il0) {
                                            String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((il0) e).U;
                                            cba.d("CameraX", str, e);
                                            ie0Var.c(new nv3(new xk0(str)));
                                        } else if (e instanceof nv3) {
                                            ie0Var.c(e);
                                        } else {
                                            ie0Var.c(new nv3(e));
                                        }
                                        ml0Var.n.f();
                                    }
                                }
                            } else {
                                synchronized (ml0Var.b) {
                                    ml0Var.p = 3;
                                    if (q66VarA.c) {
                                        synchronized (ml0Var.b) {
                                            ml0Var.p = 4;
                                            ie0Var.a(null);
                                        }
                                    } else {
                                        if (e instanceof il0) {
                                            String str2 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((il0) e).U;
                                            cba.d("CameraX", str2, e);
                                            ie0Var.c(new nv3(new xk0(str2)));
                                        } else if (e instanceof nv3) {
                                            ie0Var.c(e);
                                        } else {
                                            ie0Var.c(new nv3(e));
                                        }
                                        ml0Var.n.f();
                                    }
                                }
                            }
                        }
                    } catch (il0 | RuntimeException | nv3 e2) {
                        e = e2;
                    }
                    if (q66VarA.b || i >= Integer.MAX_VALUE) {
                        synchronized (ml0Var.b) {
                            ml0Var.p = 3;
                            break;
                        }
                        if (q66VarA.c) {
                            synchronized (ml0Var.b) {
                                ml0Var.p = 4;
                                break;
                            }
                            ie0Var.a(null);
                        } else if (e instanceof il0) {
                            String str3 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((il0) e).U;
                            cba.d("CameraX", str3, e);
                            ie0Var.c(new nv3(new xk0(str3)));
                        } else if (e instanceof nv3) {
                            ie0Var.c(e);
                        } else {
                            ie0Var.c(new nv3(e));
                        }
                        Trace.endSection();
                        return;
                    }
                    cba.h("CameraX", "Retry init. Start time " + j + " current time " + SystemClock.elapsedRealtime(), e);
                    ml0Var.e.postDelayed(new ll0(ml0Var, executor, j, i, context, ie0Var), "retry_token", q66VarA.a);
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
                qj0Var = new qj0(j, e);
                q66VarA = ml0Var.l.a(qj0Var);
                if (Trace.isEnabled()) {
                    Trace.setCounter("CX:CameraProvider-RetryStatus", qj0Var.a);
                }
                ml0Var.n.f();
            default:
                ml0 ml0Var2 = this.V;
                Executor executor2 = this.W;
                executor2.execute(new ll0(ml0Var2, this.Z, executor2, this.Y + 1, this.a0, this.X));
                return;
        }
    }

    public /* synthetic */ ll0(ml0 ml0Var, Executor executor, long j, int i, Context context, ie0 ie0Var) {
        this.V = ml0Var;
        this.W = executor;
        this.X = j;
        this.Y = i;
        this.Z = context;
        this.a0 = ie0Var;
    }
}
