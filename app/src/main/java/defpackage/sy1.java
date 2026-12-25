package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sy1 {
    public final ov1 a;
    public final ty1 b;

    public sy1(ov1 ov1Var, ty1 ty1Var) {
        ov1Var.getClass();
        this.a = ov1Var;
        this.b = ty1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(sp1 sp1Var) {
        pv1 pv1Var;
        if (sp1Var instanceof pv1) {
            pv1Var = (pv1) sp1Var;
            int i = pv1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                pv1Var.Z = i - Integer.MIN_VALUE;
            } else {
                pv1Var = new pv1(this, sp1Var);
            }
        } else {
            pv1Var = new pv1(this, sp1Var);
        }
        Object obj = pv1Var.X;
        int i2 = pv1Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            qv1 qv1Var = new qv1(this, rp1Var, 0);
            pv1Var.Z = 1;
            Object objA = ij9.a(this.a, qv1Var, pv1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(sp1 sp1Var) {
        rv1 rv1Var;
        if (sp1Var instanceof rv1) {
            rv1Var = (rv1) sp1Var;
            int i = rv1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                rv1Var.Z = i - Integer.MIN_VALUE;
            } else {
                rv1Var = new rv1(this, sp1Var);
            }
        } else {
            rv1Var = new rv1(this, sp1Var);
        }
        Object obj = rv1Var.X;
        int i2 = rv1Var.Z;
        rp1 rp1Var = null;
        int i3 = 1;
        if (i2 == 0) {
            fy9.e(obj);
            qv1 qv1Var = new qv1(this, rp1Var, i3);
            rv1Var.Z = 1;
            Object objA = ij9.a(this.a, qv1Var, rv1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    public final t13 c() {
        return pz9.i(new vv1(this.a.v(), this, 4));
    }

    public final t13 d() {
        return pz9.i(new vv1(this.a.v(), this, 7));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(sp1 sp1Var) {
        ux1 ux1Var;
        if (sp1Var instanceof ux1) {
            ux1Var = (ux1) sp1Var;
            int i = ux1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ux1Var.Z = i - Integer.MIN_VALUE;
            } else {
                ux1Var = new ux1(this, sp1Var);
            }
        } else {
            ux1Var = new ux1(this, sp1Var);
        }
        Object obj = ux1Var.X;
        int i2 = ux1Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            qv1 qv1Var = new qv1(this, rp1Var, 2);
            ux1Var.Z = 1;
            Object objA = ij9.a(this.a, qv1Var, ux1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(mt0 mt0Var, sp1 sp1Var) {
        vx1 vx1Var;
        if (sp1Var instanceof vx1) {
            vx1Var = (vx1) sp1Var;
            int i = vx1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                vx1Var.Z = i - Integer.MIN_VALUE;
            } else {
                vx1Var = new vx1(this, sp1Var);
            }
        } else {
            vx1Var = new vx1(this, sp1Var);
        }
        Object obj = vx1Var.X;
        int i2 = vx1Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, mt0Var, rp1Var, 3);
            vx1Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, vx1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, boolean z, sp1 sp1Var) {
        wx1 wx1Var;
        if (sp1Var instanceof wx1) {
            wx1Var = (wx1) sp1Var;
            int i = wx1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                wx1Var.Z = i - Integer.MIN_VALUE;
            } else {
                wx1Var = new wx1(this, sp1Var);
            }
        } else {
            wx1Var = new wx1(this, sp1Var);
        }
        Object obj = wx1Var.X;
        int i2 = wx1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            xx1 xx1Var = new xx1(this, z, str, (rp1) null);
            wx1Var.Z = 1;
            Object objA = ij9.a(this.a, xx1Var, wx1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(j21 j21Var, sp1 sp1Var) {
        yx1 yx1Var;
        if (sp1Var instanceof yx1) {
            yx1Var = (yx1) sp1Var;
            int i = yx1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                yx1Var.Z = i - Integer.MIN_VALUE;
            } else {
                yx1Var = new yx1(this, sp1Var);
            }
        } else {
            yx1Var = new yx1(this, sp1Var);
        }
        Object obj = yx1Var.X;
        int i2 = yx1Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, j21Var, rp1Var, 4);
            yx1Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, yx1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(boolean z, sp1 sp1Var) {
        zx1 zx1Var;
        if (sp1Var instanceof zx1) {
            zx1Var = (zx1) sp1Var;
            int i = zx1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                zx1Var.Z = i - Integer.MIN_VALUE;
            } else {
                zx1Var = new zx1(this, sp1Var);
            }
        } else {
            zx1Var = new zx1(this, sp1Var);
        }
        Object obj = zx1Var.X;
        int i2 = zx1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            ay1 ay1Var = new ay1(this, z, null, 0);
            zx1Var.Z = 1;
            Object objA = ij9.a(this.a, ay1Var, zx1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(boolean z, sp1 sp1Var) {
        by1 by1Var;
        if (sp1Var instanceof by1) {
            by1Var = (by1) sp1Var;
            int i = by1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                by1Var.Z = i - Integer.MIN_VALUE;
            } else {
                by1Var = new by1(this, sp1Var);
            }
        } else {
            by1Var = new by1(this, sp1Var);
        }
        Object obj = by1Var.X;
        int i2 = by1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            ay1 ay1Var = new ay1(this, z, null, 1);
            by1Var.Z = 1;
            Object objA = ij9.a(this.a, ay1Var, by1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(pi3 pi3Var, sp1 sp1Var) {
        cy1 cy1Var;
        if (sp1Var instanceof cy1) {
            cy1Var = (cy1) sp1Var;
            int i = cy1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                cy1Var.Z = i - Integer.MIN_VALUE;
            } else {
                cy1Var = new cy1(this, sp1Var);
            }
        } else {
            cy1Var = new cy1(this, sp1Var);
        }
        Object obj = cy1Var.X;
        int i2 = cy1Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, pi3Var, rp1Var, 5);
            cy1Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, cy1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(boolean z, sp1 sp1Var) {
        dy1 dy1Var;
        if (sp1Var instanceof dy1) {
            dy1Var = (dy1) sp1Var;
            int i = dy1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                dy1Var.Z = i - Integer.MIN_VALUE;
            } else {
                dy1Var = new dy1(this, sp1Var);
            }
        } else {
            dy1Var = new dy1(this, sp1Var);
        }
        Object obj = dy1Var.X;
        int i2 = dy1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            ay1 ay1Var = new ay1(this, z, null, 2);
            dy1Var.Z = 1;
            Object objA = ij9.a(this.a, ay1Var, dy1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(boolean z, sp1 sp1Var) {
        ey1 ey1Var;
        if (sp1Var instanceof ey1) {
            ey1Var = (ey1) sp1Var;
            int i = ey1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ey1Var.Z = i - Integer.MIN_VALUE;
            } else {
                ey1Var = new ey1(this, sp1Var);
            }
        } else {
            ey1Var = new ey1(this, sp1Var);
        }
        Object obj = ey1Var.X;
        int i2 = ey1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            ay1 ay1Var = new ay1(this, z, null, 3);
            ey1Var.Z = 1;
            Object objA = ij9.a(this.a, ay1Var, ey1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(boolean z, sp1 sp1Var) {
        fy1 fy1Var;
        if (sp1Var instanceof fy1) {
            fy1Var = (fy1) sp1Var;
            int i = fy1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                fy1Var.Z = i - Integer.MIN_VALUE;
            } else {
                fy1Var = new fy1(this, sp1Var);
            }
        } else {
            fy1Var = new fy1(this, sp1Var);
        }
        Object obj = fy1Var.X;
        int i2 = fy1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            ay1 ay1Var = new ay1(this, z, null, 4);
            fy1Var.Z = 1;
            Object objA = ij9.a(this.a, ay1Var, fy1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(ks6 ks6Var, sp1 sp1Var) {
        gy1 gy1Var;
        if (sp1Var instanceof gy1) {
            gy1Var = (gy1) sp1Var;
            int i = gy1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                gy1Var.Z = i - Integer.MIN_VALUE;
            } else {
                gy1Var = new gy1(this, sp1Var);
            }
        } else {
            gy1Var = new gy1(this, sp1Var);
        }
        Object obj = gy1Var.X;
        int i2 = gy1Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, ks6Var, rp1Var, 6);
            gy1Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, gy1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(boolean z, sp1 sp1Var) {
        hy1 hy1Var;
        if (sp1Var instanceof hy1) {
            hy1Var = (hy1) sp1Var;
            int i = hy1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                hy1Var.Z = i - Integer.MIN_VALUE;
            } else {
                hy1Var = new hy1(this, sp1Var);
            }
        } else {
            hy1Var = new hy1(this, sp1Var);
        }
        Object obj = hy1Var.X;
        int i2 = hy1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            ay1 ay1Var = new ay1(this, z, null, 5);
            hy1Var.Z = 1;
            Object objA = ij9.a(this.a, ay1Var, hy1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(int i, sp1 sp1Var) {
        iy1 iy1Var;
        if (sp1Var instanceof iy1) {
            iy1Var = (iy1) sp1Var;
            int i2 = iy1Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iy1Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                iy1Var = new iy1(this, sp1Var);
            }
        } else {
            iy1Var = new iy1(this, sp1Var);
        }
        Object obj = iy1Var.X;
        int i3 = iy1Var.Z;
        rp1 rp1Var = null;
        if (i3 == 0) {
            fy9.e(obj);
            ou0 ou0Var = new ou0(this, i, rp1Var, 22);
            iy1Var.Z = 1;
            Object objA = ij9.a(this.a, ou0Var, iy1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(boolean z, sp1 sp1Var) {
        jy1 jy1Var;
        if (sp1Var instanceof jy1) {
            jy1Var = (jy1) sp1Var;
            int i = jy1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                jy1Var.Z = i - Integer.MIN_VALUE;
            } else {
                jy1Var = new jy1(this, sp1Var);
            }
        } else {
            jy1Var = new jy1(this, sp1Var);
        }
        Object obj = jy1Var.X;
        int i2 = jy1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            ay1 ay1Var = new ay1(this, z, null, 6);
            jy1Var.Z = 1;
            Object objA = ij9.a(this.a, ay1Var, jy1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(ls6 ls6Var, sp1 sp1Var) {
        ky1 ky1Var;
        if (sp1Var instanceof ky1) {
            ky1Var = (ky1) sp1Var;
            int i = ky1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ky1Var.Z = i - Integer.MIN_VALUE;
            } else {
                ky1Var = new ky1(this, sp1Var);
            }
        } else {
            ky1Var = new ky1(this, sp1Var);
        }
        Object obj = ky1Var.X;
        int i2 = ky1Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, ls6Var, rp1Var, 7);
            ky1Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, ky1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(boolean z, sp1 sp1Var) {
        ly1 ly1Var;
        if (sp1Var instanceof ly1) {
            ly1Var = (ly1) sp1Var;
            int i = ly1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ly1Var.Z = i - Integer.MIN_VALUE;
            } else {
                ly1Var = new ly1(this, sp1Var);
            }
        } else {
            ly1Var = new ly1(this, sp1Var);
        }
        Object obj = ly1Var.X;
        int i2 = ly1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            ay1 ay1Var = new ay1(this, z, null, 7);
            ly1Var.Z = 1;
            Object objA = ij9.a(this.a, ay1Var, ly1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(am amVar, sp1 sp1Var) {
        my1 my1Var;
        if (sp1Var instanceof my1) {
            my1Var = (my1) sp1Var;
            int i = my1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                my1Var.Z = i - Integer.MIN_VALUE;
            } else {
                my1Var = new my1(this, sp1Var);
            }
        } else {
            my1Var = new my1(this, sp1Var);
        }
        Object obj = my1Var.X;
        int i2 = my1Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, amVar, rp1Var, 8);
            my1Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, my1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(float f, sp1 sp1Var) {
        ny1 ny1Var;
        if (sp1Var instanceof ny1) {
            ny1Var = (ny1) sp1Var;
            int i = ny1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ny1Var.Z = i - Integer.MIN_VALUE;
            } else {
                ny1Var = new ny1(this, sp1Var);
            }
        } else {
            ny1Var = new ny1(this, sp1Var);
        }
        Object obj = ny1Var.X;
        int i2 = ny1Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cj cjVar = new cj(this, f, rp1Var, 2);
            ny1Var.Z = 1;
            Object objA = ij9.a(this.a, cjVar, ny1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(cm cmVar, sp1 sp1Var) {
        oy1 oy1Var;
        if (sp1Var instanceof oy1) {
            oy1Var = (oy1) sp1Var;
            int i = oy1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                oy1Var.Z = i - Integer.MIN_VALUE;
            } else {
                oy1Var = new oy1(this, sp1Var);
            }
        } else {
            oy1Var = new oy1(this, sp1Var);
        }
        Object obj = oy1Var.X;
        int i2 = oy1Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, cmVar, rp1Var, 9);
            oy1Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, oy1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(g70 g70Var, sp1 sp1Var) {
        py1 py1Var;
        if (sp1Var instanceof py1) {
            py1Var = (py1) sp1Var;
            int i = py1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                py1Var.Z = i - Integer.MIN_VALUE;
            } else {
                py1Var = new py1(this, sp1Var);
            }
        } else {
            py1Var = new py1(this, sp1Var);
        }
        Object obj = py1Var.X;
        int i2 = py1Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            cs csVar = new cs(this, g70Var, rp1Var, 10);
            py1Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, py1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(boolean z, sp1 sp1Var) {
        qy1 qy1Var;
        if (sp1Var instanceof qy1) {
            qy1Var = (qy1) sp1Var;
            int i = qy1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                qy1Var.Z = i - Integer.MIN_VALUE;
            } else {
                qy1Var = new qy1(this, sp1Var);
            }
        } else {
            qy1Var = new qy1(this, sp1Var);
        }
        Object obj = qy1Var.X;
        int i2 = qy1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            ay1 ay1Var = new ay1(this, z, null, 8);
            qy1Var.Z = 1;
            Object objA = ij9.a(this.a, ay1Var, qy1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(boolean z, sp1 sp1Var) {
        ry1 ry1Var;
        if (sp1Var instanceof ry1) {
            ry1Var = (ry1) sp1Var;
            int i = ry1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ry1Var.Z = i - Integer.MIN_VALUE;
            } else {
                ry1Var = new ry1(this, sp1Var);
            }
        } else {
            ry1Var = new ry1(this, sp1Var);
        }
        Object obj = ry1Var.X;
        int i2 = ry1Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            ay1 ay1Var = new ay1(this, z, null, 9);
            ry1Var.Z = 1;
            Object objA = ij9.a(this.a, ay1Var, ry1Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }
}
