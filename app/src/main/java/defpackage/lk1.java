package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lk1 implements ScrollCaptureCallback {
    public final sk6 a;
    public final px3 b;
    public final o83 c;
    public final uc d;
    public final lc0 e;
    public final el3 f;

    public lk1(sk6 sk6Var, px3 px3Var, lc0 lc0Var, o83 o83Var, uc ucVar) {
        this.a = sk6Var;
        this.b = px3Var;
        this.c = o83Var;
        this.d = ucVar;
        this.e = new lc0(lc0Var.V.F(ne2.V));
        this.f = new el3(px3Var.d - px3Var.b, new fa(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object a(lk1 lk1Var, ScrollCaptureSession scrollCaptureSession, px3 px3Var, sp1 sp1Var) {
        kk1 kk1Var;
        int i;
        int i2;
        ScrollCaptureSession scrollCaptureSession2;
        int i3;
        px3 px3Var2;
        int i4;
        int iC;
        int iC2;
        int i5;
        int i6;
        Canvas canvasLockHardwareCanvas;
        el3 el3Var = lk1Var.f;
        if (sp1Var instanceof kk1) {
            kk1Var = (kk1) sp1Var;
            int i7 = kk1Var.d0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                kk1Var.d0 = i7 - Integer.MIN_VALUE;
            } else {
                kk1Var = new kk1(lk1Var, sp1Var);
            }
        } else {
            kk1Var = new kk1(lk1Var, sp1Var);
        }
        Object obj = kk1Var.b0;
        int i8 = kk1Var.d0;
        hr1 hr1Var = hr1.U;
        if (i8 == 0) {
            fy9.e(obj);
            i = px3Var.b;
            i2 = px3Var.d;
            kk1Var.X = scrollCaptureSession;
            kk1Var.Y = px3Var;
            kk1Var.Z = i;
            kk1Var.a0 = i2;
            kk1Var.d0 = 1;
            if (i > i2) {
                el3Var.getClass();
                throw new IllegalArgumentException(("Expected min=" + i + " ≤ max=" + i2).toString());
            }
            int i9 = i2 - i;
            int i10 = el3Var.a;
            if (i9 > i10) {
                ev2.g(hi0.i(i9, i10, "Expected range (", ") to be ≤ viewportSize="));
                return null;
            }
            Object objB = el3Var.b((((i9 / 2) + i) - (i10 / 2)) - el3Var.b, kk1Var);
            Object obj2 = mm7.a;
            if (objB != hr1Var) {
                objB = obj2;
            }
            if (objB == hr1Var) {
                obj2 = objB;
            }
            if (obj2 != hr1Var) {
            }
            return hr1Var;
        }
        if (i8 == 1) {
            int i11 = kk1Var.a0;
            int i12 = kk1Var.Z;
            px3 px3Var3 = kk1Var.Y;
            ScrollCaptureSession scrollCaptureSession3 = kk1Var.X;
            fy9.e(obj);
            i = i12;
            px3Var = px3Var3;
            i2 = i11;
            scrollCaptureSession = scrollCaptureSession3;
        } else {
            if (i8 != 2) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = kk1Var.a0;
            i4 = kk1Var.Z;
            px3Var2 = kk1Var.Y;
            scrollCaptureSession2 = kk1Var.X;
            fy9.e(obj);
        }
        float f = el3Var.b;
        int i13 = el3Var.a;
        iC = xu9.c(i4 - ln4.i(f), 0, i13);
        iC2 = xu9.c(i3 - ln4.i(el3Var.b), 0, i13);
        i5 = px3Var2.a;
        i6 = px3Var2.c;
        if (iC == iC2) {
            return px3.e;
        }
        canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iC);
            px3 px3Var4 = lk1Var.b;
            canvasLockHardwareCanvas.translate(-px3Var4.a, -px3Var4.b);
            lk1Var.d.getRootView().draw(canvasLockHardwareCanvas);
            int i14 = ln4.i(el3Var.b);
            return new px3(i5, iC + i14, i6, iC2 + i14);
        } finally {
            scrollCaptureSession2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        ib4 ib4Var = new ib4(5);
        kk1Var.X = scrollCaptureSession;
        kk1Var.Y = px3Var;
        kk1Var.Z = i;
        kk1Var.a0 = i2;
        kk1Var.d0 = 2;
        xq1 xq1Var = kk1Var.V;
        xq1Var.getClass();
        if (op8.b(xq1Var).a(ib4Var, kk1Var) != hr1Var) {
            scrollCaptureSession2 = scrollCaptureSession;
            i3 = i2;
            px3Var2 = px3Var;
            i4 = i;
            float f2 = el3Var.b;
            int i15 = el3Var.a;
            iC = xu9.c(i4 - ln4.i(f2), 0, i15);
            iC2 = xu9.c(i3 - ln4.i(el3Var.b), 0, i15);
            i5 = px3Var2.a;
            i6 = px3Var2.c;
            if (iC == iC2) {
                return px3.e;
            }
            canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iC);
            px3 px3Var5 = lk1Var.b;
            canvasLockHardwareCanvas.translate(-px3Var5.a, -px3Var5.b);
            lk1Var.d.getRootView().draw(canvasLockHardwareCanvas);
            int i16 = ln4.i(el3Var.b);
            return new px3(i5, iC + i16, i6, iC2 + i16);
        }
        return hr1Var;
    }

    @Override // android.view.ScrollCaptureCallback
    public final void onScrollCaptureEnd(Runnable runnable) {
        t7a.e(this.e, f45.V, null, new ou0(this, runnable, (rp1) null, 14), 2);
    }

    @Override // android.view.ScrollCaptureCallback
    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        dz6 dz6VarE = t7a.e(this.e, null, null, new hf(this, scrollCaptureSession, rect, consumer, null, 4), 3);
        dz6VarE.b0(new x(28, cancellationSignal));
        cancellationSignal.setOnCancelListener(new mk1(0, dz6VarE));
    }

    @Override // android.view.ScrollCaptureCallback
    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(lv9.d(this.b));
    }

    @Override // android.view.ScrollCaptureCallback
    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f.b = 0.0f;
        ((ji5) this.c.U).setValue(Boolean.TRUE);
        runnable.run();
    }
}
