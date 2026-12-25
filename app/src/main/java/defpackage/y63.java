package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y63 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float U;
    public final int V;
    public final int W;
    public final View X;
    public x63 Y;
    public x63 Z;
    public boolean a0;
    public int b0;
    public final int[] c0 = new int[2];

    public y63(View view) {
        this.X = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.U = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.V = tapTimeout;
        this.W = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        x63 x63Var = this.Z;
        View view = this.X;
        if (x63Var != null) {
            view.removeCallbacks(x63Var);
        }
        x63 x63Var2 = this.Y;
        if (x63Var2 != null) {
            view.removeCallbacks(x63Var2);
        }
    }

    public abstract yr6 b();

    public abstract boolean c();

    public boolean d() {
        yr6 yr6VarB = b();
        if (yr6VarB == null || !yr6VarB.a()) {
            return true;
        }
        yr6VarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        dk2 dk2VarH;
        boolean z2 = this.a0;
        View view2 = this.X;
        if (z2) {
            yr6 yr6VarB = b();
            if (yr6VarB != null && yr6VarB.a() && (dk2VarH = yr6VarB.h()) != null && dk2VarH.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.c0;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                dk2VarH.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = dk2VarH.b(motionEventObtainNoHistory, this.b0);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z3) {
                    z = true;
                } else if (d()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (d()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.b0 = motionEvent.getPointerId(0);
                    if (this.Y == null) {
                        this.Y = new x63(this, 0);
                    }
                    view2.postDelayed(this.Y, this.V);
                    if (this.Z == null) {
                        this.Z = new x63(this, 1);
                    }
                    view2.postDelayed(this.Z, this.W);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.b0);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.U;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.a0 = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.a0 = false;
        this.b0 = -1;
        x63 x63Var = this.Y;
        if (x63Var != null) {
            this.X.removeCallbacks(x63Var);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
