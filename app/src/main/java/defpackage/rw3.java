package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.WindowInsetsAnimation;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rw3 extends r51 implements Runnable, va5, View.OnAttachStateChangeListener {
    public boolean V;
    public int W;
    public az7 X;
    public final hy4 Y;
    public final gi5 Z;
    public final yx4 a0;
    public final tw6 b0;

    public rw3() {
        super(1);
        hy4 hy4Var = new hy4(9);
        ez7.a.getClass();
        hy4Var.m(dz7.b, new tz7("caption bar"));
        hy4Var.m(dz7.c, new tz7("display cutout"));
        hy4Var.m(dz7.d, new tz7("ime"));
        hy4Var.m(dz7.e, new tz7("mandatory system gestures"));
        hy4Var.m(dz7.f, new tz7("navigation bars"));
        hy4Var.m(dz7.g, new tz7("status bars"));
        hy4Var.m(dz7.h, new tz7("system gestures"));
        hy4Var.m(dz7.i, new tz7("tappable element"));
        hy4Var.m(dz7.j, new tz7("waterfall"));
        this.Y = hy4Var;
        this.Z = new gi5(0);
        this.a0 = new yx4(4);
        this.b0 = new tw6();
    }

    @Override // defpackage.r51
    public final void a(hy7 hy7Var) {
        boolean z = false;
        this.V = false;
        int typeMask = ((WindowInsetsAnimation) hy7Var.a.V).getTypeMask();
        this.W &= ~typeMask;
        this.X = null;
        ez7 ez7Var = (ez7) gz7.a.b(typeMask);
        if (ez7Var != null) {
            Object objG = this.Y.g(ez7Var);
            objG.getClass();
            tz7 tz7Var = (tz7) objG;
            tz7Var.c.k(0.0f);
            tz7Var.e.k(1.0f);
            tz7Var.d.j(0L);
            tz7Var.c.k(0.0f);
            tz7Var.b.setValue(Boolean.FALSE);
            tz7Var.j = -1L;
            tz7Var.k = -1L;
            gi5 gi5Var = this.Z;
            gi5Var.i(gi5Var.a() + 1);
            synchronized (iw6.c) {
                iy4 iy4Var = iw6.j.h;
                if (iy4Var != null && iy4Var.h()) {
                    z = true;
                }
            }
            if (z) {
                iw6.a();
            }
        }
    }

    @Override // defpackage.r51
    public final void b(hy7 hy7Var) {
        this.V = true;
    }

    @Override // defpackage.r51
    public final az7 c(az7 az7Var, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            hy7 hy7Var = (hy7) list.get(i);
            ez7 ez7Var = (ez7) gz7.a.b(((WindowInsetsAnimation) hy7Var.a.V).getTypeMask());
            if (ez7Var != null) {
                Object objG = this.Y.g(ez7Var);
                objG.getClass();
                tz7 tz7Var = (tz7) objG;
                if (((Boolean) tz7Var.b.getValue()).booleanValue()) {
                    zw7 zw7Var = hy7Var.a;
                    WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) zw7Var.V;
                    WindowInsetsAnimation windowInsetsAnimation2 = (WindowInsetsAnimation) zw7Var.V;
                    tz7Var.c.k(windowInsetsAnimation.getInterpolatedFraction());
                    tz7Var.e.k(windowInsetsAnimation2.getAlpha());
                    tz7Var.d.j(windowInsetsAnimation2.getDurationMillis());
                }
            }
        }
        e(az7Var);
        return az7Var;
    }

    @Override // defpackage.r51
    public final e26 d(hy7 hy7Var, e26 e26Var) {
        az7 az7Var = this.X;
        boolean z = false;
        this.V = false;
        this.X = null;
        if (((WindowInsetsAnimation) hy7Var.a.V).getDurationMillis() > 0 && az7Var != null) {
            int typeMask = ((WindowInsetsAnimation) hy7Var.a.V).getTypeMask();
            this.W |= typeMask;
            ez7 ez7Var = (ez7) gz7.a.b(typeMask);
            if (ez7Var != null) {
                Object objG = this.Y.g(ez7Var);
                objG.getClass();
                tz7 tz7Var = (tz7) objG;
                ow3 ow3VarI = az7Var.a.i(typeMask);
                long j = (((long) ow3VarI.a) << 48) | (((long) ow3VarI.b) << 32) | (((long) ow3VarI.c) << 16) | ((long) ow3VarI.d);
                long j2 = tz7Var.h;
                if (!ln8.g(j, j2)) {
                    tz7Var.j = j2;
                    tz7Var.k = j;
                    tz7Var.b.setValue(Boolean.TRUE);
                    zw7 zw7Var = hy7Var.a;
                    tz7Var.c.k(((WindowInsetsAnimation) zw7Var.V).getInterpolatedFraction());
                    tz7Var.e.k(((WindowInsetsAnimation) zw7Var.V).getAlpha());
                    tz7Var.d.j(((WindowInsetsAnimation) zw7Var.V).getDurationMillis());
                    gi5 gi5Var = this.Z;
                    gi5Var.i(gi5Var.a() + 1);
                    synchronized (iw6.c) {
                        iy4 iy4Var = iw6.j.h;
                        if (iy4Var != null && iy4Var.h()) {
                            z = true;
                        }
                    }
                    if (z) {
                        iw6.a();
                        return e26Var;
                    }
                }
            }
        }
        return e26Var;
    }

    public final void e(az7 az7Var) {
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        boolean z5;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        Object[] objArr2;
        int i;
        lx4 lx4Var = gz7.a;
        int[] iArr2 = lx4Var.b;
        Object[] objArr3 = lx4Var.c;
        long[] jArr2 = lx4Var.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i2 = 0;
            z2 = false;
            z3 = false;
            c = 16;
            c2 = ' ';
            while (true) {
                long j2 = jArr2[i2];
                z = true;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    c3 = '0';
                    while (i5 < i4) {
                        if ((j2 & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr2[i6];
                            ez7 ez7Var = (ez7) objArr3[i6];
                            ow3 ow3VarI = az7Var.a.i(i7);
                            long j3 = (((long) ow3VarI.a) << 48) | (((long) ow3VarI.b) << 32) | (((long) ow3VarI.c) << 16) | ((long) ow3VarI.d);
                            Object objG = this.Y.g(ez7Var);
                            objG.getClass();
                            tz7 tz7Var = (tz7) objG;
                            if (!ln8.g(j3, tz7Var.h)) {
                                tz7Var.h = j3;
                                z2 = true;
                                if (!ln8.g(j3, 0L)) {
                                    z3 = true;
                                }
                            }
                            if (i7 != 8) {
                                ow3 ow3VarJ = az7Var.a.j(i7);
                                objArr2 = objArr3;
                                long j4 = (((long) ow3VarJ.b) << 32) | (((long) ow3VarJ.a) << 48) | (((long) ow3VarJ.c) << 16) | ((long) ow3VarJ.d);
                                if (!ln8.g(tz7Var.i, j4)) {
                                    tz7Var.i = j4;
                                    z2 = true;
                                    if (!ln8.g(j4, 0L)) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            tz7Var.a.setValue(Boolean.valueOf(az7Var.a.u(i7)));
                            i = 8;
                        } else {
                            objArr2 = objArr3;
                            i = i3;
                        }
                        j2 >>= i;
                        i5++;
                        i3 = i;
                        objArr3 = objArr2;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    c3 = '0';
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                objArr3 = objArr;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        } else {
            c = 16;
            c2 = ' ';
            z = true;
            c3 = '0';
            z2 = false;
            z3 = false;
        }
        bf2 bf2VarH = az7Var.a.h();
        if (bf2VarH == null) {
            j = 0;
        } else {
            ow3 ow3VarB = ow3.b(bf2VarH.a.getWaterfallInsets());
            j = (((long) ow3VarB.a) << c3) | (((long) ow3VarB.b) << c2) | (((long) ow3VarB.c) << c) | ((long) ow3VarB.d);
        }
        hy4 hy4Var = this.Y;
        ez7.a.getClass();
        Object objG2 = hy4Var.g(dz7.j);
        objG2.getClass();
        tz7 tz7Var2 = (tz7) objG2;
        tz7Var2.a.setValue(Boolean.valueOf(!ln8.g(j, 0L)));
        if (!ln8.g(tz7Var2.h, j)) {
            tz7Var2.h = j;
            tz7Var2.i = j;
            z2 = z;
            if (!ln8.g(j, 0L)) {
                z3 = z2;
            }
        }
        if (bf2VarH == null) {
            yx4 yx4Var = this.a0;
            if (yx4Var.b > 0) {
                yx4Var.d();
                this.b0.clear();
                z2 = z;
            }
        } else {
            List<Rect> boundingRects = bf2VarH.a.getBoundingRects();
            int size = boundingRects.size();
            yx4 yx4Var2 = this.a0;
            if (size < yx4Var2.b) {
                yx4Var2.m(boundingRects.size(), this.a0.b);
                this.b0.h(boundingRects.size(), this.b0.size());
                z2 = z;
            } else {
                int size2 = boundingRects.size() - this.a0.b;
                int i8 = 0;
                while (i8 < size2) {
                    yx4 yx4Var3 = this.a0;
                    yx4Var3.a(a5a.k(boundingRects.get(yx4Var3.b)));
                    this.b0.add(new cw3(kq5.n("display cutout rect ", this.a0.b)));
                    i8++;
                    z2 = z;
                }
            }
            int size3 = boundingRects.size();
            for (int i9 = 0; i9 < size3; i9++) {
                Rect rect = boundingRects.get(i9);
                oy4 oy4Var = (oy4) this.a0.g(i9);
                if (!oz3.d(oy4Var.getValue(), rect)) {
                    oy4Var.setValue(rect);
                    z2 = z;
                }
            }
            if (!boundingRects.isEmpty()) {
                z3 = z;
            }
        }
        if ((z3 || this.Z.a() != 0) && z2) {
            gi5 gi5Var = this.Z;
            gi5Var.i(gi5Var.a() + 1);
            synchronized (iw6.c) {
                iy4 iy4Var = iw6.j.h;
                z4 = (iy4Var == null || iy4Var.h() != (z5 = z)) ? false : z5;
            }
            if (z4) {
                iw6.a();
            }
        }
    }

    @Override // defpackage.va5
    public final az7 f(View view, az7 az7Var) {
        if (this.V) {
            this.X = az7Var;
            return az7Var;
        }
        if (this.W == 0) {
            e(az7Var);
        }
        return az7Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = vt7.a;
        qt7.b(view, this);
        vt7.d(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = vt7.a;
        qt7.b(view, null);
        view.setWindowInsetsAnimationCallback(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.V) {
            this.W = 0;
            this.V = false;
            az7 az7Var = this.X;
            if (az7Var != null) {
                e(az7Var);
                this.X = null;
            }
        }
    }
}
