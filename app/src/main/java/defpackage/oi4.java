package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oi4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;

    public /* synthetic */ oi4(ti4 ti4Var) {
        this.b = ti4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ti4 ti4Var = (ti4) obj;
                hu huVar = ti4Var.A0;
                if (huVar == null) {
                    huVar = hu.U;
                }
                if (huVar != hu.V) {
                    jl1 jl1Var = ti4Var.e0;
                    if (jl1Var != null) {
                        jl1Var.q(ti4Var.V.a());
                    }
                } else {
                    ti4Var.invalidateSelf();
                }
                break;
            default:
                ((View) ((cy7) ((th7) obj).V).d.getParent()).invalidate();
                break;
        }
    }

    public /* synthetic */ oi4(th7 th7Var, View view) {
        this.b = th7Var;
    }
}
