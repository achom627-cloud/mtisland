package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qw3 extends ku4 implements oi7 {
    public fy7 i0;
    public fy7 j0;

    public qw3() {
        f03 f03Var = tv9.a;
        this.i0 = f03Var;
        this.j0 = f03Var;
    }

    @Override // defpackage.ku4
    public void P0() {
        i18.f(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new pw3(this, 1));
        Y0();
    }

    @Override // defpackage.ku4
    public void Q0() {
        this.j0 = this.i0;
        i18.h(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new pw3(this, 0));
    }

    @Override // defpackage.ku4
    public final void R0() {
        this.i0 = tv9.a;
    }

    public abstract fy7 X0(fy7 fy7Var);

    public void Y0() {
        this.j0 = X0(this.i0);
        i18.h(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new pw3(this, 0));
    }

    @Override // defpackage.oi7
    public final Object t() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }
}
