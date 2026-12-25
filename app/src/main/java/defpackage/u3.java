package defpackage;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u3 implements ab3 {
    public volatile su1 U;
    public final Object V = new Object();
    public final vn W;
    public final p4 X;
    public kl0 Y;

    public u3(vn vnVar) {
        this.W = vnVar;
        this.X = new p4(vnVar);
    }

    public final su1 a() {
        String str;
        vn vnVar = this.W;
        if (vnVar.getApplication() instanceof ab3) {
            uu1 uu1Var = (uu1) ((t3) at9.c(this.X, t3.class));
            return new su1(uu1Var.a, uu1Var.b);
        }
        if (Application.class.equals(vnVar.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + vnVar.getApplication().getClass();
        }
        throw new IllegalStateException("Hilt Activity must be attached to an @HiltAndroidApp Application. ".concat(str));
    }

    public final void b() {
        p4 p4Var = this.X;
        vn vnVar = p4Var.U;
        l4 l4Var = new l4(0, p4Var.V);
        iu7 iu7VarH = vnVar.h();
        cs1 cs1VarC = iz8.c(vnVar);
        cs1VarC.getClass();
        gh5 gh5Var = new gh5(iu7VarH, l4Var, cs1VarC);
        pb1 pb1VarA = m26.a(n4.class);
        String strC = pb1VarA.c();
        if (strC == null) {
            ev2.o("Local and anonymous classes can not be ViewModels");
            return;
        }
        kl0 kl0Var = ((n4) gh5Var.B(pb1VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC))).c;
        this.Y = kl0Var;
        if (((gx4) kl0Var.b) == null) {
            gx4 gx4VarF = this.W.f();
            if (kl0Var.a) {
                kl0Var.b = gx4VarF;
            } else {
                ev2.r("setExtras should only be called for an Activity that extends ComponentActivity");
            }
        }
    }

    @Override // defpackage.ab3
    public final Object d() {
        if (this.U == null) {
            synchronized (this.V) {
                try {
                    if (this.U == null) {
                        this.U = a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.U;
    }
}
