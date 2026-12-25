package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zd4 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ ae4 b;

    public zd4(ae4 ae4Var) {
        this.b = ae4Var;
        a();
    }

    public final void a() {
        wp4 wp4Var = this.b.W;
        zp4 zp4Var = wp4Var.v;
        if (zp4Var != null) {
            wp4Var.i();
            ArrayList arrayList = wp4Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((zp4) arrayList.get(i)) == zp4Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final zp4 getItem(int i) {
        ae4 ae4Var = this.b;
        wp4 wp4Var = ae4Var.W;
        wp4Var.i();
        ArrayList arrayList = wp4Var.j;
        ae4Var.getClass();
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (zp4) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ae4 ae4Var = this.b;
        wp4 wp4Var = ae4Var.W;
        wp4Var.i();
        int size = wp4Var.j.size();
        ae4Var.getClass();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.V.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((nq4) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
