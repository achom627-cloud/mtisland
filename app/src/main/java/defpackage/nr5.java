package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.pryshedko.mtisland.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nr5 extends c0 {
    public static final sn5 A0 = new sn5(9);
    public x83 g0;
    public pr5 h0;
    public String i0;
    public final View j0;
    public final boolean k0;
    public final m7a l0;
    public final WindowManager m0;
    public final WindowManager.LayoutParams n0;
    public or5 o0;
    public d64 p0;
    public final ji5 q0;
    public final ji5 r0;
    public px3 s0;
    public final mc2 t0;
    public final Rect u0;
    public final xw6 v0;
    public xm w0;
    public final ji5 x0;
    public boolean y0;
    public final int[] z0;

    public nr5(x83 x83Var, pr5 pr5Var, String str, View view, dc2 dc2Var, or5 or5Var, UUID uuid, boolean z) {
        m7a m7aVar = new m7a(20);
        super(view.getContext());
        this.g0 = x83Var;
        this.h0 = pr5Var;
        this.i0 = str;
        this.j0 = view;
        this.k0 = z;
        this.l0 = m7aVar;
        Object systemService = view.getContext().getSystemService("window");
        systemService.getClass();
        this.m0 = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        pr5 pr5Var2 = this.h0;
        boolean zB = pg.b(view);
        boolean z2 = pr5Var2.b;
        int i = pr5Var2.a;
        if (z2 && zB) {
            i |= 8192;
        } else if (z2 && !zB) {
            i &= -8193;
        }
        layoutParams.flags = i;
        layoutParams.type = this.h0.f;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.n0 = layoutParams;
        this.o0 = or5Var;
        this.p0 = d64.U;
        this.q0 = a5a.k(null);
        this.r0 = a5a.k(null);
        this.t0 = a5a.e(new fa5(6, this));
        this.u0 = new Rect();
        this.v0 = new xw6(new ig(this, 2));
        setId(android.R.id.content);
        setTag(R.id.view_tree_lifecycle_owner, b19.b(view));
        setTag(R.id.view_tree_view_model_store_owner, g19.a(view));
        setTag(R.id.view_tree_saved_state_registry_owner, d19.f(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(dc2Var.C(8.0f));
        setOutlineProvider(new ce2(2));
        this.x0 = a5a.k(jq7.b);
        this.z0 = new int[2];
    }

    private final n93 getContent() {
        return (n93) this.x0.getValue();
    }

    private final px3 getDisplayBounds() {
        int i = this.h0.a & 512;
        View view = this.j0;
        Rect rect = this.u0;
        m7a m7aVar = this.l0;
        if (i == 0) {
            m7aVar.getClass();
            view.getWindowVisibleDisplayFrame(rect);
        } else {
            m7aVar.getClass();
            Object systemService = view.getContext().getSystemService("window");
            systemService.getClass();
            rect.set(((WindowManager) systemService).getCurrentWindowMetrics().getBounds());
        }
        return new px3(rect.left, rect.top, rect.right, rect.bottom);
    }

    private final c64 getParentLayoutCoordinates() {
        return (c64) this.r0.getValue();
    }

    public static boolean m(nr5 nr5Var) {
        c64 parentLayoutCoordinates = nr5Var.getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null || !parentLayoutCoordinates.F()) {
            parentLayoutCoordinates = null;
        }
        return (parentLayoutCoordinates == null || nr5Var.m12getPopupContentSizebOM6tXw() == null) ? false : true;
    }

    private final void setContent(n93 n93Var) {
        this.x0.setValue(n93Var);
    }

    private final void setParentLayoutCoordinates(c64 c64Var) {
        this.r0.setValue(c64Var);
    }

    @Override // defpackage.c0
    public final void a(int i, ra3 ra3Var) {
        ra3Var.c0(-857613600);
        int i2 = (ra3Var.h(this) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            getContent().k(ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new aw4(this, i, 7);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.h0.c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                x83 x83Var = this.g0;
                if (x83Var != null) {
                    x83Var.c();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.t0.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui() {
        return this.n0;
    }

    public final d64 getParentLayoutDirection() {
        return this.p0;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final tx3 m12getPopupContentSizebOM6tXw() {
        return (tx3) this.q0.getValue();
    }

    public final or5 getPositionProvider() {
        return this.o0;
    }

    @Override // defpackage.c0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.y0;
    }

    public final String getTestTag() {
        return this.i0;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // defpackage.c0
    public final void h(boolean z, int i, int i2, int i3, int i4) {
        super.h(z, i, i2, i3, i4);
        this.h0.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.n0;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.l0.getClass();
        this.m0.updateViewLayout(this, layoutParams);
    }

    @Override // defpackage.c0
    public final void i(int i, int i2) {
        this.h0.getClass();
        px3 displayBounds = getDisplayBounds();
        super.i(View.MeasureSpec.makeMeasureSpec(displayBounds.c - displayBounds.a, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayBounds.d - displayBounds.b, Integer.MIN_VALUE));
    }

    public final void n(dl1 dl1Var, n93 n93Var) {
        setParentCompositionContext(dl1Var);
        setContent(n93Var);
        this.y0 = true;
    }

    public final void o(x83 x83Var, pr5 pr5Var, String str, d64 d64Var) {
        int i;
        this.g0 = x83Var;
        this.i0 = str;
        if (!oz3.d(this.h0, pr5Var)) {
            pr5Var.getClass();
            this.h0 = pr5Var;
            boolean zB = pg.b(this.j0);
            boolean z = pr5Var.b;
            int i2 = pr5Var.a;
            if (z && zB) {
                i2 |= 8192;
            } else if (z && !zB) {
                i2 &= -8193;
            }
            WindowManager.LayoutParams layoutParams = this.n0;
            layoutParams.flags = i2;
            this.l0.getClass();
            this.m0.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = d64Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                ev2.m();
                return;
            }
        } else {
            i = 0;
        }
        super.setLayoutDirection(i);
    }

    @Override // defpackage.c0, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.v0.e();
        if (!this.h0.c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.w0 == null) {
            this.w0 = new xm(0, this.g0);
        }
        f2.h(this, this.w0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw6 xw6Var = this.v0;
        tq1 tq1Var = xw6Var.h;
        if (tq1Var != null) {
            tq1Var.h();
        }
        xw6Var.a();
        if (Build.VERSION.SDK_INT >= 33) {
            f2.i(this, this.w0);
        }
        this.w0 = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.h0.d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            x83 x83Var = this.g0;
            if (x83Var != null) {
                x83Var.c();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            x83 x83Var2 = this.g0;
            if (x83Var2 != null) {
                x83Var2.c();
            }
        }
        return true;
    }

    public final void p() {
        c64 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.F()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jS = parentLayoutCoordinates.S();
            long jC = this.k0 ? parentLayoutCoordinates.c(0L) : parentLayoutCoordinates.k(0L);
            long jRound = (((long) Math.round(Float.intBitsToFloat((int) (jC >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jC & 4294967295L)))) & 4294967295L);
            int i = (int) (jRound >> 32);
            int i2 = (int) (jRound & 4294967295L);
            px3 px3Var = new px3(i, i2, ((int) (jS >> 32)) + i, ((int) (jS & 4294967295L)) + i2);
            if (px3Var.equals(this.s0)) {
                return;
            }
            this.s0 = px3Var;
            r();
        }
    }

    public final void q(c64 c64Var) {
        setParentLayoutCoordinates(c64Var);
        p();
    }

    public final void r() {
        tx3 tx3VarM12getPopupContentSizebOM6tXw;
        final px3 px3Var = this.s0;
        if (px3Var == null || (tx3VarM12getPopupContentSizebOM6tXw = m12getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        final long j = tx3VarM12getPopupContentSizebOM6tXw.a;
        px3 displayBounds = getDisplayBounds();
        final long j2 = (((long) (displayBounds.d - displayBounds.b)) & 4294967295L) | (((long) (displayBounds.c - displayBounds.a)) << 32);
        final i26 i26Var = new i26();
        i26Var.U = 0L;
        this.v0.d(this, A0, new x83() { // from class: mr5
            @Override // defpackage.x83
            public final Object c() {
                nr5 nr5Var = this;
                i26Var.U = nr5Var.o0.b(px3Var, j2, nr5Var.p0, j);
                return mm7.a;
            }
        });
        long j3 = i26Var.U;
        WindowManager.LayoutParams layoutParams = this.n0;
        layoutParams.x = (int) (j3 >> 32);
        layoutParams.y = (int) (j3 & 4294967295L);
        boolean z = this.h0.e;
        m7a m7aVar = this.l0;
        if (z) {
            m7aVar.getClass();
            setSystemGestureExclusionRects(qz8.m(new Rect(0, 0, (int) (j2 >> 32), (int) (j2 & 4294967295L))));
        }
        m7aVar.getClass();
        this.m0.updateViewLayout(this, layoutParams);
    }

    public final void setParentLayoutDirection(d64 d64Var) {
        this.p0 = d64Var;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m13setPopupContentSizefhxjrPA(tx3 tx3Var) {
        this.q0.setValue(tx3Var);
    }

    public final void setPositionProvider(or5 or5Var) {
        this.o0 = or5Var;
    }

    public final void setTestTag(String str) {
        this.i0 = str;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    public c0 getSubCompositionView() {
        return this;
    }
}
