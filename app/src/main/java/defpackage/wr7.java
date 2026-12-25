package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wr7 extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public wr7(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        xr7 xr7Var = new xr7();
        xr7Var.U = (VectorDrawable) this.a.newDrawable();
        return xr7Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        xr7 xr7Var = new xr7();
        xr7Var.U = (VectorDrawable) this.a.newDrawable(resources);
        return xr7Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        xr7 xr7Var = new xr7();
        xr7Var.U = (VectorDrawable) this.a.newDrawable(resources, theme);
        return xr7Var;
    }
}
