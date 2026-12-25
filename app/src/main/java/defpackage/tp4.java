package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tp4 extends BaseAdapter {
    public final wp4 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public tp4(wp4 wp4Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = wp4Var;
        this.f = i;
        a();
    }

    public final void a() {
        wp4 wp4Var = this.a;
        zp4 zp4Var = wp4Var.v;
        if (zp4Var != null) {
            wp4Var.i();
            ArrayList arrayList = wp4Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((zp4) arrayList.get(i)) == zp4Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final zp4 getItem(int i) {
        ArrayList arrayListL;
        boolean z = this.d;
        wp4 wp4Var = this.a;
        if (z) {
            wp4Var.i();
            arrayListL = wp4Var.j;
        } else {
            arrayListL = wp4Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (zp4) arrayListL.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z = this.d;
        wp4 wp4Var = this.a;
        if (z) {
            wp4Var.i();
            arrayListL = wp4Var.j;
        } else {
            arrayListL = wp4Var.l();
        }
        return this.b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        nq4 nq4Var = (nq4) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        nq4Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
