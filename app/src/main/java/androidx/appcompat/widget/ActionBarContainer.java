package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.pryshedko.mtisland.R;
import defpackage.iz5;
import defpackage.w2;
import defpackage.xf6;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {
    public boolean U;
    public View V;
    public View W;
    public Drawable a0;
    public Drawable b0;
    public Drawable c0;
    public final boolean d0;
    public boolean e0;
    public final int f0;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z = false;
        setBackground(new w2(0, this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iz5.a);
        this.a0 = typedArrayObtainStyledAttributes.getDrawable(0);
        this.b0 = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.d0 = true;
            this.c0 = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.d0 ? !(this.a0 != null || this.b0 != null) : this.c0 == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.a0;
        if (drawable != null && drawable.isStateful()) {
            this.a0.setState(getDrawableState());
        }
        Drawable drawable2 = this.b0;
        if (drawable2 != null && drawable2.isStateful()) {
            this.b0.setState(getDrawableState());
        }
        Drawable drawable3 = this.c0;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.c0.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.a0;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.b0;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.c0;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.V = findViewById(R.id.action_bar);
        this.W = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.U || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (this.d0) {
            Drawable drawable = this.c0;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.a0 == null) {
                z2 = false;
            } else if (this.V.getVisibility() == 0) {
                this.a0.setBounds(this.V.getLeft(), this.V.getTop(), this.V.getRight(), this.V.getBottom());
            } else {
                View view = this.W;
                if (view == null || view.getVisibility() != 0) {
                    this.a0.setBounds(0, 0, 0, 0);
                } else {
                    this.a0.setBounds(this.W.getLeft(), this.W.getTop(), this.W.getRight(), this.W.getBottom());
                }
            }
            this.e0 = false;
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.V == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.f0) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.V == null) {
            return;
        }
        View.MeasureSpec.getMode(i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.a0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.a0);
        }
        this.a0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.V;
            if (view != null) {
                this.a0.setBounds(view.getLeft(), this.V.getTop(), this.V.getRight(), this.V.getBottom());
            }
        }
        boolean z = false;
        if (!this.d0 ? !(this.a0 != null || this.b0 != null) : this.c0 == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.c0;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.c0);
        }
        this.c0 = drawable;
        boolean z = this.d0;
        boolean z2 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z && (drawable2 = this.c0) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z ? !(this.a0 != null || this.b0 != null) : this.c0 == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.b0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.b0);
        }
        this.b0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.e0 && this.b0 != null) {
                throw null;
            }
        }
        boolean z = false;
        if (!this.d0 ? !(this.a0 != null || this.b0 != null) : this.c0 == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z) {
        this.U = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.a0;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.b0;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.c0;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.a0;
        boolean z = this.d0;
        if (drawable == drawable2 && !z) {
            return true;
        }
        if (drawable == this.b0 && this.e0) {
            return true;
        }
        return (drawable == this.c0 && z) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public void setTabContainer(xf6 xf6Var) {
    }
}
