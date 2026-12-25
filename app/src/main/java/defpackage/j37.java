package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j37 extends wp4 implements SubMenu {
    public final zp4 A;
    public final wp4 z;

    public j37(Context context, wp4 wp4Var, zp4 zp4Var) {
        super(context);
        this.z = wp4Var;
        this.A = zp4Var;
    }

    @Override // defpackage.wp4
    public final boolean d(zp4 zp4Var) {
        return this.z.d(zp4Var);
    }

    @Override // defpackage.wp4
    public final boolean e(wp4 wp4Var, MenuItem menuItem) {
        return super.e(wp4Var, menuItem) || this.z.e(wp4Var, menuItem);
    }

    @Override // defpackage.wp4
    public final boolean f(zp4 zp4Var) {
        return this.z.f(zp4Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.wp4
    public final String j() {
        zp4 zp4Var = this.A;
        int i = zp4Var != null ? zp4Var.a : 0;
        if (i == 0) {
            return null;
        }
        return kq5.n("android:menu:actionviewstates:", i);
    }

    @Override // defpackage.wp4
    public final wp4 k() {
        return this.z.k();
    }

    @Override // defpackage.wp4
    public final boolean m() {
        return this.z.m();
    }

    @Override // defpackage.wp4
    public final boolean n() {
        return this.z.n();
    }

    @Override // defpackage.wp4
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.wp4, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.wp4, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
