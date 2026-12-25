package defpackage;

import android.util.Size;
import android.view.ActionMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ k(nk2 nk2Var, ul2 ul2Var, ie0 ie0Var) {
        this.U = 8;
        Map map = Collections.EMPTY_MAP;
        this.V = nk2Var;
        this.W = ul2Var;
        this.X = ie0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mi0 mi0Var;
        pe4 pe4VarC;
        int i = 0;
        Object obj = null;
        switch (this.U) {
            case 0:
                Throwable th = (Throwable) this.V;
                l lVar = (l) this.W;
                List list = (List) this.X;
                if (th != null) {
                    lVar.b.onError(th);
                    return;
                } else {
                    lVar.b.a(list);
                    return;
                }
            case 1:
                ph phVar = (ph) this.V;
                nh nhVar = (nh) this.W;
                oh ohVar = (oh) this.X;
                ActionMode actionModeStartActionMode = phVar.a.startActionMode(new r13(nhVar), 1);
                phVar.h = actionModeStartActionMode;
                if (actionModeStartActionMode == null) {
                    ohVar.close();
                    return;
                }
                return;
            case 2:
                ((qg0) this.V).b(pg0.c((z46) this.W), (se) this.X);
                return;
            case 3:
                ((qg0) this.V).c(pg0.c((z46) this.W), (lo8) this.X);
                return;
            case 4:
                ArrayList arrayList = (ArrayList) this.V;
                k95 k95Var = (k95) this.W;
                String str = (String) this.X;
                try {
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (oz3.d(((mi0) obj2).i(), str)) {
                            obj = obj2;
                            mi0Var = (mi0) obj;
                            if (mi0Var != null || (pe4VarC = mi0Var.c()) == null) {
                                return;
                            }
                            pe4VarC.e(k95Var);
                            return;
                        }
                    }
                    mi0Var = (mi0) obj;
                    if (mi0Var != null) {
                        return;
                    } else {
                        return;
                    }
                } catch (IllegalArgumentException unused) {
                    return;
                }
            case 5:
                ea2 ea2Var = (ea2) this.V;
                nx nxVar = (nx) this.W;
                String str2 = nxVar.a;
                ow owVar = (ow) this.X;
                ea2Var.getClass();
                Logger logger = ea2.f;
                try {
                    ki7 ki7VarA = ea2Var.c.a(str2);
                    if (ki7VarA == null) {
                        String str3 = "Transport backend '" + str2 + "' is not registered";
                        logger.warning(str3);
                        new IllegalArgumentException(str3);
                    } else {
                        ea2Var.e.y(new ca2(i, ea2Var, nxVar, ((a61) ki7VarA).a(owVar)));
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    return;
                }
            case 6:
                qa2 qa2Var = (qa2) this.V;
                Runnable runnable = (Runnable) this.W;
                Runnable runnable2 = (Runnable) this.X;
                if (qa2Var.j) {
                    runnable.run();
                    return;
                } else {
                    runnable2.run();
                    return;
                }
            case 7:
                qa2 qa2Var2 = (qa2) this.V;
                ul2 ul2Var = (ul2) this.W;
                Map map = Collections.EMPTY_MAP;
                ie0 ie0Var = (ie0) this.X;
                try {
                    qa2Var2.a.i(ul2Var);
                    ie0Var.a(null);
                    return;
                } catch (RuntimeException e2) {
                    ie0Var.c(e2);
                    return;
                }
            case 8:
                nk2 nk2Var = (nk2) this.V;
                ul2 ul2Var2 = (ul2) this.W;
                Map map2 = Collections.EMPTY_MAP;
                ie0 ie0Var2 = (ie0) this.X;
                try {
                    nk2Var.a.i(ul2Var2);
                    ie0Var2.a(null);
                    return;
                } catch (RuntimeException e3) {
                    ie0Var2.c(e3);
                    return;
                }
            case 9:
                nk2 nk2Var2 = (nk2) this.V;
                Runnable runnable3 = (Runnable) this.W;
                Runnable runnable4 = (Runnable) this.X;
                if (nk2Var2.f) {
                    runnable3.run();
                    return;
                } else {
                    runnable4.run();
                    return;
                }
            case 10:
                xr xrVar = (xr) this.V;
                cs9 cs9Var = (cs9) this.W;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.X;
                try {
                    y53 y53VarA = j99.a(xrVar.U);
                    if (y53VarA == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    x53 x53Var = (x53) ((hq2) y53VarA.b);
                    synchronized (x53Var.X) {
                        x53Var.Z = threadPoolExecutor;
                        break;
                    }
                    ((hq2) y53VarA.b).b(new kq2(cs9Var, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    cs9Var.f(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 11:
                ((uu4) this.V).w((g57) this.W, (Map.Entry) this.X);
                return;
            default:
                y57 y57Var = (y57) this.V;
                t57 t57Var = (t57) this.W;
                ca2 ca2Var = (ca2) this.X;
                x57 x57Var = y57Var.f;
                x57Var.a();
                if (x57Var.g) {
                    x57Var.g = false;
                    t57Var.c();
                    t57Var.i.a(null);
                    return;
                }
                x57Var.b = t57Var;
                x57Var.d = ca2Var;
                Size size2 = t57Var.b;
                x57Var.a = size2;
                x57Var.f = false;
                if (x57Var.b()) {
                    return;
                }
                cba.b("SurfaceViewImpl", "Wait for new Surface creation.");
                x57Var.h.e.getHolder().setFixedSize(size2.getWidth(), size2.getHeight());
                return;
        }
    }

    public /* synthetic */ k(qg0 qg0Var, pg0 pg0Var, z46 z46Var, Object obj, int i) {
        this.U = i;
        this.V = qg0Var;
        this.W = z46Var;
        this.X = obj;
    }

    public /* synthetic */ k(ea2 ea2Var, nx nxVar, b66 b66Var, ow owVar) {
        this.U = 5;
        this.V = ea2Var;
        this.W = nxVar;
        this.X = owVar;
    }

    public /* synthetic */ k(qa2 qa2Var, ul2 ul2Var, ie0 ie0Var) {
        this.U = 7;
        Map map = Collections.EMPTY_MAP;
        this.V = qa2Var;
        this.W = ul2Var;
        this.X = ie0Var;
    }

    public /* synthetic */ k(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }
}
