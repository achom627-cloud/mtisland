package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class by7 extends n3 implements up4 {
    public final Context W;
    public final wp4 X;
    public fw3 Y;
    public WeakReference Z;
    public final /* synthetic */ cy7 a0;

    public by7(cy7 cy7Var, Context context, fw3 fw3Var) {
        this.a0 = cy7Var;
        this.W = context;
        this.Y = fw3Var;
        wp4 wp4Var = new wp4(context);
        wp4Var.l = 1;
        this.X = wp4Var;
        wp4Var.e = this;
    }

    @Override // defpackage.n3
    public final void a() {
        cy7 cy7Var = this.a0;
        if (cy7Var.i != this) {
            return;
        }
        if (cy7Var.p) {
            cy7Var.j = this;
            cy7Var.k = this.Y;
        } else {
            this.Y.v(this);
        }
        this.Y = null;
        cy7Var.a(false);
        ActionBarContextView actionBarContextView = cy7Var.f;
        if (actionBarContextView.h0 == null) {
            actionBarContextView.e();
        }
        cy7Var.c.setHideOnContentScrollEnabled(cy7Var.u);
        cy7Var.i = null;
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
        return this.X;
    }

    @Override // defpackage.n3
    public final MenuInflater d() {
        return new f47(this.W);
    }

    @Override // defpackage.n3
    public final CharSequence e() {
        return this.a0.f.getSubtitle();
    }

    @Override // defpackage.up4
    public final boolean f(wp4 wp4Var, MenuItem menuItem) {
        fw3 fw3Var = this.Y;
        if (fw3Var != null) {
            return ((gh5) fw3Var.V).E(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.n3
    public final CharSequence g() {
        return this.a0.f.getTitle();
    }

    @Override // defpackage.n3
    public final void h() {
        if (this.a0.i != this) {
            return;
        }
        wp4 wp4Var = this.X;
        wp4Var.w();
        try {
            this.Y.w(this, wp4Var);
        } finally {
            wp4Var.v();
        }
    }

    @Override // defpackage.n3
    public final boolean i() {
        return this.a0.f.p0;
    }

    @Override // defpackage.up4
    public final void j(wp4 wp4Var) {
        if (this.Y == null) {
            return;
        }
        h();
        j3 j3Var = this.a0.f.a0;
        if (j3Var != null) {
            j3Var.l();
        }
    }

    @Override // defpackage.n3
    public final void k(View view) {
        this.a0.f.setCustomView(view);
        this.Z = new WeakReference(view);
    }

    @Override // defpackage.n3
    public final void l(int i) {
        m(this.a0.a.getResources().getString(i));
    }

    @Override // defpackage.n3
    public final void m(CharSequence charSequence) {
        this.a0.f.setSubtitle(charSequence);
    }

    @Override // defpackage.n3
    public final void n(int i) {
        o(this.a0.a.getResources().getString(i));
    }

    @Override // defpackage.n3
    public final void o(CharSequence charSequence) {
        this.a0.f.setTitle(charSequence);
    }

    @Override // defpackage.n3
    public final void p(boolean z) {
        this.V = z;
        this.a0.f.setTitleOptional(z);
    }
}
