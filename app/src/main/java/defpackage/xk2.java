package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xk2 extends lz9 {
    public final /* synthetic */ int a;

    public /* synthetic */ xk2(int i) {
        this.a = i;
    }

    @Override // defpackage.lz9
    public final float c(Object obj) {
        switch (this.a) {
            case 0:
                return ((View) obj).getAlpha();
            case 1:
                return ((View) obj).getScaleX();
            case 2:
                return ((View) obj).getScaleY();
            case 3:
                return ((View) obj).getRotation();
            case 4:
                return ((View) obj).getRotationX();
            default:
                return ((View) obj).getRotationY();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.lz9
    public final void e(cn4 cn4Var, float f) {
        switch (this.a) {
            case 0:
                ((View) cn4Var).setAlpha(f);
                break;
            case 1:
                ((View) cn4Var).setScaleX(f);
                break;
            case 2:
                ((View) cn4Var).setScaleY(f);
                break;
            case 3:
                ((View) cn4Var).setRotation(f);
                break;
            case 4:
                ((View) cn4Var).setRotationX(f);
                break;
            default:
                ((View) cn4Var).setRotationY(f);
                break;
        }
    }
}
