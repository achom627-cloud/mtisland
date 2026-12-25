package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.google.android.material.focus.FocusRingDrawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class im4 extends ArrayAdapter {
    public ColorStateList a;
    public ColorStateList b;
    public final /* synthetic */ jm4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im4(jm4 jm4Var, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.c = jm4Var;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        jm4 jm4Var = this.c;
        ColorStateList colorStateList2 = jm4Var.i0;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.b = colorStateList;
        if (jm4Var.h0 != 0 && jm4Var.i0 != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{ng1.g(jm4Var.i0.getColorForState(iArr3, 0), jm4Var.h0), ng1.g(jm4Var.i0.getColorForState(iArr2, 0), jm4Var.h0), jm4Var.h0});
        }
        this.a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            jm4 jm4Var = this.c;
            Drawable drawable = null;
            FocusRingDrawable focusRingDrawable = null;
            drawable = null;
            if (jm4Var.getText().toString().contentEquals(textView.getText()) && jm4Var.h0 != 0) {
                Drawable colorDrawable = new ColorDrawable(jm4Var.h0);
                if (this.b != null) {
                    colorDrawable.setTintList(this.a);
                    RippleDrawable rippleDrawable = new RippleDrawable(this.b, colorDrawable, null);
                    Context context = getContext();
                    ColorDrawable colorDrawable2 = FocusRingDrawable.j0;
                    if (g58.d(context.getTheme(), com.pryshedko.mtisland.R.attr.focusRingsEnabled, false)) {
                        FocusRingDrawable focusRingDrawable2 = new FocusRingDrawable(context, FocusRingDrawable.j0);
                        rippleDrawable.addLayer(focusRingDrawable2);
                        focusRingDrawable2.setCallback(rippleDrawable);
                        focusRingDrawable = focusRingDrawable2;
                    }
                    if (focusRingDrawable != null) {
                        focusRingDrawable.i0.x = jm4Var.d0;
                    }
                    drawable = rippleDrawable;
                } else {
                    drawable = colorDrawable;
                }
            }
            textView.setBackground(drawable);
        }
        return view2;
    }
}
