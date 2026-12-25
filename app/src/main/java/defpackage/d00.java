package defpackage;

import android.content.res.Resources;
import android.os.Trace;
import android.view.View;
import android.view.Window;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d00 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ d00(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
        this.Z = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.U) {
            case 0:
                c61 c61Var = (c61) this.V;
                fc4 fc4Var = (fc4) this.W;
                bu5 bu5Var = (bu5) this.X;
                Executor executor = (Executor) this.Y;
                lz lzVar = (lz) this.Z;
                uu5 uu5Var = (uu5) c61Var.get();
                kt5 kt5Var = new kt5(td5.d(new e11(2).V));
                os3.y(kt5Var);
                zs5 zs5Var = new zs5(kt5Var);
                zs5Var.r = zs5.y;
                zs5Var.G(bu5Var.getSurfaceProvider());
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(new lb4(1));
                wj0 wj0Var = new wj0(linkedHashSet);
                ag0 ag0Var = new ag0(2);
                int i = 0;
                ag0Var.V.r(vr3.V, 0);
                vr3 vr3Var = new vr3(td5.d(ag0Var.V));
                os3.y(vr3Var);
                rr3 rr3Var = new rr3(vr3Var);
                synchronized (rr3Var.q) {
                    try {
                        tr3 tr3Var = rr3Var.r;
                        if (tr3Var != null) {
                            tq1 tq1Var = new tq1(7, lzVar);
                            synchronized (tr3Var.n0) {
                                tr3Var.U = tq1Var;
                                tr3Var.a0 = executor;
                            }
                        }
                        if (rr3Var.t == null) {
                            rr3Var.p();
                        }
                        rr3Var.s = executor;
                        rr3Var.t = lzVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                uu5Var.a.g();
                fc4Var.getClass();
                kk0 kk0Var = uu5Var.a;
                to7[] to7VarArr = (to7[]) Arrays.copyOf(new to7[]{zs5Var, rr3Var}, 2);
                ln4.e("CX:bindToLifecycle");
                try {
                    ml0 ml0Var = (ml0) kk0Var.d;
                    if (ml0Var != null) {
                        ml0Var.getClass();
                        gb gbVar = ml0Var.g;
                        if (gbVar == null) {
                            throw new IllegalStateException("CameraX not initialized yet.");
                        }
                        lh0 lh0Var = (lh0) gbVar.f;
                        synchronized (lh0Var.b) {
                            i = lh0Var.e;
                        }
                    }
                    if (i == 2) {
                        throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
                    }
                    kk0.b(kk0Var, 1);
                    kk0.c(kk0Var, fc4Var, wj0Var, new ra4(bt.w(to7VarArr), kr2.U));
                    Trace.endSection();
                    return;
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            default:
                xm2 xm2Var = (xm2) this.V;
                h77 h77Var = (h77) this.W;
                h77 h77Var2 = (h77) this.X;
                vn vnVar = (vn) this.Y;
                View view = (View) this.Z;
                Window window = vnVar.getWindow();
                window.getClass();
                z83 z83Var = h77Var.c;
                Resources resources = view.getResources();
                resources.getClass();
                boolean zBooleanValue = ((Boolean) z83Var.n(resources)).booleanValue();
                z83 z83Var2 = h77Var2.c;
                Resources resources2 = view.getResources();
                resources2.getClass();
                xm2Var.a(h77Var, h77Var2, window, view, zBooleanValue, ((Boolean) z83Var2.n(resources2)).booleanValue());
                return;
        }
    }
}
