package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g50 extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ h50 b;
    public final /* synthetic */ Window c;
    public final /* synthetic */ int d;
    public final /* synthetic */ float e;
    public final /* synthetic */ boolean f;

    public g50(h50 h50Var, Window window, int i, float f, boolean z) {
        this.b = h50Var;
        this.c = window;
        this.d = i;
        this.e = f;
        this.f = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        if (this.a) {
            return;
        }
        int i = this.d;
        float f = this.e;
        h50 h50Var = this.b;
        h50Var.b(this.c, i, f);
        if (this.f) {
            return;
        }
        h50Var.d.post(new b0(6, h50Var));
    }
}
