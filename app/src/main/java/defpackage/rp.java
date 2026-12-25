package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rp extends ie4 implements tp {
    public CharSequence u0;
    public op v0;
    public final Rect w0;
    public int x0;
    public final /* synthetic */ up y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp(up upVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.y0 = upVar;
        this.w0 = new Rect();
        this.i0 = upVar;
        this.s0 = true;
        this.t0.setFocusable(true);
        this.j0 = new pp(0, this);
    }

    @Override // defpackage.tp
    public final void f(CharSequence charSequence) {
        this.u0 = charSequence;
    }

    @Override // defpackage.tp
    public final void k(int i) {
        this.x0 = i;
    }

    @Override // defpackage.tp
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        fp fpVar = this.t0;
        boolean zIsShowing = fpVar.isShowing();
        s();
        fpVar.setInputMethodMode(2);
        c();
        dk2 dk2Var = this.W;
        dk2Var.setChoiceMode(1);
        dk2Var.setTextDirection(i);
        dk2Var.setTextAlignment(i2);
        up upVar = this.y0;
        int selectedItemPosition = upVar.getSelectedItemPosition();
        dk2 dk2Var2 = this.W;
        if (fpVar.isShowing() && dk2Var2 != null) {
            dk2Var2.setListSelectionHidden(false);
            dk2Var2.setSelection(selectedItemPosition);
            if (dk2Var2.getChoiceMode() != 0) {
                dk2Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = upVar.getViewTreeObserver()) == null) {
            return;
        }
        lp lpVar = new lp(1, this);
        viewTreeObserver.addOnGlobalLayoutListener(lpVar);
        fpVar.setOnDismissListener(new qp(this, lpVar));
    }

    @Override // defpackage.tp
    public final CharSequence o() {
        return this.u0;
    }

    @Override // defpackage.ie4, defpackage.tp
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.v0 = (op) listAdapter;
    }

    public final void s() {
        int i;
        fp fpVar = this.t0;
        Drawable background = fpVar.getBackground();
        up upVar = this.y0;
        Rect rect = upVar.e0;
        if (background != null) {
            background.getPadding(rect);
            i = upVar.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = upVar.getPaddingLeft();
        int paddingRight = upVar.getPaddingRight();
        int width = upVar.getWidth();
        int i2 = upVar.d0;
        if (i2 == -2) {
            int iA = upVar.a(this.v0, fpVar.getBackground());
            int i3 = (upVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.Z = upVar.getLayoutDirection() == 1 ? (((width - paddingRight) - this.Y) - this.x0) + i : paddingLeft + this.x0 + i;
    }
}
