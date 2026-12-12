package org.firstinspires.ftc.teamcode.util;


import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

public  class Alliance {

    public enum alliance{
        RED,
        BLUE;
    }

    public static alliance Alliance = alliance.RED;
    private static final PoseFactory p = PoseFactory.degrees();



    public static final Pose redRight = p.of(57.73,57.14,90);
    public static final Pose redLeft = p.of(57.14,84.24,270);
    public static final Pose blueRight = p.of(84.06,56.37,270);
    public static final Pose blueLeft = p.of(84.25,85.01,90);
    //relative to red human area

    public static boolean left = false;
    public static Pose poseStorage = p.of(0,0,0);

}
