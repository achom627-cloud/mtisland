package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import com.pryshedko.mtisland.service.GlobalActionBarService;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h50 {
    public final GlobalActionBarService a;
    public final ed0 b;
    public final WindowManager c;
    public Dialog f;
    public boolean l;
    public boolean m;
    public int n;
    public float o;
    public ValueAnimator p;
    public boolean r;
    public boolean s;
    public boolean u;
    public final Handler d = new Handler(Looper.getMainLooper());
    public final ic e = new ic(1, this);
    public final ColorDrawable g = new ColorDrawable(0);
    public final int h = 32;
    public final float i = 0.25f;
    public final float j = 0.55f;
    public final PathInterpolator k = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
    public final Object q = new Object();
    public boolean t = true;
    public final d50 v = new Consumer() { // from class: d50
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            Boolean bool = (Boolean) obj;
            h50 h50Var = this.a;
            if (!Boolean.valueOf(h50Var.l).equals(bool)) {
                Log.d("BlurWindow", "cross-window blur allowed = " + bool);
            }
            bool.getClass();
            h50Var.l = bool.booleanValue();
            if (h50Var.m) {
                h50Var.a(150L, true);
            }
        }
    };

    /* JADX WARN: Type inference failed for: r5v11, types: [d50] */
    public h50(GlobalActionBarService globalActionBarService, ed0 ed0Var) {
        this.a = globalActionBarService;
        this.b = ed0Var;
        this.c = (WindowManager) globalActionBarService.getSystemService(WindowManager.class);
    }

    public static void f(Window window, boolean z) {
        if (((window.getAttributes().flags & 16) == 0) == z) {
            return;
        }
        if (z) {
            window.getDecorView().setOnTouchListener(new e50());
            window.clearFlags(16);
        } else {
            window.addFlags(16);
            window.getDecorView().setOnTouchListener(null);
        }
    }

    public static void g(final h50 h50Var, final boolean z, final boolean z2, final boolean z3) {
        int iP;
        int iQ;
        Handler handler = h50Var.d;
        Object obj = h50Var.q;
        handler.removeCallbacksAndMessages(obj);
        ed0 ed0Var = h50Var.b;
        boolean z4 = ed0Var.O != g70.U;
        if (z4) {
            iP = ed0Var.p();
        } else {
            ed0Var.t().getClass();
            iP = (int) ((1.0f + ed0Var.N) * 380.0f);
        }
        if (z4) {
            iQ = ed0Var.l() + ed0Var.n();
        } else {
            iQ = ed0Var.q();
        }
        final long j = z ? iP : iQ;
        handler.postAtTime(new Runnable() { // from class: c50
            @Override // java.lang.Runnable
            public final void run() {
                Dialog dialog;
                Window window;
                h50 h50Var2 = this.U;
                boolean z5 = h50Var2.m;
                boolean z6 = z;
                boolean z7 = z2;
                boolean z8 = z3;
                if (z6 == z5) {
                    if (!z6) {
                        return;
                    }
                    if (z7 == h50Var2.t && z8 == h50Var2.u) {
                        return;
                    }
                }
                if (z6) {
                    h50Var2.t = z7;
                    h50Var2.u = z8;
                }
                h50Var2.m = z6;
                if ((z6 && !h50Var2.c()) || (dialog = h50Var2.f) == null || (window = dialog.getWindow()) == null) {
                    return;
                }
                boolean z9 = false;
                if (z6 && h50Var2.s) {
                    window.setLayout(-1, -1);
                    h50Var2.s = false;
                }
                if (z6 && h50Var2.u) {
                    z9 = true;
                }
                h50.f(window, z9);
                h50Var2.a(j, z6);
            }
        }, obj, SystemClock.uptimeMillis());
    }

    public final void a(long j, boolean z) {
        final Window window;
        float f;
        Dialog dialog = this.f;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final int i = this.n;
        final float f2 = this.o;
        final int i2 = (z && this.t && this.l) ? this.h : 0;
        if (z && this.t) {
            f = this.l ? this.i : this.j;
        } else {
            f = 0.0f;
        }
        final float f3 = f;
        if (z) {
            GlobalActionBarService globalActionBarService = this.a;
            this.g.setColor(globalActionBarService.getColor((globalActionBarService.getResources().getConfiguration().uiMode & 48) == 32 ? R.color.system_neutral1_900 : R.color.system_neutral1_50));
            b(window, this.n, this.o);
            window.getDecorView().setVisibility(0);
        }
        if (j <= 0) {
            b(window, i2, f3);
            if (z) {
                return;
            }
            if (this.r) {
                d();
                return;
            } else {
                e();
                return;
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(this.k);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: f50
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                valueAnimator2.getClass();
                Object animatedValue = valueAnimator2.getAnimatedValue();
                animatedValue.getClass();
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i3 = i;
                int i4 = ln4.i(((i2 - i3) * fFloatValue) + i3);
                float f4 = f3;
                float f5 = f2;
                this.a.b(window, i4, uq1.b(f4, f5, fFloatValue, f5));
            }
        });
        valueAnimatorOfFloat.addListener(new g50(this, window, i2, f3, z));
        valueAnimatorOfFloat.start();
        this.p = valueAnimatorOfFloat;
    }

    public final void b(Window window, int i, float f) {
        this.g.setAlpha(ln4.i(255.0f * f));
        if (i != this.n) {
            window.setBackgroundBlurRadius(i);
        }
        this.n = i;
        this.o = f;
    }

    public final boolean c() {
        Object g66Var;
        if (this.f != null) {
            return true;
        }
        Dialog dialog = new Dialog(this.a, R.style.Theme.Translucent.NoTitleBar);
        try {
            Window window = dialog.getWindow();
            window.getClass();
            h(window);
            dialog.show();
            Window window2 = dialog.getWindow();
            window2.getClass();
            window2.getDecorView().setVisibility(8);
            g66Var = mm7.a;
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        Throwable thA = j66.a(g66Var);
        if (thA != null) {
            Log.w("BlurWindow", "show failed", thA);
            try {
                dialog.dismiss();
                return false;
            } catch (Throwable unused) {
                return false;
            }
        }
        this.f = dialog;
        WindowManager windowManager = this.c;
        this.l = windowManager.isCrossWindowBlurEnabled();
        windowManager.addCrossWindowBlurEnabledListener(this.e, this.v);
        return true;
    }

    public final void d() {
        Window window;
        Dialog dialog = this.f;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.p = null;
        b(window, 0, 0.0f);
        f(window, false);
        window.getDecorView().setVisibility(8);
        window.setLayout(1, 1);
        this.s = true;
    }

    public final void e() {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.p = null;
        try {
            this.c.removeCrossWindowBlurEnabledListener(this.v);
        } catch (Throwable unused) {
        }
        Dialog dialog = this.f;
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Throwable unused2) {
            }
        }
        this.f = null;
        this.s = false;
        this.n = 0;
        this.o = 0.0f;
    }

    public final void h(Window window) {
        window.setType(2032);
        window.setWindowAnimations(0);
        window.setBackgroundDrawable(this.g);
        window.setLayout(-1, -1);
        window.setGravity(8388659);
        window.setDecorFitsSystemWindows(false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.clearFlags(2);
        window.addFlags(792);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.setFitInsetsTypes(0);
        attributes.layoutInDisplayCutoutMode = 1;
        window.setAttributes(attributes);
    }
}
