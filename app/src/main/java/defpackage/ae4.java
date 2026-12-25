package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ae4 implements mq4, AdapterView.OnItemClickListener {
    public Context U;
    public LayoutInflater V;
    public wp4 W;
    public ExpandedMenuView X;
    public lq4 Y;
    public zd4 Z;

    public ae4(ContextWrapper contextWrapper) {
        this.U = contextWrapper;
        this.V = LayoutInflater.from(contextWrapper);
    }

    @Override // defpackage.mq4
    public final boolean b(zp4 zp4Var) {
        return false;
    }

    @Override // defpackage.mq4
    public final void d(lq4 lq4Var) {
        throw null;
    }

    @Override // defpackage.mq4
    public final boolean e(zp4 zp4Var) {
        return false;
    }

    @Override // defpackage.mq4
    public final void f() {
        zd4 zd4Var = this.Z;
        if (zd4Var != null) {
            zd4Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.mq4
    public final void g(wp4 wp4Var, boolean z) {
        lq4 lq4Var = this.Y;
        if (lq4Var != null) {
            lq4Var.g(wp4Var, z);
        }
    }

    @Override // defpackage.mq4
    public final void i(Context context, wp4 wp4Var) {
        if (this.U != null) {
            this.U = context;
            if (this.V == null) {
                this.V = LayoutInflater.from(context);
            }
        }
        this.W = wp4Var;
        zd4 zd4Var = this.Z;
        if (zd4Var != null) {
            zd4Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.mq4
    public final boolean j(j37 j37Var) {
        boolean zHasVisibleItems = j37Var.hasVisibleItems();
        Context context = j37Var.a;
        if (!zHasVisibleItems) {
            return false;
        }
        xp4 xp4Var = new xp4();
        xp4Var.U = j37Var;
        ts8 ts8Var = new ts8(context);
        y8 y8Var = (y8) ts8Var.c;
        ae4 ae4Var = new ae4(y8Var.a);
        xp4Var.W = ae4Var;
        ae4Var.Y = xp4Var;
        j37Var.b(ae4Var, context);
        ae4 ae4Var2 = xp4Var.W;
        if (ae4Var2.Z == null) {
            ae4Var2.Z = new zd4(ae4Var2);
        }
        y8Var.g = ae4Var2.Z;
        y8Var.h = xp4Var;
        View view = j37Var.o;
        if (view != null) {
            y8Var.e = view;
        } else {
            y8Var.c = j37Var.n;
            y8Var.d = j37Var.m;
        }
        y8Var.f = xp4Var;
        c9 c9VarD = ts8Var.d();
        xp4Var.V = c9VarD;
        c9VarD.setOnDismissListener(xp4Var);
        WindowManager.LayoutParams attributes = xp4Var.V.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        xp4Var.V.show();
        lq4 lq4Var = this.Y;
        if (lq4Var == null) {
            return true;
        }
        lq4Var.C(j37Var);
        return true;
    }

    @Override // defpackage.mq4
    public final boolean k() {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.W.q(this.Z.getItem(i), this, 0);
    }
}
