package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h76 extends ViewGroup {
    public final int U;
    public final ArrayList V;
    public final ArrayList W;
    public final e26 a0;
    public int b0;

    public h76(Context context) {
        super(context);
        this.U = 5;
        ArrayList arrayList = new ArrayList();
        this.V = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.W = arrayList2;
        this.a0 = new e26(1);
        setClipChildren(false);
        i76 i76Var = new i76(context);
        addView(i76Var);
        arrayList.add(i76Var);
        arrayList2.add(i76Var);
        this.b0 = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
