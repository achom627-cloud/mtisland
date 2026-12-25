package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.SystemClock;
import com.pryshedko.mtisland.service.NotificationService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cp4 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ pp4 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cp4(pp4 pp4Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = pp4Var;
    }

    public static final void A(oo4 oo4Var, xo4 xo4Var, pp4 pp4Var, ez4 ez4Var, cv5 cv5Var, j26 j26Var, j26 j26Var2, j26 j26Var3, j26 j26Var4, MediaSessionManager mediaSessionManager) {
        Context context = pp4Var.a;
        try {
            ComponentName componentName = new ComponentName(context, (Class<?>) NotificationService.class);
            he0 he0VarD = pz9.d(new cz1(context, componentName, (rp1) null, 20));
            xn7 xn7VarQ = pp4Var.b.q();
            x31 x31Var = x31.W;
            xn7VarQ.getClass();
            j26Var.U = t7a.e(cv5Var, null, null, new sq0(he0VarD, f0a.a(xn7VarQ.a, true, new String[]{"unselectedapp", "carditem"}, new wa7(xn7VarQ)), pp4Var, mediaSessionManager, componentName, j26Var2, xo4Var, j26Var3, ez4Var, j26Var4, cv5Var, oo4Var, (rp1) null), 3);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object B(pp4 pp4Var, j26 j26Var, j26 j26Var2, ez4 ez4Var, gp4 gp4Var, j26 j26Var3, cv5 cv5Var, j26 j26Var4, sp1 sp1Var) throws Throwable {
        hp4 hp4Var;
        j26 j26Var5;
        cv5 cv5Var2;
        j26 j26Var6;
        j26 j26Var7;
        ez4 ez4Var2;
        if (sp1Var instanceof hp4) {
            hp4Var = (hp4) sp1Var;
            int i = hp4Var.d0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hp4Var.d0 = i - Integer.MIN_VALUE;
            } else {
                hp4Var = new hp4(sp1Var);
            }
        } else {
            hp4Var = new hp4(sp1Var);
        }
        Object obj = hp4Var.c0;
        int i2 = hp4Var.d0;
        if (i2 == 0) {
            fy9.e(obj);
            MediaController mediaControllerB = pp4.b(pp4Var, (List) j26Var.U, (MediaController) j26Var2.U);
            MediaSession.Token sessionToken = mediaControllerB != null ? mediaControllerB.getSessionToken() : null;
            MediaController mediaController = (MediaController) j26Var2.U;
            boolean zD = oz3.d(sessionToken, mediaController != null ? mediaController.getSessionToken() : null);
            hr1 hr1Var = hr1.U;
            if (zD) {
                hp4 hp4Var2 = hp4Var;
                hp4Var2.X = j26Var2;
                hp4Var2.Y = j26Var3;
                hp4Var2.Z = cv5Var;
                hp4Var2.a0 = j26Var4;
                hp4Var2.b0 = ez4Var;
                hp4Var2.d0 = 2;
                if (ez4Var.h(hp4Var2) != hr1Var) {
                    j26Var5 = j26Var2;
                    cv5Var2 = cv5Var;
                    j26Var6 = j26Var4;
                    j26Var7 = j26Var3;
                    ez4Var2 = ez4Var;
                }
            } else {
                hp4Var.X = null;
                hp4Var.Y = null;
                hp4Var.Z = null;
                hp4Var.a0 = null;
                hp4Var.d0 = 1;
                Object objI = I(ez4Var, j26Var2, gp4Var, j26Var3, cv5Var, j26Var4, mediaControllerB, hp4Var);
                if (objI != hr1Var) {
                    return objI;
                }
            }
            return hr1Var;
        }
        if (i2 == 1) {
            fy9.e(obj);
            return obj;
        }
        if (i2 != 2) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ez4Var2 = hp4Var.b0;
        j26Var6 = hp4Var.a0;
        cv5Var2 = hp4Var.Z;
        j26Var7 = hp4Var.Y;
        j26Var5 = hp4Var.X;
        fy9.e(obj);
        try {
            G(cv5Var2, j26Var5, j26Var7, j26Var6);
            return mm7.a;
        } finally {
            ez4Var2.g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object C(pp4 pp4Var, j26 j26Var, j26 j26Var2, ez4 ez4Var, j26 j26Var3, cv5 cv5Var, oo4 oo4Var, sp1 sp1Var) throws Throwable {
        wo4 wo4Var;
        if (sp1Var instanceof wo4) {
            wo4Var = (wo4) sp1Var;
            int i = wo4Var.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                wo4Var.Y = i - Integer.MIN_VALUE;
            } else {
                wo4Var = new wo4(sp1Var);
            }
        } else {
            wo4Var = new wo4(sp1Var);
        }
        wo4 wo4Var2 = wo4Var;
        Object obj = wo4Var2.X;
        int i2 = wo4Var2.Y;
        mm7 mm7Var = mm7.a;
        if (i2 != 0) {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
            ((c91) obj).getClass();
            return mm7Var;
        }
        fy9.e(obj);
        MediaController mediaControllerB = pp4.b(pp4Var, (List) j26Var.U, (MediaController) j26Var2.U);
        MediaSession.Token sessionToken = mediaControllerB != null ? mediaControllerB.getSessionToken() : null;
        MediaController mediaController = (MediaController) j26Var2.U;
        if (!oz3.d(sessionToken, mediaController != null ? mediaController.getSessionToken() : null)) {
            wo4Var2.Y = 1;
            Object objJ = J(ez4Var, j26Var3, cv5Var, j26Var2, oo4Var, pp4Var, mediaControllerB, wo4Var2);
            hr1 hr1Var = hr1.U;
            if (objJ == hr1Var) {
                return hr1Var;
            }
        }
        return mm7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [cz4] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [cz4] */
    /* JADX WARN: Type inference failed for: r13v8, types: [cz4] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [cz4, ez4] */
    /* JADX WARN: Type inference failed for: r14v1, types: [cz4] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    public static final Object D(sp1 sp1Var, pp4 pp4Var, ez4 ez4Var, cv5 cv5Var, j26 j26Var, j26 j26Var2) throws Throwable {
        ap4 ap4Var;
        j26 j26Var3;
        j26 j26Var4;
        cv5 cv5Var2;
        ?? r14;
        pp4 pp4Var2;
        Throwable th;
        ?? r13;
        ?? r15;
        cv5 cv5Var3;
        j26 j26Var5;
        if (sp1Var instanceof ap4) {
            ap4Var = (ap4) sp1Var;
            int i = ap4Var.d0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ap4Var.d0 = i - Integer.MIN_VALUE;
            } else {
                ap4Var = new ap4(sp1Var);
            }
        } else {
            ap4Var = new ap4(sp1Var);
        }
        Object objG = ap4Var.c0;
        int i2 = ap4Var.d0;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = null;
        hr1 hr1Var = hr1.U;
        try {
            if (i2 == 0) {
                fy9.e(objG);
                j26Var3 = j26Var;
                ap4Var.X = j26Var3;
                ap4Var.Y = j26Var2;
                ap4Var.Z = cv5Var;
                ap4Var.a0 = pp4Var;
                ap4Var.b0 = ez4Var;
                ap4Var.d0 = 1;
                if (ez4Var.h(ap4Var) != hr1Var) {
                    j26Var4 = j26Var2;
                    cv5Var2 = cv5Var;
                    r14 = ez4Var;
                }
                return hr1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r15 = ap4Var.b0;
                cv5Var3 = ap4Var.Z;
                j26Var5 = ap4Var.Y;
                try {
                    fy9.e(objG);
                    r15 = r15;
                    ps1 ps1Var = (ps1) objG;
                    j26Var5.U = ps1Var;
                    cv5Var3.c(ps1Var);
                    r15.g(null);
                    return mm7Var;
                } catch (Throwable th2) {
                    th = th2;
                    r13 = r15;
                    r13.g(null);
                    throw th;
                }
            }
            cz4 cz4Var = ap4Var.b0;
            pp4Var = ap4Var.a0;
            cv5Var2 = ap4Var.Z;
            j26 j26Var6 = ap4Var.Y;
            j26 j26Var7 = ap4Var.X;
            fy9.e(objG);
            j26Var4 = j26Var6;
            j26Var3 = j26Var7;
            r14 = cz4Var;
            MediaController mediaController = (MediaController) j26Var3.U;
            if (mediaController == null) {
                r14.g(null);
                return mm7Var;
            }
            da2 da2Var = af2.a;
            zo4 zo4Var = new zo4(pp4Var2, mediaController, j26Var4, rp1Var, 1);
            ap4Var.X = null;
            ap4Var.Y = j26Var4;
            ap4Var.Z = cv5Var2;
            ap4Var.a0 = null;
            ap4Var.b0 = r14;
            ap4Var.d0 = 2;
            objG = t7a.g(da2Var, zo4Var, ap4Var);
            if (objG != hr1Var) {
                r15 = r14;
                cv5Var3 = cv5Var2;
                j26Var5 = j26Var4;
                ps1 ps1Var2 = (ps1) objG;
                j26Var5.U = ps1Var2;
                cv5Var3.c(ps1Var2);
                r15.g(null);
                return mm7Var;
            }
            return hr1Var;
        } catch (Throwable th3) {
            th = th3;
            r13 = r14;
            r13.g(null);
            throw th;
        }
        pp4Var2 = pp4Var;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0195 A[Catch: all -> 0x00fa, TryCatch #1 {all -> 0x00fa, blocks: (B:136:0x01b6, B:137:0x01bd, B:24:0x0071, B:27:0x0079, B:51:0x00ac, B:73:0x00ed, B:75:0x00f3, B:80:0x0101, B:82:0x0107, B:84:0x010f, B:86:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:98:0x0134, B:100:0x013f, B:102:0x0145, B:104:0x0149, B:107:0x014f, B:109:0x0155, B:111:0x015b, B:113:0x015f, B:116:0x016a, B:118:0x0175, B:120:0x017b, B:122:0x017f, B:124:0x0183, B:126:0x0187, B:128:0x018b, B:129:0x0195, B:132:0x019c), top: B:143:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x019b  */
    /* JADX WARN: Code duplicated, block: B:132:0x019c A[Catch: all -> 0x00fa, TryCatch #1 {all -> 0x00fa, blocks: (B:136:0x01b6, B:137:0x01bd, B:24:0x0071, B:27:0x0079, B:51:0x00ac, B:73:0x00ed, B:75:0x00f3, B:80:0x0101, B:82:0x0107, B:84:0x010f, B:86:0x0113, B:89:0x0119, B:91:0x011f, B:93:0x0125, B:95:0x0129, B:98:0x0134, B:100:0x013f, B:102:0x0145, B:104:0x0149, B:107:0x014f, B:109:0x0155, B:111:0x015b, B:113:0x015f, B:116:0x016a, B:118:0x0175, B:120:0x017b, B:122:0x017f, B:124:0x0183, B:126:0x0187, B:128:0x018b, B:129:0x0195, B:132:0x019c), top: B:143:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object E(sp1 sp1Var, pp4 pp4Var, ez4 ez4Var, cv5 cv5Var, j26 j26Var, j26 j26Var2) throws Throwable {
        bp4 bp4Var;
        Object obj;
        pp4 pp4Var2;
        j26 j26Var3;
        cv5 cv5Var2;
        j26 j26Var4;
        long j;
        long j2;
        MediaController mediaController;
        j26 j26Var5;
        List<PlaybackState.CustomAction> customActions;
        List<PlaybackState.CustomAction> customActions2;
        MediaMetadata metadata;
        cz4 cz4Var = ez4Var;
        if (sp1Var instanceof bp4) {
            bp4Var = (bp4) sp1Var;
            int i = bp4Var.d0;
            if ((i & Integer.MIN_VALUE) != 0) {
                bp4Var.d0 = i - Integer.MIN_VALUE;
            } else {
                bp4Var = new bp4(sp1Var);
            }
        } else {
            bp4Var = new bp4(sp1Var);
        }
        Object objA = bp4Var.c0;
        int i2 = bp4Var.d0;
        hr1 hr1Var = hr1.U;
        try {
            try {
                if (i2 == 0) {
                    fy9.e(objA);
                    bp4Var.X = j26Var;
                    bp4Var.Y = j26Var2;
                    pp4Var2 = pp4Var;
                    bp4Var.Z = pp4Var2;
                    bp4Var.a0 = cv5Var;
                    bp4Var.b0 = cz4Var;
                    bp4Var.d0 = 1;
                    if (cz4Var.h(bp4Var) != hr1Var) {
                        j26Var3 = j26Var2;
                        cv5Var2 = cv5Var;
                        j26Var4 = j26Var;
                    }
                    return hr1Var;
                }
                if (i2 == 1) {
                    cz4Var = bp4Var.b0;
                    cv5Var2 = bp4Var.a0;
                    pp4Var2 = bp4Var.Z;
                    j26Var3 = bp4Var.Y;
                    j26Var4 = bp4Var.X;
                    fy9.e(objA);
                } else {
                    if (i2 != 2) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    cz4Var = bp4Var.b0;
                    cv5Var2 = bp4Var.a0;
                    j26Var5 = bp4Var.X;
                    fy9.e(objA);
                }
                ps1 ps1Var = (ps1) objA;
                j26Var5.U = ps1Var;
                cv5Var2.c(ps1Var);
                mm7 mm7Var = mm7.a;
                cz4Var.g(null);
                return mm7Var;
                ps1 ps1Var2 = (ps1) j26Var4.U;
                if (ps1Var2 != null) {
                    MediaController mediaController2 = (MediaController) j26Var3.U;
                    PlaybackState playbackState = mediaController2 != null ? mediaController2.getPlaybackState() : null;
                    int state = playbackState != null ? playbackState.getState() : 2;
                    mz4 mz4Var = mz4.V;
                    if (state != 0) {
                        if (state == 6 || state == 8) {
                            mz4Var = mz4.W;
                        } else if (state != 2 && state == 3) {
                            mz4Var = mz4.U;
                        }
                    }
                    long actions = playbackState != null ? playbackState.getActions() : 0L;
                    MediaController mediaController3 = (MediaController) j26Var3.U;
                    if (mediaController3 == null || (metadata = mediaController3.getMetadata()) == null) {
                        j = 0;
                        j2 = 0;
                    } else {
                        j = 0;
                        j2 = metadata.getLong("android.media.metadata.DURATION");
                    }
                    boolean z = (actions & 32) != j;
                    boolean z2 = (actions & 16) != j;
                    boolean z3 = j2 > j && (actions & 256) != j;
                    PlaybackState.CustomAction customAction = (playbackState == null || (customActions2 = playbackState.getCustomActions()) == null) ? null : (PlaybackState.CustomAction) df1.I(0, customActions2);
                    PlaybackState.CustomAction customAction2 = (playbackState == null || (customActions = playbackState.getCustomActions()) == null) ? null : (PlaybackState.CustomAction) df1.I(1, customActions);
                    an5 an5Var = ps1Var2.w;
                    if (oz3.d(an5Var != null ? an5Var.a : null, customAction != null ? customAction.getAction() : null)) {
                        an5 an5Var2 = ps1Var2.w;
                        if (oz3.d(an5Var2 != null ? new Integer(an5Var2.b) : null, customAction != null ? new Integer(customAction.getIcon()) : null)) {
                            an5 an5Var3 = ps1Var2.x;
                            if (oz3.d(an5Var3 != null ? an5Var3.a : null, customAction2 != null ? customAction2.getAction() : null)) {
                                an5 an5Var4 = ps1Var2.x;
                                if (!oz3.d(an5Var4 != null ? new Integer(an5Var4.b) : null, customAction2 != null ? new Integer(customAction2.getIcon()) : null)) {
                                    mediaController = (MediaController) j26Var3.U;
                                    if (mediaController == null) {
                                        ps1 ps1Var3 = (ps1) j26Var4.U;
                                        bp4Var.X = j26Var4;
                                        bp4Var.Y = null;
                                        bp4Var.Z = null;
                                        bp4Var.a0 = cv5Var2;
                                        bp4Var.b0 = cz4Var;
                                        bp4Var.d0 = 2;
                                        objA = pp4.a(pp4Var2, mediaController, ps1Var3, bp4Var);
                                        if (objA != hr1Var) {
                                            j26Var5 = j26Var4;
                                            ps1 ps1Var4 = (ps1) objA;
                                            j26Var5.U = ps1Var4;
                                            cv5Var2.c(ps1Var4);
                                        }
                                        return hr1Var;
                                    }
                                } else if (ps1Var2.v != mz4Var || ps1Var2.n != z || ps1Var2.o != z2 || ps1Var2.l != z3) {
                                    ps1 ps1VarA = ps1.a(ps1Var2, z3, z, z2, mz4Var);
                                    j26Var4.U = ps1VarA;
                                    cv5Var2.c(ps1VarA);
                                }
                            } else {
                                mediaController = (MediaController) j26Var3.U;
                                if (mediaController == null) {
                                    ps1 ps1Var5 = (ps1) j26Var4.U;
                                    bp4Var.X = j26Var4;
                                    bp4Var.Y = null;
                                    bp4Var.Z = null;
                                    bp4Var.a0 = cv5Var2;
                                    bp4Var.b0 = cz4Var;
                                    bp4Var.d0 = 2;
                                    objA = pp4.a(pp4Var2, mediaController, ps1Var5, bp4Var);
                                    if (objA != hr1Var) {
                                        j26Var5 = j26Var4;
                                        ps1 ps1Var6 = (ps1) objA;
                                        j26Var5.U = ps1Var6;
                                        cv5Var2.c(ps1Var6);
                                    }
                                    return hr1Var;
                                }
                            }
                        } else {
                            mediaController = (MediaController) j26Var3.U;
                            if (mediaController == null) {
                                ps1 ps1Var7 = (ps1) j26Var4.U;
                                bp4Var.X = j26Var4;
                                bp4Var.Y = null;
                                bp4Var.Z = null;
                                bp4Var.a0 = cv5Var2;
                                bp4Var.b0 = cz4Var;
                                bp4Var.d0 = 2;
                                objA = pp4.a(pp4Var2, mediaController, ps1Var7, bp4Var);
                                if (objA != hr1Var) {
                                    j26Var5 = j26Var4;
                                    ps1 ps1Var8 = (ps1) objA;
                                    j26Var5.U = ps1Var8;
                                    cv5Var2.c(ps1Var8);
                                }
                                return hr1Var;
                            }
                        }
                    } else {
                        mediaController = (MediaController) j26Var3.U;
                        if (mediaController == null) {
                            ps1 ps1Var9 = (ps1) j26Var4.U;
                            bp4Var.X = j26Var4;
                            bp4Var.Y = null;
                            bp4Var.Z = null;
                            bp4Var.a0 = cv5Var2;
                            bp4Var.b0 = cz4Var;
                            bp4Var.d0 = 2;
                            objA = pp4.a(pp4Var2, mediaController, ps1Var9, bp4Var);
                            if (objA != hr1Var) {
                                j26Var5 = j26Var4;
                                ps1 ps1Var10 = (ps1) objA;
                                j26Var5.U = ps1Var10;
                                cv5Var2.c(ps1Var10);
                            }
                            return hr1Var;
                        }
                    }
                }
                mm7 mm7Var2 = mm7.a;
                cz4Var.g(null);
                return mm7Var2;
            } catch (Throwable th) {
                th = th;
                obj = null;
                cz4Var.g(obj);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
    }

    public static final void F(cv5 cv5Var, j26 j26Var, j26 j26Var2, j26 j26Var3) {
        long position;
        MediaController mediaController = (MediaController) j26Var.U;
        if (mediaController == null) {
            cv5Var.c(null);
            return;
        }
        PlaybackState playbackState = mediaController.getPlaybackState();
        if (playbackState == null) {
            cv5Var.c(null);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - playbackState.getLastPositionUpdateTime();
        if (playbackState.getState() == 3) {
            position = (long) ((playbackState.getPlaybackSpeed() * jElapsedRealtime) + playbackState.getPosition());
        } else {
            position = playbackState.getPosition();
        }
        if (position < 0) {
            position = 0;
        }
        MediaMetadata metadata = mediaController.getMetadata();
        long j = metadata != null ? metadata.getLong("android.media.metadata.DURATION") : 0L;
        long j2 = j < 0 ? 0L : j;
        long j3 = j2 > 0 ? j2 : Long.MAX_VALUE;
        cv5Var.c(new cp5(position > j3 ? j3 : position, j2, new ni(27, j26Var, j26Var2, j26Var3)));
    }

    public static final void G(cv5 cv5Var, j26 j26Var, j26 j26Var2, j26 j26Var3) {
        MediaController mediaController = (MediaController) j26Var.U;
        PlaybackState playbackState = mediaController != null ? mediaController.getPlaybackState() : null;
        if (playbackState == null || playbackState.getState() != 3) {
            H(j26Var2);
            F(cv5Var, j26Var, j26Var3, j26Var2);
            return;
        }
        t04 t04Var = (t04) j26Var2.U;
        if (t04Var == null || !t04Var.h()) {
            j26Var2.U = t7a.e(cv5Var, null, null, new gf(j26Var, cv5Var, j26Var3, j26Var2, (rp1) null, 8), 3);
        }
    }

    public static final void H(j26 j26Var) {
        t04 t04Var = (t04) j26Var.U;
        if (t04Var != null) {
            t04Var.m(null);
        }
        j26Var.U = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object I(cz4 cz4Var, j26 j26Var, gp4 gp4Var, j26 j26Var2, cv5 cv5Var, j26 j26Var3, MediaController mediaController, sp1 sp1Var) throws Throwable {
        op4 op4Var;
        j26 j26Var4;
        j26 j26Var5;
        MediaController mediaController2;
        cz4 cz4Var2;
        Throwable th;
        cz4 cz4Var3;
        j26 j26Var6;
        j26 j26Var7;
        j26 j26Var8;
        cv5 cv5Var2;
        if (sp1Var instanceof op4) {
            op4Var = (op4) sp1Var;
            int i = op4Var.f0;
            if ((i & Integer.MIN_VALUE) != 0) {
                op4Var.f0 = i - Integer.MIN_VALUE;
            } else {
                op4Var = new op4(sp1Var);
            }
        } else {
            op4Var = new op4(sp1Var);
        }
        Object obj = op4Var.e0;
        int i2 = op4Var.f0;
        cv5 cv5Var3 = cv5Var;
        rp1 rp1Var = null;
        hr1 hr1Var = hr1.U;
        try {
            try {
                if (i2 == 0) {
                    fy9.e(obj);
                    op4Var.X = j26Var;
                    op4Var.Y = gp4Var;
                    op4Var.Z = j26Var2;
                    op4Var.a0 = cv5Var3;
                    op4Var.b0 = j26Var3;
                    op4Var.c0 = mediaController;
                    op4Var.d0 = cz4Var;
                    op4Var.f0 = 1;
                    if (cz4Var.h(op4Var) != hr1Var) {
                        j26Var4 = j26Var2;
                        j26Var5 = j26Var3;
                        mediaController2 = mediaController;
                        cz4Var2 = cz4Var;
                    }
                    return hr1Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    cz4Var3 = op4Var.d0;
                    j26Var8 = op4Var.b0;
                    cv5Var2 = op4Var.a0;
                    j26Var7 = op4Var.Z;
                    j26Var6 = op4Var.X;
                    try {
                        fy9.e(obj);
                        H(j26Var7);
                        F(cv5Var2, j26Var6, j26Var8, j26Var7);
                        G(cv5Var2, j26Var6, j26Var7, j26Var8);
                        mm7 mm7Var = mm7.a;
                        cz4Var3.g(null);
                        return mm7Var;
                    } catch (Throwable th2) {
                        th = th2;
                        cz4Var3.g(null);
                        throw th;
                    }
                }
                cz4 cz4Var4 = op4Var.d0;
                MediaController mediaController3 = op4Var.c0;
                j26 j26Var9 = op4Var.b0;
                cv5 cv5Var4 = op4Var.a0;
                j26 j26Var10 = op4Var.Z;
                gp4Var = op4Var.Y;
                j26 j26Var11 = op4Var.X;
                fy9.e(obj);
                cv5Var3 = cv5Var4;
                j26Var = j26Var11;
                j26Var4 = j26Var10;
                mediaController2 = mediaController3;
                cz4Var2 = cz4Var4;
                j26Var5 = j26Var9;
                ei3 ei3Var = yj4.a.Z;
                wc3 wc3Var = new wc3(j26Var, (Object) gp4Var, (Object) mediaController2, rp1Var, 5);
                op4Var.X = j26Var;
                op4Var.Y = null;
                op4Var.Z = j26Var4;
                op4Var.a0 = cv5Var3;
                op4Var.b0 = j26Var5;
                op4Var.c0 = null;
                op4Var.d0 = cz4Var2;
                op4Var.f0 = 2;
                if (t7a.g(ei3Var, wc3Var, op4Var) != hr1Var) {
                    j26Var6 = j26Var;
                    cz4Var3 = cz4Var2;
                    j26Var7 = j26Var4;
                    j26Var8 = j26Var5;
                    cv5Var2 = cv5Var3;
                    H(j26Var7);
                    F(cv5Var2, j26Var6, j26Var8, j26Var7);
                    G(cv5Var2, j26Var6, j26Var7, j26Var8);
                    mm7 mm7Var2 = mm7.a;
                    cz4Var3.g(null);
                    return mm7Var2;
                }
                return hr1Var;
            } catch (Throwable th3) {
                th = th3;
                cz4Var3 = cz4Var2;
                cz4Var3.g(null);
                throw th;
            }
            da2 da2Var = af2.a;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b7 A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #1 {all -> 0x00c5, blocks: (B:35:0x00b7, B:43:0x00c8, B:30:0x0093), top: B:55:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8 A[Catch: all -> 0x00c5, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00c5, blocks: (B:35:0x00b7, B:43:0x00c8, B:30:0x0093), top: B:55:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object J(cz4 cz4Var, j26 j26Var, cv5 cv5Var, j26 j26Var2, oo4 oo4Var, pp4 pp4Var, MediaController mediaController, sp1 sp1Var) throws Throwable {
        yo4 yo4Var;
        Throwable th;
        j26 j26Var3;
        cv5 cv5Var2;
        oo4 oo4Var2;
        j26 j26Var4;
        pp4 pp4Var2;
        MediaController mediaController2;
        cz4 cz4Var2;
        MediaController mediaController3;
        j26 j26Var5;
        pp4 pp4Var3;
        Object objG;
        j26 j26Var6;
        cv5 cv5Var3;
        Object objC;
        if (sp1Var instanceof yo4) {
            yo4Var = (yo4) sp1Var;
            int i = yo4Var.f0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yo4Var.f0 = i - Integer.MIN_VALUE;
            } else {
                yo4Var = new yo4(sp1Var);
            }
        } else {
            yo4Var = new yo4(sp1Var);
        }
        Object obj = yo4Var.e0;
        int i2 = yo4Var.f0;
        rp1 rp1Var = null;
        hr1 hr1Var = hr1.U;
        try {
            try {
                try {
                    if (i2 == 0) {
                        fy9.e(obj);
                        yo4Var.X = j26Var;
                        yo4Var.Y = cv5Var;
                        yo4Var.Z = j26Var2;
                        yo4Var.a0 = oo4Var;
                        yo4Var.b0 = pp4Var;
                        yo4Var.c0 = mediaController;
                        yo4Var.d0 = cz4Var;
                        yo4Var.f0 = 1;
                        if (cz4Var.h(yo4Var) != hr1Var) {
                            j26Var3 = j26Var;
                            cv5Var2 = cv5Var;
                            oo4Var2 = oo4Var;
                            j26Var4 = j26Var2;
                            pp4Var2 = pp4Var;
                        }
                        return hr1Var;
                    }
                    if (i2 == 1) {
                        cz4Var = yo4Var.d0;
                        mediaController = yo4Var.c0;
                        pp4 pp4Var4 = yo4Var.b0;
                        oo4 oo4Var3 = yo4Var.a0;
                        j26 j26Var7 = yo4Var.Z;
                        cv5 cv5Var4 = yo4Var.Y;
                        j26Var3 = yo4Var.X;
                        fy9.e(obj);
                        cv5Var2 = cv5Var4;
                        oo4Var2 = oo4Var3;
                        pp4Var2 = pp4Var4;
                        j26Var4 = j26Var7;
                    } else {
                        if (i2 == 2) {
                            cz4 cz4Var3 = yo4Var.d0;
                            MediaController mediaController4 = yo4Var.c0;
                            pp4 pp4Var5 = yo4Var.b0;
                            cv5 cv5Var5 = yo4Var.Y;
                            j26 j26Var8 = yo4Var.X;
                            fy9.e(obj);
                            mediaController3 = mediaController4;
                            pp4Var3 = pp4Var5;
                            cz4Var2 = cz4Var3;
                            cv5Var2 = cv5Var5;
                            j26Var5 = j26Var8;
                            if (mediaController3 != null) {
                                da2 da2Var = af2.a;
                                zo4 zo4Var = new zo4(pp4Var3, mediaController3, j26Var5, rp1Var, 0);
                                yo4Var.X = j26Var5;
                                yo4Var.Y = cv5Var2;
                                yo4Var.Z = null;
                                yo4Var.a0 = null;
                                yo4Var.b0 = null;
                                yo4Var.c0 = null;
                                yo4Var.d0 = cz4Var2;
                                yo4Var.f0 = 3;
                                objG = t7a.g(da2Var, zo4Var, yo4Var);
                                if (objG != hr1Var) {
                                    j26Var6 = j26Var5;
                                    cv5Var3 = cv5Var2;
                                    obj = objG;
                                    cz4Var = cz4Var2;
                                }
                                return hr1Var;
                            }
                            j26Var5.U = null;
                            objC = cv5Var2.Z.c(null);
                            cz4Var2.g(null);
                            return objC;
                        }
                        if (i2 != 3) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        cz4Var = yo4Var.d0;
                        cv5Var3 = yo4Var.Y;
                        j26Var6 = yo4Var.X;
                        fy9.e(obj);
                    }
                    ps1 ps1Var = (ps1) obj;
                    j26Var6.U = ps1Var;
                    cz4Var2 = cz4Var;
                    objC = cv5Var3.Z.c(ps1Var);
                    cz4Var2.g(null);
                    return objC;
                    ei3 ei3Var = yj4.a.Z;
                    wc3 wc3Var = new wc3(j26Var4, (Object) oo4Var2, (Object) mediaController2, rp1Var, 3);
                    yo4Var.X = j26Var3;
                    yo4Var.Y = cv5Var2;
                    yo4Var.Z = null;
                    yo4Var.a0 = null;
                    yo4Var.b0 = pp4Var2;
                    yo4Var.c0 = mediaController2;
                    yo4Var.d0 = cz4Var2;
                    yo4Var.f0 = 2;
                    if (t7a.g(ei3Var, wc3Var, yo4Var) != hr1Var) {
                        mediaController3 = mediaController2;
                        j26Var5 = j26Var3;
                        pp4Var3 = pp4Var2;
                        if (mediaController3 != null) {
                            j26Var5.U = null;
                            objC = cv5Var2.Z.c(null);
                        } else {
                            da2 da2Var2 = af2.a;
                            zo4 zo4Var2 = new zo4(pp4Var3, mediaController3, j26Var5, rp1Var, 0);
                            yo4Var.X = j26Var5;
                            yo4Var.Y = cv5Var2;
                            yo4Var.Z = null;
                            yo4Var.a0 = null;
                            yo4Var.b0 = null;
                            yo4Var.c0 = null;
                            yo4Var.d0 = cz4Var2;
                            yo4Var.f0 = 3;
                            objG = t7a.g(da2Var2, zo4Var2, yo4Var);
                            if (objG != hr1Var) {
                                j26Var6 = j26Var5;
                                cv5Var3 = cv5Var2;
                                obj = objG;
                                cz4Var = cz4Var2;
                                ps1 ps1Var2 = (ps1) obj;
                                j26Var6.U = ps1Var2;
                                cz4Var2 = cz4Var;
                                objC = cv5Var3.Z.c(ps1Var2);
                            }
                        }
                        cz4Var2.g(null);
                        return objC;
                    }
                    return hr1Var;
                } catch (Throwable th2) {
                    th = th2;
                    cz4Var = cz4Var2;
                    cz4Var.g(null);
                    throw th;
                }
                da2 da2Var3 = af2.a;
            } catch (Throwable th3) {
                th = th3;
            }
            mediaController2 = mediaController;
            cz4Var2 = cz4Var;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [cz4, ez4] */
    /* JADX WARN: Type inference failed for: r6v1, types: [cz4] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2, types: [cz4] */
    /* JADX WARN: Type inference failed for: r6v3, types: [cz4] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final Object z(ez4 ez4Var, j26 j26Var, j26 j26Var2, j26 j26Var3, j26 j26Var4, cv5 cv5Var, oo4 oo4Var, xo4 xo4Var, sp1 sp1Var) {
        po4 po4Var;
        ?? r6;
        j26 j26Var5;
        j26 j26Var6;
        cv5 cv5Var2;
        if (sp1Var instanceof po4) {
            po4Var = (po4) sp1Var;
            int i = po4Var.g0;
            if ((i & Integer.MIN_VALUE) != 0) {
                po4Var.g0 = i - Integer.MIN_VALUE;
            } else {
                po4Var = new po4(sp1Var);
            }
        } else {
            po4Var = new po4(sp1Var);
        }
        Object obj = po4Var.f0;
        int i2 = po4Var.g0;
        hr1 hr1Var = hr1.U;
        try {
            if (i2 == 0) {
                fy9.e(obj);
                po4Var.X = j26Var;
                po4Var.Y = j26Var2;
                po4Var.Z = j26Var3;
                po4Var.a0 = j26Var4;
                po4Var.b0 = cv5Var;
                po4Var.c0 = oo4Var;
                po4Var.d0 = xo4Var;
                po4Var.e0 = ez4Var;
                po4Var.g0 = 1;
                Object objH = ez4Var.h(po4Var);
                r6 = ez4Var;
                if (objH != hr1Var) {
                }
                return hr1Var;
            }
            if (i2 == 1) {
                cz4 cz4Var = po4Var.e0;
                xo4Var = po4Var.d0;
                oo4Var = po4Var.c0;
                cv5Var = po4Var.b0;
                j26Var4 = po4Var.a0;
                j26Var3 = po4Var.Z;
                j26Var2 = po4Var.Y;
                j26Var = po4Var.X;
                fy9.e(obj);
                r6 = cz4Var;
            } else {
                if (i2 != 2) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cz4 cz4Var2 = po4Var.e0;
                cv5Var2 = po4Var.b0;
                j26Var6 = po4Var.a0;
                j26Var3 = po4Var.Z;
                j26Var5 = po4Var.Y;
                fy9.e(obj);
                ez4Var = cz4Var2;
            }
            j26Var5.U = kr2.U;
            j26Var3.U = null;
            j26Var6.U = null;
            Object objC = cv5Var2.Z.c(null);
            ez4Var.g(null);
            return objC;
            j26 j26Var7 = j26Var4;
            cv5 cv5Var3 = cv5Var;
            oo4 oo4Var2 = oo4Var;
            xo4 xo4Var2 = xo4Var;
            j26 j26Var8 = j26Var2;
            t04 t04Var = (t04) j26Var.U;
            if (t04Var != null) {
                t04Var.m(null);
            }
            j26Var.U = null;
            da2 da2Var = af2.a;
            ei3 ei3Var = yj4.a.Z;
            q5 q5Var = new q5(j26Var3, oo4Var2, j26Var8, xo4Var2, null, 7);
            po4Var.X = null;
            po4Var.Y = j26Var8;
            po4Var.Z = j26Var3;
            po4Var.a0 = j26Var7;
            po4Var.b0 = cv5Var3;
            po4Var.c0 = null;
            po4Var.d0 = null;
            po4Var.e0 = r6;
            po4Var.g0 = 2;
            if (t7a.g(ei3Var, q5Var, po4Var) != hr1Var) {
                j26Var5 = j26Var8;
                j26Var6 = j26Var7;
                cv5Var2 = cv5Var3;
                ez4Var = r6;
                j26Var5.U = kr2.U;
                j26Var3.U = null;
                j26Var6.U = null;
                Object objC2 = cv5Var2.Z.c(null);
                ez4Var.g(null);
                return objC2;
            }
            return hr1Var;
        } catch (Throwable th) {
            ez4Var.g(null);
            throw th;
        }
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        cv5 cv5Var = (cv5) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((cp4) v(rp1Var, cv5Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        pp4 pp4Var = this.b0;
        switch (i) {
            case 0:
                cp4 cp4Var = new cp4(pp4Var, rp1Var, 0);
                cp4Var.a0 = obj;
                return cp4Var;
            default:
                cp4 cp4Var2 = new cp4(pp4Var, rp1Var, 1);
                cp4Var2.a0 = obj;
                return cp4Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object obj2;
        pp4 pp4Var;
        Object obj3;
        pp4 pp4Var2;
        final np4 np4Var;
        j26 j26Var;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        kr2 kr2Var = kr2.U;
        hr1 hr1Var = hr1.U;
        rp1 rp1Var = null;
        switch (i) {
            case 0:
                pp4 pp4Var3 = this.b0;
                Context context = pp4Var3.a;
                cv5 cv5Var = (cv5) this.a0;
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j26 j26VarJ = kq5.j(obj);
                j26 j26Var2 = new j26();
                j26 j26Var3 = new j26();
                j26 j26Var4 = new j26();
                ez4 ez4Var = new ez4();
                oo4 oo4Var = new oo4(j26Var2, cv5Var, ez4Var, j26Var3, j26Var4, pp4Var3);
                j26 j26Var5 = new j26();
                j26Var5.U = kr2Var;
                xo4 xo4Var = new xo4(cv5Var, pp4Var3, j26Var5, j26Var3, ez4Var, j26Var4, oo4Var);
                cv5 cv5Var2 = cv5Var;
                MediaSessionManager mediaSessionManager = (MediaSessionManager) context.getSystemService(MediaSessionManager.class);
                ko4 ko4Var = new ko4(oo4Var, xo4Var, pp4Var3, ez4Var, cv5Var2, j26VarJ, j26Var5, j26Var3, j26Var4, mediaSessionManager);
                j26 j26Var6 = j26Var4;
                co4 co4Var = new co4(ko4Var);
                if (aa9.d(context)) {
                    obj2 = null;
                    pp4Var = pp4Var3;
                    lo4 lo4Var = new lo4(ez4Var, j26VarJ, j26Var5, j26Var3, j26Var6, cv5Var2, oo4Var, xo4Var, pp4Var, mediaSessionManager, null, 0);
                    j26Var6 = j26Var6;
                    cv5Var2 = cv5Var2;
                    t7a.e(cv5Var2, null, null, lo4Var, 3);
                } else {
                    xq7.W(pp4Var3.a, co4Var);
                    obj2 = null;
                    cv5Var2.Z.c(null);
                    pp4Var = pp4Var3;
                }
                ko4 ko4Var2 = new ko4(j26Var2, j26VarJ, j26Var5, j26Var3, cv5Var2, j26Var6, oo4Var, pp4Var, co4Var, xo4Var);
                this.a0 = obj2;
                this.Z = 1;
                return es9.d(cv5Var2, ko4Var2, this) == hr1Var ? hr1Var : mm7Var;
            default:
                final pp4 pp4Var4 = this.b0;
                Context context2 = pp4Var4.a;
                cv5 cv5Var3 = (cv5) this.a0;
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                final MediaSessionManager mediaSessionManager2 = (MediaSessionManager) context2.getSystemService(MediaSessionManager.class);
                final ComponentName componentName = new ComponentName(context2, (Class<?>) NotificationService.class);
                final j26 j26Var7 = new j26();
                final j26 j26Var8 = new j26();
                final j26 j26Var9 = new j26();
                final ez4 ez4Var2 = new ez4();
                final j26 j26Var10 = new j26();
                j26Var10.U = new hg(cv5Var3, ez4Var2, j26Var7, j26Var8, j26Var10, 5);
                final gp4 gp4Var = new gp4(cv5Var3, ez4Var2, j26Var7, j26Var8, j26Var10);
                final he0 he0VarD = pz9.d(new cz1(context2, componentName, rp1Var, 20));
                xn7 xn7VarQ = pp4Var4.b.q();
                x31 x31Var = x31.W;
                xn7VarQ.getClass();
                final s33 s33VarA = f0a.a(xn7VarQ.a, true, new String[]{"unselectedapp", "carditem"}, new wa7(xn7VarQ));
                final j26 j26Var11 = new j26();
                j26Var11.U = kr2Var;
                final np4 np4Var2 = new np4(cv5Var3, pp4Var4, j26Var11, j26Var7, ez4Var2, gp4Var, j26Var8, j26Var10);
                final cv5 cv5Var4 = cv5Var3;
                x83 x83Var = new x83() { // from class: dp4
                    @Override // defpackage.x83
                    public final Object c() {
                        pp4 pp4Var5 = pp4Var4;
                        if (aa9.d(pp4Var5.a)) {
                            j26 j26Var12 = j26Var9;
                            t04 t04Var = (t04) j26Var12.U;
                            if (t04Var != null) {
                                t04Var.m(null);
                            }
                            he0 he0Var = he0VarD;
                            s33 s33Var = s33VarA;
                            MediaSessionManager mediaSessionManager3 = mediaSessionManager2;
                            ComponentName componentName2 = componentName;
                            j26 j26Var13 = j26Var11;
                            np4 np4Var3 = np4Var2;
                            j26 j26Var14 = j26Var7;
                            ez4 ez4Var3 = ez4Var2;
                            gp4 gp4Var2 = gp4Var;
                            j26 j26Var15 = j26Var8;
                            cv5 cv5Var5 = cv5Var4;
                            j26Var12.U = t7a.e(cv5Var5, null, null, new mp4(he0Var, s33Var, pp4Var5, mediaSessionManager3, componentName2, j26Var13, np4Var3, j26Var14, ez4Var3, gp4Var2, j26Var15, cv5Var5, j26Var10, null), 3);
                        }
                        return mm7.a;
                    }
                };
                j26 j26Var12 = j26Var8;
                final co4 co4Var2 = new co4(x83Var);
                if (aa9.d(context2)) {
                    obj3 = null;
                    t04 t04Var = (t04) j26Var9.U;
                    if (t04Var != null) {
                        t04Var.m(null);
                    }
                    mp4 mp4Var = new mp4(he0VarD, s33VarA, pp4Var4, mediaSessionManager2, componentName, j26Var11, np4Var2, j26Var7, ez4Var2, gp4Var, j26Var12, cv5Var4, j26Var10, null);
                    pp4Var2 = pp4Var4;
                    np4Var = np4Var2;
                    cv5Var4 = cv5Var4;
                    j26Var = j26Var11;
                    j26Var12 = j26Var12;
                    j26Var9.U = t7a.e(cv5Var4, null, null, mp4Var, 3);
                } else {
                    xq7.W(pp4Var4.a, co4Var2);
                    obj3 = null;
                    cv5Var4.Z.c(null);
                    pp4Var2 = pp4Var4;
                    np4Var = np4Var2;
                    j26Var = j26Var11;
                }
                final pp4 pp4Var5 = pp4Var2;
                final cv5 cv5Var5 = cv5Var4;
                final j26 j26Var13 = j26Var12;
                final j26 j26Var14 = j26Var;
                x83 x83Var2 = new x83() { // from class: ep4
                    @Override // defpackage.x83
                    public final Object c() {
                        j26 j26Var15 = j26Var13;
                        t04 t04Var2 = (t04) j26Var15.U;
                        if (t04Var2 != null) {
                            t04Var2.m(null);
                        }
                        j26 j26Var16 = j26Var9;
                        t04 t04Var3 = (t04) j26Var16.U;
                        if (t04Var3 != null) {
                            t04Var3.m(null);
                        }
                        j26Var15.U = null;
                        j26Var16.U = null;
                        j26 j26Var17 = j26Var14;
                        List list = (List) j26Var17.U;
                        j26 j26Var18 = j26Var7;
                        MediaController mediaController = (MediaController) j26Var18.U;
                        da2 da2Var = af2.a;
                        ei3 ei3Var = yj4.a.Z;
                        tz tzVar = new tz(mediaController, gp4Var, list, pp4Var5, co4Var2, np4Var, null, 3);
                        cv5 cv5Var6 = cv5Var5;
                        t7a.e(cv5Var6, ei3Var, null, tzVar, 2);
                        j26Var18.U = null;
                        j26Var17.U = kr2.U;
                        cv5Var6.c(null);
                        return mm7.a;
                    }
                };
                this.a0 = obj3;
                this.Z = 1;
                return es9.d(cv5Var5, x83Var2, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
