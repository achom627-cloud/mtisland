package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cz6 extends n3 implements up4 {
    public Context W;
    public ActionBarContextView X;
    public fw3 Y;
    public WeakReference Z;
    public boolean a0;
    public wp4 b0;

    @Override // defpackage.n3
    public final void a() {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        this.Y.v(this);
    }

    @Override // defpackage.n3
    public final View b() {
        WeakReference weakReference = this.Z;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.n3
    public final wp4 c() {
        return this.b0;
    }

    @Override // defpackage.n3
    public final MenuInflater d() {
        return new f47(this.X.getContext());
    }

    @Override // defpackage.n3
    public final CharSequence e() {
        return this.X.getSubtitle();
    }

    @Override // defpackage.up4
    public final boolean f(wp4 wp4Var, MenuItem menuItem) {
        return ((gh5) this.Y.V).E(this, menuItem);
    }

    @Override // defpackage.n3
    public final CharSequence g() {
        return this.X.getTitle();
    }

    @Override // defpackage.n3
    public final void h() {
        this.Y.w(this, this.b0);
    }

    @Override // defpackage.n3
    public final boolean i() {
        return this.X.p0;
    }

    @Override // defpackage.up4
    public final void j(wp4 wp4Var) {
        h();
        j3 j3Var = this.X.a0;
        if (j3Var != null) {
            j3Var.l();
        }
    }

    @Override // defpackage.n3
    public final void k(View view) {
        this.X.setCustomView(view);
        this.Z = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.n3
    public final void l(int i) {
        m(this.W.getString(i));
    }

    @Override // defpackage.n3
    public final void m(CharSequence charSequence) {
        this.X.setSubtitle(charSequence);
    }

    @Override // defpackage.n3
    public final void n(int i) {
        o(this.W.getString(i));
    }

    @Override // defpackage.n3
    public final void o(CharSequence charSequence) {
        this.X.setTitle(charSequence);
    }

    @Override // defpackage.n3
    public final void p(boolean z) {
        this.V = z;
        this.X.setTitleOptional(z);
    }
}
