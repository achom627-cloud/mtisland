package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vo extends io implements up4, LayoutInflater.Factory2 {
    public static final rs6 a1 = new rs6(0);
    public static final int[] b1 = {R.attr.windowBackground};
    public static final boolean c1 = !"robolectric".equals(Build.FINGERPRINT);
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public uo[] E0;
    public uo F0;
    public boolean G0;
    public boolean H0;
    public boolean I0;
    public boolean J0;
    public Configuration K0;
    public final int L0;
    public int M0;
    public int N0;
    public boolean O0;
    public ro P0;
    public ro Q0;
    public boolean R0;
    public int S0;
    public boolean U0;
    public Rect V0;
    public Rect W0;
    public kq X0;
    public OnBackInvokedDispatcher Y0;
    public OnBackInvokedCallback Z0;
    public final Object d0;
    public final Context e0;
    public Window f0;
    public qo g0;
    public cy7 h0;
    public f47 i0;
    public CharSequence j0;
    public ActionBarOverlayLayout k0;
    public ko l0;
    public lo m0;
    public n3 n0;
    public ActionBarContextView o0;
    public PopupWindow p0;
    public jo q0;
    public boolean s0;
    public ViewGroup t0;
    public TextView u0;
    public View v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;
    public mu7 r0 = null;
    public final jo T0 = new jo(this, 0);

    public vo(Context context, Window window, zn znVar, Object obj) {
        vn vnVar = null;
        this.L0 = -100;
        this.e0 = context;
        this.d0 = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof vn)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    vnVar = (vn) context;
                    break;
                }
            }
            if (vnVar != null) {
                this.L0 = ((vo) vnVar.p()).L0;
            }
        }
        if (this.L0 == -100) {
            String name = this.d0.getClass().getName();
            rs6 rs6Var = a1;
            Integer num = (Integer) rs6Var.get(name);
            if (num != null) {
                this.L0 = num.intValue();
                rs6Var.remove(this.d0.getClass().getName());
            }
        }
        if (window != null) {
            s(window);
        }
        yo.c();
    }

    public static lf4 t(Context context) {
        lf4 lf4Var;
        lf4 lf4Var2;
        if (Build.VERSION.SDK_INT >= 33 || (lf4Var = io.W) == null) {
            return null;
        }
        lf4 lf4VarB = oo.b(context.getApplicationContext().getResources().getConfiguration());
        if (lf4Var.a.a.isEmpty()) {
            lf4Var2 = lf4.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < lf4VarB.c() + lf4Var.c()) {
                Locale localeB = i < lf4Var.c() ? lf4Var.b(i) : lf4VarB.b(i - lf4Var.c());
                if (localeB != null) {
                    linkedHashSet.add(localeB);
                }
                i++;
            }
            lf4Var2 = new lf4(new mf4(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return lf4Var2.a.a.isEmpty() ? lf4VarB : lf4Var2;
    }

    public static Configuration x(Context context, int i, lf4 lf4Var, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (lf4Var != null) {
            oo.d(configuration2, lf4Var);
        }
        return configuration2;
    }

    public final void A() {
        ViewGroup viewGroup;
        if (this.s0) {
            return;
        }
        Context context = this.e0;
        int[] iArr = iz5.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            ev2.r("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            k(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            k(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            k(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            k(10);
        }
        this.B0 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        B();
        this.f0.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.C0) {
            viewGroup = this.A0 ? (ViewGroup) layoutInflaterFrom.inflate(com.pryshedko.mtisland.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.pryshedko.mtisland.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.B0) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.pryshedko.mtisland.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.z0 = false;
            this.y0 = false;
        } else if (this.y0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.pryshedko.mtisland.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new pp1(context, typedValue.resourceId) : context).inflate(com.pryshedko.mtisland.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(com.pryshedko.mtisland.R.id.decor_content_parent);
            this.k0 = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f0.getCallback());
            if (this.z0) {
                this.k0.j(109);
            }
            if (this.w0) {
                this.k0.j(2);
            }
            if (this.x0) {
                this.k0.j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.y0 + ", windowActionBarOverlay: " + this.z0 + ", android:windowIsFloating: " + this.B0 + ", windowActionModeOverlay: " + this.A0 + ", windowNoTitle: " + this.C0 + " }");
        }
        ko koVar = new ko(this);
        WeakHashMap weakHashMap = vt7.a;
        qt7.b(viewGroup, koVar);
        if (this.k0 == null) {
            this.u0 = (TextView) viewGroup.findViewById(com.pryshedko.mtisland.R.id.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.pryshedko.mtisland.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f0.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f0.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new lo(this));
        this.t0 = viewGroup;
        Object obj = this.d0;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.j0;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.k0;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                cy7 cy7Var = this.h0;
                if (cy7Var != null) {
                    og7 og7Var = (og7) cy7Var.e;
                    if (!og7Var.g) {
                        Toolbar toolbar = og7Var.a;
                        og7Var.h = title;
                        if ((og7Var.b & 8) != 0) {
                            toolbar.setTitle(title);
                            if (og7Var.g) {
                                vt7.c(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.u0;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.t0.findViewById(R.id.content);
        View decorView = this.f0.getDecorView();
        contentFrameLayout2.d0.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.s0 = true;
        uo uoVarD = D(0);
        if (this.J0 || uoVarD.h != null) {
            return;
        }
        F(108);
    }

    public final void B() {
        if (this.f0 == null) {
            Object obj = this.d0;
            if (obj instanceof Activity) {
                s(((Activity) obj).getWindow());
            }
        }
        if (this.f0 != null) {
            return;
        }
        ev2.r("We have not been given a Window");
    }

    public final x1 C(Context context) {
        if (this.P0 == null) {
            if (uu4.Y == null) {
                Context applicationContext = context.getApplicationContext();
                uu4.Y = new uu4(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.P0 = new ro(this, uu4.Y);
        }
        return this.P0;
    }

    public final uo D(int i) {
        uo[] uoVarArr = this.E0;
        if (uoVarArr == null || uoVarArr.length <= i) {
            uo[] uoVarArr2 = new uo[i + 1];
            if (uoVarArr != null) {
                System.arraycopy(uoVarArr, 0, uoVarArr2, 0, uoVarArr.length);
            }
            this.E0 = uoVarArr2;
            uoVarArr = uoVarArr2;
        }
        uo uoVar = uoVarArr[i];
        if (uoVar != null) {
            return uoVar;
        }
        uo uoVar2 = new uo();
        uoVar2.a = i;
        uoVar2.n = false;
        uoVarArr[i] = uoVar2;
        return uoVar2;
    }

    public final void E() {
        A();
        if (this.y0 && this.h0 == null) {
            Object obj = this.d0;
            if (obj instanceof Activity) {
                this.h0 = new cy7((Activity) obj, this.z0);
            } else if (obj instanceof Dialog) {
                this.h0 = new cy7((Dialog) obj);
            }
            cy7 cy7Var = this.h0;
            if (cy7Var != null) {
                cy7Var.d(this.U0);
            }
        }
    }

    public final void F(int i) {
        this.S0 = (1 << i) | this.S0;
        if (this.R0) {
            return;
        }
        View decorView = this.f0.getDecorView();
        WeakHashMap weakHashMap = vt7.a;
        decorView.postOnAnimation(this.T0);
        this.R0 = true;
    }

    public final int G(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            ev2.r("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        if (this.Q0 == null) {
                            this.Q0 = new ro(this, context);
                        }
                        return this.Q0.g();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return C(context).g();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean H() {
        x82 x82Var;
        hg7 hg7Var;
        boolean z = this.G0;
        this.G0 = false;
        uo uoVarD = D(0);
        if (!uoVarD.m) {
            n3 n3Var = this.n0;
            if (n3Var != null) {
                n3Var.a();
                return true;
            }
            E();
            cy7 cy7Var = this.h0;
            if (cy7Var == null || (x82Var = cy7Var.e) == null || (hg7Var = ((og7) x82Var).a.I0) == null || hg7Var.V == null) {
                return false;
            }
            hg7 hg7Var2 = ((og7) x82Var).a.I0;
            zp4 zp4Var = hg7Var2 == null ? null : hg7Var2.V;
            if (zp4Var != null) {
                zp4Var.collapseActionView();
            }
        } else if (!z) {
            w(uoVarD, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0175, code lost:
    
        if (r2.Z.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I(defpackage.uo r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo.I(uo, android.view.KeyEvent):void");
    }

    public final boolean J(uo uoVar, int i, KeyEvent keyEvent) {
        wp4 wp4Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((uoVar.k || K(uoVar, keyEvent)) && (wp4Var = uoVar.h) != null) {
            return wp4Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:79:0x010d  */
    public final boolean K(uo uoVar, KeyEvent keyEvent) {
        wp4 wp4Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        Resources.Theme themeNewTheme;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.J0) {
            boolean z = uoVar.k;
            int i = uoVar.a;
            if (z) {
                return true;
            }
            uo uoVar2 = this.F0;
            if (uoVar2 != null && uoVar2 != uoVar) {
                w(uoVar2, false);
            }
            Window.Callback callback = this.f0.getCallback();
            if (callback != null) {
                uoVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.k0) != null) {
                actionBarOverlayLayout4.k();
                ((og7) actionBarOverlayLayout4.b0).l = true;
            }
            if (uoVar.g == null) {
                wp4 wp4Var2 = uoVar.h;
                if (wp4Var2 == null || uoVar.o) {
                    if (wp4Var2 == null) {
                        Context context = this.e0;
                        if ((i == 0 || i == 108) && this.k0 != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.pryshedko.mtisland.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.pryshedko.mtisland.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.pryshedko.mtisland.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                pp1 pp1Var = new pp1(context, 0);
                                pp1Var.getTheme().setTo(themeNewTheme);
                                context = pp1Var;
                            }
                        }
                        wp4 wp4Var3 = new wp4(context);
                        wp4Var3.e = this;
                        wp4 wp4Var4 = uoVar.h;
                        if (wp4Var3 != wp4Var4) {
                            if (wp4Var4 != null) {
                                wp4Var4.r(uoVar.i);
                            }
                            uoVar.h = wp4Var3;
                            ae4 ae4Var = uoVar.i;
                            if (ae4Var != null) {
                                wp4Var3.b(ae4Var, wp4Var3.a);
                            }
                        }
                        if (uoVar.h != null) {
                            if (z2 && (actionBarOverlayLayout2 = this.k0) != null) {
                                if (this.l0 == null) {
                                    this.l0 = new ko(this);
                                }
                                actionBarOverlayLayout2.l(uoVar.h, this.l0);
                            }
                            uoVar.h.w();
                            if (callback.onCreatePanelMenu(i, uoVar.h)) {
                                uoVar.o = false;
                            } else {
                                wp4Var = uoVar.h;
                                if (wp4Var != null) {
                                    if (wp4Var != null) {
                                        wp4Var.r(uoVar.i);
                                    }
                                    uoVar.h = null;
                                }
                                if (z2 && (actionBarOverlayLayout = this.k0) != null) {
                                    actionBarOverlayLayout.l(null, this.l0);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            if (this.l0 == null) {
                                this.l0 = new ko(this);
                            }
                            actionBarOverlayLayout2.l(uoVar.h, this.l0);
                        }
                        uoVar.h.w();
                        if (callback.onCreatePanelMenu(i, uoVar.h)) {
                            wp4Var = uoVar.h;
                            if (wp4Var != null) {
                                if (wp4Var != null) {
                                    wp4Var.r(uoVar.i);
                                }
                                uoVar.h = null;
                            }
                            if (z2) {
                                actionBarOverlayLayout.l(null, this.l0);
                            }
                        } else {
                            uoVar.o = false;
                        }
                    }
                }
                uoVar.h.w();
                Bundle bundle = uoVar.p;
                if (bundle != null) {
                    uoVar.h.s(bundle);
                    uoVar.p = null;
                }
                if (!callback.onPreparePanel(0, uoVar.g, uoVar.h)) {
                    if (z2 && (actionBarOverlayLayout3 = this.k0) != null) {
                        actionBarOverlayLayout3.l(null, this.l0);
                    }
                    uoVar.h.v();
                    return false;
                }
                uoVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                uoVar.h.v();
            }
            uoVar.k = true;
            uoVar.l = false;
            this.F0 = uoVar;
            return true;
        }
        return false;
    }

    public final void L() {
        if (this.s0) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void M() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.Y0 != null && (D(0).m || this.n0 != null)) {
                z = true;
            }
            if (z && this.Z0 == null) {
                this.Z0 = po.b(this.Y0, this);
            } else {
                if (z || (onBackInvokedCallback = this.Z0) == null) {
                    return;
                }
                po.c(this.Y0, onBackInvokedCallback);
                this.Z0 = null;
            }
        }
    }

    @Override // defpackage.io
    public final void d() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.e0);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof vo) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // defpackage.up4
    public final boolean f(wp4 wp4Var, MenuItem menuItem) {
        uo uoVar;
        Window.Callback callback = this.f0.getCallback();
        if (callback != null && !this.J0) {
            wp4 wp4VarK = wp4Var.k();
            uo[] uoVarArr = this.E0;
            int length = uoVarArr != null ? uoVarArr.length : 0;
            for (int i = 0; i < length; i++) {
                uoVar = uoVarArr[i];
                if (uoVar != null && uoVar.h == wp4VarK) {
                    if (uoVar != null) {
                        return callback.onMenuItemSelected(uoVar.a, menuItem);
                    }
                }
            }
            uoVar = null;
            if (uoVar != null) {
                return callback.onMenuItemSelected(uoVar.a, menuItem);
            }
        }
        return false;
    }

    @Override // defpackage.io
    public final void g() {
        String strF;
        this.H0 = true;
        r(false, true);
        B();
        Object obj = this.d0;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strF = u29.f(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strF = null;
            }
            if (strF != null) {
                cy7 cy7Var = this.h0;
                if (cy7Var == null) {
                    this.U0 = true;
                } else {
                    cy7Var.d(true);
                }
            }
            synchronized (io.b0) {
                io.i(this);
                io.a0.add(new WeakReference(this));
            }
        }
        this.K0 = new Configuration(this.e0.getResources().getConfiguration());
        this.I0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // defpackage.io
    public final void h() {
        if (this.d0 instanceof Activity) {
            synchronized (io.b0) {
                io.i(this);
            }
        }
        if (this.R0) {
            this.f0.getDecorView().removeCallbacks(this.T0);
        }
        this.J0 = true;
        if (this.L0 != -100) {
            Object obj = this.d0;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                a1.put(this.d0.getClass().getName(), Integer.valueOf(this.L0));
            } else {
                a1.remove(this.d0.getClass().getName());
            }
        } else {
            a1.remove(this.d0.getClass().getName());
        }
        ro roVar = this.P0;
        if (roVar != null) {
            roVar.d();
        }
        ro roVar2 = this.Q0;
        if (roVar2 != null) {
            roVar2.d();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.h() != false) goto L20;
     */
    @Override // defpackage.up4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(defpackage.wp4 r6) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo.j(wp4):void");
    }

    @Override // defpackage.io
    public final boolean k(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.C0 && i == 108) {
            return false;
        }
        if (this.y0 && i == 1) {
            this.y0 = false;
        }
        if (i == 1) {
            L();
            this.C0 = true;
            return true;
        }
        if (i == 2) {
            L();
            this.w0 = true;
            return true;
        }
        if (i == 5) {
            L();
            this.x0 = true;
            return true;
        }
        if (i == 10) {
            L();
            this.A0 = true;
            return true;
        }
        if (i == 108) {
            L();
            this.y0 = true;
            return true;
        }
        if (i != 109) {
            return this.f0.requestFeature(i);
        }
        L();
        this.z0 = true;
        return true;
    }

    @Override // defpackage.io
    public final void m(int i) {
        A();
        ViewGroup viewGroup = (ViewGroup) this.t0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.e0).inflate(i, viewGroup);
        this.g0.a(this.f0.getCallback());
    }

    @Override // defpackage.io
    public final void n(View view) {
        A();
        ViewGroup viewGroup = (ViewGroup) this.t0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.g0.a(this.f0.getCallback());
    }

    @Override // defpackage.io
    public final void o(View view, ViewGroup.LayoutParams layoutParams) {
        A();
        ViewGroup viewGroup = (ViewGroup) this.t0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.g0.a(this.f0.getCallback());
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View hpVar;
        View view2 = null;
        if (this.X0 == null) {
            int[] iArr = iz5.j;
            Context context2 = this.e0;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.X0 = new kq();
            } else {
                try {
                    this.X0 = (kq) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.X0 = new kq();
                }
            }
        }
        kq kqVar = this.X0;
        int i = yr7.a;
        kqVar.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iz5.x, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context pp1Var = (resourceId == 0 || ((context instanceof pp1) && ((pp1) context).a == resourceId)) ? context : new pp1(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                hpVar = new hp(pp1Var, attributeSet);
                break;
            case 1:
                hpVar = new bo(pp1Var, attributeSet);
                break;
            case 2:
                hpVar = new ep(pp1Var, attributeSet);
                break;
            case 3:
                hpVar = kqVar.e(pp1Var, attributeSet);
                break;
            case 4:
                hpVar = new cp(pp1Var, attributeSet, com.pryshedko.mtisland.R.attr.imageButtonStyle);
                break;
            case 5:
                hpVar = new ip(pp1Var, attributeSet);
                break;
            case 6:
                hpVar = new up(pp1Var, attributeSet);
                break;
            case 7:
                hpVar = kqVar.d(pp1Var, attributeSet);
                break;
            case 8:
                hpVar = new iq(pp1Var, attributeSet);
                break;
            case 9:
                hpVar = new dp(pp1Var, attributeSet, 0);
                break;
            case 10:
                hpVar = kqVar.a(pp1Var, attributeSet);
                break;
            case 11:
                hpVar = kqVar.c(pp1Var, attributeSet);
                break;
            case 12:
                hpVar = new ap(pp1Var, attributeSet);
                break;
            case 13:
                hpVar = kqVar.b(pp1Var, attributeSet);
                break;
            default:
                hpVar = null;
                break;
        }
        if (hpVar == null && context != pp1Var) {
            Object[] objArr = kqVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = pp1Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = kq.d;
                        if (i2 < 3) {
                            View viewF = kqVar.f(pp1Var, str, strArr[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = kqVar.f(pp1Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            hpVar = view2;
        }
        if (hpVar != null) {
            Context context3 = hpVar.getContext();
            if ((context3 instanceof ContextWrapper) && hpVar.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, kq.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    hpVar.setOnClickListener(new jq(hpVar, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        return hpVar;
    }

    @Override // defpackage.io
    public final void p(CharSequence charSequence) {
        this.j0 = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.k0;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        cy7 cy7Var = this.h0;
        if (cy7Var == null) {
            TextView textView = this.u0;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        og7 og7Var = (og7) cy7Var.e;
        if (og7Var.g) {
            return;
        }
        Toolbar toolbar = og7Var.a;
        og7Var.h = charSequence;
        if ((og7Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (og7Var.g) {
                vt7.c(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00d4  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean r(boolean z, boolean z2) {
        int i;
        boolean z3;
        if (this.J0) {
            return false;
        }
        int i2 = this.L0;
        if (i2 == -100) {
            i2 = io.V;
        }
        Context context = this.e0;
        int iG = G(context, i2);
        lf4 lf4VarT = Build.VERSION.SDK_INT < 33 ? t(context) : null;
        if (!z2 && lf4VarT != null) {
            lf4VarT = oo.b(context.getResources().getConfiguration());
        }
        Configuration configurationX = x(context, iG, lf4VarT, null, false);
        boolean z4 = this.O0;
        boolean z5 = true;
        Object obj = this.d0;
        if (z4 || !(obj instanceof Activity)) {
            this.O0 = true;
            i = this.N0;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), 269221888);
                    if (activityInfo != null) {
                        this.N0 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                    this.N0 = 0;
                }
                this.O0 = true;
                i = this.N0;
            }
        }
        Configuration configuration = this.K0;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i3 = configuration.uiMode & 48;
        int i4 = configurationX.uiMode & 48;
        lf4 lf4VarB = oo.b(configuration);
        lf4 lf4VarB2 = lf4VarT == null ? null : oo.b(configurationX);
        int i5 = i3 != i4 ? 512 : 0;
        if (lf4VarB2 != null && !lf4VarB.equals(lf4VarB2)) {
            i5 |= 8196;
        }
        if (((~i) & i5) != 0 && z && this.H0 && ((c1 || this.I0) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z3 = false;
            } else {
                if ((i5 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationX.getLayoutDirection());
                }
                activity.recreate();
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i5 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i5 & i) == i5;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i4;
            if (lf4VarB2 != null) {
                oo.d(configuration2, lf4VarB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i6 = this.M0;
            if (i6 != 0) {
                context.setTheme(i6);
                context.getTheme().applyStyle(this.M0, true);
            }
            if (z6 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof fc4) {
                    if (((fc4) activity2).i().h.compareTo(sb4.W) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.I0 && !this.J0) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (lf4VarB2 != null) {
            oo.c(oo.b(context.getResources().getConfiguration()));
        }
        if (i2 == 0) {
            C(context).r();
        } else {
            ro roVar = this.P0;
            if (roVar != null) {
                roVar.d();
            }
        }
        ro roVar2 = this.Q0;
        if (i2 == 3) {
            if (roVar2 == null) {
                this.Q0 = new ro(this, context);
            }
            this.Q0.r();
        } else if (roVar2 != null) {
            roVar2.d();
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    public final void s(Window window) {
        Drawable drawableE;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f0 != null) {
            ev2.r("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof qo) {
            ev2.r("AppCompat has already installed itself into the Window");
            return;
        }
        qo qoVar = new qo(this, callback);
        this.g0 = qoVar;
        window.setCallback(qoVar);
        Context context = this.e0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, b1);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableE = null;
        } else {
            yo yoVarA = yo.a();
            synchronized (yoVarA) {
                drawableE = yoVarA.a.e(context, resourceId, true);
            }
        }
        if (drawableE != null) {
            window.setBackgroundDrawable(drawableE);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f0 = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.Y0) != null) {
            return;
        }
        Object obj = this.d0;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.Z0) != null) {
            po.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.Z0 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.Y0 = po.a(activity);
            } else {
                this.Y0 = null;
            }
        } else {
            this.Y0 = null;
        }
        M();
    }

    public final void u(int i, uo uoVar, wp4 wp4Var) {
        if (wp4Var == null) {
            if (uoVar == null && i >= 0) {
                uo[] uoVarArr = this.E0;
                if (i < uoVarArr.length) {
                    uoVar = uoVarArr[i];
                }
            }
            if (uoVar != null) {
                wp4Var = uoVar.h;
            }
        }
        if ((uoVar == null || uoVar.m) && !this.J0) {
            qo qoVar = this.g0;
            Window.Callback callback = this.f0.getCallback();
            qoVar.getClass();
            try {
                qoVar.X = true;
                callback.onPanelClosed(i, wp4Var);
            } finally {
                qoVar.X = false;
            }
        }
    }

    public final void v(wp4 wp4Var) {
        j3 j3Var;
        if (this.D0) {
            return;
        }
        this.D0 = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.k0;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((og7) actionBarOverlayLayout.b0).a.U;
        if (actionMenuView != null && (j3Var = actionMenuView.q0) != null) {
            j3Var.c();
            g3 g3Var = j3Var.n0;
            if (g3Var != null && g3Var.b()) {
                g3Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f0.getCallback();
        if (callback != null && !this.J0) {
            callback.onPanelClosed(108, wp4Var);
        }
        this.D0 = false;
    }

    public final void w(uo uoVar, boolean z) {
        to toVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        j3 j3Var;
        if (z && uoVar.a == 0 && (actionBarOverlayLayout = this.k0) != null) {
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((og7) actionBarOverlayLayout.b0).a.U;
            if (actionMenuView != null && (j3Var = actionMenuView.q0) != null && j3Var.h()) {
                v(uoVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e0.getSystemService("window");
        if (windowManager != null && uoVar.m && (toVar = uoVar.e) != null) {
            windowManager.removeView(toVar);
            if (z) {
                u(uoVar.a, uoVar, null);
            }
        }
        uoVar.k = false;
        uoVar.l = false;
        uoVar.m = false;
        uoVar.f = null;
        uoVar.n = true;
        if (this.F0 == uoVar) {
            this.F0 = null;
        }
        if (uoVar.a == 0) {
            M();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0140 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0115  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    /* JADX WARN: Code duplicated, block: B:95:0x012d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0131  */
    /* JADX WARN: Code duplicated, block: B:99:0x0139  */
    public final boolean y(KeyEvent keyEvent) {
        int keyCode;
        uo uoVarD;
        ActionBarOverlayLayout actionBarOverlayLayout;
        Context context;
        boolean z;
        boolean z2;
        boolean zK;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        j3 j3Var;
        j3 j3Var2;
        j3 j3Var3;
        uo uoVarD2;
        Object obj = this.d0;
        if (((obj instanceof y34) || (obj instanceof c9)) && this.f0.getDecorView() != null) {
            WeakHashMap weakHashMap = vt7.a;
        }
        if (keyEvent.getKeyCode() == 82) {
            qo qoVar = this.g0;
            Window.Callback callback = this.f0.getCallback();
            qoVar.getClass();
            try {
                qoVar.W = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                qoVar.W = false;
                if (!zDispatchKeyEvent) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyEvent.getAction() == 0) {
                        if (keyCode != 4) {
                            this.G0 = (keyEvent.getFlags() & 128) != 0;
                            return false;
                        }
                        if (keyCode == 82) {
                            if (keyEvent.getRepeatCount() == 0) {
                                uoVarD2 = D(0);
                                if (!uoVarD2.m) {
                                    K(uoVarD2, keyEvent);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (keyCode != 4) {
                        if (keyCode == 82) {
                            if (this.n0 == null) {
                                uoVarD = D(0);
                                actionBarOverlayLayout = this.k0;
                                context = this.e0;
                                if (actionBarOverlayLayout != null) {
                                    actionBarOverlayLayout.k();
                                    toolbar = ((og7) actionBarOverlayLayout.b0).a;
                                    if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.U) == null || !actionMenuView.p0 || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                        z = uoVarD.m;
                                        if (!z || uoVarD.l) {
                                            w(uoVarD, true);
                                            z2 = z;
                                        } else {
                                            if (uoVarD.k) {
                                                if (uoVarD.o) {
                                                    uoVarD.k = false;
                                                    zK = K(uoVarD, keyEvent);
                                                } else {
                                                    zK = true;
                                                }
                                                if (zK) {
                                                    I(uoVarD, keyEvent);
                                                    z2 = true;
                                                }
                                            }
                                            z2 = false;
                                        }
                                    } else {
                                        ActionBarOverlayLayout actionBarOverlayLayout2 = this.k0;
                                        actionBarOverlayLayout2.k();
                                        ActionMenuView actionMenuView2 = ((og7) actionBarOverlayLayout2.b0).a.U;
                                        if (actionMenuView2 == null || (j3Var2 = actionMenuView2.q0) == null || !j3Var2.h()) {
                                            if (!this.J0 && K(uoVarD, keyEvent)) {
                                                ActionBarOverlayLayout actionBarOverlayLayout3 = this.k0;
                                                actionBarOverlayLayout3.k();
                                                ActionMenuView actionMenuView3 = ((og7) actionBarOverlayLayout3.b0).a.U;
                                                if (actionMenuView3 != null && (j3Var = actionMenuView3.q0) != null && j3Var.l()) {
                                                    z2 = true;
                                                }
                                            }
                                            z2 = false;
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout4 = this.k0;
                                            actionBarOverlayLayout4.k();
                                            ActionMenuView actionMenuView4 = ((og7) actionBarOverlayLayout4.b0).a.U;
                                            if (actionMenuView4 == null || (j3Var3 = actionMenuView4.q0) == null || !j3Var3.c()) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    z = uoVarD.m;
                                    if (z) {
                                    }
                                    w(uoVarD, true);
                                    z2 = z;
                                }
                                if (z2) {
                                    audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (H()) {
                        return false;
                    }
                }
            } catch (Throwable th) {
                qoVar.W = false;
                throw th;
            }
        } else {
            keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    this.G0 = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        uoVarD2 = D(0);
                        if (!uoVarD2.m) {
                            K(uoVarD2, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.n0 == null) {
                        uoVarD = D(0);
                        actionBarOverlayLayout = this.k0;
                        context = this.e0;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.k();
                            toolbar = ((og7) actionBarOverlayLayout.b0).a;
                            if (toolbar.getVisibility() == 0) {
                                z = uoVarD.m;
                                if (z) {
                                }
                                w(uoVarD, true);
                                z2 = z;
                            } else {
                                z = uoVarD.m;
                                if (z) {
                                }
                                w(uoVarD, true);
                                z2 = z;
                            }
                        } else {
                            z = uoVarD.m;
                            if (z) {
                            }
                            w(uoVarD, true);
                            z2 = z;
                        }
                        if (z2) {
                            audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                            if (audioManager != null) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                            Log.w("AppCompatDelegate", "Couldn't get audio manager");
                            return true;
                        }
                    }
                }
                return false;
            }
            if (H()) {
                return false;
            }
        }
        return true;
    }

    public final void z(int i) {
        uo uoVarD = D(i);
        if (uoVarD.h != null) {
            Bundle bundle = new Bundle();
            uoVarD.h.t(bundle);
            if (bundle.size() > 0) {
                uoVarD.p = bundle;
            }
            uoVarD.h.w();
            uoVarD.h.clear();
        }
        uoVarD.o = true;
        uoVarD.n = true;
        if ((i == 108 || i == 0) && this.k0 != null) {
            uo uoVarD2 = D(0);
            uoVarD2.k = false;
            K(uoVarD2, null);
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
