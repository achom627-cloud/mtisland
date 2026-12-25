package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t57 {
    public final Object a = new Object();
    public final Size b;
    public final ul2 c;
    public final oi0 d;
    public final boolean e;
    public final le0 f;
    public final ie0 g;
    public final le0 h;
    public final ie0 i;
    public final ie0 j;
    public final tt3 k;
    public kx l;
    public s57 m;
    public Executor n;

    static {
        Range range = gx.h;
    }

    public t57(Size size, oi0 oi0Var, boolean z, ul2 ul2Var, a57 a57Var) {
        this.b = size;
        this.d = oi0Var;
        this.e = z;
        bj9.b("SurfaceRequest's DynamicRange must always be fully specified.", ul2Var.b());
        this.c = ul2Var;
        String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        AtomicReference atomicReference = new AtomicReference(null);
        ie0 ie0Var = new ie0();
        ie0Var.c = new j56();
        le0 le0Var = new le0(ie0Var);
        ie0Var.b = le0Var;
        ie0Var.a = uq1.class;
        try {
            atomicReference.set(ie0Var);
            ie0Var.a = str.concat("-cancellation");
        } catch (Exception e) {
            le0Var.c(e);
        }
        ie0 ie0Var2 = (ie0) atomicReference.get();
        ie0Var2.getClass();
        this.j = ie0Var2;
        AtomicReference atomicReference2 = new AtomicReference(null);
        ie0 ie0Var3 = new ie0();
        ie0Var3.c = new j56();
        le0 le0Var2 = new le0(ie0Var3);
        ie0Var3.b = le0Var2;
        ie0Var3.a = uq1.class;
        try {
            atomicReference2.set(ie0Var3);
            ie0Var3.a = str.concat("-status");
        } catch (Exception e2) {
            le0Var2.c(e2);
        }
        this.h = le0Var2;
        e26 e26Var = new e26(12, ie0Var2, le0Var);
        int i = 0;
        le0Var2.a(new ca3(i, le0Var2, e26Var), faa.c());
        ie0 ie0Var4 = (ie0) atomicReference2.get();
        ie0Var4.getClass();
        AtomicReference atomicReference3 = new AtomicReference(null);
        ie0 ie0Var5 = new ie0();
        ie0Var5.c = new j56();
        le0 le0Var3 = new le0(ie0Var5);
        ie0Var5.b = le0Var3;
        ie0Var5.a = uq1.class;
        try {
            atomicReference3.set(ie0Var5);
            ie0Var5.a = str.concat("-Surface");
        } catch (Exception e3) {
            le0Var3.c(e3);
        }
        this.f = le0Var3;
        ie0 ie0Var6 = (ie0) atomicReference3.get();
        ie0Var6.getClass();
        this.g = ie0Var6;
        tt3 tt3Var = new tt3(this, size);
        this.k = tt3Var;
        le4 le4VarG = d89.g(tt3Var.e);
        le0Var3.a(new ca3(i, le0Var3, new uu4(14, le4VarG, ie0Var4, str)), faa.c());
        le4VarG.a(new oa2(this, 1), faa.c());
        ke2 ke2VarC = faa.c();
        AtomicReference atomicReference4 = new AtomicReference(null);
        le0 le0VarC = l9a.c(new d11(6, this, atomicReference4));
        le0VarC.a(new ca3(i, le0VarC, new zm4(a57Var)), ke2VarC);
        ie0 ie0Var7 = (ie0) atomicReference4.get();
        ie0Var7.getClass();
        this.i = ie0Var7;
    }

    public final void a(final Surface surface, Executor executor, final on1 on1Var) {
        final int i = 0;
        if (!surface.isValid()) {
            executor.execute(new Runnable() { // from class: q57
                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = i;
                    Surface surface2 = surface;
                    on1 on1Var2 = on1Var;
                    switch (i2) {
                        case 0:
                            on1Var2.accept(new jx(2, surface2));
                            break;
                        case 1:
                            on1Var2.accept(new jx(3, surface2));
                            break;
                        default:
                            on1Var2.accept(new jx(4, surface2));
                            break;
                    }
                }
            });
            return;
        }
        if (!this.g.a(surface)) {
            le0 le0Var = this.f;
            if (!le0Var.isCancelled()) {
                bj9.f(null, le0Var.V.isDone());
                try {
                    le0Var.get();
                    final int i2 = 1;
                    executor.execute(new Runnable() { // from class: q57
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = i2;
                            Surface surface2 = surface;
                            on1 on1Var2 = on1Var;
                            switch (i3) {
                                case 0:
                                    on1Var2.accept(new jx(2, surface2));
                                    break;
                                case 1:
                                    on1Var2.accept(new jx(3, surface2));
                                    break;
                                default:
                                    on1Var2.accept(new jx(4, surface2));
                                    break;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    final int i3 = 2;
                    executor.execute(new Runnable() { // from class: q57
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i3;
                            Surface surface2 = surface;
                            on1 on1Var2 = on1Var;
                            switch (i4) {
                                case 0:
                                    on1Var2.accept(new jx(2, surface2));
                                    break;
                                case 1:
                                    on1Var2.accept(new jx(3, surface2));
                                    break;
                                default:
                                    on1Var2.accept(new jx(4, surface2));
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        e26 e26Var = new e26(13, on1Var, surface);
        le0 le0Var2 = this.h;
        le0Var2.a(new ca3(i, le0Var2, e26Var), executor);
    }

    public final void b(Executor executor, s57 s57Var) {
        kx kxVar;
        synchronized (this.a) {
            this.m = s57Var;
            this.n = executor;
            kxVar = this.l;
        }
        if (kxVar != null) {
            executor.execute(new p57(s57Var, kxVar, 1));
        }
    }

    public final boolean c() {
        return this.g.c(new k30("Surface request will not complete."));
    }
}
