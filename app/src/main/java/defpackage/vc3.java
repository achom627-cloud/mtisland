package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vc3 extends hb3 {
    public static final int ACCESSIBILITY_ACTION_FIELD_NUMBER = 16;
    public static final int APP_SEARCH_COLOR_COMBINATION_ID_FIELD_NUMBER = 24;
    public static final int APP_SEARCH_STYLE_FIELD_NUMBER = 23;
    public static final int BROADCAST_ACTION_FIELD_NUMBER = 5;
    public static final int BROADCAST_KEY_ONE_FIELD_NUMBER = 6;
    public static final int BROADCAST_VALUE_ONE_FIELD_NUMBER = 7;
    private static final vc3 DEFAULT_INSTANCE;
    public static final int GESTUREDIRECTIONID_FIELD_NUMBER = 18;
    public static final int GESTUREINTENSITY_FIELD_NUMBER = 20;
    public static final int GESTURE_ACTION_ID_FIELD_NUMBER = 3;
    public static final int IS_ENABLED_FIELD_NUMBER = 1;
    public static final int MEDIA_ACTION_FIELD_NUMBER = 8;
    public static final int MULTI_CARDS_ACTION_FIELD_NUMBER = 22;
    public static final int NOTES_ACTION_FIELD_NUMBER = 25;
    public static final int NOTES_COLOR_COMBINATION_ID_FIELD_NUMBER = 26;
    public static final int PACKAGE_NAME_FIELD_NUMBER = 4;
    private static volatile pi5 PARSER = null;
    public static final int PHONENUMBER_FIELD_NUMBER = 21;
    public static final int QR_SIZE_FIELD_NUMBER = 15;
    public static final int QR_TEXT_FIELD_NUMBER = 14;
    public static final int SETTINGSCREENID_FIELD_NUMBER = 17;
    public static final int SWIPE_UP_TO_CLOSE_FIELD_NUMBER = 19;
    public static final int TYPE_FIELD_NUMBER = 2;
    public static final int WIDGET_AUTO_CLOSE_FIELD_NUMBER = 12;
    public static final int WIDGET_ID_FIELD_NUMBER = 9;
    public static final int WIDGET_SIZE_HEIGHT_FIELD_NUMBER = 11;
    public static final int WIDGET_SIZE_WIDTH_FIELD_NUMBER = 10;
    public static final int WIDGET_THEME_FIELD_NUMBER = 13;
    private int accessibilityAction_;
    private long appSearchColorCombinationId_;
    private int appSearchStyle_;
    private int gestureActionId_;
    private int gestureDirectionId_;
    private int gestureIntensity_;
    private boolean isEnabled_;
    private int mediaAction_;
    private int multiCardsAction_;
    private int notesAction_;
    private long notesColorCombinationId_;
    private int qrSize_;
    private int settingScreenId_;
    private boolean swipeUpToClose_;
    private int type_;
    private boolean widgetAutoClose_;
    private int widgetId_;
    private int widgetSizeHeight_;
    private int widgetSizeWidth_;
    private int widgetTheme_;
    private String packageName_ = "";
    private String broadcastAction_ = "";
    private String broadcastKeyOne_ = "";
    private String broadcastValueOne_ = "";
    private String qrText_ = "";
    private String phoneNumber_ = "";

    static {
        vc3 vc3Var = new vc3();
        DEFAULT_INSTANCE = vc3Var;
        hb3.p(vc3.class, vc3Var);
    }

    public static void A(int i, vc3 vc3Var) {
        vc3Var.gestureIntensity_ = i;
    }

    public static void B(vc3 vc3Var, boolean z) {
        vc3Var.isEnabled_ = z;
    }

    public static void C(vc3 vc3Var, sc3 sc3Var) {
        vc3Var.getClass();
        if (sc3Var != sc3.b0) {
            vc3Var.mediaAction_ = sc3Var.U;
        } else {
            ev2.o("Can't get the number of an unknown enum value.");
        }
    }

    public static void D(int i, vc3 vc3Var) {
        vc3Var.multiCardsAction_ = i;
    }

    public static void E(int i, vc3 vc3Var) {
        vc3Var.notesAction_ = i;
    }

    public static void F(vc3 vc3Var, long j) {
        vc3Var.notesColorCombinationId_ = j;
    }

    public static void G(vc3 vc3Var, String str) {
        vc3Var.getClass();
        str.getClass();
        vc3Var.packageName_ = str;
    }

    public static void H(vc3 vc3Var, String str) {
        vc3Var.getClass();
        str.getClass();
        vc3Var.phoneNumber_ = str;
    }

    public static void I(int i, vc3 vc3Var) {
        vc3Var.qrSize_ = i;
    }

    public static void J(vc3 vc3Var, String str) {
        vc3Var.getClass();
        str.getClass();
        vc3Var.qrText_ = str;
    }

    public static void K(int i, vc3 vc3Var) {
        vc3Var.settingScreenId_ = i;
    }

    public static void L(vc3 vc3Var, boolean z) {
        vc3Var.swipeUpToClose_ = z;
    }

    public static void M(vc3 vc3Var, zc3 zc3Var) {
        vc3Var.getClass();
        if (zc3Var != zc3.b0) {
            vc3Var.type_ = zc3Var.U;
        } else {
            ev2.o("Can't get the number of an unknown enum value.");
        }
    }

    public static void N(vc3 vc3Var, boolean z) {
        vc3Var.widgetAutoClose_ = z;
    }

    public static void O(int i, vc3 vc3Var) {
        vc3Var.widgetId_ = i;
    }

    public static void P(int i, vc3 vc3Var) {
        vc3Var.widgetSizeHeight_ = i;
    }

    public static void Q(int i, vc3 vc3Var) {
        vc3Var.widgetSizeWidth_ = i;
    }

    public static void R(int i, vc3 vc3Var) {
        vc3Var.widgetTheme_ = i;
    }

    public static void s(vc3 vc3Var, m1 m1Var) {
        vc3Var.getClass();
        if (m1Var != m1.Y) {
            vc3Var.accessibilityAction_ = m1Var.U;
        } else {
            ev2.o("Can't get the number of an unknown enum value.");
        }
    }

    public static uc3 s0() {
        return (uc3) DEFAULT_INSTANCE.f();
    }

    public static void t(vc3 vc3Var, long j) {
        vc3Var.appSearchColorCombinationId_ = j;
    }

    public static void u(int i, vc3 vc3Var) {
        vc3Var.appSearchStyle_ = i;
    }

    public static void v(vc3 vc3Var, String str) {
        vc3Var.getClass();
        str.getClass();
        vc3Var.broadcastAction_ = str;
    }

    public static void w(vc3 vc3Var, String str) {
        vc3Var.getClass();
        str.getClass();
        vc3Var.broadcastKeyOne_ = str;
    }

    public static void x(vc3 vc3Var, String str) {
        vc3Var.getClass();
        str.getClass();
        vc3Var.broadcastValueOne_ = str;
    }

    public static void y(int i, vc3 vc3Var) {
        vc3Var.gestureActionId_ = i;
    }

    public static void z(int i, vc3 vc3Var) {
        vc3Var.gestureDirectionId_ = i;
    }

    public final m1 S() {
        m1 m1Var;
        int i = this.accessibilityAction_;
        if (i == 0) {
            m1Var = m1.V;
        } else if (i != 1) {
            m1Var = i != 2 ? null : m1.X;
        } else {
            m1Var = m1.W;
        }
        return m1Var == null ? m1.Y : m1Var;
    }

    public final long T() {
        return this.appSearchColorCombinationId_;
    }

    public final int U() {
        return this.appSearchStyle_;
    }

    public final String V() {
        return this.broadcastAction_;
    }

    public final String W() {
        return this.broadcastKeyOne_;
    }

    public final String X() {
        return this.broadcastValueOne_;
    }

    public final int Y() {
        return this.gestureActionId_;
    }

    public final int Z() {
        return this.gestureDirectionId_;
    }

    public final int a0() {
        return this.gestureIntensity_;
    }

    public final boolean b0() {
        return this.isEnabled_;
    }

    public final sc3 c0() {
        sc3 sc3Var;
        int i = this.mediaAction_;
        if (i == 0) {
            sc3Var = sc3.V;
        } else if (i == 1) {
            sc3Var = sc3.W;
        } else if (i == 2) {
            sc3Var = sc3.X;
        } else if (i == 3) {
            sc3Var = sc3.Y;
        } else if (i != 4) {
            sc3Var = i != 5 ? null : sc3.a0;
        } else {
            sc3Var = sc3.Z;
        }
        return sc3Var == null ? sc3.b0 : sc3Var;
    }

    public final int d0() {
        return this.multiCardsAction_;
    }

    public final int e0() {
        return this.notesAction_;
    }

    public final long f0() {
        return this.notesColorCombinationId_;
    }

    @Override // defpackage.hb3
    public final Object g(int i) {
        pi5 fb3Var;
        int iD = uq1.D(i);
        if (iD == 0) {
            return (byte) 1;
        }
        if (iD == 2) {
            return new tz5(DEFAULT_INSTANCE, "\u0000\u001a\u0000\u0000\u0001\u001a\u001a\u0000\u0000\u0000\u0001\u0007\u0002\f\u0003\u0004\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\f\t\u0004\n\u0004\u000b\u0004\f\u0007\r\u0004\u000eȈ\u000f\u0004\u0010\f\u0011\u0004\u0012\u0004\u0013\u0007\u0014\u0004\u0015Ȉ\u0016\u0004\u0017\u0004\u0018\u0002\u0019\u0004\u001a\u0002", new Object[]{"isEnabled_", "type_", "gestureActionId_", "packageName_", "broadcastAction_", "broadcastKeyOne_", "broadcastValueOne_", "mediaAction_", "widgetId_", "widgetSizeWidth_", "widgetSizeHeight_", "widgetAutoClose_", "widgetTheme_", "qrText_", "qrSize_", "accessibilityAction_", "settingScreenId_", "gestureDirectionId_", "swipeUpToClose_", "gestureIntensity_", "phoneNumber_", "multiCardsAction_", "appSearchStyle_", "appSearchColorCombinationId_", "notesAction_", "notesColorCombinationId_"});
        }
        if (iD == 3) {
            return new vc3();
        }
        if (iD == 4) {
            return new uc3(DEFAULT_INSTANCE);
        }
        if (iD == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iD != 6) {
            throw null;
        }
        pi5 pi5Var = PARSER;
        if (pi5Var != null) {
            return pi5Var;
        }
        synchronized (vc3.class) {
            try {
                fb3Var = PARSER;
                if (fb3Var == null) {
                    fb3Var = new fb3(DEFAULT_INSTANCE);
                    PARSER = fb3Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fb3Var;
    }

    public final String g0() {
        return this.packageName_;
    }

    public final String h0() {
        return this.phoneNumber_;
    }

    public final int i0() {
        return this.qrSize_;
    }

    public final String j0() {
        return this.qrText_;
    }

    public final int k0() {
        return this.settingScreenId_;
    }

    public final boolean l0() {
        return this.swipeUpToClose_;
    }

    public final zc3 m0() {
        zc3 zc3Var;
        int i = this.type_;
        if (i == 0) {
            zc3Var = zc3.V;
        } else if (i == 1) {
            zc3Var = zc3.W;
        } else if (i == 2) {
            zc3Var = zc3.X;
        } else if (i == 3) {
            zc3Var = zc3.Y;
        } else if (i != 4) {
            zc3Var = i != 5 ? null : zc3.a0;
        } else {
            zc3Var = zc3.Z;
        }
        return zc3Var == null ? zc3.b0 : zc3Var;
    }

    public final boolean n0() {
        return this.widgetAutoClose_;
    }

    public final int o0() {
        return this.widgetId_;
    }

    public final int p0() {
        return this.widgetSizeHeight_;
    }

    public final int q0() {
        return this.widgetSizeWidth_;
    }

    public final int r0() {
        return this.widgetTheme_;
    }
}
