package defpackage;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vn extends ui1 implements zn {
    public boolean r0;
    public boolean s0;
    public vo u0;
    public final i86 p0 = new i86(28, new g73(this));
    public final ic4 q0 = new ic4(this, true);
    public boolean t0 = true;

    public vn() {
        ((e26) this.X.W).s("android:support:lifecycle", new pi1(2, this));
        final int i = 0;
        this.d0.add(new on1(this) { // from class: f73
            public final /* synthetic */ vn b;

            {
                this.b = this;
            }

            @Override // defpackage.on1
            public final void accept(Object obj) {
                int i2 = i;
                vn vnVar = this.b;
                switch (i2) {
                    case 0:
                        vnVar.p0.q();
                        break;
                    default:
                        vnVar.p0.q();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.f0.add(new on1(this) { // from class: f73
            public final /* synthetic */ vn b;

            {
                this.b = this;
            }

            @Override // defpackage.on1
            public final void accept(Object obj) {
                int i3 = i2;
                vn vnVar = this.b;
                switch (i3) {
                    case 0:
                        vnVar.p0.q();
                        break;
                    default:
                        vnVar.p0.q();
                        break;
                }
            }
        });
        k(new qi1(this, 1));
        ((e26) this.X.W).s("androidx:appcompat", new tn(this));
        k(new un(this, 0));
    }

    public static boolean q(r73 r73Var) {
        boolean zQ = false;
        for (e73 e73Var : r73Var.c.z()) {
            if (e73Var != null) {
                g73 g73Var = e73Var.m0;
                if ((g73Var == null ? null : g73Var.Z) != null) {
                    zQ |= q(e73Var.g());
                }
                if (e73Var.F0.h.compareTo(sb4.X) >= 0) {
                    e73Var.F0.g(sb4.W);
                    zQ = true;
                }
            }
        }
        return zQ;
    }

    @Override // defpackage.ui1, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l();
        vo voVar = (vo) p();
        voVar.A();
        ((ViewGroup) voVar.t0.findViewById(R.id.content)).addView(view, layoutParams);
        voVar.g0.a(voVar.f0.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:68:0x0116  */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:74:0x0134  */
    /* JADX WARN: Code duplicated, block: B:77:0x0143  */
    /* JADX WARN: Code duplicated, block: B:80:0x014e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0156  */
    /* JADX WARN: Code duplicated, block: B:86:0x015e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0166  */
    /* JADX WARN: Code duplicated, block: B:93:0x017d  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        Configuration configuration2;
        pp1 pp1Var;
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        vo voVar = (vo) p();
        voVar.H0 = true;
        int i41 = voVar.L0;
        if (i41 == -100) {
            i41 = io.V;
        }
        int iG = voVar.G(context, i41);
        if (io.e(context)) {
            io.q(context);
        }
        lf4 lf4VarT = vo.t(context);
        Configuration configuration3 = null;
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(vo.x(context, iG, lf4VarT, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof pp1) {
                    try {
                        ((pp1) context).a(vo.x(context, iG, lf4VarT, null, false));
                    } catch (IllegalStateException unused2) {
                        if (vo.c1) {
                            Configuration configuration4 = new Configuration();
                            configuration4.uiMode = -1;
                            configuration4.fontScale = 0.0f;
                            configuration = context.createConfigurationContext(configuration4).getResources().getConfiguration();
                            configuration2 = context.getResources().getConfiguration();
                            configuration.uiMode = configuration2.uiMode;
                            if (!configuration.equals(configuration2)) {
                                configuration3 = new Configuration();
                                configuration3.fontScale = 0.0f;
                                if (configuration.diff(configuration2) != 0) {
                                    f = configuration.fontScale;
                                    f2 = configuration2.fontScale;
                                    if (f != f2) {
                                        configuration3.fontScale = f2;
                                    }
                                    i = configuration.mcc;
                                    i2 = configuration2.mcc;
                                    if (i != i2) {
                                        configuration3.mcc = i2;
                                    }
                                    i3 = configuration.mnc;
                                    i4 = configuration2.mnc;
                                    if (i3 != i4) {
                                        configuration3.mnc = i4;
                                    }
                                    oo.a(configuration, configuration2, configuration3);
                                    i5 = configuration.touchscreen;
                                    i6 = configuration2.touchscreen;
                                    if (i5 != i6) {
                                        configuration3.touchscreen = i6;
                                    }
                                    i7 = configuration.keyboard;
                                    i8 = configuration2.keyboard;
                                    if (i7 != i8) {
                                        configuration3.keyboard = i8;
                                    }
                                    i9 = configuration.keyboardHidden;
                                    i10 = configuration2.keyboardHidden;
                                    if (i9 != i10) {
                                        configuration3.keyboardHidden = i10;
                                    }
                                    i11 = configuration.navigation;
                                    i12 = configuration2.navigation;
                                    if (i11 != i12) {
                                        configuration3.navigation = i12;
                                    }
                                    i13 = configuration.navigationHidden;
                                    i14 = configuration2.navigationHidden;
                                    if (i13 != i14) {
                                        configuration3.navigationHidden = i14;
                                    }
                                    i15 = configuration.orientation;
                                    i16 = configuration2.orientation;
                                    if (i15 != i16) {
                                        configuration3.orientation = i16;
                                    }
                                    i17 = configuration.screenLayout & 15;
                                    i18 = configuration2.screenLayout & 15;
                                    if (i17 != i18) {
                                        configuration3.screenLayout |= i18;
                                    }
                                    i19 = configuration.screenLayout & 192;
                                    i20 = configuration2.screenLayout & 192;
                                    if (i19 != i20) {
                                        configuration3.screenLayout |= i20;
                                    }
                                    i21 = configuration.screenLayout & 48;
                                    i22 = configuration2.screenLayout & 48;
                                    if (i21 != i22) {
                                        configuration3.screenLayout |= i22;
                                    }
                                    i23 = configuration.screenLayout & 768;
                                    i24 = configuration2.screenLayout & 768;
                                    if (i23 != i24) {
                                        configuration3.screenLayout |= i24;
                                    }
                                    i25 = configuration.colorMode & 3;
                                    i26 = configuration2.colorMode & 3;
                                    if (i25 != i26) {
                                        configuration3.colorMode |= i26;
                                    }
                                    i27 = configuration.colorMode & 12;
                                    i28 = configuration2.colorMode & 12;
                                    if (i27 != i28) {
                                        configuration3.colorMode |= i28;
                                    }
                                    i29 = configuration.uiMode & 15;
                                    i30 = configuration2.uiMode & 15;
                                    if (i29 != i30) {
                                        configuration3.uiMode |= i30;
                                    }
                                    i31 = configuration.uiMode & 48;
                                    i32 = configuration2.uiMode & 48;
                                    if (i31 != i32) {
                                        configuration3.uiMode |= i32;
                                    }
                                    i33 = configuration.screenWidthDp;
                                    i34 = configuration2.screenWidthDp;
                                    if (i33 != i34) {
                                        configuration3.screenWidthDp = i34;
                                    }
                                    i35 = configuration.screenHeightDp;
                                    i36 = configuration2.screenHeightDp;
                                    if (i35 != i36) {
                                        configuration3.screenHeightDp = i36;
                                    }
                                    i37 = configuration.smallestScreenWidthDp;
                                    i38 = configuration2.smallestScreenWidthDp;
                                    if (i37 != i38) {
                                        configuration3.smallestScreenWidthDp = i38;
                                    }
                                    i39 = configuration.densityDpi;
                                    i40 = configuration2.densityDpi;
                                    if (i39 != i40) {
                                        configuration3.densityDpi = i40;
                                    }
                                }
                            }
                            Configuration configurationX = vo.x(context, iG, lf4VarT, configuration3, true);
                            pp1Var = new pp1(context, com.pryshedko.mtisland.R.style.Theme_AppCompat_Empty);
                            pp1Var.a(configurationX);
                            try {
                                if (context.getTheme() != null) {
                                    pp1Var.getTheme().rebase();
                                }
                            } catch (NullPointerException unused3) {
                            }
                            context = pp1Var;
                        }
                    }
                } else if (vo.c1) {
                    Configuration configuration5 = new Configuration();
                    configuration5.uiMode = -1;
                    configuration5.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration5).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (!configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f = configuration.fontScale;
                            f2 = configuration2.fontScale;
                            if (f != f2) {
                                configuration3.fontScale = f2;
                            }
                            i = configuration.mcc;
                            i2 = configuration2.mcc;
                            if (i != i2) {
                                configuration3.mcc = i2;
                            }
                            i3 = configuration.mnc;
                            i4 = configuration2.mnc;
                            if (i3 != i4) {
                                configuration3.mnc = i4;
                            }
                            oo.a(configuration, configuration2, configuration3);
                            i5 = configuration.touchscreen;
                            i6 = configuration2.touchscreen;
                            if (i5 != i6) {
                                configuration3.touchscreen = i6;
                            }
                            i7 = configuration.keyboard;
                            i8 = configuration2.keyboard;
                            if (i7 != i8) {
                                configuration3.keyboard = i8;
                            }
                            i9 = configuration.keyboardHidden;
                            i10 = configuration2.keyboardHidden;
                            if (i9 != i10) {
                                configuration3.keyboardHidden = i10;
                            }
                            i11 = configuration.navigation;
                            i12 = configuration2.navigation;
                            if (i11 != i12) {
                                configuration3.navigation = i12;
                            }
                            i13 = configuration.navigationHidden;
                            i14 = configuration2.navigationHidden;
                            if (i13 != i14) {
                                configuration3.navigationHidden = i14;
                            }
                            i15 = configuration.orientation;
                            i16 = configuration2.orientation;
                            if (i15 != i16) {
                                configuration3.orientation = i16;
                            }
                            i17 = configuration.screenLayout & 15;
                            i18 = configuration2.screenLayout & 15;
                            if (i17 != i18) {
                                configuration3.screenLayout |= i18;
                            }
                            i19 = configuration.screenLayout & 192;
                            i20 = configuration2.screenLayout & 192;
                            if (i19 != i20) {
                                configuration3.screenLayout |= i20;
                            }
                            i21 = configuration.screenLayout & 48;
                            i22 = configuration2.screenLayout & 48;
                            if (i21 != i22) {
                                configuration3.screenLayout |= i22;
                            }
                            i23 = configuration.screenLayout & 768;
                            i24 = configuration2.screenLayout & 768;
                            if (i23 != i24) {
                                configuration3.screenLayout |= i24;
                            }
                            i25 = configuration.colorMode & 3;
                            i26 = configuration2.colorMode & 3;
                            if (i25 != i26) {
                                configuration3.colorMode |= i26;
                            }
                            i27 = configuration.colorMode & 12;
                            i28 = configuration2.colorMode & 12;
                            if (i27 != i28) {
                                configuration3.colorMode |= i28;
                            }
                            i29 = configuration.uiMode & 15;
                            i30 = configuration2.uiMode & 15;
                            if (i29 != i30) {
                                configuration3.uiMode |= i30;
                            }
                            i31 = configuration.uiMode & 48;
                            i32 = configuration2.uiMode & 48;
                            if (i31 != i32) {
                                configuration3.uiMode |= i32;
                            }
                            i33 = configuration.screenWidthDp;
                            i34 = configuration2.screenWidthDp;
                            if (i33 != i34) {
                                configuration3.screenWidthDp = i34;
                            }
                            i35 = configuration.screenHeightDp;
                            i36 = configuration2.screenHeightDp;
                            if (i35 != i36) {
                                configuration3.screenHeightDp = i36;
                            }
                            i37 = configuration.smallestScreenWidthDp;
                            i38 = configuration2.smallestScreenWidthDp;
                            if (i37 != i38) {
                                configuration3.smallestScreenWidthDp = i38;
                            }
                            i39 = configuration.densityDpi;
                            i40 = configuration2.densityDpi;
                            if (i39 != i40) {
                                configuration3.densityDpi = i40;
                            }
                        }
                    }
                    Configuration configurationX2 = vo.x(context, iG, lf4VarT, configuration3, true);
                    pp1Var = new pp1(context, com.pryshedko.mtisland.R.style.Theme_AppCompat_Empty);
                    pp1Var.a(configurationX2);
                    if (context.getTheme() != null) {
                        pp1Var.getTheme().rebase();
                    }
                    context = pp1Var;
                }
            }
        } else if (context instanceof pp1) {
            ((pp1) context).a(vo.x(context, iG, lf4VarT, null, false));
        } else if (vo.c1) {
            Configuration configuration6 = new Configuration();
            configuration6.uiMode = -1;
            configuration6.fontScale = 0.0f;
            configuration = context.createConfigurationContext(configuration6).getResources().getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            configuration.uiMode = configuration2.uiMode;
            if (!configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration.diff(configuration2) != 0) {
                    f = configuration.fontScale;
                    f2 = configuration2.fontScale;
                    if (f != f2) {
                        configuration3.fontScale = f2;
                    }
                    i = configuration.mcc;
                    i2 = configuration2.mcc;
                    if (i != i2) {
                        configuration3.mcc = i2;
                    }
                    i3 = configuration.mnc;
                    i4 = configuration2.mnc;
                    if (i3 != i4) {
                        configuration3.mnc = i4;
                    }
                    oo.a(configuration, configuration2, configuration3);
                    i5 = configuration.touchscreen;
                    i6 = configuration2.touchscreen;
                    if (i5 != i6) {
                        configuration3.touchscreen = i6;
                    }
                    i7 = configuration.keyboard;
                    i8 = configuration2.keyboard;
                    if (i7 != i8) {
                        configuration3.keyboard = i8;
                    }
                    i9 = configuration.keyboardHidden;
                    i10 = configuration2.keyboardHidden;
                    if (i9 != i10) {
                        configuration3.keyboardHidden = i10;
                    }
                    i11 = configuration.navigation;
                    i12 = configuration2.navigation;
                    if (i11 != i12) {
                        configuration3.navigation = i12;
                    }
                    i13 = configuration.navigationHidden;
                    i14 = configuration2.navigationHidden;
                    if (i13 != i14) {
                        configuration3.navigationHidden = i14;
                    }
                    i15 = configuration.orientation;
                    i16 = configuration2.orientation;
                    if (i15 != i16) {
                        configuration3.orientation = i16;
                    }
                    i17 = configuration.screenLayout & 15;
                    i18 = configuration2.screenLayout & 15;
                    if (i17 != i18) {
                        configuration3.screenLayout |= i18;
                    }
                    i19 = configuration.screenLayout & 192;
                    i20 = configuration2.screenLayout & 192;
                    if (i19 != i20) {
                        configuration3.screenLayout |= i20;
                    }
                    i21 = configuration.screenLayout & 48;
                    i22 = configuration2.screenLayout & 48;
                    if (i21 != i22) {
                        configuration3.screenLayout |= i22;
                    }
                    i23 = configuration.screenLayout & 768;
                    i24 = configuration2.screenLayout & 768;
                    if (i23 != i24) {
                        configuration3.screenLayout |= i24;
                    }
                    i25 = configuration.colorMode & 3;
                    i26 = configuration2.colorMode & 3;
                    if (i25 != i26) {
                        configuration3.colorMode |= i26;
                    }
                    i27 = configuration.colorMode & 12;
                    i28 = configuration2.colorMode & 12;
                    if (i27 != i28) {
                        configuration3.colorMode |= i28;
                    }
                    i29 = configuration.uiMode & 15;
                    i30 = configuration2.uiMode & 15;
                    if (i29 != i30) {
                        configuration3.uiMode |= i30;
                    }
                    i31 = configuration.uiMode & 48;
                    i32 = configuration2.uiMode & 48;
                    if (i31 != i32) {
                        configuration3.uiMode |= i32;
                    }
                    i33 = configuration.screenWidthDp;
                    i34 = configuration2.screenWidthDp;
                    if (i33 != i34) {
                        configuration3.screenWidthDp = i34;
                    }
                    i35 = configuration.screenHeightDp;
                    i36 = configuration2.screenHeightDp;
                    if (i35 != i36) {
                        configuration3.screenHeightDp = i36;
                    }
                    i37 = configuration.smallestScreenWidthDp;
                    i38 = configuration2.smallestScreenWidthDp;
                    if (i37 != i38) {
                        configuration3.smallestScreenWidthDp = i38;
                    }
                    i39 = configuration.densityDpi;
                    i40 = configuration2.densityDpi;
                    if (i39 != i40) {
                        configuration3.densityDpi = i40;
                    }
                }
            }
            Configuration configurationX3 = vo.x(context, iG, lf4VarT, configuration3, true);
            pp1Var = new pp1(context, com.pryshedko.mtisland.R.style.Theme_AppCompat_Empty);
            pp1Var.a(configurationX3);
            if (context.getTheme() != null) {
                pp1Var.getTheme().rebase();
            }
            context = pp1Var;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        ((vo) p()).E();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // defpackage.ui1, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        ((vo) p()).E();
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation")) {
                        return;
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            return;
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            return;
                        }
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture")) {
                        return;
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill")) {
                        return;
                    }
                    break;
            }
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.r0);
        printWriter.print(" mResumed=");
        printWriter.print(this.s0);
        printWriter.print(" mStopped=");
        printWriter.print(this.t0);
        if (getApplication() != null) {
            iu7 iu7VarH = h();
            iu7VarH.getClass();
            as1 as1Var = as1.b;
            as1Var.getClass();
            gh5 gh5Var = new gh5(iu7VarH, ue4.c, as1Var);
            pb1 pb1VarA = m26.a(ue4.class);
            String strC = pb1VarA.c();
            if (strC == null) {
                ev2.o("Local and anonymous classes can not be ViewModels");
                return;
            }
            hy6 hy6Var = ((ue4) gh5Var.B(pb1VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC))).b;
            if (hy6Var.e() > 0) {
                printWriter.print(str3);
                printWriter.println("Loaders:");
                if (hy6Var.e() > 0) {
                    if (hy6Var.f(0) != null) {
                        e83.s();
                        return;
                    }
                    printWriter.print(str3);
                    printWriter.print("  #");
                    printWriter.print(hy6Var.c(0));
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        ((g73) this.p0.V).Y.v(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Activity
    public final View findViewById(int i) {
        vo voVar = (vo) p();
        voVar.A();
        return voVar.f0.findViewById(i);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        vo voVar = (vo) p();
        if (voVar.i0 == null) {
            voVar.E();
            cy7 cy7Var = voVar.h0;
            voVar.i0 = new f47(cy7Var != null ? cy7Var.b() : voVar.e0);
        }
        return voVar.i0;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i = yr7.a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        vo voVar = (vo) p();
        if (voVar.h0 != null) {
            voVar.E();
            voVar.h0.getClass();
            voVar.F(0);
        }
    }

    @Override // defpackage.ui1, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.p0.q();
        super.onActivityResult(i, i2, intent);
    }

    @Override // defpackage.ui1, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        vo voVar = (vo) p();
        if (voVar.y0 && voVar.s0) {
            voVar.E();
            cy7 cy7Var = voVar.h0;
            if (cy7Var != null) {
                cy7Var.e(cy7Var.a.getResources().getBoolean(com.pryshedko.mtisland.R.bool.abc_action_bar_embed_tabs));
            }
        }
        yo yoVarA = yo.a();
        Context context = voVar.e0;
        synchronized (yoVarA) {
            p56 p56Var = yoVarA.a;
            synchronized (p56Var) {
                wg4 wg4Var = (wg4) p56Var.b.get(context);
                if (wg4Var != null) {
                    wg4Var.a();
                }
            }
        }
        voVar.K0 = new Configuration(voVar.e0.getResources().getConfiguration());
        voVar.r(false, false);
    }

    @Override // defpackage.ui1, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.q0.d(rb4.ON_CREATE);
        r73 r73Var = ((g73) this.p0.V).Y;
        r73Var.E = false;
        r73Var.F = false;
        r73Var.L.g = false;
        r73Var.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((g73) this.p0.V).Y.f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() throws Exception {
        r();
        p().h();
    }

    @Override // defpackage.ui1, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Intent intentD;
        if (!s(i, menuItem)) {
            vo voVar = (vo) p();
            voVar.E();
            cy7 cy7Var = voVar.h0;
            if (menuItem.getItemId() != 16908332 || cy7Var == null || (((og7) cy7Var.e).b & 4) == 0 || (intentD = u29.d(this)) == null) {
                return false;
            }
            if (!shouldUpRecreateTask(intentD)) {
                navigateUpTo(intentD);
                return true;
            }
            u87 u87Var = new u87(this);
            Intent intentD2 = u29.d(this);
            if (intentD2 == null) {
                intentD2 = u29.d(this);
            }
            if (intentD2 != null) {
                ComponentName component = intentD2.getComponent();
                if (component == null) {
                    component = intentD2.resolveActivity(u87Var.V.getPackageManager());
                }
                u87Var.b(component);
                u87Var.U.add(intentD2);
            }
            u87Var.c();
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.s0 = false;
        ((g73) this.p0.V).Y.t(5);
        this.q0.d(rb4.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((vo) p()).A();
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        t();
        vo voVar = (vo) p();
        voVar.E();
        cy7 cy7Var = voVar.h0;
        if (cy7Var != null) {
            cy7Var.t = true;
        }
    }

    @Override // defpackage.ui1, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.p0.q();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final void onResume() {
        i86 i86Var = this.p0;
        i86Var.q();
        super.onResume();
        this.s0 = true;
        ((g73) i86Var.V).Y.y(true);
    }

    @Override // android.app.Activity
    public final void onStart() {
        u();
        ((vo) p()).r(true, false);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.p0.q();
    }

    @Override // android.app.Activity
    public final void onStop() {
        v();
        vo voVar = (vo) p();
        voVar.E();
        cy7 cy7Var = voVar.h0;
        if (cy7Var != null) {
            cy7Var.t = false;
            nu7 nu7Var = cy7Var.s;
            if (nu7Var != null) {
                nu7Var.a();
            }
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        p().p(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        ((vo) p()).E();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    public final io p() {
        if (this.u0 == null) {
            ho hoVar = io.U;
            this.u0 = new vo(this, null, this, this);
        }
        return this.u0;
    }

    public final void r() throws Exception {
        super.onDestroy();
        ((g73) this.p0.V).Y.k();
        this.q0.d(rb4.ON_DESTROY);
    }

    public final boolean s(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((g73) this.p0.V).Y.i();
        }
        return false;
    }

    @Override // defpackage.ui1, android.app.Activity
    public final void setContentView(int i) {
        l();
        p().m(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((vo) p()).M0 = i;
    }

    public final void t() {
        super.onPostResume();
        this.q0.d(rb4.ON_RESUME);
        r73 r73Var = ((g73) this.p0.V).Y;
        r73Var.E = false;
        r73Var.F = false;
        r73Var.L.g = false;
        r73Var.t(7);
    }

    public final void u() {
        i86 i86Var = this.p0;
        i86Var.q();
        g73 g73Var = (g73) i86Var.V;
        super.onStart();
        this.t0 = false;
        if (!this.r0) {
            this.r0 = true;
            r73 r73Var = g73Var.Y;
            r73Var.E = false;
            r73Var.F = false;
            r73Var.L.g = false;
            r73Var.t(4);
        }
        g73Var.Y.y(true);
        this.q0.d(rb4.ON_START);
        r73 r73Var2 = g73Var.Y;
        r73Var2.E = false;
        r73Var2.F = false;
        r73Var2.L.g = false;
        r73Var2.t(5);
    }

    public final void v() {
        i86 i86Var;
        super.onStop();
        this.t0 = true;
        do {
            i86Var = this.p0;
        } while (q(((g73) i86Var.V).Y));
        r73 r73Var = ((g73) i86Var.V).Y;
        r73Var.F = true;
        r73Var.L.g = true;
        r73Var.t(4);
        this.q0.d(rb4.ON_STOP);
    }

    @Override // defpackage.ui1, android.app.Activity
    public void setContentView(View view) {
        l();
        p().n(view);
    }

    @Override // defpackage.ui1, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l();
        p().o(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((g73) this.p0.V).Y.f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }
}
