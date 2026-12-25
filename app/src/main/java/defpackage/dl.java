package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dl extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public dl(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        el elVar = new el(null);
        Drawable drawableNewDrawable = this.a.newDrawable();
        elVar.U = drawableNewDrawable;
        drawableNewDrawable.setCallback(elVar.Z);
        return elVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        el elVar = new el(null);
        Drawable drawableNewDrawable = this.a.newDrawable(resources);
        elVar.U = drawableNewDrawable;
        drawableNewDrawable.setCallback(elVar.Z);
        return elVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        el elVar = new el(null);
        Drawable drawableNewDrawable = this.a.newDrawable(resources, theme);
        elVar.U = drawableNewDrawable;
        drawableNewDrawable.setCallback(elVar.Z);
        return elVar;
    }
}
