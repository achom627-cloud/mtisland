package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rc implements Runnable {
    public final /* synthetic */ int U;
    public final Object V;

    public rc(gn8 gn8Var) {
        this.U = 29;
        Objects.requireNonNull(gn8Var);
        this.V = gn8Var;
    }

    private final void a() {
        o87 o87VarB;
        long jNanoTime;
        o87 o87VarB2;
        t87 t87Var = (t87) this.V;
        synchronized (t87Var) {
            t87Var.g++;
            o87VarB = t87Var.b();
        }
        if (o87VarB == null) {
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        while (true) {
            try {
                threadCurrentThread.setName(o87VarB.a);
                Logger logger = ((t87) this.V).b;
                s87 s87Var = o87VarB.c;
                s87Var.getClass();
                boolean zIsLoggable = logger.isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jNanoTime = System.nanoTime();
                    q8a.a(logger, o87VarB, s87Var, "starting");
                } else {
                    jNanoTime = -1;
                }
                try {
                    long jA = o87VarB.a();
                    if (zIsLoggable) {
                        q8a.a(logger, o87VarB, s87Var, "finished run in " + q8a.c(System.nanoTime() - jNanoTime));
                    }
                    t87 t87Var2 = (t87) this.V;
                    synchronized (t87Var2) {
                        t87.a(t87Var2, o87VarB, jA, true);
                        o87VarB2 = t87Var2.b();
                    }
                    if (o87VarB2 == null) {
                        threadCurrentThread.setName(name);
                        return;
                    }
                    o87VarB = o87VarB2;
                } catch (Throwable th) {
                    if (zIsLoggable) {
                        q8a.a(logger, o87VarB, s87Var, "failed a run in " + q8a.c(System.nanoTime() - jNanoTime));
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    t87 t87Var3 = (t87) this.V;
                    synchronized (t87Var3) {
                        t87.a(t87Var3, o87VarB, -1L, false);
                        if (!(th2 instanceof InterruptedException)) {
                            throw th2;
                        }
                        Thread.currentThread().interrupt();
                        threadCurrentThread.setName(name);
                        return;
                    }
                } catch (Throwable th3) {
                    threadCurrentThread.setName(name);
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r1 == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        r4.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0052, code lost:
    
        defpackage.cba.d("SequentialExecutor", "Exception while executing runnable " + r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.V     // Catch: java.lang.Throwable -> L4f
            ql6 r2 = (defpackage.ql6) r2     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayDeque r2 = r2.U     // Catch: java.lang.Throwable -> L4f
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L4f
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.V     // Catch: java.lang.Throwable -> L20
            ql6 r0 = (defpackage.ql6) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.X     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L44
        L18:
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r10.interrupt()
            goto L44
        L20:
            r10 = move-exception
            goto L69
        L22:
            long r6 = r0.Y     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.Y = r6     // Catch: java.lang.Throwable -> L20
            r0.X = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.V     // Catch: java.lang.Throwable -> L20
            ql6 r4 = (defpackage.ql6) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.U     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L45
            java.lang.Object r10 = r10.V     // Catch: java.lang.Throwable -> L20
            ql6 r10 = (defpackage.ql6) r10     // Catch: java.lang.Throwable -> L20
            r10.X = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L44
            goto L18
        L44:
            return
        L45:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L4f
            r1 = r1 | r2
            r4.run()     // Catch: java.lang.Throwable -> L4f java.lang.RuntimeException -> L51
            goto L2
        L4f:
            r10 = move-exception
            goto L6b
        L51:
            r2 = move-exception
            java.lang.String r3 = "SequentialExecutor"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f
            r5.<init>()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r6 = "Exception while executing runnable "
            r5.append(r6)     // Catch: java.lang.Throwable -> L4f
            r5.append(r4)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L4f
            defpackage.cba.d(r3, r4, r2)     // Catch: java.lang.Throwable -> L4f
            goto L2
        L69:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r10     // Catch: java.lang.Throwable -> L4f
        L6b:
            if (r1 == 0) goto L74
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L74:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc.b():void");
    }

    /* JADX WARN: Code duplicated, block: B:141:0x029a  */
    @Override // java.lang.Runnable
    public final void run() {
        int actionMasked;
        int i;
        Object obj;
        j3 j3Var;
        boolean z = false;
        switch (this.U) {
            case 0:
                uc ucVar = (uc) this.V;
                ucVar.removeCallbacks(this);
                MotionEvent motionEvent = ucVar.g1;
                if (motionEvent == null || (actionMasked = motionEvent.getActionMasked()) == 10 || actionMasked == 1) {
                    return;
                }
                if (actionMasked == 7) {
                    i = 7;
                } else if (actionMasked == 8) {
                    i = 9;
                } else if (actionMasked != 9) {
                    i = 2;
                } else {
                    i = 7;
                }
                ucVar.H(motionEvent, i, ucVar.h1, false);
                return;
            case 1:
                ke4 ke4Var = (ke4) this.V;
                dk2 dk2Var = ke4Var.W;
                uv uvVar = ke4Var.U;
                if (ke4Var.i0) {
                    if (ke4Var.g0) {
                        ke4Var.g0 = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        uvVar.e = jCurrentAnimationTimeMillis;
                        uvVar.g = -1L;
                        uvVar.f = jCurrentAnimationTimeMillis;
                        uvVar.h = 0.5f;
                    }
                    if ((uvVar.g > 0 && AnimationUtils.currentAnimationTimeMillis() > uvVar.g + ((long) uvVar.i)) || !ke4Var.e()) {
                        ke4Var.i0 = false;
                        return;
                    }
                    if (ke4Var.h0) {
                        ke4Var.h0 = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        dk2Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (uvVar.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = uvVar.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - uvVar.f;
                    uvVar.f = jCurrentAnimationTimeMillis2;
                    ke4Var.k0.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * uvVar.d));
                    WeakHashMap weakHashMap = vt7.a;
                    dk2Var.postOnAnimation(this);
                    return;
                }
                return;
            case 2:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) ((i86) this.V).V;
                int i2 = bottomSheetBehavior.m;
                if (i2 != 2 || i2 == 0) {
                    return;
                }
                bottomSheetBehavior.m = 0;
                return;
            case 3:
                jd2 jd2Var = (jd2) this.V;
                jd2Var.N0.onDismiss(jd2Var.V0);
                return;
            case 4:
                dk2 dk2Var2 = (dk2) this.V;
                dk2Var2.i0 = null;
                dk2Var2.drawableStateChanged();
                return;
            case 5:
                ((r73) this.V).y(true);
                return;
            case 6:
                ((le4) this.V).cancel(true);
                return;
            case 7:
                fi3.a((wl0) this.V);
                return;
            case 8:
                ic1 ic1Var = (ic1) this.V;
                hi3 hi3Var = (hi3) ic1Var.X;
                if (hi3Var.U.getAndSet(null) != null) {
                    ((Handler) ic1Var.V).removeCallbacks(hi3Var);
                    return;
                }
                return;
            case 9:
                vd4 vd4Var = (vd4) this.V;
                vd4Var.V = null;
                vd4Var.U = null;
                return;
            case 10:
                synchronized (((pe4) this.V).a) {
                    obj = ((pe4) this.V).f;
                    ((pe4) this.V).f = pe4.k;
                    break;
                }
                ((pe4) this.V).f(obj);
                return;
            case 11:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.V;
                if (searchView$SearchAutoComplete.c0) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.c0 = false;
                    return;
                }
                return;
            case 12:
                try {
                    b();
                    return;
                } catch (Error e) {
                    synchronized (((ql6) this.V).U) {
                        ((ql6) this.V).X = 1;
                        throw e;
                    }
                }
            case 13:
                a();
                return;
            case 14:
                ActionMenuView actionMenuView = ((Toolbar) this.V).U;
                if (actionMenuView == null || (j3Var = actionMenuView.q0) == null) {
                    return;
                }
                j3Var.l();
                return;
            case 15:
                ((w28) this.V).h();
                return;
            case 16:
                sm smVar = ((w28) ((zw7) this.V).V).e;
                smVar.b(smVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 17:
                ((g38) this.V).k.a(new nm1(4, null, null));
                return;
            case 18:
                throw null;
            case 19:
                ((we8) this.V).a();
                return;
            case 20:
                dh8 dh8Var = (dh8) this.V;
                i58 i58Var = dh8Var.c;
                if (i58Var != null) {
                    ve8 ve8Var = (ve8) i58Var.U;
                    if (!ve8Var.W && !ve8Var.V) {
                        i58Var.d();
                    }
                }
                dh8Var.d = null;
                return;
            case 21:
                ci8 ci8Var = (ci8) this.V;
                if (ci8Var.d != null) {
                    return;
                }
                try {
                    ci8Var.b.d();
                    return;
                } catch (Throwable th) {
                    ci8Var.d = pe8.f.d(th).e("Failed to call onReady.");
                    ci8Var.a.c("Failed to call onReady.", th);
                    return;
                }
            case 22:
                ((ph8) ((t37) this.V).V).c();
                return;
            case 23:
                rj8 rj8Var = (rj8) ((ju8) this.V).W;
                rj8Var.q = null;
                rj8Var.r = null;
                rj8Var.r.b(pe8.n.e("InternalSubchannel closed transport due to address change"));
                return;
            case 24:
                rk8 rk8Var = ((gk8) this.V).b;
                rk8Var.o.c();
                if (rk8Var.w) {
                    rk8Var.v.d();
                    return;
                }
                return;
            case 25:
                rj8 rj8Var2 = ((qk8) this.V).e;
                pe8 pe8Var = rk8.d0;
                rj8Var2.getClass();
                ca3 ca3Var = new ca3(rj8Var2, pe8Var, z, 17);
                we8 we8Var = rj8Var2.l;
                we8Var.b(ca3Var);
                we8Var.a();
                return;
            case 26:
                tc8 tc8Var = ((tl8) this.V).g;
                if (tc8Var != null) {
                    tc8Var.c();
                    return;
                }
                return;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                dk8 dk8Var = ((hm8) this.V).a0;
                dk8Var.t0 = true;
                uu4 uu4Var = dk8Var.m0;
                dk8Var.o0.m((pe8) uu4Var.V, (oh8) uu4Var.W, (od8) uu4Var.X);
                return;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                dk8 dk8Var2 = (dk8) this.V;
                if (dk8Var2.t0) {
                    return;
                }
                dk8Var2.o0.c();
                return;
            default:
                ((gn8) this.V).d();
                return;
        }
    }

    public rc(t28 t28Var, ts8 ts8Var) {
        this.U = 18;
        this.V = ts8Var;
    }

    public /* synthetic */ rc(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }
}
