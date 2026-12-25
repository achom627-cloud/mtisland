package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bl implements Drawable.Callback {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ bl(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                ((el) obj).invalidateSelf();
                break;
            default:
                drawable.getClass();
                sj2 sj2Var = (sj2) obj;
                ji5 ji5Var = sj2Var.a0;
                ji5Var.setValue(Integer.valueOf(((Number) ji5Var.getValue()).intValue() + 1));
                Drawable drawable2 = sj2Var.Z;
                m74 m74Var = uj2.a;
                sj2Var.b0.setValue(new ht6((drawable2.getIntrinsicWidth() < 0 || drawable2.getIntrinsicHeight() < 0) ? 9205357640488583168L : e4a.b(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight())));
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.U) {
            case 0:
                ((el) this.V).scheduleSelf(runnable, j);
                break;
            default:
                drawable.getClass();
                runnable.getClass();
                ((Handler) uj2.a.getValue()).postAtTime(runnable, j);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.U) {
            case 0:
                ((el) this.V).unscheduleSelf(runnable);
                break;
            default:
                drawable.getClass();
                runnable.getClass();
                ((Handler) uj2.a.getValue()).removeCallbacks(runnable);
                break;
        }
    }
}
