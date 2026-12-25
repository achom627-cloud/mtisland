package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ie4 implements yr6 {
    public final Context U;
    public ListAdapter V;
    public dk2 W;
    public int Z;
    public int a0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public fe4 h0;
    public View i0;
    public AdapterView.OnItemClickListener j0;
    public AdapterView.OnItemSelectedListener k0;
    public final Handler p0;
    public Rect r0;
    public boolean s0;
    public final fp t0;
    public final int X = -2;
    public int Y = -2;
    public final int b0 = 1002;
    public int f0 = 0;
    public final int g0 = Integer.MAX_VALUE;
    public final ee4 l0 = new ee4(this, 1);
    public final he4 m0 = new he4(this);
    public final ge4 n0 = new ge4(this);
    public final ee4 o0 = new ee4(this, 0);
    public final Rect q0 = new Rect();

    public ie4(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.U = context;
        this.p0 = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iz5.o, i, 0);
        this.Z = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.a0 = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.c0 = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        fp fpVar = new fp(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iz5.s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            fpVar.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        fpVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : a3a.d(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.t0 = fpVar;
        fpVar.setInputMethodMode(1);
    }

    @Override // defpackage.yr6
    public final boolean a() {
        return this.t0.isShowing();
    }

    public final int b() {
        return this.Z;
    }

    @Override // defpackage.yr6
    public final void c() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        dk2 dk2Var;
        dk2 dk2Var2 = this.W;
        Context context = this.U;
        fp fpVar = this.t0;
        if (dk2Var2 == null) {
            dk2 dk2VarQ = q(context, !this.s0);
            this.W = dk2VarQ;
            dk2VarQ.setAdapter(this.V);
            this.W.setOnItemClickListener(this.j0);
            this.W.setFocusable(true);
            this.W.setFocusableInTouchMode(true);
            this.W.setOnItemSelectedListener(new be4(this));
            this.W.setOnScrollListener(this.n0);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.k0;
            if (onItemSelectedListener != null) {
                this.W.setOnItemSelectedListener(onItemSelectedListener);
            }
            fpVar.setContentView(this.W);
        }
        Drawable background = fpVar.getBackground();
        Rect rect = this.q0;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.c0) {
                this.a0 = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = ce4.a(fpVar, this.i0, this.a0, fpVar.getInputMethodMode() == 2);
        int i3 = this.X;
        if (i3 == -1) {
            paddingBottom = iA + i;
        } else {
            int i4 = this.Y;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.W.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.W.getPaddingBottom() + this.W.getPaddingTop() + i : 0);
        }
        boolean z = fpVar.getInputMethodMode() == 2;
        fpVar.setWindowLayoutType(this.b0);
        if (fpVar.isShowing()) {
            if (this.i0.isAttachedToWindow()) {
                int width = this.Y;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.i0.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i5 = this.Y;
                    if (z) {
                        fpVar.setWidth(i5 == -1 ? -1 : 0);
                        fpVar.setHeight(0);
                    } else {
                        fpVar.setWidth(i5 == -1 ? -1 : 0);
                        fpVar.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                fpVar.setOutsideTouchable(true);
                int i6 = width;
                View view = this.i0;
                int i7 = this.Z;
                int i8 = this.a0;
                int i9 = i6 < 0 ? -1 : i6;
                if (i3 < 0) {
                    i3 = -1;
                }
                fpVar.update(view, i7, i8, i9, i3);
                return;
            }
            return;
        }
        int width2 = this.Y;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.i0.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        fpVar.setWidth(width2);
        fpVar.setHeight(i3);
        de4.b(fpVar, true);
        fpVar.setOutsideTouchable(true);
        fpVar.setTouchInterceptor(this.m0);
        if (this.e0) {
            fpVar.setOverlapAnchor(this.d0);
        }
        de4.a(fpVar, this.r0);
        fpVar.showAsDropDown(this.i0, this.Z, this.a0, this.f0);
        this.W.setSelection(-1);
        if ((!this.s0 || this.W.isInTouchMode()) && (dk2Var = this.W) != null) {
            dk2Var.setListSelectionHidden(true);
            dk2Var.requestLayout();
        }
        if (this.s0) {
            return;
        }
        this.p0.post(this.o0);
    }

    public final Drawable d() {
        return this.t0.getBackground();
    }

    @Override // defpackage.yr6
    public final void dismiss() {
        fp fpVar = this.t0;
        fpVar.dismiss();
        fpVar.setContentView(null);
        this.W = null;
        this.p0.removeCallbacks(this.l0);
    }

    public final void g(Drawable drawable) {
        this.t0.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.yr6
    public final dk2 h() {
        return this.W;
    }

    public final void j(int i) {
        this.a0 = i;
        this.c0 = true;
    }

    public final void l(int i) {
        this.Z = i;
    }

    public final int n() {
        if (this.c0) {
            return this.a0;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        fe4 fe4Var = this.h0;
        if (fe4Var == null) {
            this.h0 = new fe4(this);
        } else {
            ListAdapter listAdapter2 = this.V;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(fe4Var);
            }
        }
        this.V = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.h0);
        }
        dk2 dk2Var = this.W;
        if (dk2Var != null) {
            dk2Var.setAdapter(this.V);
        }
    }

    public dk2 q(Context context, boolean z) {
        return new dk2(context, z);
    }

    public final void r(int i) {
        Drawable background = this.t0.getBackground();
        if (background == null) {
            this.Y = i;
            return;
        }
        Rect rect = this.q0;
        background.getPadding(rect);
        this.Y = rect.left + rect.right + i;
    }
}
