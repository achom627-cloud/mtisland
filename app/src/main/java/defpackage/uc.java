package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.TranslationRequestValue;
import android.view.translation.ViewTranslationRequest;
import com.pryshedko.mtisland.R;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uc extends ViewGroup implements of5, g86, r92, zd5, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, j43 {
    public static Class B1;
    public static Method C1;
    public static final yx4 D1 = new yx4();
    public static w8 E1;
    public static Method F1;
    public boolean A0;
    public final qc A1;
    public final bv4 B0;
    public final jh C0;
    public final ji5 D0;
    public final mc2 E0;
    public final pb F0;
    public final qb G0;
    public boolean H0;
    public final qf5 I0;
    public wi J0;
    public in1 K0;
    public boolean L0;
    public final pn4 M0;
    public long N0;
    public final int[] O0;
    public final float[] P0;
    public final Matrix Q0;
    public final float[] R0;
    public final float[] S0;
    public long T0;
    public final ji5 U;
    public boolean U0;
    public long V;
    public long V0;
    public final boolean W;
    public z83 W0;
    public ic7 X0;
    public fc7 Y0;
    public final AtomicReference Z0;
    public vu3 a0;
    public sb2 a1;
    public kc4 b0;
    public final oy4 b1;
    public lc4 c0;
    public final ji5 c1;
    public nf2 d0;
    public jw3 d1;
    public p66 e0;
    public final mu4 e1;
    public final rs f0;
    public vh f1;
    public final lc g0;
    public MotionEvent g1;
    public final ji5 h0;
    public long h1;
    public final View i0;
    public final e26 i1;
    public final n43 j0;
    public final yx4 j1;
    public xq1 k0;
    public float k1;
    public final ee l0;
    public float l1;
    public final ji5 m0;
    public float m1;
    public final mc2 n0;
    public float n1;
    public final rw3 o0;
    public final rc o1;
    public final u64 p0;
    public final lc p1;
    public final lx4 q0;
    public boolean q1;
    public final z16 r0;
    public n93 r1;
    public final vk6 s0;
    public final gv3 s1;
    public final bd t0;
    public final gc t1;
    public md u0;
    public final gc u1;
    public final we v0;
    public boolean v1;
    public final sx w0;
    public boolean w1;
    public final yx4 x0;
    public boolean x1;
    public yx4 y0;
    public final o83 y1;
    public boolean z0;
    public View z1;

    public uc(Context context, uk1 uk1Var) {
        super(context);
        this.U = a5a.k(uk1Var);
        this.V = 9205357640488583168L;
        int i = 1;
        this.W = true;
        this.e0 = z09.X;
        this.f0 = new rs();
        int i2 = 0;
        this.g0 = new lc(this, i2);
        this.h0 = new ji5(e2a.a(context), hu4.a0);
        this.j0 = new n43(this, this);
        this.k0 = uk1Var.c().j();
        this.l0 = new ee();
        this.m0 = a5a.k(Boolean.FALSE);
        int i3 = 2;
        this.n0 = a5a.e(new gc(this, i3));
        this.o0 = new rw3();
        u64 u64Var = new u64(3);
        u64Var.d0(h86.c);
        u64Var.a0(getDensity());
        u64Var.f0(getViewConfiguration());
        u64Var.e0(new sc(this).c(((n43) getFocusOwner()).e).c(m20getDragAndDropManager().c));
        this.p0 = u64Var;
        lx4 lx4Var = kx3.a;
        this.q0 = new lx4();
        this.r0 = new z16(getLayoutNodes(), this);
        this.s0 = new vk6(getRoot(), new or2(), getLayoutNodes());
        bd bdVar = new bd(this);
        this.t0 = bdVar;
        this.u0 = new md(this, new pc(0, this, hd.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, 0, 0));
        this.v0 = new we(this);
        this.w0 = new sx();
        this.x0 = new yx4();
        this.B0 = new bv4();
        u64 root = getRoot();
        jh jhVar = new jh();
        jhVar.b = root;
        jhVar.c = new gk3((bw3) root.z0.d);
        jhVar.d = new o83(18);
        jhVar.e = new jk3();
        this.C0 = jhVar;
        this.D0 = a5a.k(new Configuration(context.getResources().getConfiguration()));
        this.E0 = a5a.e(new gc(this, 3));
        this.F0 = new pb(this, getAutofillTree());
        this.G0 = new qb(new ds1(context), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.I0 = new qf5(new fc(this, i));
        this.M0 = new pn4(getRoot());
        this.N0 = 9223372034707292159L;
        this.O0 = new int[]{0, 0};
        this.P0 = mn4.a();
        this.Q0 = new Matrix();
        this.R0 = mn4.a();
        this.S0 = mn4.a();
        this.T0 = -1L;
        this.V0 = 9187343241974906880L;
        d64 d64Var = null;
        this.Z0 = new AtomicReference(null);
        this.b1 = uk1Var.p;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = h43.a;
        d64 d64Var2 = d64.U;
        if (layoutDirection == 0) {
            d64Var = d64Var2;
        } else if (layoutDirection == 1) {
            d64Var = d64.V;
        }
        this.c1 = a5a.k(d64Var != null ? d64Var : d64Var2);
        this.e1 = new mu4(this);
        this.i1 = new e26(18);
        this.j1 = new yx4();
        this.k1 = Float.NaN;
        this.l1 = Float.NaN;
        this.m1 = Float.NaN;
        this.n1 = Float.NaN;
        this.o1 = new rc(i2, this);
        this.p1 = new lc(this, i);
        this.r1 = new mc(this);
        fc fcVar = new fc(this, i3);
        gv3 gv3Var = new gv3();
        gv3Var.c = fcVar;
        gv3Var.b = 0;
        gv3Var.d = new GestureDetector(context, new fv3(gv3Var));
        this.s1 = gv3Var;
        this.t1 = new gc(this, 4);
        this.u1 = new gc(this, i2);
        addOnAttachStateChangeListener(this.u0);
        setWillNotDraw(false);
        setFocusable(true);
        gd.a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        vt7.b(this, bdVar);
        setOnDragListener(m20getDragAndDropManager());
        cd.a.a(this);
        if (k()) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.i0 = view;
            addView(view, -1);
        }
        this.y1 = new o83(22);
        this.A1 = new qc(this);
    }

    public static boolean b(uc ucVar, KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public static final void c(uc ucVar, int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iD;
        bd bdVar = ucVar.t0;
        if (oz3.d(str, bdVar.x0)) {
            int iD2 = bdVar.v0.d(i);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        if (!oz3.d(str, bdVar.y0) || (iD = bdVar.w0.d(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iD);
    }

    public static void d(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof uc) {
                ((uc) childAt).u();
            } else if (childAt instanceof ViewGroup) {
                d((ViewGroup) childAt);
            }
        }
    }

    public static long e(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j = size;
        return j | (j << 32);
    }

    private final dm0 getCanvasHolder() {
        return getComposeViewContext().u;
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.n0.getValue()).booleanValue();
    }

    private final ic7 getLegacyTextInputServiceAndroid() {
        ic7 ic7Var = this.X0;
        if (ic7Var != null) {
            return ic7Var;
        }
        ic7 ic7Var2 = new ic7(getView(), this, new ic(0, this));
        this.X0 = ic7Var2;
        return ic7Var2;
    }

    private final uk1 get_composeViewContext() {
        return (uk1) this.U.getValue();
    }

    public static void i(u64 u64Var) {
        u64Var.E();
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            i((u64) objArr[i2]);
        }
    }

    public static boolean k() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public static boolean l(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || !cv4.a.a(motionEvent, i);
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private final void setAttached(boolean z) {
        this.m0.setValue(Boolean.valueOf(z));
    }

    private void setDensity(dc2 dc2Var) {
        this.h0.setValue(dc2Var);
    }

    private void setLayoutDirection(d64 d64Var) {
        this.c1.setValue(d64Var);
    }

    private final void set_composeViewContext(uk1 uk1Var) {
        this.U.setValue(uk1Var);
    }

    public final void A() {
        if (this.U0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.T0) {
            this.T0 = jCurrentAnimationTimeMillis;
            ad0 ad0Var = ad0.a;
            Matrix matrix = this.Q0;
            float[] fArr = this.R0;
            int[] iArr = this.O0;
            ad0Var.a(this, fArr, matrix, iArr);
            p6a.b(fArr, this.S0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.V0 = (((long) Float.floatToRawIntBits(f - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f2 - iArr[1])) & 4294967295L);
        }
    }

    public final void B(MotionEvent motionEvent) {
        this.T0 = AnimationUtils.currentAnimationTimeMillis();
        Matrix matrix = this.Q0;
        int[] iArr = this.O0;
        ad0 ad0Var = ad0.a;
        float[] fArr = this.R0;
        ad0Var.a(this, fArr, matrix, iArr);
        p6a.b(fArr, this.S0);
        float x = motionEvent.getX();
        long jB = mn4.b((((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L) | (Float.floatToRawIntBits(x) << 32), fArr);
        this.V0 = (((long) Float.floatToRawIntBits(motionEvent.getRawX() - Float.intBitsToFloat((int) (jB >> 32)))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY() - Float.intBitsToFloat((int) (jB & 4294967295L)))) & 4294967295L);
    }

    public final boolean C() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void D(x83 x83Var) {
        rs rsVar = this.f0;
        boolean zIsEmpty = rsVar.isEmpty();
        rsVar.addLast(x83Var);
        if (zIsEmpty) {
            Handler handler = getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(this.g0);
            } else {
                ev2.o("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    public final void E(u64 u64Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (u64Var != null) {
            while (u64Var != null && u64Var.r() == s64.U) {
                if (!this.L0) {
                    u64 u64VarU = u64Var.u();
                    if (u64VarU == null) {
                        break;
                    }
                    long j = ((bw3) u64VarU.z0.d).X;
                    if (in1.f(j) && in1.e(j)) {
                        break;
                    }
                }
                u64Var = u64Var.u();
            }
            if (u64Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long F(long j) {
        A();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.V0 >> 32));
        return mn4.b((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.V0 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), this.S0);
    }

    public final int G(MotionEvent motionEvent) {
        Object obj;
        if (this.v1) {
            this.v1 = false;
            ab4 ab4Var = getComposeViewContext().t;
            int metaState = motionEvent.getMetaState();
            ab4Var.getClass();
            ey7.a.setValue(new sq5(metaState));
        }
        bv4 bv4Var = this.B0;
        ds1 ds1VarC = bv4Var.c(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        jh jhVar = this.C0;
        if (ds1VarC == null) {
            if (!jhVar.a) {
                ((wg4) ((o83) jhVar.d).U).a();
                ((gk3) jhVar.c).c();
            }
            return 0;
        }
        List list = (List) ds1VarC.V;
        int size = list.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i = size - 1;
            obj = list.get(size);
            if (((nq5) obj).e && (actionMasked == 0 || actionMasked == 5)) {
                break;
            }
            if (i < 0) {
                obj = null;
                break;
            }
            size = i;
        }
        nq5 nq5Var = (nq5) obj;
        if (nq5Var != null) {
            this.V = nq5Var.d;
        }
        int iE = jhVar.e(ds1VarC, this, m(motionEvent));
        ds1VarC.W = null;
        if ((actionMasked != 0 && actionMasked != 5) || (iE & 1) != 0) {
            return iE;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        bv4Var.c.delete(pointerId);
        bv4Var.b.delete(pointerId);
        return iE;
    }

    public final void H(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || actionIndex > i4) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            float f = pointerCoords.x;
            long jP = p((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jP >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jP & 4294967295L));
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        ds1 ds1VarC = this.B0.c(motionEventObtain, this);
        ds1VarC.getClass();
        this.C0.e(ds1VarC, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void I(n93 n93Var, sp1 sp1Var) {
        tc tcVar;
        if (sp1Var instanceof tc) {
            tcVar = (tc) sp1Var;
            int i = tcVar.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                tcVar.Z = i - Integer.MIN_VALUE;
            } else {
                tcVar = new tc(this, sp1Var);
            }
        } else {
            tcVar = new tc(this, sp1Var);
        }
        Object obj = tcVar.X;
        int i2 = tcVar.Z;
        if (i2 == 0) {
            fy9.e(obj);
            fc fcVar = new fc(this, 0);
            tcVar.Z = 1;
            if (l69.d(new hf(fcVar, this.Z0, n93Var, (rp1) null, 23), tcVar) == hr1.U) {
                return;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            fy9.e(obj);
        }
        ev2.q();
    }

    public final void J(Configuration configuration) {
        Configuration configuration2 = getConfiguration();
        if (oz3.d(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale == configuration.fontScale && configuration2.densityDpi == configuration.densityDpi) {
            return;
        }
        setDensity(e2a.a(getContext()));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    public final void K() {
        boolean z;
        int i;
        int[] iArr = this.O0;
        getLocationOnScreen(iArr);
        long j = this.N0;
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        int i4 = iArr[0];
        if (i2 == i4 && i3 == iArr[1] && this.T0 >= 0) {
            z = false;
        } else {
            this.N0 = (4294967295L & ((long) iArr[1])) | (((long) i4) << 32);
            if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
                z = false;
            } else {
                ty4 ty4VarZ = getRoot().z();
                Object[] objArr = ty4VarZ.U;
                int i5 = ty4VarZ.W;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((u64) objArr[i6]).A0.p.M0();
                }
                z = true;
            }
        }
        A();
        View rootView = this.z1;
        if (rootView == null) {
            rootView = getRootView();
            this.z1 = rootView;
        }
        z16 rectManager = getRectManager();
        long j2 = this.N0;
        long jE = h6a.e(this.V0);
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        rectManager.getClass();
        float[] fArr = this.R0;
        if (fArr.length < 16) {
            i = 0;
        } else {
            i = ((((((((((fArr[0] == 1.0f ? 1 : 0) & (fArr[1] == 0.0f ? 1 : 0)) & (fArr[2] == 0.0f ? 1 : 0)) & (fArr[4] == 0.0f ? 1 : 0)) & (fArr[5] == 1.0f ? 1 : 0)) & (fArr[6] == 0.0f ? 1 : 0)) & (fArr[8] == 0.0f ? 1 : 0)) & (fArr[9] == 0.0f ? 1 : 0)) & (fArr[10] == 1.0f ? 1 : 0)) << 1) | ((fArr[15] == 1.0f ? 1 : 0) & (fArr[12] == 0.0f ? 1 : 0) & (fArr[13] == 0.0f ? 1 : 0) & (fArr[14] == 0.0f ? 1 : 0));
        }
        se7 se7Var = rectManager.d;
        if ((i & 2) != 0) {
            fArr = null;
        }
        rectManager.g = se7Var.b(j2, jE, fArr, width, height) || rectManager.g;
        this.M0.b(z);
        getRectManager().a();
    }

    public final void L(float f) {
        if (k()) {
            if (f > 0.0f) {
                if (Float.isNaN(this.k1) || f > this.k1) {
                    this.k1 = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.l1) || f < this.l1) {
                    this.l1 = f;
                }
            }
        }
    }

    @Override // defpackage.j43
    public final void a(b53 b53Var, b53 b53Var2) {
        gb gbVar;
        boolean z;
        gb gbVar2;
        boolean z2;
        if (b53Var != null) {
            b53 b53Var3 = b53Var;
            if (!b53Var3.U.h0) {
                vv3.b("visitAncestors called on an unattached node");
            }
            ku4 ku4Var = b53Var3.U;
            u64 u64VarH = x99.h(b53Var);
            iy4 iy4Var = null;
            ArrayList arrayList = null;
            while (u64VarH != null) {
                if ((((ku4) u64VarH.z0.g).X & 2097152) != 0) {
                    while (ku4Var != null) {
                        if ((ku4Var.W & 2097152) != 0) {
                            ku4 ku4VarB = ku4Var;
                            ty4 ty4Var = null;
                            while (ku4VarB != null) {
                                if (ku4VarB instanceof ev3) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(ku4VarB);
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 && (ku4VarB.W & 2097152) != 0 && (ku4VarB instanceof qb2)) {
                                    int i = 0;
                                    for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                        if ((ku4Var2.W & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                ku4VarB = ku4Var2;
                                            } else {
                                                if (ty4Var == null) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (ku4VarB != null) {
                                                    ty4Var.c(ku4VarB);
                                                    ku4VarB = null;
                                                }
                                                ty4Var.c(ku4Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                ku4VarB = x99.b(ty4Var);
                            }
                        }
                        ku4Var = ku4Var.Y;
                    }
                }
                u64VarH = u64VarH.u();
                ku4Var = (u64VarH == null || (gbVar2 = u64VarH.z0) == null) ? null : (w77) gbVar2.f;
            }
            if (arrayList == null) {
                return;
            }
            if (b53Var2 != null) {
                if (!b53Var2.U.h0) {
                    vv3.b("visitAncestors called on an unattached node");
                }
                ku4 ku4Var3 = b53Var2.U;
                u64 u64VarH2 = x99.h(b53Var2);
                iy4 iy4Var2 = null;
                while (u64VarH2 != null) {
                    if ((((ku4) u64VarH2.z0.g).X & 2097152) != 0) {
                        while (ku4Var3 != null) {
                            if ((ku4Var3.W & 2097152) != 0) {
                                ku4 ku4VarB2 = ku4Var3;
                                ty4 ty4Var2 = null;
                                while (ku4VarB2 != null) {
                                    if (ku4VarB2 instanceof ev3) {
                                        if (iy4Var2 == null) {
                                            iy4 iy4Var3 = sb6.a;
                                            iy4Var2 = new iy4();
                                        }
                                        iy4Var2.a(ku4VarB2);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (ku4VarB2.W & 2097152) != 0 && (ku4VarB2 instanceof qb2)) {
                                        int i2 = 0;
                                        for (ku4 ku4Var4 = ((qb2) ku4VarB2).j0; ku4Var4 != null; ku4Var4 = ku4Var4.Z) {
                                            if ((ku4Var4.W & 2097152) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    ku4VarB2 = ku4Var4;
                                                } else {
                                                    if (ty4Var2 == null) {
                                                        ty4Var2 = new ty4(new ku4[16]);
                                                    }
                                                    if (ku4VarB2 != null) {
                                                        ty4Var2.c(ku4VarB2);
                                                        ku4VarB2 = null;
                                                    }
                                                    ty4Var2.c(ku4Var4);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    ku4VarB2 = x99.b(ty4Var2);
                                }
                            }
                            ku4Var3 = ku4Var3.Y;
                        }
                    }
                    u64VarH2 = u64VarH2.u();
                    ku4Var3 = (u64VarH2 == null || (gbVar = u64VarH2.z0) == null) ? null : (w77) gbVar.f;
                }
                iy4Var = iy4Var2;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ev3 ev3Var = (ev3) arrayList.get(i3);
                if (!(iy4Var != null ? iy4Var.c(ev3Var) : false)) {
                    ev3Var.F();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        b53 b53Var = ((n43) getFocusOwner()).c;
        if (!b53Var.h0) {
            return;
        }
        if (!b53Var.U.h0) {
            vv3.b("visitSubtreeIf called on an unattached node");
        }
        ty4 ty4Var = new ty4(new ku4[16]);
        ku4 ku4Var = b53Var.U;
        ku4 ku4Var2 = ku4Var.Z;
        if (ku4Var2 == null) {
            x99.a(ty4Var, ku4Var);
        } else {
            ty4Var.c(ku4Var2);
        }
        while (true) {
            int i3 = ty4Var.W;
            if (i3 == 0) {
                return;
            }
            ku4 ku4Var3 = (ku4) ty4Var.n(i3 - 1);
            if ((ku4Var3.X & 1024) != 0) {
                for (ku4 ku4Var4 = ku4Var3; ku4Var4 != null && ku4Var4.h0; ku4Var4 = ku4Var4.Z) {
                    if ((ku4Var4.W & 1024) != 0) {
                        ku4 ku4VarB = ku4Var4;
                        ty4 ty4Var2 = null;
                        while (ku4VarB != null) {
                            int i4 = 0;
                            if (ku4VarB instanceof b53) {
                                b53 b53Var2 = (b53) ku4VarB;
                                if (b53Var2.h0 && b53Var2.Z0().a) {
                                    super.addFocusables(arrayList, i, i2);
                                    b53 b53Var3 = ((n43) getFocusOwner()).c;
                                    if (b53Var3.h0) {
                                        if (!b53Var3.U.h0) {
                                            vv3.b("visitSubtreeIf called on an unattached node");
                                        }
                                        ty4 ty4Var3 = new ty4(new ku4[16]);
                                        ku4 ku4Var5 = b53Var3.U;
                                        ku4 ku4Var6 = ku4Var5.Z;
                                        if (ku4Var6 == null) {
                                            x99.a(ty4Var3, ku4Var5);
                                        } else {
                                            ty4Var3.c(ku4Var6);
                                        }
                                        while (true) {
                                            int i5 = ty4Var3.W;
                                            if (i5 == 0) {
                                                break;
                                            }
                                            ku4 ku4Var7 = (ku4) ty4Var3.n(i5 - 1);
                                            if ((ku4Var7.X & 1024) != 0) {
                                                for (ku4 ku4Var8 = ku4Var7; ku4Var8 != null && ku4Var8.h0; ku4Var8 = ku4Var8.Z) {
                                                    if ((ku4Var8.W & 1024) != 0) {
                                                        ku4 ku4VarB2 = ku4Var8;
                                                        ty4 ty4Var4 = null;
                                                        while (ku4VarB2 != null) {
                                                            if (ku4VarB2 instanceof b53) {
                                                                b53 b53Var4 = (b53) ku4VarB2;
                                                                if (b53Var4.h0) {
                                                                    p43 p43VarZ0 = b53Var4.Z0();
                                                                    if (b53Var4.h0 && !b53Var4.i0 && p43VarZ0.a) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((ku4VarB2.W & 1024) != 0 && (ku4VarB2 instanceof qb2)) {
                                                                int i6 = 0;
                                                                for (ku4 ku4Var9 = ((qb2) ku4VarB2).j0; ku4Var9 != null; ku4Var9 = ku4Var9.Z) {
                                                                    if ((ku4Var9.W & 1024) != 0) {
                                                                        i6++;
                                                                        if (i6 == 1) {
                                                                            ku4VarB2 = ku4Var9;
                                                                        } else {
                                                                            if (ty4Var4 == null) {
                                                                                ty4Var4 = new ty4(new ku4[16]);
                                                                            }
                                                                            if (ku4VarB2 != null) {
                                                                                ty4Var4.c(ku4VarB2);
                                                                                ku4VarB2 = null;
                                                                            }
                                                                            ty4Var4.c(ku4Var9);
                                                                        }
                                                                    }
                                                                }
                                                                if (i6 == 1) {
                                                                }
                                                            }
                                                            ku4VarB2 = x99.b(ty4Var4);
                                                        }
                                                    }
                                                }
                                            }
                                            x99.a(ty4Var3, ku4Var7);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                for (ku4 ku4Var10 = ((qb2) ku4VarB).j0; ku4Var10 != null; ku4Var10 = ku4Var10.Z) {
                                    if ((ku4Var10.W & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            ku4VarB = ku4Var10;
                                        } else {
                                            if (ty4Var2 == null) {
                                                ty4Var2 = new ty4(new ku4[16]);
                                            }
                                            if (ku4VarB != null) {
                                                ty4Var2.c(ku4VarB);
                                                ku4VarB = null;
                                            }
                                            ty4Var2.c(ku4Var10);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            ku4VarB = x99.b(ty4Var2);
                        }
                    }
                }
            }
            x99.a(ty4Var, ku4Var3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        nk6 nk6VarW;
        z83 z83Var;
        z83 z83Var2;
        qb qbVarM19getAutofillManager = m19getAutofillManager();
        if (qbVarM19getAutofillManager != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                u64 u64Var = (u64) qbVarM19getAutofillManager.V.c.b(iKeyAt);
                if (u64Var != null && (nk6VarW = u64Var.w()) != null) {
                    hy4 hy4Var = nk6VarW.U;
                    Object objG = hy4Var.g(mk6.g);
                    if (objG == null) {
                        objG = null;
                    }
                    l1 l1Var = (l1) objG;
                    if (l1Var != null && (z83Var2 = (z83) l1Var.b) != null) {
                    }
                    Object objG2 = hy4Var.g(mk6.h);
                    l1 l1Var2 = (l1) (objG2 != null ? objG2 : null);
                    if (l1Var2 != null && (z83Var = (z83) l1Var2.b) != null) {
                    }
                }
            }
        }
        pb autofill = getAutofill();
        if (autofill != null) {
            sx sxVar = autofill.b;
            if (sxVar.a.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iKeyAt2 = sparseArray.keyAt(i2);
                AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(iKeyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                    if (sxVar.a.get(Integer.valueOf(iKeyAt2)) != null) {
                        e83.s();
                        return;
                    }
                } else {
                    if (autofillValue2.isDate()) {
                        throw new q45("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new q45("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new q45("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.t0.h(i, this.V, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.t0.h(i, this.V, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yx4 yx4Var = this.x0;
        if (!isAttachedToWindow()) {
            i(getRoot());
        }
        q(true);
        iw6.j().m();
        this.z0 = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            dm0 canvasHolder = getCanvasHolder();
            yb ybVar = canvasHolder.a;
            Canvas canvas2 = ybVar.a;
            ybVar.a = canvas;
            getRoot().i(ybVar, null);
            canvasHolder.a.a = canvas2;
            if (yx4Var.j()) {
                int i = yx4Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    ((vg3) ((nf5) yx4Var.g(i2))).g();
                }
            }
            int i3 = bu7.U;
            yx4Var.d();
            this.z0 = false;
            Trace.endSection();
            yx4 yx4Var2 = this.y0;
            if (yx4Var2 != null) {
                yx4Var.b(yx4Var2);
                yx4Var2.d();
            }
            if (k()) {
                if (Float.compare(this.k1, this.m1) != 0) {
                    float f = this.k1;
                    this.m1 = f;
                    an.a(this, f);
                }
                View view = this.i0;
                if (view != null) {
                    if (Float.compare(this.l1, this.n1) != 0) {
                        float f2 = this.l1;
                        this.n1 = f2;
                        an.a(view, f2);
                    }
                    if (!Float.isNaN(this.l1)) {
                        view.invalidate();
                        drawChild(canvas, view, getDrawingTime());
                    }
                }
                this.k1 = Float.NaN;
                this.l1 = Float.NaN;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r5v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r43) {
        /*
            Method dump skipped, instruction units count: 1981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0163, code lost:
    
        if (n(r25) == false) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((n43) getFocusOwner()).d(keyEvent, new p3(4, this, keyEvent));
        }
        ab4 ab4Var = getComposeViewContext().t;
        int metaState = keyEvent.getMetaState();
        ab4Var.getClass();
        ey7.a.setValue(new sq5(metaState));
        return ((n43) getFocusOwner()).d(keyEvent, new tj2(7)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        gb gbVar;
        if (isFocused()) {
            n43 n43Var = (n43) getFocusOwner();
            if (n43Var.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                b53 b53VarA = l0a.a(n43Var.c);
                if (b53VarA != null) {
                    if (!b53VarA.U.h0) {
                        vv3.b("visitAncestors called on an unattached node");
                    }
                    ku4 ku4Var = b53VarA.U;
                    u64 u64VarH = x99.h(b53VarA);
                    while (u64VarH != null) {
                        if ((((ku4) u64VarH.z0.g).X & 131072) != 0) {
                            while (ku4Var != null) {
                                if ((ku4Var.W & 131072) != 0) {
                                    ku4 ku4VarB = ku4Var;
                                    ty4 ty4Var = null;
                                    while (ku4VarB != null) {
                                        if ((ku4VarB.W & 131072) != 0 && (ku4VarB instanceof qb2)) {
                                            int i = 0;
                                            for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                                if ((ku4Var2.W & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        ku4VarB = ku4Var2;
                                                    } else {
                                                        if (ty4Var == null) {
                                                            ty4Var = new ty4(new ku4[16]);
                                                        }
                                                        if (ku4VarB != null) {
                                                            ty4Var.c(ku4VarB);
                                                            ku4VarB = null;
                                                        }
                                                        ty4Var.c(ku4Var2);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        ku4VarB = x99.b(ty4Var);
                                    }
                                }
                                ku4Var = ku4Var.Y;
                            }
                        }
                        u64VarH = u64VarH.u();
                        ku4Var = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        this.x1 = true;
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            this.x1 = false;
            z(viewStructure);
        } catch (Throwable th) {
            this.x1 = false;
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) throws Throwable {
        Object kvVar;
        b53 b53VarF;
        if (this.q1) {
            lc lcVar = this.p1;
            removeCallbacks(lcVar);
            MotionEvent motionEvent2 = this.g1;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.q1 = false;
            } else {
                lcVar.run();
            }
        }
        if (!l(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || n(motionEvent))) {
            int iH = h(motionEvent);
            int i = 1;
            if ((iH & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (kvVar = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    kvVar = new kv(i);
                }
                if (kvVar.equals(new kv(i)) && (b53VarF = ((n43) getFocusOwner()).f()) != null) {
                    z35 z35VarG = x99.g(b53VarF);
                    if (!g8a.d(z35VarG).Q(z35VarG, true).a((((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L))) {
                        ((n43) getFocusOwner()).b(8, false, true);
                    }
                }
            }
            if ((iH & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final nf5 f(n93 n93Var, w35 w35Var, tg3 tg3Var) {
        ty4 ty4Var;
        Reference referencePoll;
        Object obj;
        if (tg3Var != null) {
            return new vg3(tg3Var, null, this, n93Var, w35Var);
        }
        do {
            e26 e26Var = this.i1;
            ReferenceQueue referenceQueue = (ReferenceQueue) e26Var.W;
            ty4Var = (ty4) e26Var.V;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                ty4Var.m(referencePoll);
            }
        } while (referencePoll != null);
        do {
            int i = ty4Var.W;
            if (i == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) ty4Var.n(i - 1)).get();
        } while (obj == null);
        nf5 nf5Var = (nf5) obj;
        if (nf5Var == null) {
            return new vg3(getGraphicsContext().b(), getGraphicsContext(), this, n93Var, w35Var);
        }
        vg3 vg3Var = (vg3) nf5Var;
        rg3 rg3Var = vg3Var.V;
        if (rg3Var == null) {
            throw uq1.f("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!vg3Var.U.s) {
            vv3.a("layer should have been released before reuse");
        }
        vg3Var.U = rg3Var.b();
        vg3Var.a0 = false;
        vg3Var.X = n93Var;
        vg3Var.Y = w35Var;
        vg3Var.k0 = false;
        vg3Var.l0 = false;
        vg3Var.m0 = true;
        mn4.d(vg3Var.b0);
        float[] fArr = vg3Var.c0;
        if (fArr != null) {
            mn4.d(fArr);
        }
        vg3Var.i0 = qh7.b;
        vg3Var.n0 = false;
        vg3Var.Z = 9223372034707292159L;
        vg3Var.j0 = null;
        vg3Var.h0 = 0;
        return nf5Var;
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        x16 x16VarA;
        if (view == null || this.M0.c) {
            return super.focusSearch(view, i);
        }
        View rootView = getRootView();
        rootView.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i);
        if (viewFindNextFocus == null || !hd.a(this, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (view == this) {
            b53 b53VarA = l0a.a(((n43) getFocusOwner()).c);
            x16VarA = b53VarA != null ? l0a.b(b53VarA) : null;
            if (x16VarA == null) {
                x16VarA = h43.a(view, this);
            }
        } else {
            x16VarA = h43.a(view, this);
        }
        v33 v33VarD = h43.d(i);
        int i2 = v33VarD != null ? v33VarD.a : 6;
        j26 j26Var = new j26();
        if (((n43) getFocusOwner()).e(i2, x16VarA, new hc(0, j26Var)) == null) {
            return view;
        }
        Object obj = j26Var.U;
        if (obj == null) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (viewFindNextFocus == null || i2 == 1 || i2 == 2 || y48.j(l0a.b((b53) obj), h43.a(viewFindNextFocus, this), x16VarA, i2)) {
            return this;
        }
        return viewFindNextFocus;
    }

    public final void g(u64 u64Var, boolean z) {
        this.M0.g(u64Var, z);
    }

    public b2 getAccessibilityManager() {
        return getComposeViewContext().k;
    }

    public final wi getAndroidViewsHandler$ui() {
        if (this.J0 == null) {
            wi wiVar = new wi(getContext());
            this.J0 = wiVar;
            addView(wiVar, -1);
            requestLayout();
        }
        wi wiVar2 = this.J0;
        wiVar2.getClass();
        return wiVar2;
    }

    public sx getAutofillTree() {
        return this.w0;
    }

    public qc1 getClipboard() {
        return getComposeViewContext().n;
    }

    public rc1 getClipboardManager() {
        return getComposeViewContext().m;
    }

    public final uk1 getComposeViewContext() {
        return get_composeViewContext();
    }

    public final boolean getComposeViewContextIncrementedDuringInit$ui() {
        return this.w1;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.D0.getValue();
    }

    public final md getContentCaptureManager$ui() {
        return this.u0;
    }

    public xq1 getCoroutineContext() {
        return this.k0;
    }

    public dc2 getDensity() {
        return (dc2) this.h0.getValue();
    }

    public x16 getEmbeddedViewFocusRect() {
        if (isFocused()) {
            b53 b53VarA = l0a.a(((n43) getFocusOwner()).c);
            if (b53VarA != null) {
                return l0a.b(b53VarA);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return h43.a(viewFindFocus, this);
        }
        return null;
    }

    public l43 getFocusOwner() {
        return this.j0;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        x16 embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.a);
            rect.top = Math.round(embeddedViewFocusRect.b);
            rect.right = Math.round(embeddedViewFocusRect.c);
            rect.bottom = Math.round(embeddedViewFocusRect.d);
            return;
        }
        if (oz3.d(((n43) getFocusOwner()).e(6, null, new g1(14)), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public m53 getFontFamilyResolver() {
        return (m53) this.b1.getValue();
    }

    public i53 getFontLoader() {
        return getComposeViewContext().o;
    }

    public final kc4 getFrameEndScheduler$ui() {
        return this.b0;
    }

    public rg3 getGraphicsContext() {
        return this.v0;
    }

    public ni3 getHapticFeedBack() {
        return getComposeViewContext().q;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.M0.b.A() || !this.f0.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public jw3 getInputModeManager() {
        jw3 jw3Var = this.d1;
        if (jw3Var == null) {
            jw3Var = new jw3(isInTouchMode() ? 1 : 2);
            this.d1 = jw3Var;
        }
        return jw3Var;
    }

    public final rw3 getInsetsListener() {
        return this.o0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.T0;
    }

    @Override // android.view.View, android.view.ViewParent
    public d64 getLayoutDirection() {
        return (d64) this.c1.getValue();
    }

    public kf4 getLocaleList() {
        return (kf4) this.E0.getValue();
    }

    public long getMeasureIteration() {
        pn4 pn4Var = this.M0;
        if (!pn4Var.c) {
            vv3.a("measureIteration should be only used during the measure/layout pass");
        }
        return pn4Var.g;
    }

    public mu4 getModifierLocalManager() {
        return this.e1;
    }

    /* JADX INFO: renamed from: getOutOfFrameExecutor, reason: merged with bridge method [inline-methods] */
    public uc m23getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public sl5 getPlacementScope() {
        p75 p75Var = ul5.a;
        return new bh4(1, this);
    }

    public final n93 getPlayNavigationSoundEffect$ui() {
        return this.r1;
    }

    public jq5 getPointerIconService() {
        return this.A1;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final vu3 m16getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.a0;
    }

    public z16 getRectManager() {
        return this.r0;
    }

    public p66 getRetainedValuesStore() {
        return this.e0;
    }

    public u64 getRoot() {
        return this.p0;
    }

    public final nf2 getSavedStateRegistry() {
        nf2 nf2Var = this.d0;
        if (nf2Var != null) {
            return nf2Var;
        }
        uk1 composeViewContext = getComposeViewContext();
        composeViewContext.g();
        ab6 ab6Var = composeViewContext.e;
        ab6Var.getClass();
        Object parent = getParent();
        parent.getClass();
        View view = (View) parent;
        Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
        LinkedHashMap linkedHashMap = null;
        String strValueOf = tag instanceof String ? (String) tag : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(view.getId());
        }
        String strK = hi0.k("SaveableStateRegistry:", strValueOf);
        e26 e26VarC = ab6Var.c();
        Bundle bundleJ = e26VarC.j(strK);
        if (bundleJ != null) {
            linkedHashMap = new LinkedHashMap();
            for (String str : bundleJ.keySet()) {
                ArrayList parcelableArrayList = bundleJ.getParcelableArrayList(str);
                parcelableArrayList.getClass();
                linkedHashMap.put(str, parcelableArrayList);
            }
        }
        sd2 sd2Var = new sd2(4);
        i07 i07Var = ma6.a;
        la6 la6Var = new la6(linkedHashMap, sd2Var);
        boolean z = false;
        if (e26VarC.m(strK) == null) {
            try {
                e26VarC.s(strK, new pi1(1, la6Var));
                z = true;
            } catch (IllegalArgumentException unused) {
            }
        }
        nf2 nf2Var2 = new nf2(la6Var, new lq0(z, e26VarC, strK, 2));
        this.d0 = nf2Var2;
        return nf2Var2;
    }

    public final boolean getScrollCaptureInProgress() {
        o83 o83Var = this.y1;
        if (o83Var != null && ((Boolean) ((ji5) o83Var.U).getValue()).booleanValue()) {
            return true;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof uc) {
                return ((uc) parent).getScrollCaptureInProgress();
            }
        }
        return false;
    }

    public vk6 getSemanticsOwner() {
        return this.s0;
    }

    public w64 getSharedDrawScope() {
        return getComposeViewContext().s;
    }

    public boolean getShowLayoutBounds() {
        return vm.a.a(this);
    }

    public qf5 getSnapshotObserver() {
        return this.I0;
    }

    public bx6 getSoftwareKeyboardController() {
        sb2 sb2Var = this.a1;
        if (sb2Var != null) {
            return sb2Var;
        }
        sb2 sb2Var2 = new sb2(getTextInputService());
        this.a1 = sb2Var2;
        return sb2Var2;
    }

    public fc7 getTextInputService() {
        fc7 fc7Var = this.Y0;
        if (fc7Var != null) {
            return fc7Var;
        }
        fc7 fc7Var2 = new fc7(getLegacyTextInputServiceAndroid());
        this.Y0 = fc7Var2;
        return fc7Var2;
    }

    public id7 getTextToolbar() {
        vh vhVar = this.f1;
        if (vhVar != null) {
            return vhVar;
        }
        vh vhVar2 = new vh();
        new k6a(new o8(4, vhVar2));
        this.f1 = vhVar2;
        return vhVar2;
    }

    public final f86 getUncaughtExceptionHandler$ui() {
        return null;
    }

    public yt7 getViewConfiguration() {
        return getComposeViewContext().r;
    }

    public dy7 getWindowInfo() {
        return getComposeViewContext().t;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0144 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0149  */
    /* JADX WARN: Code duplicated, block: B:108:0x0153  */
    /* JADX WARN: Code duplicated, block: B:109:0x0155  */
    /* JADX WARN: Code duplicated, block: B:111:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x015c A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x016e A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0171 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0180 A[Catch: all -> 0x0076, TRY_ENTER, TryCatch #0 {all -> 0x0076, blocks: (B:14:0x0034, B:16:0x003e, B:22:0x004e, B:38:0x007d, B:40:0x0081, B:41:0x0093, B:50:0x00a6, B:52:0x00ac, B:120:0x0180, B:121:0x018c, B:25:0x0056, B:31:0x0062, B:34:0x006a), top: B:144:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0197  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a4 A[Catch: all -> 0x01bf, TryCatch #3 {all -> 0x01bf, blocks: (B:122:0x0190, B:126:0x019c, B:128:0x01a4, B:130:0x01ae, B:129:0x01a7), top: B:149:0x0190 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x01a7 A[Catch: all -> 0x01bf, TryCatch #3 {all -> 0x01bf, blocks: (B:122:0x0190, B:126:0x019c, B:128:0x01a4, B:130:0x01ae, B:129:0x01a7), top: B:149:0x0190 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0099  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x010d A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0113 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x011f A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0124  */
    /* JADX WARN: Code duplicated, block: B:95:0x0129 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:54:0x00b6, B:56:0x00bc, B:64:0x00cd, B:69:0x00da, B:70:0x00dd, B:72:0x00e1, B:74:0x00e7, B:76:0x00eb, B:78:0x00f1, B:81:0x00f9, B:84:0x0101, B:85:0x010d, B:87:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:96:0x012d, B:102:0x0140, B:104:0x0144, B:106:0x014b, B:113:0x015c, B:114:0x0166, B:116:0x016e, B:117:0x0171, B:118:0x0178), top: B:146:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0139  */
    public final int h(MotionEvent motionEvent) throws Throwable {
        int actionMasked;
        MotionEvent motionEvent2;
        boolean z;
        uc ucVar;
        boolean z2;
        boolean z3;
        MotionEvent motionEvent3;
        int iG;
        gk3 gk3Var;
        uc ucVar2;
        MotionEvent motionEvent4;
        int pointerId;
        int action;
        bv4 bv4Var;
        MotionEvent motionEvent5;
        float x;
        float x2;
        boolean z4;
        MotionEvent motionEvent6;
        long eventTime;
        boolean z5;
        gk3 gk3Var2;
        uc ucVar3 = this;
        ucVar3.removeCallbacks(ucVar3.o1);
        try {
            B(motionEvent);
            ucVar3.U0 = true;
            ucVar3.q(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent7 = ucVar3.g1;
                boolean z6 = motionEvent7 != null && motionEvent7.getToolType(0) == 3;
                jh jhVar = ucVar3.C0;
                if (motionEvent7 == null) {
                    motionEvent2 = motionEvent7;
                    if (motionEvent.getToolType(0) == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z6) {
                        ucVar = this;
                    } else {
                        ucVar = this;
                    }
                    if (motionEvent.getButtonState() != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (actionMasked2 == 8) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    motionEvent3 = ucVar.g1;
                    if (motionEvent3 != null) {
                        motionEvent4 = ucVar.g1;
                        if (motionEvent4 != null) {
                            pointerId = motionEvent4.getPointerId(0);
                        } else {
                            pointerId = -1;
                        }
                        action = motionEvent.getAction();
                        bv4Var = ucVar.B0;
                        if (action == 9) {
                            if (motionEvent.getAction() == 0) {
                                motionEvent5 = ucVar.g1;
                                if (motionEvent5 != null) {
                                    x = motionEvent5.getX();
                                } else {
                                    x = Float.NaN;
                                }
                                MotionEvent motionEvent8 = ucVar.g1;
                                if (motionEvent8 != null) {
                                }
                                x2 = motionEvent.getX();
                                float y = motionEvent.getY();
                                if (x == x2) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                motionEvent6 = ucVar.g1;
                                if (motionEvent6 != null) {
                                    eventTime = motionEvent6.getEventTime();
                                } else {
                                    eventTime = -1;
                                }
                                if (eventTime != motionEvent.getEventTime()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (pointerId >= 0) {
                                        bv4Var.c.delete(pointerId);
                                        bv4Var.b.delete(pointerId);
                                    }
                                    gk3Var2 = (gk3) jhVar.c;
                                    if (gk3Var2.d) {
                                        gk3Var2.d = true;
                                    } else {
                                        gk3Var2.g.a.j();
                                    }
                                } else {
                                    if (pointerId >= 0) {
                                        bv4Var.c.delete(pointerId);
                                        bv4Var.b.delete(pointerId);
                                    }
                                    gk3Var2 = (gk3) jhVar.c;
                                    if (gk3Var2.d) {
                                        gk3Var2.d = true;
                                    } else {
                                        gk3Var2.g.a.j();
                                    }
                                }
                            }
                        } else if (motionEvent.getAction() == 0) {
                            motionEvent5 = ucVar.g1;
                            if (motionEvent5 != null) {
                                x = motionEvent5.getX();
                            } else {
                                x = Float.NaN;
                            }
                            MotionEvent motionEvent9 = ucVar.g1;
                            if (motionEvent9 != null) {
                            }
                            x2 = motionEvent.getX();
                            float y2 = motionEvent.getY();
                            if (x == x2) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            motionEvent6 = ucVar.g1;
                            if (motionEvent6 != null) {
                                eventTime = motionEvent6.getEventTime();
                            } else {
                                eventTime = -1;
                            }
                            if (eventTime != motionEvent.getEventTime()) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z4) {
                                if (pointerId >= 0) {
                                    bv4Var.c.delete(pointerId);
                                    bv4Var.b.delete(pointerId);
                                }
                                gk3Var2 = (gk3) jhVar.c;
                                if (gk3Var2.d) {
                                    gk3Var2.d = true;
                                } else {
                                    gk3Var2.g.a.j();
                                }
                            } else {
                                if (pointerId >= 0) {
                                    bv4Var.c.delete(pointerId);
                                    bv4Var.b.delete(pointerId);
                                }
                                gk3Var2 = (gk3) jhVar.c;
                                if (gk3Var2.d) {
                                    gk3Var2.d = true;
                                } else {
                                    gk3Var2.g.a.j();
                                }
                            }
                        }
                    }
                    ucVar.g1 = MotionEvent.obtainNoHistory(motionEvent);
                    if (z3) {
                        ucVar.H(motionEvent, 10, motionEvent.getEventTime(), true);
                    }
                    iG = G(motionEvent);
                    Trace.endSection();
                    if ((iG & 4) != 0) {
                        ucVar2 = this;
                    } else {
                        gk3Var = (gk3) jhVar.c;
                        if (gk3Var.d) {
                            gk3Var.d = true;
                        } else {
                            gk3Var.g.a.j();
                        }
                        ucVar2 = this;
                        ucVar2.H(motionEvent, 9, motionEvent.getEventTime(), true);
                    }
                    ucVar2.U0 = false;
                    return iG;
                }
                try {
                    if (!((motionEvent7.getSource() == motionEvent.getSource() && motionEvent7.getToolType(0) == motionEvent.getToolType(0)) ? false : true)) {
                        motionEvent2 = motionEvent7;
                    } else if (motionEvent7.getButtonState() != 0 || (actionMasked = motionEvent7.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                        motionEvent2 = motionEvent7;
                        if (!jhVar.a) {
                            ((wg4) ((o83) jhVar.d).U).a();
                            ((gk3) jhVar.c).c();
                        }
                    } else if (motionEvent7.getActionMasked() == 10 || !z6) {
                        motionEvent2 = motionEvent7;
                    } else {
                        ucVar3.H(motionEvent7, 10, motionEvent7.getEventTime(), true);
                        motionEvent2 = motionEvent7;
                    }
                    if (motionEvent.getToolType(0) == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z6 || !z || actionMasked2 == 3 || actionMasked2 == 9 || !m(motionEvent)) {
                        ucVar = this;
                    } else {
                        ucVar = this;
                        ucVar.H(motionEvent, 9, motionEvent.getEventTime(), true);
                    }
                    if (motionEvent.getButtonState() != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (actionMasked2 == 8 || z2 || motionEvent2 == null || motionEvent2.isFromSource(4098)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    motionEvent3 = ucVar.g1;
                    if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                        motionEvent4 = ucVar.g1;
                        if (motionEvent4 != null) {
                            pointerId = motionEvent4.getPointerId(0);
                        } else {
                            pointerId = -1;
                        }
                        action = motionEvent.getAction();
                        bv4Var = ucVar.B0;
                        if (action == 9 || motionEvent.getHistorySize() != 0) {
                            if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                                motionEvent5 = ucVar.g1;
                                if (motionEvent5 != null) {
                                    x = motionEvent5.getX();
                                } else {
                                    x = Float.NaN;
                                }
                                MotionEvent motionEvent10 = ucVar.g1;
                                float y3 = motionEvent10 != null ? motionEvent10.getY() : Float.NaN;
                                x2 = motionEvent.getX();
                                float y4 = motionEvent.getY();
                                if (x == x2 || y3 != y4) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                motionEvent6 = ucVar.g1;
                                if (motionEvent6 != null) {
                                    eventTime = motionEvent6.getEventTime();
                                } else {
                                    eventTime = -1;
                                }
                                if (eventTime != motionEvent.getEventTime()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z4 || z5) {
                                    if (pointerId >= 0) {
                                        bv4Var.c.delete(pointerId);
                                        bv4Var.b.delete(pointerId);
                                    }
                                    gk3Var2 = (gk3) jhVar.c;
                                    if (gk3Var2.d) {
                                        gk3Var2.d = true;
                                    } else {
                                        gk3Var2.g.a.j();
                                    }
                                }
                            }
                        } else if (pointerId >= 0) {
                            bv4Var.c.delete(pointerId);
                            bv4Var.b.delete(pointerId);
                        }
                    }
                    ucVar.g1 = MotionEvent.obtainNoHistory(motionEvent);
                    if (z3) {
                        ucVar.H(motionEvent, 10, motionEvent.getEventTime(), true);
                    }
                    iG = G(motionEvent);
                    try {
                        Trace.endSection();
                        if ((iG & 4) != 0 && z3) {
                            gk3Var = (gk3) jhVar.c;
                            if (gk3Var.d) {
                                gk3Var.d = true;
                            } else {
                                gk3Var.g.a.j();
                            }
                            ucVar2 = this;
                            ucVar2.H(motionEvent, 9, motionEvent.getEventTime(), true);
                        } else {
                            ucVar2 = this;
                        }
                        ucVar2.U0 = false;
                        return iG;
                    } catch (Throwable th) {
                        th = th;
                        ucVar3 = this;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        ucVar3.U0 = false;
        throw th;
    }

    public final void j(u64 u64Var) {
        this.M0.r(u64Var, false);
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            j((u64) objArr[i2]);
        }
    }

    public final boolean m(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean n(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.g1) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final void o(float[] fArr) {
        A();
        mn4.h(fArr, this.R0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.V0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.V0 & 4294967295L));
        float[] fArr2 = this.P0;
        mn4.d(fArr2);
        mn4.i(fArr2, fIntBitsToFloat, fIntBitsToFloat2);
        float fB = hd.b(fArr2, 0, fArr, 0);
        float fB2 = hd.b(fArr2, 0, fArr, 1);
        float fB3 = hd.b(fArr2, 0, fArr, 2);
        float fB4 = hd.b(fArr2, 0, fArr, 3);
        float fB5 = hd.b(fArr2, 1, fArr, 0);
        float fB6 = hd.b(fArr2, 1, fArr, 1);
        float fB7 = hd.b(fArr2, 1, fArr, 2);
        float fB8 = hd.b(fArr2, 1, fArr, 3);
        float fB9 = hd.b(fArr2, 2, fArr, 0);
        float fB10 = hd.b(fArr2, 2, fArr, 1);
        float fB11 = hd.b(fArr2, 2, fArr, 2);
        float fB12 = hd.b(fArr2, 2, fArr, 3);
        float fB13 = hd.b(fArr2, 3, fArr, 0);
        float fB14 = hd.b(fArr2, 3, fArr, 1);
        float fB15 = hd.b(fArr2, 3, fArr, 2);
        float fB16 = hd.b(fArr2, 3, fArr, 3);
        fArr[0] = fB;
        fArr[1] = fB2;
        fArr[2] = fB3;
        fArr[3] = fB4;
        fArr[4] = fB5;
        fArr[5] = fB6;
        fArr[6] = fB7;
        fArr[7] = fB8;
        fArr[8] = fB9;
        fArr[9] = fB10;
        fArr[10] = fB11;
        fArr[11] = fB12;
        fArr[12] = fB13;
        fArr[13] = fB14;
        fArr[14] = fB15;
        fArr[15] = fB16;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        p66 p66Var;
        Object obj;
        super.onAttachedToWindow();
        if (!getRoot().I()) {
            getRoot().b(this);
        }
        int i = 1;
        setAttached(true);
        this.o0.onViewAttachedToWindow(this);
        if (!this.w1) {
            getComposeViewContext().e();
        }
        int i2 = 0;
        this.w1 = false;
        j(getRoot());
        i(getRoot());
        getSnapshotObserver().a.e();
        uc ucVarM23getOutOfFrameExecutor = m23getOutOfFrameExecutor();
        if (ucVarM23getOutOfFrameExecutor == null) {
            ev2.r("Expected the view to be attached to window.");
            return;
        }
        ucVarM23getOutOfFrameExecutor.D(new gc(this, i));
        getComposeViewContext().d();
        uk1 composeViewContext = getComposeViewContext();
        composeViewContext.g();
        ju7 ju7Var = composeViewContext.f;
        kc4 kc4Var = this.b0;
        if (ju7Var == null || kc4Var == null) {
            p66Var = null;
        } else {
            iu7 iu7VarH = ju7Var.h();
            hu7 hu7Var = new hu7();
            as1 as1Var = as1.b;
            iu7VarH.getClass();
            as1Var.getClass();
            gh5 gh5Var = new gh5(iu7VarH, hu7Var, as1Var);
            pb1 pb1VarA = m26.a(mc4.class);
            String strC = pb1VarA.c();
            if (strC == null) {
                ev2.o("Local and anonymous classes can not be ViewModels");
                return;
            }
            mc4 mc4Var = (mc4) gh5Var.B(pb1VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC));
            Object parent = getParent();
            parent.getClass();
            int id = ((View) parent).getId();
            lx4 lx4Var = mc4Var.b;
            Object objB = lx4Var.b(id);
            if (objB == null) {
                objB = new yx4(1);
                lx4Var.i(id, objB);
            }
            yx4 yx4Var = (yx4) objB;
            Object[] objArr = yx4Var.a;
            int i3 = yx4Var.b;
            while (true) {
                if (i2 >= i3) {
                    obj = null;
                    break;
                }
                obj = objArr[i2];
                if (!((lc4) obj).c) {
                    break;
                } else {
                    i2++;
                }
            }
            lc4 lc4Var = (lc4) obj;
            if (lc4Var == null) {
                lc4Var = new lc4();
                yx4Var.a(lc4Var);
            }
            lc4Var.c = true;
            this.c0 = lc4Var;
            p66Var = lc4Var.b;
        }
        if (p66Var == null) {
            p66Var = z09.X;
        }
        this.e0 = p66Var;
        z83 z83Var = this.W0;
        if (z83Var != null) {
            z83Var.n(getComposeViewContext());
            this.W0 = null;
        }
        ic4 ic4VarI = getComposeViewContext().d().i();
        ic4VarI.a(this);
        ic4VarI.a(this.u0);
        getInputModeManager().a.setValue(new hw3(isInTouchMode() ? 1 : 2));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        ed.a.b(this);
        qb qbVarM19getAutofillManager = m19getAutofillManager();
        if (qbVarM19getAutofillManager != null) {
            ((n43) getFocusOwner()).g.a(qbVarM19getAutofillManager);
            getSemanticsOwner().d.a(qbVarM19getAutofillManager);
        }
        ((n43) getFocusOwner()).g.a(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        nm6 nm6Var = (nm6) this.Z0.get();
        eg egVar = (eg) (nm6Var != null ? nm6Var.b : null);
        if (egVar == null) {
            return getLegacyTextInputServiceAndroid().d;
        }
        nm6 nm6Var2 = (nm6) egVar.X.get();
        gw3 gw3Var = (gw3) (nm6Var2 != null ? nm6Var2.b : null);
        return gw3Var != null && (gw3Var.e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        J(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        nm6 nm6Var = (nm6) this.Z0.get();
        eg egVar = (eg) (nm6Var != null ? nm6Var.b : null);
        if (egVar != null) {
            nm6 nm6Var2 = (nm6) egVar.X.get();
            gw3 gw3Var = (gw3) (nm6Var2 != null ? nm6Var2.b : null);
            if (gw3Var == null) {
                return null;
            }
            synchronized (gw3Var.c) {
                if (gw3Var.e) {
                    return null;
                }
                v16 v16VarA = gw3Var.a.a(editorInfo);
                ip1 ip1Var = new ip1(29, gw3Var);
                InputConnection t85Var = Build.VERSION.SDK_INT >= 34 ? new t85(v16VarA, ip1Var) : new s85(v16VarA, ip1Var);
                gw3Var.d.c(new yw7(t85Var));
                return t85Var;
            }
        }
        ic7 legacyTextInputServiceAndroid = getLegacyTextInputServiceAndroid();
        if (!legacyTextInputServiceAndroid.d) {
            return null;
        }
        qt3 qt3Var = legacyTextInputServiceAndroid.h;
        ac7 ac7Var = legacyTextInputServiceAndroid.g;
        int i2 = qt3Var.e;
        boolean z = qt3Var.a;
        if (i2 == 1) {
            i = z ? 6 : 0;
        } else if (i2 == 0) {
            i = 1;
        } else if (i2 == 2) {
            i = 2;
        } else if (i2 == 6) {
            i = 5;
        } else if (i2 == 5) {
            i = 7;
        } else if (i2 == 3) {
            i = 3;
        } else if (i2 == 4) {
            i = 4;
        } else {
            if (i2 != 7) {
                ev2.r("invalid ImeAction");
                return null;
            }
        }
        editorInfo.imeOptions = i;
        int i3 = qt3Var.d;
        if (i3 == 1) {
            editorInfo.inputType = 1;
        } else if (i3 == 2) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions = Integer.MIN_VALUE | i;
        } else if (i3 == 3) {
            editorInfo.inputType = 2;
        } else if (i3 == 4) {
            editorInfo.inputType = 3;
        } else if (i3 == 5) {
            editorInfo.inputType = 17;
        } else if (i3 == 6) {
            editorInfo.inputType = 33;
        } else if (i3 == 7) {
            editorInfo.inputType = 129;
        } else if (i3 == 8) {
            editorInfo.inputType = 18;
        } else if (i3 == 9) {
            editorInfo.inputType = 8194;
        } else if (i3 == 10) {
            editorInfo.inputType = 145;
        } else if (i3 == 11) {
            editorInfo.inputType = 113;
        } else if (i3 == 12) {
            editorInfo.inputType = 97;
        } else if (i3 == 13) {
            editorInfo.inputType = 49;
        } else if (i3 == 14) {
            editorInfo.inputType = 65;
        } else if (i3 == 15) {
            editorInfo.inputType = 81;
        } else if (i3 == 16) {
            editorInfo.inputType = 177;
        } else if (i3 == 17) {
            editorInfo.inputType = 193;
        } else if (i3 == 18) {
            editorInfo.inputType = 4;
        } else if (i3 == 19) {
            editorInfo.inputType = 20;
        } else if (i3 == 20) {
            editorInfo.inputType = 36;
        } else if (i3 == 21) {
            editorInfo.inputType = 4098;
        } else if (i3 == 22) {
            editorInfo.inputType = 12290;
        } else if (i3 == 23) {
            editorInfo.inputType = 8210;
        } else if (i3 == 24) {
            editorInfo.inputType = 4114;
        } else {
            if (i3 != 25) {
                ev2.r("Invalid Keyboard Type");
                return null;
            }
            editorInfo.inputType = 12306;
        }
        if (!z) {
            int i4 = editorInfo.inputType;
            if ((i4 & 15) == 1) {
                editorInfo.inputType = i4 | 131072;
                if (i2 == 1) {
                    editorInfo.imeOptions |= 1073741824;
                }
            }
        }
        int i5 = editorInfo.inputType;
        if ((i5 & 15) == 1) {
            int i6 = qt3Var.b;
            if (i6 == 1) {
                editorInfo.inputType = i5 | 4096;
            } else if (i6 == 2) {
                editorInfo.inputType = i5 | 8192;
            } else if (i6 == 3) {
                editorInfo.inputType = i5 | 16384;
            }
            if (qt3Var.c) {
                editorInfo.inputType |= 32768;
            }
        }
        long j = ac7Var.b;
        int i7 = ad7.c;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        editorInfo.setInitialSurroundingSubText(ac7Var.a.V, 0);
        editorInfo.imeOptions |= 33554432;
        if (iq2.d()) {
            iq2.a().i(editorInfo);
        }
        u16 u16Var = new u16(legacyTextInputServiceAndroid.g, new zm4(legacyTextInputServiceAndroid), legacyTextInputServiceAndroid.h.c);
        legacyTextInputServiceAndroid.i.add(new WeakReference(u16Var));
        return u16Var;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        sk6 sk6Var;
        md mdVar = this.u0;
        mdVar.getClass();
        for (long j : jArr) {
            uk6 uk6Var = (uk6) mdVar.c().b((int) j);
            if (uk6Var != null && (sk6Var = uk6Var.a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(mdVar.U.getAutofillId(), sk6Var.f);
                Object objG = sk6Var.d.U.g(wk6.C);
                if (objG == null) {
                    objG = null;
                }
                List list = (List) objG;
                if (list != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new nm(je4.a(list, "\n", null, 62))));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        this.o0.onViewDetachedFromWindow(this);
        View view = this.i0;
        if (k() && view != null) {
            removeView(view);
        }
        yx4 yx4Var = D1;
        synchronized (yx4Var) {
            yx4Var.k(this);
        }
        getComposeViewContext().b();
        xw6 xw6Var = getSnapshotObserver().a;
        tq1 tq1Var = xw6Var.h;
        if (tq1Var != null) {
            tq1Var.h();
        }
        xw6Var.a();
        ic4 ic4VarI = getComposeViewContext().d().i();
        ic4VarI.f(this.u0);
        ic4VarI.f(this);
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        lc4 lc4Var = this.c0;
        if (lc4Var != null) {
            lc4Var.c = false;
        }
        this.c0 = null;
        ed.a.a(this);
        qb qbVarM19getAutofillManager = m19getAutofillManager();
        if (qbVarM19getAutofillManager != null) {
            getSemanticsOwner().d.k(qbVarM19getAutofillManager);
            ((n43) getFocusOwner()).g.k(qbVarM19getAutofillManager);
        }
        z16 rectManager = getRectManager();
        rectManager.g = rectManager.d.b(0L, 0L, null, 0, 0);
        getRectManager().a();
        z16 rectManager2 = getRectManager();
        jc jcVar = rectManager2.i;
        if (jcVar != null) {
            rectManager2.b.removeCallbacks(jcVar);
            rectManager2.i = null;
        }
        ((n43) getFocusOwner()).g.k(this);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        n43 n43Var = (n43) getFocusOwner();
        k0a.h(n43Var.c, true);
        if (n43Var.f() != null) {
            b53 b53VarF = n43Var.f();
            n43Var.i(null);
            if (b53VarF != null) {
                b53VarF.Y0(x43.U, x43.W);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.T0 = 0L;
        K();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        J(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.T0 = 0L;
            this.M0.l(this.t1);
            this.K0 = null;
            K();
            if (this.J0 != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                try {
                    getAndroidViewsHandler$ui().layout(0, 0, i3 - i, i4 - i2);
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        pn4 pn4Var = this.M0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!getRoot().I()) {
                getRoot().b(this);
            }
            if (!isAttachedToWindow()) {
                j(getRoot());
            }
            long jE = e(i);
            long jE2 = e(i2);
            long jD = x39.d((int) (jE >>> 32), (int) (jE & 4294967295L), (int) (jE2 >>> 32), (int) (4294967295L & jE2));
            in1 in1Var = this.K0;
            if (in1Var == null) {
                this.K0 = new in1(jD);
                this.L0 = false;
            } else if (!in1.b(in1Var.a, jD)) {
                this.L0 = true;
            }
            pn4Var.s(jD);
            pn4Var.n();
            setMeasuredDimension(getRoot().A0.p.U, getRoot().A0.p.V);
            if (this.J0 != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                try {
                    getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().A0.p.U, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().A0.p.V, 1073741824));
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure == null || this.x1) {
            return;
        }
        z(viewStructure);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        iq5 iq5Var;
        int toolType = motionEvent.getToolType(i);
        if (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || (!(toolType == 2 || toolType == 4) || (iq5Var = ((qc) getPointerIconService()).a) == null)) {
            return super.onResolvePointerIcon(motionEvent, i);
        }
        Context context = getContext();
        return iq5Var instanceof fg ? PointerIcon.getSystemIcon(context, ((fg) iq5Var).b) : PointerIcon.getSystemIcon(context, 1000);
    }

    @Override // defpackage.r92
    public final void onResume(fc4 fc4Var) {
        xl0 xl0VarS;
        lc4 lc4Var = this.c0;
        if (lc4Var != null) {
            kc4 kc4Var = this.b0;
            kc4Var.getClass();
            o83 o83Var = lc4Var.a;
            dl4 dl4Var = (dl4) o83Var.U;
            if (!dl4Var.U || dl4Var.W) {
                return;
            }
            try {
                xl0VarS = ((h08) kc4Var).a.s(new nz2(18, lc4Var));
            } catch (CancellationException unused) {
                dl4 dl4Var2 = (dl4) o83Var.U;
                if (!dl4Var2.V) {
                    if (dl4Var2.W) {
                        xr5.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    dl4Var2.a();
                    dl4Var2.W = true;
                }
                xl0VarS = null;
            }
            xl0 xl0Var = lc4Var.d;
            if (xl0Var != null) {
                xl0Var.cancel();
            }
            lc4Var.d = xl0VarS;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        d64 d64Var;
        if (this.W) {
            int[] iArr = h43.a;
            d64 d64Var2 = d64.U;
            if (i != 0) {
                d64Var = i != 1 ? null : d64.V;
            } else {
                d64Var = d64Var2;
            }
            if (d64Var != null) {
                d64Var2 = d64Var;
            }
            setLayoutDirection(d64Var2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        o83 o83Var = this.y1;
        if (o83Var != null) {
            vk6 semanticsOwner = getSemanticsOwner();
            xq1 coroutineContext = getCoroutineContext();
            ty4 ty4Var = new ty4(new ne6[16]);
            s0a.b(semanticsOwner.a(), 0, new me6(1, ty4Var, ty4.class, "add", "add(Ljava/lang/Object;)Z", 8, 0));
            Arrays.sort(ty4Var.U, 0, ty4Var.W, new di1(0, new z83[]{new jb6(22), new jb6(23)}));
            int i = ty4Var.W;
            ne6 ne6Var = (ne6) (i == 0 ? null : ty4Var.U[i - 1]);
            if (ne6Var == null) {
                return;
            }
            px3 px3Var = ne6Var.c;
            lk1 lk1Var = new lk1(ne6Var.a, px3Var, l69.a(coroutineContext), o83Var, this);
            z35 z35Var = ne6Var.d;
            x16 x16VarQ = g8a.d(z35Var).Q(z35Var, true);
            long j = (((long) px3Var.b) & 4294967295L) | (((long) px3Var.a) << 32);
            ScrollCaptureTarget scrollCaptureTarget = new ScrollCaptureTarget(this, lv9.d(j6a.d(x16VarQ)), new Point((int) (j >> 32), (int) (j & 4294967295L)), lk1Var);
            scrollCaptureTarget.setScrollBounds(lv9.d(px3Var));
            consumer.accept(scrollCaptureTarget);
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        K();
    }

    @Override // defpackage.r92
    public final void onStop(fc4 fc4Var) {
        lc4 lc4Var = this.c0;
        if (lc4Var != null) {
            dl4 dl4Var = (dl4) lc4Var.a.U;
            if (dl4Var.U && !dl4Var.W) {
                xl0 xl0Var = lc4Var.d;
                if (xl0Var != null) {
                    xl0Var.cancel();
                }
                lc4Var.d = null;
                return;
            }
            if (dl4Var.V) {
                return;
            }
            if (!dl4Var.W) {
                xr5.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!dl4Var.X.i()) {
                xr5.a("Attempted to start retaining exited values with pending exited values");
            }
            dl4Var.W = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        getInputModeManager().a.setValue(new hw3(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        md mdVar = this.u0;
        mdVar.getClass();
        if (oz3.d(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            d2a.a(mdVar, longSparseArray);
        } else {
            mdVar.U.post(new kd(0, mdVar, longSparseArray));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        this.v1 = true;
        super.onWindowFocusChanged(z);
    }

    public final long p(long j) {
        A();
        long jB = mn4.b(j, this.R0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.V0 >> 32)) + Float.intBitsToFloat((int) (jB >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.V0 & 4294967295L)) + Float.intBitsToFloat((int) (jB & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public final void q(boolean z) {
        pn4 pn4Var = this.M0;
        if (pn4Var.b.A() || ((ty4) pn4Var.e.V).W != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            try {
                if (pn4Var.l(z ? this.t1 : this.u1)) {
                    requestLayout();
                }
                pn4Var.b(false);
                getRectManager().a();
                if (this.A0) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.A0 = false;
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        int i2 = 1;
        if (!isFocused()) {
            v33 v33VarD = h43.d(i);
            int i3 = v33VarD != null ? v33VarD.a : 7;
            Boolean boolE = ((n43) getFocusOwner()).e(i3, rect != null ? new x16(rect.left, rect.top, rect.right, rect.bottom) : null, new kc(i3, 0));
            Boolean bool = Boolean.TRUE;
            if (!oz3.d(boolE, bool)) {
                if (!oz3.d(((n43) getFocusOwner()).e(i3, null, new kc(i3, i2)), bool)) {
                    if (hasFocus() && (i3 == 1 || i3 == 2)) {
                        return ((n43) getFocusOwner()).h(i3);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void s(u64 u64Var, long j) {
        pn4 pn4Var = this.M0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            pn4Var.m(u64Var, j);
            if (!pn4Var.b.A()) {
                pn4Var.b(false);
                getRectManager().a();
                this.u1.c();
                if (this.A0) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.A0 = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.t0.b0 = j;
    }

    public final void setComposeViewContext(uk1 uk1Var) {
        if (getCoroutineContext() != uk1Var.c().j() && !((wx4) getRoot().n()).isEmpty()) {
            vv3.a("Changing ComposeViewContext cannot change the coroutine context without disposing of the composition first.");
        }
        dw6 dw6VarD = x4a.d();
        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
        dw6 dw6VarE = x4a.e(dw6VarD);
        try {
            uk1 uk1Var2 = get_composeViewContext();
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            if (uk1Var != uk1Var2) {
                if (isAttachedToWindow()) {
                    uk1Var2.b();
                    uk1Var.e();
                }
                set_composeViewContext(uk1Var);
                setCoroutineContext(uk1Var.c().j());
            }
        } catch (Throwable th) {
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            throw th;
        }
    }

    public final void setComposeViewContextIncrementedDuringInit$ui(boolean z) {
        this.w1 = z;
    }

    public final void setConfiguration(Configuration configuration) {
        this.D0.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(md mdVar) {
        this.u0 = mdVar;
    }

    public void setCoroutineContext(xq1 xq1Var) {
        this.k0 = xq1Var;
    }

    public final void setFrameEndScheduler$ui(kc4 kc4Var) {
        this.b0 = kc4Var;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.T0 = j;
    }

    public final void setOnReadyForComposition(z83 z83Var) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.w1) {
            z83Var.n(getComposeViewContext());
        } else {
            this.W0 = z83Var;
        }
    }

    public final void setPlayNavigationSoundEffect$ui(n93 n93Var) {
        this.r1 = n93Var;
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m17setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(vu3 vu3Var) {
        this.a0 = vu3Var;
    }

    public void setUncaughtExceptionHandler(f86 f86Var) {
        this.M0.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final boolean t(int i) {
        if (i != 7 && i != 8) {
            Integer numC = h43.c(i);
            if (numC == null) {
                throw uq1.f("Invalid focus direction");
            }
            int iIntValue = numC.intValue();
            b53 b53VarF = ((n43) getFocusOwner()).f();
            if (b53VarF == null) {
                ev2.r("findNextViewInEmbeddedView called when owner does not have anything focused.");
                return false;
            }
            Integer numC2 = h43.c(i);
            if (numC2 == null) {
                throw uq1.f("Invalid focus direction");
            }
            int iIntValue2 = numC2.intValue();
            zt7 zt7Var = x99.h(b53VarF).i0;
            View interopView = zt7Var != null ? zt7Var.getInteropView() : null;
            View viewFindFocus = findFocus();
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            rootView.getClass();
            View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindFocus, iIntValue2);
            if (viewFindNextFocus == null || interopView == null || !hd.a(interopView, viewFindNextFocus)) {
                viewFindNextFocus = null;
            }
            if (viewFindNextFocus != null) {
                return h43.b(viewFindNextFocus, Integer.valueOf(iIntValue), null);
            }
        }
        return false;
    }

    public final void u() {
        yx4 yx4Var;
        Object[] objArr;
        if (this.H0) {
            xw6 xw6Var = getSnapshotObserver().a;
            p75 p75Var = new p75(16);
            synchronized (xw6Var.g) {
                try {
                    ty4 ty4Var = xw6Var.f;
                    int i = ty4Var.W;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        objArr = ty4Var.U;
                        if (i2 >= i) {
                            break;
                        }
                        ww6 ww6Var = (ww6) objArr[i2];
                        ww6Var.d(p75Var);
                        if (!ww6Var.f.j()) {
                            i3++;
                        } else if (i3 > 0) {
                            Object[] objArr2 = ty4Var.U;
                            objArr2[i2 - i3] = objArr2[i2];
                        }
                        i2++;
                    }
                    int i4 = i - i3;
                    Arrays.fill(objArr, i4, i, (Object) null);
                    ty4Var.W = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.H0 = false;
        }
        wi wiVar = this.J0;
        if (wiVar != null) {
            d(wiVar);
        }
        qb qbVarM19getAutofillManager = m19getAutofillManager();
        if (qbVarM19getAutofillManager != null) {
            mx4 mx4Var = qbVarM19getAutofillManager.b0;
            if (mx4Var.d == 0 && qbVarM19getAutofillManager.c0) {
                qbVarM19getAutofillManager.U.O().commit();
                qbVarM19getAutofillManager.c0 = false;
            }
            if (mx4Var.d != 0) {
                qbVarM19getAutofillManager.c0 = true;
            }
        }
        while (this.j1.j() && this.j1.g(0) != null) {
            int i5 = this.j1.b;
            int i6 = 0;
            while (true) {
                yx4Var = this.j1;
                if (i6 < i5) {
                    x83 x83Var = (x83) yx4Var.g(i6);
                    this.j1.o(i6, null);
                    if (x83Var != null) {
                        x83Var.c();
                    }
                    i6++;
                }
            }
            yx4Var.m(0, i5);
        }
    }

    public final void v(u64 u64Var) {
        bd bdVar = this.t0;
        bdVar.r0 = true;
        if (bdVar.q()) {
            bdVar.r(u64Var);
        }
        md mdVar = this.u0;
        mdVar.a0 = true;
        if (mdVar.d()) {
            mdVar.b0.c(mm7.a);
        }
    }

    public final void w(u64 u64Var, boolean z, boolean z2, boolean z3) {
        u64 u64VarU;
        u64 u64VarU2;
        pn4 pn4Var = this.M0;
        if (!z) {
            if (pn4Var.r(u64Var, z2) && z3) {
                E(u64Var);
                return;
            }
            return;
        }
        ic1 ic1Var = pn4Var.b;
        u64 u64Var2 = u64Var.b0;
        y64 y64Var = u64Var.A0;
        if (u64Var2 == null) {
            vv3.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iOrdinal = y64Var.d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    ev2.m();
                    return;
                }
                if (!y64Var.e || z2) {
                    y64Var.e = true;
                    y64Var.p.p0 = true;
                    if (u64Var.K0) {
                        return;
                    }
                    if ((oz3.d(u64Var.K(), Boolean.TRUE) || pn4.i(u64Var)) && ((u64VarU = u64Var.u()) == null || !u64VarU.A0.e)) {
                        ic1Var.g(u64Var, b04.U);
                    } else if ((u64Var.J() || pn4.j(u64Var)) && ((u64VarU2 = u64Var.u()) == null || !u64VarU2.q())) {
                        ic1Var.g(u64Var, b04.W);
                    }
                    if (pn4Var.d || !z3) {
                        return;
                    }
                    E(u64Var);
                    return;
                }
                return;
            }
        }
        pn4Var.h.c(new on4(u64Var, true, z2));
    }

    public final void x(u64 u64Var, boolean z, boolean z2) {
        y64 y64Var = u64Var.A0;
        b04 b04Var = b04.X;
        pn4 pn4Var = this.M0;
        if (!z) {
            pn4Var.getClass();
            int iOrdinal = y64Var.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                ev2.m();
                return;
            }
            u64 u64VarU = u64Var.u();
            boolean z3 = u64VarU == null || u64VarU.J();
            if (!z2) {
                if (u64Var.q()) {
                    return;
                }
                if (u64Var.p() && u64Var.J() == z3 && u64Var.J() == y64Var.p.o0) {
                    return;
                }
            }
            rn4 rn4Var = y64Var.p;
            rn4Var.q0 = true;
            rn4Var.r0 = true;
            if (!u64Var.K0 && rn4Var.o0 && z3) {
                if ((u64VarU == null || !u64VarU.p()) && (u64VarU == null || !u64VarU.q())) {
                    pn4Var.b.g(u64Var, b04Var);
                }
                if (pn4Var.d) {
                    return;
                }
                E(null);
                return;
            }
            return;
        }
        ic1 ic1Var = pn4Var.b;
        int iOrdinal2 = y64Var.d.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                return;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 == 3) {
                    return;
                }
                if (iOrdinal2 != 4) {
                    ev2.m();
                    return;
                }
            }
        }
        if ((y64Var.e || y64Var.f) && !z2) {
            return;
        }
        y64Var.f = true;
        y64Var.g = true;
        rn4 rn4Var2 = y64Var.p;
        rn4Var2.q0 = true;
        rn4Var2.r0 = true;
        if (u64Var.K0) {
            return;
        }
        u64 u64VarU2 = u64Var.u();
        if (oz3.d(u64Var.K(), Boolean.TRUE) && ((u64VarU2 == null || !u64VarU2.A0.e) && (u64VarU2 == null || !u64VarU2.A0.f))) {
            ic1Var.g(u64Var, b04.V);
        } else if (u64Var.J() && ((u64VarU2 == null || !u64VarU2.p()) && (u64VarU2 == null || !u64VarU2.q()))) {
            ic1Var.g(u64Var, b04Var);
        }
        if (pn4Var.d) {
            return;
        }
        E(null);
    }

    public final void y() {
        bd bdVar = this.t0;
        bdVar.r0 = true;
        Handler handler = bdVar.X.getHandler();
        if (bdVar.q() && !bdVar.C0 && handler != null) {
            bdVar.C0 = true;
            handler.post(bdVar.E0);
        }
        md mdVar = this.u0;
        mdVar.a0 = true;
        Handler handler2 = mdVar.U.getHandler();
        if (!mdVar.d() || mdVar.g0 || handler2 == null) {
            return;
        }
        mdVar.g0 = true;
        handler2.post(mdVar.h0);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ae  */
    public final void z(ViewStructure viewStructure) {
        qb qbVarM19getAutofillManager = m19getAutofillManager();
        if (qbVarM19getAutofillManager != null) {
            u64 u64Var = qbVarM19getAutofillManager.V.a;
            AutofillId autofillId = qbVarM19getAutofillManager.a0;
            String str = qbVarM19getAutofillManager.Y;
            z16 z16Var = qbVarM19getAutofillManager.X;
            ph9.b(viewStructure, u64Var, autofillId, str, z16Var);
            Object[] objArr = a95.a;
            yx4 yx4Var = new yx4(2);
            yx4Var.a(u64Var);
            yx4Var.a(viewStructure);
            while (yx4Var.j()) {
                Object objL = yx4Var.l(yx4Var.b - 1);
                objL.getClass();
                ViewStructure viewStructure2 = (ViewStructure) objL;
                Object objL2 = yx4Var.l(yx4Var.b - 1);
                objL2.getClass();
                wx4 wx4Var = (wx4) ((u64) objL2).n();
                int i = ((ty4) wx4Var.V).W;
                for (int i2 = 0; i2 < i; i2++) {
                    u64 u64Var2 = (u64) wx4Var.get(i2);
                    if (!u64Var2.K0 && u64Var2.I() && u64Var2.J()) {
                        nk6 nk6VarW = u64Var2.w();
                        if (nk6VarW != null) {
                            hy4 hy4Var = nk6VarW.U;
                            if (hy4Var.b(mk6.g) || hy4Var.b(mk6.h) || hy4Var.b(wk6.r) || hy4Var.b(wk6.s) || (Build.VERSION.SDK_INT >= 34 && hy4Var.b(yr9.c))) {
                                ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                ph9.b(viewStructureNewChild, u64Var2, autofillId, str, z16Var);
                                yx4Var.a(u64Var2);
                                yx4Var.a(viewStructureNewChild);
                            } else {
                                yx4Var.a(u64Var2);
                                yx4Var.a(viewStructure2);
                            }
                        } else {
                            yx4Var.a(u64Var2);
                            yx4Var.a(viewStructure2);
                        }
                    }
                }
            }
        }
        pb autofill = getAutofill();
        if (autofill != null) {
            sx sxVar = autofill.b;
            LinkedHashMap linkedHashMap = sxVar.a;
            LinkedHashMap linkedHashMap2 = sxVar.a;
            if (linkedHashMap.isEmpty()) {
                return;
            }
            int iAddChildCount = viewStructure.addChildCount(linkedHashMap2.size());
            Iterator it = linkedHashMap2.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                int iIntValue = ((Number) entry.getKey()).intValue();
                if (entry.getValue() != null) {
                    e83.s();
                    return;
                }
                ViewStructure viewStructureNewChild2 = viewStructure.newChild(iAddChildCount);
                viewStructureNewChild2.setAutofillId(autofill.c, iIntValue);
                viewStructureNewChild2.setId(iIntValue, autofill.a.getContext().getPackageName(), null, null);
                viewStructureNewChild2.setAutofillType(1);
                throw null;
            }
        }
    }

    public pb getAutofill() {
        return this.F0;
    }

    /* JADX INFO: renamed from: getAutofillManager, reason: merged with bridge method [inline-methods] */
    public qb m19getAutofillManager() {
        return this.G0;
    }

    /* JADX INFO: renamed from: getDragAndDropManager, reason: merged with bridge method [inline-methods] */
    public ee m20getDragAndDropManager() {
        return this.l0;
    }

    public lx4 getLayoutNodes() {
        return this.q0;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public void setShowLayoutBounds(boolean z) {
    }

    public final void setUncaughtExceptionHandler$ui(f86 f86Var) {
    }

    @jc2
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    public static /* synthetic */ void getPlayNavigationSoundEffect$ui$annotations() {
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m15getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    @jc2
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    public g86 getRootForTest() {
        return this;
    }

    public View getView() {
        return this;
    }
}
